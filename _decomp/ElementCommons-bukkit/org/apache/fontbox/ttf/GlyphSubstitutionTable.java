// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class GlyphSubstitutionTable extends TTFTable
{
    private static final Log LOG;
    public static final String TAG = "GSUB";
    private LinkedHashMap<String, ScriptTable> scriptList;
    private FeatureRecord[] featureList;
    private LookupTable[] lookupList;
    private final Map<Integer, Integer> lookupCache;
    private final Map<Integer, Integer> reverseLookup;
    private String lastUsedSupportedScript;
    
    GlyphSubstitutionTable(final TrueTypeFont font) {
        super(font);
        this.lookupCache = new HashMap<Integer, Integer>();
        this.reverseLookup = new HashMap<Integer, Integer>();
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        final long start = data.getCurrentPosition();
        final int majorVersion = data.readUnsignedShort();
        final int minorVersion = data.readUnsignedShort();
        final int scriptListOffset = data.readUnsignedShort();
        final int featureListOffset = data.readUnsignedShort();
        final int lookupListOffset = data.readUnsignedShort();
        long featureVariationsOffset = -1L;
        if (minorVersion == 1L) {
            featureVariationsOffset = data.readUnsignedInt();
        }
        this.scriptList = this.readScriptList(data, start + scriptListOffset);
        this.featureList = this.readFeatureList(data, start + featureListOffset);
        this.lookupList = this.readLookupList(data, start + lookupListOffset);
    }
    
    LinkedHashMap<String, ScriptTable> readScriptList(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final int scriptCount = data.readUnsignedShort();
        final ScriptRecord[] scriptRecords = new ScriptRecord[scriptCount];
        final int[] scriptOffsets = new int[scriptCount];
        for (int i = 0; i < scriptCount; ++i) {
            final ScriptRecord scriptRecord = new ScriptRecord();
            scriptRecord.scriptTag = data.readString(4);
            scriptOffsets[i] = data.readUnsignedShort();
            scriptRecords[i] = scriptRecord;
        }
        for (int i = 0; i < scriptCount; ++i) {
            scriptRecords[i].scriptTable = this.readScriptTable(data, offset + scriptOffsets[i]);
        }
        final LinkedHashMap<String, ScriptTable> resultScriptList = new LinkedHashMap<String, ScriptTable>(scriptCount);
        for (final ScriptRecord scriptRecord2 : scriptRecords) {
            resultScriptList.put(scriptRecord2.scriptTag, scriptRecord2.scriptTable);
        }
        return resultScriptList;
    }
    
    ScriptTable readScriptTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final ScriptTable scriptTable = new ScriptTable();
        final int defaultLangSys = data.readUnsignedShort();
        final int langSysCount = data.readUnsignedShort();
        final LangSysRecord[] langSysRecords = new LangSysRecord[langSysCount];
        final int[] langSysOffsets = new int[langSysCount];
        String prevLangSysTag = "";
        for (int i = 0; i < langSysCount; ++i) {
            final LangSysRecord langSysRecord = new LangSysRecord();
            langSysRecord.langSysTag = data.readString(4);
            if (i > 0 && langSysRecord.langSysTag.compareTo(prevLangSysTag) <= 0) {
                throw new IOException("LangSysRecords not alphabetically sorted by LangSys tag: " + langSysRecord.langSysTag + " <= " + prevLangSysTag);
            }
            langSysOffsets[i] = data.readUnsignedShort();
            langSysRecords[i] = langSysRecord;
            prevLangSysTag = langSysRecord.langSysTag;
        }
        if (defaultLangSys != 0) {
            scriptTable.defaultLangSysTable = this.readLangSysTable(data, offset + defaultLangSys);
        }
        for (int i = 0; i < langSysCount; ++i) {
            langSysRecords[i].langSysTable = this.readLangSysTable(data, offset + langSysOffsets[i]);
        }
        scriptTable.langSysTables = new LinkedHashMap<String, LangSysTable>(langSysCount);
        for (final LangSysRecord langSysRecord2 : langSysRecords) {
            scriptTable.langSysTables.put(langSysRecord2.langSysTag, langSysRecord2.langSysTable);
        }
        return scriptTable;
    }
    
    LangSysTable readLangSysTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final LangSysTable langSysTable = new LangSysTable();
        final int lookupOrder = data.readUnsignedShort();
        langSysTable.requiredFeatureIndex = data.readUnsignedShort();
        final int featureIndexCount = data.readUnsignedShort();
        langSysTable.featureIndices = new int[featureIndexCount];
        for (int i = 0; i < featureIndexCount; ++i) {
            langSysTable.featureIndices[i] = data.readUnsignedShort();
        }
        return langSysTable;
    }
    
    FeatureRecord[] readFeatureList(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final int featureCount = data.readUnsignedShort();
        final FeatureRecord[] featureRecords = new FeatureRecord[featureCount];
        final int[] featureOffsets = new int[featureCount];
        String prevFeatureTag = "";
        for (int i = 0; i < featureCount; ++i) {
            final FeatureRecord featureRecord = new FeatureRecord();
            featureRecord.featureTag = data.readString(4);
            if (i > 0 && featureRecord.featureTag.compareTo(prevFeatureTag) < 0) {
                if (!featureRecord.featureTag.matches("\\w{4}") || !prevFeatureTag.matches("\\w{4}")) {
                    GlyphSubstitutionTable.LOG.warn("FeatureRecord array not alphabetically sorted by FeatureTag: " + featureRecord.featureTag + " < " + prevFeatureTag);
                    return new FeatureRecord[0];
                }
                GlyphSubstitutionTable.LOG.debug("FeatureRecord array not alphabetically sorted by FeatureTag: " + featureRecord.featureTag + " < " + prevFeatureTag);
            }
            featureOffsets[i] = data.readUnsignedShort();
            featureRecords[i] = featureRecord;
            prevFeatureTag = featureRecord.featureTag;
        }
        for (int i = 0; i < featureCount; ++i) {
            featureRecords[i].featureTable = this.readFeatureTable(data, offset + featureOffsets[i]);
        }
        return featureRecords;
    }
    
    FeatureTable readFeatureTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final FeatureTable featureTable = new FeatureTable();
        final int featureParams = data.readUnsignedShort();
        final int lookupIndexCount = data.readUnsignedShort();
        featureTable.lookupListIndices = new int[lookupIndexCount];
        for (int i = 0; i < lookupIndexCount; ++i) {
            featureTable.lookupListIndices[i] = data.readUnsignedShort();
        }
        return featureTable;
    }
    
    LookupTable[] readLookupList(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final int lookupCount = data.readUnsignedShort();
        final int[] lookups = new int[lookupCount];
        for (int i = 0; i < lookupCount; ++i) {
            lookups[i] = data.readUnsignedShort();
        }
        final LookupTable[] lookupTables = new LookupTable[lookupCount];
        for (int j = 0; j < lookupCount; ++j) {
            lookupTables[j] = this.readLookupTable(data, offset + lookups[j]);
        }
        return lookupTables;
    }
    
    LookupTable readLookupTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final LookupTable lookupTable = new LookupTable();
        lookupTable.lookupType = data.readUnsignedShort();
        lookupTable.lookupFlag = data.readUnsignedShort();
        final int subTableCount = data.readUnsignedShort();
        final int[] subTableOffets = new int[subTableCount];
        for (int i = 0; i < subTableCount; ++i) {
            subTableOffets[i] = data.readUnsignedShort();
        }
        if ((lookupTable.lookupFlag & 0x10) != 0x0) {
            lookupTable.markFilteringSet = data.readUnsignedShort();
        }
        lookupTable.subTables = new LookupSubTable[subTableCount];
        switch (lookupTable.lookupType) {
            case 1: {
                for (int i = 0; i < subTableCount; ++i) {
                    lookupTable.subTables[i] = this.readLookupSubTable(data, offset + subTableOffets[i]);
                }
                break;
            }
            default: {
                GlyphSubstitutionTable.LOG.debug("Type " + lookupTable.lookupType + " GSUB lookup table is not supported and will be ignored");
                break;
            }
        }
        return lookupTable;
    }
    
    LookupSubTable readLookupSubTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final int substFormat = data.readUnsignedShort();
        switch (substFormat) {
            case 1: {
                final LookupTypeSingleSubstFormat1 lookupSubTable = new LookupTypeSingleSubstFormat1();
                lookupSubTable.substFormat = substFormat;
                final int coverageOffset = data.readUnsignedShort();
                lookupSubTable.deltaGlyphID = data.readSignedShort();
                lookupSubTable.coverageTable = this.readCoverageTable(data, offset + coverageOffset);
                return lookupSubTable;
            }
            case 2: {
                final LookupTypeSingleSubstFormat2 lookupSubTable2 = new LookupTypeSingleSubstFormat2();
                lookupSubTable2.substFormat = substFormat;
                final int coverageOffset = data.readUnsignedShort();
                final int glyphCount = data.readUnsignedShort();
                lookupSubTable2.substituteGlyphIDs = new int[glyphCount];
                for (int i = 0; i < glyphCount; ++i) {
                    lookupSubTable2.substituteGlyphIDs[i] = data.readUnsignedShort();
                }
                lookupSubTable2.coverageTable = this.readCoverageTable(data, offset + coverageOffset);
                return lookupSubTable2;
            }
            default: {
                throw new IOException("Unknown substFormat: " + substFormat);
            }
        }
    }
    
    CoverageTable readCoverageTable(final TTFDataStream data, final long offset) throws IOException {
        data.seek(offset);
        final int coverageFormat = data.readUnsignedShort();
        switch (coverageFormat) {
            case 1: {
                final CoverageTableFormat1 coverageTable = new CoverageTableFormat1();
                coverageTable.coverageFormat = coverageFormat;
                final int glyphCount = data.readUnsignedShort();
                coverageTable.glyphArray = new int[glyphCount];
                for (int i = 0; i < glyphCount; ++i) {
                    coverageTable.glyphArray[i] = data.readUnsignedShort();
                }
                return coverageTable;
            }
            case 2: {
                final CoverageTableFormat2 coverageTable2 = new CoverageTableFormat2();
                coverageTable2.coverageFormat = coverageFormat;
                final int rangeCount = data.readUnsignedShort();
                coverageTable2.rangeRecords = new RangeRecord[rangeCount];
                for (int i = 0; i < rangeCount; ++i) {
                    coverageTable2.rangeRecords[i] = this.readRangeRecord(data);
                }
                return coverageTable2;
            }
            default: {
                throw new IOException("Unknown coverage format: " + coverageFormat);
            }
        }
    }
    
    private String selectScriptTag(final String[] tags) {
        if (tags.length == 1) {
            final String tag = tags[0];
            if ("Inherited".equals(tag) || ("DFLT".equals(tag) && !this.scriptList.containsKey(tag))) {
                if (this.lastUsedSupportedScript == null) {
                    this.lastUsedSupportedScript = this.scriptList.keySet().iterator().next();
                }
                return this.lastUsedSupportedScript;
            }
        }
        for (final String tag2 : tags) {
            if (this.scriptList.containsKey(tag2)) {
                return this.lastUsedSupportedScript = tag2;
            }
        }
        return tags[0];
    }
    
    private Collection<LangSysTable> getLangSysTables(final String scriptTag) {
        Collection<LangSysTable> result = (Collection<LangSysTable>)Collections.emptyList();
        final ScriptTable scriptTable = this.scriptList.get(scriptTag);
        if (scriptTable != null) {
            if (scriptTable.defaultLangSysTable == null) {
                result = scriptTable.langSysTables.values();
            }
            else {
                result = new ArrayList<LangSysTable>(scriptTable.langSysTables.values());
                result.add(scriptTable.defaultLangSysTable);
            }
        }
        return result;
    }
    
    private List<FeatureRecord> getFeatureRecords(final Collection<LangSysTable> langSysTables, final List<String> enabledFeatures) {
        if (langSysTables.isEmpty()) {
            return Collections.emptyList();
        }
        final List<FeatureRecord> result = new ArrayList<FeatureRecord>();
        for (final LangSysTable langSysTable : langSysTables) {
            final int required = langSysTable.requiredFeatureIndex;
            if (required != 65535 && required < this.featureList.length) {
                result.add(this.featureList[required]);
            }
            for (final int featureIndex : langSysTable.featureIndices) {
                if (featureIndex < this.featureList.length && (enabledFeatures == null || enabledFeatures.contains(this.featureList[featureIndex].featureTag))) {
                    result.add(this.featureList[featureIndex]);
                }
            }
        }
        if (this.containsFeature(result, "vrt2")) {
            this.removeFeature(result, "vert");
        }
        if (enabledFeatures != null && result.size() > 1) {
            Collections.sort(result, new Comparator<FeatureRecord>() {
                @Override
                public int compare(final FeatureRecord o1, final FeatureRecord o2) {
                    final int i1 = enabledFeatures.indexOf(o1.featureTag);
                    final int i2 = enabledFeatures.indexOf(o2.featureTag);
                    return (i1 < i2) ? -1 : ((i1 == i2) ? 0 : 1);
                }
            });
        }
        return result;
    }
    
    private boolean containsFeature(final List<FeatureRecord> featureRecords, final String featureTag) {
        for (final FeatureRecord featureRecord : featureRecords) {
            if (featureRecord.featureTag.equals(featureTag)) {
                return true;
            }
        }
        return false;
    }
    
    private void removeFeature(final List<FeatureRecord> featureRecords, final String featureTag) {
        final Iterator<FeatureRecord> iter = featureRecords.iterator();
        while (iter.hasNext()) {
            if (iter.next().featureTag.equals(featureTag)) {
                iter.remove();
            }
        }
    }
    
    private int applyFeature(final FeatureRecord featureRecord, int gid) {
        for (final int lookupListIndex : featureRecord.featureTable.lookupListIndices) {
            final LookupTable lookupTable = this.lookupList[lookupListIndex];
            if (lookupTable.lookupType != 1) {
                GlyphSubstitutionTable.LOG.debug("Skipping GSUB feature '" + featureRecord.featureTag + "' because it requires unsupported lookup table type " + lookupTable.lookupType);
            }
            else {
                gid = this.doLookup(lookupTable, gid);
            }
        }
        return gid;
    }
    
    private int doLookup(final LookupTable lookupTable, final int gid) {
        for (final LookupSubTable lookupSubtable : lookupTable.subTables) {
            final int coverageIndex = lookupSubtable.coverageTable.getCoverageIndex(gid);
            if (coverageIndex >= 0) {
                return lookupSubtable.doSubstitution(gid, coverageIndex);
            }
        }
        return gid;
    }
    
    public int getSubstitution(final int gid, final String[] scriptTags, final List<String> enabledFeatures) {
        if (gid == -1) {
            return -1;
        }
        final Integer cached = this.lookupCache.get(gid);
        if (cached != null) {
            return cached;
        }
        final String scriptTag = this.selectScriptTag(scriptTags);
        final Collection<LangSysTable> langSysTables = this.getLangSysTables(scriptTag);
        final List<FeatureRecord> featureRecords = this.getFeatureRecords(langSysTables, enabledFeatures);
        int sgid = gid;
        for (final FeatureRecord featureRecord : featureRecords) {
            sgid = this.applyFeature(featureRecord, sgid);
        }
        this.lookupCache.put(gid, sgid);
        this.reverseLookup.put(sgid, gid);
        return sgid;
    }
    
    public int getUnsubstitution(final int sgid) {
        final Integer gid = this.reverseLookup.get(sgid);
        if (gid == null) {
            GlyphSubstitutionTable.LOG.warn("Trying to un-substitute a never-before-seen gid: " + sgid);
            return sgid;
        }
        return gid;
    }
    
    RangeRecord readRangeRecord(final TTFDataStream data) throws IOException {
        final RangeRecord rangeRecord = new RangeRecord();
        rangeRecord.startGlyphID = data.readUnsignedShort();
        rangeRecord.endGlyphID = data.readUnsignedShort();
        rangeRecord.startCoverageIndex = data.readUnsignedShort();
        return rangeRecord;
    }
    
    static {
        LOG = LogFactory.getLog(GlyphSubstitutionTable.class);
    }
    
    static class ScriptRecord
    {
        String scriptTag;
        ScriptTable scriptTable;
        
        @Override
        public String toString() {
            return String.format("ScriptRecord[scriptTag=%s]", this.scriptTag);
        }
    }
    
    static class ScriptTable
    {
        LangSysTable defaultLangSysTable;
        LinkedHashMap<String, LangSysTable> langSysTables;
        
        @Override
        public String toString() {
            return String.format("ScriptTable[hasDefault=%s,langSysRecordsCount=%d]", this.defaultLangSysTable != null, this.langSysTables.size());
        }
    }
    
    static class LangSysRecord
    {
        String langSysTag;
        LangSysTable langSysTable;
        
        @Override
        public String toString() {
            return String.format("LangSysRecord[langSysTag=%s]", this.langSysTag);
        }
    }
    
    static class LangSysTable
    {
        int requiredFeatureIndex;
        int[] featureIndices;
        
        @Override
        public String toString() {
            return String.format("LangSysTable[requiredFeatureIndex=%d]", this.requiredFeatureIndex);
        }
    }
    
    static class FeatureRecord
    {
        String featureTag;
        FeatureTable featureTable;
        
        @Override
        public String toString() {
            return String.format("FeatureRecord[featureTag=%s]", this.featureTag);
        }
    }
    
    static class FeatureTable
    {
        int[] lookupListIndices;
        
        @Override
        public String toString() {
            return String.format("FeatureTable[lookupListIndiciesCount=%d]", this.lookupListIndices.length);
        }
    }
    
    static class LookupTable
    {
        int lookupType;
        int lookupFlag;
        int markFilteringSet;
        LookupSubTable[] subTables;
        
        @Override
        public String toString() {
            return String.format("LookupTable[lookupType=%d,lookupFlag=%d,markFilteringSet=%d]", this.lookupType, this.lookupFlag, this.markFilteringSet);
        }
    }
    
    abstract static class LookupSubTable
    {
        int substFormat;
        CoverageTable coverageTable;
        
        abstract int doSubstitution(final int p0, final int p1);
    }
    
    static class LookupTypeSingleSubstFormat1 extends LookupSubTable
    {
        short deltaGlyphID;
        
        @Override
        int doSubstitution(final int gid, final int coverageIndex) {
            return (coverageIndex < 0) ? gid : (gid + this.deltaGlyphID);
        }
        
        @Override
        public String toString() {
            return String.format("LookupTypeSingleSubstFormat1[substFormat=%d,deltaGlyphID=%d]", this.substFormat, this.deltaGlyphID);
        }
    }
    
    static class LookupTypeSingleSubstFormat2 extends LookupSubTable
    {
        int[] substituteGlyphIDs;
        
        @Override
        int doSubstitution(final int gid, final int coverageIndex) {
            return (coverageIndex < 0) ? gid : this.substituteGlyphIDs[coverageIndex];
        }
        
        @Override
        public String toString() {
            return String.format("LookupTypeSingleSubstFormat2[substFormat=%d,substituteGlyphIDs=%s]", this.substFormat, Arrays.toString(this.substituteGlyphIDs));
        }
    }
    
    abstract static class CoverageTable
    {
        int coverageFormat;
        
        abstract int getCoverageIndex(final int p0);
    }
    
    static class CoverageTableFormat1 extends CoverageTable
    {
        int[] glyphArray;
        
        @Override
        int getCoverageIndex(final int gid) {
            return Arrays.binarySearch(this.glyphArray, gid);
        }
        
        @Override
        public String toString() {
            return String.format("CoverageTableFormat1[coverageFormat=%d,glyphArray=%s]", this.coverageFormat, Arrays.toString(this.glyphArray));
        }
    }
    
    static class CoverageTableFormat2 extends CoverageTable
    {
        RangeRecord[] rangeRecords;
        
        @Override
        int getCoverageIndex(final int gid) {
            for (final RangeRecord rangeRecord : this.rangeRecords) {
                if (rangeRecord.startGlyphID <= gid && gid <= rangeRecord.endGlyphID) {
                    return rangeRecord.startCoverageIndex + gid - rangeRecord.startGlyphID;
                }
            }
            return -1;
        }
        
        @Override
        public String toString() {
            return String.format("CoverageTableFormat2[coverageFormat=%d]", this.coverageFormat);
        }
    }
    
    static class RangeRecord
    {
        int startGlyphID;
        int endGlyphID;
        int startCoverageIndex;
        
        @Override
        public String toString() {
            return String.format("RangeRecord[startGlyphID=%d,endGlyphID=%d,startCoverageIndex=%d]", this.startGlyphID, this.endGlyphID, this.startCoverageIndex);
        }
    }
}

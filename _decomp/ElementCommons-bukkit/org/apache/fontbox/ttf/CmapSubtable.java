// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collections;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CmapSubtable implements CmapLookup
{
    private static final Log LOG;
    private static final long LEAD_OFFSET = 55232L;
    private static final long SURROGATE_OFFSET = -56613888L;
    private int platformId;
    private int platformEncodingId;
    private long subTableOffset;
    private int[] glyphIdToCharacterCode;
    private final Map<Integer, List<Integer>> glyphIdToCharacterCodeMultiple;
    private Map<Integer, Integer> characterCodeToGlyphId;
    
    public CmapSubtable() {
        this.glyphIdToCharacterCodeMultiple = new HashMap<Integer, List<Integer>>();
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>();
    }
    
    void initData(final TTFDataStream data) throws IOException {
        this.platformId = data.readUnsignedShort();
        this.platformEncodingId = data.readUnsignedShort();
        this.subTableOffset = data.readUnsignedInt();
    }
    
    void initSubtable(final CmapTable cmap, final int numGlyphs, final TTFDataStream data) throws IOException {
        data.seek(cmap.getOffset() + this.subTableOffset);
        final int subtableFormat = data.readUnsignedShort();
        if (subtableFormat < 8) {
            final long length = data.readUnsignedShort();
            final long version = data.readUnsignedShort();
        }
        else {
            data.readUnsignedShort();
            final long length = data.readUnsignedInt();
            final long version = data.readUnsignedInt();
        }
        switch (subtableFormat) {
            case 0: {
                this.processSubtype0(data);
                break;
            }
            case 2: {
                this.processSubtype2(data, numGlyphs);
                break;
            }
            case 4: {
                this.processSubtype4(data, numGlyphs);
                break;
            }
            case 6: {
                this.processSubtype6(data, numGlyphs);
                break;
            }
            case 8: {
                this.processSubtype8(data, numGlyphs);
                break;
            }
            case 10: {
                this.processSubtype10(data, numGlyphs);
                break;
            }
            case 12: {
                this.processSubtype12(data, numGlyphs);
                break;
            }
            case 13: {
                this.processSubtype13(data, numGlyphs);
                break;
            }
            case 14: {
                this.processSubtype14(data, numGlyphs);
                break;
            }
            default: {
                throw new IOException("Unknown cmap format:" + subtableFormat);
            }
        }
    }
    
    void processSubtype8(final TTFDataStream data, final int numGlyphs) throws IOException {
        final int[] is32 = data.readUnsignedByteArray(8192);
        final long nbGroups = data.readUnsignedInt();
        if (nbGroups > 65536L) {
            throw new IOException("CMap ( Subtype8 ) is invalid");
        }
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(numGlyphs);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        if (numGlyphs == 0) {
            CmapSubtable.LOG.warn("subtable has no glyphs");
            return;
        }
        for (long i = 0L; i < nbGroups; ++i) {
            final long firstCode = data.readUnsignedInt();
            final long endCode = data.readUnsignedInt();
            final long startGlyph = data.readUnsignedInt();
            if (firstCode > endCode || 0L > firstCode) {
                throw new IOException("Range invalid");
            }
            for (long j = firstCode; j <= endCode; ++j) {
                if (j > 2147483647L) {
                    throw new IOException("[Sub Format 8] Invalid character code " + j);
                }
                if ((int)j / 8 >= is32.length) {
                    throw new IOException("[Sub Format 8] Invalid character code " + j);
                }
                int currentCharCode;
                if ((is32[(int)j / 8] & 1 << (int)j % 8) == 0x0) {
                    currentCharCode = (int)j;
                }
                else {
                    final long lead = 55232L + (j >> 10);
                    final long trail = 56320L + (j & 0x3FFL);
                    final long codepoint = (lead << 10) + trail - 56613888L;
                    if (codepoint > 2147483647L) {
                        throw new IOException("[Sub Format 8] Invalid character code " + codepoint);
                    }
                    currentCharCode = (int)codepoint;
                }
                final long glyphIndex = startGlyph + (j - firstCode);
                if (glyphIndex > numGlyphs || glyphIndex > 2147483647L) {
                    throw new IOException("CMap contains an invalid glyph index");
                }
                this.glyphIdToCharacterCode[(int)glyphIndex] = currentCharCode;
                this.characterCodeToGlyphId.put(currentCharCode, (int)glyphIndex);
            }
        }
    }
    
    void processSubtype10(final TTFDataStream data, final int numGlyphs) throws IOException {
        final long startCode = data.readUnsignedInt();
        final long numChars = data.readUnsignedInt();
        if (numChars > 2147483647L) {
            throw new IOException("Invalid number of Characters");
        }
        if (startCode < 0L || startCode > 1114111L || startCode + numChars > 1114111L || (startCode + numChars >= 55296L && startCode + numChars <= 57343L)) {
            throw new IOException("Invalid Characters codes");
        }
    }
    
    void processSubtype12(final TTFDataStream data, final int numGlyphs) throws IOException {
        final long nbGroups = data.readUnsignedInt();
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(numGlyphs);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        if (numGlyphs == 0) {
            CmapSubtable.LOG.warn("subtable has no glyphs");
            return;
        }
        for (long i = 0L; i < nbGroups; ++i) {
            final long firstCode = data.readUnsignedInt();
            final long endCode = data.readUnsignedInt();
            final long startGlyph = data.readUnsignedInt();
            if (firstCode < 0L || firstCode > 1114111L || (firstCode >= 55296L && firstCode <= 57343L)) {
                throw new IOException("Invalid characters codes");
            }
            if ((endCode > 0L && endCode < firstCode) || endCode > 1114111L || (endCode >= 55296L && endCode <= 57343L)) {
                throw new IOException("Invalid characters codes");
            }
            for (long j = 0L; j <= endCode - firstCode; ++j) {
                final long glyphIndex = startGlyph + j;
                if (glyphIndex >= numGlyphs) {
                    CmapSubtable.LOG.warn("Format 12 cmap contains an invalid glyph index");
                    break;
                }
                if (firstCode + j > 1114111L) {
                    CmapSubtable.LOG.warn("Format 12 cmap contains character beyond UCS-4");
                }
                this.glyphIdToCharacterCode[(int)glyphIndex] = (int)(firstCode + j);
                this.characterCodeToGlyphId.put((int)(firstCode + j), (int)glyphIndex);
            }
        }
    }
    
    void processSubtype13(final TTFDataStream data, final int numGlyphs) throws IOException {
        final long nbGroups = data.readUnsignedInt();
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(numGlyphs);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        if (numGlyphs == 0) {
            CmapSubtable.LOG.warn("subtable has no glyphs");
            return;
        }
        for (long i = 0L; i < nbGroups; ++i) {
            final long firstCode = data.readUnsignedInt();
            final long endCode = data.readUnsignedInt();
            final long glyphId = data.readUnsignedInt();
            if (glyphId > numGlyphs) {
                CmapSubtable.LOG.warn("Format 13 cmap contains an invalid glyph index");
                break;
            }
            if (firstCode < 0L || firstCode > 1114111L || (firstCode >= 55296L && firstCode <= 57343L)) {
                throw new IOException("Invalid Characters codes");
            }
            if ((endCode > 0L && endCode < firstCode) || endCode > 1114111L || (endCode >= 55296L && endCode <= 57343L)) {
                throw new IOException("Invalid Characters codes");
            }
            for (long j = 0L; j <= endCode - firstCode; ++j) {
                if (firstCode + j > 2147483647L) {
                    throw new IOException("Character Code greater than Integer.MAX_VALUE");
                }
                if (firstCode + j > 1114111L) {
                    CmapSubtable.LOG.warn("Format 13 cmap contains character beyond UCS-4");
                }
                this.glyphIdToCharacterCode[(int)glyphId] = (int)(firstCode + j);
                this.characterCodeToGlyphId.put((int)(firstCode + j), (int)glyphId);
            }
        }
    }
    
    void processSubtype14(final TTFDataStream data, final int numGlyphs) throws IOException {
        CmapSubtable.LOG.warn("Format 14 cmap table is not supported and will be ignored");
    }
    
    void processSubtype6(final TTFDataStream data, final int numGlyphs) throws IOException {
        final int firstCode = data.readUnsignedShort();
        final int entryCount = data.readUnsignedShort();
        if (entryCount == 0) {
            return;
        }
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        final int[] glyphIdArray = data.readUnsignedShortArray(entryCount);
        int maxGlyphId = 0;
        for (int i = 0; i < entryCount; ++i) {
            maxGlyphId = Math.max(maxGlyphId, glyphIdArray[i]);
            this.characterCodeToGlyphId.put(firstCode + i, glyphIdArray[i]);
        }
        this.buildGlyphIdToCharacterCodeLookup(maxGlyphId);
    }
    
    void processSubtype4(final TTFDataStream data, final int numGlyphs) throws IOException {
        final int segCountX2 = data.readUnsignedShort();
        final int segCount = segCountX2 / 2;
        final int searchRange = data.readUnsignedShort();
        final int entrySelector = data.readUnsignedShort();
        final int rangeShift = data.readUnsignedShort();
        final int[] endCount = data.readUnsignedShortArray(segCount);
        final int reservedPad = data.readUnsignedShort();
        final int[] startCount = data.readUnsignedShortArray(segCount);
        final int[] idDelta = data.readUnsignedShortArray(segCount);
        final long idRangeOffsetPosition = data.getCurrentPosition();
        final int[] idRangeOffset = data.readUnsignedShortArray(segCount);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        int maxGlyphId = 0;
        for (int i = 0; i < segCount; ++i) {
            final int start = startCount[i];
            final int end = endCount[i];
            final int delta = idDelta[i];
            final int rangeOffset = idRangeOffset[i];
            final long segmentRangeOffset = idRangeOffsetPosition + i * 2 + rangeOffset;
            if (start != 65535 && end != 65535) {
                for (int j = start; j <= end; ++j) {
                    if (rangeOffset == 0) {
                        final int glyphid = j + delta & 0xFFFF;
                        maxGlyphId = Math.max(glyphid, maxGlyphId);
                        this.characterCodeToGlyphId.put(j, glyphid);
                    }
                    else {
                        final long glyphOffset = segmentRangeOffset + (j - start) * 2;
                        data.seek(glyphOffset);
                        int glyphIndex = data.readUnsignedShort();
                        if (glyphIndex != 0) {
                            glyphIndex = (glyphIndex + delta & 0xFFFF);
                            maxGlyphId = Math.max(glyphIndex, maxGlyphId);
                            this.characterCodeToGlyphId.put(j, glyphIndex);
                        }
                    }
                }
            }
        }
        if (this.characterCodeToGlyphId.isEmpty()) {
            CmapSubtable.LOG.warn("cmap format 4 subtable is empty");
            return;
        }
        this.buildGlyphIdToCharacterCodeLookup(maxGlyphId);
    }
    
    private void buildGlyphIdToCharacterCodeLookup(final int maxGlyphId) {
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(maxGlyphId + 1);
        for (final Map.Entry<Integer, Integer> entry : this.characterCodeToGlyphId.entrySet()) {
            if (this.glyphIdToCharacterCode[entry.getValue()] == -1) {
                this.glyphIdToCharacterCode[entry.getValue()] = entry.getKey();
            }
            else {
                List<Integer> mappedValues = this.glyphIdToCharacterCodeMultiple.get(entry.getValue());
                if (mappedValues == null) {
                    mappedValues = new ArrayList<Integer>();
                    this.glyphIdToCharacterCodeMultiple.put(entry.getValue(), mappedValues);
                    mappedValues.add(this.glyphIdToCharacterCode[entry.getValue()]);
                    this.glyphIdToCharacterCode[entry.getValue()] = Integer.MIN_VALUE;
                }
                mappedValues.add(entry.getKey());
            }
        }
    }
    
    void processSubtype2(final TTFDataStream data, final int numGlyphs) throws IOException {
        final int[] subHeaderKeys = new int[256];
        int maxSubHeaderIndex = 0;
        for (int i = 0; i < 256; ++i) {
            subHeaderKeys[i] = data.readUnsignedShort();
            maxSubHeaderIndex = Math.max(maxSubHeaderIndex, subHeaderKeys[i] / 8);
        }
        final SubHeader[] subHeaders = new SubHeader[maxSubHeaderIndex + 1];
        for (int j = 0; j <= maxSubHeaderIndex; ++j) {
            final int firstCode = data.readUnsignedShort();
            final int entryCount = data.readUnsignedShort();
            final short idDelta = data.readSignedShort();
            final int idRangeOffset = data.readUnsignedShort() - (maxSubHeaderIndex + 1 - j - 1) * 8 - 2;
            subHeaders[j] = new SubHeader(firstCode, entryCount, idDelta, idRangeOffset);
        }
        final long startGlyphIndexOffset = data.getCurrentPosition();
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(numGlyphs);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(numGlyphs);
        if (numGlyphs == 0) {
            CmapSubtable.LOG.warn("subtable has no glyphs");
            return;
        }
        for (int k = 0; k <= maxSubHeaderIndex; ++k) {
            final SubHeader sh = subHeaders[k];
            final int firstCode2 = sh.getFirstCode();
            final int idRangeOffset2 = sh.getIdRangeOffset();
            final int idDelta2 = sh.getIdDelta();
            final int entryCount2 = sh.getEntryCount();
            data.seek(startGlyphIndexOffset + idRangeOffset2);
            for (int l = 0; l < entryCount2; ++l) {
                int charCode = k;
                charCode = (charCode << 8) + (firstCode2 + l);
                int p = data.readUnsignedShort();
                if (p > 0) {
                    p = (p + idDelta2) % 65536;
                    if (p < 0) {
                        p += 65536;
                    }
                }
                if (p >= numGlyphs) {
                    CmapSubtable.LOG.warn("glyphId " + p + " for charcode " + charCode + " ignored, numGlyphs is " + numGlyphs);
                }
                else {
                    this.glyphIdToCharacterCode[p] = charCode;
                    this.characterCodeToGlyphId.put(charCode, p);
                }
            }
        }
    }
    
    void processSubtype0(final TTFDataStream data) throws IOException {
        final byte[] glyphMapping = data.read(256);
        this.glyphIdToCharacterCode = this.newGlyphIdToCharacterCode(256);
        this.characterCodeToGlyphId = new HashMap<Integer, Integer>(glyphMapping.length);
        for (int i = 0; i < glyphMapping.length; ++i) {
            final int glyphIndex = glyphMapping[i] & 0xFF;
            this.glyphIdToCharacterCode[glyphIndex] = i;
            this.characterCodeToGlyphId.put(i, glyphIndex);
        }
    }
    
    private int[] newGlyphIdToCharacterCode(final int size) {
        final int[] gidToCode = new int[size];
        Arrays.fill(gidToCode, -1);
        return gidToCode;
    }
    
    public int getPlatformEncodingId() {
        return this.platformEncodingId;
    }
    
    public void setPlatformEncodingId(final int platformEncodingIdValue) {
        this.platformEncodingId = platformEncodingIdValue;
    }
    
    public int getPlatformId() {
        return this.platformId;
    }
    
    public void setPlatformId(final int platformIdValue) {
        this.platformId = platformIdValue;
    }
    
    @Override
    public int getGlyphId(final int characterCode) {
        final Integer glyphId = this.characterCodeToGlyphId.get(characterCode);
        return (glyphId == null) ? 0 : glyphId;
    }
    
    @Deprecated
    public Integer getCharacterCode(final int gid) {
        final int code = this.getCharCode(gid);
        if (code == -1) {
            return null;
        }
        if (code == Integer.MIN_VALUE) {
            final List<Integer> mappedValues = this.glyphIdToCharacterCodeMultiple.get(gid);
            if (mappedValues != null) {
                return mappedValues.get(0);
            }
        }
        return code;
    }
    
    private int getCharCode(final int gid) {
        if (gid < 0 || gid >= this.glyphIdToCharacterCode.length) {
            return -1;
        }
        return this.glyphIdToCharacterCode[gid];
    }
    
    @Override
    public List<Integer> getCharCodes(final int gid) {
        final int code = this.getCharCode(gid);
        if (code == -1) {
            return null;
        }
        List<Integer> codes = null;
        if (code == Integer.MIN_VALUE) {
            final List<Integer> mappedValues = this.glyphIdToCharacterCodeMultiple.get(gid);
            if (mappedValues != null) {
                codes = new ArrayList<Integer>(mappedValues);
                Collections.sort(codes);
            }
        }
        else {
            codes = new ArrayList<Integer>(1);
            codes.add(code);
        }
        return codes;
    }
    
    @Override
    public String toString() {
        return "{" + this.getPlatformId() + " " + this.getPlatformEncodingId() + "}";
    }
    
    static {
        LOG = LogFactory.getLog(CmapSubtable.class);
    }
    
    private static class SubHeader
    {
        private final int firstCode;
        private final int entryCount;
        private final short idDelta;
        private final int idRangeOffset;
        
        private SubHeader(final int firstCodeValue, final int entryCountValue, final short idDeltaValue, final int idRangeOffsetValue) {
            this.firstCode = firstCodeValue;
            this.entryCount = entryCountValue;
            this.idDelta = idDeltaValue;
            this.idRangeOffset = idRangeOffsetValue;
        }
        
        private int getFirstCode() {
            return this.firstCode;
        }
        
        private int getEntryCount() {
            return this.entryCount;
        }
        
        private short getIdDelta() {
            return this.idDelta;
        }
        
        private int getIdRangeOffset() {
            return this.idRangeOffset;
        }
    }
}

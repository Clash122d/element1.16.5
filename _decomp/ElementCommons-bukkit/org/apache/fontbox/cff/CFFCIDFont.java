// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.fontbox.type1.Type1CharStringReader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.List;

public class CFFCIDFont extends CFFFont
{
    private String registry;
    private String ordering;
    private int supplement;
    private List<Map<String, Object>> fontDictionaries;
    private List<Map<String, Object>> privateDictionaries;
    private FDSelect fdSelect;
    private final Map<Integer, CIDKeyedType2CharString> charStringCache;
    private final PrivateType1CharStringReader reader;
    
    public CFFCIDFont() {
        this.fontDictionaries = new LinkedList<Map<String, Object>>();
        this.privateDictionaries = new LinkedList<Map<String, Object>>();
        this.charStringCache = new ConcurrentHashMap<Integer, CIDKeyedType2CharString>();
        this.reader = new PrivateType1CharStringReader();
    }
    
    public String getRegistry() {
        return this.registry;
    }
    
    void setRegistry(final String registry) {
        this.registry = registry;
    }
    
    public String getOrdering() {
        return this.ordering;
    }
    
    void setOrdering(final String ordering) {
        this.ordering = ordering;
    }
    
    public int getSupplement() {
        return this.supplement;
    }
    
    void setSupplement(final int supplement) {
        this.supplement = supplement;
    }
    
    public List<Map<String, Object>> getFontDicts() {
        return this.fontDictionaries;
    }
    
    void setFontDict(final List<Map<String, Object>> fontDict) {
        this.fontDictionaries = fontDict;
    }
    
    public List<Map<String, Object>> getPrivDicts() {
        return this.privateDictionaries;
    }
    
    void setPrivDict(final List<Map<String, Object>> privDict) {
        this.privateDictionaries = privDict;
    }
    
    public FDSelect getFdSelect() {
        return this.fdSelect;
    }
    
    void setFdSelect(final FDSelect fdSelect) {
        this.fdSelect = fdSelect;
    }
    
    private int getDefaultWidthX(final int gid) {
        final int fdArrayIndex = this.fdSelect.getFDIndex(gid);
        if (fdArrayIndex == -1) {
            return 1000;
        }
        final Map<String, Object> privDict = this.privateDictionaries.get(fdArrayIndex);
        return privDict.containsKey("defaultWidthX") ? privDict.get("defaultWidthX").intValue() : 1000;
    }
    
    private int getNominalWidthX(final int gid) {
        final int fdArrayIndex = this.fdSelect.getFDIndex(gid);
        if (fdArrayIndex == -1) {
            return 0;
        }
        final Map<String, Object> privDict = this.privateDictionaries.get(fdArrayIndex);
        return privDict.containsKey("nominalWidthX") ? privDict.get("nominalWidthX").intValue() : 0;
    }
    
    private byte[][] getLocalSubrIndex(final int gid) {
        final int fdArrayIndex = this.fdSelect.getFDIndex(gid);
        if (fdArrayIndex == -1) {
            return null;
        }
        final Map<String, Object> privDict = this.privateDictionaries.get(fdArrayIndex);
        return privDict.get("Subrs");
    }
    
    @Override
    public CIDKeyedType2CharString getType2CharString(final int cid) throws IOException {
        CIDKeyedType2CharString type2 = this.charStringCache.get(cid);
        if (type2 == null) {
            final int gid = this.charset.getGIDForCID(cid);
            byte[] bytes = this.charStrings[gid];
            if (bytes == null) {
                bytes = this.charStrings[0];
            }
            final Type2CharStringParser parser = new Type2CharStringParser(this.fontName, cid);
            final List<Object> type2seq = parser.parse(bytes, this.globalSubrIndex, this.getLocalSubrIndex(gid));
            type2 = new CIDKeyedType2CharString(this.reader, this.fontName, cid, gid, type2seq, this.getDefaultWidthX(gid), this.getNominalWidthX(gid));
            this.charStringCache.put(cid, type2);
        }
        return type2;
    }
    
    @Override
    public List<Number> getFontMatrix() {
        return this.topDict.get("FontMatrix");
    }
    
    @Override
    public GeneralPath getPath(final String selector) throws IOException {
        final int cid = this.selectorToCID(selector);
        return this.getType2CharString(cid).getPath();
    }
    
    @Override
    public float getWidth(final String selector) throws IOException {
        final int cid = this.selectorToCID(selector);
        return (float)this.getType2CharString(cid).getWidth();
    }
    
    @Override
    public boolean hasGlyph(final String selector) throws IOException {
        final int cid = this.selectorToCID(selector);
        return cid != 0;
    }
    
    private int selectorToCID(final String selector) {
        if (!selector.startsWith("\\")) {
            throw new IllegalArgumentException("Invalid selector");
        }
        return Integer.parseInt(selector.substring(1));
    }
    
    private class PrivateType1CharStringReader implements Type1CharStringReader
    {
        @Override
        public Type1CharString getType1CharString(final String name) throws IOException {
            return CFFCIDFont.this.getType2CharString(0);
        }
    }
}

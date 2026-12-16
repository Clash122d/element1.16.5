// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import org.apache.fontbox.encoding.Encoding;
import org.apache.fontbox.type1.Type1CharStringReader;
import java.util.List;
import java.io.IOException;
import java.awt.geom.GeneralPath;
import java.util.concurrent.ConcurrentHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.fontbox.EncodedFont;

public class CFFType1Font extends CFFFont implements EncodedFont
{
    private final Map<String, Object> privateDict;
    private CFFEncoding encoding;
    private final Map<Integer, Type2CharString> charStringCache;
    private final PrivateType1CharStringReader reader;
    
    public CFFType1Font() {
        this.privateDict = new LinkedHashMap<String, Object>();
        this.charStringCache = new ConcurrentHashMap<Integer, Type2CharString>();
        this.reader = new PrivateType1CharStringReader();
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        return this.getType1CharString(name).getPath();
    }
    
    @Override
    public float getWidth(final String name) throws IOException {
        return (float)this.getType1CharString(name).getWidth();
    }
    
    @Override
    public boolean hasGlyph(final String name) {
        final int sid = this.charset.getSID(name);
        final int gid = this.charset.getGIDForSID(sid);
        return gid != 0;
    }
    
    @Override
    public List<Number> getFontMatrix() {
        return this.topDict.get("FontMatrix");
    }
    
    public Type1CharString getType1CharString(final String name) throws IOException {
        final int gid = this.nameToGID(name);
        return this.getType2CharString(gid, name);
    }
    
    public int nameToGID(final String name) {
        final int sid = this.charset.getSID(name);
        return this.charset.getGIDForSID(sid);
    }
    
    @Override
    public Type2CharString getType2CharString(final int gid) throws IOException {
        final String name = "GID+" + gid;
        return this.getType2CharString(gid, name);
    }
    
    private Type2CharString getType2CharString(final int gid, final String name) throws IOException {
        Type2CharString type2 = this.charStringCache.get(gid);
        if (type2 == null) {
            byte[] bytes = null;
            if (gid < this.charStrings.length) {
                bytes = this.charStrings[gid];
            }
            if (bytes == null) {
                bytes = this.charStrings[0];
            }
            final Type2CharStringParser parser = new Type2CharStringParser(this.fontName, name);
            final List<Object> type2seq = parser.parse(bytes, this.globalSubrIndex, this.getLocalSubrIndex());
            type2 = new Type2CharString(this.reader, this.fontName, name, gid, type2seq, this.getDefaultWidthX(), this.getNominalWidthX());
            this.charStringCache.put(gid, type2);
        }
        return type2;
    }
    
    public Map<String, Object> getPrivateDict() {
        return this.privateDict;
    }
    
    void addToPrivateDict(final String name, final Object value) {
        if (value != null) {
            this.privateDict.put(name, value);
        }
    }
    
    @Override
    public CFFEncoding getEncoding() {
        return this.encoding;
    }
    
    void setEncoding(final CFFEncoding encoding) {
        this.encoding = encoding;
    }
    
    private byte[][] getLocalSubrIndex() {
        return this.privateDict.get("Subrs");
    }
    
    private Object getProperty(final String name) {
        final Object topDictValue = this.topDict.get(name);
        if (topDictValue != null) {
            return topDictValue;
        }
        final Object privateDictValue = this.privateDict.get(name);
        if (privateDictValue != null) {
            return privateDictValue;
        }
        return null;
    }
    
    private int getDefaultWidthX() {
        final Number num = (Number)this.getProperty("defaultWidthX");
        if (num == null) {
            return 1000;
        }
        return num.intValue();
    }
    
    private int getNominalWidthX() {
        final Number num = (Number)this.getProperty("nominalWidthX");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
    
    private class PrivateType1CharStringReader implements Type1CharStringReader
    {
        @Override
        public Type1CharString getType1CharString(final String name) throws IOException {
            return CFFType1Font.this.getType1CharString(name);
        }
    }
}

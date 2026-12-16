// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.io.IOException;
import java.util.Arrays;
import org.apache.fontbox.util.BoundingBox;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.fontbox.FontBoxFont;

public abstract class CFFFont implements FontBoxFont
{
    protected String fontName;
    protected final Map<String, Object> topDict;
    protected CFFCharset charset;
    protected byte[][] charStrings;
    protected byte[][] globalSubrIndex;
    private CFFParser.ByteSource source;
    
    public CFFFont() {
        this.topDict = new LinkedHashMap<String, Object>();
    }
    
    @Override
    public String getName() {
        return this.fontName;
    }
    
    void setName(final String name) {
        this.fontName = name;
    }
    
    public void addValueToTopDict(final String name, final Object value) {
        if (value != null) {
            this.topDict.put(name, value);
        }
    }
    
    public Map<String, Object> getTopDict() {
        return this.topDict;
    }
    
    @Override
    public abstract List<Number> getFontMatrix();
    
    @Override
    public BoundingBox getFontBBox() {
        final List<Number> numbers = this.topDict.get("FontBBox");
        return new BoundingBox(numbers);
    }
    
    public CFFCharset getCharset() {
        return this.charset;
    }
    
    void setCharset(final CFFCharset charset) {
        this.charset = charset;
    }
    
    public final List<byte[]> getCharStringBytes() {
        return Arrays.asList(this.charStrings);
    }
    
    final void setData(final CFFParser.ByteSource source) {
        this.source = source;
    }
    
    public byte[] getData() throws IOException {
        return this.source.getBytes();
    }
    
    public int getNumCharStrings() {
        return this.charStrings.length;
    }
    
    void setGlobalSubrIndex(final byte[][] globalSubrIndexValue) {
        this.globalSubrIndex = globalSubrIndexValue;
    }
    
    public List<byte[]> getGlobalSubrIndex() {
        return Arrays.asList(this.globalSubrIndex);
    }
    
    public abstract Type2CharString getType2CharString(final int p0) throws IOException;
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[name=" + this.fontName + ", topDict=" + this.topDict + ", charset=" + this.charset + ", charStrings=" + Arrays.deepToString(this.charStrings) + "]";
    }
}

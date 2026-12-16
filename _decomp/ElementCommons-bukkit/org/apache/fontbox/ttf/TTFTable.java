// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.IOException;

public class TTFTable
{
    private String tag;
    private long checkSum;
    private long offset;
    private long length;
    protected boolean initialized;
    protected final TrueTypeFont font;
    
    TTFTable(final TrueTypeFont font) {
        this.font = font;
    }
    
    public long getCheckSum() {
        return this.checkSum;
    }
    
    void setCheckSum(final long checkSumValue) {
        this.checkSum = checkSumValue;
    }
    
    public long getLength() {
        return this.length;
    }
    
    void setLength(final long lengthValue) {
        this.length = lengthValue;
    }
    
    public long getOffset() {
        return this.offset;
    }
    
    void setOffset(final long offsetValue) {
        this.offset = offsetValue;
    }
    
    public String getTag() {
        return this.tag;
    }
    
    void setTag(final String tagValue) {
        this.tag = tagValue;
    }
    
    public boolean getInitialized() {
        return this.initialized;
    }
    
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
    }
}

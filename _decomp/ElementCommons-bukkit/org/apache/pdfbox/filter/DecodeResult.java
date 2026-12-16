// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import org.apache.pdfbox.pdmodel.graphics.color.PDJPXColorSpace;
import org.apache.pdfbox.cos.COSDictionary;

public final class DecodeResult
{
    public static final DecodeResult DEFAULT;
    private final COSDictionary parameters;
    private PDJPXColorSpace colorSpace;
    
    DecodeResult(final COSDictionary parameters) {
        this.parameters = parameters;
    }
    
    DecodeResult(final COSDictionary parameters, final PDJPXColorSpace colorSpace) {
        this.parameters = parameters;
        this.colorSpace = colorSpace;
    }
    
    public COSDictionary getParameters() {
        return this.parameters;
    }
    
    public PDJPXColorSpace getJPXColorSpace() {
        return this.colorSpace;
    }
    
    void setColorSpace(final PDJPXColorSpace colorSpace) {
        this.colorSpace = colorSpace;
    }
    
    static {
        DEFAULT = new DecodeResult(new COSDictionary());
    }
}

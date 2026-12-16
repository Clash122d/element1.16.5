// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.rasterizer;

public class SVGConverterException extends Exception
{
    protected String errorCode;
    protected Object[] errorInfo;
    protected boolean isFatal;
    
    public SVGConverterException(final String errorCode) {
        this(errorCode, null, false);
    }
    
    public SVGConverterException(final String errorCode, final Object[] errorInfo) {
        this(errorCode, errorInfo, false);
    }
    
    public SVGConverterException(final String errorCode, final Object[] errorInfo, final boolean isFatal) {
        this.errorCode = errorCode;
        this.errorInfo = errorInfo;
        this.isFatal = isFatal;
    }
    
    public SVGConverterException(final String errorCode, final boolean isFatal) {
        this(errorCode, null, isFatal);
    }
    
    public boolean isFatal() {
        return this.isFatal;
    }
    
    @Override
    public String getMessage() {
        return Messages.formatMessage(this.errorCode, this.errorInfo);
    }
    
    public String getErrorCode() {
        return this.errorCode;
    }
}

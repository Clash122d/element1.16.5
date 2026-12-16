// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import java.io.Serializable;

public class ErrorReportConfiguration implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final int DEFAULT_MAX_ERROR_TOKEN_LENGTH = 256;
    public static final int DEFAULT_MAX_RAW_CONTENT_LENGTH = 500;
    protected final int _maxErrorTokenLength;
    protected final int _maxRawContentLength;
    private static ErrorReportConfiguration DEFAULT;
    
    public static void overrideDefaultErrorReportConfiguration(final ErrorReportConfiguration errorReportConfiguration) {
        if (errorReportConfiguration == null) {
            ErrorReportConfiguration.DEFAULT = new ErrorReportConfiguration(256, 500);
        }
        else {
            ErrorReportConfiguration.DEFAULT = errorReportConfiguration;
        }
    }
    
    protected ErrorReportConfiguration(final int maxErrorTokenLength, final int maxRawContentLength) {
        this._maxErrorTokenLength = maxErrorTokenLength;
        this._maxRawContentLength = maxRawContentLength;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static ErrorReportConfiguration defaults() {
        return ErrorReportConfiguration.DEFAULT;
    }
    
    public Builder rebuild() {
        return new Builder(this);
    }
    
    public int getMaxErrorTokenLength() {
        return this._maxErrorTokenLength;
    }
    
    public int getMaxRawContentLength() {
        return this._maxRawContentLength;
    }
    
    static void validateMaxErrorTokenLength(final int maxErrorTokenLength) throws IllegalArgumentException {
        if (maxErrorTokenLength < 0) {
            throw new IllegalArgumentException(String.format("Value of maxErrorTokenLength (%d) cannot be negative", maxErrorTokenLength));
        }
    }
    
    static void validateMaxRawContentLength(final int maxRawContentLength) {
        if (maxRawContentLength < 0) {
            throw new IllegalArgumentException(String.format("Value of maxRawContentLength (%d) cannot be negative", maxRawContentLength));
        }
    }
    
    static {
        ErrorReportConfiguration.DEFAULT = new ErrorReportConfiguration(256, 500);
    }
    
    public static final class Builder
    {
        private int maxErrorTokenLength;
        private int maxRawContentLength;
        
        public Builder maxErrorTokenLength(final int maxErrorTokenLength) {
            ErrorReportConfiguration.validateMaxErrorTokenLength(maxErrorTokenLength);
            this.maxErrorTokenLength = maxErrorTokenLength;
            return this;
        }
        
        public Builder maxRawContentLength(final int maxRawContentLength) {
            ErrorReportConfiguration.validateMaxRawContentLength(maxRawContentLength);
            this.maxRawContentLength = maxRawContentLength;
            return this;
        }
        
        Builder() {
            this(256, 500);
        }
        
        Builder(final int maxErrorTokenLength, final int maxRawContentLength) {
            this.maxErrorTokenLength = maxErrorTokenLength;
            this.maxRawContentLength = maxRawContentLength;
        }
        
        Builder(final ErrorReportConfiguration src) {
            this.maxErrorTokenLength = src._maxErrorTokenLength;
            this.maxRawContentLength = src._maxRawContentLength;
        }
        
        public ErrorReportConfiguration build() {
            return new ErrorReportConfiguration(this.maxErrorTokenLength, this.maxRawContentLength);
        }
    }
}

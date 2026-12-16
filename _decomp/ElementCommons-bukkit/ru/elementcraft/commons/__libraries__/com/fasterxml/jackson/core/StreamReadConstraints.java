// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamConstraintsException;
import java.io.Serializable;

public class StreamReadConstraints implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final int DEFAULT_MAX_DEPTH = 1000;
    public static final long DEFAULT_MAX_DOC_LEN = -1L;
    public static final long DEFAULT_MAX_TOKEN_COUNT = -1L;
    public static final int DEFAULT_MAX_NUM_LEN = 1000;
    public static final int DEFAULT_MAX_STRING_LEN = 20000000;
    public static final int DEFAULT_MAX_NAME_LEN = 50000;
    private static final int MAX_BIGINT_SCALE_MAGNITUDE = 100000;
    protected final int _maxNestingDepth;
    protected final long _maxDocLen;
    protected final long _maxTokenCount;
    protected final int _maxNumLen;
    protected final int _maxStringLen;
    protected final int _maxNameLen;
    private static StreamReadConstraints DEFAULT;
    
    public static void overrideDefaultStreamReadConstraints(final StreamReadConstraints streamReadConstraints) {
        if (streamReadConstraints == null) {
            StreamReadConstraints.DEFAULT = new StreamReadConstraints(1000, -1L, 1000, 20000000);
        }
        else {
            StreamReadConstraints.DEFAULT = streamReadConstraints;
        }
    }
    
    @Deprecated
    protected StreamReadConstraints(final int maxNestingDepth, final long maxDocLen, final int maxNumLen, final int maxStringLen) {
        this(maxNestingDepth, maxDocLen, maxNumLen, maxStringLen, 50000, -1L);
    }
    
    @Deprecated
    protected StreamReadConstraints(final int maxNestingDepth, final long maxDocLen, final int maxNumLen, final int maxStringLen, final int maxNameLen) {
        this(maxNestingDepth, maxDocLen, maxNumLen, maxStringLen, maxNameLen, -1L);
    }
    
    protected StreamReadConstraints(final int maxNestingDepth, final long maxDocLen, final int maxNumLen, final int maxStringLen, final int maxNameLen, final long maxTokenCount) {
        this._maxNestingDepth = maxNestingDepth;
        this._maxDocLen = maxDocLen;
        this._maxNumLen = maxNumLen;
        this._maxStringLen = maxStringLen;
        this._maxNameLen = maxNameLen;
        this._maxTokenCount = maxTokenCount;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static StreamReadConstraints defaults() {
        return StreamReadConstraints.DEFAULT;
    }
    
    public Builder rebuild() {
        return new Builder(this);
    }
    
    public int getMaxNestingDepth() {
        return this._maxNestingDepth;
    }
    
    public long getMaxDocumentLength() {
        return this._maxDocLen;
    }
    
    public boolean hasMaxDocumentLength() {
        return this._maxDocLen > 0L;
    }
    
    public long getMaxTokenCount() {
        return this._maxTokenCount;
    }
    
    public boolean hasMaxTokenCount() {
        return this._maxTokenCount > 0L;
    }
    
    public int getMaxNumberLength() {
        return this._maxNumLen;
    }
    
    public int getMaxStringLength() {
        return this._maxStringLen;
    }
    
    public int getMaxNameLength() {
        return this._maxNameLen;
    }
    
    public void validateNestingDepth(final int depth) throws StreamConstraintsException {
        if (depth > this._maxNestingDepth) {
            throw this._constructException("Document nesting depth (%d) exceeds the maximum allowed (%d, from %s)", depth, this._maxNestingDepth, this._constrainRef("getMaxNestingDepth"));
        }
    }
    
    public void validateDocumentLength(final long len) throws StreamConstraintsException {
        if (len > this._maxDocLen && this._maxDocLen > 0L) {
            throw this._constructException("Document length (%d) exceeds the maximum allowed (%d, from %s)", len, this._maxDocLen, this._constrainRef("getMaxDocumentLength"));
        }
    }
    
    public void validateTokenCount(final long count) throws StreamConstraintsException {
        if (count > this._maxTokenCount) {
            throw this._constructException("Token count (%d) exceeds the maximum allowed (%d, from %s)", count, this._maxTokenCount, this._constrainRef("getMaxTokenCount"));
        }
    }
    
    public void validateFPLength(final int length) throws StreamConstraintsException {
        if (length > this._maxNumLen) {
            throw this._constructException("Number value length (%d) exceeds the maximum allowed (%d, from %s)", length, this._maxNumLen, this._constrainRef("getMaxNumberLength"));
        }
    }
    
    public void validateIntegerLength(final int length) throws StreamConstraintsException {
        if (length > this._maxNumLen) {
            throw this._constructException("Number value length (%d) exceeds the maximum allowed (%d, from %s)", length, this._maxNumLen, this._constrainRef("getMaxNumberLength"));
        }
    }
    
    public void validateStringLength(final int length) throws StreamConstraintsException {
        if (length > this._maxStringLen) {
            throw this._constructException("String value length (%d) exceeds the maximum allowed (%d, from %s)", length, this._maxStringLen, this._constrainRef("getMaxStringLength"));
        }
    }
    
    public void validateNameLength(final int length) throws StreamConstraintsException {
        if (length > this._maxNameLen) {
            throw this._constructException("Name length (%d) exceeds the maximum allowed (%d, from %s)", length, this._maxNameLen, this._constrainRef("getMaxNameLength"));
        }
    }
    
    public void validateBigIntegerScale(final int scale) throws StreamConstraintsException {
        final int absScale = Math.abs(scale);
        final int limit = 100000;
        if (absScale > 100000) {
            throw this._constructException("BigDecimal scale (%d) magnitude exceeds the maximum allowed (%d)", scale, 100000);
        }
    }
    
    protected StreamConstraintsException _constructException(final String msgTemplate, final Object... args) throws StreamConstraintsException {
        throw new StreamConstraintsException(String.format(msgTemplate, args));
    }
    
    protected String _constrainRef(final String method) {
        return "`StreamReadConstraints." + method + "()`";
    }
    
    static {
        StreamReadConstraints.DEFAULT = new StreamReadConstraints(1000, -1L, 1000, 20000000, 50000);
    }
    
    public static final class Builder
    {
        private long maxDocLen;
        private long maxTokenCount;
        private int maxNestingDepth;
        private int maxNumLen;
        private int maxStringLen;
        private int maxNameLen;
        
        public Builder maxNestingDepth(final int maxNestingDepth) {
            if (maxNestingDepth < 0) {
                throw new IllegalArgumentException("Cannot set maxNestingDepth to a negative value");
            }
            this.maxNestingDepth = maxNestingDepth;
            return this;
        }
        
        public Builder maxDocumentLength(long maxDocLen) {
            if (maxDocLen <= 0L) {
                maxDocLen = -1L;
            }
            this.maxDocLen = maxDocLen;
            return this;
        }
        
        public Builder maxTokenCount(long maxTokenCount) {
            if (maxTokenCount <= 0L) {
                maxTokenCount = -1L;
            }
            this.maxTokenCount = maxTokenCount;
            return this;
        }
        
        public Builder maxNumberLength(final int maxNumLen) {
            if (maxNumLen < 0) {
                throw new IllegalArgumentException("Cannot set maxNumberLength to a negative value");
            }
            this.maxNumLen = maxNumLen;
            return this;
        }
        
        public Builder maxStringLength(final int maxStringLen) {
            if (maxStringLen < 0) {
                throw new IllegalArgumentException("Cannot set maxStringLen to a negative value");
            }
            this.maxStringLen = maxStringLen;
            return this;
        }
        
        public Builder maxNameLength(final int maxNameLen) {
            if (maxNameLen < 0) {
                throw new IllegalArgumentException("Cannot set maxNameLen to a negative value");
            }
            this.maxNameLen = maxNameLen;
            return this;
        }
        
        Builder() {
            this(1000, -1L, -1L, 1000, 20000000, 50000);
        }
        
        Builder(final int maxNestingDepth, final long maxDocLen, final long maxTokenCount, final int maxNumLen, final int maxStringLen, final int maxNameLen) {
            this.maxNestingDepth = maxNestingDepth;
            this.maxDocLen = maxDocLen;
            this.maxTokenCount = maxTokenCount;
            this.maxNumLen = maxNumLen;
            this.maxStringLen = maxStringLen;
            this.maxNameLen = maxNameLen;
        }
        
        Builder(final StreamReadConstraints src) {
            this.maxNestingDepth = src._maxNestingDepth;
            this.maxDocLen = src._maxDocLen;
            this.maxTokenCount = src._maxTokenCount;
            this.maxNumLen = src._maxNumLen;
            this.maxStringLen = src._maxStringLen;
            this.maxNameLen = src._maxNameLen;
        }
        
        public StreamReadConstraints build() {
            return new StreamReadConstraints(this.maxNestingDepth, this.maxDocLen, this.maxNumLen, this.maxStringLen, this.maxNameLen, this.maxTokenCount);
        }
    }
}

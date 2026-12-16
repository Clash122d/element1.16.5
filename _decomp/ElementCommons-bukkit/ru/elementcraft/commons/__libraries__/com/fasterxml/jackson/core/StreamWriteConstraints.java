// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamConstraintsException;
import java.io.Serializable;

public class StreamWriteConstraints implements Serializable
{
    private static final long serialVersionUID = 1L;
    public static final int DEFAULT_MAX_DEPTH = 1000;
    protected final int _maxNestingDepth;
    private static StreamWriteConstraints DEFAULT;
    
    public static void overrideDefaultStreamWriteConstraints(final StreamWriteConstraints streamWriteConstraints) {
        if (streamWriteConstraints == null) {
            StreamWriteConstraints.DEFAULT = new StreamWriteConstraints(1000);
        }
        else {
            StreamWriteConstraints.DEFAULT = streamWriteConstraints;
        }
    }
    
    protected StreamWriteConstraints(final int maxNestingDepth) {
        this._maxNestingDepth = maxNestingDepth;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static StreamWriteConstraints defaults() {
        return StreamWriteConstraints.DEFAULT;
    }
    
    public Builder rebuild() {
        return new Builder(this);
    }
    
    public int getMaxNestingDepth() {
        return this._maxNestingDepth;
    }
    
    public void validateNestingDepth(final int depth) throws StreamConstraintsException {
        if (depth > this._maxNestingDepth) {
            throw this._constructException("Document nesting depth (%d) exceeds the maximum allowed (%d, from %s)", depth, this._maxNestingDepth, this._constrainRef("getMaxNestingDepth"));
        }
    }
    
    protected StreamConstraintsException _constructException(final String msgTemplate, final Object... args) throws StreamConstraintsException {
        throw new StreamConstraintsException(String.format(msgTemplate, args));
    }
    
    protected String _constrainRef(final String method) {
        return "`StreamWriteConstraints." + method + "()`";
    }
    
    static {
        StreamWriteConstraints.DEFAULT = new StreamWriteConstraints(1000);
    }
    
    public static final class Builder
    {
        private int maxNestingDepth;
        
        public Builder maxNestingDepth(final int maxNestingDepth) {
            if (maxNestingDepth < 0) {
                throw new IllegalArgumentException("Cannot set maxNestingDepth to a negative value");
            }
            this.maxNestingDepth = maxNestingDepth;
            return this;
        }
        
        Builder() {
            this(1000);
        }
        
        Builder(final int maxNestingDepth) {
            this.maxNestingDepth = maxNestingDepth;
        }
        
        Builder(final StreamWriteConstraints src) {
            this.maxNestingDepth = src._maxNestingDepth;
        }
        
        public StreamWriteConstraints build() {
            return new StreamWriteConstraints(this.maxNestingDepth);
        }
    }
}

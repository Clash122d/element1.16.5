// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import javax.annotation.Nullable;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.inject.InjectedValueAccess;

final class AutoValue_NoInputCommandParameters extends NoInputCommandParameters
{
    private final InjectedValueAccess injectedValues;
    private final CommandMetadata metadata;
    private final ArgumentConverterAccess converters;
    
    private AutoValue_NoInputCommandParameters(final InjectedValueAccess injectedValues, @Nullable final CommandMetadata metadata, final ArgumentConverterAccess converters) {
        this.injectedValues = injectedValues;
        this.metadata = metadata;
        this.converters = converters;
    }
    
    @Override
    InjectedValueAccess injectedValues() {
        return this.injectedValues;
    }
    
    @Nullable
    @Override
    CommandMetadata metadata() {
        return this.metadata;
    }
    
    @Override
    ArgumentConverterAccess converters() {
        return this.converters;
    }
    
    @Override
    public String toString() {
        return "NoInputCommandParameters{injectedValues=" + this.injectedValues + ", metadata=" + this.metadata + ", converters=" + this.converters + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NoInputCommandParameters) {
            final NoInputCommandParameters that = (NoInputCommandParameters)o;
            if (this.injectedValues.equals(that.injectedValues())) {
                if (this.metadata == null) {
                    if (that.metadata() != null) {
                        return false;
                    }
                }
                else if (!this.metadata.equals(that.metadata())) {
                    return false;
                }
                if (this.converters.equals(that.converters())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.injectedValues.hashCode();
        h$ *= 1000003;
        h$ ^= ((this.metadata == null) ? 0 : this.metadata.hashCode());
        h$ *= 1000003;
        h$ ^= this.converters.hashCode();
        return h$;
    }
    
    static final class Builder implements NoInputCommandParameters.Builder
    {
        private InjectedValueAccess injectedValues;
        private CommandMetadata metadata;
        private ArgumentConverterAccess converters;
        
        @Override
        public NoInputCommandParameters.Builder injectedValues(final InjectedValueAccess injectedValues) {
            if (injectedValues == null) {
                throw new NullPointerException("Null injectedValues");
            }
            this.injectedValues = injectedValues;
            return this;
        }
        
        @Override
        public NoInputCommandParameters.Builder metadata(@Nullable final CommandMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        
        @Override
        public NoInputCommandParameters.Builder converters(final ArgumentConverterAccess converters) {
            if (converters == null) {
                throw new NullPointerException("Null converters");
            }
            this.converters = converters;
            return this;
        }
        
        @Override
        public NoInputCommandParameters build() {
            String missing = "";
            if (this.injectedValues == null) {
                missing += " injectedValues";
            }
            if (this.converters == null) {
                missing += " converters";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_NoInputCommandParameters(this.injectedValues, this.metadata, this.converters, null);
        }
    }
}

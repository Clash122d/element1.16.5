// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate;

import com.earth2me.essentials.libs.geantyref.TypeToken;

final class AutoValue_RepresentationHint<V> extends RepresentationHint<V>
{
    private final String identifier;
    private final TypeToken<V> valueType;
    private final V defaultValue;
    private final boolean inheritable;
    
    private AutoValue_RepresentationHint(final String identifier, final TypeToken<V> valueType, final V defaultValue, final boolean inheritable) {
        this.identifier = identifier;
        this.valueType = valueType;
        this.defaultValue = defaultValue;
        this.inheritable = inheritable;
    }
    
    @Override
    public String identifier() {
        return this.identifier;
    }
    
    @Override
    public TypeToken<V> valueType() {
        return this.valueType;
    }
    
    @Override
    public V defaultValue() {
        return this.defaultValue;
    }
    
    @Override
    public boolean inheritable() {
        return this.inheritable;
    }
    
    @Override
    public String toString() {
        return "RepresentationHint{identifier=" + this.identifier + ", valueType=" + this.valueType + ", defaultValue=" + this.defaultValue + ", inheritable=" + this.inheritable + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof RepresentationHint) {
            final RepresentationHint<?> that = (RepresentationHint<?>)o;
            if (this.identifier.equals(that.identifier()) && this.valueType.equals(that.valueType())) {
                if (this.defaultValue == null) {
                    if (that.defaultValue() != null) {
                        return false;
                    }
                }
                else if (!this.defaultValue.equals(that.defaultValue())) {
                    return false;
                }
                if (this.inheritable == that.inheritable()) {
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
        h$ ^= this.identifier.hashCode();
        h$ *= 1000003;
        h$ ^= this.valueType.hashCode();
        h$ *= 1000003;
        h$ ^= ((this.defaultValue == null) ? 0 : this.defaultValue.hashCode());
        h$ *= 1000003;
        h$ ^= (this.inheritable ? 1231 : 1237);
        return h$;
    }
    
    static final class Builder<V> extends RepresentationHint.Builder<V>
    {
        private String identifier;
        private TypeToken<V> valueType;
        private V defaultValue;
        private boolean inheritable;
        private byte set$0;
        
        @Override
        public RepresentationHint.Builder<V> identifier(final String identifier) {
            if (identifier == null) {
                throw new NullPointerException("Null identifier");
            }
            this.identifier = identifier;
            return this;
        }
        
        @Override
        public RepresentationHint.Builder<V> valueType(final TypeToken<V> valueType) {
            if (valueType == null) {
                throw new NullPointerException("Null valueType");
            }
            this.valueType = valueType;
            return this;
        }
        
        @Override
        public RepresentationHint.Builder<V> defaultValue(final V defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        
        @Override
        public RepresentationHint.Builder<V> inheritable(final boolean inheritable) {
            this.inheritable = inheritable;
            this.set$0 |= 0x1;
            return this;
        }
        
        @Override
        public RepresentationHint<V> build() {
            if (this.set$0 != 1 || this.identifier == null || this.valueType == null) {
                final StringBuilder missing = new StringBuilder();
                if (this.identifier == null) {
                    missing.append(" identifier");
                }
                if (this.valueType == null) {
                    missing.append(" valueType");
                }
                if ((this.set$0 & 0x1) == 0x0) {
                    missing.append(" inheritable");
                }
                throw new IllegalStateException("Missing required properties:" + (Object)missing);
            }
            return new AutoValue_RepresentationHint<V>(this.identifier, this.valueType, this.defaultValue, this.inheritable, null);
        }
    }
}

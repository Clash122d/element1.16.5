// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import com.google.common.collect.Multimap;
import com.google.common.collect.SetMultimap;
import javax.annotation.Nullable;
import java.util.function.UnaryOperator;
import com.google.common.collect.ImmutableSetMultimap;

final class AutoValue_MultiKeyConverter_Arguments<E> extends MultiKeyConverter.Arguments<E>
{
    private final ImmutableSetMultimap<E, String> items;
    private final E unknownValue;
    private final UnaryOperator<String> errorMessage;
    
    private AutoValue_MultiKeyConverter_Arguments(final ImmutableSetMultimap<E, String> items, @Nullable final E unknownValue, final UnaryOperator<String> errorMessage) {
        this.items = items;
        this.unknownValue = unknownValue;
        this.errorMessage = errorMessage;
    }
    
    @Override
    ImmutableSetMultimap<E, String> items() {
        return this.items;
    }
    
    @Nullable
    @Override
    E unknownValue() {
        return this.unknownValue;
    }
    
    @Override
    UnaryOperator<String> errorMessage() {
        return this.errorMessage;
    }
    
    @Override
    public String toString() {
        return "Arguments{items=" + this.items + ", unknownValue=" + this.unknownValue + ", errorMessage=" + this.errorMessage + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MultiKeyConverter.Arguments) {
            final MultiKeyConverter.Arguments<?> that = (MultiKeyConverter.Arguments<?>)o;
            if (this.items.equals((Object)that.items())) {
                if (this.unknownValue == null) {
                    if (that.unknownValue() != null) {
                        return false;
                    }
                }
                else if (!this.unknownValue.equals(that.unknownValue())) {
                    return false;
                }
                if (this.errorMessage.equals(that.errorMessage())) {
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
        h$ ^= this.items.hashCode();
        h$ *= 1000003;
        h$ ^= ((this.unknownValue == null) ? 0 : this.unknownValue.hashCode());
        h$ *= 1000003;
        h$ ^= this.errorMessage.hashCode();
        return h$;
    }
    
    static final class Builder<E> implements Arguments.Builder<E>
    {
        private ImmutableSetMultimap<E, String> items;
        private E unknownValue;
        private UnaryOperator<String> errorMessage;
        
        @Override
        public Arguments.Builder<E> items(final SetMultimap<E, String> items) {
            this.items = (ImmutableSetMultimap<E, String>)ImmutableSetMultimap.copyOf((Multimap)items);
            return this;
        }
        
        @Override
        public Arguments.Builder<E> unknownValue(@Nullable final E unknownValue) {
            this.unknownValue = unknownValue;
            return this;
        }
        
        @Override
        public Arguments.Builder<E> errorMessage(final UnaryOperator<String> errorMessage) {
            if (errorMessage == null) {
                throw new NullPointerException("Null errorMessage");
            }
            this.errorMessage = errorMessage;
            return this;
        }
        
        @Override
        public MultiKeyConverter.Arguments<E> autoBuild() {
            String missing = "";
            if (this.items == null) {
                missing += " items";
            }
            if (this.errorMessage == null) {
                missing += " errorMessage";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_MultiKeyConverter_Arguments<E>(this.items, this.unknownValue, this.errorMessage, null);
        }
    }
}

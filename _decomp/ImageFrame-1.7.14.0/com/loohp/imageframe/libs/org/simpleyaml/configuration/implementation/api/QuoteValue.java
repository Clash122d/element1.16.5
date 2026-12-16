// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.implementation.api;

import java.util.Objects;
import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;

public class QuoteValue<T>
{
    protected final T value;
    protected final QuoteStyle quoteStyle;
    
    public QuoteValue(final T value, final QuoteStyle quoteStyle) {
        this.value = value;
        this.quoteStyle = quoteStyle;
    }
    
    public T getValue() {
        return this.value;
    }
    
    public QuoteStyle getQuoteStyle() {
        return this.quoteStyle;
    }
    
    @Override
    public String toString() {
        return this.quoteStyle.toString() + "=" + ((this.value == null) ? "!!null" : StringUtils.quoteNewLines(this.value.toString()));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QuoteValue<?> that = (QuoteValue<?>)o;
        return Objects.equals(this.value, that.value) && this.quoteStyle == that.quoteStyle;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value, this.quoteStyle);
    }
}

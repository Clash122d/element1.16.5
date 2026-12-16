// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.internal.Errors;
import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;

public final class TypeConverterBinding implements Element
{
    private final Object source;
    private final Matcher<? super TypeLiteral<?>> typeMatcher;
    private final TypeConverter typeConverter;
    
    public TypeConverterBinding(final Object source, final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter typeConverter) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.typeMatcher = Preconditions.checkNotNull(typeMatcher, (Object)"typeMatcher");
        this.typeConverter = Preconditions.checkNotNull(typeConverter, (Object)"typeConverter");
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public Matcher<? super TypeLiteral<?>> getTypeMatcher() {
        return this.typeMatcher;
    }
    
    public TypeConverter getTypeConverter() {
        return this.typeConverter;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).convertToTypes(this.typeMatcher, this.typeConverter);
    }
    
    @Override
    public String toString() {
        final String value = String.valueOf(this.typeConverter);
        final String value2 = String.valueOf(this.typeMatcher);
        final String value3 = String.valueOf(Errors.convert(this.source));
        return new StringBuilder(27 + String.valueOf(value).length() + String.valueOf(value2).length() + String.valueOf(value3).length()).append(value).append(" which matches ").append(value2).append(" (bound at ").append(value3).append(")").toString();
    }
}

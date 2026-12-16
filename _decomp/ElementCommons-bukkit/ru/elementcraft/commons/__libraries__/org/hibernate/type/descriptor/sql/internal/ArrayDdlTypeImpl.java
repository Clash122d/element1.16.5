// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EmbeddableAggregateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class ArrayDdlTypeImpl extends DdlTypeImpl
{
    private final boolean castRawElementType;
    
    public ArrayDdlTypeImpl(final Dialect dialect, final boolean castRawElementType) {
        super(2003, "array", dialect);
        this.castRawElementType = castRawElementType;
    }
    
    @Override
    public String getCastTypeName(final Size columnSize, final SqlExpressible type, final DdlTypeRegistry ddlTypeRegistry) {
        final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)type;
        final BasicType<?> elementType = pluralType.getElementType();
        String arrayElementTypeName;
        if (elementType.getJavaTypeDescriptor() instanceof EmbeddableAggregateJavaType) {
            arrayElementTypeName = ((EmbeddableAggregateJavaType)elementType.getJavaTypeDescriptor()).getStructName();
        }
        else {
            arrayElementTypeName = ddlTypeRegistry.getDescriptor(elementType.getJdbcType().getDdlTypeCode()).getCastTypeName(this.dialect.getSizeStrategy().resolveSize(elementType.getJdbcMapping().getJdbcType(), elementType.getJavaTypeDescriptor(), columnSize.getPrecision(), columnSize.getScale(), columnSize.getLength()), elementType, ddlTypeRegistry);
        }
        if (this.castRawElementType) {
            final int paren = arrayElementTypeName.indexOf(40);
            if (paren > 0) {
                final int parenEnd = arrayElementTypeName.lastIndexOf(41);
                arrayElementTypeName = ((parenEnd + 1 == arrayElementTypeName.length()) ? arrayElementTypeName.substring(0, paren) : (arrayElementTypeName.substring(0, paren) + arrayElementTypeName.substring(parenEnd + 1)));
            }
        }
        return this.dialect.getArrayTypeName(getElementTypeSimpleName(pluralType.getElementType(), this.dialect), arrayElementTypeName, columnSize.getArrayLength());
    }
    
    @Override
    public String getTypeName(final Size columnSize, final Type type, final DdlTypeRegistry ddlTypeRegistry) {
        final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)type;
        final BasicType<?> elementType = pluralType.getElementType();
        final String arrayElementTypeName = ddlTypeRegistry.getTypeName(elementType.getJdbcType().getDdlTypeCode(), this.dialect.getSizeStrategy().resolveSize(elementType.getJdbcMapping().getJdbcType(), elementType.getJavaTypeDescriptor(), columnSize.getPrecision(), columnSize.getScale(), columnSize.getLength()), elementType);
        return this.dialect.getArrayTypeName(getElementTypeSimpleName(pluralType.getElementType(), this.dialect), arrayElementTypeName, columnSize.getArrayLength());
    }
    
    private static String getElementTypeSimpleName(final BasicType<?> elementType, final Dialect dialect) {
        final BasicValueConverter<?, ?> converter = elementType.getValueConverter();
        if (converter != null) {
            if (converter instanceof JpaAttributeConverter) {
                return ((JpaAttributeConverter)converter).getConverterJavaType().getJavaTypeClass().getSimpleName();
            }
            return converter.getClass().getSimpleName();
        }
        else {
            final JavaType<?> elementJavaType = elementType.getJavaTypeDescriptor();
            if (elementJavaType.getJavaTypeClass().isArray()) {
                return dialect.getArrayTypeName(elementJavaType.getJavaTypeClass().getComponentType().getSimpleName(), null, null);
            }
            final Class<?> preferredJavaTypeClass = elementType.getJdbcType().getPreferredJavaTypeClass(null);
            if (preferredJavaTypeClass == null || preferredJavaTypeClass == elementJavaType.getJavaTypeClass()) {
                return elementJavaType.getJavaTypeClass().getSimpleName();
            }
            if (preferredJavaTypeClass.isArray()) {
                return elementJavaType.getJavaTypeClass().getSimpleName() + dialect.getArrayTypeName(preferredJavaTypeClass.getComponentType().getSimpleName(), null, null);
            }
            return elementJavaType.getJavaTypeClass().getSimpleName() + preferredJavaTypeClass.getSimpleName();
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MarkerObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class DiscriminatorHelper
{
    public static final Object NULL_DISCRIMINATOR;
    public static final Object NOT_NULL_DISCRIMINATOR;
    
    static BasicType<?> getDiscriminatorType(final PersistentClass persistentClass) {
        final Type discriminatorType = persistentClass.getDiscriminator().getType();
        if (discriminatorType instanceof BasicType) {
            return (BasicType)discriminatorType;
        }
        throw new MappingException("Illegal discriminator type: " + discriminatorType.getName());
    }
    
    public static BasicType<?> getDiscriminatorType(final Component component) {
        final Type discriminatorType = component.getDiscriminator().getType();
        if (discriminatorType instanceof BasicType) {
            return (BasicType)discriminatorType;
        }
        throw new MappingException("Illegal discriminator type: " + discriminatorType.getName());
    }
    
    static String getDiscriminatorSQLValue(final PersistentClass persistentClass, final Dialect dialect) {
        if (persistentClass.isDiscriminatorValueNull()) {
            return "null";
        }
        if (persistentClass.isDiscriminatorValueNotNull()) {
            return "not null";
        }
        return discriminatorSqlLiteral(getDiscriminatorType(persistentClass), persistentClass, dialect);
    }
    
    private static Object parseDiscriminatorValue(final PersistentClass persistentClass) {
        final BasicType<?> discriminatorType = getDiscriminatorType(persistentClass);
        try {
            return discriminatorType.getJavaTypeDescriptor().fromString(persistentClass.getDiscriminatorValue());
        }
        catch (final Exception e) {
            throw new MappingException("Could not parse discriminator value", e);
        }
    }
    
    static Object getDiscriminatorValue(final PersistentClass persistentClass) {
        if (persistentClass.isDiscriminatorValueNull()) {
            return DiscriminatorHelper.NULL_DISCRIMINATOR;
        }
        if (persistentClass.isDiscriminatorValueNotNull()) {
            return DiscriminatorHelper.NOT_NULL_DISCRIMINATOR;
        }
        return parseDiscriminatorValue(persistentClass);
    }
    
    private static <T> String discriminatorSqlLiteral(final BasicType<T> discriminatorType, final PersistentClass persistentClass, final Dialect dialect) {
        return jdbcLiteral(discriminatorType.getJavaTypeDescriptor().fromString(persistentClass.getDiscriminatorValue()), discriminatorType.getJdbcLiteralFormatter(), dialect);
    }
    
    public static <T> String jdbcLiteral(final T value, final JdbcLiteralFormatter<T> formatter, final Dialect dialect) {
        try {
            return formatter.toJdbcLiteral(value, dialect, null);
        }
        catch (final Exception e) {
            throw new MappingException("Could not format discriminator value to SQL string", e);
        }
    }
    
    public static <T> SqmExpressible<? super T> getDiscriminatorType(final SqmPathSource<T> domainType, final NodeBuilder nodeBuilder) {
        final SqmPathSource<?> subPathSource = domainType.findSubPathSource("{discriminator}");
        SqmExpressible<?> type;
        if (subPathSource != null) {
            type = subPathSource.getSqmPathType();
        }
        else {
            type = nodeBuilder.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.CLASS);
        }
        return (SqmExpressible<? super T>)type;
    }
    
    static String discriminatorLiteral(final JdbcLiteralFormatter<Object> formatter, final Dialect dialect, final Object value) {
        return (value == DiscriminatorHelper.NULL_DISCRIMINATOR || value == DiscriminatorHelper.NOT_NULL_DISCRIMINATOR) ? null : jdbcLiteral(value, formatter, dialect);
    }
    
    static {
        NULL_DISCRIMINATOR = new MarkerObject("<null discriminator>");
        NOT_NULL_DISCRIMINATOR = new MarkerObject("<not null discriminator>");
    }
}

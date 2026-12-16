// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameImpl;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Struct;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EmbeddableAggregateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;

public final class AggregateComponentBinder
{
    private AggregateComponentBinder() {
    }
    
    public static void processAggregate(final Component component, final PropertyHolder propertyHolder, final PropertyData inferredData, final XClass componentXClass, final AnnotatedColumns columns, final MetadataBuildingContext context) {
        if (isAggregate(inferredData.getProperty(), componentXClass)) {
            final InFlightMetadataCollector metadataCollector = context.getMetadataCollector();
            final TypeConfiguration typeConfiguration = metadataCollector.getTypeConfiguration();
            final QualifiedName structQualifiedName = determineStructName(columns, inferredData, componentXClass, context);
            final String structName = (structQualifiedName == null) ? null : structQualifiedName.render();
            typeConfiguration.getJavaTypeRegistry().resolveDescriptor((Type)component.getComponentClass(), () -> new EmbeddableAggregateJavaType((Class<Object>)component.getComponentClass(), structName));
            component.setStructName(structQualifiedName);
            component.setStructColumnNames(determineStructAttributeNames(inferredData, componentXClass));
            final BasicValueBinder basicValueBinder = new BasicValueBinder(BasicValueBinder.Kind.ATTRIBUTE, component, context);
            basicValueBinder.setPropertyName(inferredData.getPropertyName());
            basicValueBinder.setReturnedClassName(inferredData.getPropertyClass().getName());
            basicValueBinder.setColumns(columns);
            basicValueBinder.setPersistentClassName(propertyHolder.getClassName());
            basicValueBinder.setType(inferredData.getProperty(), inferredData.getPropertyClass(), inferredData.getDeclaringClass().getName(), null);
            final BasicValue propertyValue = basicValueBinder.make();
            final AggregateColumn aggregateColumn = (AggregateColumn)propertyValue.getColumn();
            if (structName != null && aggregateColumn.getSqlType() == null) {
                if (inferredData.getProperty().isArray() || inferredData.getProperty().isCollection()) {
                    aggregateColumn.setSqlTypeCode(getStructPluralSqlTypeCode(context));
                    aggregateColumn.setSqlType(context.getMetadataCollector().getDatabase().getDialect().getArrayTypeName(null, structName, null));
                }
                else {
                    aggregateColumn.setSqlTypeCode(2002);
                    aggregateColumn.setSqlType(structName);
                }
            }
            component.setAggregateColumn(aggregateColumn);
            context.getMetadataCollector().addSecondPass(new AggregateComponentSecondPass(propertyHolder, component, componentXClass, inferredData.getPropertyName(), context));
        }
    }
    
    private static int getStructPluralSqlTypeCode(final MetadataBuildingContext context) {
        final int arrayTypeCode = context.getPreferredSqlTypeCodeForArray();
        switch (arrayTypeCode) {
            case 2003: {
                return 3016;
            }
            case 4000: {
                return 3017;
            }
            default: {
                throw new UnsupportedOperationException("Dialect does not support structured array types: " + context.getMetadataCollector().getDatabase().getDialect().getClass().getName());
            }
        }
    }
    
    private static QualifiedName determineStructName(final AnnotatedColumns columns, final PropertyData inferredData, final XClass returnedClassOrElement, final MetadataBuildingContext context) {
        final XProperty property = inferredData.getProperty();
        if (property != null) {
            final Struct struct = property.getAnnotation(Struct.class);
            if (struct != null) {
                return toQualifiedName(struct, context);
            }
            final JdbcTypeCode jdbcTypeCode = property.getAnnotation(JdbcTypeCode.class);
            if (jdbcTypeCode != null && (jdbcTypeCode.value() == 2002 || jdbcTypeCode.value() == 3016 || jdbcTypeCode.value() == 3017) && columns != null) {
                final List<AnnotatedColumn> columnList = columns.getColumns();
                final String sqlType;
                if (columnList.size() == 1 && (sqlType = columnList.get(0).getSqlType()) != null) {
                    if (sqlType.contains(".")) {
                        return QualifiedNameParser.INSTANCE.parse(sqlType);
                    }
                    return new QualifiedNameParser.NameParts(null, null, context.getMetadataCollector().getDatabase().toIdentifier(sqlType));
                }
            }
        }
        final Struct struct = returnedClassOrElement.getAnnotation(Struct.class);
        if (struct != null) {
            return toQualifiedName(struct, context);
        }
        return null;
    }
    
    private static QualifiedName toQualifiedName(final Struct struct, final MetadataBuildingContext context) {
        final Database database = context.getMetadataCollector().getDatabase();
        return new QualifiedNameImpl(database.toIdentifier(struct.catalog()), database.toIdentifier(struct.schema()), database.toIdentifier(struct.name()));
    }
    
    private static String[] determineStructAttributeNames(final PropertyData inferredData, final XClass returnedClassOrElement) {
        final XProperty property = inferredData.getProperty();
        if (property != null) {
            final Struct struct = property.getAnnotation(Struct.class);
            if (struct != null) {
                return struct.attributes();
            }
        }
        final Struct struct = returnedClassOrElement.getAnnotation(Struct.class);
        if (struct != null) {
            return struct.attributes();
        }
        return null;
    }
    
    private static boolean isAggregate(final XProperty property, final XClass returnedClass) {
        if (property != null) {
            final Struct struct = property.getAnnotation(Struct.class);
            if (struct != null) {
                return true;
            }
            final JdbcTypeCode jdbcTypeCode = property.getAnnotation(JdbcTypeCode.class);
            if (jdbcTypeCode != null) {
                switch (jdbcTypeCode.value()) {
                    case 2002:
                    case 2009:
                    case 3001:
                    case 3016:
                    case 3017:
                    case 3018:
                    case 3019: {
                        return true;
                    }
                }
            }
        }
        return returnedClass != null && returnedClass.isAnnotationPresent(Struct.class);
    }
}

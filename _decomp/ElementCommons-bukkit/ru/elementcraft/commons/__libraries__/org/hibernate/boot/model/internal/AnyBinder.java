// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Columns;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;

public class AnyBinder
{
    static void bindAny(final PropertyHolder propertyHolder, final Nullability nullability, final PropertyData inferredData, final EntityBinder entityBinder, final boolean isIdentifierMapper, final MetadataBuildingContext context, final XProperty property, final AnnotatedJoinColumns joinColumns, final boolean forcePersist) {
        if (property.isAnnotationPresent(Columns.class)) {
            throw new AnnotationException(String.format(Locale.ROOT, "Property '%s' is annotated '@Any' and may not have a '@Columns' annotation (a single '@Column' or '@Formula' must be used to map the discriminator, and '@JoinColumn's must be used to map the foreign key) ", BinderHelper.getPath(propertyHolder, inferredData)));
        }
        final Cascade hibernateCascade = property.getAnnotation(Cascade.class);
        final OnDelete onDeleteAnn = property.getAnnotation(OnDelete.class);
        final JoinTable assocTable = propertyHolder.getJoinTable(property);
        if (assocTable != null) {
            final Join join = propertyHolder.addJoin(assocTable, false);
            for (final AnnotatedJoinColumn joinColumn : joinColumns.getJoinColumns()) {
                joinColumn.setExplicitTableName(join.getTable().getName());
            }
        }
        bindAny(BinderHelper.getCascadeStrategy(null, hibernateCascade, false, forcePersist), joinColumns, (onDeleteAnn == null) ? null : onDeleteAnn.action(), nullability, propertyHolder, inferredData, entityBinder, isIdentifierMapper, context);
    }
    
    private static void bindAny(final String cascadeStrategy, final AnnotatedJoinColumns columns, final OnDeleteAction onDeleteAction, final Nullability nullability, final PropertyHolder propertyHolder, final PropertyData inferredData, final EntityBinder entityBinder, final boolean isIdentifierMapper, final MetadataBuildingContext context) {
        final XProperty property = inferredData.getProperty();
        final Any any = property.getAnnotation(Any.class);
        if (any == null) {
            throw new AssertionFailure("Missing @Any annotation: " + BinderHelper.getPath(propertyHolder, inferredData));
        }
        final boolean lazy = any.fetch() == FetchType.LAZY;
        final boolean optional = any.optional();
        final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any value = BinderHelper.buildAnyValue(property.getAnnotation(Column.class), BinderHelper.getOverridableAnnotation(property, Formula.class, context), columns, inferredData, onDeleteAction, lazy, nullability, propertyHolder, entityBinder, optional, context);
        final PropertyBinder binder = new PropertyBinder();
        binder.setName(inferredData.getPropertyName());
        binder.setValue(value);
        binder.setLazy(lazy);
        if (isIdentifierMapper) {
            binder.setInsertable(false);
            binder.setUpdatable(false);
        }
        binder.setAccessType(inferredData.getDefaultAccess());
        binder.setCascade(cascadeStrategy);
        binder.setBuildingContext(context);
        binder.setHolder(propertyHolder);
        binder.setProperty(property);
        binder.setEntityBinder(entityBinder);
        final Property prop = binder.makeProperty();
        prop.setOptional(optional && value.isNullable());
        propertyHolder.addProperty(prop, columns, inferredData.getDeclaringClass());
        binder.callAttributeBindersInSecondPass(prop);
    }
}

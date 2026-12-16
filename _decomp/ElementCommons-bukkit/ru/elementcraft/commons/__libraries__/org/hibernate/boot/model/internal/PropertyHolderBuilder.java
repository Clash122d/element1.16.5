// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;

public final class PropertyHolderBuilder
{
    private PropertyHolderBuilder() {
    }
    
    public static PropertyHolder buildPropertyHolder(final XClass clazzToProcess, final PersistentClass persistentClass, final EntityBinder entityBinder, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        return new ClassPropertyHolder(persistentClass, clazzToProcess, entityBinder, context, inheritanceStatePerClass);
    }
    
    public static PropertyHolder buildPropertyHolder(final Component component, final String path, final PropertyData inferredData, final PropertyHolder parent, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        return new ComponentPropertyHolder(component, path, inferredData, parent, context, inheritanceStatePerClass);
    }
    
    public static CollectionPropertyHolder buildPropertyHolder(final Collection collection, final String path, final XClass clazzToProcess, final XProperty property, final PropertyHolder parentPropertyHolder, final MetadataBuildingContext context) {
        return new CollectionPropertyHolder(collection, path, clazzToProcess, property, parentPropertyHolder, context);
    }
    
    public static PropertyHolder buildPropertyHolder(final PersistentClass persistentClass, final Map<String, Join> joins, final MetadataBuildingContext context, final Map<XClass, InheritanceState> inheritanceStatePerClass) {
        return new ClassPropertyHolder(persistentClass, null, joins, context, inheritanceStatePerClass);
    }
}

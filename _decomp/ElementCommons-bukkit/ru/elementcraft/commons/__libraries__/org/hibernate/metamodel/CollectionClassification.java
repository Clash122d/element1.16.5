// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.BootLogging;
import java.util.Collection;
import java.util.Map;
import java.util.SortedMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public enum CollectionClassification
{
    ARRAY(PluralAttribute.CollectionType.COLLECTION, true), 
    BAG(PluralAttribute.CollectionType.COLLECTION, false), 
    ID_BAG(PluralAttribute.CollectionType.COLLECTION, false), 
    LIST(PluralAttribute.CollectionType.LIST, true), 
    SET(PluralAttribute.CollectionType.SET, false), 
    SORTED_SET(PluralAttribute.CollectionType.SET, false), 
    ORDERED_SET(PluralAttribute.CollectionType.SET, false), 
    MAP(PluralAttribute.CollectionType.MAP, true), 
    SORTED_MAP(PluralAttribute.CollectionType.MAP, true), 
    ORDERED_MAP(PluralAttribute.CollectionType.MAP, true);
    
    private final PluralAttribute.CollectionType jpaClassification;
    private final boolean isIndexed;
    
    private CollectionClassification(final PluralAttribute.CollectionType jpaClassification, final boolean isIndexed) {
        this.jpaClassification = jpaClassification;
        this.isIndexed = isIndexed;
    }
    
    public PluralAttribute.CollectionType toJpaClassification() {
        return this.jpaClassification;
    }
    
    public boolean isIndexed() {
        return this.isIndexed;
    }
    
    public boolean isRowUpdatePossible() {
        return this != CollectionClassification.BAG && this != CollectionClassification.SET;
    }
    
    public static CollectionClassification interpretSetting(final Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof CollectionClassification) {
            return (CollectionClassification)value;
        }
        if (value instanceof String) {
            final String string = (String)value;
            for (final CollectionClassification collectionClassification : values()) {
                if (collectionClassification.name().equalsIgnoreCase(string)) {
                    return collectionClassification;
                }
            }
            return null;
        }
        if (value instanceof Class) {
            return interpretClass((Class<?>)value);
        }
        return null;
    }
    
    private static CollectionClassification interpretClass(final Class<?> configuredClass) {
        if (List.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.LIST;
        }
        if (SortedSet.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.SORTED_SET;
        }
        if (Set.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.SET;
        }
        if (SortedMap.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.SORTED_MAP;
        }
        if (Map.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.MAP;
        }
        if (Collection.class.isAssignableFrom(configuredClass)) {
            return CollectionClassification.BAG;
        }
        BootLogging.BOOT_LOGGER.debugf("Unexpected Class specified for CollectionClassification resolution (`%s`) - should be one of `%s`, `%s`, `%s`, `%s`, `%s` or `%s`  (or subclass of)", configuredClass.getName(), List.class.getName(), SortedSet.class.getName(), Set.class.getName(), SortedMap.class.isAssignableFrom(configuredClass), Map.class.isAssignableFrom(configuredClass), Collection.class.getName());
        return null;
    }
}

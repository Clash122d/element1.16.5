// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import java.lang.annotation.ElementType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import jakarta.validation.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Set;
import jakarta.validation.TraversableResolver;

public class HibernateTraversableResolver implements TraversableResolver
{
    private Set<String> associations;
    
    public HibernateTraversableResolver(final EntityPersister persister, final ConcurrentHashMap<EntityPersister, Set<String>> associationsPerEntityPersister, final SessionFactoryImplementor factory) {
        this.associations = associationsPerEntityPersister.get(persister);
        if (this.associations == null) {
            this.associations = new HashSet<String>();
            this.addAssociationsToTheSetForAllProperties(persister.getPropertyNames(), persister.getPropertyTypes(), "", factory);
            associationsPerEntityPersister.put(persister, this.associations);
        }
    }
    
    private void addAssociationsToTheSetForAllProperties(final String[] names, final Type[] types, final String prefix, final SessionFactoryImplementor factory) {
        for (int length = names.length, index = 0; index < length; ++index) {
            this.addAssociationsToTheSetForOneProperty(names[index], types[index], prefix, factory);
        }
    }
    
    private void addAssociationsToTheSetForOneProperty(final String name, final Type type, final String prefix, final SessionFactoryImplementor factory) {
        if (type instanceof CollectionType) {
            final CollectionType collType = (CollectionType)type;
            final Type assocType = collType.getElementType(factory);
            this.addAssociationsToTheSetForOneProperty(name, assocType, prefix, factory);
        }
        else if (type instanceof EntityType || type instanceof AnyType) {
            this.associations.add(prefix + name);
        }
        else if (type instanceof ComponentType) {
            final ComponentType componentType = (ComponentType)type;
            this.addAssociationsToTheSetForAllProperties(componentType.getPropertyNames(), componentType.getSubtypes(), "" + (prefix.isEmpty() ? name : (prefix + name)), factory);
        }
    }
    
    private String getStringBasedPath(final Path.Node traversableProperty, final Path pathToTraversableObject) {
        final StringBuilder path = new StringBuilder();
        for (final Path.Node node : pathToTraversableObject) {
            if (node.getName() != null) {
                path.append(node.getName()).append('.');
            }
        }
        if (traversableProperty.getName() == null) {
            throw new AssertionFailure("TraversableResolver being passed a traversableProperty with null name. pathToTraversableObject: " + path);
        }
        path.append(traversableProperty.getName());
        return path.toString();
    }
    
    public boolean isReachable(final Object traversableObject, final Path.Node traversableProperty, final Class<?> rootBeanType, final Path pathToTraversableObject, final ElementType elementType) {
        return Hibernate.isInitialized(traversableObject) && Hibernate.isPropertyInitialized(traversableObject, traversableProperty.getName());
    }
    
    public boolean isCascadable(final Object traversableObject, final Path.Node traversableProperty, final Class<?> rootBeanType, final Path pathToTraversableObject, final ElementType elementType) {
        final String path = this.getStringBasedPath(traversableProperty, pathToTraversableObject);
        return !this.associations.contains(path);
    }
}

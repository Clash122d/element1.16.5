// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import java.util.function.Consumer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public interface ManagedDomainType<J> extends SqmExpressible<J>, DomainType<J>, ManagedType<J>
{
    String getTypeName();
    
    RepresentationMode getRepresentationMode();
    
    ManagedDomainType<? super J> getSuperType();
    
    Collection<? extends ManagedDomainType<? extends J>> getSubTypes();
    
    void addSubType(final ManagedDomainType<? extends J> p0);
    
    void visitAttributes(final Consumer<? super PersistentAttribute<? super J, ?>> p0);
    
    void visitDeclaredAttributes(final Consumer<? super PersistentAttribute<J, ?>> p0);
    
    PersistentAttribute<? super J, ?> getAttribute(final String p0);
    
    PersistentAttribute<J, ?> getDeclaredAttribute(final String p0);
    
    PersistentAttribute<? super J, ?> findAttribute(final String p0);
    
    PersistentAttribute<?, ?> findSubTypesAttribute(final String p0);
    
    PersistentAttribute<? super J, ?> findAttributeInSuperTypes(final String p0);
    
    SingularPersistentAttribute<? super J, ?> findSingularAttribute(final String p0);
    
    PluralPersistentAttribute<? super J, ?, ?> findPluralAttribute(final String p0);
    
    PersistentAttribute<? super J, ?> findConcreteGenericAttribute(final String p0);
    
    PersistentAttribute<J, ?> findDeclaredAttribute(final String p0);
    
    SingularPersistentAttribute<J, ?> findDeclaredSingularAttribute(final String p0);
    
    PluralPersistentAttribute<J, ?, ?> findDeclaredPluralAttribute(final String p0);
    
    PersistentAttribute<J, ?> findDeclaredConcreteGenericAttribute(final String p0);
}

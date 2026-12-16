// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.IdentifiableType;

public interface IdentifiableDomainType<J> extends ManagedDomainType<J>, IdentifiableType<J>
{
    SqmPathSource<?> getIdentifierDescriptor();
    
     <Y> SingularPersistentAttribute<? super J, Y> getId(final Class<Y> p0);
    
     <Y> SingularPersistentAttribute<J, Y> getDeclaredId(final Class<Y> p0);
    
     <Y> SingularPersistentAttribute<? super J, Y> getVersion(final Class<Y> p0);
    
     <Y> SingularPersistentAttribute<J, Y> getDeclaredVersion(final Class<Y> p0);
    
    Set<SingularAttribute<? super J, ?>> getIdClassAttributes();
    
    SimpleDomainType<?> getIdType();
    
    IdentifiableDomainType<? super J> getSupertype();
    
    boolean hasIdClass();
    
    SingularPersistentAttribute<? super J, ?> findIdAttribute();
    
    void visitIdClassAttributes(final Consumer<SingularPersistentAttribute<? super J, ?>> p0);
    
    SingularPersistentAttribute<? super J, ?> findVersionAttribute();
    
    List<? extends PersistentAttribute<? super J, ?>> findNaturalIdAttributes();
}

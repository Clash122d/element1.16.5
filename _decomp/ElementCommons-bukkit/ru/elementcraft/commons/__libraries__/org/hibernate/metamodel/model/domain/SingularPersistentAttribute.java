// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;

public interface SingularPersistentAttribute<D, J> extends SingularAttribute<D, J>, PersistentAttribute<D, J>, SqmPathSource<J>, SqmJoinable<D, J>
{
    SimpleDomainType<J> getType();
    
    ManagedDomainType<D> getDeclaringType();
    
    DomainType<J> getSqmPathType();
    
    SqmPathSource<J> getPathSource();
    
    default DomainType<?> getValueGraphType() {
        return this.getType();
    }
    
    default Class<J> getJavaType() {
        return this.getType().getJavaType();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

public interface AnyMappingDomainType<J> extends SimpleDomainType<J>
{
    SimpleDomainType<?> getDiscriminatorType();
    
    SimpleDomainType<?> getKeyType();
}

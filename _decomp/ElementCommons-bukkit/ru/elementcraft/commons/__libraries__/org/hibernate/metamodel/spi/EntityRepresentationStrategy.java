// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;

public interface EntityRepresentationStrategy extends ManagedTypeRepresentationStrategy
{
    EntityInstantiator getInstantiator();
    
    ProxyFactory getProxyFactory();
    
    default boolean isLifecycleImplementor() {
        return false;
    }
    
    default boolean isBytecodeEnhanced() {
        return false;
    }
    
    JavaType<?> getProxyJavaType();
    
    default JavaType<?> getLoadJavaType() {
        return this.getMappedJavaType();
    }
    
    default void visitEntityNameResolvers(final Consumer<EntityNameResolver> consumer) {
    }
}

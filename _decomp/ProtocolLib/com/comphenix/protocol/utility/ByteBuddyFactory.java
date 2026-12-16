// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import com.comphenix.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.ByteBuddy;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;

public final class ByteBuddyFactory
{
    private static final ByteBuddyFactory INSTANCE;
    private ClassLoader loader;
    
    public ByteBuddyFactory() {
        this.loader = ByteBuddyFactory.class.getClassLoader();
    }
    
    public static ByteBuddyFactory getInstance() {
        return ByteBuddyFactory.INSTANCE;
    }
    
    public ClassLoader getClassLoader() {
        return this.loader;
    }
    
    public void setClassLoader(final ClassLoader loader) {
        this.loader = loader;
    }
    
    public <T> DynamicType.Builder.MethodDefinition.ImplementationDefinition.Optional<T> createSubclass(final Class<T> clz) {
        return new ByteBuddy().subclass(clz).implement(ByteBuddyGenerated.class);
    }
    
    public <T> DynamicType.Builder.MethodDefinition.ImplementationDefinition.Optional<T> createSubclass(final Class<T> clz, final ConstructorStrategy.Default constructorStrategy) {
        return new ByteBuddy().subclass(clz, constructorStrategy).implement(ByteBuddyGenerated.class);
    }
    
    static {
        INSTANCE = new ByteBuddyFactory();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.util.function.BiFunction;

final class GeneratedClassDefiner implements ClassDefiner
{
    private final BiFunction<ClassLoader, byte[], Class<?>> defineAccess;
    
    GeneratedClassDefiner(final BiFunction<ClassLoader, byte[], Class<?>> defineAccess) {
        this.defineAccess = defineAccess;
    }
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) {
        return this.defineAccess.apply(hostClass.getClassLoader(), bytecode);
    }
}

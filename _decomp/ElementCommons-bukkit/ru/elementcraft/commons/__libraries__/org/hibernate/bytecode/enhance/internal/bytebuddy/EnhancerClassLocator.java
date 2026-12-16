// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

public interface EnhancerClassLocator extends TypePool
{
    void registerClassNameAndBytes(final String p0, final byte[] p1);
    
    void deregisterClassNameAndBytes(final String p0);
    
    ClassFileLocator asClassFileLocator();
}

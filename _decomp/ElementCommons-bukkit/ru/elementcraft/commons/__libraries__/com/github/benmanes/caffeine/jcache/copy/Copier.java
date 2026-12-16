// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy;

@FunctionalInterface
public interface Copier
{
     <T> T copy(final T p0, final ClassLoader p1);
    
    default Copier identity() {
        return IdentityCopier.INSTANCE;
    }
}

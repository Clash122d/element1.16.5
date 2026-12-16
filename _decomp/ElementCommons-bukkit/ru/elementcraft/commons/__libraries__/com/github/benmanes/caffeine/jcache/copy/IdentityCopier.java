// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy;

enum IdentityCopier implements Copier
{
    INSTANCE;
    
    @Override
    public <T> T copy(final T object, final ClassLoader classLoader) {
        return object;
    }
}

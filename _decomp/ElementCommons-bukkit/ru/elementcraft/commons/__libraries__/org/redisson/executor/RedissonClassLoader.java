// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

public class RedissonClassLoader extends ClassLoader
{
    public RedissonClassLoader(final ClassLoader parent) {
        super(parent);
    }
    
    public void loadClass(final String name, final byte[] body) {
        this.defineClass(name, body, 0, body.length);
    }
}

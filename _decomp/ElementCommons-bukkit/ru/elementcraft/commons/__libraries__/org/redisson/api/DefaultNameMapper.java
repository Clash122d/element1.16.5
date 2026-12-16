// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class DefaultNameMapper implements NameMapper
{
    @Override
    public String map(final String name) {
        return name;
    }
    
    @Override
    public String unmap(final String name) {
        return name;
    }
}

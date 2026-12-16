// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface NameMapper
{
    String map(final String p0);
    
    String unmap(final String p0);
    
    default NameMapper direct() {
        return new DefaultNameMapper();
    }
}

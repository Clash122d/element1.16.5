// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

public interface CommandMapper
{
    String map(final String p0);
    
    default CommandMapper direct() {
        return new DefaultCommandMapper();
    }
}

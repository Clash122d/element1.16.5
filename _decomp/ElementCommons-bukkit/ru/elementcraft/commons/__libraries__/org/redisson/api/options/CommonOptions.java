// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface CommonOptions extends InvocationOptions<CommonOptions>
{
    default CommonOptions name(final String name) {
        return new CommonParams(name);
    }
}

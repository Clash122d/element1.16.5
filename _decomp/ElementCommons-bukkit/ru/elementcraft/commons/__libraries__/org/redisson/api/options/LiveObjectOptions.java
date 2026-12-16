// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface LiveObjectOptions extends InvocationOptions<LiveObjectOptions>
{
    default LiveObjectOptions defaults() {
        return new LiveObjectParams();
    }
}

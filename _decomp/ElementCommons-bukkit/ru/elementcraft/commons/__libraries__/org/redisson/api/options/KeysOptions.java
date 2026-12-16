// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface KeysOptions extends InvocationOptions<KeysOptions>
{
    default KeysOptions defaults() {
        return new KeysParams();
    }
}

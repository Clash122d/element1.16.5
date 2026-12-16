// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation.injector;

import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectorSettings;

public final class InjectorProvider
{
    private InjectorProvider() {
    }
    
    public static <SENDER> InjectorSettings<SENDER> settings() {
        return new LiteInjectorSettings<SENDER>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands;

import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;

public interface LiteCommandsPreProcess<SENDER>
{
    void process(final LiteCommandsBuilder<SENDER> p0, final RegistryPlatform<SENDER> p1, final ExecuteResultHandler<SENDER> p2, final Injector<SENDER> p3);
}

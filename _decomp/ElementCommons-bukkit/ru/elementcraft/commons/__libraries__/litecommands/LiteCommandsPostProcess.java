// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands;

import ru.elementcraft.commons.__libraries__.litecommands.command.CommandService;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;

public interface LiteCommandsPostProcess<SENDER>
{
    void process(final LiteCommandsBuilder<SENDER> p0, final RegistryPlatform<SENDER> p1, final Injector<SENDER> p2, final ExecuteResultHandler<SENDER> p3, final CommandService<SENDER> p4);
}

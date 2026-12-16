// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands;

import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;
import ru.elementcraft.commons.__libraries__.litecommands.command.CommandService;

public interface LiteCommands<SENDER>
{
    CommandService<SENDER> getCommandService();
    
    RegistryPlatform<SENDER> getPlatform();
    
    Injector<SENDER> getInjector();
    
    Class<SENDER> getSenderType();
    
    ExecuteResultHandler<SENDER> getExecuteResultHandler();
}

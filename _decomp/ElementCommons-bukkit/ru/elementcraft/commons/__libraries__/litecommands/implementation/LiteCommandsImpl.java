// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.command.CommandService;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommands;

class LiteCommandsImpl<SENDER> implements LiteCommands<SENDER>
{
    private final CommandService<SENDER> commandService;
    private final Injector<SENDER> injector;
    private final Class<SENDER> senderType;
    
    LiteCommandsImpl(final CommandService<SENDER> commandService, final Class<SENDER> senderType, final Injector<SENDER> injector) {
        this.commandService = commandService;
        this.senderType = senderType;
        this.injector = injector;
    }
    
    @Override
    public CommandService<SENDER> getCommandService() {
        return this.commandService;
    }
    
    @Override
    public RegistryPlatform<SENDER> getPlatform() {
        return this.commandService.getPlatform();
    }
    
    @Override
    public Injector<SENDER> getInjector() {
        return this.injector;
    }
    
    @Override
    public Class<SENDER> getSenderType() {
        return this.senderType;
    }
    
    @Override
    public ExecuteResultHandler<SENDER> getExecuteResultHandler() {
        return this.commandService.getHandler();
    }
}

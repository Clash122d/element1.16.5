// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import ru.elementcraft.commons.__libraries__.litecommands.command.CommandService;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Handler;
import ru.elementcraft.commons.__libraries__.litecommands.implementation.LiteFactory;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsBuilder;
import org.bukkit.Server;

public final class LiteBukkitFactory
{
    private LiteBukkitFactory() {
    }
    
    public static LiteCommandsBuilder<CommandSender> builder(final Server server, final String fallbackPrefix) {
        return builder(server, fallbackPrefix, false);
    }
    
    public static LiteCommandsBuilder<CommandSender> builder(final Server server, final String fallbackPrefix, final boolean nativePermissions) {
        final LiteBukkitRegistryPlatform registryPlatform = new LiteBukkitRegistryPlatform(server, fallbackPrefix, nativePermissions);
        return LiteFactory.builder(CommandSender.class).typeBind(Server.class, () -> server).resultHandler(String.class, new StringHandler()).platform(registryPlatform).afterRegister((builder, platform, injector, executeResultHandler, commandService) -> registryPlatform.setExecuteResultHandler(executeResultHandler));
    }
}

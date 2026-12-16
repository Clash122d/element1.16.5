// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import ru.elementcraft.commons.paper.location.LocationSerializer;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.warps.repository.entity.WarpData;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "ElementWarps.warplist" })
@Route(name = "warp", aliases = { "tpwarp", "warptp", "warps", "tpwarps", "warpstp" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/warps/commands/WarpCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "warpList", "", "sender", "Lorg/bukkit/command/CommandSender;", "warpTp", "player", "Lorg/bukkit/entity/Player;", "warp", "Lru/elementcraft/warps/repository/entity/WarpData;", "element-warps" })
public final class WarpCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    
    @Inject
    public WarpCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.configurationProvider = configurationProvider;
        this.server = server;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Execute(max = 0)
    public final void warpList(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.server.dispatchCommand(sender, "listwarp");
    }
    
    @Execute
    public final void warpTp(@NotNull final Player player, @Arg @NotNull final WarpData warp) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)warp, "warp");
        final ComponentLike componentLike = (ComponentLike)this.getConfig().getMessageTeleported();
        final String s = "{warp}";
        final String name = warp.getName();
        Intrinsics.checkNotNull((Object)name);
        player.sendMessage(AdventureExtensionsKt.replace(componentLike, s, name));
        final LocationSerializer.Companion companion = LocationSerializer.Companion;
        final Server server = this.server;
        final String location = warp.getLocation();
        Intrinsics.checkNotNull((Object)location);
        player.teleport(companion.fromString(server, location).clone());
    }
}

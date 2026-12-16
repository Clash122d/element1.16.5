// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.warps.repository.entity.WarpData;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.repository.WarpRepository;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "ElementWarps.delwarp" })
@Route(name = "delwarp", aliases = { "warpdel", "delwarps", "warpsdel" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/warps/commands/DelWarpCommand;", "", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "warp", "Lru/elementcraft/warps/repository/entity/WarpData;", "element-warps" })
public final class DelWarpCommand
{
    @NotNull
    private final WarpRepository warpRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public DelWarpCommand(@NotNull final WarpRepository warpRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)warpRepository, "warpRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.warpRepository = warpRepository;
        this.configurationProvider = configurationProvider;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute
    public final void onCommand(@NotNull final Player player, @Arg @NotNull final WarpData warp) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)warp, "warp");
        if (CollectionsKt.contains((Iterable)this.getConfig().getAdminWarps(), (Object)warp.getName()) && !player.hasPermission("ElementWarps.delwarp.admin")) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageNoPermission());
            return;
        }
        if (!Intrinsics.areEqual((Object)warp.getOwnerPlayerUuid(), (Object)player.getUniqueId()) && !player.hasPermission("ElementWarps.delwarp.other")) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageYouCantDeleteAnotherPlayersWarp());
            return;
        }
        this.warpRepository.delete(warp);
        final ComponentLike componentLike = (ComponentLike)this.getConfig().getMessageWarpSuccessfullyDeleted();
        final String s = "{warp}";
        final String name = warp.getName();
        Intrinsics.checkNotNull((Object)name);
        player.sendMessage(AdventureExtensionsKt.replace(componentLike, s, name));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import java.time.Instant;
import ru.elementcraft.commons.paper.location.UnmodifiableLocation;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.universal.ExtensionsKt;
import ru.elementcraft.commons.universal.DateTimeFormatters;
import ru.elementcraft.commons.paper.location.LocationSerializer;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.warps.repository.entity.WarpData;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.warps.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "ElementWarps.warpinfo" })
@Route(name = "infowarp", aliases = { "warpinfo", "warpsinfo", "infowarps" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0012""" }, d2 = { "Lru/elementcraft/warps/commands/InfoWarpCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "warp", "Lru/elementcraft/warps/repository/entity/WarpData;", "element-warps" })
public final class InfoWarpCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    
    @Inject
    public InfoWarpCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.configurationProvider = configurationProvider;
        this.server = server;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @Async
    @Execute
    public final void onCommand(@NotNull final Player player, @Arg @NotNull final WarpData warp) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)warp, "warp");
        final Server server = this.server;
        final UUID ownerPlayerUuid = warp.getOwnerPlayerUuid();
        Intrinsics.checkNotNull((Object)ownerPlayerUuid);
        final OfflinePlayer offlinePlayer = server.getOfflinePlayer(ownerPlayerUuid);
        if (offlinePlayer != null) {
            final String name = offlinePlayer.getName();
            if (name != null) {
                final String ownerName = name;
                final LocationSerializer.Companion companion = LocationSerializer.Companion;
                final Server server2 = this.server;
                final String location2 = warp.getLocation();
                Intrinsics.checkNotNull((Object)location2);
                final UnmodifiableLocation location = companion.fromString(server2, location2);
                final Instant creationDate2 = warp.getCreationDate();
                String format;
                if (creationDate2 == null || (format = ExtensionsKt.format(creationDate2, DateTimeFormatters.Companion.getYearMouthDayHourMinuteSecond())) == null) {
                    format = "\u043d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e";
                }
                final String creationDate = format;
                final ComponentLike componentLike = (ComponentLike)this.getConfig().getMessageWarpInformation();
                final String s = "{warp}";
                final String name2 = warp.getName();
                Intrinsics.checkNotNull((Object)name2);
                final ComponentLike componentLike2 = (ComponentLike)AdventureExtensionsKt.replace(componentLike, s, name2);
                final String s2 = "{world}";
                final String name3 = location.getWorld().getName();
                Intrinsics.checkNotNullExpressionValue((Object)name3, "getName(...)");
                player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace(componentLike2, s2, name3), "{x}", String.valueOf((int)location.getX())), "{y}", String.valueOf((int)location.getY())), "{z}", String.valueOf((int)location.getZ())), "{owner}", ownerName), "{creation_date}", creationDate));
            }
        }
    }
}

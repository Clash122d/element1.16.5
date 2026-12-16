// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.commands;

import java.util.Map;
import kotlin.sequences.SequencesKt;
import kotlin.collections.MapsKt;
import net.luckperms.api.LuckPermsProvider;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.UUID;
import ru.elementcraft.warps.repository.entity.WarpData;
import java.time.Instant;
import ru.elementcraft.commons.paper.location.LocationSerializer;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import kotlin.text.Regex;
import java.util.Locale;
import kotlin.text.StringsKt;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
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

@Permission({ "ElementWarps.setwarp" })
@Route(name = "setwarp", aliases = { "warpset", "setwarps", "warpsset" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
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
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010	\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/warps/commands/SetWarpCommand;", "", "warpRepository", "Lru/elementcraft/warps/repository/WarpRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/warps/configuration/Configuration;", "<init>", "(Lru/elementcraft/warps/repository/WarpRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/warps/configuration/Configuration;", "onCommand", "", "player", "Lorg/bukkit/entity/Player;", "name", "", "getWarpsPlayerCanCreate", "", "element-warps" })
public final class SetWarpCommand
{
    @NotNull
    private final WarpRepository warpRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public SetWarpCommand(@NotNull final WarpRepository warpRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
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
    public final void onCommand(@NotNull final Player player, @Arg @NotNull final String name) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)name, "name");
        final String lowerCase = StringsKt.trim((CharSequence)name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
        final String cleanedName = lowerCase;
        if (!new Regex("^[a-zA-Z\u0430-\u044f\u0410-\u042f0-9_]+$").matches((CharSequence)cleanedName)) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageInvalidWarpName());
            return;
        }
        if (cleanedName.length() > 12) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageWarpNameTooLong());
            return;
        }
        final WarpRepository warpRepository = this.warpRepository;
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final long currentWarpsCount = warpRepository.countWarpsByOwner(uniqueId);
        final int limit = this.getWarpsPlayerCanCreate(player);
        if (currentWarpsCount >= limit) {
            player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)this.getConfig().getMessageWarpLimit(), "{limit}", String.valueOf(limit)), "{current}", String.valueOf(currentWarpsCount)));
            return;
        }
        if (this.warpRepository.findWarpByName(cleanedName) != null) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageAlreadyExists());
            return;
        }
        final Location location2 = player.getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location2, "getLocation(...)");
        final Location location = location2;
        final Material type = location.getBlock().getType();
        Intrinsics.checkNotNullExpressionValue((Object)type, "getType(...)");
        final Material blockType = type;
        if (blockType.isOccluding()) {
            player.sendMessage((ComponentLike)this.getConfig().getMessageBeInAnEmptyBlock());
            return;
        }
        final WarpRepository warpRepository2 = this.warpRepository;
        final String name2 = cleanedName;
        final UUID uniqueId2 = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final String string = LocationSerializer.Companion.toString(location);
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        warpRepository2.create(new WarpData(name2, uniqueId2, string, now));
        player.sendMessage(AdventureExtensionsKt.replace((ComponentLike)this.getConfig().getMessageWarpSuccessfullySet(), "{name}", cleanedName));
    }
    
    private final int getWarpsPlayerCanCreate(final Player player) {
        final Map permissionMap2 = LuckPermsProvider.get().getPlayerAdapter((Class)Player.class).getUser((Object)player).getCachedData().getPermissionData().getPermissionMap();
        Intrinsics.checkNotNullExpressionValue((Object)permissionMap2, "getPermissionMap(...)");
        final Map permissionMap = permissionMap2;
        final Integer n = (Integer)SequencesKt.maxOrNull(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(permissionMap), SetWarpCommand::getWarpsPlayerCanCreate$lambda$0), SetWarpCommand::getWarpsPlayerCanCreate$lambda$1), SetWarpCommand::getWarpsPlayerCanCreate$lambda$2), SetWarpCommand::getWarpsPlayerCanCreate$lambda$3));
        return (n != null) ? n : 0;
    }
    
    private static final boolean getWarpsPlayerCanCreate$lambda$0(final Map.Entry it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return Intrinsics.areEqual(it.getValue(), (Object)true);
    }
    
    private static final String getWarpsPlayerCanCreate$lambda$1(final Map.Entry it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getKey();
    }
    
    private static final boolean getWarpsPlayerCanCreate$lambda$2(final String it) {
        Intrinsics.checkNotNull((Object)it);
        return StringsKt.startsWith$default(it, "elementwarps.max.", false, 2, (Object)null);
    }
    
    private static final Integer getWarpsPlayerCanCreate$lambda$3(final String it) {
        Intrinsics.checkNotNull((Object)it);
        return StringsKt.toIntOrNull(StringsKt.removePrefix(it, (CharSequence)"elementwarps.max."));
    }
}

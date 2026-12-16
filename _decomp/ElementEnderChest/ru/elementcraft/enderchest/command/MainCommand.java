// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.command;

import org.bukkit.plugin.PluginManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import java.util.Collection;
import ru.elementcraft.enderchest.event.EnderChestSlotGetQuestEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import kotlin.collections.ArraysKt;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.enderchest.service.SlotService;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.enderchest.service.StorageService;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Route(name = "elementenderchest")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000>
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0007J$\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/enderchest/command/MainCommand;", "", "storageService", "Lru/elementcraft/enderchest/service/StorageService;", "rowsService", "Lru/elementcraft/enderchest/service/SlotService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "<init>", "(Lru/elementcraft/enderchest/service/StorageService;Lru/elementcraft/enderchest/service/SlotService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "resetSlots", "", "sender", "Lorg/bukkit/command/CommandSender;", "reset", "reload", "first", "player", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "give", "row", "", "element-ender-chest" })
public final class MainCommand
{
    @NotNull
    private final StorageService storageService;
    @NotNull
    private final SlotService rowsService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public MainCommand(@NotNull final StorageService storageService, @NotNull final SlotService rowsService, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)storageService, "storageService");
        Intrinsics.checkNotNullParameter((Object)rowsService, "rowsService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.storageService = storageService;
        this.rowsService = rowsService;
        this.configurationProvider = configurationProvider;
    }
    
    @Execute(route = "slotsreset")
    @Async
    @Permission({ "ElementEnderChest.reset" })
    public final void resetSlots(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.rowsService.reset();
    }
    
    @Execute(route = "reset")
    @Async
    @Permission({ "ElementEnderChest.reset" })
    public final void reset(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.storageService.clear();
        this.rowsService.reset();
    }
    
    @Execute(route = "reload")
    @Async
    @Permission({ "ElementEnderChest.reload" })
    public final void reload(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.configurationProvider.reload();
        sender.sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getSuccessfulReload());
    }
    
    @Execute(route = "first")
    @Async
    @Permission({ "ElementEnderChest.give" })
    public final void first(@NotNull final CommandSender sender, @Arg @NotNull final LocalOfflinePlayer player) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final SlotService rowsService = this.rowsService;
        final String name = player.getName();
        if (name == null) {
            return;
        }
        final int[] slots = rowsService.getSlots(name);
        final int first = ArraysKt.first(slots);
        if (27 <= first && first < 36) {
            final PluginManager pluginManager = Bukkit.getPluginManager();
            final String name2 = player.getName();
            if (name2 == null) {
                return;
            }
            pluginManager.callEvent((Event)new EnderChestSlotGetQuestEvent(name2, player.getUuid(), first));
            final SlotService rowsService2 = this.rowsService;
            final String name3 = player.getName();
            if (name3 == null) {
                return;
            }
            rowsService2.saveSlots(name3, CollectionsKt.toIntArray((Collection)ArraysKt.slice(slots, RangesKt.until(1, slots.length))));
        }
        final String successfulGive = ((Configuration)this.configurationProvider.get()).getMessages().getSuccessfulGive();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        final String name4 = player.getName();
        if (name4 == null) {
            return;
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name4);
        sender.sendMessage(ExtensionsKt.parseMiniMessage$default(successfulGive, array, (MiniMessage)null, 2, (Object)null));
    }
    
    @Async
    @Execute(route = "give")
    @Permission({ "ElementEnderChest.give" })
    public final void give(@NotNull final CommandSender sender, @Arg @NotNull final LocalOfflinePlayer player, @Arg final int row) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        if (player.getName() == null) {
            return;
        }
        final SlotService rowsService = this.rowsService;
        final String name = player.getName();
        if (name == null) {
            return;
        }
        SlotService.giveSlot$default(rowsService, name, row, false, 4, null);
        final String successfulGive = ((Configuration)this.configurationProvider.get()).getMessages().getSuccessfulGive();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        final String name2 = player.getName();
        if (name2 == null) {
            return;
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name2);
        sender.sendMessage(ExtensionsKt.parseMiniMessage$default(successfulGive, array, (MiniMessage)null, 2, (Object)null));
    }
}

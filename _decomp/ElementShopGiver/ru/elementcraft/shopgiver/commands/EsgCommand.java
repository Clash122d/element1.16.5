// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.commands;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.command.CommandSender;
import ru.elementcraft.shopgiver.UniqueItemType;
import ru.elementcraft.shopgiver.ScrollItemType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.shopgiver.services.CustomItemService;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "esg")
@Permission({ "elementshopgiver.command" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000B
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010	\u001a\u00020
                                                   2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0007J\u001c\u0010\r\u001a\u00020
                                                   2\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J\u001c\u0010\u0010\u001a\u00020
                                                   2\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J&\u0010\u0011\u001a\u00020
                                                   2\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u000fH\u0007J&\u0010\u0015\u001a\u00020
                                                   2\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u000fH\u0007J&\u0010\u0016\u001a\u00020
                                                   2\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u000fH\u0007J\u0010\u0010\u0018\u001a\u00020
                                                   2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020
                                                   2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/shopgiver/commands/EsgCommand;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "customItemService", "Lru/elementcraft/shopgiver/services/CustomItemService;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/shopgiver/services/CustomItemService;)V", "giveSpawnerPickaxe", "", "target", "Lorg/bukkit/entity/Player;", "giveExpBottle", "level", "", "givePotionStacker", "giveScroll", "name", "", "amount", "giveUniqueItem", "giveTotem", "itemAmount", "nbt", "sender", "Lorg/bukkit/command/CommandSender;", "reload", "toFormattedLegacyString", "original", "element-shop-giver" })
public final class EsgCommand
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final CustomItemService customItemService;
    
    @Inject
    public EsgCommand(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CustomItemService customItemService) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)customItemService, "customItemService");
        this.configurationProvider = configurationProvider;
        this.customItemService = customItemService;
    }
    
    @Execute(route = "give spawner_pickaxe")
    public final void giveSpawnerPickaxe(@Arg @NotNull final Player target) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        target.getInventory().addItem(new ItemStack[] { this.customItemService.createSpawnerPickaxeItem() });
    }
    
    @Execute(route = "give exp_bottle")
    public final void giveExpBottle(@Arg @NotNull final Player target, @Arg final int level) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final ItemStack item = this.customItemService.createExpBottleItem(level);
        if (item == null) {
            throw new IllegalArgumentException("Exp bottle with level " + level + " not exists");
        }
        target.getInventory().addItem(new ItemStack[] { item });
    }
    
    @Execute(route = "give potion_stacker")
    public final void givePotionStacker(@Arg @NotNull final Player target, @Arg final int level) {
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final ItemStack item = this.customItemService.createPotionStackerItem(level);
        if (item == null) {
            throw new IllegalArgumentException("Potion stacker with level " + level + " not exists");
        }
        target.getInventory().addItem(new ItemStack[] { item });
    }
    
    @Execute(route = "give scroll")
    public final void giveScroll(@Arg @NotNull final String name, @Arg @NotNull final Player target, @Arg final int amount) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        ScrollItemType scrollItemType = null;
        try {
            final Locale default1 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue((Object)default1, "getDefault(...)");
            final String upperCase = name.toUpperCase(default1);
            Intrinsics.checkNotNullExpressionValue((Object)upperCase, "toUpperCase(...)");
            scrollItemType = ScrollItemType.valueOf(upperCase);
        }
        catch (final Exception ex) {
            return;
        }
        final ItemStack item = this.customItemService.createScrollItem(scrollItemType, amount);
        target.getInventory().addItem(new ItemStack[] { item });
    }
    
    @Execute(route = "give uniqueitem")
    public final void giveUniqueItem(@Arg @NotNull final String name, @Arg @NotNull final Player target, @Arg final int amount) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        UniqueItemType uniqueItemType = null;
        try {
            final Locale default1 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue((Object)default1, "getDefault(...)");
            final String upperCase = name.toUpperCase(default1);
            Intrinsics.checkNotNullExpressionValue((Object)upperCase, "toUpperCase(...)");
            uniqueItemType = UniqueItemType.valueOf(upperCase);
        }
        catch (final Exception ex) {
            return;
        }
        final ItemStack item = this.customItemService.createUniqueItem(uniqueItemType, amount);
        target.getInventory().addItem(new ItemStack[] { item });
    }
    
    @Execute(route = "give totem")
    public final void giveTotem(@Arg @NotNull final String name, @Arg @NotNull final Player target, @Arg final int itemAmount) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        final ItemStack item = this.customItemService.createTotemItem(name, itemAmount);
        if (item == null) {
            return;
        }
        target.getInventory().addItem(new ItemStack[] { item });
    }
    
    @Execute(route = "nbt")
    public final void nbt(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        if (!(sender instanceof Player)) {
            return;
        }
        final ItemStack itemInMainHand = ((Player)sender).getInventory().getItemInMainHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInMainHand, "getItemInMainHand(...)");
        final ItemStack item = itemInMainHand;
        NBT.get(item, EsgCommand::nbt$lambda$0);
    }
    
    @Execute(route = "reload")
    public final void reload(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        this.configurationProvider.reload();
        sender.sendMessage("Configuration successfully reloaded!");
    }
    
    private final String toFormattedLegacyString(final String original) {
        final String serialize = LegacyComponentSerializer.legacySection().serialize(MiniMessage.miniMessage().deserialize((Object)original));
        Intrinsics.checkNotNullExpressionValue((Object)serialize, "serialize(...)");
        return serialize;
    }
    
    private static final void nbt$lambda$0(final CommandSender $sender, final ReadableItemNBT it) {
        $sender.sendMessage("NBT: " + it);
    }
}

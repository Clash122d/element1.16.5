// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.InventoryView;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.Material;
import ru.elementcraft.wgaddons.commands.AnvilCommand;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryView;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020	J\u0010\u0010
                                                   \u001a\u00020	2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020	2\u0006\u0010\u000b\u001a\u00020\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/wgaddons/listener/AnvilListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;)V", "setup", "", "onInventoryClickEvent", "event", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "onPrepareAnvilEvent", "Lorg/bukkit/event/inventory/PrepareAnvilEvent;", "element-wg-addons" })
public final class AnvilListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    
    @Inject
    public AnvilListener(@NotNull final Plugin plugin, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.plugin = plugin;
        this.server = server;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler
    public final void onInventoryClickEvent(@NotNull final InventoryClickEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        if (!(event.getView() instanceof CraftInventoryView)) {
            return;
        }
        final InventoryView view = event.getView();
        Intrinsics.checkNotNull((Object)view, "null cannot be cast to non-null type org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryView");
        final CraftInventoryView craftInventoryView = (CraftInventoryView)view;
        if (!(craftInventoryView.getHandle() instanceof AnvilCommand.CustomContainerAnvil)) {
            return;
        }
        final HumanEntity whoClicked = event.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)whoClicked;
        final int rawSlot = event.getRawSlot();
        if (rawSlot == event.getView().convertSlot(rawSlot) && rawSlot == 2) {
            if (event.getCurrentItem() != null) {
                final ItemStack currentItem = event.getCurrentItem();
                if (((currentItem != null) ? currentItem.getType() : null) != Material.AIR) {
                    player.playSound(player.getLocation(), Sound.BLOCK_ANVIL_USE, 1.0f, 1.0f);
                    if (!player.hasPermission("anvil.colour")) {
                        return;
                    }
                    final ItemStack currentItem2;
                    final ItemStack item = currentItem2 = event.getCurrentItem();
                    final ItemMeta itemMeta;
                    final ItemMeta meta = itemMeta = ((currentItem2 != null) ? currentItem2.getItemMeta() : null);
                    if (itemMeta != null) {
                        final ItemMeta it = itemMeta;
                        final int n = 0;
                        final String displayName2 = meta.getDisplayName();
                        Intrinsics.checkNotNullExpressionValue((Object)displayName2, "getDisplayName(...)");
                        final String displayName = displayName2;
                        final String translateAlternateColorCodes = ChatColor.translateAlternateColorCodes('&', displayName);
                        Intrinsics.checkNotNullExpressionValue((Object)translateAlternateColorCodes, "translateAlternateColorCodes(...)");
                        final String serialize = translateAlternateColorCodes;
                        meta.setDisplayName(serialize);
                    }
                }
            }
        }
    }
    
    @EventHandler
    public final void onPrepareAnvilEvent(@NotNull final PrepareAnvilEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!(event.getView().getPlayer() instanceof Player)) {
            return;
        }
        if (!(event.getView() instanceof CraftInventoryView)) {
            return;
        }
        final InventoryView view = event.getView();
        Intrinsics.checkNotNull((Object)view, "null cannot be cast to non-null type org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryView");
        final CraftInventoryView craftInventoryView = (CraftInventoryView)view;
        if (!(craftInventoryView.getHandle() instanceof AnvilCommand.CustomContainerAnvil)) {
            return;
        }
        final HumanEntity player2 = event.getView().getPlayer();
        Intrinsics.checkNotNull((Object)player2, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)player2;
        if (!player.hasPermission("anvil.colour")) {
            return;
        }
        final ItemStack result;
        final ItemStack item = result = event.getResult();
        final ItemMeta itemMeta;
        final ItemMeta meta = itemMeta = ((result != null) ? result.getItemMeta() : null);
        if (itemMeta != null) {
            final ItemMeta it = itemMeta;
            final int n = 0;
            final String displayName2 = meta.getDisplayName();
            if (displayName2 == null) {
                return;
            }
            final String displayName = displayName2;
            final String translateAlternateColorCodes = ChatColor.translateAlternateColorCodes('&', displayName);
            Intrinsics.checkNotNullExpressionValue((Object)translateAlternateColorCodes, "translateAlternateColorCodes(...)");
            final String serialize = translateAlternateColorCodes;
            meta.setDisplayName(serialize);
        }
    }
}

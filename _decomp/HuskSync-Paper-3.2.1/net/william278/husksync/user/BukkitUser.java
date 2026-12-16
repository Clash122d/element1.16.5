// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.user;

import net.william278.husksync.libraries.triumphgui.builder.gui.BaseGuiBuilder;
import org.bukkit.event.inventory.InventoryCloseEvent;
import net.william278.husksync.libraries.triumphgui.guis.StorageGui;
import org.bukkit.entity.HumanEntity;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import net.william278.husksync.libraries.triumphgui.guis.Gui;
import net.william278.husksync.libraries.triumphgui.builder.gui.StorageBuilder;
import net.william278.husksync.data.BukkitData;
import java.util.function.Consumer;
import net.william278.husksync.data.Data;
import java.util.logging.Level;
import net.william278.husksync.libraries.advancement.display.FrameType;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;
import net.william278.husksync.libraries.andjam.Toast;
import net.william278.husksync.BukkitHuskSync;
import net.william278.husksync.util.BukkitKeyedAdapter;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.entity.Player;
import net.william278.husksync.HuskSync;
import net.william278.husksync.data.BukkitUserDataHolder;

public class BukkitUser extends OnlineUser implements BukkitUserDataHolder
{
    private final HuskSync plugin;
    private final Player player;
    
    private BukkitUser(@NotNull final Player player, @NotNull final HuskSync plugin) {
        super(player.getUniqueId(), player.getName());
        this.player = player;
        this.plugin = plugin;
    }
    
    @NotNull
    @ApiStatus.Internal
    public static BukkitUser adapt(@NotNull final Player player, @NotNull final HuskSync plugin) {
        return new BukkitUser(player, plugin);
    }
    
    @NotNull
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public boolean isOffline() {
        return this.player == null || !this.player.isOnline();
    }
    
    @Override
    public void sendToast(@NotNull final MineDown title, @NotNull final MineDown description, @NotNull final String iconMaterial, @NotNull final String backgroundType) {
        try {
            final Material material = BukkitKeyedAdapter.matchMaterial(iconMaterial);
            Toast.builder((JavaPlugin)this.plugin).setTitle(title.toComponent()).setDescription(description.toComponent()).setIcon((material != null) ? material : Material.BARRIER).setFrameType(FrameType.valueOf(backgroundType)).build().show(this.player);
        }
        catch (final Throwable e) {
            this.plugin.log(Level.WARNING, "Failed to send toast to player " + this.player.getName(), e);
        }
    }
    
    @Override
    public void showGui(@NotNull final Data.Items items, @NotNull final MineDown title, final boolean editable, final int size, @NotNull final Consumer<Data.Items> onClose) {
        final ItemStack[] contents = ((BukkitData.Items)items).getContents();
        final StorageBuilder builder = ((BaseGuiBuilder<G, StorageBuilder>)Gui.storage()).rows((int)Math.ceil(size / 9.0));
        if (!editable) {
            builder.disableAllInteractions();
        }
        final StorageGui gui = ((BaseGuiBuilder<G, StorageBuilder>)((BaseGuiBuilder<G, StorageBuilder>)builder).enableOtherActions().apply(a -> a.getInventory().setContents(contents))).title(title.toComponent()).create();
        gui.setCloseGuiAction(close -> onClose.accept(BukkitData.Items.ItemArray.adapt(Arrays.stream(close.getInventory().getContents()).limit(size).toArray(ItemStack[]::new))));
        this.plugin.runSync(() -> gui.open((HumanEntity)this.player));
    }
    
    @Override
    public boolean hasPermission(@NotNull final String node) {
        return this.player.hasPermission(node);
    }
    
    @Override
    public boolean isDead() {
        return this.player.getHealth() <= 0.0;
    }
    
    @Override
    public boolean isLocked() {
        return this.plugin.getLockedPlayers().contains(this.player.getUniqueId());
    }
    
    @Override
    public boolean isNpc() {
        return this.player.hasMetadata("NPC");
    }
    
    @NotNull
    @Override
    public Player getBukkitPlayer() {
        return this.player;
    }
    
    @NotNull
    @ApiStatus.Internal
    @Override
    public HuskSync getPlugin() {
        return this.plugin;
    }
}

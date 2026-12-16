// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.TextUtils;
import com.sk89q.worldedit.entity.BaseEntity;
import org.bukkit.plugin.Plugin;
import java.nio.charset.StandardCharsets;
import com.sk89q.util.StringUtil;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import com.sk89q.wepif.VaultResolver;
import com.sk89q.worldedit.world.gamemode.GameModes;
import java.util.Locale;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import org.bukkit.OfflinePlayer;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.math.Vector3;
import org.bukkit.command.CommandSender;
import com.sk89q.worldedit.util.formatting.text.adapter.bukkit.TextAdapter;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.bukkit.entity.Item;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.Material;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.HandSide;
import java.util.UUID;
import java.util.Map;
import com.fastasyncworldedit.core.configuration.Settings;
import javax.annotation.Nonnull;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.extension.platform.AbstractPlayerActor;

public class BukkitPlayer extends AbstractPlayerActor
{
    private final org.bukkit.entity.Player player;
    private final WorldEditPlugin plugin;
    private final PermissionAttachment permAttachment;
    
    @Deprecated
    public BukkitPlayer(@Nullable final org.bukkit.entity.Player player) {
        super((player != null) ? getExistingMap(WorldEditPlugin.getInstance(), player) : new ConcurrentHashMap<String, Object>());
        this.plugin = WorldEditPlugin.getInstance();
        this.player = player;
        this.permAttachment = this.plugin.getPermissionAttachmentManager().getOrAddAttachment(player);
    }
    
    @Deprecated
    public BukkitPlayer(@Nonnull final WorldEditPlugin plugin, @Nullable final org.bukkit.entity.Player player) {
        this.plugin = plugin;
        this.player = player;
        this.permAttachment = plugin.getPermissionAttachmentManager().getOrAddAttachment(player);
        if (player != null && Settings.settings().CLIPBOARD.USE_DISK) {
            final BukkitPlayer cached = WorldEditPlugin.getInstance().getCachedPlayer(player);
            if (cached == null) {
                this.loadClipboardFromDisk();
            }
        }
    }
    
    private static Map<String, Object> getExistingMap(final WorldEditPlugin plugin, final org.bukkit.entity.Player player) {
        final BukkitPlayer cached = plugin.getCachedPlayer(player);
        if (cached != null) {
            return cached.getRawMeta();
        }
        return new ConcurrentHashMap<String, Object>();
    }
    
    @Override
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Override
    public BaseItemStack getItemInHand(final HandSide handSide) {
        final ItemStack itemStack = (handSide == HandSide.MAIN_HAND) ? this.player.getInventory().getItemInMainHand() : this.player.getInventory().getItemInOffHand();
        return BukkitAdapter.adapt(itemStack);
    }
    
    @Override
    public BaseBlock getBlockInHand(final HandSide handSide) throws WorldEditException {
        final ItemStack itemStack = (handSide == HandSide.MAIN_HAND) ? this.player.getInventory().getItemInMainHand() : this.player.getInventory().getItemInOffHand();
        return BukkitAdapter.asBlockState(itemStack).toBaseBlock();
    }
    
    @Override
    public String getName() {
        return this.player.getName();
    }
    
    @Override
    public String getDisplayName() {
        return this.player.getDisplayName();
    }
    
    @Override
    public void giveItem(final BaseItemStack itemStack) {
        final PlayerInventory inv = this.player.getInventory();
        final ItemStack newItem = BukkitAdapter.adapt(itemStack);
        TaskManager.taskManager().sync(() -> {
            if (itemStack.getType().getId().equalsIgnoreCase(WorldEdit.getInstance().getConfiguration().wandItem)) {
                inv.remove(newItem);
            }
            final ItemStack item = this.player.getInventory().getItemInMainHand();
            this.player.getInventory().setItemInMainHand(newItem);
            final HashMap overflow = inv.addItem(new ItemStack[] { item });
            if (!overflow.isEmpty()) {
                overflow.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<Integer, ItemStack> entry = iterator.next();
                    final ItemStack stack = entry.getValue();
                    if (stack.getType() != Material.AIR && stack.getAmount() > 0) {
                        final Item dropped = this.player.getWorld().dropItem(this.player.getLocation(), stack);
                        final PlayerDropItemEvent event = new PlayerDropItemEvent(this.player, dropped);
                        Bukkit.getPluginManager().callEvent((Event)event);
                        if (event.isCancelled()) {
                            dropped.remove();
                        }
                        else {
                            continue;
                        }
                    }
                }
            }
            this.player.updateInventory();
            return null;
        });
    }
    
    @Deprecated
    @Override
    public void printRaw(final String msg) {
        for (final String part : msg.split("\n")) {
            this.player.sendMessage(part);
        }
    }
    
    @Deprecated
    @Override
    public void print(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.player.sendMessage("§d" + part);
        }
    }
    
    @Deprecated
    @Override
    public void printDebug(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.player.sendMessage("§7" + part);
        }
    }
    
    @Deprecated
    @Override
    public void printError(final String msg) {
        final String[] split = msg.split("\n");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String part = split[i];
            this.player.sendMessage("§c" + part);
        }
    }
    
    @Override
    public void print(Component component) {
        component = Caption.color(TranslatableComponent.of("prefix", component), this.getLocale());
        TextAdapter.sendMessage((CommandSender)this.player, WorldEditText.format(component, this.getLocale()));
    }
    
    @Override
    public boolean trySetPosition(final Vector3 pos, final float pitch, final float yaw) {
        org.bukkit.World world = this.player.getWorld();
        if (pos instanceof final Location loc) {
            final Extent extent = loc.getExtent();
            if (extent instanceof final World world2) {
                world = Bukkit.getWorld(world2.getName());
            }
        }
        final org.bukkit.World finalWorld = world;
        return TaskManager.taskManager().sync(() -> this.player.teleport(new org.bukkit.Location(finalWorld, pos.getX(), pos.getY(), pos.getZ(), yaw, pitch)));
    }
    
    @Override
    public String[] getGroups() {
        return this.plugin.getPermissionsResolver().getGroups((OfflinePlayer)this.player);
    }
    
    @Override
    public BlockBag getInventoryBlockBag() {
        return new BukkitPlayerBlockBag(this.player);
    }
    
    @Override
    public GameMode getGameMode() {
        return GameModes.get(this.player.getGameMode().name().toLowerCase(Locale.ROOT));
    }
    
    @Override
    public void setGameMode(final GameMode gameMode) {
        this.player.setGameMode(org.bukkit.GameMode.valueOf(gameMode.getId().toUpperCase(Locale.ROOT)));
    }
    
    @Override
    public boolean hasPermission(final String perm) {
        return (!this.plugin.getLocalConfiguration().noOpPermissions && this.player.isOp()) || this.plugin.getPermissionsResolver().hasPermission(this.player.getWorld().getName(), (OfflinePlayer)this.player, perm);
    }
    
    @Override
    public void setPermission(final String permission, final boolean value) {
        boolean usesuperperms = VaultResolver.perms == null;
        if (VaultResolver.perms != null) {
            if (value) {
                if (!VaultResolver.perms.playerAdd(this.player, permission)) {
                    usesuperperms = true;
                }
            }
            else if (!VaultResolver.perms.playerRemove(this.player, permission)) {
                usesuperperms = true;
            }
        }
        if (usesuperperms) {
            this.permAttachment.setPermission(permission, value);
        }
    }
    
    @Override
    public World getWorld() {
        return BukkitAdapter.adapt(this.player.getWorld());
    }
    
    @Override
    public void dispatchCUIEvent(final CUIEvent event) {
        final String[] params = event.getParameters();
        String send = event.getTypeId();
        if (params.length > 0) {
            send = send + "|" + StringUtil.joinString(params, "|");
        }
        this.player.sendPluginMessage((Plugin)this.plugin, "worldedit:cui", send.getBytes(StandardCharsets.UTF_8));
    }
    
    public org.bukkit.entity.Player getPlayer() {
        return this.player;
    }
    
    public boolean isAllowedToFly() {
        return this.player.getAllowFlight();
    }
    
    public void setFlying(final boolean flying) {
        this.player.setFlying(flying);
    }
    
    @Override
    public BaseEntity getState() {
        throw new UnsupportedOperationException("Cannot create a state from this object");
    }
    
    @Override
    public Location getLocation() {
        final org.bukkit.Location nativeLocation = this.player.getLocation();
        final Vector3 position = BukkitAdapter.asVector(nativeLocation);
        return new Location(this.getWorld(), position, nativeLocation.getYaw(), nativeLocation.getPitch());
    }
    
    @Override
    public boolean setLocation(final Location location) {
        return this.player.teleport(BukkitAdapter.adapt(location));
    }
    
    @Override
    public Locale getLocale() {
        return TextUtils.getLocaleByMinecraftTag(this.player.getLocale());
    }
    
    @Override
    public void sendAnnouncements() {
        if (!WorldEditPlugin.getInstance().getLifecycledBukkitImplAdapter().isValid()) {
            this.print(Caption.of("worldedit.version.bukkit.unsupported-adapter", TextComponent.of("https://intellectualsites.github.io/download/fawe.html", TextColor.AQUA).clickEvent(ClickEvent.openUrl("https://intellectualsites.github.io/download/fawe.html"))));
        }
    }
    
    @Nullable
    @Override
    public <T> T getFacet(final Class<? extends T> cls) {
        return null;
    }
    
    @Override
    public SessionKey getSessionKey() {
        return new SessionKeyImpl(this.player);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> void sendFakeBlock(final BlockVector3 pos, final B block) {
        final org.bukkit.Location loc = new org.bukkit.Location(this.player.getWorld(), (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
        if (block == null) {
            this.player.sendBlockChange(loc, this.player.getWorld().getBlockAt(loc).getBlockData());
        }
        else {
            this.player.sendBlockChange(loc, BukkitAdapter.adapt(block));
            final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
            if (adapter != null && block.getBlockType() == BlockTypes.STRUCTURE_BLOCK && block instanceof BaseBlock) {
                final CompoundBinaryTag nbt = ((BaseBlock)block).getNbt();
                if (nbt != null) {
                    adapter.sendFakeNBT(this.player, pos, nbt);
                    adapter.sendFakeOP(this.player);
                }
            }
        }
    }
    
    @Override
    public void sendTitle(final Component title, final Component sub) {
        final String titleStr = WorldEditText.reduceToText(title, this.getLocale());
        final String subStr = WorldEditText.reduceToText(sub, this.getLocale());
        this.player.sendTitle(titleStr, subStr, 0, 70, 20);
    }
    
    @Override
    public void unregister() {
        this.player.removeMetadata("WE", (Plugin)WorldEditPlugin.getInstance());
        this.plugin.getPermissionAttachmentManager().removeAttachment(this.player);
        super.unregister();
    }
    
    static class SessionKeyImpl implements SessionKey
    {
        private final UUID uuid;
        private final String name;
        
        SessionKeyImpl(final org.bukkit.entity.Player player) {
            this.uuid = player.getUniqueId();
            this.name = player.getName();
        }
        
        @Override
        public UUID getUniqueId() {
            return this.uuid;
        }
        
        @Nullable
        @Override
        public String getName() {
            return this.name;
        }
        
        @Override
        public boolean isActive() {
            return Bukkit.getServer().getPlayer(this.uuid) != null;
        }
        
        @Override
        public boolean isPersistent() {
            return true;
        }
    }
}

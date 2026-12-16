// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.providers;

import com.viaversion.viaversion.bukkit.util.NMSUtil;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import java.util.logging.Level;
import com.viaversion.viaversion.util.ReflectionUtil;
import org.bukkit.event.inventory.InventoryType;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.storage.ItemTransactionStorage;
import org.bukkit.entity.Player;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.viaversion.viaversion.bukkit.tasks.v1_11_1to1_12.BukkitInventoryUpdateTask;
import java.util.UUID;
import java.util.Map;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.provider.InventoryQuickMoveProvider;

public class BukkitInventoryQuickMoveProvider extends InventoryQuickMoveProvider
{
    private final Map<UUID, BukkitInventoryUpdateTask> updateTasks;
    private final boolean supported;
    private Class<?> windowClickPacketClass;
    private Object clickTypeEnum;
    private Method nmsItemMethod;
    private Method craftPlayerHandle;
    private Field connection;
    private Method packetMethod;
    
    public BukkitInventoryQuickMoveProvider() {
        this.updateTasks = new ConcurrentHashMap<UUID, BukkitInventoryUpdateTask>();
        this.supported = this.isSupported();
        this.setupReflection();
    }
    
    @Override
    public boolean registerQuickMoveAction(final short windowId, final short slotId, final short actionId, final UserConnection userConnection) {
        if (!this.supported) {
            return false;
        }
        if (slotId < 0) {
            return false;
        }
        if (windowId == 0 && slotId >= 36 && slotId <= 45) {
            final ProtocolVersion protocol = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
            if (protocol.equalTo(ProtocolVersion.v1_8)) {
                return false;
            }
        }
        final ProtocolInfo info = userConnection.getProtocolInfo();
        final UUID uuid = info.getUuid();
        BukkitInventoryUpdateTask updateTask = this.updateTasks.get(uuid);
        final boolean registered = updateTask != null;
        if (!registered) {
            updateTask = new BukkitInventoryUpdateTask(this, uuid);
            this.updateTasks.put(uuid, updateTask);
        }
        updateTask.addItem(windowId, slotId, actionId);
        if (!registered && Via.getPlatform().isPluginEnabled()) {
            Via.getPlatform().runSync(updateTask);
        }
        return true;
    }
    
    public Object buildWindowClickPacket(final Player p, final ItemTransactionStorage storage) {
        if (!this.supported) {
            return null;
        }
        final InventoryView inv = p.getOpenInventory();
        short slotId = storage.slotId();
        final Inventory tinv = inv.getTopInventory();
        final InventoryType tinvtype = (tinv == null) ? null : tinv.getType();
        if (tinvtype != null) {
            final ProtocolVersion protocol = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
            if (protocol.equalTo(ProtocolVersion.v1_8) && tinvtype == InventoryType.BREWING && slotId >= 5 && slotId <= 40) {
                --slotId;
            }
        }
        ItemStack itemstack = null;
        if (slotId <= inv.countSlots()) {
            itemstack = inv.getItem((int)slotId);
        }
        else {
            final String cause = "Too many inventory slots: slotId: " + slotId + " invSlotCount: " + inv.countSlots() + " invType: " + inv.getType() + " topInvType: " + tinvtype;
            Via.getPlatform().getLogger().severe("Failed to get an item to create a window click packet. Please report this issue to the ViaVersion Github: " + cause);
        }
        Object packet = null;
        try {
            packet = this.windowClickPacketClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final Object nmsItem = (itemstack == null) ? null : this.nmsItemMethod.invoke(null, itemstack);
            ReflectionUtil.set(packet, "a", (int)storage.windowId());
            ReflectionUtil.set(packet, "slot", (int)slotId);
            ReflectionUtil.set(packet, "button", 0);
            ReflectionUtil.set(packet, "d", storage.actionId());
            ReflectionUtil.set(packet, "item", nmsItem);
            final ProtocolVersion protocol2 = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
            if (protocol2.equalTo(ProtocolVersion.v1_8)) {
                ReflectionUtil.set(packet, "shift", 1);
            }
            else if (protocol2.newerThanOrEqualTo(ProtocolVersion.v1_9)) {
                ReflectionUtil.set(packet, "shift", this.clickTypeEnum);
            }
        }
        catch (final Exception e) {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Failed to create a window click packet. Please report this issue to the ViaVersion Github: " + e.getMessage(), (Throwable)e);
        }
        return packet;
    }
    
    public boolean sendPacketToServer(final Player p, final Object packet) {
        if (packet == null) {
            return true;
        }
        try {
            final Object entityPlayer = this.craftPlayerHandle.invoke(p, new Object[0]);
            final Object playerConnection = this.connection.get(entityPlayer);
            this.packetMethod.invoke(playerConnection, packet);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Failed to send packet to server", e);
            return false;
        }
        return true;
    }
    
    public void onTaskExecuted(final UUID uuid) {
        this.updateTasks.remove(uuid);
    }
    
    private void setupReflection() {
        if (!this.supported) {
            return;
        }
        try {
            this.windowClickPacketClass = NMSUtil.nms("PacketPlayInWindowClick");
            final ProtocolVersion protocol = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
            if (protocol.newerThanOrEqualTo(ProtocolVersion.v1_9)) {
                final Class<?> eclassz = NMSUtil.nms("InventoryClickType");
                final Object[] constants = (Object[])eclassz.getEnumConstants();
                this.clickTypeEnum = constants[1];
            }
            final Class<?> craftItemStack = NMSUtil.obc("inventory.CraftItemStack");
            this.nmsItemMethod = craftItemStack.getDeclaredMethod("asNMSCopy", ItemStack.class);
        }
        catch (final Exception e) {
            throw new RuntimeException("Couldn't find required inventory classes", e);
        }
        try {
            this.craftPlayerHandle = NMSUtil.obc("entity.CraftPlayer").getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException | ClassNotFoundException e2) {
            throw new RuntimeException("Couldn't find CraftPlayer", e2);
        }
        try {
            this.connection = NMSUtil.nms("EntityPlayer").getDeclaredField("playerConnection");
        }
        catch (final NoSuchFieldException | ClassNotFoundException e2) {
            throw new RuntimeException("Couldn't find Player Connection", e2);
        }
        try {
            this.packetMethod = NMSUtil.nms("PlayerConnection").getDeclaredMethod("a", this.windowClickPacketClass);
        }
        catch (final NoSuchMethodException | ClassNotFoundException e2) {
            throw new RuntimeException("Couldn't find CraftPlayer", e2);
        }
    }
    
    private boolean isSupported() {
        final ProtocolVersion protocol = Via.getAPI().getServerVersion().lowestSupportedProtocolVersion();
        return protocol.newerThanOrEqualTo(ProtocolVersion.v1_8) && protocol.olderThanOrEqualTo(ProtocolVersion.v1_11_1);
    }
}

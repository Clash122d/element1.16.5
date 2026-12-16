// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import de.Keyle.MyPet.api.plugin.MyPetPlugin;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Callable;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.concurrent.TimeoutException;
import org.bukkit.Bukkit;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.events.PacketContainer;
import de.Keyle.MyPet.api.entity.MyPetBukkitPart;
import org.bukkit.entity.Entity;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.ProtocolLibrary;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import com.comphenix.protocol.events.PacketEvent;
import de.Keyle.MyPet.MyPetApi;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import java.util.Set;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("ProtocolLib")
public class ProtocolLibHook implements PluginHook
{
    protected boolean checkTemporaryPlayers;
    private Set<Player> tempBlockedPlayers;
    
    public ProtocolLibHook() {
        this.checkTemporaryPlayers = false;
        new ConcurrentHashMap();
        this.tempBlockedPlayers = (Set<Player>)ConcurrentHashMap.newKeySet();
    }
    
    @Override
    public boolean onEnable() {
        try {
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.17") < 0) {
                this.registerEnderDragonInteractionFix();
            }
            else {
                this.registerSyncEnderDragonInteractionFix();
            }
            this.checkTemporaryPlayers = (ReflectionUtil.getMethod(PacketEvent.class, "isPlayerTemporary", (Class<?>[])new Class[0]) != null);
            if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                this.registerEnderDragonRotationFix19();
            }
            else {
                this.registerEnderDragonRotationFixLegacy();
            }
            return true;
        }
        catch (final Throwable e) {
            return false;
        }
    }
    
    @Override
    public void onDisable() {
        try {
            if (ProtocolLibrary.getProtocolManager() != null) {
                ProtocolLibrary.getProtocolManager().removePacketListeners((Plugin)MyPetApi.getPlugin());
            }
        }
        catch (final Exception ex) {}
    }
    
    private void registerEnderDragonInteractionFix() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(MyPetApi.getPlugin(), new PacketType[] { PacketType.Play.Client.USE_ENTITY }) {
            public void onPacketReceiving(final PacketEvent event) {
                if ((ProtocolLibHook.this.checkTemporaryPlayers && event.isPlayerTemporary()) || event.isCancelled()) {
                    return;
                }
                final PacketContainer packet = event.getPacket();
                if (packet.getType() == PacketType.Play.Client.USE_ENTITY) {
                    final int id = (int)packet.getIntegers().read(0);
                    Entity entity = null;
                    try {
                        entity = (Entity)packet.getEntityModifier(event).readSafely(0);
                    }
                    catch (final RuntimeException ex) {}
                    if (entity == null && event.getPlayer() != null) {
                        entity = MyPetApi.getPlatformHelper().getEntity(id, event.getPlayer().getWorld());
                    }
                    if (entity instanceof MyPetBukkitPart) {
                        entity = (Entity)((MyPetBukkitPart)entity).getPetOwner();
                        packet.getIntegers().write(0, (Object)entity.getEntityId());
                    }
                }
            }
        });
    }
    
    private void registerSyncEnderDragonInteractionFix() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(MyPetApi.getPlugin(), new PacketType[] { PacketType.Play.Client.USE_ENTITY }) {
            public void onPacketReceiving(final PacketEvent event) {
                if ((ProtocolLibHook.this.checkTemporaryPlayers && event.isPlayerTemporary()) || event.isCancelled()) {
                    return;
                }
                if (ProtocolLibHook.this.tempBlockedPlayers.contains(event.getPlayer())) {
                    return;
                }
                ProtocolLibHook.this.tempBlockedPlayers.add(event.getPlayer());
                Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)MyPetApi.getPlugin(), () -> ProtocolLibHook.this.tempBlockedPlayers.remove(event.getPlayer()), 2L);
                final PacketContainer packet = event.getPacket();
                if (packet.getType() == PacketType.Play.Client.USE_ENTITY) {
                    try {
                        final Entity ent = (Entity)ProtocolLibHook.this.ensureMainThread((Supplier<Object>)(() -> {
                            final int id = (int)packet.getIntegers().read(0);
                            Entity entity = null;
                            try {
                                entity = (Entity)packet.getEntityModifier(event).readSafely(0);
                            }
                            catch (final RuntimeException ex) {}
                            if (entity == null && event.getPlayer() != null) {
                                entity = MyPetApi.getPlatformHelper().getEntity(id, event.getPlayer().getWorld());
                            }
                            if (entity instanceof MyPetBukkitPart) {
                                entity = (Entity)((MyPetBukkitPart)entity).getPetOwner();
                            }
                            return entity;
                        }));
                        if (ent != null) {
                            packet.getIntegers().write(0, (Object)ent.getEntityId());
                        }
                    }
                    catch (final TimeoutException e) {}
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }
    
    private <T> T ensureMainThread(final Supplier<T> supplier) throws ExecutionException, InterruptedException, TimeoutException {
        if (Bukkit.isPrimaryThread()) {
            return supplier.get();
        }
        final BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
        final MyPetPlugin plugin = MyPetApi.getPlugin();
        Objects.requireNonNull(supplier);
        return (T)scheduler.callSyncMethod((Plugin)plugin, (Callable)supplier::get).get(100L, TimeUnit.MILLISECONDS);
    }
    
    protected List<PacketType> getFixedPackets() {
        final List<PacketType> types = new ArrayList<PacketType>();
        for (final PacketType pt : PacketType.Play.Server.getInstance().values()) {
            final String name = pt.name();
            switch (name) {
                case "ENTITY_LOOK":
                case "ENTITY_MOVE_LOOK":
                case "REL_ENTITY_MOVE_LOOK":
                case "ENTITY_HEAD_ROTATION":
                case "ENTITY_TELEPORT": {
                    if (pt.isSupported()) {
                        types.add(pt);
                        continue;
                    }
                    continue;
                }
            }
        }
        return types;
    }
    
    private void registerEnderDragonRotationFix19() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(MyPetApi.getPlugin(), this.getFixedPackets()) {
            public void onPacketSending(final PacketEvent event) {
                if ((ProtocolLibHook.this.checkTemporaryPlayers && event.isPlayerTemporary()) || event.isCancelled()) {
                    return;
                }
                final PacketContainer packet = event.getPacket();
                final int id = (int)packet.getIntegers().read(0);
                Entity entity = null;
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.17") < 0) {
                    try {
                        entity = (Entity)packet.getEntityModifier(event).readSafely(0);
                    }
                    catch (final RuntimeException ex) {}
                }
                Label_0147: {
                    if (entity == null) {
                        if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.17") >= 0) {
                            try {
                                entity = (Entity)ProtocolLibHook.this.ensureMainThread((Supplier<Object>)(() -> MyPetApi.getPlatformHelper().getEntity(id, event.getPlayer().getWorld())));
                                break Label_0147;
                            }
                            catch (final TimeoutException e) {
                                return;
                            }
                            catch (final Exception e2) {
                                e2.printStackTrace();
                                break Label_0147;
                            }
                        }
                        entity = MyPetApi.getPlatformHelper().getEntity(id, event.getPlayer().getWorld());
                    }
                }
                if (entity instanceof MyPetBukkitEntity && ((MyPetBukkitEntity)entity).getPetType() == MyPetType.EnderDragon) {
                    byte angle = (byte)packet.getBytes().read(0);
                    angle += 127;
                    packet.getBytes().write(0, (Object)angle);
                }
            }
        });
    }
    
    private void registerEnderDragonRotationFixLegacy() {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(MyPetApi.getPlugin(), this.getFixedPackets()) {
            public void onPacketSending(final PacketEvent event) {
                if ((ProtocolLibHook.this.checkTemporaryPlayers && event.isPlayerTemporary()) || event.isCancelled()) {
                    return;
                }
                final PacketContainer packet = event.getPacket();
                final Entity entity = (Entity)packet.getEntityModifier(event).readSafely(0);
                if (entity instanceof MyPetBukkitEntity && ((MyPetBukkitEntity)entity).getPetType() == MyPetType.EnderDragon) {
                    final String name = packet.getType().name();
                    switch (name) {
                        case "ENTITY_TELEPORT":
                        case "ENTITY_HEAD_ROTATION": {
                            byte angle = (byte)packet.getBytes().read(0);
                            angle += 127;
                            packet.getBytes().write(0, (Object)angle);
                            break;
                        }
                        case "ENTITY_LOOK":
                        case "ENTITY_MOVE_LOOK":
                        case "REL_ENTITY_MOVE_LOOK":
                        case "VEHICLE_MOVE": {
                            byte angle = (byte)packet.getBytes().read(3);
                            angle += 127;
                            packet.getBytes().write(3, (Object)angle);
                            break;
                        }
                    }
                }
            }
        });
    }
}

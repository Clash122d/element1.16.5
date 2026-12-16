// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks.custom;

import java.util.concurrent.Executors;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import java.util.Arrays;
import com.comphenix.protocol.wrappers.PlayerInfoData;
import java.util.List;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.stream.Stream;
import me.realized.duels.spectate.SpectateManagerImpl;
import com.comphenix.protocol.wrappers.EnumWrappers;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.ProtocolLibrary;
import me.realized.duels.util.Log;
import org.bukkit.Bukkit;
import com.comphenix.protocol.ProtocolManager;
import java.util.concurrent.Executor;
import org.bukkit.event.Listener;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class ProtocolLibHook extends PluginHook<DuelsPlugin> implements Listener
{
    public static final String NAME = "ProtocolLib";
    private static final Executor executor;
    private static ProtocolManager protocolManager;
    
    public ProtocolLibHook(final DuelsPlugin plugin) {
        super(plugin, "ProtocolLib");
        if (!Bukkit.getPluginManager().isPluginEnabled("ProtocolLib")) {
            Log.warn("Connection error to ProtocolLib. The spectators cannot be hidden!");
            return;
        }
        ProtocolLibHook.protocolManager = ProtocolLibrary.getProtocolManager();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        Log.info("Connected to ProtocolLib. The spectators will be hiding.");
    }
    
    public static void hideSpectators() {
        ProtocolLibHook.executor.execute(() -> {
            if (ProtocolLibHook.protocolManager != null) {
                Bukkit.getOnlinePlayers().stream();
                DuelsPlugin.getInstance().getSpectateManager();
                final SpectateManagerImpl obj;
                Objects.requireNonNull(obj);
                final Stream stream;
                final Player[] onSpectate = (Player[])stream.filter(obj::isSpectating).toArray(Player[]::new);
                if (onSpectate.length > 0) {
                    sendPacket(null, EnumWrappers.PlayerInfoAction.REMOVE_PLAYER, null, onSpectate);
                    sendPacket(null, EnumWrappers.PlayerInfoAction.ADD_PLAYER, EnumWrappers.NativeGameMode.ADVENTURE, onSpectate);
                }
            }
        });
    }
    
    private static void hideSpectators(final Player player) {
        ProtocolLibHook.executor.execute(() -> {
            Bukkit.getOnlinePlayers().stream();
            DuelsPlugin.getInstance().getSpectateManager();
            final SpectateManagerImpl obj;
            Objects.requireNonNull(obj);
            final Stream stream;
            final Player[] onSpectate = (Player[])stream.filter(obj::isSpectating).toArray(Player[]::new);
            if (onSpectate.length > 0) {
                sendPacket(player, EnumWrappers.PlayerInfoAction.REMOVE_PLAYER, null, onSpectate);
                sendPacket(player, EnumWrappers.PlayerInfoAction.ADD_PLAYER, EnumWrappers.NativeGameMode.ADVENTURE, onSpectate);
            }
        });
    }
    
    private static void sendPacket(@Nullable final Player receiver, final EnumWrappers.PlayerInfoAction action, final EnumWrappers.NativeGameMode gameMode, final Player... onSpectate) {
        final PacketContainer packet = ProtocolLibHook.protocolManager.createPacket(PacketType.Play.Server.PLAYER_INFO);
        packet.getPlayerInfoAction().write(0, (Object)action);
        packet.getPlayerInfoDataLists().write(0, (Object)getData(gameMode, onSpectate));
        if (receiver != null) {
            ProtocolLibHook.protocolManager.sendServerPacket(receiver, packet);
        }
        else {
            ProtocolLibHook.protocolManager.broadcastServerPacket(packet);
        }
    }
    
    private static List<PlayerInfoData> getData(final EnumWrappers.NativeGameMode gameMode, final Player... players) {
        return Arrays.stream(players).map(p -> {
            final WrappedGameProfile profile = WrappedGameProfile.fromPlayer(p);
            final WrappedChatComponent name = WrappedChatComponent.fromText(p.getName());
            final EnumWrappers.NativeGameMode mode = (gameMode == null) ? EnumWrappers.NativeGameMode.fromBukkit(p.getGameMode()) : gameMode;
            return new PlayerInfoData(profile, 0, mode, name);
        }).collect((Collector<? super Object, ?, List<PlayerInfoData>>)Collectors.toList());
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent e) {
        Bukkit.getScheduler().runTaskLater((Plugin)DuelsPlugin.getInstance(), () -> hideSpectators(e.getPlayer()), 5L);
    }
    
    @EventHandler
    public void onRespawn(final PlayerRespawnEvent e) {
        Bukkit.getScheduler().runTaskLater((Plugin)DuelsPlugin.getInstance(), () -> hideSpectators(e.getPlayer()), 5L);
    }
    
    @EventHandler
    public void onTeleport(final PlayerTeleportEvent e) {
        if (e.getFrom().getWorld() == null || e.getTo() == null) {
            return;
        }
        if (!e.getFrom().getWorld().equals(e.getTo().getWorld())) {
            Bukkit.getScheduler().runTaskLater((Plugin)DuelsPlugin.getInstance(), () -> hideSpectators(e.getPlayer()), 5L);
        }
    }
    
    static {
        executor = Executors.newWorkStealingPool();
    }
}

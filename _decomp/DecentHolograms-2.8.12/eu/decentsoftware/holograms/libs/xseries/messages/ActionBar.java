// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries.messages;

import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.Callable;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import eu.decentsoftware.holograms.libs.xseries.ReflectionUtils;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatMessageType;
import java.util.Objects;
import com.google.common.base.Strings;
import javax.annotation.Nullable;
import org.bukkit.entity.Player;
import javax.annotation.Nonnull;
import org.bukkit.plugin.Plugin;
import java.lang.invoke.MethodHandle;

public final class ActionBar
{
    private static final boolean USE_SPIGOT_API;
    private static final MethodHandle CHAT_COMPONENT_TEXT;
    private static final MethodHandle PACKET_PLAY_OUT_CHAT;
    private static final Object CHAT_MESSAGE_TYPE;
    private static final char TIME_SPECIFIER_START = '^';
    private static final char TIME_SPECIFIER_END = '|';
    
    private ActionBar() {
    }
    
    public static void sendActionBar(@Nonnull final Plugin plugin, @Nonnull final Player player, @Nullable final String message) {
        if (!Strings.isNullOrEmpty(message) && message.charAt(0) == '^') {
            final int end = message.indexOf(124);
            if (end != -1) {
                int time = 0;
                try {
                    time = Integer.parseInt(message.substring(1, end)) * 20;
                }
                catch (final NumberFormatException ex) {}
                if (time >= 0) {
                    sendActionBar(plugin, player, message.substring(end + 1), time);
                }
            }
        }
        sendActionBar(player, message);
    }
    
    public static void sendActionBar(@Nonnull final Player player, @Nullable final String message) {
        Objects.requireNonNull(player, "Cannot send action bar to null player");
        Objects.requireNonNull(message, "Cannot send null actionbar message");
        if (ActionBar.USE_SPIGOT_API) {
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
            return;
        }
        try {
            final Object component = ActionBar.CHAT_COMPONENT_TEXT.invoke("{\"text\":\"" + message.replace("\\", "\\\\").replace("\"", "\\\"") + "\"}");
            final Object packet = ActionBar.PACKET_PLAY_OUT_CHAT.invoke(component, ActionBar.CHAT_MESSAGE_TYPE);
            ReflectionUtils.sendPacket(player, packet);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    public static void sendActionBar(@Nonnull final Plugin plugin, @Nonnull final Player player, @Nullable final String message, final long duration) {
        if (duration < 1L) {
            return;
        }
        Objects.requireNonNull(plugin, "Cannot send consistent actionbar with null plugin");
        Objects.requireNonNull(player, "Cannot send actionbar to null player");
        Objects.requireNonNull(message, "Cannot send null actionbar message");
        new BukkitRunnable() {
            long repeater = duration;
            
            public void run() {
                ActionBar.sendActionBar(player, message);
                this.repeater -= 40L;
                if (this.repeater - 40L < -20L) {
                    this.cancel();
                }
            }
        }.runTaskTimerAsynchronously(plugin, 0L, 40L);
    }
    
    public static void sendPlayersActionBar(@Nullable final String message) {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            sendActionBar(player, message);
        }
    }
    
    public static void clearActionBar(@Nonnull final Player player) {
        sendActionBar(player, " ");
    }
    
    public static void clearPlayersActionBar() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            clearActionBar(player);
        }
    }
    
    public static void sendActionBarWhile(@Nonnull final Plugin plugin, @Nonnull final Player player, @Nullable final String message, @Nonnull final Callable<Boolean> callable) {
        new BukkitRunnable() {
            public void run() {
                try {
                    if (!callable.call()) {
                        this.cancel();
                        return;
                    }
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
                ActionBar.sendActionBar(player, message);
            }
        }.runTaskTimerAsynchronously(plugin, 0L, 40L);
    }
    
    public static void sendActionBarWhile(@Nonnull final Plugin plugin, @Nonnull final Player player, @Nullable final Callable<String> message, @Nonnull final Callable<Boolean> callable) {
        new BukkitRunnable() {
            public void run() {
                try {
                    if (!callable.call()) {
                        this.cancel();
                        return;
                    }
                    ActionBar.sendActionBar(player, message.call());
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
        }.runTaskTimerAsynchronously(plugin, 0L, 40L);
    }
    
    static {
        USE_SPIGOT_API = ReflectionUtils.supports(12);
        MethodHandle packet = null;
        MethodHandle chatComp = null;
        Object chatMsgType = null;
        if (!ActionBar.USE_SPIGOT_API) {
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            final Class<?> packetPlayOutChatClass = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutChat");
            final Class<?> iChatBaseComponentClass = ReflectionUtils.getNMSClass("network.chat", "IChatBaseComponent");
            final Class<?> ChatSerializerClass = ReflectionUtils.getNMSClass("network.chat", "IChatBaseComponent$ChatSerializer");
            try {
                chatComp = lookup.findStatic(ChatSerializerClass, "a", MethodType.methodType(iChatBaseComponentClass, String.class));
                final Class<?> chatMessageTypeClass = Class.forName(ReflectionUtils.NMS_PACKAGE + ReflectionUtils.v(17, "network.chat").orElse("") + "ChatMessageType");
                final MethodType type = MethodType.methodType(Void.TYPE, iChatBaseComponentClass, chatMessageTypeClass);
                for (final Object obj : chatMessageTypeClass.getEnumConstants()) {
                    final String name = obj.toString();
                    if (name.equals("GAME_INFO") || name.equalsIgnoreCase("ACTION_BAR")) {
                        chatMsgType = obj;
                        break;
                    }
                }
                packet = lookup.findConstructor(packetPlayOutChatClass, type);
            }
            catch (final NoSuchMethodException | IllegalAccessException | ClassNotFoundException ignored) {
                try {
                    chatMsgType = 2;
                    packet = lookup.findConstructor(packetPlayOutChatClass, MethodType.methodType(Void.TYPE, iChatBaseComponentClass, Byte.TYPE));
                }
                catch (final NoSuchMethodException | IllegalAccessException ex) {
                    ex.printStackTrace();
                }
            }
        }
        CHAT_MESSAGE_TYPE = chatMsgType;
        CHAT_COMPONENT_TEXT = chatComp;
        PACKET_PLAY_OUT_CHAT = packet;
    }
}

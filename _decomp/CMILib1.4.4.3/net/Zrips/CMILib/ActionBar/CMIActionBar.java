// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.ActionBar;

import net.Zrips.CMILib.Messages.CMIMessages;
import net.minecraft.network.chat.ChatMessageType;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import java.util.Iterator;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Version.Version;
import java.util.List;
import java.util.Arrays;
import net.Zrips.CMILib.Container.CMICommandSender;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.UUID;
import java.util.HashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class CMIActionBar
{
    private static Method getHandle;
    private static Method sendPacket;
    private static Field playerConnection;
    private static Class<?> nmsChatSerializer;
    private static Class<?> nmsIChatBaseComponent;
    private static Class<?> packetType;
    private static Class<?> ChatMessageclz;
    private static Class<?> sub;
    private static Object[] consts;
    private static Constructor<?> constructor;
    static HashMap<UUID, repeatingActionBar> actionbarMap;
    
    public static void send(final CommandSender receivingPacket, final String msg) {
        if (receivingPacket instanceof Player) {
            send((Player)receivingPacket, msg);
        }
        else {
            receivingPacket.sendMessage(msg);
        }
    }
    
    public static void send(final CMICommandSender receivingPacket, final String msg) {
        send(receivingPacket, msg, 0);
    }
    
    public static void send(final CMICommandSender receivingPacket, final String msg, final int keepFor) {
        if (receivingPacket.isPlayer()) {
            send(receivingPacket.getPlayer(), msg, keepFor);
        }
        else {
            receivingPacket.sendMessage(msg);
        }
    }
    
    public static void send(final Player receivingPacket, final String msg) {
        send(receivingPacket, msg, 0);
    }
    
    public static void send(final Player receivingPacket, final String msg, final int keepFor) {
        send(Arrays.asList(receivingPacket), msg, keepFor);
    }
    
    public static void send(final List<Player> receivingPacket, final String msg) {
        send(receivingPacket, msg, 0);
    }
    
    public static void send(final List<Player> receivingPacket, String msg, int keepFor) {
        if (receivingPacket == null) {
            return;
        }
        if (msg == null) {
            return;
        }
        keepFor = ((--keepFor < 0) ? 0 : keepFor);
        try {
            if (!Version.getCurrent().isHigher(Version.v1_7_R4) || CMIActionBar.nmsChatSerializer == null) {
                msg = CMIChatColor.translate(msg);
                for (final Player player : receivingPacket) {
                    if (player == null) {
                        continue;
                    }
                    if (!player.isOnline()) {
                        continue;
                    }
                    player.sendMessage(msg);
                }
                return;
            }
            final RawMessage rm = new RawMessage();
            rm.addText(msg);
            final Object serialized = CMIActionBar.nmsChatSerializer.getMethod("a", String.class).invoke(null, CMIChatColor.translate(rm.getRaw()));
            Object p = null;
            for (final Player player2 : receivingPacket) {
                if (player2 == null) {
                    continue;
                }
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                    p = CMIActionBar.constructor.newInstance(serialized, true);
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                    if (Version.isCurrentSubEqual(0)) {
                        p = CMIActionBar.constructor.newInstance(serialized, 2);
                    }
                    else {
                        p = CMIActionBar.constructor.newInstance(serialized, true);
                    }
                }
                else if (Version.isCurrentHigher(Version.v1_15_R1)) {
                    p = CMIActionBar.constructor.newInstance(serialized, CMIActionBar.consts[2], new UUID(0L, 0L));
                }
                else if (Version.isCurrentHigher(Version.v1_11_R1)) {
                    p = CMIActionBar.constructor.newInstance(serialized, CMIActionBar.consts[2]);
                }
                else if (Version.isCurrentHigher(Version.v1_7_R4)) {
                    p = CMIActionBar.constructor.newInstance(serialized, 2);
                }
                else {
                    p = CMIActionBar.constructor.newInstance(serialized, 2);
                }
                final Object cplayer = CMIActionBar.getHandle.invoke(player2, new Object[0]);
                final Object connection = CMIActionBar.playerConnection.get(cplayer);
                final Object packet = p;
                if (keepFor < 1) {
                    CMIScheduler.get().runTaskAsynchronously(() -> {
                        try {
                            CMIActionBar.sendPacket.invoke(connection, packet);
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    });
                }
                else {
                    repeatingActionBar old = CMIActionBar.actionbarMap.remove(player2.getUniqueId());
                    if (old != null) {
                        old.cancel();
                    }
                    old = new repeatingActionBar();
                    old.setUntil(System.currentTimeMillis() + keepFor * 1000L);
                    CMIActionBar.actionbarMap.put(player2.getUniqueId(), old);
                    old.setScheduler(CMIScheduler.get().runTimerAsync(new Runnable() {
                        @Override
                        public void run() {
                            final repeatingActionBar old = CMIActionBar.actionbarMap.get(player2.getUniqueId());
                            if (old == null) {
                                return;
                            }
                            if (old.getUntil() < System.currentTimeMillis()) {
                                old.cancel();
                                return;
                            }
                            try {
                                CMIActionBar.sendPacket.invoke(connection, packet);
                            }
                            catch (final Throwable e) {
                                e.printStackTrace();
                            }
                        }
                    }, 0L, 20L));
                }
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private static String getChatSerializerClasspath() {
        if (!Version.isCurrentHigher(Version.v1_8_R2)) {
            return "net.minecraft.server." + Version.getCurrent() + ".ChatSerializer";
        }
        return "net.minecraft.server." + Version.getCurrent() + ".IChatBaseComponent$ChatSerializer";
    }
    
    static {
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            try {
                CMIActionBar.packetType = ClientboundSystemChatPacket.class;
                CMIActionBar.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                CMIActionBar.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                CMIActionBar.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("c");
                CMIActionBar.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("b", Packet.class);
                CMIActionBar.getHandle = Class.forName("org.bukkit.craftbukkit." + Version.getCurrent() + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
            try {
                CMIActionBar.packetType = ClientboundSystemChatPacket.class;
                CMIActionBar.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                CMIActionBar.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                CMIActionBar.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("c");
                CMIActionBar.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("a", Packet.class);
                CMIActionBar.getHandle = Class.forName("org.bukkit.craftbukkit." + Version.getCurrent() + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            try {
                CMIActionBar.packetType = ClientboundSystemChatPacket.class;
                CMIActionBar.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                CMIActionBar.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                CMIActionBar.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("b");
                CMIActionBar.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "sendPacket", Packet.class);
                CMIActionBar.getHandle = Class.forName("org.bukkit.craftbukkit." + Version.getCurrent() + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                CMIActionBar.packetType = Class.forName("net.minecraft.network.protocol.game.PacketPlayOutChat");
                CMIActionBar.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                CMIActionBar.nmsIChatBaseComponent = IChatBaseComponent.class;
                CMIActionBar.getHandle = Class.forName("org.bukkit.craftbukkit." + Version.getCurrent() + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                CMIActionBar.playerConnection = EntityPlayer.class.getField("b");
                CMIActionBar.sendPacket = PlayerConnection.class.getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "sendPacket", Packet.class);
                CMIActionBar.ChatMessageclz = ChatMessageType.class;
                CMIActionBar.consts = (Object[])CMIActionBar.ChatMessageclz.getEnumConstants();
                CMIActionBar.sub = CMIActionBar.consts[2].getClass();
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentHigher(Version.v1_7_R4)) {
            final Version version = Version.getCurrent();
            try {
                CMIActionBar.packetType = Class.forName("net.minecraft.server." + version + ".PacketPlayOutChat");
                final Class<?> typeCraftPlayer = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer");
                final Class<?> typeNMSPlayer = Class.forName("net.minecraft.server." + version + ".EntityPlayer");
                final Class<?> typePlayerConnection = Class.forName("net.minecraft.server." + version + ".PlayerConnection");
                CMIActionBar.nmsChatSerializer = Class.forName(getChatSerializerClasspath());
                CMIActionBar.nmsIChatBaseComponent = Class.forName("net.minecraft.server." + version + ".IChatBaseComponent");
                CMIActionBar.getHandle = typeCraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]);
                CMIActionBar.playerConnection = typeNMSPlayer.getField("playerConnection");
                CMIActionBar.sendPacket = typePlayerConnection.getMethod("sendPacket", Class.forName("net.minecraft.server." + version + ".Packet"));
                if (Version.isCurrentHigher(Version.v1_11_R1)) {
                    CMIActionBar.ChatMessageclz = Class.forName("net.minecraft.server." + version + ".ChatMessageType");
                    CMIActionBar.consts = (Object[])CMIActionBar.ChatMessageclz.getEnumConstants();
                    CMIActionBar.sub = CMIActionBar.consts[2].getClass();
                }
            }
            catch (final Throwable ex) {
                CMIMessages.consoleMessage(ex.toString());
            }
        }
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, Boolean.TYPE);
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                if (Version.isCurrentSubEqual(0)) {
                    CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, Integer.TYPE);
                }
                else {
                    CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, Boolean.TYPE);
                }
            }
            else if (Version.isCurrentHigher(Version.v1_15_R1)) {
                CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, CMIActionBar.sub, UUID.class);
            }
            else if (Version.isCurrentHigher(Version.v1_11_R1)) {
                CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, CMIActionBar.sub);
            }
            else if (Version.isCurrentHigher(Version.v1_7_R4)) {
                CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, Byte.TYPE);
            }
            else {
                CMIActionBar.constructor = CMIActionBar.packetType.getConstructor(CMIActionBar.nmsIChatBaseComponent, Integer.TYPE);
            }
        }
        catch (final Throwable ex2) {
            CMIMessages.consoleMessage(ex2.toString());
        }
        CMIActionBar.actionbarMap = new HashMap<UUID, repeatingActionBar>();
    }
}

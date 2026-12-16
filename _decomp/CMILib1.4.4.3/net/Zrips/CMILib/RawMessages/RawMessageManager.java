// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.RawMessages;

import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.level.EntityPlayer;
import net.Zrips.CMILib.commands.CommandsHandler;
import java.util.Map;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Random;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import java.util.HashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class RawMessageManager
{
    private static Object packet;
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
    static HashMap<UUID, Set<Long>> temp;
    private static final int MAX_ENTRIES = 5000;
    static LinkedHashMap<Long, RawMessageCommand> map;
    public static final String rmc = "rmc";
    public static final String rmccmd;
    
    public static Long add(final RawMessageCommand rmc) {
        Random rnd;
        long id;
        for (rnd = new Random(), id = rnd.nextLong(); RawMessageManager.map.containsKey(id); id = rnd.nextLong()) {}
        RawMessageManager.map.put(id, rmc);
        if (rmc.getUUID() != null) {
            final Set<Long> old = RawMessageManager.temp.getOrDefault(rmc.getUUID(), new HashSet<Long>());
            old.add(id);
            RawMessageManager.temp.put(rmc.getUUID(), old);
        }
        return id;
    }
    
    public static void clearCache(final UUID uuid) {
        if (uuid == null) {
            return;
        }
        final Set<Long> list = RawMessageManager.temp.get(uuid);
        if (list != null) {
            for (final Long one : list) {
                RawMessageManager.map.remove(one);
            }
        }
    }
    
    public static void delete(final RawMessageCommand rmc) {
        remove(rmc.getId());
    }
    
    public static boolean perform(final CommandSender sender, final Long id) {
        final RawMessageCommand rmc = RawMessageManager.map.get(id);
        if (rmc == null) {
            return false;
        }
        rmc.run(sender);
        if (!rmc.isKeep()) {
            delete(rmc);
        }
        return true;
    }
    
    public static RawMessageCommand get(final Long id) {
        return RawMessageManager.map.get(id);
    }
    
    public static void remove(final Long id) {
        RawMessageManager.map.remove(id);
    }
    
    public static void send(final Set<Player> players, final String ajson) {
        if (players == null || players.isEmpty() || ajson == null) {
            return;
        }
        final String json = ajson;
        Object serialized = null;
        Player receivingPacket = null;
        try {
            serialized = RawMessageManager.nmsChatSerializer.getMethod("a", String.class).invoke(null, json);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            final Iterator<Player> iterator = players.iterator();
            while (iterator.hasNext()) {
                receivingPacket = iterator.next();
                if (!receivingPacket.isOnline()) {
                    return;
                }
                receivingPacket.sendMessage(ajson);
            }
            return;
        }
        for (final Player receivingPacket2 : players) {
            if (!receivingPacket2.isOnline()) {
                return;
            }
            try {
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                    RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, false);
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                    if (Version.isCurrentSubEqual(0)) {
                        RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, 1);
                    }
                    else {
                        RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, false);
                    }
                }
                else if (Version.isCurrentHigher(Version.v1_15_R1)) {
                    RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, RawMessageManager.consts[1], new UUID(0L, 0L));
                }
                else if (Version.isCurrentHigher(Version.v1_11_R1)) {
                    RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, RawMessageManager.consts[1]);
                }
                else if (Version.isCurrentHigher(Version.v1_7_R4)) {
                    RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, 1);
                }
                else {
                    RawMessageManager.packet = RawMessageManager.constructor.newInstance(serialized, 1);
                }
                final Object player = RawMessageManager.getHandle.invoke(receivingPacket2, new Object[0]);
                final Object connection = RawMessageManager.playerConnection.get(player);
                RawMessageManager.sendPacket.invoke(connection, RawMessageManager.packet);
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
                CMIMessages.consoleMessage("Failed to show json message with packets, using command approach");
                CMIScheduler.get().runTask(() -> Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "minecraft:tellraw \"" + receivingPacket.getName() + "\" " + json));
            }
        }
    }
    
    public static void send(final CommandSender receivingPacket, final String msg) {
        if (receivingPacket instanceof Player) {
            send((Player)receivingPacket, msg);
        }
        else {
            receivingPacket.sendMessage(msg);
        }
    }
    
    public static void send(final Player receivingPacket, final String json) {
        if (receivingPacket == null) {
            return;
        }
        if (!receivingPacket.isOnline()) {
            return;
        }
        final HashSet<Player> set = new HashSet<Player>();
        set.add(receivingPacket);
        send(set, json);
    }
    
    private static String getChatSerializerClasspath() {
        if (!Version.isCurrentHigher(Version.v1_8_R2)) {
            return "net.minecraft.server." + Version.getCurrent() + ".ChatSerializer";
        }
        return "net.minecraft.server." + Version.getCurrent() + ".IChatBaseComponent$ChatSerializer";
    }
    
    static {
        RawMessageManager.temp = new HashMap<UUID, Set<Long>>();
        RawMessageManager.map = new LinkedHashMap<Long, RawMessageCommand>(0.75f, false) {
            @Override
            protected boolean removeEldestEntry(final Map.Entry<Long, RawMessageCommand> eldest) {
                return this.size() > 5000;
            }
        };
        rmccmd = "/" + CommandsHandler.getLabel() + " " + "rmc" + " ";
        final Version version = Version.getCurrent();
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            try {
                RawMessageManager.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                RawMessageManager.playerConnection = EntityPlayer.class.getField("c");
                RawMessageManager.sendPacket = PlayerConnection.class.getMethod("b", Packet.class);
                RawMessageManager.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                RawMessageManager.constructor = ClientboundSystemChatPacket.class.getConstructor(IChatBaseComponent.class, Boolean.TYPE);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
            try {
                RawMessageManager.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                RawMessageManager.packetType = ClientboundSystemChatPacket.class;
                RawMessageManager.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                RawMessageManager.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                RawMessageManager.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("c");
                RawMessageManager.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("a", Packet.class);
                RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, Boolean.TYPE);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            try {
                RawMessageManager.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                RawMessageManager.packetType = ClientboundSystemChatPacket.class;
                RawMessageManager.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                RawMessageManager.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                RawMessageManager.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("b");
                RawMessageManager.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "sendPacket", Packet.class);
                if (Version.isCurrentSubEqual(0)) {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, Integer.TYPE);
                }
                else {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, Boolean.TYPE);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                RawMessageManager.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                RawMessageManager.packetType = Class.forName("net.minecraft.network.protocol.game.PacketPlayOutChat");
                RawMessageManager.nmsIChatBaseComponent = Class.forName("net.minecraft.network.chat.IChatBaseComponent");
                RawMessageManager.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                RawMessageManager.playerConnection = Class.forName("net.minecraft.server.level.EntityPlayer").getField("b");
                RawMessageManager.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "sendPacket", Packet.class);
                RawMessageManager.ChatMessageclz = Class.forName("net.minecraft.network.chat.ChatMessageType");
                RawMessageManager.consts = (Object[])RawMessageManager.ChatMessageclz.getEnumConstants();
                RawMessageManager.sub = RawMessageManager.consts[2].getClass();
                RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, RawMessageManager.sub, UUID.class);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                RawMessageManager.packetType = Class.forName("net.minecraft.server." + version + ".PacketPlayOutChat");
                final Class<?> typeCraftPlayer = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer");
                final Class<?> typeNMSPlayer = Class.forName("net.minecraft.server." + version + ".EntityPlayer");
                final Class<?> typePlayerConnection = Class.forName("net.minecraft.server." + version + ".PlayerConnection");
                RawMessageManager.nmsChatSerializer = Class.forName(getChatSerializerClasspath());
                RawMessageManager.nmsIChatBaseComponent = Class.forName("net.minecraft.server." + version + ".IChatBaseComponent");
                RawMessageManager.getHandle = typeCraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]);
                RawMessageManager.playerConnection = typeNMSPlayer.getField("playerConnection");
                RawMessageManager.sendPacket = typePlayerConnection.getMethod("sendPacket", Class.forName("net.minecraft.server." + version + ".Packet"));
                if (Version.isCurrentHigher(Version.v1_11_R1)) {
                    RawMessageManager.ChatMessageclz = Class.forName("net.minecraft.server." + version + ".ChatMessageType");
                    RawMessageManager.consts = (Object[])RawMessageManager.ChatMessageclz.getEnumConstants();
                    RawMessageManager.sub = RawMessageManager.consts[2].getClass();
                }
                if (Version.isCurrentHigher(Version.v1_15_R1)) {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, RawMessageManager.sub, UUID.class);
                }
                else if (Version.isCurrentHigher(Version.v1_11_R1)) {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, RawMessageManager.sub);
                }
                else if (Version.isCurrentHigher(Version.v1_7_R4)) {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, Byte.TYPE);
                }
                else {
                    RawMessageManager.constructor = RawMessageManager.packetType.getConstructor(RawMessageManager.nmsIChatBaseComponent, Integer.TYPE);
                }
            }
            catch (final ClassNotFoundException | NoSuchMethodException | SecurityException | NoSuchFieldException ex) {
                CMIMessages.consoleMessage("Error {0} ");
                CMIMessages.consoleMessage(ex.toString());
            }
        }
    }
}

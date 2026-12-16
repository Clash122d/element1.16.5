// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.TitleMessages;

import net.minecraft.network.protocol.Packet;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.chat.IChatBaseComponent;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import net.Zrips.CMILib.ActionBar.CMIActionBar;
import net.Zrips.CMILib.Version.Version;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Container.CMICommandSender;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class CMITitleMessage
{
    private static Method getHandle;
    private static Method sendPacket;
    private static Field playerConnection;
    private static Class<?> nmsIChatBaseComponent;
    private static Constructor<?> nmsPacketPlayOutTitle;
    private static Constructor<?> nmsPacketPlayOutTimes;
    private static Class<?> enumTitleAction;
    private static Method fromString;
    private static boolean simpleTitleMessages;
    private static Object timerResetPacket;
    
    public static void send(final CMICommandSender receivingPacket, final Object title, final Object subtitle) {
        if (!receivingPacket.isPlayer()) {
            receivingPacket.sendMessage(String.valueOf(title) + String.valueOf(subtitle));
            return;
        }
        send(receivingPacket.getPlayer(), title, subtitle, 0, 40, 10);
    }
    
    public static void send(final Player receivingPacket, final Object title, final Object subtitle) {
        send(receivingPacket, title, subtitle, 0, 40, 10);
    }
    
    public static void send(final Player receivingPacket, final Object title, final Object subtitle, final int fadeIn, final int keep, final int fadeOut) {
        if (receivingPacket == null) {
            return;
        }
        CMIScheduler.get().runTaskAsynchronously(new Runnable() {
            @Override
            public void run() {
                final String t = (title == null) ? null : CMIChatColor.translate((String)title);
                final String s = (subtitle == null) ? null : CMIChatColor.translate((String)subtitle);
                if (Version.isCurrentEqualOrLower(Version.v1_7_R4)) {
                    CMIActionBar.send(receivingPacket, ((t == null) ? "" : t) + ((s == null) ? "" : s));
                    return;
                }
                if (CMITitleMessage.simpleTitleMessages) {
                    receivingPacket.sendMessage(t);
                    receivingPacket.sendMessage(s);
                    return;
                }
                try {
                    switch (Version.getCurrent()) {
                        default: {
                            receivingPacket.sendTitle(t, s, fadeIn, keep, fadeOut);
                            break;
                        }
                        case v1_9_R1:
                        case v1_9_R2:
                        case v1_10_R1:
                        case v1_11_R1:
                        case v1_8_R1:
                        case v1_8_R2:
                        case v1_8_R3: {
                            final Object packetTimes = CMITitleMessage.nmsPacketPlayOutTimes.newInstance(fadeIn, keep, fadeOut);
                            sendPacket(receivingPacket, packetTimes);
                            if (title != null) {
                                final Object packetTitle = CMITitleMessage.nmsPacketPlayOutTitle.newInstance(CMITitleMessage.enumTitleAction.getField("TITLE").get(null), ((Object[])CMITitleMessage.fromString.invoke(null, t))[0]);
                                sendPacket(receivingPacket, packetTitle);
                            }
                            if (subtitle != null) {
                                if (title == null) {
                                    final Object packetTitle = CMITitleMessage.nmsPacketPlayOutTitle.newInstance(CMITitleMessage.enumTitleAction.getField("TITLE").get(null), ((Object[])CMITitleMessage.fromString.invoke(null, ""))[0]);
                                    sendPacket(receivingPacket, packetTitle);
                                }
                                final Object packetSubtitle = CMITitleMessage.nmsPacketPlayOutTitle.newInstance(CMITitleMessage.enumTitleAction.getField("SUBTITLE").get(null), ((Object[])CMITitleMessage.fromString.invoke(null, s))[0]);
                                sendPacket(receivingPacket, packetSubtitle);
                                break;
                            }
                            break;
                        }
                    }
                }
                catch (final SecurityException | InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchFieldException ex) {
                    CMITitleMessage.simpleTitleMessages = true;
                    Bukkit.getLogger().log(Level.SEVERE, "Your server can't fully support title messages. They will be shown in chat instead.");
                }
            }
        });
    }
    
    private static void sendPacket(final Player player, final Object packet) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        final Object handle = CMITitleMessage.getHandle.invoke(player, new Object[0]);
        final Object connection = CMITitleMessage.playerConnection.get(handle);
        CMITitleMessage.sendPacket.invoke(connection, packet);
    }
    
    private static String getPacketPlayOutTitleClasspath() {
        return "net.minecraft.server." + Version.getCurrent() + ".PacketPlayOutTitle";
    }
    
    private static String getEnumTitleActionClasspath() {
        return getPacketPlayOutTitleClasspath() + "$EnumTitleAction";
    }
    
    static {
        CMITitleMessage.simpleTitleMessages = false;
        CMITitleMessage.timerResetPacket = null;
        if (Version.isCurrentHigher(Version.v1_7_R4)) {
            final Version version = Version.getCurrent();
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                try {
                    CMITitleMessage.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                    CMITitleMessage.nmsIChatBaseComponent = IChatBaseComponent.class;
                    CMITitleMessage.playerConnection = EntityPlayer.class.getField("c");
                    CMITitleMessage.sendPacket = PlayerConnection.class.getMethod("a", Packet.class);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                try {
                    CMITitleMessage.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
                CMITitleMessage.nmsIChatBaseComponent = IChatBaseComponent.class;
                try {
                    CMITitleMessage.playerConnection = EntityPlayer.class.getField("c");
                    CMITitleMessage.sendPacket = PlayerConnection.class.getMethod("a", Packet.class);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                try {
                    CMITitleMessage.getHandle = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
                CMITitleMessage.nmsIChatBaseComponent = IChatBaseComponent.class;
                try {
                    CMITitleMessage.playerConnection = EntityPlayer.class.getField("b");
                    CMITitleMessage.sendPacket = PlayerConnection.class.getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "sendPacket", Packet.class);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            else {
                try {
                    final Class<?> typeCraftPlayer = Class.forName("org.bukkit.craftbukkit." + version + ".entity.CraftPlayer");
                    final Class<?> typeNMSPlayer = Class.forName("net.minecraft.server." + version + ".EntityPlayer");
                    final Class<?> typePlayerConnection = Class.forName("net.minecraft.server." + version + ".PlayerConnection");
                    CMITitleMessage.nmsIChatBaseComponent = Class.forName("net.minecraft.server." + version + ".IChatBaseComponent");
                    CMITitleMessage.getHandle = typeCraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]);
                    CMITitleMessage.playerConnection = typeNMSPlayer.getField("playerConnection");
                    CMITitleMessage.sendPacket = typePlayerConnection.getMethod("sendPacket", Class.forName("net.minecraft.server." + version + ".Packet"));
                }
                catch (final ClassNotFoundException | NoSuchMethodException | SecurityException | NoSuchFieldException ex) {
                    Bukkit.getLogger().log(Level.SEVERE, "Error {0}", ex);
                }
                try {
                    final Class<?> typePacketPlayOutTitle = Class.forName(getPacketPlayOutTitleClasspath());
                    CMITitleMessage.enumTitleAction = Class.forName(getEnumTitleActionClasspath());
                    CMITitleMessage.nmsPacketPlayOutTitle = typePacketPlayOutTitle.getConstructor(CMITitleMessage.enumTitleAction, CMITitleMessage.nmsIChatBaseComponent);
                    CMITitleMessage.nmsPacketPlayOutTimes = typePacketPlayOutTitle.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE);
                    CMITitleMessage.fromString = Class.forName("org.bukkit.craftbukkit." + version + ".util.CraftChatMessage").getMethod("fromString", String.class);
                }
                catch (final ClassNotFoundException | NoSuchMethodException | SecurityException ex) {
                    CMITitleMessage.simpleTitleMessages = true;
                }
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.spigot;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class ActionBar
{
    private static String version;
    private static boolean old;
    
    public static void send(final Player player, final String message) {
        if (player == null) {
            return;
        }
        if (!player.isOnline()) {
            return;
        }
        ActionBar.version = Bukkit.getServer().getClass().getPackage().getName();
        ActionBar.version = ActionBar.version.substring(ActionBar.version.lastIndexOf(".") + 1);
        ActionBar.old = (ActionBar.version.equalsIgnoreCase("v1_8_R1") || ActionBar.version.startsWith("v1_7_"));
        try {
            final Class<?> craftPlayerClass = Class.forName("org.bukkit.craftbukkit." + ActionBar.version + ".entity.CraftPlayer");
            final Object craftPlayer = craftPlayerClass.cast(player);
            final Class<?> packetPlayOutChatClass = Class.forName("net.minecraft.server." + ActionBar.version + ".PacketPlayOutChat");
            final Class<?> packetClass = Class.forName("net.minecraft.server." + ActionBar.version + ".Packet");
            Object packet;
            if (ActionBar.old) {
                final Class<?> chatSerializerClass = Class.forName("net.minecraft.server." + ActionBar.version + ".ChatSerializer");
                final Class<?> iChatBaseComponentClass = Class.forName("net.minecraft.server." + ActionBar.version + ".IChatBaseComponent");
                final Method m3 = chatSerializerClass.getDeclaredMethod("a", String.class);
                final Object cbc = iChatBaseComponentClass.cast(m3.invoke(chatSerializerClass, "{\"text\": \"" + message + "\"}"));
                packet = packetPlayOutChatClass.getConstructor(iChatBaseComponentClass, Byte.TYPE).newInstance(cbc, 2);
            }
            else {
                final Class<?> chatComponentTextClass = Class.forName("net.minecraft.server." + ActionBar.version + ".ChatComponentText");
                final Class<?> iChatBaseComponentClass = Class.forName("net.minecraft.server." + ActionBar.version + ".IChatBaseComponent");
                try {
                    final Class<?> chatMessageTypeClass = Class.forName("net.minecraft.server." + ActionBar.version + ".ChatMessageType");
                    final Object[] chatMessageTypes = (Object[])chatMessageTypeClass.getEnumConstants();
                    Object chatMessageType = null;
                    for (final Object o : chatMessageTypes) {
                        if (o.toString().equals("GAME_INFO")) {
                            chatMessageType = o;
                        }
                    }
                    final Object chatCompontentText = chatComponentTextClass.getConstructor(String.class).newInstance(message);
                    packet = packetPlayOutChatClass.getConstructor(iChatBaseComponentClass, chatMessageTypeClass).newInstance(chatCompontentText, chatMessageType);
                }
                catch (final ClassNotFoundException e) {
                    final Object chatCompontentText2 = chatComponentTextClass.getConstructor(String.class).newInstance(message);
                    packet = packetPlayOutChatClass.getConstructor(iChatBaseComponentClass, Byte.TYPE).newInstance(chatCompontentText2, 2);
                }
            }
            final Method craftPlayerHandleMethod = craftPlayerClass.getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
            final Object craftPlayerHandle = craftPlayerHandleMethod.invoke(craftPlayer, new Object[0]);
            final Field playerConnectionField = craftPlayerHandle.getClass().getDeclaredField("playerConnection");
            final Object playerConnection = playerConnectionField.get(craftPlayerHandle);
            final Method sendPacketMethod = playerConnection.getClass().getDeclaredMethod("sendPacket", packetClass);
            sendPacketMethod.invoke(playerConnection, packet);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
}

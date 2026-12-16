// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import me.realized.duels.util.reflect.ReflectionUtil;
import me.realized.duels.util.StringUtil;
import org.bukkit.entity.Player;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class Titles
{
    private static Method GET_HANDLE;
    private static Field PLAYER_CONNECTION;
    private static Method SEND_PACKET;
    private static Class<?> TITLE_ACTIONS;
    private static Constructor<?> TITLE_PACKET_FULL_CONSTRUCTOR;
    private static Constructor<?> TITLE_PACKET_CONSTRUCTOR;
    private static Class<?> CHAT_SERIALIZER;
    
    private Titles() {
    }
    
    public static void send(final Player player, final String title, final String subtitle, final int fadeIn, final int stay, final int fadeOut) {
        if (CompatUtil.hasSendTitle()) {
            player.sendTitle(StringUtil.color(title), (subtitle != null) ? StringUtil.color(subtitle) : null, fadeIn, stay, fadeOut);
        }
        else {
            try {
                final Object connection = Titles.PLAYER_CONNECTION.get(Titles.GET_HANDLE.invoke(player, new Object[0]));
                final Object[] actions = (Object[])Titles.TITLE_ACTIONS.getEnumConstants();
                Titles.SEND_PACKET.invoke(connection, Titles.TITLE_PACKET_FULL_CONSTRUCTOR.newInstance(actions[2], null, fadeIn, stay, fadeOut));
                Object text = Titles.CHAT_SERIALIZER.getConstructor(String.class).newInstance(StringUtil.color(title));
                Titles.SEND_PACKET.invoke(connection, Titles.TITLE_PACKET_CONSTRUCTOR.newInstance(actions[0], text));
                if (subtitle != null) {
                    text = Titles.CHAT_SERIALIZER.getConstructor(String.class).newInstance(StringUtil.color(subtitle));
                    Titles.SEND_PACKET.invoke(connection, Titles.TITLE_PACKET_CONSTRUCTOR.newInstance(actions[1], text));
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    static {
        if (!CompatUtil.hasSendTitle()) {
            final Class<?> CB_PLAYER = ReflectionUtil.getCBClass("entity.CraftPlayer");
            Titles.GET_HANDLE = ReflectionUtil.getMethod(CB_PLAYER, "getHandle", (Class<?>[])new Class[0]);
            final Class<?> NMS_PLAYER = ReflectionUtil.getNMSClass("EntityPlayer");
            Titles.PLAYER_CONNECTION = ReflectionUtil.getField(NMS_PLAYER, "playerConnection");
            final Class<?> NMS_PLAYER_CONNECTION = ReflectionUtil.getNMSClass("PlayerConnection");
            final Class<?> NMS_PACKET = ReflectionUtil.getNMSClass("Packet");
            Titles.SEND_PACKET = ReflectionUtil.getMethod(NMS_PLAYER_CONNECTION, "sendPacket", NMS_PACKET);
            final Class<?> TITLE_PACKET = ReflectionUtil.getNMSClass("PacketPlayOutTitle");
            final Class<?> CHAT_COMPONENT = ReflectionUtil.getNMSClass("IChatBaseComponent");
            Titles.TITLE_ACTIONS = ReflectionUtil.getNMSClass("PacketPlayOutTitle$EnumTitleAction");
            if (Titles.TITLE_ACTIONS == null) {
                Titles.TITLE_ACTIONS = ReflectionUtil.getNMSClass("EnumTitleAction", false);
            }
            Titles.TITLE_PACKET_FULL_CONSTRUCTOR = ReflectionUtil.getConstructor(TITLE_PACKET, Titles.TITLE_ACTIONS, CHAT_COMPONENT, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            Titles.TITLE_PACKET_CONSTRUCTOR = ReflectionUtil.getConstructor(TITLE_PACKET, Titles.TITLE_ACTIONS, CHAT_COMPONENT);
            Titles.CHAT_SERIALIZER = ReflectionUtil.getNMSClass("ChatComponentText");
        }
    }
}

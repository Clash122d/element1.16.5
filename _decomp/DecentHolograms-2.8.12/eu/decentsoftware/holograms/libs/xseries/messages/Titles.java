// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries.messages;

import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Function;
import org.bukkit.configuration.ConfigurationSection;
import eu.decentsoftware.holograms.libs.xseries.ReflectionUtils;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;
import java.lang.invoke.MethodHandle;

public final class Titles implements Cloneable
{
    private static final Object TITLE;
    private static final Object SUBTITLE;
    private static final Object TIMES;
    private static final Object CLEAR;
    private static final MethodHandle PACKET_PLAY_OUT_TITLE;
    private static final MethodHandle CHAT_COMPONENT_TEXT;
    private String title;
    private String subtitle;
    private final int fadeIn;
    private final int stay;
    private final int fadeOut;
    private static final boolean SUPPORTS_TITLES;
    
    public Titles(final String title, final String subtitle, final int fadeIn, final int stay, final int fadeOut) {
        this.title = title;
        this.subtitle = subtitle;
        this.fadeIn = fadeIn;
        this.stay = stay;
        this.fadeOut = fadeOut;
    }
    
    public Titles clone() {
        return new Titles(this.title, this.subtitle, this.fadeIn, this.stay, this.fadeOut);
    }
    
    public void send(final Player player) {
        sendTitle(player, this.fadeIn, this.stay, this.fadeOut, this.title, this.subtitle);
    }
    
    public static void sendTitle(@Nonnull final Player player, final int fadeIn, final int stay, final int fadeOut, @Nullable final String title, @Nullable final String subtitle) {
        Objects.requireNonNull(player, "Cannot send title to null player");
        if (title == null && subtitle == null) {
            return;
        }
        if (Titles.SUPPORTS_TITLES) {
            player.sendTitle(title, subtitle, fadeIn, stay, fadeOut);
            return;
        }
        try {
            final Object timesPacket = Titles.PACKET_PLAY_OUT_TITLE.invoke(Titles.TIMES, Titles.CHAT_COMPONENT_TEXT.invoke(title), fadeIn, stay, fadeOut);
            ReflectionUtils.sendPacket(player, timesPacket);
            if (title != null) {
                final Object titlePacket = Titles.PACKET_PLAY_OUT_TITLE.invoke(Titles.TITLE, Titles.CHAT_COMPONENT_TEXT.invoke(title), fadeIn, stay, fadeOut);
                ReflectionUtils.sendPacket(player, titlePacket);
            }
            if (subtitle != null) {
                final Object subtitlePacket = Titles.PACKET_PLAY_OUT_TITLE.invoke(Titles.SUBTITLE, Titles.CHAT_COMPONENT_TEXT.invoke(subtitle), fadeIn, stay, fadeOut);
                ReflectionUtils.sendPacket(player, subtitlePacket);
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    public static void sendTitle(@Nonnull final Player player, @Nonnull final String title, @Nonnull final String subtitle) {
        sendTitle(player, 10, 20, 10, title, subtitle);
    }
    
    public static Titles sendTitle(@Nonnull final Player player, @Nonnull final ConfigurationSection config) {
        final Titles titles = parseTitle(config, null);
        titles.send(player);
        return titles;
    }
    
    public static Titles parseTitle(@Nonnull final ConfigurationSection config) {
        return parseTitle(config, null);
    }
    
    public static Titles parseTitle(@Nonnull final ConfigurationSection config, @Nullable final Function<String, String> transformers) {
        String title = config.getString("title");
        String subtitle = config.getString("subtitle");
        if (transformers != null) {
            title = transformers.apply(title);
            subtitle = transformers.apply(subtitle);
        }
        int fadeIn = config.getInt("fade-in");
        int stay = config.getInt("stay");
        int fadeOut = config.getInt("fade-out");
        if (fadeIn < 1) {
            fadeIn = 10;
        }
        if (stay < 1) {
            stay = 20;
        }
        if (fadeOut < 1) {
            fadeOut = 10;
        }
        return new Titles(title, subtitle, fadeIn, stay, fadeOut);
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getSubtitle() {
        return this.subtitle;
    }
    
    public void setTitle(final String title) {
        this.title = title;
    }
    
    public void setSubtitle(final String subtitle) {
        this.subtitle = subtitle;
    }
    
    public static void clearTitle(@Nonnull final Player player) {
        Objects.requireNonNull(player, "Cannot clear title from null player");
        if (ReflectionUtils.supports(11)) {
            player.resetTitle();
            return;
        }
        Object clearPacket;
        try {
            clearPacket = Titles.PACKET_PLAY_OUT_TITLE.invoke(Titles.CLEAR, (Void)null, -1, -1, -1);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
        ReflectionUtils.sendPacket(player, clearPacket);
    }
    
    public static void sendTabList(@Nonnull final String header, @Nonnull final String footer, final Player... players) {
        Objects.requireNonNull(players, "Cannot send tab title to null players");
        Objects.requireNonNull(header, "Tab title header cannot be null");
        Objects.requireNonNull(footer, "Tab title footer cannot be null");
        if (ReflectionUtils.supports(13)) {
            for (final Player player : players) {
                player.setPlayerListHeaderFooter(header, footer);
            }
            return;
        }
        try {
            final Class<?> IChatBaseComponent = ReflectionUtils.getNMSClass("network.chat", "IChatBaseComponent");
            final Class<?> PacketPlayOutPlayerListHeaderFooter = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutPlayerListHeaderFooter");
            final Method chatComponentBuilderMethod = IChatBaseComponent.getDeclaredClasses()[0].getMethod("a", String.class);
            final Object tabHeader = chatComponentBuilderMethod.invoke(null, "{\"text\":\"" + header + "\"}");
            final Object tabFooter = chatComponentBuilderMethod.invoke(null, "{\"text\":\"" + footer + "\"}");
            final Object packet = PacketPlayOutPlayerListHeaderFooter.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final Field headerField = PacketPlayOutPlayerListHeaderFooter.getDeclaredField("a");
            final Field footerField = PacketPlayOutPlayerListHeaderFooter.getDeclaredField("b");
            headerField.setAccessible(true);
            headerField.set(packet, tabHeader);
            footerField.setAccessible(true);
            footerField.set(packet, tabFooter);
            for (final Player player2 : players) {
                ReflectionUtils.sendPacket(player2, packet);
            }
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    static {
        MethodHandle packetCtor = null;
        MethodHandle chatComp = null;
        Object times = null;
        Object title = null;
        Object subtitle = null;
        Object clear = null;
        boolean SUPPORTS_TITLES2;
        try {
            Player.class.getDeclaredMethod("sendTitle", String.class, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            SUPPORTS_TITLES2 = true;
        }
        catch (final NoSuchMethodException e) {
            SUPPORTS_TITLES2 = false;
        }
        if (!(SUPPORTS_TITLES = SUPPORTS_TITLES2)) {
            final Class<?> chatComponentText = ReflectionUtils.getNMSClass("ChatComponentText");
            final Class<?> packet = ReflectionUtils.getNMSClass("PacketPlayOutTitle");
            final Class<?> titleTypes = packet.getDeclaredClasses()[0];
            for (final Object type : titleTypes.getEnumConstants()) {
                final String string = type.toString();
                switch (string) {
                    case "TIMES": {
                        times = type;
                        break;
                    }
                    case "TITLE": {
                        title = type;
                        break;
                    }
                    case "SUBTITLE": {
                        subtitle = type;
                        break;
                    }
                    case "CLEAR": {
                        clear = type;
                        break;
                    }
                }
            }
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            try {
                chatComp = lookup.findConstructor(chatComponentText, MethodType.methodType(Void.TYPE, String.class));
                packetCtor = lookup.findConstructor(packet, MethodType.methodType(Void.TYPE, titleTypes, ReflectionUtils.getNMSClass("IChatBaseComponent"), Integer.TYPE, Integer.TYPE, Integer.TYPE));
            }
            catch (final NoSuchMethodException | IllegalAccessException e2) {
                e2.printStackTrace();
            }
        }
        TITLE = title;
        SUBTITLE = subtitle;
        TIMES = times;
        CLEAR = clear;
        PACKET_PLAY_OUT_TITLE = packetCtor;
        CHAT_COMPONENT_TEXT = chatComp;
    }
}

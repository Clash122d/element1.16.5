// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs;

import java.util.Iterator;
import java.util.Objects;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import me.clip.placeholderapi.libs.gson.JsonPrimitive;
import com.google.common.collect.ImmutableBiMap;
import java.util.Vector;
import com.google.common.base.Strings;
import me.clip.placeholderapi.libs.gson.JsonElement;
import java.util.function.Consumer;
import java.util.function.Function;
import me.clip.placeholderapi.libs.gson.JsonArray;
import me.clip.placeholderapi.libs.gson.JsonObject;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import com.google.common.collect.BiMap;

public class JSONMessage
{
    private static final BiMap<ChatColor, String> stylesToNames;
    private final List<MessagePart> parts;
    private int centeringStartIndex;
    
    private JSONMessage(final String text) {
        this.parts = new ArrayList<MessagePart>();
        this.centeringStartIndex = -1;
        this.parts.add(new MessagePart(text));
    }
    
    public static JSONMessage create(final String text) {
        return new JSONMessage(text);
    }
    
    public static JSONMessage create() {
        return create("");
    }
    
    public static void actionbar(final String message, final Player... players) {
        ReflectionHelper.sendPacket(ReflectionHelper.createActionbarPacket(ChatColor.translateAlternateColorCodes('&', message)), players);
    }
    
    public MessagePart last() {
        if (this.parts.size() <= 0) {
            throw new ArrayIndexOutOfBoundsException("No MessageParts exist!");
        }
        return this.parts.get(this.parts.size() - 1);
    }
    
    public JsonObject toJSON() {
        final JsonObject obj = new JsonObject();
        obj.addProperty("text", "");
        final JsonArray array = new JsonArray();
        this.parts.stream().map((Function<? super Object, ?>)MessagePart::toJSON).forEach((Consumer<? super Object>)array::add);
        obj.add("extra", array);
        return obj;
    }
    
    @Override
    public String toString() {
        return this.toJSON().toString();
    }
    
    public String toLegacy() {
        final StringBuilder output = new StringBuilder();
        this.parts.stream().map((Function<? super Object, ?>)MessagePart::toLegacy).forEach((Consumer<? super Object>)output::append);
        return output.toString();
    }
    
    public void send(final Player... players) {
        if (ReflectionHelper.MAJOR_VER >= 16) {}
        ReflectionHelper.sendPacket(ReflectionHelper.createTextPacket(this.toString()), players);
    }
    
    public void title(final int fadeIn, final int stay, final int fadeOut, final Player... players) {
        ReflectionHelper.sendPacket(ReflectionHelper.createTitleTimesPacket(fadeIn, stay, fadeOut), players);
        ReflectionHelper.sendPacket(ReflectionHelper.createTitlePacket(this.toString()), players);
    }
    
    public void subtitle(final Player... players) {
        ReflectionHelper.sendPacket(ReflectionHelper.createSubtitlePacket(this.toString()), players);
    }
    
    public void actionbar(final Player... players) {
        actionbar(this.toLegacy(), players);
    }
    
    public JSONMessage color(final ChatColor color) {
        if (!color.isColor()) {
            throw new IllegalArgumentException(color.name() + " is not a color.");
        }
        this.last().setColor(color);
        return this;
    }
    
    public JSONMessage color(final String color) {
        return this.color(color, ChatColor.WHITE);
    }
    
    public JSONMessage color(final String color, final ChatColor def) {
        if (color.startsWith("#") && ReflectionHelper.MAJOR_VER < 16) {
            return this.color(def);
        }
        this.last().setColor(color);
        return this;
    }
    
    public JSONMessage font(final String font) {
        if (ReflectionHelper.MAJOR_VER < 16) {
            return this;
        }
        this.last().setFont(font);
        return this;
    }
    
    public JSONMessage style(final ChatColor style) {
        this.last().addStyle(style);
        return this;
    }
    
    public JSONMessage runCommand(final String command) {
        this.last().setOnClick(ClickEvent.runCommand(command));
        return this;
    }
    
    public JSONMessage suggestCommand(final String command) {
        this.last().setOnClick(ClickEvent.suggestCommand(command));
        return this;
    }
    
    public JSONMessage openURL(final String url) {
        this.last().setOnClick(ClickEvent.openURL(url));
        return this;
    }
    
    public JSONMessage copyText(final String text) {
        this.last().setOnClick(ClickEvent.copyText(text));
        return this;
    }
    
    public JSONMessage changePage(final int page) {
        this.last().setOnClick(ClickEvent.changePage(page));
        return this;
    }
    
    public JSONMessage tooltip(final String text) {
        this.last().setOnHover(HoverEvent.showText(text));
        return this;
    }
    
    public JSONMessage tooltip(final JSONMessage message) {
        this.last().setOnHover(HoverEvent.showText(message));
        return this;
    }
    
    public JSONMessage achievement(final String id) {
        this.last().setOnHover(HoverEvent.showAchievement(id));
        return this;
    }
    
    public JSONMessage then(final String text) {
        return this.then(new MessagePart(text));
    }
    
    public JSONMessage then(final MessagePart nextPart) {
        this.parts.add(nextPart);
        return this;
    }
    
    public JSONMessage bar(final int length) {
        return this.then(Strings.repeat("-", length)).color(ChatColor.DARK_GRAY).style(ChatColor.STRIKETHROUGH);
    }
    
    public JSONMessage bar() {
        return this.bar(53);
    }
    
    public JSONMessage newline() {
        return this.then("\n");
    }
    
    public JSONMessage beginCenter() {
        this.centeringStartIndex = this.parts.size();
        return this;
    }
    
    public JSONMessage endCenter() {
        int current = this.centeringStartIndex;
        while (current < this.parts.size()) {
            final Vector<MessagePart> currentLine = new Vector<MessagePart>();
            int totalLineLength = 0;
            while (true) {
                final MessagePart part = (current < this.parts.size()) ? this.parts.get(current) : null;
                final String raw = (part == null) ? null : ChatColor.stripColor(part.toLegacy());
                final int rawLength = (raw == null) ? 0 : raw.length();
                if (current >= this.parts.size() || totalLineLength + rawLength >= 53) {
                    break;
                }
                totalLineLength += rawLength;
                currentLine.add(part);
                ++current;
            }
            final int padding = Math.max(0, (53 - totalLineLength) / 2);
            currentLine.firstElement().setText(Strings.repeat(" ", padding) + currentLine.firstElement().getText());
            currentLine.lastElement().setText(currentLine.lastElement().getText() + "\n");
            currentLine.clear();
        }
        final MessagePart last = this.parts.get(this.parts.size() - 1);
        last.setText(last.getText().substring(0, last.getText().length() - 1));
        this.centeringStartIndex = -1;
        return this;
    }
    
    static {
        final ImmutableBiMap.Builder<ChatColor, String> builder = (ImmutableBiMap.Builder<ChatColor, String>)ImmutableBiMap.builder();
        for (final ChatColor style : ChatColor.values()) {
            if (style.isFormat()) {
                String styleName = null;
                switch (style) {
                    case MAGIC: {
                        styleName = "obfuscated";
                        break;
                    }
                    case UNDERLINE: {
                        styleName = "underlined";
                        break;
                    }
                    default: {
                        styleName = style.name().toLowerCase();
                        break;
                    }
                }
                builder.put((Object)style, (Object)styleName);
            }
        }
        stylesToNames = (BiMap)builder.build();
    }
    
    public static class MessageEvent
    {
        private String action;
        private Object value;
        
        public MessageEvent(final String action, final Object value) {
            this.action = action;
            this.value = value;
        }
        
        public JsonObject toJSON() {
            final JsonObject obj = new JsonObject();
            obj.addProperty("action", this.action);
            final String valueType = (ReflectionHelper.MAJOR_VER >= 16 && this.action.startsWith("show_")) ? "contents" : "value";
            if (this.value instanceof JsonElement) {
                obj.add(valueType, (JsonElement)this.value);
            }
            else {
                obj.addProperty(valueType, this.value.toString());
            }
            return obj;
        }
        
        public String getAction() {
            return this.action;
        }
        
        public void setAction(final String action) {
            this.action = action;
        }
        
        public Object getValue() {
            return this.value;
        }
        
        public void setValue(final Object value) {
            this.value = value;
        }
    }
    
    public static class ClickEvent
    {
        public static MessageEvent runCommand(final String command) {
            return new MessageEvent("run_command", command);
        }
        
        public static MessageEvent suggestCommand(final String command) {
            return new MessageEvent("suggest_command", command);
        }
        
        public static MessageEvent openURL(final String url) {
            return new MessageEvent("open_url", url);
        }
        
        public static MessageEvent changePage(final int page) {
            return new MessageEvent("change_page", page);
        }
        
        public static MessageEvent copyText(final String text) {
            if (ReflectionHelper.MAJOR_VER < 15) {
                return suggestCommand(text);
            }
            return new MessageEvent("copy_to_clipboard", text);
        }
    }
    
    public static class HoverEvent
    {
        public static MessageEvent showText(final String text) {
            return new MessageEvent("show_text", text);
        }
        
        public static MessageEvent showText(final JSONMessage message) {
            final JsonArray arr = new JsonArray();
            arr.add(new JsonPrimitive(""));
            arr.add(message.toJSON());
            return new MessageEvent("show_text", arr);
        }
        
        public static MessageEvent showAchievement(final String id) {
            return new MessageEvent("show_achievement", id);
        }
    }
    
    private static class ReflectionHelper
    {
        private static final String version;
        private static Constructor<?> chatComponentText;
        private static Class<?> packetPlayOutChat;
        private static Field packetPlayOutChatComponent;
        private static Field packetPlayOutChatMessageType;
        private static Field packetPlayOutChatUuid;
        private static Object enumChatMessageTypeMessage;
        private static Object enumChatMessageTypeActionbar;
        private static Constructor<?> titlePacketConstructor;
        private static Constructor<?> titleTimesPacketConstructor;
        private static Object enumActionTitle;
        private static Object enumActionSubtitle;
        private static Field connection;
        private static MethodHandle GET_HANDLE;
        private static MethodHandle SEND_PACKET;
        private static MethodHandle STRING_TO_CHAT;
        private static boolean SETUP;
        private static int MAJOR_VER;
        
        static void sendPacket(final Object packet, final Player... players) {
            assertIsSetup();
            if (packet == null) {
                return;
            }
            for (final Player player : players) {
                try {
                    ReflectionHelper.SEND_PACKET.bindTo(ReflectionHelper.connection.get(ReflectionHelper.GET_HANDLE.bindTo(player).invoke())).invoke(packet);
                }
                catch (final Throwable e) {
                    System.err.println("Failed to send packet");
                    e.printStackTrace();
                }
            }
        }
        
        static Object createActionbarPacket(final String message) {
            assertIsSetup();
            final Object packet = createTextPacket(message);
            setType(packet, (byte)2);
            return packet;
        }
        
        static Object createTextPacket(final String message) {
            assertIsSetup();
            try {
                final Object packet = ReflectionHelper.packetPlayOutChat.newInstance();
                setFieldValue(ReflectionHelper.packetPlayOutChatComponent, packet, fromJson(message));
                setFieldValue(ReflectionHelper.packetPlayOutChatUuid, packet, UUID.randomUUID());
                setType(packet, (byte)1);
                return packet;
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        static Object createTitlePacket(final String message) {
            assertIsSetup();
            try {
                return ReflectionHelper.titlePacketConstructor.newInstance(ReflectionHelper.enumActionTitle, fromJson(message));
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        static Object createTitleTimesPacket(final int fadeIn, final int stay, final int fadeOut) {
            assertIsSetup();
            try {
                return ReflectionHelper.titleTimesPacketConstructor.newInstance(fadeIn, stay, fadeOut);
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        static Object createSubtitlePacket(final String message) {
            assertIsSetup();
            try {
                return ReflectionHelper.titlePacketConstructor.newInstance(ReflectionHelper.enumActionSubtitle, fromJson(message));
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        private static void setType(final Object chatPacket, final byte type) {
            assertIsSetup();
            if (ReflectionHelper.MAJOR_VER < 12) {
                setFieldValue(ReflectionHelper.packetPlayOutChatMessageType, chatPacket, type);
                return;
            }
            switch (type) {
                case 1: {
                    setFieldValue(ReflectionHelper.packetPlayOutChatMessageType, chatPacket, ReflectionHelper.enumChatMessageTypeMessage);
                    break;
                }
                case 2: {
                    setFieldValue(ReflectionHelper.packetPlayOutChatMessageType, chatPacket, ReflectionHelper.enumChatMessageTypeActionbar);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("type must be 1 or 2");
                }
            }
        }
        
        static Object componentText(final String message) {
            assertIsSetup();
            try {
                return ReflectionHelper.chatComponentText.newInstance(message);
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        
        static Object fromJson(final String json) {
            assertIsSetup();
            if (!json.trim().startsWith("{")) {
                return componentText(json);
            }
            try {
                return ReflectionHelper.STRING_TO_CHAT.invoke(json);
            }
            catch (final Throwable e) {
                e.printStackTrace();
                return null;
            }
        }
        
        private static void assertIsSetup() {
            if (!ReflectionHelper.SETUP) {
                throw new IllegalStateException("JSONMessage.ReflectionHelper is not set up yet!");
            }
        }
        
        private static Class<?> getClass(final String path) throws ClassNotFoundException {
            return Class.forName(path.replace("{nms}", "net.minecraft.server." + ReflectionHelper.version).replace("{obc}", "org.bukkit.craftbukkit." + ReflectionHelper.version));
        }
        
        private static void setFieldValue(final Field field, final Object instance, final Object value) {
            if (field == null) {
                return;
            }
            try {
                field.set(instance, value);
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        
        private static Field getField(final Class<?> classObject, final String fieldName) {
            try {
                final Field field = classObject.getDeclaredField(fieldName);
                field.setAccessible(true);
                return field;
            }
            catch (final NoSuchFieldException e) {
                e.printStackTrace();
                return null;
            }
        }
        
        private static int getVersion() {
            return ReflectionHelper.MAJOR_VER;
        }
        
        static {
            ReflectionHelper.MAJOR_VER = -1;
            final String[] split = Bukkit.getServer().getClass().getPackage().getName().split("\\.");
            version = split[split.length - 1];
            try {
                ReflectionHelper.MAJOR_VER = Integer.parseInt(ReflectionHelper.version.split("_")[1]);
                final Class<?> craftPlayer = getClass("{obc}.entity.CraftPlayer");
                final Method getHandle = craftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]);
                ReflectionHelper.connection = getHandle.getReturnType().getField("playerConnection");
                final Method sendPacket = ReflectionHelper.connection.getType().getMethod("sendPacket", getClass("{nms}.Packet"));
                ReflectionHelper.chatComponentText = getClass("{nms}.ChatComponentText").getConstructor(String.class);
                final Class<?> iChatBaseComponent = getClass("{nms}.IChatBaseComponent");
                Method stringToChat;
                if (ReflectionHelper.MAJOR_VER < 8) {
                    stringToChat = getClass("{nms}.ChatSerializer").getMethod("a", String.class);
                }
                else {
                    stringToChat = getClass("{nms}.IChatBaseComponent$ChatSerializer").getMethod("a", String.class);
                }
                ReflectionHelper.GET_HANDLE = MethodHandles.lookup().unreflect(getHandle);
                ReflectionHelper.SEND_PACKET = MethodHandles.lookup().unreflect(sendPacket);
                ReflectionHelper.STRING_TO_CHAT = MethodHandles.lookup().unreflect(stringToChat);
                ReflectionHelper.packetPlayOutChat = getClass("{nms}.PacketPlayOutChat");
                ReflectionHelper.packetPlayOutChatComponent = getField(ReflectionHelper.packetPlayOutChat, "a");
                ReflectionHelper.packetPlayOutChatMessageType = getField(ReflectionHelper.packetPlayOutChat, "b");
                ReflectionHelper.packetPlayOutChatUuid = ((ReflectionHelper.MAJOR_VER >= 16) ? getField(ReflectionHelper.packetPlayOutChat, "c") : null);
                final Class<?> packetPlayOutTitle = getClass("{nms}.PacketPlayOutTitle");
                final Class<?> titleAction = getClass("{nms}.PacketPlayOutTitle$EnumTitleAction");
                ReflectionHelper.titlePacketConstructor = packetPlayOutTitle.getConstructor(titleAction, iChatBaseComponent);
                ReflectionHelper.titleTimesPacketConstructor = packetPlayOutTitle.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE);
                ReflectionHelper.enumActionTitle = titleAction.getField("TITLE").get(null);
                ReflectionHelper.enumActionSubtitle = titleAction.getField("SUBTITLE").get(null);
                if (ReflectionHelper.MAJOR_VER >= 12) {
                    final Method getChatMessageType = getClass("{nms}.ChatMessageType").getMethod("a", Byte.TYPE);
                    ReflectionHelper.enumChatMessageTypeMessage = getChatMessageType.invoke(null, 1);
                    ReflectionHelper.enumChatMessageTypeActionbar = getChatMessageType.invoke(null, 2);
                }
                ReflectionHelper.SETUP = true;
            }
            catch (final Exception e) {
                e.printStackTrace();
                ReflectionHelper.SETUP = false;
            }
        }
    }
    
    public static class MessagePart
    {
        private final List<ChatColor> styles;
        private MessageEvent onClick;
        private MessageEvent onHover;
        private String color;
        private ChatColor legacyColor;
        private String font;
        private String text;
        
        public MessagePart(final String text) {
            this.styles = new ArrayList<ChatColor>();
            this.text = ((text == null) ? "null" : text);
        }
        
        public JsonObject toJSON() {
            Objects.requireNonNull(this.text);
            final JsonObject obj = new JsonObject();
            obj.addProperty("text", this.text);
            if (this.color != null && !this.color.isEmpty()) {
                obj.addProperty("color", this.color.toLowerCase());
            }
            for (final ChatColor style : this.styles) {
                obj.addProperty((String)JSONMessage.stylesToNames.get((Object)style), true);
            }
            if (this.onClick != null) {
                obj.add("clickEvent", this.onClick.toJSON());
            }
            if (this.onHover != null) {
                obj.add("hoverEvent", this.onHover.toJSON());
            }
            if (this.font != null) {
                obj.addProperty("font", this.font);
            }
            return obj;
        }
        
        public String toLegacy() {
            final StringBuilder output = new StringBuilder();
            final ChatColor legacyColor = this.getColor();
            if (legacyColor != null) {
                output.append(legacyColor);
            }
            this.styles.stream().map((Function<? super Object, ?>)ChatColor::toString).forEach((Consumer<? super Object>)output::append);
            return output.append(this.text).toString();
        }
        
        public MessageEvent getOnClick() {
            return this.onClick;
        }
        
        public void setOnClick(final MessageEvent onClick) {
            this.onClick = onClick;
        }
        
        public MessageEvent getOnHover() {
            return this.onHover;
        }
        
        public void setOnHover(final MessageEvent onHover) {
            this.onHover = onHover;
        }
        
        public String getColorValue() {
            return this.color;
        }
        
        @Deprecated
        public ChatColor getColor() {
            if (this.legacyColor != null) {
                return this.legacyColor;
            }
            if (this.color.startsWith("#") && ReflectionHelper.MAJOR_VER < 16) {
                throw new IllegalStateException("Custom Hex colors can only be used in Minecraft 1.16 or newer!");
            }
            try {
                return ChatColor.valueOf(this.color.toUpperCase());
            }
            catch (final Exception ex) {
                return null;
            }
        }
        
        @Deprecated
        public void setColor(final ChatColor color) {
            this.setColor((color == null) ? null : color.name().toLowerCase());
            this.setLegacyColor(color);
        }
        
        public void setColor(final String color) {
            if (color != null && color.isEmpty()) {
                throw new IllegalArgumentException("Color cannot be null!");
            }
            this.color = color;
        }
        
        @Deprecated
        public void setLegacyColor(final ChatColor color) {
            this.legacyColor = color;
        }
        
        public List<ChatColor> getStyles() {
            return this.styles;
        }
        
        public void addStyle(final ChatColor style) {
            if (style == null) {
                throw new IllegalArgumentException("Style cannot be null!");
            }
            if (!style.isFormat()) {
                throw new IllegalArgumentException(style.name() + " is not a style!");
            }
            this.styles.add(style);
        }
        
        public String getFont() {
            return this.font;
        }
        
        public void setFont(final String font) {
            this.font = font;
        }
        
        public String getText() {
            return this.text;
        }
        
        public void setText(final String text) {
            this.text = text;
        }
    }
}

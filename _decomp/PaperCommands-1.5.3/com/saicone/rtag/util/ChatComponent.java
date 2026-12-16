// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import java.util.Map;
import com.saicone.rtag.tag.TagCompound;
import java.util.List;
import com.saicone.rtag.tag.TagList;
import java.util.Iterator;
import java.util.StringJoiner;
import com.saicone.rtag.tag.TagBase;
import java.util.Objects;
import com.saicone.rtag.Rtag;
import java.lang.invoke.MethodHandle;

public class ChatComponent
{
    public static final String[] NBT_PALETTE;
    public static final String[] NBT_PALETTE_HEX;
    public static final String[] NBT_PALETTE_BUNGEE;
    public static final String[] NBT_PALETTE_MINIMESSAGE;
    private static final Class<?> CHAT_BASE_COMPONENT;
    private static final char[] RAW_SUFFIX;
    private static final MethodHandle fromString;
    private static final MethodHandle fromComponent;
    private static final MethodHandle fromJson;
    private static final MethodHandle toJson;
    
    ChatComponent() {
    }
    
    public static boolean isChatComponent(final Object object) {
        if (object instanceof String) {
            final String s = (String)object;
            if (s.length() > 11) {
                final int index;
                if (s.charAt(0) == '{' && s.charAt(s.length() - 1) == '}' && (index = s.indexOf("\"text\":\"")) > 0) {
                    final int i = s.indexOf(34, index + 8) + 1;
                    final char c;
                    return i + 1 >= s.length() || (c = s.charAt(i)) == '}' || c == ',';
                }
            }
            else if (s.length() == 11) {
                return s.equals("{\"text\":\"\"}");
            }
            return false;
        }
        return ChatComponent.CHAT_BASE_COMPONENT.isInstance(object);
    }
    
    public static Object fromJson(final String json) {
        try {
            if (json == null || json.isEmpty()) {
                return null;
            }
            if (ServerInstance.Release.COMPONENT) {
                return ChatComponent.fromJson.invoke(json, Rtag.getMinecraftRegistry());
            }
            return ChatComponent.fromJson.invoke(json);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object fromString(final String string) {
        try {
            if (ServerInstance.MAJOR_VERSION >= 13) {
                return ChatComponent.fromString.invoke(string);
            }
            return (string == null || string.isEmpty()) ? null : ChatComponent.fromString.invoke(string)[0];
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static String toJson(final Object component) throws IllegalArgumentException {
        if (component instanceof String) {
            final Object o = fromString((String)component);
            if (o == null) {
                return "{\"text\":\"\"}";
            }
            return toJson(o);
        }
        else {
            Objects.requireNonNull(component, "The provided object cannot be null");
            if (!ChatComponent.CHAT_BASE_COMPONENT.isInstance(component)) {
                throw new IllegalArgumentException("The provided object isn't an IChatBaseComponent");
            }
            try {
                if (ServerInstance.Release.COMPONENT) {
                    return ChatComponent.toJson.invoke(component, Rtag.getMinecraftRegistry());
                }
                return ChatComponent.toJson.invoke(component);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
    }
    
    public static String toJsonOrNull(final Object component) throws IllegalArgumentException {
        if (component instanceof String) {
            return toJsonOrNull(fromString((String)component));
        }
        return (component == null) ? null : toJson(component);
    }
    
    public static String toString(final Object component) throws IllegalArgumentException {
        if (component instanceof String) {
            final Object o = fromJson((String)component);
            if (o == null) {
                return "";
            }
            return toString(o);
        }
        else {
            Objects.requireNonNull(component, "The provided object cannot be null");
            if (!ChatComponent.CHAT_BASE_COMPONENT.isInstance(component)) {
                throw new IllegalArgumentException("The provided object isn't an IChatBaseComponent");
            }
            try {
                return ChatComponent.fromComponent.invoke(component);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
    }
    
    public static String toStringOrNull(final Object component) throws IllegalArgumentException {
        if (component instanceof String) {
            return toStringOrNull(fromJson((String)component));
        }
        return (component == null) ? null : toString(component);
    }
    
    public static Object toPrettyComponent(final Object tag, final String indent) {
        return toPrettyComponent(tag, indent, ChatComponent.NBT_PALETTE);
    }
    
    public static Object toPrettyComponent(final Object tag, final String indent, final String[] palette) {
        return fromString(toPrettyString(tag, indent, palette));
    }
    
    public static String toPrettyJson(final Object tag, final String indent) {
        return toPrettyJson(tag, indent, ChatComponent.NBT_PALETTE);
    }
    
    public static String toPrettyJson(final Object tag, final String indent, final String[] palette) {
        return toJson(toPrettyString(tag, indent, palette));
    }
    
    public static String toPrettyString(final Object tag, final String indent) {
        return toPrettyString(tag, indent, ChatComponent.NBT_PALETTE);
    }
    
    public static String toPrettyString(final Object tag, final String indent, final String[] palette) {
        return pretty(tag, 0, (indent == null) ? "" : indent, palette);
    }
    
    private static String pretty(final Object tag, final int count, final String indent, final String[] palette) {
        final byte id = TagBase.getTypeId(tag);
        if (id < 1 || id > 12) {
            return palette[4] + "null";
        }
        if (id <= 6) {
            return palette[3] + TagBase.getValue(tag) + palette[4] + ChatComponent.RAW_SUFFIX[id];
        }
        switch (id) {
            case 7:
            case 11:
            case 12: {
                String suffix = palette[4] + ChatComponent.RAW_SUFFIX[id];
                final StringJoiner joiner = new StringJoiner(palette[0] + ", ", palette[0] + "[" + suffix + palette[0] + "; ", palette[0]);
                if (id == 11) {
                    suffix = "";
                }
                for (Object o : OptionalType.of(TagBase.getValue(tag))) {
                    joiner.add(palette[3] + o + suffix);
                }
                return joiner.toString();
            }
            case 8: {
                return palette[0] + "\"" + palette[2] + TagBase.getValue(tag) + palette[0];
            }
            case 9: {
                return prettyList(tag, count, indent, palette);
            }
            default: {
                return prettyCompound(tag, count, indent, palette);
            }
        }
    }
    
    private static String prettyList(final Object tag, final int count, final String indent, final String[] palette) {
        final List<Object> list = TagList.getValue(tag);
        if (list.isEmpty()) {
            return palette[0] + "[]";
        }
        final byte listId;
        StringJoiner joiner;
        if (indent.isEmpty() || (list.size() <= 8 && (listId = TagList.getType(tag)) >= 1 && listId <= 6)) {
            joiner = new StringJoiner(palette[0] + ", ", palette[0], palette[0]);
        }
        else {
            final String s = indent.repeat(count + 1);
            joiner = new StringJoiner(palette[0] + ",\n" + s, palette[0] + "[\n" + s, palette[0] + "\n" + indent.repeat(count));
        }
        for (final Object o : list) {
            joiner.add(pretty(o, count + 1, indent, palette));
        }
        return joiner.toString();
    }
    
    private static String prettyCompound(final Object tag, final int count, final String indent, final String[] palette) {
        final Map<String, Object> map = TagCompound.getValue(tag);
        if (map.isEmpty()) {
            return palette[0] + "{}";
        }
        StringJoiner joiner;
        if (indent.isEmpty()) {
            joiner = new StringJoiner(palette[0] + ", ", palette[0], palette[0]);
        }
        else {
            final String s = indent.repeat(count + 1);
            joiner = new StringJoiner(palette[0] + ",\n" + s, palette[0] + "{\n" + s, palette[0] + "\n" + indent.repeat(count));
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            joiner.add(palette[1] + (String)entry.getKey() + palette[0] + ": " + pretty(entry.getValue(), count + 1, indent, palette));
        }
        return joiner.toString();
    }
    
    static {
        NBT_PALETTE = new String[] { "§f", "§b", "§a", "§6", "§c" };
        NBT_PALETTE_HEX = new String[] { "§#FCFCFC", "§#55E3FF", "§#55FF71", "§#FFD500", "§#FF7155" };
        NBT_PALETTE_BUNGEE = new String[] { "§x§F§C§F§C§F§C", "§x§5§5§E§3§F§F", "§x§5§5§F§F§7§1", "§x§F§F§D§5§0§0", "§x§F§F§7§1§5§5" };
        NBT_PALETTE_MINIMESSAGE = new String[] { "<white>", "<aqua>", "<green>", "<gold>", "<red>" };
        RAW_SUFFIX = new char[] { '\0', 'b', 's', '\0', 'L', 'f', 'd', 'B', '\0', '\0', '\0', 'I', 'L' };
        MethodHandle method$fromString = null;
        MethodHandle method$fromComponent = null;
        MethodHandle method$fromJson = null;
        MethodHandle method$toJson = null;
        try {
            final Class<?> clazz = EasyLookup.addNMSClass("network.chat.IChatBaseComponent", "Component");
            EasyLookup.addClassId("ChatSerializer", clazz.getDeclaredClasses()[0]);
            EasyLookup.addOBCClass("util.CraftChatMessage");
            String fromJson2 = "a";
            String toJson2 = "a";
            if (ServerInstance.Type.MOJANG_MAPPED) {
                fromJson2 = "fromJson";
                toJson2 = "toJson";
            }
            if (ServerInstance.MAJOR_VERSION >= 13) {
                method$fromString = EasyLookup.staticMethod("CraftChatMessage", "fromStringOrNull", "IChatBaseComponent", String.class);
            }
            else {
                method$fromString = EasyLookup.unreflectMethod("CraftChatMessage", "fromString", String.class);
            }
            method$fromComponent = EasyLookup.staticMethod("CraftChatMessage", "fromComponent", String.class, "IChatBaseComponent");
            if (ServerInstance.Release.COMPONENT) {
                EasyLookup.addNMSClass("network.chat.IChatMutableComponent", "MutableComponent");
                method$fromJson = EasyLookup.staticMethod("ChatSerializer", fromJson2, "IChatMutableComponent", String.class, "HolderLookup.Provider");
                method$toJson = EasyLookup.staticMethod("ChatSerializer", toJson2, String.class, "IChatBaseComponent", "HolderLookup.Provider");
            }
            else {
                method$fromJson = EasyLookup.unreflectMethod("ChatSerializer", fromJson2, String.class);
                method$toJson = EasyLookup.staticMethod("ChatSerializer", toJson2, String.class, "IChatBaseComponent");
            }
        }
        catch (final ClassNotFoundException | NoSuchMethodException | IllegalAccessException e) {
            e.printStackTrace();
        }
        CHAT_BASE_COMPONENT = EasyLookup.classById("IChatBaseComponent");
        fromString = method$fromString;
        fromComponent = method$fromComponent;
        fromJson = method$fromJson;
        toJson = method$toJson;
    }
}

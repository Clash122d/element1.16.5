// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.regex.Pattern;

public final class Key
{
    private static final Pattern PATTERN;
    private static final int MINECRAFT_NAMESPACE_LENGTH;
    
    public static String stripNamespace(final String identifier) {
        final int index = identifier.indexOf(58);
        if (index == -1) {
            return identifier;
        }
        return identifier.substring(index + 1);
    }
    
    public static String stripMinecraftNamespace(final String identifier) {
        if (identifier.startsWith("minecraft:")) {
            return identifier.substring(Key.MINECRAFT_NAMESPACE_LENGTH);
        }
        if (!identifier.isEmpty() && identifier.charAt(0) == ':') {
            return identifier.substring(1);
        }
        return identifier;
    }
    
    public static boolean equals(final String firstIdentifier, final String secondIdentifier) {
        return stripMinecraftNamespace(firstIdentifier).equals(stripMinecraftNamespace(secondIdentifier));
    }
    
    public static String namespaced(final String identifier) {
        final int index = identifier.indexOf(58);
        if (index == -1) {
            return "minecraft:" + identifier;
        }
        if (index == 0) {
            return "minecraft" + identifier;
        }
        return identifier;
    }
    
    public static boolean isValid(final String identifier) {
        return Key.PATTERN.matcher(identifier).matches();
    }
    
    static {
        PATTERN = Pattern.compile("([0-9a-z_.-]*:)?[0-9a-z_/.-]*");
        MINECRAFT_NAMESPACE_LENGTH = "minecraft:".length();
    }
}

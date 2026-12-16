// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.menu;

import java.util.Locale;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public enum HeadType
{
    NAMED("namedhead", "head-"), 
    TEXTURE("texture", "texture-"), 
    HDB("hdb", "hdb-"), 
    BASE64("basehead", "basehead-");
    
    private static final HeadType[] VALUES;
    private final String hookName;
    private final String prefix;
    
    private HeadType(final String hookName, final String prefix) {
        this.hookName = hookName;
        this.prefix = prefix;
    }
    
    public String getHookName() {
        return this.hookName;
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public static Optional<HeadType> parseHeadType(@NotNull final String string) {
        for (final HeadType type : HeadType.VALUES) {
            if (string.startsWith(type.getPrefix().toLowerCase(Locale.ROOT))) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
    
    public static Optional<HeadType> getHeadType(@NotNull final String string) {
        for (final HeadType type : HeadType.VALUES) {
            if (type.getPrefix().equalsIgnoreCase(string)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
    
    static {
        VALUES = values();
    }
}

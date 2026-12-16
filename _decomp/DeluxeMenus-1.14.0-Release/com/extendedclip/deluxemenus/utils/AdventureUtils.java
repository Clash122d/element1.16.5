// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.ComponentSerializer;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.command.CommandSender;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.gson.GsonComponentSerializer;

public final class AdventureUtils
{
    private static final GsonComponentSerializer gson;
    
    private AdventureUtils() {
        throw new AssertionError((Object)"Util classes should not be initialized");
    }
    
    public static void sendJson(final CommandSender sender, final String json) {
        DeluxeMenus.getInstance().adventure().sender(sender).sendMessage(fromJson(json));
    }
    
    public static Component fromJson(final String json) {
        return ((ComponentSerializer<I, Component, String>)AdventureUtils.gson).deserialize(json);
    }
    
    static {
        gson = GsonComponentSerializer.gson();
    }
}

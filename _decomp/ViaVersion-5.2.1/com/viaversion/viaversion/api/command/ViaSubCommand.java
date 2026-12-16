// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.command;

import com.viaversion.viaversion.util.ChatColorUtil;
import java.util.Collections;
import java.util.List;

public interface ViaSubCommand
{
    String name();
    
    String description();
    
    default String usage() {
        return this.name();
    }
    
    default String permission() {
        return "viaversion.admin." + this.name();
    }
    
    boolean execute(final ViaCommandSender p0, final String[] p1);
    
    default List<String> onTabComplete(final ViaCommandSender sender, final String[] args) {
        return Collections.emptyList();
    }
    
    default String color(final String s) {
        return ChatColorUtil.translateAlternateColorCodes(s);
    }
    
    default void sendMessage(final ViaCommandSender sender, final String message, final Object... args) {
        sender.sendMessage(color((args == null) ? message : String.format(message, args)));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtpcooldown;

import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public final class JsonMessageBuilder
{
    public static void sendCancelButton(final Player player, final String cancelText) {
        final TextComponent message = new TextComponent(ChatColor.translateAlternateColorCodes('&', cancelText));
        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/tpcooldown_cancel"));
        player.spigot().sendMessage((BaseComponent)message);
    }
    
    @Generated
    private JsonMessageBuilder() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

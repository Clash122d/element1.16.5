// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.other;

import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.TextComponent;

public class MsgToJson
{
    public static TextComponent translate(final String newDeathMessage, final String originalDeathMessage) {
        final TextComponent message = new TextComponent(TextComponent.fromLegacyText(newDeathMessage));
        final TextComponent hoverBase = new TextComponent(TextComponent.fromLegacyText(originalDeathMessage));
        final BaseComponent[] hoverComponent = new ComponentBuilder((BaseComponent)hoverBase).create();
        final HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, hoverComponent);
        message.setHoverEvent(hoverEvent);
        return message;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service.message;

import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import dev.geco.gsit.GSitMain;
import dev.geco.gsit.service.MessageService;

public class SpigotMessageService extends MessageService
{
    protected boolean allowBungeeMessages;
    
    public SpigotMessageService(final GSitMain gSitMain) {
        super(gSitMain);
        this.allowBungeeMessages = true;
        try {
            Class.forName("net.md_5.bungee.api.ChatMessageType");
        }
        catch (final Throwable e) {
            this.allowBungeeMessages = false;
        }
    }
    
    @Override
    public String toFormattedMessage(final String text, final Object... rawReplaceList) {
        return ChatColor.translateAlternateColorCodes('&', this.replaceHexColorsDirectly(this.replaceText(text, rawReplaceList).replace("<lang:key.sneak>", "Sneak")));
    }
    
    @Override
    public void sendMessage(@NotNull final CommandSender target, final String message, final Object... replaceList) {
        final String translatedMessage = this.getTranslatedMessage(message, this.getLanguageForTarget(target), replaceList);
        if (translatedMessage.isEmpty()) {
            return;
        }
        target.sendMessage(translatedMessage);
    }
    
    @Override
    public void sendActionBarMessage(@NotNull final Player target, final String message, final Object... replaceList) {
        if (!this.allowBungeeMessages) {
            return;
        }
        final String translatedMessage = this.getTranslatedMessage(message, this.getLanguageForTarget((CommandSender)target), replaceList);
        if (translatedMessage.isEmpty()) {
            return;
        }
        target.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(translatedMessage));
    }
}

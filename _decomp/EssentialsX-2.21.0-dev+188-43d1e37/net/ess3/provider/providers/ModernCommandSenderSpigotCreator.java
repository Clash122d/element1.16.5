// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import java.util.UUID;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.BaseComponent;
import org.bukkit.command.CommandSender;

public final class ModernCommandSenderSpigotCreator
{
    private ModernCommandSenderSpigotCreator() {
    }
    
    public static CommandSender.Spigot stupidDumbHackToMakeTheJvmHappy(final BukkitSenderProvider provider) {
        return new CommandSender.Spigot() {
            public void sendMessage(final BaseComponent component) {
                provider.sendMessage(component.toLegacyText());
            }
            
            public void sendMessage(final BaseComponent... components) {
                this.sendMessage((BaseComponent)new TextComponent(components));
            }
            
            public void sendMessage(final UUID sender, final BaseComponent... components) {
                this.sendMessage(components);
            }
            
            public void sendMessage(final UUID sender, final BaseComponent component) {
                this.sendMessage(component);
            }
        };
    }
}

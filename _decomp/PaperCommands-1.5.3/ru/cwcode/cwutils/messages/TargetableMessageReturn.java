// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import java.util.function.Function;

public class TargetableMessageReturn extends RuntimeException
{
    Function<CommandSender, Component> messageGetter;
    
    public TargetableMessageReturn(final Function<CommandSender, Component> messageGetter) {
        this.messageGetter = messageGetter;
    }
    
    public Component getMessage(final CommandSender sender) {
        return this.messageGetter.apply(sender);
    }
}

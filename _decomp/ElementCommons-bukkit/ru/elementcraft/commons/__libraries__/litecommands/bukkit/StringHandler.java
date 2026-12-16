// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import org.bukkit.ChatColor;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.function.UnaryOperator;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.handle.Handler;

class StringHandler implements Handler<CommandSender, String>
{
    static final UnaryOperator<String> DESERIALIZE_AMPERSAND;
    
    @Override
    public void handle(final CommandSender sender, final LiteInvocation invocation, final String value) {
        sender.sendMessage((String)StringHandler.DESERIALIZE_AMPERSAND.apply(value));
    }
    
    static {
        DESERIALIZE_AMPERSAND = (UnaryOperator)(text -> ChatColor.translateAlternateColorCodes('&', text));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.paper;

import ru.cwcode.commands.api.Sender;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import ru.cwcode.commands.Command;
import org.bukkit.command.CommandExecutor;
import ru.cwcode.commands.CommandParser;

public class PaperCommandParser extends CommandParser implements CommandExecutor
{
    public PaperCommandParser(final Command command) {
        super(command);
    }
    
    public boolean onCommand(@NotNull final CommandSender commandSender, final org.bukkit.command.Command command, @NotNull final String usedAlias, @NotNull final String[] strings) {
        return this.onCommandExecute(new PaperSender(commandSender), usedAlias, strings);
    }
}

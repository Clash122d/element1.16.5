// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.paper;

import org.jetbrains.annotations.Nullable;
import ru.cwcode.commands.api.Sender;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.TabCompleter;

public class PaperTabCompleter extends TabCompleter implements org.bukkit.command.TabCompleter
{
    public PaperTabCompleter(final Command command) {
        super(command);
    }
    
    @Nullable
    public List<String> onTabComplete(@NotNull final CommandSender commandSender, final org.bukkit.command.Command command, @NotNull final String s, @NotNull final String[] strings) {
        return this.onTabComplete(new PaperSender(commandSender), strings);
    }
}

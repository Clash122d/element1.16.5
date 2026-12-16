// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.bukkit;

import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.platform.SuggestionListener;
import ru.elementcraft.commons.__libraries__.litecommands.platform.ExecuteListener;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import org.bukkit.command.Command;

class SimpleCommand extends Command
{
    private final CommandSection<CommandSender> commandSection;
    private final ExecuteListener<CommandSender> executeListener;
    private final SuggestionListener<CommandSender> suggestionListener;
    
    SimpleCommand(final CommandSection<CommandSender> commandSection, final ExecuteListener<CommandSender> executeListener, final SuggestionListener<CommandSender> suggestionListener) {
        super(commandSection.getName(), "", "/" + commandSection.getName(), (List)new ArrayList(commandSection.getAliases()));
        this.commandSection = commandSection;
        this.executeListener = executeListener;
        this.suggestionListener = suggestionListener;
    }
    
    public boolean execute(@NotNull final CommandSender sender, @NotNull final String alias, final String[] args) {
        this.executeListener.execute(sender, new LiteInvocation(new BukkitSender(sender), this.commandSection.getName(), alias, args));
        return true;
    }
    
    @NotNull
    public List<String> tabComplete(@NotNull final CommandSender sender, @NotNull final String alias, final String[] args) {
        return this.suggestionListener.suggest(sender, new LiteInvocation(new BukkitSender(sender), this.commandSection.getName(), alias, args)).multilevelSuggestions();
    }
}

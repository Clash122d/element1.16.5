// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggestionStack;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ExecuteResult;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.litecommands.handle.ExecuteResultHandler;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.litecommands.platform.RegistryPlatform;

public class CommandService<SENDER>
{
    private final RegistryPlatform<SENDER> platform;
    private final Map<String, CommandSection<SENDER>> commands;
    private final ExecuteResultHandler<SENDER> handler;
    
    public CommandService(final RegistryPlatform<SENDER> platform, final ExecuteResultHandler<SENDER> handler) {
        this.commands = new HashMap<String, CommandSection<SENDER>>();
        this.platform = platform;
        this.handler = handler;
    }
    
    public CommandSection<SENDER> getSection(final String key) {
        return this.commands.get(key);
    }
    
    public Collection<CommandSection<SENDER>> getSections() {
        return Collections.unmodifiableCollection((Collection<? extends CommandSection<SENDER>>)this.commands.values());
    }
    
    public void register(final CommandSection<SENDER> section) {
        this.commands.put(section.getName(), section);
        for (final String alias : section.getAliases()) {
            this.commands.put(alias, section);
        }
        this.platform.registerListener(section, (sender, invocation) -> {
            final ExecuteResult result = section.execute(invocation.withHandle(sender));
            this.handler.handle((SENDER)sender, invocation, result);
            return result;
        }, (sender, invocation) -> section.findSuggestion(invocation.withHandle(sender), 0).merge());
    }
    
    public RegistryPlatform<SENDER> getPlatform() {
        return this.platform;
    }
    
    public ExecuteResultHandler<SENDER> getHandler() {
        return this.handler;
    }
}

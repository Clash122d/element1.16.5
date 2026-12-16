// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Collections;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Argument;

public class EmptyArg extends Argument
{
    @Override
    public boolean valid(final String raw) {
        return true;
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return Collections.singletonList(this.argumentName());
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.empty.name", new Object[0]);
    }
}

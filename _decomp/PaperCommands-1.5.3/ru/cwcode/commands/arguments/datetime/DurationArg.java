// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.datetime;

import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.cwutils.datetime.StringToDuration;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.List;
import ru.cwcode.commands.Argument;

public class DurationArg extends Argument
{
    private List<String> completions;
    
    public DurationArg() {
        this.completions = List.of(CommandsAPI.l10n.get("argument.duration.completions.y", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.M", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.w", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.d", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.h", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.m", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.s", new Object[0]), CommandsAPI.l10n.get("argument.duration.completions.t", new Object[0]));
    }
    
    @Override
    public boolean valid(final String raw) {
        return StringToDuration.isValid(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return this.completions;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.duration.name", new Object[0]);
    }
    
    @Override
    protected String hint() {
        return CommandsAPI.l10n.get("argument.duration.hint", new Object[0]);
    }
    
    @Override
    public Object map() {
        return StringToDuration.parse(this.raw);
    }
}

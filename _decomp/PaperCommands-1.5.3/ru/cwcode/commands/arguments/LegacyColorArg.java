// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.cwutils.colors.ColorUtils;
import ru.cwcode.commands.Argument;

public class LegacyColorArg extends Argument
{
    @Override
    public boolean valid(final String raw) {
        return ColorUtils.isColor(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return ColorUtils.getColors();
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.color.name", new Object[0]);
    }
}

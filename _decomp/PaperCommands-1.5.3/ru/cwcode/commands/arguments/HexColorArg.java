// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import ru.cwcode.commands.api.CommandsAPI;
import java.util.regex.Pattern;
import ru.cwcode.commands.arguments.basic.StringArg;

public class HexColorArg extends StringArg
{
    public HexColorArg() {
        this.setPattern(Pattern.compile("#[0-9A-F]{6}|#[0-9A-F]{3}", 2));
    }
    
    public HexColorArg(final String placeholder) {
        this();
        this.placeholder = placeholder;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.hex.name", new Object[0]);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.spaced;

import java.util.List;
import ru.cwcode.commands.arguments.ListArg;

public class SpacedListArg extends ListArg implements SpacedArgument
{
    public SpacedListArg(final String name, final List<String> acceptableStrings) {
        super(name, acceptableStrings);
    }
    
    public SpacedListArg(final String name, final String... acceptableStrings) {
        super(name, acceptableStrings);
    }
}

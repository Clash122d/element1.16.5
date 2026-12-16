// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.spaced;

import java.util.function.Predicate;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import java.util.function.Function;
import ru.cwcode.commands.arguments.basic.DynamicArg;

public class SpacedDynamicArg extends DynamicArg implements SpacedArgument
{
    public SpacedDynamicArg(final String name, final Function<Sender, List<String>> dynamicArgument, final Predicate<String> predicate) {
        super(name, dynamicArgument, predicate);
    }
}

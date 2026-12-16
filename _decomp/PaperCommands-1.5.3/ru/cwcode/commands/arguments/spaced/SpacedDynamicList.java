// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.spaced;

import ru.cwcode.commands.Receiver;
import ru.cwcode.commands.arguments.DynamicList;

public class SpacedDynamicList extends DynamicList implements SpacedArgument
{
    public SpacedDynamicList(final String name, final Receiver receiver) {
        super(name, receiver);
    }
}

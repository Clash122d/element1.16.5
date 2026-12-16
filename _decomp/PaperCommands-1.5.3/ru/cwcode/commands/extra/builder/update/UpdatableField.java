// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder.update;

import ru.cwcode.commands.extra.TriConsumer;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.api.Sender;

public class UpdatableField<E, V, S extends Sender>
{
    String name;
    Argument argument;
    TriConsumer<E, V, S> consumer;
    
    public UpdatableField(final String name, final Argument argument, final TriConsumer<E, V, S> consumer) {
        this.name = name;
        this.argument = argument;
        this.consumer = consumer;
    }
}

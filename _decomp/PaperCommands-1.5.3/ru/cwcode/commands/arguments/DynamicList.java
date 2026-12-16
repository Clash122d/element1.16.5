// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Receiver;
import ru.cwcode.commands.Argument;

public class DynamicList extends Argument
{
    private final String name;
    Receiver receiver;
    
    public DynamicList(final String name, final Receiver receiver) {
        this.receiver = receiver;
        this.name = name;
    }
    
    @Override
    public boolean valid(final String raw) {
        return this.receiver.receive().contains(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return this.receiver.receive();
    }
    
    @Override
    public String argumentName() {
        return this.name;
    }
}

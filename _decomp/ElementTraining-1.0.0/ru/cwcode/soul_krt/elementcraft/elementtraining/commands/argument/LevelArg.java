// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.commands.argument;

import java.util.List;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Argument;

public class LevelArg extends Argument
{
    public boolean valid(final String s) {
        return false;
    }
    
    public Collection<String> completions(final Sender sender) {
        return (Collection<String>)List.of();
    }
    
    public String argumentName() {
        return "";
    }
    
    public Object map() {
        return super.map();
    }
}

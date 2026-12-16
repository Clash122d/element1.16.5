// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.paper;

import ru.cwcode.commands.Command;

public class PaperCommand
{
    PaperTabCompleter tabCompleter;
    PaperCommandParser commandParser;
    
    public PaperCommand(final Command command) {
        this.tabCompleter = new PaperTabCompleter(command);
        this.commandParser = new PaperCommandParser(command);
    }
    
    public PaperTabCompleter getTabCompleter() {
        return this.tabCompleter;
    }
    
    public PaperCommandParser getCommandParser() {
        return this.commandParser;
    }
}

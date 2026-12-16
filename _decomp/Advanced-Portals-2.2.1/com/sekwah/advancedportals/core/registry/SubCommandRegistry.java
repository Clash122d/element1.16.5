// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

import java.util.List;
import java.util.Collections;
import java.util.HashMap;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.util.InfoLogger;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.commands.SubCommand;
import java.util.Map;

public class SubCommandRegistry
{
    protected Map<String, SubCommand> subCommandMap;
    protected ArrayList<String> subCommands;
    @Inject
    private InfoLogger infoLogger;
    
    public SubCommandRegistry() {
        this.subCommandMap = new HashMap<String, SubCommand>();
        this.subCommands = new ArrayList<String>();
    }
    
    public boolean registerSubCommand(final String arg, final SubCommand subCommand) {
        if (subCommand == null) {
            this.infoLogger.warning("The subcommand '" + arg + "' cannot be null.");
            return false;
        }
        if (this.subCommandMap.containsKey(arg)) {
            this.infoLogger.warning("The subcommand '" + arg + "' already exists.");
            return false;
        }
        this.subCommandMap.put(arg.toLowerCase(), subCommand);
        this.subCommands.add(arg.toLowerCase());
        Collections.sort(this.subCommands);
        return true;
    }
    
    public ArrayList<String> getSubCommands() {
        return this.subCommands;
    }
    
    public boolean isArgRegistered(final String arg) {
        return this.subCommandMap.containsKey(arg.toLowerCase());
    }
    
    public SubCommand getSubCommand(final String arg) {
        if (this.subCommandMap.containsKey(arg.toLowerCase())) {
            return this.subCommandMap.get(arg.toLowerCase());
        }
        return null;
    }
}

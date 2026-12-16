// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public class CommandParts
{
    public static NoArgCommandFlag.Builder flag(final char flag, final Component description) {
        return NoArgCommandFlag.builder(flag, description);
    }
    
    public static CommandArgument.Builder arg(final TranslatableComponent name, final Component description) {
        return CommandArgument.builder(name, description);
    }
    
    private CommandParts() {
    }
}

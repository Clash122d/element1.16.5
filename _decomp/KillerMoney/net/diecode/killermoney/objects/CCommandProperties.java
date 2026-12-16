// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import java.util.ArrayList;
import net.diecode.killermoney.enums.RunMethod;

public class CCommandProperties
{
    private final RunMethod runMethod;
    private final ArrayList<CCommand> cCommands;
    private final boolean enabled;
    
    public CCommandProperties(final RunMethod runMethod, final ArrayList<CCommand> cCommands, final boolean enabled) {
        this.runMethod = runMethod;
        this.cCommands = cCommands;
        this.enabled = enabled;
    }
    
    public RunMethod getRunMethod() {
        return this.runMethod;
    }
    
    public ArrayList<CCommand> getCCommands() {
        return this.cCommands;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
}

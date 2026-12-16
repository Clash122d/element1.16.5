// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

public class CommandKey
{
    private Integer minArgs;
    private Integer maxArgs;
    private String key;
    private Command cmd;
    
    public CommandKey(final String key, final Command cmd) {
        this.minArgs = null;
        this.maxArgs = null;
        this.key = "";
        this.key = key;
        this.cmd = cmd;
    }
    
    public CommandKey(final String key, final Command cmd, final int minArgs, final int maxArgs) {
        this(key, cmd);
        this.minArgs = minArgs;
        this.maxArgs = maxArgs;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public boolean hasValidNumberOfArgs(final int args) {
        if (this.minArgs == null) {
            this.minArgs = this.cmd.getMinArgs();
        }
        if (this.maxArgs == null) {
            this.maxArgs = this.cmd.getMaxArgs();
        }
        return (this.minArgs <= args && this.maxArgs >= args) || (this.minArgs <= args && this.maxArgs == -1);
    }
    
    @Override
    public String toString() {
        return "[" + this.key + "(" + this.minArgs + ", " + this.maxArgs + ")" + "]";
    }
}

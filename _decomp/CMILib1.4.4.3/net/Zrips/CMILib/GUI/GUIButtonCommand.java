// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import net.Zrips.CMILib.Container.CommandType;

class GUIButtonCommand
{
    private String command;
    private CommandType vis;
    
    public GUIButtonCommand(final String command) {
        this.vis = CommandType.gui;
        this.command = command;
    }
    
    public GUIButtonCommand(final String command, final CommandType vis) {
        this.vis = CommandType.gui;
        this.command = command;
        this.vis = vis;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public void setCommand(final String command) {
        this.command = command;
    }
    
    public CommandType getVis() {
        return this.vis;
    }
    
    public void setVis(final CommandType vis) {
        this.vis = vis;
    }
}

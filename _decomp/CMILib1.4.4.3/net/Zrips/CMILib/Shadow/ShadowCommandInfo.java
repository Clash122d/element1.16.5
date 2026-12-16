// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Shadow;

public class ShadowCommandInfo
{
    private String cmd;
    private ShadowCommandType type;
    
    public ShadowCommandInfo(final ShadowCommandType type, final String cmd) {
        this.cmd = "";
        this.type = ShadowCommandType.Console;
        this.type = type;
        this.cmd = cmd;
    }
    
    public ShadowCommandType getType() {
        return this.type;
    }
    
    public void setType(final ShadowCommandType type) {
        this.type = type;
    }
    
    public String getCmd() {
        return this.cmd;
    }
    
    public void setCmd(final String cmd) {
        this.cmd = cmd;
    }
}

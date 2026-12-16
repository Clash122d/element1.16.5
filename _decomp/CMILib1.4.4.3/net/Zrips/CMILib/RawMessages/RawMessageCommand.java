// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.RawMessages;

import org.bukkit.command.CommandSender;
import java.util.UUID;

public class RawMessageCommand
{
    private Long id;
    private Long time;
    private UUID uuid;
    private boolean keep;
    private String command;
    
    public RawMessageCommand() {
        this(null);
    }
    
    public RawMessageCommand(final UUID uuid) {
        this.id = null;
        this.time = 0L;
        this.uuid = null;
        this.keep = false;
        this.command = null;
        this.id = RawMessageManager.add(this);
        this.time = System.currentTimeMillis();
        this.uuid = uuid;
    }
    
    public void run(final CommandSender sender) {
    }
    
    public Long getId() {
        return this.id;
    }
    
    @Deprecated
    public String getCommandToPerform() {
        return this.getCommand();
    }
    
    public String getCommand() {
        return RawMessageManager.rmccmd + this.id;
    }
    
    public void delete() {
        RawMessageManager.delete(this);
    }
    
    public boolean isKeep() {
        return this.keep;
    }
    
    public void setKeep(final boolean keep) {
        this.keep = keep;
    }
    
    public Long getCreationTime() {
        return this.time;
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public void setOriginalCommand(final String command) {
        this.command = command.replace("  ", " ");
    }
    
    public String getOriginalCommand() {
        return this.command;
    }
}

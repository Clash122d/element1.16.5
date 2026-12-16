// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import org.bukkit.command.CommandSender;
import net.diecode.killermoney.enums.SenderType;
import net.diecode.killermoney.enums.KMPermission;
import net.diecode.killermoney.enums.KMCommandType;
import java.util.ArrayList;

public abstract class KMSubCommand
{
    protected ArrayList<KMCommandType> usable;
    protected String command;
    protected KMPermission permission;
    protected SenderType senderType;
    protected int minArgs;
    protected String usage;
    protected ArrayList<String> aliases;
    protected ArrayList<String> acceptableValues;
    
    public KMSubCommand(final ArrayList<KMCommandType> usable, final String command) {
        this.usable = usable;
        this.command = command;
    }
    
    public ArrayList<KMCommandType> getUsable() {
        return this.usable;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public KMPermission getPermission() {
        return this.permission;
    }
    
    public SenderType getSenderType() {
        return this.senderType;
    }
    
    public int getMinArgs() {
        return this.minArgs;
    }
    
    public String getUsage() {
        return this.usage;
    }
    
    public ArrayList<String> getAliases() {
        return this.aliases;
    }
    
    public ArrayList<String> getAcceptableValues() {
        return this.acceptableValues;
    }
    
    public abstract void run(final CommandSender cs, final String[] args);
}

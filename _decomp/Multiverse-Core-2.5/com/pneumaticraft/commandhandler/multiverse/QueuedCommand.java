// 
// Decompiled by Procyon v0.6.0
// 

package com.pneumaticraft.commandhandler.multiverse;

import java.lang.reflect.Method;
import java.util.Calendar;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import java.util.List;

public class QueuedCommand
{
    private String name;
    private List<?> args;
    private Class<?>[] paramTypes;
    private CommandSender sender;
    private Plugin plugin;
    private Calendar timeRequested;
    private String success;
    private String fail;
    private int expiration;
    private boolean alreadyRun;
    
    public QueuedCommand(final String commandName, final List<?> args, final Class<?>[] partypes, final CommandSender sender, final Calendar instance, final Plugin plugin, final String success, final String fail, final int expiration) {
        this.plugin = plugin;
        this.name = commandName;
        this.args = args;
        this.sender = sender;
        this.timeRequested = instance;
        this.paramTypes = partypes;
        this.setSuccess(success);
        this.setFail(fail);
        this.expiration = expiration;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public boolean execute() {
        this.timeRequested.add(13, this.expiration);
        if (this.timeRequested.after(Calendar.getInstance())) {
            if (this.alreadyRun) {
                this.sender.sendMessage("This command has already been run! Please type the original command again if you want to rerun it.");
                return false;
            }
            try {
                this.alreadyRun = true;
                final Method method = this.plugin.getClass().getMethod(this.name, this.paramTypes);
                final Object[] listAsArray = this.args.toArray(new Object[this.args.size()]);
                final Object returnVal = method.invoke(this.plugin, listAsArray);
                return !(returnVal instanceof Boolean) || (boolean)returnVal;
            }
            catch (final Exception e) {
                System.out.print(e.getMessage());
                return false;
            }
        }
        this.sender.sendMessage("This command has expired. Please type the original command again.");
        return false;
    }
    
    private void setSuccess(final String success) {
        this.success = success;
    }
    
    public String getSuccess() {
        return this.success;
    }
    
    private void setFail(final String fail) {
        this.fail = fail;
    }
    
    public String getFail() {
        return this.fail;
    }
}

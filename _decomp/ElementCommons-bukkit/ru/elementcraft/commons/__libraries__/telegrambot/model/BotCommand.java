// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class BotCommand implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String command;
    private String description;
    
    public BotCommand(final String command, final String description) {
        this.command = command;
        this.description = description;
    }
    
    BotCommand() {
    }
    
    public String command() {
        return this.command;
    }
    
    public String description() {
        return this.description;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BotCommand that = (BotCommand)o;
        if (this.command != null) {
            if (this.command.equals(that.command)) {
                return (this.description != null) ? this.description.equals(that.description) : (that.description == null);
            }
        }
        else if (that.command == null) {
            return (this.description != null) ? this.description.equals(that.description) : (that.description == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.command != null) ? this.command.hashCode() : 0;
        result = 31 * result + ((this.description != null) ? this.description.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "BotCommand{command='" + this.command + '\'' + ", description='" + this.description + '\'' + '}';
    }
}

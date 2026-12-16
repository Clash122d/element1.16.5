// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import me.yic.xconomy.XConomy;

public class RecordInfo
{
    private final String type;
    private final String command;
    private final String comment;
    
    public RecordInfo(final String type, final String command, final Object comment) {
        if (command == null) {
            this.type = type;
            this.command = Thread.currentThread().getStackTrace()[this.getindex()].getClassName();
            this.comment = "N/A";
        }
        else if (comment == null) {
            this.type = type;
            this.command = command;
            this.comment = "N/A";
        }
        else {
            this.type = type;
            this.command = command;
            if (comment instanceof StringBuilder) {
                this.comment = comment.toString();
            }
            else {
                this.comment = (String)comment;
            }
        }
    }
    
    private int getindex() {
        if (XConomy.version.equals("Bukkit")) {
            return 4;
        }
        return 5;
    }
    
    public String getType() {
        return this.type;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public String getComment() {
        return this.comment;
    }
}

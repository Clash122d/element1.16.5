// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.utils;

public class MessageConfig
{
    private String noPermissionMessage;
    private String usageMessage;
    private String helpHeaderMessage;
    private String helpFormat;
    
    public MessageConfig() {
        this.noPermissionMessage = "&cYou are not allowed to do this!";
        this.usageMessage = "&ePlease use &b{usage}!";
        this.helpHeaderMessage = "&e{commandName} Command Help:";
        this.helpFormat = "&b- &e{usage}";
    }
    
    public String getNoPermissionMessage() {
        return this.noPermissionMessage;
    }
    
    public String getUsageMessage() {
        return this.usageMessage;
    }
    
    public String getHelpHeaderMessage() {
        return this.helpHeaderMessage;
    }
    
    public String getHelpFormat() {
        return this.helpFormat;
    }
    
    public void setNoPermissionMessage(final String noPermissionMessage) {
        this.noPermissionMessage = noPermissionMessage;
    }
    
    public void setUsageMessage(final String usageMessage) {
        this.usageMessage = usageMessage;
    }
    
    public void setHelpHeaderMessage(final String helpHeaderMessage) {
        this.helpHeaderMessage = helpHeaderMessage;
    }
    
    public void setHelpFormat(final String helpFormat) {
        this.helpFormat = helpFormat;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessageConfig)) {
            return false;
        }
        final MessageConfig other = (MessageConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$noPermissionMessage = this.getNoPermissionMessage();
        final Object other$noPermissionMessage = other.getNoPermissionMessage();
        Label_0065: {
            if (this$noPermissionMessage == null) {
                if (other$noPermissionMessage == null) {
                    break Label_0065;
                }
            }
            else if (this$noPermissionMessage.equals(other$noPermissionMessage)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$usageMessage = this.getUsageMessage();
        final Object other$usageMessage = other.getUsageMessage();
        Label_0102: {
            if (this$usageMessage == null) {
                if (other$usageMessage == null) {
                    break Label_0102;
                }
            }
            else if (this$usageMessage.equals(other$usageMessage)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$helpHeaderMessage = this.getHelpHeaderMessage();
        final Object other$helpHeaderMessage = other.getHelpHeaderMessage();
        Label_0139: {
            if (this$helpHeaderMessage == null) {
                if (other$helpHeaderMessage == null) {
                    break Label_0139;
                }
            }
            else if (this$helpHeaderMessage.equals(other$helpHeaderMessage)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$helpFormat = this.getHelpFormat();
        final Object other$helpFormat = other.getHelpFormat();
        if (this$helpFormat == null) {
            if (other$helpFormat == null) {
                return true;
            }
        }
        else if (this$helpFormat.equals(other$helpFormat)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof MessageConfig;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $noPermissionMessage = this.getNoPermissionMessage();
        result = result * 59 + (($noPermissionMessage == null) ? 43 : $noPermissionMessage.hashCode());
        final Object $usageMessage = this.getUsageMessage();
        result = result * 59 + (($usageMessage == null) ? 43 : $usageMessage.hashCode());
        final Object $helpHeaderMessage = this.getHelpHeaderMessage();
        result = result * 59 + (($helpHeaderMessage == null) ? 43 : $helpHeaderMessage.hashCode());
        final Object $helpFormat = this.getHelpFormat();
        result = result * 59 + (($helpFormat == null) ? 43 : $helpFormat.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "MessageConfig(noPermissionMessage=" + this.getNoPermissionMessage() + ", usageMessage=" + this.getUsageMessage() + ", helpHeaderMessage=" + this.getHelpHeaderMessage() + ", helpFormat=" + this.getHelpFormat() + ")";
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger.config;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private boolean enabled;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.enabled = true;
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    @Generated
    public void setMessages(final MessagesConfiguration messages) {
        this.messages = messages;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Configuration)) {
            return false;
        }
        final Configuration other = (Configuration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isEnabled() != other.isEnabled()) {
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        if (this$messages == null) {
            if (other$messages == null) {
                return true;
            }
        }
        else if (this$messages.equals(other$messages)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Configuration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isEnabled() ? 79 : 97);
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(enabled=" + this.isEnabled() + ", messages=" + String.valueOf(this.getMessages());
    }
}

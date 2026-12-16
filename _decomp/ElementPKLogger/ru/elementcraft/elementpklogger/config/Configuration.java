// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.config;

import lombok.Generated;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private boolean logPassiveAbilities;
    private Set<String> ignoreLogAbilities;
    private boolean debugElements;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.logPassiveAbilities = true;
        this.ignoreLogAbilities = new HashSet<String>(List.of("Illumination"));
        this.debugElements = true;
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public boolean isLogPassiveAbilities() {
        return this.logPassiveAbilities;
    }
    
    @Generated
    public Set<String> getIgnoreLogAbilities() {
        return this.ignoreLogAbilities;
    }
    
    @Generated
    public boolean isDebugElements() {
        return this.debugElements;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setLogPassiveAbilities(final boolean logPassiveAbilities) {
        this.logPassiveAbilities = logPassiveAbilities;
    }
    
    @Generated
    public void setIgnoreLogAbilities(final Set<String> ignoreLogAbilities) {
        this.ignoreLogAbilities = ignoreLogAbilities;
    }
    
    @Generated
    public void setDebugElements(final boolean debugElements) {
        this.debugElements = debugElements;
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
        if (this.isLogPassiveAbilities() != other.isLogPassiveAbilities()) {
            return false;
        }
        if (this.isDebugElements() != other.isDebugElements()) {
            return false;
        }
        final Object this$ignoreLogAbilities = this.getIgnoreLogAbilities();
        final Object other$ignoreLogAbilities = other.getIgnoreLogAbilities();
        Label_0091: {
            if (this$ignoreLogAbilities == null) {
                if (other$ignoreLogAbilities == null) {
                    break Label_0091;
                }
            }
            else if (this$ignoreLogAbilities.equals(other$ignoreLogAbilities)) {
                break Label_0091;
            }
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
        result = result * 59 + (this.isLogPassiveAbilities() ? 79 : 97);
        result = result * 59 + (this.isDebugElements() ? 79 : 97);
        final Object $ignoreLogAbilities = this.getIgnoreLogAbilities();
        result = result * 59 + (($ignoreLogAbilities == null) ? 43 : $ignoreLogAbilities.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(logPassiveAbilities=" + this.isLogPassiveAbilities() + ", ignoreLogAbilities=" + String.valueOf(this.getIgnoreLogAbilities()) + ", debugElements=" + this.isDebugElements() + ", messages=" + String.valueOf(this.getMessages());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.config;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private GiftsConfiguration gifts;
    private ShulkersConfiguration shulkers;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.gifts = new GiftsConfiguration();
        this.shulkers = new ShulkersConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public GiftsConfiguration getGifts() {
        return this.gifts;
    }
    
    @Generated
    public ShulkersConfiguration getShulkers() {
        return this.shulkers;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setGifts(final GiftsConfiguration gifts) {
        this.gifts = gifts;
    }
    
    @Generated
    public void setShulkers(final ShulkersConfiguration shulkers) {
        this.shulkers = shulkers;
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
        final Object this$gifts = this.getGifts();
        final Object other$gifts = other.getGifts();
        Label_0065: {
            if (this$gifts == null) {
                if (other$gifts == null) {
                    break Label_0065;
                }
            }
            else if (this$gifts.equals(other$gifts)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$shulkers = this.getShulkers();
        final Object other$shulkers = other.getShulkers();
        Label_0102: {
            if (this$shulkers == null) {
                if (other$shulkers == null) {
                    break Label_0102;
                }
            }
            else if (this$shulkers.equals(other$shulkers)) {
                break Label_0102;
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
        final Object $gifts = this.getGifts();
        result = result * 59 + (($gifts == null) ? 43 : $gifts.hashCode());
        final Object $shulkers = this.getShulkers();
        result = result * 59 + (($shulkers == null) ? 43 : $shulkers.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(gifts=" + String.valueOf(this.getGifts()) + ", shulkers=" + String.valueOf(this.getShulkers()) + ", messages=" + String.valueOf(this.getMessages());
    }
}

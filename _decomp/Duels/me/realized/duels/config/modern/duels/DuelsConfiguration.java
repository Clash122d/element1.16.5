// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class DuelsConfiguration
{
    private DuelsMenuConfiguration menu;
    private DuelsMessagesConfiguration messages;
    
    @Generated
    public DuelsConfiguration() {
        this.menu = new DuelsMenuConfiguration();
        this.messages = new DuelsMessagesConfiguration();
    }
    
    @Generated
    public DuelsMenuConfiguration getMenu() {
        return this.menu;
    }
    
    @Generated
    public DuelsMessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setMenu(final DuelsMenuConfiguration menu) {
        this.menu = menu;
    }
    
    @Generated
    public void setMessages(final DuelsMessagesConfiguration messages) {
        this.messages = messages;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DuelsConfiguration)) {
            return false;
        }
        final DuelsConfiguration other = (DuelsConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0065: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0065;
                }
            }
            else if (this$menu.equals(other$menu)) {
                break Label_0065;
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
        return other instanceof DuelsConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DuelsConfiguration(menu=" + String.valueOf(this.getMenu()) + ", messages=" + String.valueOf(this.getMessages());
    }
}

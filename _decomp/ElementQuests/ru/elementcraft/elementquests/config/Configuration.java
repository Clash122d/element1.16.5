// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private QuestsConfiguration quests;
    private MenuConfiguration menu;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.quests = new QuestsConfiguration();
        this.menu = new MenuConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public QuestsConfiguration getQuests() {
        return this.quests;
    }
    
    @Generated
    public MenuConfiguration getMenu() {
        return this.menu;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setQuests(final QuestsConfiguration quests) {
        this.quests = quests;
    }
    
    @Generated
    public void setMenu(final MenuConfiguration menu) {
        this.menu = menu;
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
        final Object this$quests = this.getQuests();
        final Object other$quests = other.getQuests();
        Label_0065: {
            if (this$quests == null) {
                if (other$quests == null) {
                    break Label_0065;
                }
            }
            else if (this$quests.equals(other$quests)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0102: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0102;
                }
            }
            else if (this$menu.equals(other$menu)) {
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
        final Object $quests = this.getQuests();
        result = result * 59 + (($quests == null) ? 43 : $quests.hashCode());
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(quests=" + String.valueOf(this.getQuests()) + ", menu=" + String.valueOf(this.getMenu()) + ", messages=" + String.valueOf(this.getMessages());
    }
}

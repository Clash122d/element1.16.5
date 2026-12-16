// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.config;

import lombok.Generated;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private long maxTime;
    private long newbieMaxTime;
    private int rewardUnlockedMessageCooldown;
    private MariaDBConfiguration mariadb;
    private MenuConfiguration menu;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.maxTime = 60000L;
        this.newbieMaxTime = 120000L;
        this.rewardUnlockedMessageCooldown = 2;
        this.mariadb = new MariaDBConfiguration();
        this.menu = new MenuConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public long getMaxTime() {
        return this.maxTime;
    }
    
    @Generated
    public long getNewbieMaxTime() {
        return this.newbieMaxTime;
    }
    
    @Generated
    public int getRewardUnlockedMessageCooldown() {
        return this.rewardUnlockedMessageCooldown;
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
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
    public void setMaxTime(final long maxTime) {
        this.maxTime = maxTime;
    }
    
    @Generated
    public void setNewbieMaxTime(final long newbieMaxTime) {
        this.newbieMaxTime = newbieMaxTime;
    }
    
    @Generated
    public void setRewardUnlockedMessageCooldown(final int rewardUnlockedMessageCooldown) {
        this.rewardUnlockedMessageCooldown = rewardUnlockedMessageCooldown;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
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
        if (this.getMaxTime() != other.getMaxTime()) {
            return false;
        }
        if (this.getNewbieMaxTime() != other.getNewbieMaxTime()) {
            return false;
        }
        if (this.getRewardUnlockedMessageCooldown() != other.getRewardUnlockedMessageCooldown()) {
            return false;
        }
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0106: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0106;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0106;
            }
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0143: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0143;
                }
            }
            else if (this$menu.equals(other$menu)) {
                break Label_0143;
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
        final long $maxTime = this.getMaxTime();
        result = result * 59 + (int)($maxTime >>> 32 ^ $maxTime);
        final long $newbieMaxTime = this.getNewbieMaxTime();
        result = result * 59 + (int)($newbieMaxTime >>> 32 ^ $newbieMaxTime);
        result = result * 59 + this.getRewardUnlockedMessageCooldown();
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(maxTime=" + this.getMaxTime() + ", newbieMaxTime=" + this.getNewbieMaxTime() + ", rewardUnlockedMessageCooldown=" + this.getRewardUnlockedMessageCooldown() + ", mariadb=" + String.valueOf(this.getMariadb()) + ", menu=" + String.valueOf(this.getMenu()) + ", messages=" + String.valueOf(this.getMessages());
    }
}

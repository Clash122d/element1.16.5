// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private MenuConfiguration menu;
    private DonateConfiguration donate;
    private MessagesConfiguration messages;
    private int requirePlayTimeMinutes;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.menu = new MenuConfiguration();
        this.donate = new DonateConfiguration();
        this.messages = new MessagesConfiguration();
        this.requirePlayTimeMinutes = 180;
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
    public DonateConfiguration getDonate() {
        return this.donate;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public int getRequirePlayTimeMinutes() {
        return this.requirePlayTimeMinutes;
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
    public void setDonate(final DonateConfiguration donate) {
        this.donate = donate;
    }
    
    @Generated
    public void setMessages(final MessagesConfiguration messages) {
        this.messages = messages;
    }
    
    @Generated
    public void setRequirePlayTimeMinutes(final int requirePlayTimeMinutes) {
        this.requirePlayTimeMinutes = requirePlayTimeMinutes;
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
        if (this.getRequirePlayTimeMinutes() != other.getRequirePlayTimeMinutes()) {
            return false;
        }
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0078: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0078;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        Label_0115: {
            if (this$menu == null) {
                if (other$menu == null) {
                    break Label_0115;
                }
            }
            else if (this$menu.equals(other$menu)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$donate = this.getDonate();
        final Object other$donate = other.getDonate();
        Label_0152: {
            if (this$donate == null) {
                if (other$donate == null) {
                    break Label_0152;
                }
            }
            else if (this$donate.equals(other$donate)) {
                break Label_0152;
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
        result = result * 59 + this.getRequirePlayTimeMinutes();
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $donate = this.getDonate();
        result = result * 59 + (($donate == null) ? 43 : $donate.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", menu=" + String.valueOf(this.getMenu()) + ", donate=" + String.valueOf(this.getDonate()) + ", messages=" + String.valueOf(this.getMessages()) + ", requirePlayTimeMinutes=" + this.getRequirePlayTimeMinutes();
    }
}

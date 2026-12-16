// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.config;

import lombok.Generated;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private PromosConfiguration promo;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.promo = new PromosConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public PromosConfiguration getPromo() {
        return this.promo;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
    }
    
    @Generated
    public void setPromo(final PromosConfiguration promo) {
        this.promo = promo;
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
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0065: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0065;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$promo = this.getPromo();
        final Object other$promo = other.getPromo();
        Label_0102: {
            if (this$promo == null) {
                if (other$promo == null) {
                    break Label_0102;
                }
            }
            else if (this$promo.equals(other$promo)) {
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
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $promo = this.getPromo();
        result = result * 59 + (($promo == null) ? 43 : $promo.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", promo=" + String.valueOf(this.getPromo()) + ", messages=" + String.valueOf(this.getMessages());
    }
}

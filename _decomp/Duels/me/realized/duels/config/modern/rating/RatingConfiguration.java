// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.rating;

import lombok.Generated;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class RatingConfiguration
{
    private MariaDBConfiguration mariadb;
    private RatingMenuConfiguration menu;
    private String noMatchesExists;
    
    @Generated
    public RatingConfiguration() {
        this.mariadb = new MariaDBConfiguration();
        this.menu = new RatingMenuConfiguration();
        this.noMatchesExists = "\u0412\u044b \u043d\u0435 \u043e\u0442\u044b\u0433\u0440\u0430\u043b\u0438 \u043d\u0438 \u043e\u0434\u043d\u0443 \u0414\u0443\u044d\u043b\u044c";
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public RatingMenuConfiguration getMenu() {
        return this.menu;
    }
    
    @Generated
    public String getNoMatchesExists() {
        return this.noMatchesExists;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
    }
    
    @Generated
    public void setMenu(final RatingMenuConfiguration menu) {
        this.menu = menu;
    }
    
    @Generated
    public void setNoMatchesExists(final String noMatchesExists) {
        this.noMatchesExists = noMatchesExists;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RatingConfiguration)) {
            return false;
        }
        final RatingConfiguration other = (RatingConfiguration)o;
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
        final Object this$noMatchesExists = this.getNoMatchesExists();
        final Object other$noMatchesExists = other.getNoMatchesExists();
        if (this$noMatchesExists == null) {
            if (other$noMatchesExists == null) {
                return true;
            }
        }
        else if (this$noMatchesExists.equals(other$noMatchesExists)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof RatingConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        final Object $noMatchesExists = this.getNoMatchesExists();
        result = result * 59 + (($noMatchesExists == null) ? 43 : $noMatchesExists.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "RatingConfiguration(mariadb=" + String.valueOf(this.getMariadb()) + ", menu=" + String.valueOf(this.getMenu()) + ", noMatchesExists=" + this.getNoMatchesExists();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import org.bukkit.OfflinePlayer;
import net.milkbowl.vault.economy.Economy;

public class VaultEconomy
{
    private final Economy economy;
    
    public VaultEconomy(final Economy economy) {
        this.economy = economy;
    }
    
    public void deposit(final OfflinePlayer player, final double value) {
        this.economy.depositPlayer(player, value);
    }
    
    @Generated
    public Economy getEconomy() {
        return this.economy;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof VaultEconomy)) {
            return false;
        }
        final VaultEconomy other = (VaultEconomy)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$economy = this.getEconomy();
        final Object other$economy = other.getEconomy();
        if (this$economy == null) {
            if (other$economy == null) {
                return true;
            }
        }
        else if (this$economy.equals(other$economy)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof VaultEconomy;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $economy = this.getEconomy();
        result = result * 59 + (($economy == null) ? 43 : $economy.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "VaultEconomy(economy=" + String.valueOf(this.getEconomy());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.OfflinePlayer;
import java.util.UUID;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface EconomyHook extends PluginHook
{
    boolean canPay(final MyPetPlayer p0, final double p1);
    
    boolean canPay(final UUID p0, final double p1);
    
    boolean canPay(final OfflinePlayer p0, final double p1);
    
    boolean transfer(final MyPetPlayer p0, final MyPetPlayer p1, final double p2);
    
    boolean transfer(final UUID p0, final UUID p1, final double p2);
    
    boolean transfer(final OfflinePlayer p0, final OfflinePlayer p1, final double p2);
    
    boolean pay(final MyPetPlayer p0, final double p1);
    
    boolean pay(final UUID p0, final double p1);
    
    boolean pay(final OfflinePlayer p0, final double p1);
    
    double getBalance(final OfflinePlayer p0);
    
    String currencyNameSingular();
    
    String format(final double p0);
    
    boolean checkEconomy();
}

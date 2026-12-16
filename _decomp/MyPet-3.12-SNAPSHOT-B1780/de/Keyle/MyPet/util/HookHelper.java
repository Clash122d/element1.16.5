// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util;

import de.Keyle.MyPet.api.util.hooks.types.EconomyHook;
import de.Keyle.MyPet.api.util.hooks.types.VanishedHook;
import org.bukkit.metadata.MetadataValue;
import de.Keyle.MyPet.api.util.hooks.types.PartyHook;
import de.Keyle.MyPet.api.util.hooks.types.FlyHook;
import org.bukkit.Location;
import de.Keyle.MyPet.api.util.hooks.types.AllowedHook;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import org.bukkit.GameMode;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.entity.Player;

public class HookHelper extends de.Keyle.MyPet.api.util.hooks.HookHelper
{
    @Override
    public boolean canHurt(final Player attacker, final Player defender, final boolean viceversa) {
        return attacker != null && defender != null && this.canHurt(attacker, defender) && (!viceversa || this.canHurt(defender, attacker));
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        if (Configuration.Misc.DISABLE_PET_VS_PLAYER) {
            return false;
        }
        if (attacker == null || defender == null || attacker == defender) {
            return false;
        }
        if (!attacker.getWorld().getPVP()) {
            return false;
        }
        if (MyPetApi.getCompatUtil().isCompatible("1.10") && defender.isInvulnerable()) {
            return false;
        }
        if (defender.getGameMode() == GameMode.CREATIVE) {
            return false;
        }
        final List<PlayerVersusPlayerHook> pvpHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends PlayerVersusPlayerHook>)PlayerVersusPlayerHook.class);
        for (final PlayerVersusPlayerHook hook : pvpHooks) {
            if (!hook.canHurt(attacker, defender)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        if (defender instanceof Player) {
            return this.canHurt(attacker, (Player)defender);
        }
        if (MyPetApi.getCompatUtil().isCompatible("1.10") && defender.isInvulnerable()) {
            return false;
        }
        if (attacker != null && defender != null && attacker != defender) {
            final List<PlayerVersusEntityHook> pveHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends PlayerVersusEntityHook>)PlayerVersusEntityHook.class);
            for (final PlayerVersusEntityHook hook : pveHooks) {
                if (!hook.canHurt(attacker, defender)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isPetAllowed(final MyPetPlayer player) {
        final List<AllowedHook> allowedHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends AllowedHook>)AllowedHook.class);
        for (final AllowedHook hook : allowedHooks) {
            if (!hook.isPetAllowed(player)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean canMyPetFlyAt(final Location location) {
        final List<FlyHook> flyHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends FlyHook>)FlyHook.class);
        for (final FlyHook hook : flyHooks) {
            if (!hook.canFly(location)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isInParty(final Player player) {
        final List<PartyHook> partyHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends PartyHook>)PartyHook.class);
        for (final PartyHook hook : partyHooks) {
            if (!hook.isInParty(player)) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public List<Player> getPartyMembers(final Player player) {
        final List<PartyHook> partyHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends PartyHook>)PartyHook.class);
        for (final PartyHook hook : partyHooks) {
            final List<Player> members = hook.getPartyMembers(player);
            if (members != null) {
                return members;
            }
        }
        return null;
    }
    
    @Override
    public boolean isVanished(final Player player) {
        for (final MetadataValue meta : player.getMetadata("vanished")) {
            if (meta.asBoolean()) {
                return true;
            }
        }
        final List<VanishedHook> vanishedHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends VanishedHook>)VanishedHook.class);
        for (final VanishedHook hook : vanishedHooks) {
            if (hook.isVanished(player)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public EconomyHook getEconomy() {
        final List<EconomyHook> economyHooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends EconomyHook>)EconomyHook.class);
        return economyHooks.stream().findFirst().orElse(null);
    }
    
    @Override
    public boolean isEconomyEnabled() {
        final EconomyHook economyHook = this.getEconomy();
        return economyHook != null && economyHook.checkEconomy();
    }
}

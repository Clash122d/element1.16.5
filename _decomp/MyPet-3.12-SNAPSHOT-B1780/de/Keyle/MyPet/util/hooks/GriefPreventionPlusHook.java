// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import net.kaikk.mc.gpp.ClaimPermission;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import net.kaikk.mc.gpp.Claim;
import net.kaikk.mc.gpp.PlayerData;
import java.util.UUID;
import net.kaikk.mc.gpp.DataStore;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import net.kaikk.mc.gpp.GriefPreventionPlus;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MountInsideHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("GriefPreventionPlus")
public class GriefPreventionPlusHook implements PlayerVersusEntityHook, PlayerVersusPlayerHook, MountInsideHook
{
    protected GriefPreventionPlus griefPrevention;
    
    @Override
    public boolean onEnable() {
        this.griefPrevention = GriefPreventionPlus.getInstance();
        return this.griefPrevention != null;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (!this.griefPrevention.claimsEnabledForWorld(defender.getWorld())) {
                return true;
            }
            final DataStore dataStore = this.griefPrevention.getDataStore();
            if (!(defender instanceof Monster) && this.griefPrevention.config.claims_protectCreatures) {
                if (defender instanceof Tameable && !this.griefPrevention.config.pvp_enabledWorlds.contains(defender.getWorld().getUID())) {
                    final Tameable tameable = (Tameable)defender;
                    if (tameable.isTamed() && tameable.getOwner() != null) {
                        final UUID ownerID = tameable.getOwner().getUniqueId();
                        if (attacker.getUniqueId().equals(ownerID)) {
                            return false;
                        }
                        final PlayerData attackerData = dataStore.getPlayerData(attacker.getUniqueId());
                        if (attackerData.ignoreClaims) {
                            return true;
                        }
                    }
                }
                final PlayerData playerData = dataStore.getPlayerData(attacker.getUniqueId());
                final Claim claim = dataStore.getClaimAt(defender.getLocation(), false, playerData.lastClaim);
                if (claim != null && claim.canOpenContainers(attacker) != null) {
                    return false;
                }
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            if (attacker.hasPermission("griefprevention.nopvpimmunity")) {
                return true;
            }
            if (attacker != defender) {
                final DataStore dataStore = this.griefPrevention.getDataStore();
                final PlayerData defenderData = dataStore.getPlayerData(defender.getUniqueId());
                final PlayerData attackerData = dataStore.getPlayerData(attacker.getUniqueId());
                if (this.griefPrevention.config.pvp_protectFreshSpawns && (defenderData.pvpImmune || attackerData.pvpImmune)) {
                    return false;
                }
                if (this.griefPrevention.config.pvp_noCombatInPlayerLandClaims || this.griefPrevention.config.pvp_noCombatInAdminLandClaims) {
                    final Claim attackerClaim = dataStore.getClaimAt(attacker.getLocation(), false, attackerData.lastClaim);
                    if (attackerClaim != null) {
                        if (attackerClaim.isAdminClaim() && attackerClaim.getParent() == null && this.griefPrevention.config.pvp_noCombatInAdminLandClaims) {
                            return false;
                        }
                        if (attackerClaim.isAdminClaim() && attackerClaim.getParent() != null && this.griefPrevention.config.pvp_noCombatInAdminSubdivisions) {
                            return false;
                        }
                        if (!attackerClaim.isAdminClaim() && this.griefPrevention.config.pvp_noCombatInPlayerLandClaims) {
                            return false;
                        }
                    }
                    final Claim defenderClaim = dataStore.getClaimAt(defender.getLocation(), false, defenderData.lastClaim);
                    if (defenderClaim != null) {
                        if (defenderClaim.isAdminClaim() && defenderClaim.getParent() == null && this.griefPrevention.config.pvp_noCombatInAdminLandClaims) {
                            return false;
                        }
                        if (defenderClaim.isAdminClaim() && defenderClaim.getParent() != null && this.griefPrevention.config.pvp_noCombatInAdminSubdivisions) {
                            return false;
                        }
                        if (!defenderClaim.isAdminClaim() && this.griefPrevention.config.pvp_noCombatInPlayerLandClaims) {
                            return false;
                        }
                    }
                }
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean playerCanMount(final MyPetPlayer player, final Entity pet) {
        final DataStore dataStore = this.griefPrevention.getDataStore();
        final UUID playerUUID = player.getMojangUUID();
        final Claim claim = dataStore.getClaimAt(pet.getLocation(), true, dataStore.getPlayerData(playerUUID).lastClaim);
        return claim == null || claim.hasExplicitPermission(player.getPlayer(), ClaimPermission.ACCESS);
    }
}

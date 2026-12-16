// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import me.ryanhamshire.GriefPrevention.ClaimPermission;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import me.ryanhamshire.GriefPrevention.DataStore;
import me.ryanhamshire.GriefPrevention.Claim;
import me.ryanhamshire.GriefPrevention.PlayerData;
import java.util.UUID;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import me.ryanhamshire.GriefPrevention.GriefPrevention;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.MountInsideHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("GriefPrevention")
public class GriefPreventionHook implements PlayerVersusEntityHook, PlayerVersusPlayerHook, MountInsideHook
{
    protected GriefPrevention griefPrevention;
    
    @Override
    public boolean onEnable() {
        this.griefPrevention = GriefPrevention.instance;
        return this.griefPrevention != null;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (!this.griefPrevention.claimsEnabledForWorld(defender.getWorld())) {
                return true;
            }
            if (!(defender instanceof Monster) && this.griefPrevention.config_claims_protectCreatures) {
                if (defender instanceof Tameable) {
                    final Tameable tameable = (Tameable)defender;
                    if (tameable.isTamed() && tameable.getOwner() != null) {
                        final UUID ownerID = tameable.getOwner().getUniqueId();
                        if (attacker.getUniqueId().equals(ownerID)) {
                            return false;
                        }
                        final PlayerData attackerData = this.griefPrevention.dataStore.getPlayerData(attacker.getUniqueId());
                        if (attackerData.ignoreClaims) {
                            return true;
                        }
                        if (!GriefPrevention.instance.pvpRulesApply(defender.getLocation().getWorld()) || (GriefPrevention.instance.config_pvp_protectPets && defender.getType() != EntityType.WOLF)) {
                            return false;
                        }
                        if (attackerData.pvpImmune) {
                            return false;
                        }
                    }
                }
                final PlayerData playerData = this.griefPrevention.dataStore.getPlayerData(attacker.getUniqueId());
                final Claim claim = this.griefPrevention.dataStore.getClaimAt(defender.getLocation(), false, playerData.lastClaim);
                if (claim != null && (!defender.getWorld().getPVP() || defender.getType() != EntityType.WOLF) && claim.allowContainers(attacker) != null) {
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
            if (this.griefPrevention.pvpRulesApply(attacker.getWorld()) && attacker != defender) {
                final DataStore dataStore = this.griefPrevention.dataStore;
                final PlayerData defenderData = dataStore.getPlayerData(defender.getUniqueId());
                final PlayerData attackerData = dataStore.getPlayerData(attacker.getUniqueId());
                if (this.griefPrevention.config_pvp_protectFreshSpawns && (defenderData.pvpImmune || attackerData.pvpImmune)) {
                    return false;
                }
                if (this.griefPrevention.config_pvp_noCombatInPlayerLandClaims || this.griefPrevention.config_pvp_noCombatInAdminLandClaims) {
                    final Claim attackerClaim = dataStore.getClaimAt(attacker.getLocation(), false, attackerData.lastClaim);
                    if (!attackerData.ignoreClaims) {
                        if (attackerClaim != null && !attackerData.inPvpCombat()) {
                            if (attackerClaim.isAdminClaim() && attackerClaim.parent == null && this.griefPrevention.config_pvp_noCombatInAdminLandClaims) {
                                return false;
                            }
                            if (attackerClaim.isAdminClaim() && attackerClaim.parent != null && this.griefPrevention.config_pvp_noCombatInAdminSubdivisions) {
                                return false;
                            }
                            if (!attackerClaim.isAdminClaim() && this.griefPrevention.config_pvp_noCombatInPlayerLandClaims) {
                                return false;
                            }
                        }
                        final Claim defenderClaim = dataStore.getClaimAt(defender.getLocation(), false, defenderData.lastClaim);
                        if (defenderClaim != null && !defenderData.inPvpCombat()) {
                            if (defenderClaim.isAdminClaim() && defenderClaim.parent == null && this.griefPrevention.config_pvp_noCombatInAdminLandClaims) {
                                return false;
                            }
                            if (defenderClaim.isAdminClaim() && defenderClaim.parent != null && this.griefPrevention.config_pvp_noCombatInAdminSubdivisions) {
                                return false;
                            }
                            if (!defenderClaim.isAdminClaim() && this.griefPrevention.config_pvp_noCombatInPlayerLandClaims) {
                                return false;
                            }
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
        final DataStore dataStore = this.griefPrevention.dataStore;
        final UUID playerUUID = player.getMojangUUID();
        final Claim claim = dataStore.getClaimAt(pet.getLocation(), true, dataStore.getPlayerData(playerUUID).lastClaim);
        return claim == null || claim.hasExplicitPermission(playerUUID, ClaimPermission.Access);
    }
}

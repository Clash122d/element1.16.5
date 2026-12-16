// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.listeners;

import com.froobworld.saml.data.NerfedEntityData;
import com.froobworld.saml.data.FrozenEntityData;
import org.bukkit.event.entity.EntityDeathEvent;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.froobworld.saml.events.SamlMobUnfreezeEvent;
import com.froobworld.saml.data.UnfreezeReason;
import java.util.function.Predicate;
import com.froobworld.saml.utils.EntityNerfer;
import com.froobworld.saml.utils.EntityFreezer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import com.froobworld.saml.Saml;
import org.bukkit.event.Listener;

public class EventListener implements Listener
{
    private Saml saml;
    
    public EventListener(final Saml saml) {
        this.saml = saml;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        if (event.getRightClicked() instanceof LivingEntity) {
            Label_0074: {
                if (this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged")) {
                    if (EntityFreezer.isSamlFrozen(this.saml, (LivingEntity)event.getRightClicked())) {
                        break Label_0074;
                    }
                }
                else if (EntityFreezer.isFrozen((LivingEntity)event.getRightClicked())) {
                    break Label_0074;
                }
                if (!EntityNerfer.isNerfed((LivingEntity)event.getRightClicked())) {
                    return;
                }
            }
            if (this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)event.getRightClicked()::hasMetadata)) {
                return;
            }
            boolean unfreezeOnInteract;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("unfreeze-on-interact." + event.getRightClicked().getType().name())) {
                unfreezeOnInteract = this.saml.getAdvancedConfig().getBoolean("unfreeze-on-interact." + event.getRightClicked().getType().name());
            }
            else {
                unfreezeOnInteract = this.saml.getSamlConfig().getBoolean("unfreeze-on-interact");
            }
            double unfreezeOnInteractTpsThreshold;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("unfreeze-on-interact-tps-threshold." + event.getRightClicked().getType().name())) {
                unfreezeOnInteractTpsThreshold = this.saml.getAdvancedConfig().getDouble("unfreeze-on-interact-tps-threshold." + event.getRightClicked().getType().name());
            }
            else {
                unfreezeOnInteractTpsThreshold = this.saml.getSamlConfig().getDouble("unfreeze-on-interact-tps-threshold");
            }
            if (unfreezeOnInteract && this.saml.getTpsSupplier().getTps() > unfreezeOnInteractTpsThreshold) {
                EntityFreezer.unfreezeEntity(this.saml, (LivingEntity)event.getRightClicked());
                EntityNerfer.unnerf(this.saml, (LivingEntity)event.getRightClicked());
                final SamlMobUnfreezeEvent mobUnfreezeEvent = new SamlMobUnfreezeEvent((LivingEntity)event.getRightClicked(), UnfreezeReason.INTERACTION);
                Bukkit.getPluginManager().callEvent((Event)mobUnfreezeEvent);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        if (event.getEntity() instanceof LivingEntity && (EntityFreezer.isFrozen((LivingEntity)event.getEntity()) || EntityNerfer.isNerfed((LivingEntity)event.getEntity()))) {
            if (this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)event.getEntity()::hasMetadata)) {
                return;
            }
            boolean unfreezeOnDamage;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("unfreeze-on-damage." + event.getEntity().getType().name())) {
                unfreezeOnDamage = this.saml.getAdvancedConfig().getBoolean("unfreeze-on-damage." + event.getEntity().getType().name());
            }
            else {
                unfreezeOnDamage = this.saml.getSamlConfig().getBoolean("unfreeze-on-damage");
            }
            double unfreezeOnDamageTpsThreshold;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("unfreeze-on-damage-tps-threshold." + event.getEntity().getType().name())) {
                unfreezeOnDamageTpsThreshold = this.saml.getAdvancedConfig().getDouble("unfreeze-on-damage-tps-threshold." + event.getEntity().getType().name());
            }
            else {
                unfreezeOnDamageTpsThreshold = this.saml.getSamlConfig().getDouble("unfreeze-on-damage-tps-threshold");
            }
            if (unfreezeOnDamage && this.saml.getTpsSupplier().getTps() > unfreezeOnDamageTpsThreshold) {
                if (!this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged") || EntityFreezer.isSamlFrozen(this.saml, (LivingEntity)event.getEntity())) {
                    EntityFreezer.unfreezeEntity(this.saml, (LivingEntity)event.getEntity());
                }
                EntityNerfer.unnerf(this.saml, (LivingEntity)event.getEntity());
                final SamlMobUnfreezeEvent mobUnfreezeEvent = new SamlMobUnfreezeEvent((LivingEntity)event.getEntity(), UnfreezeReason.DAMAGE);
                Bukkit.getPluginManager().callEvent((Event)mobUnfreezeEvent);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityTargetLivingEntityEvent(final EntityTargetLivingEntityEvent event) {
        if (event.getTarget() == null || event.getTarget() instanceof Player) {
            return;
        }
        if (this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)event.getTarget()::hasMetadata)) {
            return;
        }
        boolean preventTargetingFrozen;
        if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("prevent-targeting-frozen." + event.getTarget().getType().name())) {
            preventTargetingFrozen = this.saml.getAdvancedConfig().getBoolean("prevent-targeting-frozen." + event.getTarget().getType().name());
        }
        else {
            preventTargetingFrozen = this.saml.getSamlConfig().getBoolean("prevent-targeting-frozen");
        }
        if (preventTargetingFrozen && EntityFreezer.isFrozen(event.getTarget())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDamageByEntityEntity(final EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof LivingEntity) || event.getEntity() instanceof Player || event.getEntity() instanceof ArmorStand) {
            return;
        }
        if (this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)event.getEntity()::hasMetadata)) {
            return;
        }
        Entity damager = event.getDamager();
        if (event.getDamager() instanceof Projectile && ((Projectile)event.getDamager()).getShooter() instanceof Entity) {
            damager = (Entity)((Projectile)event.getDamager()).getShooter();
        }
        if (damager instanceof Player) {
            boolean preventPlayerDamagingFrozen;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("prevent-player-damaging-frozen." + event.getEntity().getType().name())) {
                preventPlayerDamagingFrozen = this.saml.getAdvancedConfig().getBoolean("prevent-player-damaging-frozen." + event.getEntity().getType().name());
            }
            else {
                preventPlayerDamagingFrozen = this.saml.getSamlConfig().getBoolean("prevent-player-damaging-frozen");
            }
            if (preventPlayerDamagingFrozen && EntityFreezer.isFrozen((LivingEntity)event.getEntity())) {
                event.setCancelled(true);
            }
        }
        else {
            boolean preventDamagingFrozen;
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config") && this.saml.getAdvancedConfig().keyExists("prevent-damaging-frozen." + event.getEntity().getType().name())) {
                preventDamagingFrozen = this.saml.getAdvancedConfig().getBoolean("prevent-damaging-frozen." + event.getEntity().getType().name());
            }
            else {
                preventDamagingFrozen = this.saml.getSamlConfig().getBoolean("prevent-damaging-frozen");
            }
            if (preventDamagingFrozen && EntityFreezer.isFrozen((LivingEntity)event.getEntity())) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onChunkUnload(final ChunkUnloadEvent event) {
        final boolean unfreezeOnUnload = this.saml.getSamlConfig().getBoolean("unfreeze-on-unload");
        final boolean onlyUnfreezeTagged = this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged");
        final List<String> ignoreMeta = this.saml.getSamlConfig().getStringList("ignore-metadata");
        final List<LivingEntity> mobsToUnfreeze = new ArrayList<LivingEntity>();
        for (final Entity entity : event.getChunk().getEntities()) {
            Label_0200: {
                if (entity instanceof LivingEntity) {
                    EntityNerfer.unnerf(this.saml, (LivingEntity)entity);
                    if (unfreezeOnUnload) {
                        if (onlyUnfreezeTagged) {
                            if (!EntityFreezer.isSamlFrozen(this.saml, (LivingEntity)entity)) {
                                break Label_0200;
                            }
                        }
                        else if (!EntityFreezer.isFrozen((LivingEntity)entity)) {
                            break Label_0200;
                        }
                        if (!ignoreMeta.stream().anyMatch((Predicate<? super Object>)entity::hasMetadata)) {
                            EntityFreezer.unfreezeEntity(this.saml, (LivingEntity)entity);
                            mobsToUnfreeze.add((LivingEntity)entity);
                        }
                    }
                }
            }
        }
        if (unfreezeOnUnload) {
            final SamlMobUnfreezeEvent mobUnfreezeEvent = new SamlMobUnfreezeEvent(mobsToUnfreeze, UnfreezeReason.CHUNK_UNLOAD);
            Bukkit.getPluginManager().callEvent((Event)mobUnfreezeEvent);
            if (this.saml.getFrozenChunkCache() != null) {
                this.saml.getFrozenChunkCache().removeChunk(event.getChunk());
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onEntityDeathEvent(final EntityDeathEvent event) {
        FrozenEntityData.stripOfFrozenEntityData(this.saml, event.getEntity());
        NerfedEntityData.stripOfNerfedEntityData(this.saml, event.getEntity());
    }
}

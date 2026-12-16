// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.listener;

import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import com.jedk1.jedcore.ability.avatar.SpiritBeam;
import com.jedk1.jedcore.ability.waterbending.WakeFishing;
import com.jedk1.jedcore.ability.waterbending.IceWall;
import com.jedk1.jedcore.ability.waterbending.FrostBreathAdm;
import com.jedk1.jedcore.ability.waterbending.FrostBreath;
import com.jedk1.jedcore.ability.firebending.LightningBurst;
import com.jedk1.jedcore.ability.firebending.FireShotsAdm;
import com.jedk1.jedcore.ability.firebending.FireComet;
import com.jedk1.jedcore.ability.firebending.FireBreath;
import com.jedk1.jedcore.ability.firebending.CombustionAdm;
import com.jedk1.jedcore.ability.earthbending.combo.Crevice;
import com.jedk1.jedcore.ability.earthbending.MagnetShield;
import com.jedk1.jedcore.ability.earthbending.LavaDisc;
import com.jedk1.jedcore.ability.earthbending.EarthPillar;
import com.jedk1.jedcore.ability.airbending.SonicBlast;
import com.jedk1.jedcore.ability.airbending.Meditate;
import com.jedk1.jedcore.ability.airbending.AirGlide;
import com.jedk1.jedcore.ability.airbending.AirBreath;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import com.jedk1.jedcore.ability.avatar.elementsphere.ElementSphere;
import com.projectkorra.projectkorra.ability.AvatarAbility;
import com.jedk1.jedcore.ability.chiblocking.DaggerThrow;
import com.projectkorra.projectkorra.ability.ChiAbility;
import com.jedk1.jedcore.ability.waterbending.combo.WaterFlow;
import com.jedk1.jedcore.ability.waterbending.combo.WaterGimbal;
import com.jedk1.jedcore.ability.waterbending.Drain;
import com.jedk1.jedcore.ability.waterbending.IceClaws;
import com.jedk1.jedcore.ability.waterbending.BloodPuppet;
import com.projectkorra.projectkorra.waterbending.SnowballStrike;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.jedk1.jedcore.ability.firebending.FireShots;
import com.jedk1.jedcore.ability.firebending.FirePunch;
import com.jedk1.jedcore.ability.firebending.FireBall;
import com.jedk1.jedcore.ability.firebending.Discharge;
import com.jedk1.jedcore.ability.firebending.Combustion;
import com.jedk1.jedcore.ability.earthbending.combo.MagmaBlast;
import com.jedk1.jedcore.ability.earthbending.SandBlast;
import com.jedk1.jedcore.ability.earthbending.MudSurge;
import com.jedk1.jedcore.ability.earthbending.MetalShred;
import com.jedk1.jedcore.ability.earthbending.MetalHook;
import com.jedk1.jedcore.ability.earthbending.MetalFragments;
import com.jedk1.jedcore.ability.earthbending.LavaThrow;
import com.jedk1.jedcore.ability.earthbending.LavaFlux;
import com.jedk1.jedcore.ability.earthbending.Fissure;
import com.jedk1.jedcore.ability.earthbending.EarthSurf;
import com.jedk1.jedcore.ability.earthbending.EarthShard;
import com.jedk1.jedcore.ability.earthbending.EarthLine;
import com.jedk1.jedcore.ability.earthbending.EarthKick;
import com.jedk1.jedcore.ability.earthbending.MetalArmor;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.jedk1.jedcore.ability.airbending.AirPunch;
import com.jedk1.jedcore.ability.airbending.AirBlade;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.jedk1.jedcore.ability.passive.WallRun;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Set;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.jedk1.jedcore.ability.firebending.FireSki;
import com.projectkorra.projectkorra.firebending.FireJet;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.waterbending.blood.Bloodbending;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.airbending.Suffocate;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.PlayerSwingEvent;
import com.jedk1.jedcore.JedCore;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.event.Listener;

public class AbilityListener implements Listener
{
    public static ConcurrentHashMap<UUID, Long> recent;
    JedCore plugin;
    
    public AbilityListener(final JedCore plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerSwingBypassCancel(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (Suffocate.isBreathbent((Entity)player) || bPlayer.isChiBlocked()) {
            return;
        }
        if (Bloodbending.isBloodbent((Entity)player) || VersionUtil.isStopped(player)) {
            return;
        }
        final CoreAbility coreAbil = bPlayer.getBoundAbility();
        if (coreAbil == null) {
            return;
        }
        if (!bPlayer.canBendIgnoreCooldowns(coreAbil)) {
            return;
        }
        if (coreAbil instanceof FireAbility && bPlayer.isElementToggled(Element.FIRE)) {
            if (!bPlayer.canCurrentlyBendWithWeapons()) {
                return;
            }
            if (coreAbil instanceof FireJet && FireSki.isPunchActivated(player.getWorld()) && player.isSneaking()) {
                final FireSki ski = new FireSki(player);
                if (ski.isStarted() && !bPlayer.isOnCooldown("FireJet")) {
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerSwing(final PlayerSwingEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (Suffocate.isBreathbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        if (Bloodbending.isBloodbent((Entity)player) || VersionUtil.isStopped(player)) {
            event.setCancelled(true);
            return;
        }
        if (bPlayer.isChiBlocked()) {
            event.setCancelled(true);
            return;
        }
        if (GeneralMethods.isInteractable(player.getTargetBlock((Set)null, 5))) {
            return;
        }
        if (bPlayer.isToggled()) {
            new WallRun(player);
        }
        String abil = bPlayer.getBoundAbilityName();
        final CoreAbility coreAbil = bPlayer.getBoundAbility();
        if (coreAbil == null && !MultiAbilityManager.hasMultiAbilityBound(player)) {
            return;
        }
        if (bPlayer.canBendIgnoreCooldowns(coreAbil)) {
            if (coreAbil instanceof AirAbility && bPlayer.isElementToggled(Element.AIR)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("airblade")) {
                    new AirBlade(player);
                }
                if (abil.equalsIgnoreCase("airpunch")) {
                    new AirPunch(player);
                }
            }
            if (coreAbil instanceof EarthAbility && bPlayer.isElementToggled(Element.EARTH)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("eartharmor")) {
                    new MetalArmor(player);
                }
                if (abil.equalsIgnoreCase("earthkick")) {
                    new EarthKick(player);
                }
                if (abil.equalsIgnoreCase("earthline")) {
                    EarthLine.shootLine(player);
                }
                if (abil.equalsIgnoreCase("earthshard")) {
                    EarthShard.throwShard(player);
                }
                if (abil.equalsIgnoreCase("earthsurf")) {
                    new EarthSurf(player);
                }
                if (abil.equalsIgnoreCase("fissure")) {
                    new Fissure(player);
                }
                if (abil.equalsIgnoreCase("lavaflux")) {
                    new LavaFlux(player);
                }
                if (abil.equalsIgnoreCase("lavathrow")) {
                    new LavaThrow(player);
                }
                if (abil.equalsIgnoreCase("metalfragments")) {
                    MetalFragments.shootFragment(player, true);
                }
                if (abil.equalsIgnoreCase("metalhook")) {
                    new MetalHook(player);
                }
                if (abil.equalsIgnoreCase("metalshred")) {
                    MetalShred.extend(player);
                }
                if (abil.equalsIgnoreCase("mudsurge")) {
                    MudSurge.mudSurge(player);
                }
                if (abil.equalsIgnoreCase("sandblast")) {
                    SandBlast.blastSand(player);
                }
                if (abil.equalsIgnoreCase("lavaflow")) {
                    MagmaBlast.performAction(player);
                }
            }
            if (coreAbil instanceof FireAbility && bPlayer.isElementToggled(Element.FIRE)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("combustion") || abil.equalsIgnoreCase("combustionadm")) {
                    Combustion.combust(player);
                }
                if (abil.equalsIgnoreCase("discharge")) {
                    new Discharge(player);
                }
                if (abil.equalsIgnoreCase("fireball")) {
                    new FireBall(player);
                }
                if (abil.equalsIgnoreCase("firepunch")) {
                    new FirePunch(player);
                }
                if (abil.equalsIgnoreCase("fireshots") || abil.equalsIgnoreCase("fireshotsadm")) {
                    FireShots.fireShot(player);
                }
            }
            if (coreAbil instanceof WaterAbility && bPlayer.isElementToggled(Element.WATER)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("snowballshootability")) {
                    new SnowballStrike(player);
                }
                if (abil.equalsIgnoreCase("bloodbending")) {
                    com.jedk1.jedcore.ability.waterbending.Bloodbending.launch(player);
                }
                if (abil.equalsIgnoreCase("bloodpuppet")) {
                    BloodPuppet.attack(player);
                }
                if (abil.equalsIgnoreCase("iceclaws")) {
                    IceClaws.throwClaws(player);
                }
                if (abil.equalsIgnoreCase("drain")) {
                    Drain.fireBlast(player);
                }
                if (abil.equalsIgnoreCase("octopusform")) {
                    WaterGimbal.prepareBlast(player);
                }
                if (abil.equalsIgnoreCase("watermanipulation")) {
                    WaterFlow.freeze(player);
                }
            }
            if (coreAbil instanceof ChiAbility && bPlayer.isElementToggled(Element.CHI)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("daggerthrow")) {
                    new DaggerThrow(player);
                }
            }
            if (coreAbil instanceof AvatarAbility && abil.equalsIgnoreCase("elementsphere")) {
                new ElementSphere(player);
            }
        }
        if (MultiAbilityManager.hasMultiAbilityBound(player)) {
            abil = MultiAbilityManager.getBoundMultiAbility(player);
            if (abil.equalsIgnoreCase("elementsphere")) {
                new ElementSphere(player);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerSneak(final PlayerToggleSneakEvent event) {
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final String abilName = bPlayer.getBoundAbilityName();
        if (Suffocate.isBreathbent((Entity)player) && (!abilName.equalsIgnoreCase("AirSwipe") || !abilName.equalsIgnoreCase("FireBlast") || !abilName.equalsIgnoreCase("EarthBlast") || !abilName.equalsIgnoreCase("WaterManipulation")) && !player.isSneaking()) {
            event.setCancelled(true);
        }
        if (VersionUtil.isStopped(player) || Bloodbending.isBloodbent((Entity)player)) {
            event.setCancelled(true);
            return;
        }
        final CoreAbility coreAbil = bPlayer.getBoundAbility();
        final String abil = bPlayer.getBoundAbilityName();
        if (coreAbil == null) {
            return;
        }
        if (bPlayer.isChiBlocked()) {
            event.setCancelled(true);
            return;
        }
        if (!player.isSneaking() && bPlayer.canBendIgnoreCooldowns(coreAbil)) {
            if (coreAbil instanceof AirAbility && bPlayer.isElementToggled(Element.AIR)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("airbreath")) {
                    new AirBreath(player);
                }
                if (abil.equalsIgnoreCase("airglide")) {
                    new AirGlide(player);
                }
                if (abil.equalsIgnoreCase("meditate")) {
                    new Meditate(player);
                }
                if (abil.equalsIgnoreCase("sonicblast")) {
                    new SonicBlast(player);
                }
            }
            if (coreAbil instanceof EarthAbility && bPlayer.isElementToggled(Element.EARTH)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("earthline")) {
                    new EarthLine(player);
                }
                if (abil.equalsIgnoreCase("earthpillar")) {
                    new EarthPillar(player);
                }
                if (abil.equalsIgnoreCase("earthshard")) {
                    new EarthShard(player);
                }
                if (abil.equalsIgnoreCase("fissure")) {
                    Fissure.performAction(player);
                }
                if (abil.equalsIgnoreCase("lavadisc")) {
                    new LavaDisc(player);
                }
                if (abil.equalsIgnoreCase("magnetshield")) {
                    new MagnetShield(player);
                }
                if (abil.equalsIgnoreCase("metalfragments")) {
                    new MetalFragments(player);
                }
                if (abil.equalsIgnoreCase("metalshred")) {
                    new MetalShred(player);
                }
                if (abil.equalsIgnoreCase("mudsurge")) {
                    new MudSurge(player);
                }
                if (abil.equalsIgnoreCase("sandblast")) {
                    new SandBlast(player);
                }
                if (abil.equalsIgnoreCase("shockwave")) {
                    Crevice.closeCrevice(player);
                }
            }
            if (coreAbil instanceof FireAbility && bPlayer.isElementToggled(Element.FIRE)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("combustion")) {
                    new Combustion(player);
                }
                if (abil.equalsIgnoreCase("combustionadm")) {
                    new CombustionAdm(player);
                }
                if (abil.equalsIgnoreCase("firebreath")) {
                    new FireBreath(player);
                }
                if (abil.equalsIgnoreCase("firecomet")) {
                    new FireComet(player);
                }
                if (abil.equalsIgnoreCase("firejet")) {
                    if (FireSki.isPunchActivated(player.getWorld())) {
                        final FireSki fs = (FireSki)CoreAbility.getAbility(player, (Class)FireSki.class);
                        if (fs != null) {
                            fs.remove();
                        }
                    }
                    else {
                        new FireSki(player);
                    }
                }
                if (abil.equalsIgnoreCase("fireshots")) {
                    new FireShots(player);
                }
                if (abil.equalsIgnoreCase("fireshotsadm")) {
                    new FireShotsAdm(player);
                }
                if (abil.equalsIgnoreCase("lightningburst")) {
                    new LightningBurst(player);
                }
            }
            if (coreAbil instanceof WaterAbility && bPlayer.isElementToggled(Element.WATER)) {
                if (!bPlayer.canCurrentlyBendWithWeapons()) {
                    return;
                }
                if (abil.equalsIgnoreCase("bloodbending")) {
                    new com.jedk1.jedcore.ability.waterbending.Bloodbending(player);
                }
                if (abil.equalsIgnoreCase("bloodpuppet")) {
                    new BloodPuppet(player);
                }
                if (abil.equalsIgnoreCase("frostbreath")) {
                    new FrostBreath(player);
                }
                if (abil.equalsIgnoreCase("frostbreathadm")) {
                    new FrostBreathAdm(player);
                }
                if (abil.equalsIgnoreCase("iceclaws")) {
                    new IceClaws(player);
                }
                if (abil.equalsIgnoreCase("icewall")) {
                    new IceWall(player);
                }
                if (abil.equalsIgnoreCase("drain")) {
                    new Drain(player);
                }
                if (abil.equalsIgnoreCase("wakefishing")) {
                    new WakeFishing(player);
                }
            }
            if (coreAbil instanceof AvatarAbility && abil.equalsIgnoreCase("spiritbeam")) {
                new SpiritBeam(player);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onTarget(final EntityTargetEvent e) {
        final Entity entity = e.getEntity();
        if (entity.hasMetadata("notarget")) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteraction(final PlayerInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            MetalFragments.shootFragment(event.getPlayer(), false);
        }
    }
    
    static {
        AbilityListener.recent = new ConcurrentHashMap<UUID, Long>();
    }
}

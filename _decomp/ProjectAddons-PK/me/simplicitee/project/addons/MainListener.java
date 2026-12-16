// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import java.util.Iterator;
import com.projectkorra.projectkorra.object.Preset;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.event.BendingReloadEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import me.simplicitee.project.addons.ability.fire.Electrify;
import me.simplicitee.project.addons.ability.sound.AcousticImpact;
import me.simplicitee.project.addons.ability.chi.Jab;
import me.simplicitee.project.addons.ability.chi.WeakeningJab;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.ChatColor;
import me.simplicitee.project.addons.ability.chi.Dodging;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.entity.LivingEntity;
import me.simplicitee.project.addons.ability.air.FlightPassive;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import me.simplicitee.project.addons.ability.sound.BurstBeam;
import me.simplicitee.project.addons.ability.earth.QuickSand;
import me.simplicitee.project.addons.ability.earth.EarthSense;
import me.simplicitee.project.addons.ability.sound.Deafen;
import me.simplicitee.project.addons.ability.sound.VocalMimicry;
import me.simplicitee.project.addons.ability.earth.Dig;
import me.simplicitee.project.addons.ability.air.Zephyr;
import me.simplicitee.project.addons.ability.water.RazorLeaf;
import me.simplicitee.project.addons.ability.earth.QuickWeld;
import me.simplicitee.project.addons.ability.fire.Explode;
import me.simplicitee.project.addons.ability.avatar.EnergyBeam;
import me.simplicitee.project.addons.ability.earth.EarthKick;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import me.simplicitee.project.addons.ability.avatar.AbilityControl;
import com.projectkorra.projectkorra.GeneralMethods;
import me.simplicitee.project.addons.ability.sound.SoundBlock;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import me.simplicitee.project.addons.ability.water.ExplosiveGrowthAdm;
import me.simplicitee.project.addons.ability.water.RapidGrowth;
import me.simplicitee.project.addons.ability.water.Ravager;
import me.simplicitee.project.addons.ability.earth.GoldDigger;
import me.simplicitee.project.addons.ability.earth.Miner;
import me.simplicitee.project.addons.ability.water.Lumberjack;
import me.simplicitee.project.addons.ability.sound.SoundTherapy;
import me.simplicitee.project.addons.ability.sound.Dissonance;
import me.simplicitee.project.addons.ability.sound.SonicVortex;
import me.simplicitee.project.addons.ability.sound.NoiseBlast;
import me.simplicitee.project.addons.ability.sound.DissonanceTrap;
import me.simplicitee.project.addons.ability.sound.SoundTrap;
import me.simplicitee.project.addons.ability.sound.DiaphragmRoar;
import me.simplicitee.project.addons.ability.sound.HypersonicBeam;
import me.simplicitee.project.addons.ability.water.AquaFit;
import me.simplicitee.project.addons.ability.fire.FireSpear;
import me.simplicitee.project.addons.ability.air.AirSaws;
import me.simplicitee.project.addons.ability.water.IceSpit;
import me.simplicitee.project.addons.ability.water.MistShards;
import me.simplicitee.project.addons.ability.fire.ChargeBolt;
import me.simplicitee.project.addons.ability.sound.SonicWave;
import me.simplicitee.project.addons.ability.earth.Bulwark;
import me.simplicitee.project.addons.ability.fire.CombustBeam;
import me.simplicitee.project.addons.ability.fire.ArcSpark;
import me.simplicitee.project.addons.ability.earth.Crumble;
import me.simplicitee.project.addons.ability.earth.Accretion;
import me.simplicitee.project.addons.ability.air.GaleGustAdm;
import me.simplicitee.project.addons.ability.air.GaleGust;
import me.simplicitee.project.addons.ability.earth.LavaSurge;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ability.chi.NinjaStance;
import me.simplicitee.project.addons.ability.earth.ShrapnelShot;
import me.simplicitee.project.addons.ability.earth.ShrapnelBlast;
import me.simplicitee.project.addons.ability.earth.MagmaSlap;
import me.simplicitee.project.addons.ability.fire.FireDisc;
import com.projectkorra.projectkorra.Element;
import me.simplicitee.project.addons.ability.water.BloodGrip;
import me.simplicitee.project.addons.ability.water.PlantArmor;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class MainListener implements Listener
{
    private final ProjectAddons plugin;
    private final Map<Player, Map<Integer, String>> swapped;
    
    public MainListener(final ProjectAddons plugin) {
        this.swapped = new HashMap<Player, Map<Integer, String>>();
        this.plugin = plugin;
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onLeftClick(final PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        if (event.getAction() != Action.LEFT_CLICK_BLOCK && event.getAction() != Action.LEFT_CLICK_AIR) {
            return;
        }
        if (event.getAction() == Action.LEFT_CLICK_BLOCK && event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final CoreAbility ability = bPlayer.getBoundAbility();
        if (ability == null) {
            if (MultiAbilityManager.hasMultiAbilityBound(player)) {
                final String abil = MultiAbilityManager.getBoundMultiAbility(player);
                if (abil.equalsIgnoreCase("PlantArmor")) {
                    ComboManager.addComboAbility(player, ClickType.LEFT_CLICK);
                    new PlantArmor(player, ClickType.LEFT_CLICK);
                }
                else if (abil.equalsIgnoreCase("BloodGrip")) {
                    ComboManager.addComboAbility(player, ClickType.LEFT_CLICK);
                    new BloodGrip(player, false);
                }
            }
            return;
        }
        final Element e = (ability.getElement() instanceof Element.SubElement) ? ((Element.SubElement)ability.getElement()).getParentElement(player) : ability.getElement();
        if (e != Element.AVATAR && !bPlayer.hasElement(ability.getElement())) {
            return;
        }
        if (this.canBend(player, "FireDisc")) {
            new FireDisc(player);
        }
        else if (this.canBend(player, "MagmaSlap")) {
            new MagmaSlap(player);
        }
        else if (this.canBend(player, "Shrapnel")) {
            if (player.isSneaking()) {
                new ShrapnelBlast(player);
            }
            else {
                new ShrapnelShot(player);
            }
        }
        else if (this.canBend(player, "NinjaStance")) {
            new NinjaStance(player);
        }
        else if (this.canBend(player, "AcrobatStance") || this.canBend(player, "WarriorStance")) {
            final NinjaStance ninjaStance = (NinjaStance)CoreAbility.getAbility(player, (Class)NinjaStance.class);
            if (ninjaStance != null) {
                ninjaStance.remove();
            }
        }
        else if (this.canBend(player, "LavaSurge")) {
            final LavaSurge lavaSurge = (LavaSurge)CoreAbility.getAbility(player, (Class)LavaSurge.class);
            if (lavaSurge != null) {
                lavaSurge.shoot();
            }
        }
        else if (this.canBend(player, "GaleGust")) {
            new GaleGust(player);
        }
        else if (this.canBend(player, "GaleGustAdm")) {
            new GaleGustAdm(player);
        }
        else if (this.canBend(player, "Accretion")) {
            final Accretion accretion = (Accretion)CoreAbility.getAbility(player, (Class)Accretion.class);
            if (accretion != null) {
                accretion.shoot();
            }
        }
        else if (this.canBend(player, "Crumble")) {
            new Crumble(player, ClickType.LEFT_CLICK);
        }
        else if (this.canBend(player, "ArcSpark")) {
            final ArcSpark arcSpark = (ArcSpark)CoreAbility.getAbility(player, (Class)ArcSpark.class);
            if (arcSpark != null) {
                arcSpark.shoot();
            }
        }
        else if (this.canBend(player, "CombustBeam")) {
            final CombustBeam combustBeam = (CombustBeam)CoreAbility.getAbility(player, (Class)CombustBeam.class);
            if (combustBeam != null) {
                combustBeam.explode();
            }
        }
        else if (this.canBend(player, "Bulwark")) {
            final Bulwark bulwark = (Bulwark)CoreAbility.getAbility(player, (Class)Bulwark.class);
            if (bulwark != null) {
                bulwark.clickFunction();
            }
        }
        else if (this.canBend(player, "SonicWave")) {
            new SonicWave(player);
        }
        else if (this.canBend(player, "ChargeBolt")) {
            final ChargeBolt chargeBolt = (ChargeBolt)CoreAbility.getAbility(player, (Class)ChargeBolt.class);
            if (chargeBolt != null) {
                chargeBolt.bolt();
            }
        }
        else if (this.canBend(player, "IceBlast", false)) {
            final MistShards mistShards = (MistShards)CoreAbility.getAbility(player, (Class)MistShards.class);
            if (mistShards != null) {
                mistShards.clickFunction();
            }
        }
        else if (this.canBend(player, "IceSpit", false)) {
            final IceSpit iceSpit = (IceSpit)CoreAbility.getAbility(player, (Class)IceSpit.class);
            if (iceSpit != null) {
                iceSpit.addProjectile();
            }
        }
        else if (this.canBend(player, "AirSaws") && player.isSneaking()) {
            new AirSaws(player);
        }
        else if (this.canBend(player, "FireSpear") && player.isSneaking()) {
            new FireSpear(player);
        }
        else if (this.canBend(player, "AquaFit")) {
            new AquaFit(player);
        }
        else if (this.canBend(player, "HypersonicBeam")) {
            new HypersonicBeam(player);
        }
        else if (this.canBend(player, "DiaphragmRoar")) {
            final DiaphragmRoar diaphragmRoar = (DiaphragmRoar)CoreAbility.getAbility(player, (Class)DiaphragmRoar.class);
            if (diaphragmRoar != null) {
                diaphragmRoar.click();
            }
        }
        else if (this.canBend(player, "SoundTrap") && player.isSneaking() && player.getLocation().getPitch() > 50.0f) {
            new SoundTrap(player);
        }
        else if (this.canBend(player, "DissonanceTrap") && player.isSneaking() && player.getLocation().getPitch() > 50.0f) {
            new DissonanceTrap(player);
        }
        else if (this.canBend(player, "NoiseBlast")) {
            final NoiseBlast noiseBlast = (NoiseBlast)CoreAbility.getAbility(player, (Class)NoiseBlast.class);
            if (noiseBlast != null) {
                noiseBlast.click();
            }
        }
        else if (this.canBend(player, "SonicVortex") && player.isSneaking()) {
            new SonicVortex(player);
        }
        else if (this.canBend(player, "Dissonance") && player.isSneaking()) {
            new Dissonance(player);
        }
        else if (this.canBend(player, "SoundTherapy") && player.isSneaking()) {
            new SoundTherapy(player);
        }
        else if (this.canBend(player, "Lumberjack") && player.isSneaking()) {
            final Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                new Lumberjack(player, clickedBlock.getLocation());
            }
        }
        else if (this.canBend(player, "Miner") && player.isSneaking()) {
            final Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                new Miner(player, clickedBlock.getLocation());
            }
        }
        else if (this.canBend(player, "GoldDigger") && player.isSneaking()) {
            final Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                new GoldDigger(player, clickedBlock.getLocation());
            }
        }
        else if (this.canBend(player, "Ravager") && player.isSneaking()) {
            final Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                new Ravager(player, clickedBlock.getLocation());
            }
        }
        else if (this.canBend(player, "RapidGrowth")) {
            final Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                new RapidGrowth(player, clickedBlock.getLocation());
            }
        }
        else if (this.canBend(player, "ExplosiveGrowthAdm") && player.isSneaking()) {
            final ExplosiveGrowthAdm explosiveGrowthAdm = (ExplosiveGrowthAdm)CoreAbility.getAbility(player, (Class)ExplosiveGrowthAdm.class);
            if (explosiveGrowthAdm != null) {
                explosiveGrowthAdm.onClick();
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onAbilityDamageEntityEvent(final AbilityDamageEntityEvent e) {
        final Entity victim = e.getEntity();
        if (victim instanceof final Player player) {
            final AquaFit aquaFit = (AquaFit)CoreAbility.getAbility(player, (Class)AquaFit.class);
            if (aquaFit != null) {
                e.setDamage(e.getDamage() * (1.0 - aquaFit.getDamageProtection()));
            }
            final SoundBlock soundBlock = (SoundBlock)CoreAbility.getAbility(player, (Class)SoundBlock.class);
            if (soundBlock != null) {
                Vector direction = null;
                final Player source = e.getSource();
                if (source != null) {
                    direction = GeneralMethods.getDirection(victim.getLocation(), source.getLocation()).clone().normalize();
                }
                if (!soundBlock.onDamage(e.getDamage(), direction)) {
                    e.setDamage(0.0);
                }
            }
            final Player attacker = e.getSource();
            if (attacker != null) {
                final AbilityControl abilityControl = (AbilityControl)CoreAbility.getAbility(player, (Class)AbilityControl.class);
                if (abilityControl != null && abilityControl.onDamageReceived((Entity)attacker)) {
                    e.setCancelled(true);
                    Bukkit.getScheduler().runTask((Plugin)ProjectKorra.plugin, () -> DamageHandler.damageEntity((Entity)attacker, player, e.getDamage(), e.getAbility()));
                }
            }
        }
    }
    
    @EventHandler
    public void onSneak(final PlayerToggleSneakEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (!event.isSneaking()) {
            return;
        }
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final CoreAbility ability = bPlayer.getBoundAbility();
        if (ability == null) {
            if (MultiAbilityManager.hasMultiAbilityBound(player) && MultiAbilityManager.getBoundMultiAbility(player).equalsIgnoreCase("PlantArmor")) {
                ComboManager.addComboAbility(player, ClickType.SHIFT_DOWN);
                new PlantArmor(player, ClickType.SHIFT_DOWN);
            }
            return;
        }
        final Element e = (ability.getElement() instanceof Element.SubElement) ? ((Element.SubElement)ability.getElement()).getParentElement(player) : ability.getElement();
        if (e != Element.AVATAR && !bPlayer.hasElement(ability.getElement())) {
            return;
        }
        if (this.canBend(player, "EarthKick")) {
            new EarthKick(player);
        }
        else if (this.canBend(player, "NinjaStance")) {
            final NinjaStance ninjaStance = (NinjaStance)CoreAbility.getAbility(player, (Class)NinjaStance.class);
            if (ninjaStance != null) {
                ninjaStance.beginStealth();
            }
        }
        else if (this.canBend(player, "EnergyBeam")) {
            new EnergyBeam(player);
        }
        else if (this.canBend(player, "Explode")) {
            new Explode(player);
        }
        else if (this.canBend(player, "LavaSurge")) {
            new LavaSurge(player);
        }
        else if (this.canBend(player, "QuickWeld")) {
            new QuickWeld(player, player.getInventory().getItemInMainHand());
        }
        else if (this.canBend(player, "RazorLeaf")) {
            new RazorLeaf(player, true);
        }
        else if (ability.getName().equals("PlantArmor")) {
            new PlantArmor(player, ClickType.SHIFT_DOWN);
        }
        else if (this.canBend(player, "Zephyr")) {
            new Zephyr(player);
        }
        else if (this.canBend(player, "Dig")) {
            new Dig(player);
        }
        else if (this.canBend(player, "Accretion")) {
            new Accretion(player);
        }
        else if (this.canBend(player, "Crumble")) {
            new Crumble(player, ClickType.SHIFT_UP);
        }
        else if (this.canBend(player, "ArcSpark")) {
            new ArcSpark(player);
        }
        else if (this.canBend(player, "CombustBeam")) {
            new CombustBeam(player);
        }
        else if (this.canBend(player, "Bulwark")) {
            new Bulwark(player);
        }
        else if (this.canBend(player, "VocalMimicry")) {
            new VocalMimicry(player);
        }
        else if (this.canBend(player, "Deafen")) {
            new Deafen(player);
        }
        else if (this.canBend(player, "ChargeBolt")) {
            new ChargeBolt(player);
        }
        else if (this.canBend(player, "BloodGrip")) {
            new BloodGrip(player, true);
        }
        else if (this.canBend(player, "EarthSense")) {
            new EarthSense(player);
        }
        else if (this.canBend(player, "IceSpit")) {
            new IceSpit(player);
        }
        else if (this.canBend(player, "AbilityControl")) {
            new AbilityControl(player);
        }
        else if (this.canBend(player, "QuickSand")) {
            new QuickSand(player);
        }
        else if (this.canBend(player, "DiaphragmRoar")) {
            new DiaphragmRoar(player);
        }
        else if (this.canBend(player, "NoiseBlast")) {
            new NoiseBlast(player);
        }
        else if (this.canBend(player, "BurstBeam")) {
            new BurstBeam(player);
        }
        else if (this.canBend(player, "SoundBlock")) {
            new SoundBlock(player);
        }
        else if (this.canBend(player, "ExplosiveGrowthAdm")) {
            new ExplosiveGrowthAdm(player);
        }
        else if (this.canBend(player, "RapidGrowth")) {
            new RapidGrowth(player);
        }
    }
    
    @EventHandler
    public void onAbilityStart(final AbilityStartEvent event) {
        final FlightPassive flightPassive = (FlightPassive)CoreAbility.getAbility(event.getAbility().getPlayer(), (Class)FlightPassive.class);
        if (BloodGrip.isBloodbent((LivingEntity)event.getAbility().getPlayer())) {
            event.setCancelled(!ProjectAddons.instance.getConfig().getStringList("Abilities.Water.BloodGrip.BasicAbilities").contains(event.getAbility().getName()));
        }
        else if (flightPassive != null && flightPassive.isActive()) {
            event.setCancelled(ProjectAddons.instance.getConfig().getStringList("Passives.Air.Flying.AbilityBlacklist").contains(event.getAbility().getName()));
        }
    }
    
    @EventHandler
    public void onItemMerge(final ItemMergeEvent event) {
        if (event.getEntity().hasMetadata("shrapnel")) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onItemPickup(final EntityPickupItemEvent event) {
        if (event.getItem().hasMetadata("shrapnel")) {
            event.getItem().removeMetadata("shrapnel", (Plugin)ProjectKorra.plugin);
        }
    }
    
    @EventHandler
    public void onEntityChangeBlock(final EntityChangeBlockEvent event) {
        final Entity e = event.getEntity();
        if (e instanceof final FallingBlock fb) {
            if (EarthKick.isBlock(fb)) {
                event.setCancelled(true);
                EarthKick.removeBlock(fb);
            }
            else if (MagmaSlap.isBlock(fb)) {
                event.setCancelled(true);
                ((MagmaSlap)fb.getMetadata("magmaslap").get(0).value()).turnToTempBlock(event.getBlock());
            }
            else if (fb.hasMetadata("earthring")) {
                event.setCancelled(true);
            }
            else if (fb.hasMetadata("lavasurge")) {
                event.setCancelled(true);
                ((LavaSurge)fb.getMetadata("lavasurge").get(0).value()).removeBlock(fb);
            }
            else if (fb.hasMetadata("accretion")) {
                event.setCancelled(true);
                ((Accretion)fb.getMetadata("accretion").get(0).value()).blockCollision(fb, event.getBlock());
            }
            else if (fb.hasMetadata("bulwark")) {
                event.setCancelled(true);
                fb.remove();
            }
            else if (fb.hasMetadata("rockslide")) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDamage(final EntityDamageEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                return;
            }
            final NinjaStance ninja = (NinjaStance)CoreAbility.getAbility(player, (Class)NinjaStance.class);
            if (ninja != null && ninja.stealth && ninja.stealthReady && player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                ninja.stopStealth();
            }
            if (MultiAbilityManager.hasMultiAbilityBound(player, "PlantArmor")) {
                final PlantArmor plantArmor = (PlantArmor)CoreAbility.getAbility(player, (Class)PlantArmor.class);
                if (plantArmor != null) {
                    if (event.getCause() == EntityDamageEvent.DamageCause.FALL) {
                        event.setCancelled(true);
                        plantArmor.damage((int)event.getDamage() * 10);
                    }
                    else if (event.getCause() == EntityDamageEvent.DamageCause.DROWNING) {
                        event.setCancelled(true);
                        plantArmor.damage((int)event.getDamage() * 5);
                    }
                }
            }
            if (event.getCause() == EntityDamageEvent.DamageCause.FLY_INTO_WALL && CoreAbility.hasAbility(player, (Class)Dig.class)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onHitDamage(final EntityDamageByEntityEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Entity entity = event.getEntity();
        final Entity damagerE = event.getDamager();
        if (entity instanceof Player) {
            final Player player = (Player)event.getEntity();
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer != null) {
                final Dodging dodge = (Dodging)CoreAbility.getAbility(player, (Class)Dodging.class);
                if (dodge != null && bPlayer.canUsePassive((CoreAbility)dodge) && bPlayer.canBendPassive((CoreAbility)dodge) && bPlayer.isToggled() && bPlayer.isElementToggled(Element.CHI) && dodge.check()) {
                    event.setCancelled(true);
                    ActionBar.sendActionBar(String.valueOf(ChatColor.LIGHT_PURPLE) + "!> " + String.valueOf(Element.CHI.getColor()) + "\u0423\u0432\u043e\u0440\u043e\u0442" + String.valueOf(ChatColor.LIGHT_PURPLE) + " <!", new Player[] { player });
                    if (damagerE instanceof final Player player2) {
                        ActionBar.sendActionBar(String.valueOf(ChatColor.LIGHT_PURPLE) + "!> " + String.valueOf(ChatColor.WHITE) + player.getName() + String.valueOf(Element.CHI.getColor()) + " \u0443\u0432\u0435\u0440\u043d\u0443\u043b\u0441\u044f" + String.valueOf(ChatColor.LIGHT_PURPLE) + " <!", new Player[] { player2 });
                    }
                    return;
                }
            }
        }
        if (WeakeningJab.isAffected(entity)) {
            event.setDamage(event.getDamage() * WeakeningJab.getModifier());
            if (entity instanceof final LivingEntity livingEntity) {
                livingEntity.setNoDamageTicks(5);
            }
        }
        if (damagerE instanceof final Player damager) {
            if (event.getCause() != EntityDamageEvent.DamageCause.ENTITY_ATTACK) {
                return;
            }
            if (GeneralMethods.isWeapon(damager.getInventory().getItemInMainHand().getType())) {
                return;
            }
            final NinjaStance ninja = (NinjaStance)CoreAbility.getAbility(damager, (Class)NinjaStance.class);
            if (ninja != null) {
                if (ninja.stealth && ninja.stealthReady && damager.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                    ninja.stopStealth();
                }
                event.setDamage(event.getDamage() * NinjaStance.getDamageModifier());
            }
            if (this.canBend(damager, "Jab")) {
                final Jab jab = (Jab)CoreAbility.getAbility(damager, (Class)Jab.class);
                if (jab != null) {
                    jab.activate(entity, Jab.JabHand.RIGHT);
                }
                else {
                    new Jab(damager, entity, Jab.JabHand.RIGHT);
                }
            }
            if (entity instanceof final LivingEntity livingEntity2) {
                if (this.canBend(damager, "AcousticImpact")) {
                    new AcousticImpact(damager, livingEntity2);
                }
            }
        }
    }
    
    @EventHandler
    public void onRightClickBlock(final PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) {
            return;
        }
        final Player player = event.getPlayer();
        if (this.canBend(player, "Electrify")) {
            new Electrify(player, event.getClickedBlock(), true);
        }
    }
    
    @EventHandler
    public void onRightClickEntity(final PlayerInteractEntityEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final Entity entity = event.getRightClicked();
        if (this.canBend(player, "Jab")) {
            final Jab jab = (Jab)CoreAbility.getAbility(player, (Class)Jab.class);
            if (jab != null) {
                jab.activate(entity, Jab.JabHand.LEFT);
            }
            else {
                new Jab(player, entity, Jab.JabHand.LEFT);
            }
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onReload(final BendingReloadEvent event) {
        ProjectAddons.instance.config().reload();
        event.getSender().sendMessage(ProjectAddons.instance.prefix() + " Config reloaded");
        new BukkitRunnable() {
            public void run() {
                CoreAbility.registerPluginAbilities((JavaPlugin)MainListener.this.plugin, "me.simplicitee.project.addons.ability");
            }
        }.runTaskLater((Plugin)this.plugin, 1L);
    }
    
    @EventHandler
    public void onToggleGlide(final EntityToggleGlideEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            final CoreAbility dig = CoreAbility.getAbility(player, (Class)Dig.class);
            if (dig != null && dig.isStarted() && !event.isGliding()) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onAbilityChange(final BindChangeEvent event) {
        if (event.isCancelled() || !this.plugin.isBoardEnabled()) {
            return;
        }
        final Player player = event.getPlayer();
        new BukkitRunnable() {
            public void run() {
                MainListener.this.plugin.getBoardManager().update(player);
            }
        }.runTaskLater((Plugin)this.plugin, 1L);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onCooldown(final PlayerCooldownChangeEvent event) {
        if (event.isCancelled() || !this.plugin.isBoardEnabled()) {
            return;
        }
        final Player player = event.getPlayer();
        if (player == null) {
            return;
        }
        new BukkitRunnable() {
            public void run() {
                MainListener.this.plugin.getBoardManager().update(player);
            }
        }.runTaskLater((Plugin)this.plugin, 1L);
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        if (!this.plugin.isBoardEnabled()) {
            return;
        }
        final Player player = event.getPlayer();
        new BukkitRunnable() {
            public void run() {
                MainListener.this.plugin.getBoardManager().update(player);
            }
        }.runTaskLater((Plugin)this.plugin, 5L);
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        if (this.plugin.isBoardEnabled()) {
            this.plugin.getBoardManager().remove(player);
        }
        if (this.swapped.containsKey(player)) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer != null) {
                bPlayer.setAbilities((Map)this.swapped.get(player));
            }
            this.swapped.remove(player);
        }
    }
    
    @EventHandler
    public void onElementChangeEvent(final PlayerChangeElementEvent event) {
        if (!this.plugin.isBoardEnabled()) {
            return;
        }
        final Player player = event.getTarget();
        new BukkitRunnable() {
            public void run() {
                MainListener.this.plugin.getBoardManager().update(player);
            }
        }.runTaskLater((Plugin)this.plugin, 1L);
    }
    
    @EventHandler
    public void onSlotChangeEvent(final PlayerItemHeldEvent event) {
        if (event.isCancelled() || !this.plugin.isBoardEnabled()) {
            return;
        }
        final Player player = event.getPlayer();
        this.plugin.getBoardManager().update(player, event.getNewSlot());
    }
    
    @EventHandler
    public void onFlightToggle(final PlayerToggleFlightEvent event) {
        final Player player = event.getPlayer();
        final FlightPassive passive = (FlightPassive)CoreAbility.getAbility(player, (Class)FlightPassive.class);
        if (passive == null) {
            return;
        }
        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (event.isFlying()) {
            for (final ItemStack is : player.getInventory().getContents()) {
                if (is != null) {
                    event.setCancelled(true);
                    return;
                }
            }
        }
        passive.fly(event.isFlying());
    }
    
    @EventHandler
    public void onOffhandToggle(final PlayerSwapHandItemsEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final FlightPassive passive = (FlightPassive)CoreAbility.getAbility(player, (Class)FlightPassive.class);
        if (passive != null && passive.isActive()) {
            passive.toggleGlide();
            return;
        }
        if (player.hasPermission("bending.offhandswap")) {
            if (MultiAbilityManager.hasMultiAbilityBound(player)) {
                return;
            }
            if (this.swapped.containsKey(player)) {
                bPlayer.setAbilities((Map)this.swapped.get(player));
                this.swapped.remove(player);
                ActionBar.sendActionBar(String.valueOf(ChatColor.YELLOW) + "Swapped to original binds", new Player[] { player });
            }
            else if (Preset.presetExists(player, "offhand_swap")) {
                this.swapped.put(player, new HashMap<Integer, String>(bPlayer.getActualAbilities()));
                Preset.bindPreset(player, Preset.getPreset(player, "offhand_swap"));
                ActionBar.sendActionBar(String.valueOf(ChatColor.YELLOW) + "Swapped to offhand preset", new Player[] { player });
            }
            if (this.plugin.isBoardEnabled()) {
                this.plugin.getBoardManager().update(player);
            }
        }
    }
    
    public void revertSwappedBinds() {
        for (final Player player : this.swapped.keySet()) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                continue;
            }
            bPlayer.setAbilities((Map)this.swapped.get(player));
        }
        this.swapped.clear();
    }
    
    private boolean canBend(final Player player, final String ability) {
        return this.canBend(player, ability, true);
    }
    
    private boolean canBend(final Player player, final String ability, final boolean canBend) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        final CoreAbility coreAbility = CoreAbility.getAbility(ability);
        return coreAbility != null && bPlayer.getBoundAbility() != null && bPlayer.getBoundAbilityName().equals(ability) && (!canBend || bPlayer.canBend(coreAbility)) && !GeneralMethods.isRegionProtectedFromBuild(player, ability, player.getLocation()) && !GeneralMethods.isRegionProtectedFromBuild(player, ability, player.getEyeLocation());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.flight;

import java.util.HashMap;
import java.util.HashSet;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.airbending.AirScooter;
import com.projectkorra.projectkorra.firebending.FireJet;
import com.projectkorra.projectkorra.waterbending.WaterSpoutAdm;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.airbending.AirSpout;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import java.util.Map;
import java.util.UUID;
import java.util.Set;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.FlightAbility;

public class FlightMultiAbility extends FlightAbility implements MultiAbility
{
    public static final String ID = "FlightMultiAbility";
    private static final Set<UUID> flying;
    public static Map<UUID, UUID> requestedMap;
    public static Map<UUID, Long> requestTime;
    public double speed;
    public double baseSpeed;
    public double slowSpeed;
    public double fastSpeed;
    public double multiplier;
    public FlightMode mode;
    public long prevCheck;
    public long duration;
    public Vector prevDir;
    private boolean hadGlide;
    
    public FlightMultiAbility(final Player player) {
        super(player);
        this.speed = 1.0;
        this.mode = FlightMode.SOAR;
        this.prevCheck = 0L;
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        final FlightMultiAbility f = CoreAbility.getAbility(player, FlightMultiAbility.class);
        if (f != null) {
            if (player.isSneaking()) {
                player.eject();
                return;
            }
            switch (player.getInventory().getHeldItemSlot()) {
                case 0: {
                    f.manageSoarSpeed();
                    break;
                }
                case 3: {
                    f.remove();
                    break;
                }
            }
        }
        else {
            if (player.isInsideVehicle()) {
                return;
            }
            if (ElementalAbility.isWater(player.getEyeLocation().getBlock())) {
                return;
            }
            if (player.isOnGround()) {
                return;
            }
            CoreAbility abil = null;
            if (CoreAbility.hasAbility(player, AirSpout.class)) {
                abil = CoreAbility.getAbility(player, AirSpout.class);
            }
            else if (CoreAbility.hasAbilitySuper(player, WaterSpout.class, WaterSpoutAdm.class)) {
                abil = CoreAbility.getAbilitySuper(player, WaterSpout.class, WaterSpoutAdm.class);
            }
            else if (CoreAbility.hasAbility(player, FireJet.class)) {
                abil = CoreAbility.getAbility(player, FireJet.class);
            }
            else if (CoreAbility.hasAbility(player, AirScooter.class)) {
                abil = CoreAbility.getAbility(player, AirScooter.class);
            }
            if (abil != null) {
                abil.remove();
            }
            MultiAbilityManager.bindMultiAbility(player, "Flight");
            ProjectKorra.flightHandler.createInstance(player, "FlightMultiAbility");
            this.hadGlide = player.isGliding();
            FlightMultiAbility.flying.add(player.getUniqueId());
            this.prevDir = player.getEyeLocation().getDirection().clone();
            this.duration = CoreAbility.getConfig().getLong("Abilities.Air.Flight.Duration");
            this.baseSpeed = CoreAbility.getConfig().getDouble("Abilities.Air.Flight.BaseSpeed");
            this.slowSpeed = this.baseSpeed / 2.0;
            this.fastSpeed = this.baseSpeed * 2.0;
            this.multiplier = this.baseSpeed;
            this.start();
        }
    }
    
    public static Set<UUID> getFlyingPlayers() {
        return FlightMultiAbility.flying;
    }
    
    public static void acceptCarryRequest(final Player requested, final Player requester) {
        if (!requestedCarry(requested, requester)) {
            return;
        }
        requester.sendMessage(String.valueOf(ChatColor.WHITE) + requested.getName() + String.valueOf(ChatColor.GREEN) + " has accepted your carry request!");
        FlightMultiAbility.requestedMap.remove(requester.getUniqueId());
        FlightMultiAbility.requestTime.remove(requester.getUniqueId());
        requester.addPassenger((Entity)requested);
    }
    
    public static boolean requestedCarry(final Player requested, final Player requester) {
        return FlightMultiAbility.requestedMap.containsKey(requester.getUniqueId()) && FlightMultiAbility.requestedMap.get(requester.getUniqueId()).equals(requested.getUniqueId());
    }
    
    @Override
    public long getCooldown() {
        return CoreAbility.getConfig().getLong("Abilities.Air.Flight.Cooldown");
    }
    
    @Override
    public Location getLocation() {
        return (this.player == null) ? null : this.player.getLocation();
    }
    
    @Override
    public String getName() {
        return "Flight";
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() >= this.duration + this.getStartTime()) {
            this.remove();
            return;
        }
        if (FlightMultiAbility.requestedMap.containsKey(this.player.getUniqueId())) {
            final Player p2 = Bukkit.getPlayer((UUID)FlightMultiAbility.requestedMap.get(this.player.getUniqueId()));
            if (p2 == null) {
                FlightMultiAbility.requestedMap.remove(this.player.getUniqueId());
                FlightMultiAbility.requestTime.remove(this.player.getUniqueId());
                this.player.sendMessage(String.valueOf(ChatColor.RED) + "Requested player no longer found, cancelling request!");
            }
            else if (FlightMultiAbility.requestTime.get(this.player.getUniqueId()) + 15000L > System.currentTimeMillis()) {
                final long start = System.currentTimeMillis();
                new BukkitRunnable() {
                    public void run() {
                        ActionBar.sendActionBar(String.valueOf(ChatColor.WHITE) + FlightMultiAbility.this.player.getName() + String.valueOf(ChatColor.GREEN) + " has requested to carry you, right-click them to accept!", p2);
                        if (System.currentTimeMillis() >= start + 300L) {
                            this.cancel();
                        }
                    }
                }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
            }
            else {
                FlightMultiAbility.requestedMap.remove(this.player.getUniqueId());
                FlightMultiAbility.requestTime.remove(this.player.getUniqueId());
            }
        }
        switch (this.player.getInventory().getHeldItemSlot()) {
            case 0: {
                this.mode = FlightMode.SOAR;
                break;
            }
            case 1: {
                this.mode = FlightMode.GLIDE;
                this.checkMultiplier();
                break;
            }
            case 2: {
                this.mode = FlightMode.LEVITATE;
                break;
            }
            case 3: {
                this.mode = FlightMode.ENDING;
                break;
            }
        }
        this.speed = this.player.getVelocity().length();
        if (this.mode == FlightMode.SOAR) {
            this.player.setGliding(true);
            this.player.setAllowFlight(false);
            this.player.setFlying(false);
            if (this.speed > this.baseSpeed) {
                if (this.prevDir.angle(this.player.getEyeLocation().getDirection()) > 45.0f || this.prevDir.angle(this.player.getEyeLocation().getDirection()) < -45.0f) {
                    this.multiplier = 1.0;
                }
                this.prevDir = this.player.getEyeLocation().getDirection().clone();
            }
            this.particles();
            if (this.speed > this.baseSpeed) {
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.speed)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId() && !this.player.getPassengers().contains(e) && !GeneralMethods.isRegionProtectedFromBuild(this.player, e.getLocation())) {
                        final LivingEntity le = (LivingEntity)e;
                        DamageHandler.damageEntity((Entity)le, this.speed / 2.0, this);
                        le.setVelocity(this.player.getVelocity().clone().multiply(0));
                    }
                }
            }
            this.player.setVelocity(this.player.getEyeLocation().getDirection().clone().multiply(this.multiplier));
        }
        else if (this.mode == FlightMode.GLIDE) {
            this.player.setAllowFlight(false);
            this.player.setFlying(false);
            this.player.setGliding(true);
            this.particles();
        }
        else if (this.mode == FlightMode.LEVITATE) {
            this.player.setGliding(false);
            this.player.setAllowFlight(true);
            this.player.setFlying(true);
        }
        else if (this.mode == FlightMode.ENDING) {
            this.player.setGliding(false);
            this.player.setAllowFlight(false);
            this.player.setFlying(false);
        }
        if (ElementalAbility.isWater(this.player.getEyeLocation().clone().getBlock().getType())) {
            this.remove();
        }
        if (this.player.isOnGround()) {
            this.remove();
        }
    }
    
    private void particles() {
        ParticleEffect.CLOUD.display(GeneralMethods.getRightSide(this.player.getLocation(), 0.55).add(this.player.getVelocity().clone()), 0.0f, 0.0f, 0.0f, 0.0f, 1);
        ParticleEffect.CLOUD.display(GeneralMethods.getLeftSide(this.player.getLocation(), 0.55).add(this.player.getVelocity().clone()), 0.0f, 0.0f, 0.0f, 0.0f, 1);
    }
    
    private String speed() {
        if (this.speed >= this.fastSpeed - 0.3) {
            return String.valueOf(ChatColor.RED) + "FAST";
        }
        if (this.speed >= this.baseSpeed - 0.3) {
            return String.valueOf(ChatColor.GREEN) + "NORMAL";
        }
        if (this.speed >= 0.0) {
            return String.valueOf(ChatColor.YELLOW) + "SLOW";
        }
        return String.valueOf(ChatColor.WHITE) + "ERROR";
    }
    
    private void checkMultiplier() {
        if (this.speed >= this.fastSpeed - 0.1) {
            this.multiplier = this.fastSpeed;
        }
        else if (this.speed >= this.baseSpeed - 0.1) {
            this.multiplier = this.baseSpeed;
        }
        else if (this.speed >= 0.0) {
            this.multiplier = this.slowSpeed;
        }
    }
    
    public void requestCarry(final Player p2) {
        if (this.mode != FlightMode.LEVITATE) {
            this.player.sendMessage(String.valueOf(ChatColor.RED) + "Can only request to carry when levitating!");
            return;
        }
        if (!this.player.getPassengers().isEmpty()) {
            this.player.sendMessage(String.valueOf(ChatColor.RED) + "You already have a passenger!");
            return;
        }
        if (FlightMultiAbility.flying.contains(p2.getUniqueId())) {
            this.player.sendMessage(String.valueOf(ChatColor.RED) + "Cannot request to carry an already flying player!");
            return;
        }
        if (FlightMultiAbility.requestedMap.containsKey(this.player.getUniqueId()) && FlightMultiAbility.requestedMap.get(this.player.getUniqueId()).equals(p2.getUniqueId())) {
            this.player.sendMessage(String.valueOf(ChatColor.RED) + "Already requested to carry that player!");
            return;
        }
        FlightMultiAbility.requestedMap.put(this.player.getUniqueId(), p2.getUniqueId());
        FlightMultiAbility.requestTime.put(this.player.getUniqueId(), System.currentTimeMillis());
        this.player.sendMessage(String.valueOf(ChatColor.GREEN) + "Requested to carry " + String.valueOf(ChatColor.WHITE) + p2.getName());
    }
    
    @Override
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown(this);
        MultiAbilityManager.unbindMultiAbility(this.player);
        FlightMultiAbility.flying.remove(this.player.getUniqueId());
        if (this.player.isOnline() && !this.player.isDead()) {
            this.player.eject();
        }
        ProjectKorra.flightHandler.removeInstance(this.player, "FlightMultiAbility");
        this.player.setGliding(this.hadGlide);
    }
    
    @Override
    public ArrayList<MultiAbilityManager.MultiAbilityInfoSub> getMultiAbilities() {
        final ArrayList<MultiAbilityManager.MultiAbilityInfoSub> abils = new ArrayList<MultiAbilityManager.MultiAbilityInfoSub>();
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Soar", Element.FLIGHT));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Glide", Element.FLIGHT));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Levitate", Element.FLIGHT));
        abils.add(new MultiAbilityManager.MultiAbilityInfoSub("Ending", Element.FLIGHT));
        return abils;
    }
    
    public void manageSoarSpeed() {
        if (this.speed >= this.fastSpeed - 0.3) {
            this.multiplier = this.slowSpeed;
        }
        else if (this.speed >= this.baseSpeed - 0.3) {
            this.multiplier = this.fastSpeed;
        }
        else if (this.speed >= 0.0) {
            this.multiplier = this.baseSpeed;
        }
        final long start = System.currentTimeMillis();
        new BukkitRunnable() {
            public void run() {
                ActionBar.sendActionBar(String.valueOf(ChatColor.AQUA) + "Flight speed: " + FlightMultiAbility.this.speed(), FlightMultiAbility.this.player);
                if (System.currentTimeMillis() >= start + 1000L) {
                    this.cancel();
                }
            }
        }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
    }
    
    public void cancel(final String reason) {
        if (!MovementHandler.isStopped((Entity)this.player) && !this.bPlayer.isChiBlocked()) {
            final long start = System.currentTimeMillis();
            new BukkitRunnable() {
                public void run() {
                    ActionBar.sendActionBar(String.valueOf(ChatColor.RED) + "* Flight cancelled due to " + reason + " *", FlightMultiAbility.this.player);
                    if (System.currentTimeMillis() >= start + 1000L) {
                        this.cancel();
                    }
                }
            }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
        }
        this.remove();
    }
    
    static {
        flying = new HashSet<UUID>();
        FlightMultiAbility.requestedMap = new HashMap<UUID, UUID>();
        FlightMultiAbility.requestTime = new HashMap<UUID, Long>();
    }
    
    public enum FlightMode
    {
        SOAR, 
        GLIDE, 
        LEVITATE, 
        ENDING;
    }
}

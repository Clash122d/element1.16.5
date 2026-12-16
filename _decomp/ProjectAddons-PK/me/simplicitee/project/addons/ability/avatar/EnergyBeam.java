// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.avatar;

import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Sound;
import java.util.Random;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import java.util.UUID;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class EnergyBeam extends AvatarAbility implements AddonAbility
{
    public static Map<UUID, EnergyColor> colors;
    @Attribute("Damage")
    private double damage;
    @Attribute("Range")
    private int range;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Duration")
    private long duration;
    @Attribute("EasterEgg")
    private boolean effects;
    private Map<Location, Vector> map;
    private Map<Location, Integer> ranges;
    private EnergyColor color;
    
    public EnergyBeam(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        this.map = new ConcurrentHashMap<Location, Vector>();
        this.ranges = new HashMap<Location, Integer>();
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Avatar.EnergyBeam.Damage");
        this.range = ProjectAddons.instance.getConfig().getInt("Abilities.Avatar.EnergyBeam.Range");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Avatar.EnergyBeam.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Avatar.EnergyBeam.Duration");
        this.effects = ProjectAddons.instance.getConfig().getBoolean("Abilities.Avatar.EnergyBeam.EasterEgg");
        this.color = EnergyBeam.colors.getOrDefault(this.player.getUniqueId(), EnergyColor.BLUE);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.player.getEyeLocation().clone();
    }
    
    public String getName() {
        return "EnergyBeam";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        final Vector direction = this.player.getLocation().getDirection().clone();
        final Location center = this.player.getLocation().clone().add(0.0, 1.0, 0.0);
        this.map.put(center, direction);
        this.ranges.put(center, 0);
        for (final Location loc : this.map.keySet()) {
            this.collide(loc);
            final Vector next = this.map.get(loc);
            if (this.ranges.get(loc) == null) {
                continue;
            }
            final int range = this.ranges.get(loc);
            if (this.ranges.get(loc) > this.range) {
                this.ranges.remove(loc);
                this.map.remove(loc);
            }
            else {
                if (new Random().nextInt(2) == 0) {
                    this.displayParticles(loc);
                    if (new Random().nextInt(4) == 0) {
                        this.player.getWorld().playSound(loc, Sound.ENTITY_WITHER_AMBIENT, 0.2f, 0.7f);
                    }
                }
                if (this.damageEntities(loc)) {
                    this.ranges.remove(loc);
                    this.map.remove(loc);
                }
                else {
                    final Location nextLoc = loc.add(next);
                    if (GeneralMethods.isSolid(nextLoc.getBlock()) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, nextLoc)) {
                        ParticleEffect.EXPLOSION_LARGE.display(nextLoc, 0.0f, 0.0f, 0.0f, 0.01f, 1);
                        this.map.remove(loc);
                        this.ranges.remove(loc);
                    }
                    else {
                        this.map.remove(loc);
                        this.map.put(nextLoc, next);
                        this.ranges.remove(loc);
                        this.ranges.put(nextLoc, range + 1);
                    }
                }
            }
        }
    }
    
    public void collide(final Location loc) {
        for (final EnergyBeam abil : getAbilities((Class)EnergyBeam.class)) {
            if (abil == this) {
                continue;
            }
            for (final Location check : abil.map.keySet()) {
                if (loc.distance(check) < 1.5) {
                    this.remove();
                    abil.remove();
                    final Location center = new Location(loc.getWorld(), (loc.getX() + check.getX()) / 2.0, (loc.getY() + check.getY()) / 2.0, (loc.getZ() + check.getZ()) / 2.0);
                    this.createExplosion(center);
                }
            }
        }
    }
    
    private void createExplosion(final Location center) {
        ParticleEffect.EXPLOSION_HUGE.display(center, 3.0f, 4.0f, 4.0f, 1.0f, 4);
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(center, 4.0)) {
            if (e instanceof LivingEntity) {
                final Vector direction = GeneralMethods.getDirection(center, e.getLocation().clone().add(0.0, 0.75, 0.0));
                ParticleEffect.CRIT.display(e.getLocation(), 1.0f, 1.0f, 1.0f, 1.0f, 4);
                e.setVelocity(direction.clone().multiply(3.5));
                DamageHandler.damageEntity(e, this.damage, (Ability)this);
            }
        }
    }
    
    public void displayParticles(final Location loc) {
        EnergyColor use = this.color;
        if (this.color == EnergyColor.RAINBOW) {
            final int r = new Random().nextInt(EnergyColor.values().length - 1);
            use = EnergyColor.values()[r];
        }
        GeneralMethods.displayColoredParticle(loc, ParticleEffect.CLOUD, use.getHex(), 0.3f, 0.3f, 0.3f);
    }
    
    public boolean damageEntities(final Location loc) {
        boolean damaged = false;
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(loc, 1.5)) {
            if (e instanceof final LivingEntity le) {
                if (e == this.player) {
                    continue;
                }
                if (this.effects) {
                    if (this.color == EnergyColor.BLUE) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        damaged = true;
                    }
                    else if (this.color == EnergyColor.GREEN) {
                        if (le.hasPotionEffect(PotionEffectType.HEAL)) {
                            continue;
                        }
                        le.addPotionEffect(new PotionEffect(PotionEffectType.HEAL, 5, 1));
                    }
                    else if (this.color == EnergyColor.ORANGE) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        le.setFireTicks(90);
                        damaged = true;
                    }
                    else if (this.color == EnergyColor.BLACK) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        if (!this.player.hasPotionEffect(PotionEffectType.HEAL)) {
                            this.player.addPotionEffect(new PotionEffect(PotionEffectType.HEAL, 40, Math.round((float)this.damage) - 1));
                        }
                        damaged = true;
                    }
                    else if (this.color == EnergyColor.RED) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        le.setNoDamageTicks(0);
                        damaged = true;
                    }
                    else if (this.color == EnergyColor.PURPLE) {
                        if (!le.hasPotionEffect(PotionEffectType.SLOW)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 30, 1));
                        }
                        if (!le.hasPotionEffect(PotionEffectType.CONFUSION)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 30, 1));
                        }
                        if (le.hasPotionEffect(PotionEffectType.GLOWING)) {
                            continue;
                        }
                        le.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 80, 1));
                    }
                    else if (this.color == EnergyColor.YELLOW) {
                        if (le.hasPotionEffect(PotionEffectType.LEVITATION)) {
                            continue;
                        }
                        le.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 80, 9));
                    }
                    else if (this.color == EnergyColor.WHITE) {
                        e.setVelocity(GeneralMethods.getDirection(e.getLocation(), loc).multiply(0.5));
                        damaged = true;
                    }
                    else if (this.color == EnergyColor.INDIGO) {
                        if (!le.hasPotionEffect(PotionEffectType.BLINDNESS)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 80, 6));
                        }
                        if (le.hasPotionEffect(PotionEffectType.WITHER)) {
                            continue;
                        }
                        le.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 80, 2));
                    }
                    else if (this.color == EnergyColor.PINK) {
                        ParticleEffect.HEART.display(le.getEyeLocation(), 0.4f, 0.4f, 0.4f, 8.0f, 2);
                    }
                    else if (this.color == EnergyColor.AQUA) {
                        le.setRemainingAir(le.getRemainingAir() - 1);
                    }
                    else if (this.color == EnergyColor.GRAY) {
                        le.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 30, 2));
                    }
                    else {
                        if (this.color != EnergyColor.RAINBOW) {
                            continue;
                        }
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        le.setFireTicks(90);
                        le.setNoDamageTicks(0);
                        e.setVelocity(this.map.get(loc).clone().multiply(3));
                        if (!le.hasPotionEffect(PotionEffectType.SLOW)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 30, 1));
                        }
                        if (!le.hasPotionEffect(PotionEffectType.CONFUSION)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 30, 1));
                        }
                        if (!le.hasPotionEffect(PotionEffectType.GLOWING)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 80, 1));
                        }
                        if (!le.hasPotionEffect(PotionEffectType.LEVITATION)) {
                            le.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 80, 9));
                        }
                        if (!this.player.hasPotionEffect(PotionEffectType.HEAL)) {
                            this.player.addPotionEffect(new PotionEffect(PotionEffectType.HEAL, 40, Math.round((float)this.damage) - 1));
                        }
                        damaged = true;
                    }
                }
                else {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                    damaged = true;
                }
            }
        }
        if (this.effects && this.color == EnergyColor.BROWN) {
            final Location next = loc.clone().add((Vector)this.map.get(loc));
            if (GeneralMethods.isSolid(next.getBlock())) {
                this.player.setVelocity(GeneralMethods.getDirection(this.player.getLocation(), loc).multiply(0.2));
            }
        }
        return damaged;
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getDescription() {
        return "A powerful avatar ability that allows them to focus their energy into a destructive beam";
    }
    
    public String getInstructions() {
        return "Sneak and enjoy";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Avatar.EnergyBeam.Enabled");
    }
    
    static {
        EnergyBeam.colors = new HashMap<UUID, EnergyColor>();
    }
    
    public enum EnergyColor
    {
        WHITE("ffffff"), 
        BLACK("000000"), 
        RED("ff5252"), 
        BLUE("0111ff"), 
        GREEN("229965"), 
        PURPLE("c606ff"), 
        YELLOW("c6c600"), 
        ORANGE("ffa500"), 
        INDIGO("0a0082"), 
        BROWN("d2691e"), 
        PINK("e77aea"), 
        AQUA("00FFFF"), 
        GRAY("647687"), 
        RAINBOW("abcdef");
        
        private final String hex;
        
        private EnergyColor(final String hex) {
            this.hex = hex;
        }
        
        public String getHex() {
            return this.hex;
        }
    }
}

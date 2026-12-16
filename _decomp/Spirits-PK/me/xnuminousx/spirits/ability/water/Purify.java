// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.water;

import java.util.HashSet;
import lombok.Generated;
import me.xnuminousx.spirits.Methods;
import com.projectkorra.projectkorra.airbending.Suffocate;
import org.bukkit.entity.Creature;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.ParticleEffect;
import me.xnuminousx.spirits.elements.SpiritElement;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.OfflinePlayer;
import com.projectkorra.projectkorra.ability.Ability;
import net.md_5.bungee.api.ChatColor;
import com.projectkorra.projectkorra.util.MovementHandler;
import me.xnuminousx.spirits.Main;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import java.util.Set;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Purify extends WaterAbility implements AddonAbility
{
    public static Set<Integer> heldEntities;
    public LivingEntity target;
    public byte stage;
    public Location travelLoc;
    public Random random;
    private double range;
    private long duration;
    private long cooldown;
    private final boolean hasReached;
    private int ticks;
    private int chargeTicks;
    private long time;
    private boolean charged;
    private boolean setElement;
    
    public Purify(final Player player) {
        super(player);
        this.stage = 0;
        this.travelLoc = null;
        this.hasReached = true;
        this.charged = false;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
    Label_0140:
        for (int i = 20; i < 100; ++i) {
            final Location loc = GeneralMethods.getTargetedLocation(player, this.range, new Material[0]);
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(loc, 10.0)) {
                if (e instanceof LivingEntity && e.getEntityId() != player.getEntityId()) {
                    this.target = (LivingEntity)e;
                    break Label_0140;
                }
            }
        }
        this.time = System.currentTimeMillis();
        if (this.target == null) {
            return;
        }
        Purify.heldEntities.add(this.target.getEntityId());
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Water.Purify.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.Water.Purify.Duration");
        this.range = Main.plugin.getConfig().getDouble("Abilities.Spirits.Water.Purify.Range");
        this.setElement = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Water.Purify.SetElement");
    }
    
    public double calculateSize(final LivingEntity entity) {
        return entity.getEyeLocation().distance(entity.getLocation()) / 2.0 + 0.8;
    }
    
    public void remove() {
        super.remove();
        if (this.target != null) {
            Purify.heldEntities.remove(this.target.getEntityId());
        }
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Purify";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.target == null || this.target.isDead()) {
            this.remove();
            return;
        }
        if (!this.target.getWorld().equals(this.player.getWorld())) {
            this.remove();
            return;
        }
        if (this.target.getLocation().distance(this.player.getLocation()) > 25.0) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.time > 10000L) {
            final MovementHandler mh = new MovementHandler((LivingEntity)this.player, (CoreAbility)this);
            mh.stopWithDuration(0L, String.valueOf(ChatColor.YELLOW) + String.valueOf(ChatColor.BOLD) + String.valueOf(ChatColor.UNDERLINE) + "* READY *");
            this.charged = true;
            this.createNewSpirals();
        }
        if (System.currentTimeMillis() - this.time > this.duration) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        if (this.charged && !this.player.isSneaking()) {
            if (this.target instanceof OfflinePlayer && this.setElement) {
                final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer((OfflinePlayer)this.target);
                if (bPlayer.hasElement(SpiritElement.DARK_SPIRIT, false)) {
                    bPlayer.addElement(SpiritElement.LIGHT_SPIRIT);
                    bPlayer.removeElement(SpiritElement.DARK_SPIRIT);
                    GeneralMethods.saveElements(bPlayer);
                    this.target.sendMessage(String.valueOf(SpiritElement.DARK_SPIRIT.getColor()) + "You are now a" + String.valueOf(ChatColor.BOLD) + String.valueOf(ChatColor.AQUA) + " LightSpirit");
                    ParticleEffect.FIREWORKS_SPARK.display(this.target.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                }
                else {
                    this.target.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 300, 2));
                    this.target.addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, 300, 2));
                    this.target.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 300, 2));
                    ParticleEffect.FIREWORKS_SPARK.display(this.target.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
                }
            }
            else if (this.target instanceof Entity) {
                this.target.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 300, 2));
                this.target.addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, 300, 2));
                this.target.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 300, 2));
                ParticleEffect.FIREWORKS_SPARK.display(this.target.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3);
            }
        }
        if (this.stage == 0) {
            if (!this.player.isSneaking()) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (this.travelLoc == null && this.getStartTime() + this.duration < System.currentTimeMillis()) {
                this.remove();
                this.bPlayer.addCooldown((Ability)this);
                this.travelLoc = this.player.getEyeLocation();
                return;
            }
            if (this.travelLoc == null) {
                ++this.ticks;
                final long chargingTime = System.currentTimeMillis() - this.getStartTime();
                this.chargeTicks = (int)(chargingTime / 25L);
                if (!this.charged) {
                    this.createSpirals();
                }
                else {
                    this.createNewSpirals();
                }
                for (int i = -180; i < 180; i += 10) {
                    this.target.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 300, 128));
                    this.target.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 300, 128));
                }
            }
        }
    }
    
    public void paralyze(final Entity entity) {
        if (entity instanceof final Creature creature) {
            creature.setTarget((LivingEntity)null);
        }
        if (entity instanceof final Player targetPlayer) {
            if (Suffocate.isChannelingSphere(targetPlayer)) {
                Suffocate.remove(targetPlayer);
            }
        }
        final MovementHandler mh = new MovementHandler((LivingEntity)entity, (CoreAbility)this);
        mh.stopWithDuration(this.duration / 1000L * 20L, String.valueOf(ChatColor.YELLOW) + "* PURIFYING *");
    }
    
    private void createSpirals() {
        if (this.hasReached) {
            final int amount = this.chargeTicks + 2;
            final double maxHeight = 4.0;
            final double distanceFromPlayer = 1.5;
            final int angle = 5 * amount + 5 * this.ticks;
            final double x = Math.cos(Math.toRadians(angle)) * 1.5;
            final double z = Math.sin(Math.toRadians(angle)) * 1.5;
            final double height = amount * 0.1 % 4.0;
            final Location displayLoc = this.target.getLocation().clone().add(x, height, z);
            final int angle2 = 5 * amount + 180 + 5 * this.ticks;
            final double x2 = Math.cos(Math.toRadians(angle2)) * 1.5;
            final double z2 = Math.sin(Math.toRadians(angle2)) * 1.5;
            final Location displayLoc2 = this.target.getLocation().clone().add(x2, height, z2);
            GeneralMethods.displayColoredParticle(displayLoc2, "42aaf4", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc, "42aaf4", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc2, "70ddff", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc, "70ddff", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc2, ParticleEffect.MOB_SPELL, "42aaf4", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc, ParticleEffect.MOB_SPELL, "42aaf4", 0.0f, 0.0f, 0.0f);
        }
    }
    
    private void createNewSpirals() {
        if (this.hasReached) {
            final int amount = this.chargeTicks + 2;
            final double maxHeight = 4.0;
            final double distanceFromPlayer = 1.5;
            final int angle = 5 * amount + 5 * this.ticks;
            final double x = Math.cos(Math.toRadians(angle)) * 1.5;
            final double z = Math.sin(Math.toRadians(angle)) * 1.5;
            final double height = amount * 0.1 % 4.0;
            final Location displayLoc = this.target.getLocation().clone().add(x, height, z);
            final int angle2 = 5 * amount + 180 + 5 * this.ticks;
            final double x2 = Math.cos(Math.toRadians(angle2)) * 1.5;
            final double z2 = Math.sin(Math.toRadians(angle2)) * 1.5;
            final Location displayLoc2 = this.target.getLocation().clone().add(x2, height, z2);
            GeneralMethods.displayColoredParticle(displayLoc2, "faff9b", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc, "faff9b", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc2, "f6ff5e", 0.0f, 0.0f, 0.0f);
            GeneralMethods.displayColoredParticle(displayLoc, "f6ff5e", 0.0f, 0.0f, 0.0f);
        }
    }
    
    public String getAuthor() {
        return "Prride";
    }
    
    public String getDescription() {
        return Main.plugin.getConfig().getString("Language.Abilities.Water.Purify.Description");
    }
    
    public String getInstructions() {
        return Main.plugin.getConfig().getString("Language.Abilities.Water.Purify.Instructions");
    }
    
    public String getVersion() {
        return Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.Water.Purify.Enabled");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    @Generated
    public void setTarget(final LivingEntity target) {
        this.target = target;
    }
    
    @Generated
    public void setStage(final byte stage) {
        this.stage = stage;
    }
    
    @Generated
    public void setTravelLoc(final Location travelLoc) {
        this.travelLoc = travelLoc;
    }
    
    @Generated
    public void setRandom(final Random random) {
        this.random = random;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setTicks(final int ticks) {
        this.ticks = ticks;
    }
    
    @Generated
    public void setChargeTicks(final int chargeTicks) {
        this.chargeTicks = chargeTicks;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setCharged(final boolean charged) {
        this.charged = charged;
    }
    
    @Generated
    public void setSetElement(final boolean setElement) {
        this.setElement = setElement;
    }
    
    @Generated
    public LivingEntity getTarget() {
        return this.target;
    }
    
    @Generated
    public byte getStage() {
        return this.stage;
    }
    
    @Generated
    public Location getTravelLoc() {
        return this.travelLoc;
    }
    
    @Generated
    public Random getRandom() {
        return this.random;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public boolean isHasReached() {
        return this.hasReached;
    }
    
    @Generated
    public int getTicks() {
        return this.ticks;
    }
    
    @Generated
    public int getChargeTicks() {
        return this.chargeTicks;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public boolean isCharged() {
        return this.charged;
    }
    
    @Generated
    public boolean isSetElement() {
        return this.setElement;
    }
    
    static {
        Purify.heldEntities = new HashSet<Integer>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.earth.SandArmorConfig;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.Location;
import com.destroystokyo.paper.ParticleBuilder;
import java.util.List;
import org.bukkit.Color;
import org.bukkit.Particle;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.Expireable;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class SandArmor extends EarthAbility implements Upgradeable
{
    int level;
    public static final String ATTRIBUTE_ARMOR_ID = "armor";
    public static final String ATTRIBUTE_SPEED_ID = "speed";
    private final int particlesCount = 3;
    Expireable remaining;
    long cooldown;
    long duration;
    double speedMul;
    double armorMod;
    double particlesStep;
    double particlesSpread;
    
    public SandArmor(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.speedMul = -0.2;
        this.armorMod = this.getSkillConfig().getDefenseBonus(this.level);
        this.particlesStep = 0.1;
        this.particlesSpread = 0.3;
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.remaining == null) {
            this.addAttributeModifier(Attribute.GENERIC_MOVEMENT_SPEED, "speed", AttributeModifier.Operation.ADD_SCALAR, this.speedMul);
            this.addAttributeModifier(Attribute.GENERIC_ARMOR, "armor", AttributeModifier.Operation.ADD_NUMBER, this.armorMod);
            this.remaining = new Expireable(this.duration, System.currentTimeMillis());
        }
        else if (this.remaining.isExpired()) {
            this.removeModifier(Attribute.GENERIC_MOVEMENT_SPEED, "speed");
            this.removeModifier(Attribute.GENERIC_ARMOR, "armor");
            this.remove();
            return;
        }
        final ArrayList<Player> nearbyPlayers = new ArrayList<Player>(this.player.getWorld().getNearbyPlayers(this.player.getLocation(), 30.0));
        final ThreadLocalRandom rand = ThreadLocalRandom.current();
        final ParticleBuilder particle = Particle.REDSTONE.builder().location(this.player.getLocation()).color(Color.fromRGB(140, 85, 0)).count(3).receivers((List)nearbyPlayers);
        nearbyPlayers.remove(this.player);
        final ParticleBuilder particleUp = Particle.REDSTONE.builder().location(this.player.getLocation()).color(Color.fromRGB(140, 85, 0)).count(3).receivers((List)nearbyPlayers);
        for (double y = 0.0; y < 2.0; y += this.particlesStep) {
            ((y > 1.0) ? particleUp : particle).offset(rand.nextDouble(this.particlesSpread), rand.nextDouble(this.particlesSpread), rand.nextDouble(this.particlesSpread)).location(this.player.getLocation().add(0.0, y, 0.0)).spawn();
        }
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    private void addAttributeModifier(final Attribute attribute, final String id, final AttributeModifier.Operation operation, final double amount) {
        final AttributeInstance attributeInstance = this.player.getAttribute(attribute);
        this.removeModifier(attribute, id);
        attributeInstance.addModifier(new AttributeModifier(this.getName() + "_" + id, amount, operation));
    }
    
    private void removeModifier(final Attribute attribute, final String id) {
        final AttributeInstance attributeInstance = this.player.getAttribute(attribute);
        final Stream filter = attributeInstance.getModifiers().stream().filter(x -> x.getName().equals(this.getName() + "_" + id));
        final AttributeInstance obj = attributeInstance;
        Objects.requireNonNull(obj);
        filter.forEach(obj::removeModifier);
    }
    
    @Override
    public SandArmorConfig getSkillConfig() {
        return SandArmorConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.H;
    }
}

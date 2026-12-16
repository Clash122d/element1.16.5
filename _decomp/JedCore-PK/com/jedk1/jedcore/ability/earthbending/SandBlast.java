// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import java.util.Optional;
import com.projectkorra.projectkorra.ability.util.Collision;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.FallingBlock;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.entity.Entity;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.block.Block;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.SandAbility;

public class SandBlast extends SandAbility implements AddonAbility
{
    private static double damage;
    private final Random rand;
    private long cooldown;
    private double sourceRange;
    private int range;
    private int maxBlasts;
    private Block source;
    private Material sourceType;
    private byte sourceData;
    private int blasts;
    private boolean blasting;
    private Vector direction;
    private TempBlock tempblock;
    private final List<Entity> affectedEntities;
    private final List<TempFallingBlock> fallingBlocks;
    
    public SandBlast(final Player player) {
        super(player);
        this.affectedEntities = new ArrayList<Entity>();
        this.fallingBlocks = new ArrayList<TempFallingBlock>();
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        final SandBlast sb = (SandBlast)getAbility(player, (Class)SandBlast.class);
        if (sb != null) {
            sb.remove();
        }
        this.setFields();
        if (this.prepare()) {
            this.start();
        }
    }
    
    public static void blastSand(final Player player) {
        final SandBlast sb = (SandBlast)getAbility(player, (Class)SandBlast.class);
        if (sb != null) {
            if (sb.blasting) {
                return;
            }
            sb.blastSand();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.SandBlast.Cooldown");
        this.sourceRange = config.getDouble("Abilities.Earth.SandBlast.SourceRange");
        this.range = config.getInt("Abilities.Earth.SandBlast.Range");
        this.maxBlasts = config.getInt("Abilities.Earth.SandBlast.MaxSandBlocks");
        SandBlast.damage = config.getDouble("Abilities.Earth.SandBlast.Damage");
    }
    
    private boolean prepare() {
        this.source = BlockSource.getEarthSourceBlock(this.player, this.sourceRange, ClickType.SHIFT_DOWN);
        if (this.source != null && isSand(this.source) && this.source.getRelative(BlockFace.UP).getType().equals((Object)Material.AIR)) {
            this.sourceType = this.source.getType();
            this.sourceData = this.source.getData();
            if (VersionUtil.isPassiveSand(this.source)) {
                VersionUtil.revertSand(this.source);
            }
            this.tempblock = TempBlockManager.createTempBlock(this.source, Material.SANDSTONE);
            return true;
        }
        return false;
    }
    
    public void progress() {
        if (!hasAbility(this.player, (Class)SandBlast.class)) {
            return;
        }
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.source.getWorld()) {
            this.remove();
            return;
        }
        if (this.blasting) {
            if (this.blasts <= this.maxBlasts) {
                this.blastSand();
                ++this.blasts;
            }
            else if (this.fallingBlocks.isEmpty()) {
                this.remove();
                return;
            }
            this.affect();
        }
    }
    
    public void remove() {
        if (this.tempblock != null) {
            this.tempblock.revertBlock();
        }
        super.remove();
    }
    
    private void blastSand() {
        if (!this.blasting) {
            this.blasting = true;
            this.direction = GeneralMethods.getDirection(this.source.getLocation().clone().add(0.0, 1.0, 0.0), VersionUtil.getTargetedLocation(this.player, this.range, new Material[0])).multiply(0.07);
            this.bPlayer.addCooldown((Ability)this);
        }
        this.tempblock.revertBlock();
        if (this.rand.nextInt(2) == 0) {
            VersionUtil.playSandbendingSound(this.source.getLocation().add(0.0, 1.0, 0.0));
        }
        double x = this.rand.nextDouble() / 10.0;
        double z = this.rand.nextDouble() / 10.0;
        x = (this.rand.nextBoolean() ? (-x) : x);
        z = (this.rand.nextBoolean() ? (-z) : z);
        this.fallingBlocks.add(new TempFallingBlock(this.source.getLocation().add(0.0, 1.0, 0.0), this.sourceType, this.sourceData, this.direction.clone().add(new Vector(x, 0.2, z)), (Ability)this));
    }
    
    public void affect() {
        final Iterator<TempFallingBlock> iterator = this.fallingBlocks.iterator();
        while (iterator.hasNext()) {
            final TempFallingBlock tfb = iterator.next();
            final FallingBlock fBlock = tfb.getFallingBlock();
            if (fBlock.isDead()) {
                tfb.remove();
                iterator.remove();
            }
            else if (GeneralMethods.isRegionProtectedFromBuild(this.player, "SandBlast", fBlock.getLocation())) {
                tfb.remove();
                iterator.remove();
            }
            else {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(fBlock.getLocation(), 1.5)) {
                    if (entity instanceof final LivingEntity le) {
                        if (entity instanceof ArmorStand) {
                            continue;
                        }
                        if (entity == this.player) {
                            continue;
                        }
                        if (this.affectedEntities.contains(entity)) {
                            continue;
                        }
                        if (entity.isDead()) {
                            continue;
                        }
                        DamageHandler.damageEntity(entity, SandBlast.damage, (Ability)this);
                        this.affectedEntities.add(entity);
                        if (le.hasPotionEffect(PotionEffectType.BLINDNESS)) {
                            le.removePotionEffect(PotionEffectType.BLINDNESS);
                        }
                        le.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 60, 1));
                    }
                }
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        return this.fallingBlocks.stream().map((Function<? super Object, ?>)TempFallingBlock::getLocation).collect((Collector<? super Object, ?, List<Location>>)Collectors.toList());
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final Location location = collision.getLocationFirst();
            final Optional<TempFallingBlock> collidedObject = this.fallingBlocks.stream().filter(temp -> temp.getLocation().equals((Object)location)).findAny();
            if (collidedObject.isPresent()) {
                this.fallingBlocks.remove(collidedObject.get());
                collidedObject.get().remove();
            }
        }
    }
    
    public String getName() {
        return "SandBlast";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.SandBlast.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.SandBlast.Enabled");
    }
}

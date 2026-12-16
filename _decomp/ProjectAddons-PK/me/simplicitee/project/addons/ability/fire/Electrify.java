// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import java.util.HashSet;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Material;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.block.Block;
import java.util.Set;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class Electrify extends LightningAbility implements AddonAbility
{
    private static final Set<Block> electrified;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Duration")
    private long duration;
    @Attribute("DamageInWater")
    private double waterdmg;
    @Attribute("Slowness")
    private int slowness;
    @Attribute("Weakness")
    private int weakness;
    private int spread;
    private Block block;
    private Location center;
    
    public Electrify(final Player player, final Block block, final boolean direct) {
        this(player, block, direct, 3);
    }
    
    public Electrify(final Player player, final Block block, final boolean direct, final int spread) {
        super(player);
        if (!ProjectAddons.instance.getConfig().getStringList("Properties.MetallicBlocks").contains(block.getType().toString()) && block.getType() != Material.WATER) {
            return;
        }
        if (Electrify.electrified.contains(block)) {
            return;
        }
        Electrify.electrified.add(block);
        this.block = block;
        this.center = block.getLocation().add(0.5, 0.5, 0.5);
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.Electrify.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.Electrify.Duration");
        this.waterdmg = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.Electrify.DamageInWater");
        this.slowness = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.Electrify.Slowness") + 1;
        this.weakness = ProjectAddons.instance.getConfig().getInt("Abilities.Fire.Electrify.Weakness") + 1;
        this.spread = spread;
        if (direct) {
            this.bPlayer.addCooldown((Ability)this);
        }
        this.start();
    }
    
    public void progress() {
        if (this.getStartTime() + this.duration <= System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (!ProjectAddons.instance.getConfig().getStringList("Properties.MetallicBlocks").contains(this.block.getType().toString()) && this.block.getType() != Material.WATER) {
            this.remove();
            return;
        }
        if (this.spread > 0) {
            final BlockFace[] faces;
            final BlockFace[] array2;
            final BlockFace[] array = array2 = (faces = new BlockFace[] { BlockFace.UP, BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST });
            for (final BlockFace face : array2) {
                final Block b = this.block.getRelative(face);
                new Electrify(this.player, b, false, this.spread - 1);
            }
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.center, 1.0)) {
            if (e instanceof LivingEntity) {
                if (this.block.getType() == Material.WATER && e.getLocation().getBlock().equals(this.block)) {
                    DamageHandler.damageEntity(e, this.waterdmg, (Ability)this);
                }
                else if (!e.getLocation().getBlock().equals(this.block.getRelative(BlockFace.UP))) {
                    continue;
                }
                final LivingEntity living = (LivingEntity)e;
                if (e instanceof final Player player) {
                    final BendingPlayer bp = BendingPlayer.getBendingPlayer(player);
                    if (bp != null && bp.canLightningbend()) {
                        continue;
                    }
                }
                living.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 10, this.slowness));
                living.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 10, this.weakness));
                living.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 10, 255));
            }
        }
        if (Math.random() < 0.15) {
            ProjectAddons.instance.getMethods().playLightningParticles(this.center, 1, 0.5, 0.5, 0.5);
            playLightningbendingSound(this.center);
        }
    }
    
    public void remove() {
        super.remove();
        new BukkitRunnable() {
            public void run() {
                Electrify.electrified.remove(Electrify.this.block);
            }
        }.runTaskLater((Plugin)ProjectAddons.instance, 80L);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Electrify";
    }
    
    public Location getLocation() {
        return this.center;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.Electrify.Enabled");
    }
    
    public String getDescription() {
        return "Electrify water and metallic blocks to slow and weaken entities! Entities in electrified water will also take damage! Lightningbenders are immune to the slowness and weakness, but still take damage in water.";
    }
    
    public String getInstructions() {
        return "Right click a block!";
    }
    
    static {
        electrified = new HashSet<Block>();
    }
}

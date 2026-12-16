// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import java.util.Iterator;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.Particle;
import me.simplicitee.project.addons.util.AnimationBuilder;
import java.util.Collection;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashMap;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.entity.FallingBlock;
import java.util.Set;
import org.bukkit.util.Vector;
import org.bukkit.block.Block;
import java.util.Map;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaSurge extends LavaAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Burn")
    private boolean burn;
    @Attribute("BurnDuration")
    private long burnTime;
    @Attribute("Speed")
    private double speed;
    @Attribute("SourceRadius")
    private double sourceRadius;
    @Attribute("SelectRange")
    private int selectRange;
    @Attribute("Blocks")
    private int maxBlocks;
    private int shotBlocks;
    private Location sourceCenter;
    private Map<Block, Boolean> source;
    private boolean shot;
    private boolean launchedAll;
    private Vector direction;
    private Set<FallingBlock> blocks;
    private Map<FallingBlock, Long> timeLived;
    
    public LavaSurge(final Player player) {
        super(player);
        if (hasAbility(player, (Class)LavaSurge.class)) {
            final LavaSurge abil = (LavaSurge)getAbility(player, (Class)LavaSurge.class);
            if (!abil.hasShot()) {
                abil.retargetSource();
            }
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.LavaSurge.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.LavaSurge.Damage");
        this.burn = ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.LavaSurge.Burn.Enabled");
        this.burnTime = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.LavaSurge.Burn.Duration");
        this.speed = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.LavaSurge.Speed");
        this.sourceRadius = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.LavaSurge.SourceRadius");
        this.selectRange = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.LavaSurge.SelectRange");
        this.maxBlocks = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.LavaSurge.MaxBlocks");
        this.shot = false;
        this.shotBlocks = 0;
        this.launchedAll = false;
        this.blocks = new HashSet<FallingBlock>();
        this.timeLived = new HashMap<FallingBlock, Long>();
        if (this.prepare()) {
            this.start();
        }
    }
    
    private boolean prepare() {
        final Block b = this.player.getTargetBlock(getTransparentMaterialSet(), this.selectRange);
        this.sourceCenter = b.getLocation().clone().add(0.5, 0.5, 0.5);
        final Set<Block> total = new HashSet<Block>();
        int count = 0;
        for (double i = 1.0; i <= this.sourceRadius && count < this.maxBlocks; i += 0.5) {
            final List<Block> list = GeneralMethods.getBlocksAroundPoint(this.sourceCenter, i);
            final Iterator<Block> iter = list.iterator();
            while (iter.hasNext()) {
                final Block b2 = iter.next();
                if (total.contains(b2)) {
                    iter.remove();
                }
                else if (!isEarthbendable(b2, this.bPlayer.canMetalbend(), true, true)) {
                    iter.remove();
                }
                else if (count >= this.maxBlocks) {
                    iter.remove();
                }
                else {
                    ++count;
                }
            }
            total.addAll(list);
        }
        if (total.isEmpty()) {
            return false;
        }
        this.source = new HashMap<Block, Boolean>();
        for (final Block block : total) {
            this.source.put(block, false);
            new AnimationBuilder(block).effect(Particle.LAVA).addStep(Material.MAGMA_BLOCK, 1000L).addDestroyTask(() -> {
                TempBlockManager.createTempBlock(block, Material.LAVA);
                this.source.put(block, true);
                return;
            }).start();
        }
        return true;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.shot) {
            if (!this.launchedAll && this.shotBlocks < this.maxBlocks) {
                final FallingBlock fb = GeneralMethods.spawnFallingBlock(this.sourceCenter.clone().add(0.0, 0.7, 0.0), Material.MAGMA_BLOCK);
                final Vector v = this.direction.clone().add(new Vector(this.randomOffset(), 0.07, this.randomOffset())).normalize().multiply(this.speed);
                fb.setMetadata("lavasurge", (MetadataValue)new FixedMetadataValue((Plugin)ProjectAddons.instance, (Object)this));
                fb.setVelocity(v);
                fb.setDropItem(false);
                this.blocks.add(fb);
                this.timeLived.put(fb, System.currentTimeMillis());
                ++this.shotBlocks;
            }
            if (this.shotBlocks >= this.maxBlocks) {
                this.launchedAll = true;
            }
            final Iterator<FallingBlock> iter = this.blocks.iterator();
            while (iter.hasNext()) {
                final FallingBlock fb2 = iter.next();
                if (fb2.isDead()) {
                    iter.remove();
                }
                else if (this.timeLived.containsKey(fb2) && this.timeLived.get(fb2) + 4000L <= System.currentTimeMillis()) {
                    iter.remove();
                    fb2.remove();
                }
                else {
                    for (final Entity e : GeneralMethods.getEntitiesAroundPoint(fb2.getLocation(), 0.7)) {
                        if (e instanceof LivingEntity) {
                            DamageHandler.damageEntity(e, this.damage, (Ability)this);
                            ((LivingEntity)e).setNoDamageTicks(0);
                            if (this.burn) {
                                e.setFireTicks((int)(this.burnTime / 1000L * 20L));
                            }
                            iter.remove();
                            fb2.remove();
                            this.timeLived.remove(fb2);
                        }
                    }
                }
            }
            if (this.blocks.isEmpty()) {
                this.remove();
            }
        }
    }
    
    public void remove() {
        super.remove();
        for (final Block b : this.source.keySet()) {
            TempBlock tb = null;
            if (TempBlockManager.isTempBlock(b)) {
                tb = TempBlockManager.getTempBlock(b);
                tb.setType(Material.AIR);
            }
            else {
                tb = TempBlockManager.createTempBlock(b, Material.AIR);
            }
            tb.setRevertTime(3000L);
        }
        this.bPlayer.addCooldown((Ability)this);
        this.source.clear();
        this.blocks.clear();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "LavaSurge";
    }
    
    public Location getLocation() {
        return null;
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
    
    public void retargetSource() {
        for (final Block b : this.source.keySet()) {
            if (TempBlockManager.isTempBlock(b)) {
                TempBlockManager.getTempBlock(b).revertBlock();
            }
        }
        this.source.clear();
        if (!this.prepare()) {
            this.remove();
        }
    }
    
    public void shoot() {
        if (this.shot) {
            return;
        }
        for (final boolean b : this.source.values()) {
            if (!b) {
                return;
            }
        }
        this.direction = this.player.getEyeLocation().getDirection().clone();
        playLavabendingSound(this.sourceCenter);
        this.shot = true;
    }
    
    public boolean hasShot() {
        return this.shot;
    }
    
    public void removeBlock(final FallingBlock fb) {
        this.blocks.remove(fb);
        fb.remove();
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.LavaSurge.Enabled");
    }
    
    public String getDescription() {
        return "Throw a surging wave of lava in the direction you are looking!";
    }
    
    public String getInstructions() {
        return "Sneak to create your lava source (or select an existing source) and click to throw the wave!";
    }
    
    private double randomOffset() {
        return (Math.random() - 0.5) / 4.0;
    }
}

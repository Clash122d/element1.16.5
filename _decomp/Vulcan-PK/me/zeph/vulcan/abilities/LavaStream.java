// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.block.Container;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaStream extends LavaAbility
{
    private final double damage;
    private final double range;
    private final double hitbox;
    private final double speed;
    private final double sourcerange;
    private final long cooldown;
    private final double radius;
    private final List<TempBlock> firedtbs;
    private Location loc;
    private Vector dir;
    private Block source;
    private State state;
    private static final MaterialSet WHITELIST_BLOCKS;
    
    public LavaStream(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.range");
        this.hitbox = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.hitbox");
        this.speed = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.speed");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaStream.cooldown");
        this.damage = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.damage");
        this.sourcerange = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.sourcerange");
        this.radius = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaStream.radius");
        this.firedtbs = new ArrayList<TempBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.getSource();
        if (this.source == null) {
            return;
        }
        this.loc = this.source.getLocation();
        this.state = State.SELECTED;
        this.loc = this.source.getLocation();
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "LavaStream";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.loc)) {
            this.remove();
            return;
        }
        if ((this.state == State.SELECTED || this.state == State.RING) && !this.player.isSneaking()) {
            this.remove();
            return;
        }
        final Location ploc = this.player.getEyeLocation();
        if (this.state == State.SELECTED) {
            this.source();
        }
        if (this.loc.distance(ploc) < this.radius && this.state.equals(State.SELECTED)) {
            this.state = State.RING;
        }
        Block block = this.loc.getBlock();
        if (block.getState() instanceof Container) {
            this.remove();
            return;
        }
        if (this.state == State.RING) {
            VectorUtils.rotateAroundAxisY(this.dir = this.loc.clone().subtract(ploc).toVector().normalize().multiply(2.5).setY(0), Math.toRadians(20.0));
            this.loc = ploc.clone().add(this.dir);
            block = this.loc.getBlock();
            if (!(block.getState() instanceof Container) && !TempBlockManager.isTempBlock(block) && LavaStream.WHITELIST_BLOCKS.contains(block)) {
                final TempBlock tb = TempBlockManager.createTempBlock(block, Material.LAVA);
                block.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
                tb.setRevertTime(500L);
            }
        }
        if (this.state == State.FIRING) {
            this.loc.add(this.dir);
            block = this.loc.getBlock();
            if (!(block.getState() instanceof Container) && LavaStream.WHITELIST_BLOCKS.contains(block)) {
                final TempBlock tb = TempBlockManager.createTempBlock(block, Material.LAVA);
                this.firedtbs.add(tb);
                block.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
                tb.setRevertTime(1000L);
            }
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.loc, this.hitbox)) {
                if (e instanceof LivingEntity && e.getUniqueId() != this.player.getUniqueId()) {
                    DamageHandler.damageEntity(e, this.damage, (Ability)this);
                    this.remove();
                }
            }
            if (block.getType().isSolid() && GeneralMethods.isSolid(block)) {
                this.state = State.CONTACT;
                this.remove();
                return;
            }
            if (this.loc.distance(ploc) > this.range) {
                this.remove();
            }
        }
    }
    
    public void onClick() {
        if (this.state != State.RING) {
            return;
        }
        this.state = State.FIRING;
        this.dir = this.player.getLocation().add(0.0, 1.0, 0.0).getDirection();
    }
    
    public void source() {
        this.dir = this.player.getLocation().add(0.0, 1.0, 0.0).subtract(this.loc).toVector().normalize();
        this.loc.add(this.dir.clone().multiply(this.speed));
        final Block block = this.loc.getBlock();
        if (block.getState() instanceof Container) {
            return;
        }
        if (!LavaStream.WHITELIST_BLOCKS.contains(block)) {
            return;
        }
        final TempBlock tb = TempBlockManager.createTempBlock(this.loc.getBlock(), Material.LAVA);
        this.loc.getBlock().setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        tb.setRevertTime(1000L);
    }
    
    public void getSource() {
        final Block block = BlockSource.getLavaSourceBlock(this.player, this.sourcerange, ClickType.SHIFT_DOWN);
        if (block == null) {
            return;
        }
        this.source = block;
    }
    
    public void remove() {
        for (final TempBlock tb : this.firedtbs) {
            tb.revertBlock();
        }
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nManipulate a stream of lava.";
    }
    
    public String getInstructions() {
        return "Tap shift once whilst facing lava to create a ring around yourself, click to fire.";
    }
    
    static {
        WHITELIST_BLOCKS = PatchConfig.extractMaterialTypes("whitelist.lavastream.blocks");
    }
    
    public enum State
    {
        SELECTED, 
        RING, 
        FIRING, 
        CONTACT;
    }
}

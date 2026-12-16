// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import com.projectkorra.projectkorra.patch.PatchConfig;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.block.Container;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaTendrilShot extends LavaAbility
{
    private final double damage;
    private final double range;
    private final double hitbox;
    private final double speed;
    private final long cooldown;
    private final long riseduration;
    private final Location loc;
    private Vector dir;
    private long starttime;
    private List<TempBlock> tbs;
    private List<TempBlock> tbsduplicate;
    private static final MaterialSet WHITELIST_BLOCKS;
    
    public LavaTendrilShot(final Player player, final Location source) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.range");
        this.hitbox = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.hitbox");
        this.speed = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.speed");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.cooldown");
        this.damage = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.damage");
        this.riseduration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaTendrilShot.riseduration");
        this.tbs = new ArrayList<TempBlock>();
        this.tbsduplicate = new ArrayList<TempBlock>();
        this.loc = source;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.dir = this.player.getEyeLocation().getDirection().normalize().subtract(new Vector(0.0, 0.2, 0.0)).normalize();
        this.starttime = System.currentTimeMillis();
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "LavaTendril";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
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
        if (this.loc.distance(this.player.getEyeLocation()) > this.range) {
            this.remove();
            return;
        }
        final long timepassed = System.currentTimeMillis() - this.starttime;
        if (timepassed < this.riseduration) {
            this.loc.add(new Vector(0.0, 0.5, 0.0));
        }
        else {
            this.loc.add(this.dir.clone().multiply(this.speed));
        }
        final Block block = this.loc.getBlock();
        if (block.getState() instanceof Container) {
            this.remove();
            return;
        }
        if (LavaTendrilShot.WHITELIST_BLOCKS.contains(block)) {
            this.tbs.add(TempBlockManager.createTempBlock(block, Material.LAVA));
            block.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.loc, this.hitbox)) {
            if (e instanceof LivingEntity && e.getUniqueId() != this.player.getUniqueId()) {
                DamageHandler.damageEntity(e, this.damage, (Ability)this);
                this.remove();
            }
        }
        this.tbsduplicate = this.tbs;
        final Iterator<TempBlock> it = this.tbsduplicate.iterator();
        while (it.hasNext()) {
            final TempBlock tb = it.next();
            if (tb.getLocation().distance(this.loc) > 4.0) {
                tb.revertBlock();
                it.remove();
            }
            if (tb.getLocation().distance(this.player.getLocation().add(0.0, 1.0, 0.0)) > this.range) {
                tb.revertBlock();
            }
        }
        this.tbs = this.tbsduplicate;
    }
    
    public void remove() {
        for (final TempBlock tb : this.tbs) {
            tb.revertBlock();
        }
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nShoot small bursts of lava at your enemies.";
    }
    
    public String getInstructions() {
        return "Tap shift at lava to select a source, click to fire. You can have multiple projectiles.";
    }
    
    static {
        WHITELIST_BLOCKS = PatchConfig.extractMaterialTypes("whitelist.lavatendril.blocks");
    }
}

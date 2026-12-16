// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.combo;

import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.earthbending.EarthDome;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthDomeOthers extends EarthAbility
{
    public Vector direction;
    public double range;
    public double maxRange;
    public Location loc;
    
    public EarthDomeOthers(final Player player) {
        super(player);
        this.range = 0.0;
        if (this.bPlayer.isOnCooldown("EarthDome")) {
            return;
        }
        this.loc = player.getLocation().clone();
        if (GeneralMethods.isRegionProtectedFromBuild(player, this.loc)) {
            return;
        }
        if (!EarthAbility.isEarthbendable(this.loc.getBlock().getRelative(BlockFace.DOWN), true, true, true)) {
            return;
        }
        this.direction = this.loc.getDirection().setY(0);
        this.maxRange = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthDome.Range");
        this.start();
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove(true);
            return;
        }
        if (this.range >= this.maxRange) {
            this.remove(true);
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.loc)) {
            this.remove(true);
            return;
        }
        ++this.range;
        this.loc.add(this.direction.normalize());
        Block top = GeneralMethods.getTopBlock(this.loc, 2);
        int attempts = 0;
        while (!this.isEarthbendable(top)) {
            if (attempts >= 20) {
                this.remove(true);
                return;
            }
            ++attempts;
            if (!this.isTransparent(top)) {
                this.remove(true);
                return;
            }
            top = top.getRelative(BlockFace.DOWN);
        }
        if (!this.isTransparent(top.getRelative(BlockFace.UP))) {
            this.remove(true);
            return;
        }
        this.loc.setY((double)(top.getY() + 1));
        ParticleEffect.CRIT.display(this.loc, 0.4f, 0.0f, 0.4f, 0.001f, 9);
        ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(this.loc.getBlock().getRelative(BlockFace.DOWN).getType()), 0.2f, 0.1f, 0.2f, 0.001f, 7, this.loc, 255.0);
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.loc, 2.0)) {
            if (entity instanceof LivingEntity) {
                if (entity.getEntityId() == this.player.getEntityId()) {
                    continue;
                }
                new EarthDome(this.player, entity.getLocation().clone().subtract(0.0, 1.0, 0.0));
                this.remove(false);
            }
        }
    }
    
    public void remove(final boolean cooldown) {
        super.remove();
        if (cooldown) {
            this.bPlayer.addCooldown("EarthDome", CoreAbility.getConfig().getLong("Abilities.Earth.EarthDome.Cooldown"));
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
        return 0L;
    }
    
    @Override
    public String getName() {
        return "EarthDome";
    }
    
    @Override
    public Location getLocation() {
        return (this.loc != null) ? this.loc : null;
    }
    
    @Override
    public boolean isHiddenAbility() {
        return true;
    }
}

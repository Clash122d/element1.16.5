// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArmsWhip;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class HighJump extends ChiAbility
{
    @Attribute("Height")
    private int height;
    @Attribute("Cooldown")
    private long cooldown;
    
    public HighJump(final Player player) {
        super(player);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        this.height = ProjectKorra.plugin.getConfig().getInt("Abilities.Chi.HighJump.Height");
        this.cooldown = ProjectKorra.plugin.getConfig().getInt("Abilities.Chi.HighJump.Cooldown");
        this.start();
    }
    
    private void jump(final Player p) {
        if (!GeneralMethods.isSolid(p.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            this.remove();
            return;
        }
        final Vector vec = p.getVelocity();
        vec.setY(this.height);
        p.setVelocity(vec);
        this.bPlayer.addCooldown(this);
    }
    
    @Override
    public void progress() {
        if (this.bPlayer.isOnCooldown(this)) {
            this.remove();
            return;
        }
        this.jump(this.player);
        final WaterArmsWhip waw = WaterArmsWhip.getGrabbedEntities().get(this.player);
        if (waw != null) {
            waw.setGrabbed(false);
        }
    }
    
    @Override
    public String getName() {
        return "HighJump";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public int getHeight() {
        return this.height;
    }
    
    @Generated
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public void setHeight(final int height) {
        this.height = height;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
}

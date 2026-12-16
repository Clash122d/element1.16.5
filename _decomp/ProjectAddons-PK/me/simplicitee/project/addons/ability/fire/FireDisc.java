// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.fire;

import org.bukkit.block.Block;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireDisc extends FireAbility implements AddonAbility
{
    @Attribute("Damage")
    private final double damage;
    @Attribute("Range")
    private final double range;
    @Attribute("DropCutBlocks")
    private final boolean drop;
    private final boolean revert;
    @Attribute("Controllable")
    private boolean control;
    @Attribute("Cooldown")
    private long cooldown;
    private double currRange;
    private Location loc;
    private Vector direction;
    
    public FireDisc(final Player player) {
        super(player);
        this.currRange = 0.0;
        this.loc = player.getEyeLocation();
        this.direction = player.getLocation().getDirection();
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.FireDisc.Damage");
        this.range = ProjectAddons.instance.getConfig().getDouble("Abilities.Fire.FireDisc.Range");
        this.control = ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.FireDisc.Controllable");
        this.revert = ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.FireDisc.RevertCutBlocks");
        this.drop = ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.FireDisc.DropCutBlocks");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Fire.FireDisc.Cooldown");
        if (this.bPlayer.isAvatarState()) {
            this.control = true;
            this.cooldown = 0L;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "FireDisc";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player == null) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.control) {
            this.direction = this.direction.add(this.player.getLocation().getDirection());
        }
        playFirebendingSound(this.loc);
        this.loc = this.loc.add(this.direction.normalize());
        if (this.currRange >= this.range) {
            this.remove();
            return;
        }
        ++this.currRange;
        if (GeneralMethods.isSolid(this.loc.getBlock())) {
            if (!this.cutBlock(this.loc.getBlock())) {
                this.remove();
                return;
            }
            final ItemStack is = new ItemStack(this.loc.getBlock().getType());
            if (this.revert) {
                TempBlockManager.createTempBlock(this.loc.getBlock(), Material.AIR);
            }
            else {
                this.loc.getBlock().setType(Material.AIR);
            }
            if (this.drop) {
                this.loc.getWorld().dropItemNaturally(this.loc, is);
            }
        }
        if (this.loc.getBlock().isLiquid()) {
            this.remove();
            return;
        }
        final Vector normal = GeneralMethods.getOrthogonalVector(this.direction, 0.0, 1.0);
        for (double r = 0.0; r < 1.0; r += 0.2) {
            for (double theta = 0.0; theta < 6.283185307179586; theta += 3.141592653589793 / (r * 12.0)) {
                final Vector ortho = GeneralMethods.getOrthogonalVector(normal, Math.toDegrees(theta), r);
                playFirebendingParticles(this.loc.clone().add(ortho), 2, 0.03f, 0.0f, 0.03f);
            }
        }
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.loc, 1.5, true)) {
            if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                DamageHandler.damageEntity(entity, this.player, this.damage, (Ability)this);
                this.remove();
            }
        }
    }
    
    public boolean cutBlock(final Block b) {
        return ProjectAddons.instance.getConfig().getStringList("Abilities.Fire.FireDisc.CuttableBlocks").contains(b.getType().toString());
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Fire.FireDisc.Enabled");
    }
    
    public String getDescription() {
        return "Throw a spinning disc of fire that can cut through some blocks or your enemies!";
    }
    
    public String getInstructions() {
        return "Left Click";
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Location;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.Item;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class ShrapnelShot extends MetalAbility implements AddonAbility
{
    @Attribute("Damage")
    private double damage;
    @Attribute("Cooldown")
    private long cooldown;
    private Item nugget;
    
    public ShrapnelShot(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown("Shrapnel")) {
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        Material m = null;
        if (player.getInventory().contains(Material.IRON_NUGGET)) {
            m = Material.IRON_NUGGET;
        }
        else {
            if (!player.getInventory().contains(Material.GOLD_NUGGET)) {
                return;
            }
            m = Material.GOLD_NUGGET;
        }
        final int slot = player.getInventory().first(m);
        final ItemStack is = player.getInventory().getItem(slot);
        is.setAmount(is.getAmount() - 1);
        player.getInventory().setItem(slot, is);
        final Location spawn = GeneralMethods.getRightSide(player.getLocation(), 0.12).add(0.0, 1.3, 0.0);
        (this.nugget = player.getWorld().dropItem(spawn, new ItemStack(m))).setPickupDelay(10);
        this.nugget.setVelocity(player.getLocation().getDirection().add(new Vector(0.0, 0.105, 0.0)).normalize().multiply(ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Shrapnel.Shot.Speed")));
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Shrapnel.Shot.Damage");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Shrapnel.Shot.Cooldown");
        this.bPlayer.addCooldown("Shrapnel", this.cooldown);
        this.start();
    }
    
    public ShrapnelShot(final Player player, final Vector direction, final double speed) {
        super(player);
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            return;
        }
        Material m = null;
        if (player.getInventory().contains(Material.IRON_NUGGET)) {
            m = Material.IRON_NUGGET;
        }
        else {
            if (!player.getInventory().contains(Material.GOLD_NUGGET)) {
                return;
            }
            m = Material.GOLD_NUGGET;
        }
        final int slot = player.getInventory().first(m);
        final ItemStack is = player.getInventory().getItem(slot);
        is.setAmount(is.getAmount() - 1);
        player.getInventory().setItem(slot, is);
        final Location spawn = GeneralMethods.getRightSide(player.getLocation(), 0.12).add(0.0, 1.3, 0.0);
        (this.nugget = player.getWorld().dropItem(spawn, new ItemStack(m))).setMetadata("shrapnel", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)0));
        this.nugget.setPickupDelay(10);
        this.nugget.setVelocity(direction.add(new Vector(0.0, 0.105, 0.0)).normalize().multiply(speed));
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Shrapnel.Shot.Damage");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Shrapnel.Shot.Cooldown");
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return (this.nugget == null) ? null : this.nugget.getLocation();
    }
    
    public String getName() {
        return "Shrapnel";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.nugget.isDead()) {
            this.remove();
            return;
        }
        if (this.nugget.isOnGround()) {
            this.remove();
            return;
        }
        ParticleEffect.CRIT.display(this.nugget.getLocation(), 0.0f, 0.0f, 0.0f, 1.0f, 1);
        this.player.getWorld().playSound(this.nugget.getLocation(), Sound.ENTITY_ARROW_HIT, 0.2f, 1.0f);
        final double dmg = this.damage * (ProjectAddons.instance.getMethods().clamp(0.5, 4.0, this.nugget.getVelocity().length()) / 4.0);
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.nugget.getLocation(), 1.5)) {
            if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                this.player.getWorld().playSound(e.getLocation(), Sound.BLOCK_ANVIL_PLACE, 0.4f, 1.0f);
                DamageHandler.damageEntity(e, dmg, (Ability)this);
                ((LivingEntity)e).setNoDamageTicks(0);
                this.nugget.remove();
                this.remove();
            }
        }
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public String getDescription() {
        return "Use your metalbending to throw nuggets of gold and iron like pieces of shrapnel, dealing damage when they hit entities. This requires that you have gold or iron nuggets in your inventory to launch!";
    }
    
    public String getInstructions() {
        return "Click to shoot a single piece of shrapnel at high velocity to the targeted location, click while sneaking to launch several shotgun-style.";
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Shrapnel.Enabled");
    }
}

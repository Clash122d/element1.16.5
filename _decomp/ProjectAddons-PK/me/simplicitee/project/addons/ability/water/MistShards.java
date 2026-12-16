// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.WaterAbility;
import lombok.Generated;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ActionBar;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class MistShards extends IceAbility implements AddonAbility, ComboAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Range")
    private double range;
    @Attribute("IcicleCount")
    private int icicleCount;
    private Set<Icicle> icicles;
    private Location cloud;
    private boolean forming;
    private boolean formed;
    
    public MistShards(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (hasAbility(player, (Class)MistShards.class)) {
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Water.MistShards.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Combos.Water.MistShards.Damage");
        this.range = ProjectAddons.instance.getConfig().getDouble("Combos.Water.MistShards.Range");
        this.icicleCount = ProjectAddons.instance.getConfig().getInt("Combos.Water.MistShards.IcicleCount");
        this.icicles = new HashSet<Icicle>();
        this.forming = true;
        this.formed = false;
        final Block source = BlockSource.getWaterSourceBlock(player, 5.0, ClickType.SHIFT_DOWN);
        if (source != null) {
            this.cloud = source.getLocation().add(0.5, 0.5, 0.5);
            this.start();
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.forming) {
            final Location target = this.player.getEyeLocation().add(0.0, 1.0, 0.0);
            this.cloud.add(GeneralMethods.getDirection(this.cloud, target).normalize().multiply(0.25));
            ParticleEffect.CLOUD.display(this.cloud, 0.04f, 0.04f, 0.04f, 1.0f, 2);
            if (this.cloud.distance(target) < 0.15) {
                this.formed = true;
                this.forming = false;
                ActionBar.sendActionBar(String.valueOf(ChatColor.DARK_AQUA) + this.icicleCount + " icicles remaining", new Player[] { this.player });
            }
        }
        if (!this.player.isSneaking() && this.formed) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.formed) {
            this.cloud = this.player.getEyeLocation().add(0.0, 1.0, 0.0);
            ParticleEffect.CLOUD.display(this.cloud, 0.3f, 0.2f, 0.3f, 1.0f, 2 * this.icicleCount);
            for (int i = 0; i < 3; ++i) {
                this.icicles.removeIf(icicle -> !icicle.advance());
            }
            if (this.icicleCount < 1 && this.icicles.isEmpty()) {
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
            }
        }
    }
    
    public void clickFunction() {
        if (this.icicleCount < 1 || !this.formed) {
            return;
        }
        final Location start = this.cloud.clone();
        final Vector direction = GeneralMethods.getDirection(start, GeneralMethods.getTargetedLocation(this.player, this.range, new Material[0]));
        start.setDirection(direction.normalize());
        this.icicles.add(new Icicle(start));
        --this.icicleCount;
        if (this.icicleCount > 0) {
            ActionBar.sendActionBar(String.valueOf(ChatColor.DARK_AQUA) + this.icicleCount + " icicles remaining", new Player[] { this.player });
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public String getName() {
        return "MistShards";
    }
    
    public Location getLocation() {
        return this.cloud;
    }
    
    public Object createNewComboInstance(final Player player) {
        return new MistShards(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("WaterManipulation", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("PhaseChange", ClickType.SHIFT_UP));
        combo.add(new ComboManager.AbilityInformation("IceBlast", ClickType.SHIFT_DOWN));
        return combo;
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
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Water.MistShards.Enabled");
    }
    
    public String getDescription() {
        return "Evaporate water into vapor and use the small cloud to fire icicles at enemies!";
    }
    
    public String getInstructions() {
        return "WaterManipulation (Hold sneak) > PhaseChange (Release sneak) > IceBlast (Hold sneak)";
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public int getIcicleCount() {
        return this.icicleCount;
    }
    
    @Generated
    public Set<Icicle> getIcicles() {
        return this.icicles;
    }
    
    @Generated
    public Location getCloud() {
        return this.cloud;
    }
    
    @Generated
    public boolean isForming() {
        return this.forming;
    }
    
    @Generated
    public boolean isFormed() {
        return this.formed;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setIcicleCount(final int icicleCount) {
        this.icicleCount = icicleCount;
    }
    
    @Generated
    public void setIcicles(final Set<Icicle> icicles) {
        this.icicles = icicles;
    }
    
    @Generated
    public void setCloud(final Location cloud) {
        this.cloud = cloud;
    }
    
    @Generated
    public void setForming(final boolean forming) {
        this.forming = forming;
    }
    
    @Generated
    public void setFormed(final boolean formed) {
        this.formed = formed;
    }
    
    private class Icicle
    {
        private final Location loc;
        private final Location start;
        
        private Icicle(final Location start) {
            this.loc = start.clone();
            this.start = start.clone();
        }
        
        public boolean advance() {
            this.loc.add(this.loc.getDirection());
            if (!this.loc.getBlock().isLiquid() && this.loc.getBlock().getType() != Material.AIR) {
                return false;
            }
            if (this.loc.distanceSquared(this.start) >= MistShards.this.range * MistShards.this.range) {
                return false;
            }
            GeneralMethods.displayColoredParticle(this.loc, "62bcc0");
            ParticleEffect.BLOCK_CRACK.display(this.loc, 1.0f, 0.0f, 0.0f, 0.0f, 5);
            WaterAbility.playIcebendingSound(this.loc);
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.loc, 0.4)) {
                if (e instanceof LivingEntity && e.getEntityId() != MistShards.this.player.getEntityId()) {
                    DamageHandler.damageEntity(e, MistShards.this.damage, (Ability)MistShards.this);
                    return false;
                }
            }
            return true;
        }
    }
}

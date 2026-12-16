// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.Random;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class LeafStorm extends PlantAbility implements ComboAbility, AddonAbility
{
    @Attribute("Radius")
    private double radius;
    @Attribute("Damage")
    private double damage;
    @Attribute("LeafCount")
    private int leaves;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("LeafSpeed")
    private double angleSpeed;
    private Set<Leaf> leafTracker;
    
    public LeafStorm(final Player player) {
        super(player);
        if (getAbility((Class)this.getClass()) == null) {
            return;
        }
        if (!hasAbility(player, (Class)PlantArmor.class)) {
            return;
        }
        final PlantArmor armor = (PlantArmor)getAbility(player, (Class)PlantArmor.class);
        final int cost = ProjectAddons.instance.getConfig().getInt("Combos.Water.LeafStorm.PlantArmorCost");
        if (!armor.damage(cost)) {
            return;
        }
        this.radius = ProjectAddons.instance.getConfig().getDouble("Combos.Water.LeafStorm.Radius");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Combos.Water.LeafStorm.Damage");
        this.leaves = ProjectAddons.instance.getConfig().getInt("Combos.Water.LeafStorm.LeafCount");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Water.LeafStorm.Cooldown");
        this.angleSpeed = ProjectAddons.instance.getConfig().getDouble("Combos.Water.LeafStorm.LeafSpeed");
        this.leafTracker = new HashSet<Leaf>();
        for (int i = 0; i < this.leaves; ++i) {
            final Location loc = player.getEyeLocation().clone();
            loc.add(0.0, Math.random() * 2.0 - 1.0, 0.0);
            final double angle = Math.random() * new Random().nextInt(360);
            final double offset = Math.random() * this.radius + 0.5;
            this.leafTracker.add(new Leaf(loc, angle, offset));
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.player.getInventory().getHeldItemSlot() != 0) {
            this.remove();
            return;
        }
        final Set<Leaf> removal = new HashSet<Leaf>();
        for (final Leaf leaf : this.leafTracker) {
            leaf.update();
            if (!leaf.getLocation().getBlock().isLiquid() && leaf.getLocation().getBlock().getType() != Material.AIR) {
                removal.add(leaf);
            }
            else {
                GeneralMethods.displayColoredParticle(leaf.getLocation(), "3D9970", 0.2f, 0.2f, 0.2f);
                for (final Entity e : leaf.getLocation().getWorld().getNearbyEntities(leaf.getLocation(), 0.5, 0.5, 0.5)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        removal.add(leaf);
                        break;
                    }
                }
            }
        }
        this.leafTracker.removeAll(removal);
        if (this.leafTracker.isEmpty()) {
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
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
        return "LeafStorm";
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
    
    public Object createNewComboInstance(final Player player) {
        return new LeafStorm(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation(String.valueOf(Element.WATER.getSubColor()) + "RazorLeaf", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation(String.valueOf(Element.WATER.getSubColor()) + "RazorLeaf", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation(String.valueOf(Element.WATER.getSubColor()) + "VineWhip", ClickType.SHIFT_DOWN));
        return combo;
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Water.LeafStorm.Enabled");
    }
    
    public String getDescription() {
        return "A combo only usable in with PlantArmor, create a whirling storm of leaves around you! Leaves disappear after hitting a block or entity, or you stop sneaking.";
    }
    
    public String getInstructions() {
        return "RazorLeaf (Double Click) > VineWhip (Hold Sneak)";
    }
    
    public class Leaf
    {
        private final double radius;
        private Location loc;
        private double y;
        private double angle;
        
        private Leaf(final Location loc, final double angle, final double radius) {
            this.loc = loc;
            this.y = loc.getY();
            this.angle = angle;
            this.radius = radius;
        }
        
        public Location getLocation() {
            return this.loc;
        }
        
        public double getAngle() {
            return this.angle;
        }
        
        public Leaf update() {
            final Location loc = LeafStorm.this.player.getEyeLocation().clone();
            final double x = this.radius * Math.cos(Math.toRadians(this.angle));
            final double z = this.radius * Math.sin(Math.toRadians(this.angle));
            loc.add(x, 0.0, z);
            loc.setY(this.y);
            this.loc = loc;
            this.angle += LeafStorm.this.angleSpeed;
            return this;
        }
    }
}

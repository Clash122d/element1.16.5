// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.earthbending.Collapse;
import org.bukkit.Material;
import java.util.List;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.earthbending.RaiseEarth;
import org.bukkit.entity.FallingBlock;
import org.bukkit.block.Block;
import org.bukkit.Location;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Bulwark extends EarthAbility implements AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("Speed")
    private double throwSpeed;
    private Set<Location> locs;
    private Set<Block> blocks;
    private Set<FallingBlock> fbs;
    private Set<RaiseEarth> parts;
    private Location start;
    private boolean launched;
    private long launchTime;
    
    public Bulwark(final Player player) {
        super(player);
        if (!player.isOnGround()) {
            return;
        }
        this.start = player.getLocation().subtract(0.0, 1.0, 0.0);
        if (!this.isEarthbendable(this.start.getBlock())) {
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Bulwark.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Bulwark.Damage");
        this.throwSpeed = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Bulwark.ThrowSpeed");
        this.locs = new HashSet<Location>();
        this.blocks = new HashSet<Block>();
        this.fbs = new HashSet<FallingBlock>();
        this.parts = new HashSet<RaiseEarth>();
        this.launchTime = 0L;
        this.launched = false;
        final Location front = this.start.clone().add(player.getLocation().getDirection().setY(0).normalize().multiply(2.5));
        final Location left = GeneralMethods.getLeftSide(this.start, 3.0);
        final Location right = GeneralMethods.getRightSide(this.start, 3.0);
        final Vector toLeft = GeneralMethods.getDirection(front, left);
        final Vector toRight = GeneralMethods.getDirection(front, right);
        this.parts.add(new RaiseEarth(player, front, 3));
        this.locs.add(front.clone());
        final double leftLength = toLeft.length() + 1.0;
        final double rightLength = toRight.length() + 1.0;
        for (double i = 0.5; i <= leftLength; i += 0.5) {
            final Vector v = toLeft.normalize().multiply(i);
            front.add(v);
            this.parts.add(new RaiseEarth(player, front, Math.min(2, (int)(leftLength - i))));
            this.locs.add(front.clone());
            front.subtract(v);
        }
        for (double i = 0.5; i <= rightLength; i += 0.5) {
            final Vector v = toRight.normalize().multiply(i);
            front.add(v);
            this.parts.add(new RaiseEarth(player, front, Math.min(2, (int)(rightLength - i))));
            this.locs.add(front.clone());
            front.subtract(v);
        }
        this.start();
    }
    
    public void progress() {
        if (!this.launched) {
            if (this.start.distance(this.player.getLocation().subtract(0.0, 1.0, 0.0)) > 1.5) {
                this.remove();
                return;
            }
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            for (final RaiseEarth re : this.parts) {
                this.blocks.addAll(re.getAffectedBlocks().values());
            }
        }
        else {
            if (this.launchTime + 3000L <= System.currentTimeMillis()) {
                this.remove();
                return;
            }
            final List<FallingBlock> removal = new ArrayList<FallingBlock>();
            for (final FallingBlock fb : this.fbs) {
                if (fb.isDead()) {
                    removal.add(fb);
                    break;
                }
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), 0.8)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(e, this.damage, (Ability)this);
                        removal.add(fb);
                        fb.remove();
                        break;
                    }
                }
            }
            for (final FallingBlock fb : removal) {
                this.fbs.remove(fb);
            }
            if (this.fbs.isEmpty()) {
                this.remove();
            }
        }
    }
    
    public void remove() {
        super.remove();
        for (final Location loc : this.locs) {
            if (loc.getBlock().getType().equals((Object)Material.AIR)) {
                loc.add(0.0, 1.0, 0.0);
            }
            new Collapse(this.player, loc);
        }
        for (final FallingBlock fb : this.fbs) {
            fb.remove();
        }
        this.fbs.clear();
        this.locs.clear();
        this.blocks.clear();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void clickFunction() {
        if (this.launched) {
            return;
        }
        this.launched = true;
        for (final Block b : this.blocks) {
            revertBlock(b);
            final FallingBlock fb = GeneralMethods.spawnFallingBlock(b.getLocation().add(0.5, 0.5, 0.5), b.getType());
            fb.setDropItem(false);
            fb.setMetadata("bulwark", (MetadataValue)new FixedMetadataValue((Plugin)ProjectAddons.instance, (Object)this));
            fb.setVelocity(this.player.getEyeLocation().getDirection().setY(0.195).normalize().multiply(this.throwSpeed));
            this.fbs.add(fb);
        }
        this.launchTime = System.currentTimeMillis();
        this.locs.clear();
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
        return "Bulwark";
    }
    
    public Location getLocation() {
        return this.start;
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
    
    public String getDescription() {
        return "Raise a shield of earth in front of you, and it lowers when you release sneak!";
    }
    
    public String getInstructions() {
        return "Hold Sneak";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Bulwark.Enabled");
    }
}

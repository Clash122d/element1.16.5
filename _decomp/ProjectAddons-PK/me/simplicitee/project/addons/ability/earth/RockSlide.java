// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.Material;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.block.Block;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.HashSet;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.entity.FallingBlock;
import java.util.Set;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class RockSlide extends EarthAbility implements AddonAbility, ComboAbility
{
    @Attribute("Speed")
    private double speed;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Damage")
    private double damage;
    @Attribute("AngularSpeed")
    private double angular;
    @Attribute("Duration")
    private long duration;
    private Vector direction;
    private Set<FallingBlock> blocks;
    private double health;
    
    public RockSlide(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        final Block b = this.getTopBlock(player.getLocation(), 1);
        if (!isEarthbendable(b, false, true, false)) {
            return;
        }
        this.blocks = new HashSet<FallingBlock>();
        this.speed = ProjectAddons.instance.getConfig().getDouble("Combos.Earth.RockSlide.Speed");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Earth.RockSlide.Cooldown");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Combos.Earth.RockSlide.Damage");
        this.direction = player.getEyeLocation().getDirection().normalize().multiply(this.speed);
        this.angular = ProjectAddons.instance.getConfig().getDouble("Combos.Earth.RockSlide.TurningSpeed");
        this.duration = ProjectAddons.instance.getConfig().getLong("Combos.Earth.RockSlide.Duration");
        this.direction.setY(0);
        this.health = player.getHealth();
        this.start();
    }
    
    public void remove() {
        super.remove();
        this.clearBlocks();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getHealth() < this.health) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.remove();
            return;
        }
        final Block b = this.getTopBlock(this.player.getLocation(), 3);
        if (b == null) {
            this.remove();
            return;
        }
        if (!isEarthbendable(b, false, true, false)) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            this.remove();
            return;
        }
        this.direction.add(this.player.getEyeLocation().getDirection().normalize().multiply(this.angular)).normalize().multiply(this.speed);
        final double wHeight = b.getY() + 2.1;
        final double pHeight = this.player.getLocation().getY();
        final double dHeight = wHeight - pHeight;
        this.direction.setY(dHeight * 0.2);
        this.player.setVelocity(this.direction);
        if (ThreadLocalRandom.current().nextInt(6) == 0) {
            playEarthbendingSound(this.player.getLocation());
        }
        this.reloadBlocks();
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 2.0)) {
            if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId() && !this.blocks.contains(e)) {
                DamageHandler.damageEntity(e, this.damage, (Ability)this);
                final Vector knock = GeneralMethods.getDirection(this.player.getLocation(), e.getLocation());
                e.setVelocity(knock);
            }
        }
    }
    
    private void clearBlocks() {
        for (final FallingBlock fb : this.blocks) {
            fb.remove();
        }
        this.blocks.clear();
    }
    
    private void reloadBlocks() {
        if (!this.blocks.isEmpty()) {
            this.clearBlocks();
        }
        for (int i = -1; i < 2; ++i) {
            for (int j = -1; j < 2; ++j) {
                Location loc = this.player.getLocation().add((double)i, 0.0, (double)j);
                final Block b = this.getTopBlock(loc, 2);
                if (b != null && isEarthbendable(b, false, true, false)) {
                    loc = b.getLocation().add(0.5, 1.1, 0.5);
                    if (loc.getBlock().getType() == Material.AIR || loc.getBlock().isLiquid()) {
                        final FallingBlock fb = GeneralMethods.spawnFallingBlock(this.offset(loc, 0.2, 0.2, 0.2), b.getType());
                        fb.setMetadata("rockslide", (MetadataValue)new FixedMetadataValue((Plugin)ProjectAddons.instance, (Object)0));
                        fb.setDropItem(false);
                        this.blocks.add(fb);
                        if (Math.random() < 0.23) {
                            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(fb.getMaterial(), (byte)0), 0.4f, 0.4f, 0.4f, 1.0f, 2, fb.getLocation(), (List)new ArrayList(Bukkit.getOnlinePlayers()));
                        }
                    }
                }
            }
        }
        if (this.blocks.size() < ProjectAddons.instance.getConfig().getInt("Combos.Earth.RockSlide.RequiredRockCount")) {
            this.remove();
        }
    }
    
    private Block getTopBlock(final Location loc, final int range) {
        Block b = GeneralMethods.getTopBlock(loc, range);
        for (int i = 0; (b.isLiquid() || b.getType() == Material.AIR) && i < range; b = b.getRelative(BlockFace.DOWN), ++i) {}
        return b;
    }
    
    private Location offset(final Location loc, final double x, final double y, final double z) {
        final double dx = Math.random() * x - x / 2.0;
        final double dy = Math.random() * y - y / 2.0;
        final double dz = Math.random() * z - z / 2.0;
        return loc.clone().add(dx, dy, dz);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "RockSlide";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public Object createNewComboInstance(final Player player) {
        return new RockSlide(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("Shockwave", ClickType.RIGHT_CLICK_BLOCK));
        combo.add(new ComboManager.AbilityInformation("EarthSmash", ClickType.SHIFT_UP));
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
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Earth.RockSlide.Enabled");
    }
    
    public String getDescription() {
        return "Slide over the earth using loose chunks of rock";
    }
    
    public String getInstructions() {
        return "Shockwave (hold sneak) > Shockwave (right click block) > EarthSmash (release sneak)";
    }
}

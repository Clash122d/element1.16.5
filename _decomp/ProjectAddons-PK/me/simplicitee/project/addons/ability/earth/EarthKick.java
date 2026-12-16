// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import java.util.HashSet;
import org.bukkit.util.Vector;
import org.bukkit.block.Block;
import java.util.Random;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import org.bukkit.Location;
import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import java.util.List;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.entity.FallingBlock;
import java.util.Set;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthKick extends EarthAbility implements AddonAbility, Listener
{
    private static final Set<FallingBlock> BLOCKS;
    @Attribute("Damage")
    public double damage;
    @Attribute("Blocks")
    public int maxBlocks;
    @Attribute("LavaMultiplier")
    public double lavaMult;
    public List<FallingBlock> kick;
    public long duration;
    
    public EarthKick(final Player player) {
        super(player);
        this.duration = 2500L;
        if (getAbility((Class)this.getClass()) == null) {
            return;
        }
        this.setFields();
        if (this.launchKick()) {
            this.bPlayer.addCooldown((Ability)this);
            this.start();
        }
    }
    
    public static boolean isBlock(final FallingBlock fb) {
        return EarthKick.BLOCKS.contains(fb);
    }
    
    public static void removeBlock(final FallingBlock fb) {
        if (isBlock(fb)) {
            EarthKick.BLOCKS.remove(fb);
            fb.remove();
        }
    }
    
    public void setFields() {
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.EarthKick.Damage");
        this.maxBlocks = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.EarthKick.MaxBlocks");
        this.lavaMult = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.EarthKick.LavaMultiplier");
        this.kick = new ArrayList<FallingBlock>();
    }
    
    public Element getElement() {
        return Element.EARTH;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public List<Location> getLocations() {
        final List<Location> locs = new ArrayList<Location>();
        for (final FallingBlock fb : this.kick) {
            locs.add(fb.getLocation());
        }
        return locs;
    }
    
    public String getName() {
        return "EarthKick";
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        final Iterator<FallingBlock> iter = this.kick.iterator();
        while (iter.hasNext()) {
            final FallingBlock fb = iter.next();
            if (fb == null || fb.isDead()) {
                EarthKick.BLOCKS.remove(fb);
                iter.remove();
            }
            else if (!EarthKick.BLOCKS.contains(fb)) {
                iter.remove();
                fb.remove();
            }
            else {
                ParticleEffect.BLOCK_CRACK.display(fb.getLocation(), 3.0f, 0.1f, 0.1f, 0.1f, 1);
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), 1.5)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(e, this.player, this.damage, (Ability)this);
                        ((LivingEntity)e).setNoDamageTicks(0);
                        iter.remove();
                        fb.remove();
                        EarthKick.BLOCKS.remove(fb);
                        break;
                    }
                }
            }
        }
        if (this.kick.isEmpty()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.duration) {
            this.remove();
        }
    }
    
    public boolean launchKick() {
        final Block b = this.player.getTargetBlock(getTransparentMaterialSet(), 3);
        Material type = b.getType();
        if (TempBlockManager.isTempBlock(b)) {
            return false;
        }
        if (!EarthAbility.isEarthbendable(b, this.bPlayer.canMetalbend(), this.bPlayer.canSandbend(), this.bPlayer.canLavabend())) {
            return false;
        }
        if (type == Material.LAVA) {
            if (!this.bPlayer.canLavabend()) {
                return false;
            }
            type = Material.MAGMA_BLOCK;
            this.damage *= this.lavaMult;
        }
        for (int i = 0; i < this.maxBlocks; ++i) {
            final FallingBlock fb = GeneralMethods.spawnFallingBlock(b.getLocation().clone().add(0.5, 1.2, 0.5), type);
            fb.setDropItem(false);
            final Location loc = this.player.getLocation().clone();
            loc.setPitch(0.0f);
            loc.setYaw(loc.getYaw() + new Random().nextInt(25) - 12.0f);
            final Vector vec = loc.getDirection();
            vec.setY(Math.max(0.3, Math.random() / 2.0));
            vec.setX(vec.getX() / 1.2);
            vec.setZ(vec.getZ() / 1.2);
            fb.setVelocity(vec);
            this.kick.add(fb);
            EarthKick.BLOCKS.add(fb);
        }
        playEarthbendingSound(this.player.getLocation());
        return true;
    }
    
    public void remove() {
        super.remove();
        for (final FallingBlock fb : this.kick) {
            fb.remove();
            EarthKick.BLOCKS.remove(fb);
        }
    }
    
    public long getCooldown() {
        return ProjectAddons.instance.getConfig().getLong("Abilities.Earth.EarthKick.Cooldown");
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
    
    public String getDescription() {
        return "Earthbenders can kick the earth in front of them and send shards flying towards their enemies.";
    }
    
    public String getInstructions() {
        return "Sneak at earth in front of you";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.EarthKick.Enabled");
    }
    
    static {
        BLOCKS = new HashSet<FallingBlock>();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Random;
import org.bukkit.Location;
import java.util.HashSet;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.entity.FallingBlock;
import java.util.Set;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Accretion extends EarthAbility implements AddonAbility
{
    @Attribute("Damage")
    private double damage;
    @Attribute("Blocks")
    private int blocks;
    @Attribute("SelectRange")
    private int selectRange;
    @Attribute("RevertTime")
    private long revertTime;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Speed")
    private double throwSpeed;
    private Set<FallingBlock> tracker;
    private Set<TempBlock> temps;
    private boolean shot;
    
    public Accretion(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        if (hasAbility(player, (Class)Accretion.class)) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.shot = false;
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Accretion.Damage");
        this.blocks = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Accretion.Blocks");
        this.selectRange = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Accretion.SelectRange");
        this.revertTime = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Accretion.RevertTime");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Accretion.Cooldown");
        this.throwSpeed = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.Accretion.ThrowSpeed");
        this.tracker = new HashSet<FallingBlock>();
        this.temps = new HashSet<TempBlock>();
        final List<Location> list = GeneralMethods.getCircle(player.getLocation(), this.selectRange, 1, false, false, 0);
        for (int i = 0; i < list.size(); ++i) {
            final Block b = GeneralMethods.getTopBlock((Location)list.get(new Random().nextInt(list.size())), 2);
            if (isAir(b.getRelative(BlockFace.UP).getType()) && !TempBlockManager.isTempBlock(b) && isEarthbendable(b, true, true, false)) {
                final Material type = b.getType();
                this.temps.add(TempBlockManager.createTempBlock(b, Material.AIR));
                final FallingBlock fb = GeneralMethods.spawnFallingBlock(b.getLocation().add(0.5, 0.5, 0.5), type);
                fb.setVelocity(new Vector(0.0, 0.8, 0.0));
                fb.setMetadata("accretion", (MetadataValue)new FixedMetadataValue((Plugin)ProjectAddons.instance, (Object)this));
                fb.setHurtEntities(false);
                fb.setDropItem(false);
                this.tracker.add(fb);
                if (this.temps.size() == this.blocks) {
                    break;
                }
            }
        }
        playEarthbendingSound(player.getLocation());
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        final Iterator<FallingBlock> iter = this.tracker.iterator();
        while (iter.hasNext()) {
            final FallingBlock fb = iter.next();
            ParticleEffect.BLOCK_CRACK.display((ParticleEffect.ParticleData)new ParticleEffect.BlockData(fb.getMaterial(), (byte)0), 1.0f, 0.1f, 0.1f, 0.1f, 1, fb.getLocation(), (List)new ArrayList(Bukkit.getOnlinePlayers()));
            if (this.shot) {
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), 1.0)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        this.entityCollision(fb, (LivingEntity)e);
                        iter.remove();
                        break;
                    }
                }
            }
        }
        if (this.tracker.isEmpty()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.getStartTime() >= 6000L) {
            for (final FallingBlock fb2 : this.tracker) {
                fb2.remove();
            }
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
        this.tracker.clear();
        for (final TempBlock tb : this.temps) {
            if (tb.getBlock().getType() == Material.AIR) {
                tb.revertBlock();
            }
        }
        this.temps.clear();
    }
    
    public void entityCollision(final FallingBlock fb, final LivingEntity entity) {
        int duration = 20;
        int amp = 1;
        if (entity.hasPotionEffect(PotionEffectType.SLOW)) {
            final PotionEffect effect = entity.getPotionEffect(PotionEffectType.SLOW);
            duration += effect.getDuration();
            amp += effect.getAmplifier();
            entity.removePotionEffect(PotionEffectType.SLOW);
        }
        entity.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, duration, amp, true, false));
        DamageHandler.damageEntity((Entity)entity, this.damage, (Ability)this);
        fb.remove();
    }
    
    public void blockCollision(final FallingBlock fb, final Block block) {
        TempBlock tb;
        if (TempBlockManager.isTempBlock(block)) {
            tb = TempBlockManager.getTempBlock(block);
            tb.setType(fb.getMaterial());
        }
        else {
            tb = TempBlockManager.createTempBlock(block, fb.getMaterial());
        }
        tb.setRevertTime(this.revertTime);
        this.temps.add(tb);
        this.tracker.remove(fb);
        fb.remove();
    }
    
    public void shoot() {
        if (this.shot) {
            return;
        }
        if (this.tracker.isEmpty()) {
            this.remove();
            return;
        }
        for (final FallingBlock fb : this.tracker) {
            Location target = null;
            final Entity e = GeneralMethods.getTargetedEntity(this.player, 30.0);
            if (e != null) {
                target = e.getLocation();
            }
            else {
                target = GeneralMethods.getTargetedLocation(this.player, 30);
            }
            fb.setVelocity(GeneralMethods.getDirection(fb.getLocation(), target).add(new Vector(0.0, 0.185, 0.0)).normalize().multiply(this.throwSpeed));
            playEarthbendingSound(fb.getLocation());
        }
        this.bPlayer.addCooldown((Ability)this);
        this.shot = true;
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
        return "Accretion";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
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
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Accretion.Enabled");
    }
    
    public String getDescription() {
        return "Slam the earth to send blocks into the air, then shoot them all towards a single point! They will build up on an enemy, damaging and slowing them down! Each block that hits adds 1 second and level of slowness.";
    }
    
    public String getInstructions() {
        return "Sneak to rise blocks, Left Click before they land to shoot!";
    }
}

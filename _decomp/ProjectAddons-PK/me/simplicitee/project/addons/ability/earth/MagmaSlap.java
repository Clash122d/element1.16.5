// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import java.util.Iterator;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import me.simplicitee.project.addons.WorldGuardManager;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.ArrayList;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.FallingBlock;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class MagmaSlap extends LavaAbility implements AddonAbility
{
    @Attribute("Offset")
    private double offset;
    @Attribute("Damage")
    private double damage;
    @Attribute("Length")
    private int maxLength;
    @Attribute("Width")
    private int width;
    @Attribute("RevertTime")
    private long revertTime;
    private int length;
    private long next;
    private long last;
    private Location start;
    private Location curr;
    private List<TempBlock> tempBlocks;
    
    public MagmaSlap(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)MagmaSlap.class)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public static boolean isBlock(final FallingBlock fb) {
        return fb.hasMetadata("magmaslap");
    }
    
    private void setFields() {
        this.offset = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.MagmaSlap.Offset");
        this.damage = ProjectAddons.instance.getConfig().getDouble("Abilities.Earth.MagmaSlap.Damage");
        this.length = 0;
        this.maxLength = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.MagmaSlap.Length");
        this.width = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.MagmaSlap.Width");
        this.next = 50L;
        this.last = 0L;
        this.revertTime = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.MagmaSlap.RevertTime");
        (this.start = this.player.getLocation().subtract(0.0, 1.0, 0.0)).setPitch(0.0f);
        this.start.add(this.start.getDirection().multiply(this.offset));
        this.curr = this.start.clone();
        this.tempBlocks = new ArrayList<TempBlock>();
    }
    
    public long getCooldown() {
        return ProjectAddons.instance.getConfig().getLong("Abilities.Earth.MagmaSlap.Cooldown");
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MagmaSlap";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.length > this.maxLength) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.last + this.next) {
            return;
        }
        this.last = System.currentTimeMillis();
        ++this.length;
        if (this.length % 4 == 0) {
            ++this.width;
        }
        for (double i = -this.width; i <= this.width; i += 0.5) {
            final Location check = this.curr.clone();
            if (i != 0.0) {
                final Vector dir = GeneralMethods.getOrthogonalVector(check.getDirection(), 90.0, i);
                check.add(dir);
            }
            this.checkBlock(check.getBlock());
        }
        this.curr.add(this.start.getDirection().normalize());
    }
    
    private void checkBlock(Block b) {
        if (TempBlockManager.isTempBlock(b) || !WorldGuardManager.canBuild(this.player, b)) {
            return;
        }
        b = GeneralMethods.getTopBlock(b.getLocation(), 2);
        if (b.getType() == Material.AIR && WorldGuardManager.canBuild(this.player, b)) {
            b.breakNaturally();
            b = b.getRelative(BlockFace.DOWN);
            if (!WorldGuardManager.canBuild(this.player, b)) {
                return;
            }
        }
        if (!isEarthbendable(b, true, true, true)) {
            return;
        }
        this.tempBlocks.add(TempBlockManager.createTempBlock(b, Material.AIR));
        final FallingBlock fb = GeneralMethods.spawnFallingBlock(b.getLocation().add(0.5, 0.7, 0.5), Material.MAGMA_BLOCK);
        fb.setVelocity(new Vector(0.0, Math.random() * 0.3, 0.0));
        fb.setDropItem(false);
        fb.setMetadata("magmaslap", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), 2.0)) {
            if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                entity.setVelocity(fb.getVelocity().multiply(2.5));
            }
        }
        this.player.getWorld().playSound(fb.getLocation(), Sound.ENTITY_CREEPER_PRIMED, 0.4f, 1.0f);
    }
    
    public void turnToTempBlock(final Block b) {
        if (TempBlockManager.isTempBlock(b) && WorldGuardManager.canBuild(this.player, b)) {
            final TempBlock tb = TempBlockManager.getTempBlock(b);
            if (this.tempBlocks.contains(tb)) {
                tb.setType(Material.MAGMA_BLOCK);
                tb.setRevertTime(this.revertTime);
            }
        }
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
        return "A simple ability in a lavabender's arsenal, this allows them to create a small wave style attack of lava that throws enemies up into the air, leaving magma in it's trail.";
    }
    
    public String getInstructions() {
        return "Click on your magmaslap bind";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.MagmaSlap.Enabled");
    }
}

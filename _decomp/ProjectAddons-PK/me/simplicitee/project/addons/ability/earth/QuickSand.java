// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Particle;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Container;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import java.util.HashSet;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Set;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class QuickSand extends EarthAbility implements AddonAbility
{
    private final Location origin;
    private final long cooldown;
    private final int radius;
    private final int duration;
    private final int maxPlayerDistance;
    private boolean formed;
    private int sandRadius;
    private long started;
    private final Set<TempBlock> tempBlocks;
    private int animationTicks;
    private int sandTicks;
    
    public QuickSand(final Player player) {
        super(player);
        this.formed = false;
        this.sandRadius = 1;
        this.started = System.currentTimeMillis();
        this.tempBlocks = new HashSet<TempBlock>();
        this.animationTicks = 1;
        this.sandTicks = 1;
        this.origin = this.player.getEyeLocation();
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.QuickSand.Cooldown");
        this.radius = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.QuickSand.Radius");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.QuickSand.Duration");
        this.maxPlayerDistance = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.QuickSand.MaxPlayerDistance");
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        if (hasAbility(player, (Class)QuickSand.class)) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.origin.getWorld()) {
            this.remove();
            return;
        }
        if (this.origin.distanceSquared(this.player.getLocation()) > this.maxPlayerDistance * this.maxPlayerDistance) {
            this.remove();
            return;
        }
        this.handleEffectAnimation();
        if (!this.formed) {
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.origin, (double)this.sandRadius)) {
                if (block.getState() instanceof Container) {
                    continue;
                }
                if (!block.getRelative(BlockFace.DOWN).getType().isSolid()) {
                    continue;
                }
                if (block.getRelative(BlockFace.UP).getType().isSolid()) {
                    continue;
                }
                if (!GeneralMethods.isBreakable(block.getType())) {
                    continue;
                }
                if (!this.isEarthbendable(block)) {
                    continue;
                }
                if (TempBlockManager.isTempBlock(block)) {
                    continue;
                }
                this.origin.getWorld().playSound(block.getLocation(), Sound.BLOCK_SAND_BREAK, 10.0f, 1.0f);
                this.tempBlocks.add(TempBlockManager.createTempBlock(block, Material.SAND));
            }
            if (this.sandRadius >= this.radius) {
                this.formed = true;
                this.started = System.currentTimeMillis();
                return;
            }
            ++this.sandRadius;
        }
        else {
            if (System.currentTimeMillis() - this.started > this.duration) {
                this.remove();
                return;
            }
            this.handleSand();
        }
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
        return "QuickSand";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        for (final TempBlock tempBlock : this.tempBlocks) {
            tempBlock.revertBlock();
        }
        super.remove();
    }
    
    private void handleEffectAnimation() {
        if (this.animationTicks >= 5) {
            this.animationTicks = 1;
            for (final TempBlock tempBlock : this.tempBlocks) {
                if (tempBlock.isReverted()) {
                    continue;
                }
                final Location upBlock = tempBlock.getBlock().getRelative(BlockFace.UP).getLocation();
                upBlock.getWorld().spawnParticle(Particle.SMOKE_NORMAL, upBlock.add(0.5, 0.0, 0.5), 1, 0.15, 0.15, 0.15, 0.0);
            }
            return;
        }
        ++this.animationTicks;
    }
    
    private void handleSand() {
        if (this.sandTicks >= 10) {
            this.sandTicks = 1;
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.origin, (double)this.radius)) {
                if (entity instanceof final LivingEntity livingEntity) {
                    if (livingEntity == this.player) {
                        continue;
                    }
                    if (!livingEntity.isOnGround()) {
                        continue;
                    }
                    final Block potentialSand = livingEntity.getLocation().getBlock().getRelative(BlockFace.DOWN);
                    final TempBlock tempBlock = TempBlockManager.getTempBlock(potentialSand);
                    if (tempBlock == null) {
                        continue;
                    }
                    if (!this.tempBlocks.contains(tempBlock)) {
                        continue;
                    }
                    PrioritizedEffectApplier.apply(livingEntity, PotionEffectType.SLOW, 50, 3, 40);
                    PrioritizedEffectApplier.apply(livingEntity, PotionEffectType.JUMP, 50, -10, 40);
                    if (!(livingEntity instanceof Player)) {
                        continue;
                    }
                    final Player currentPlayer = (Player)livingEntity;
                    this.bypassAntiCheat(currentPlayer);
                }
            }
            return;
        }
        ++this.sandTicks;
    }
    
    private void bypassAntiCheat(final Player player) {
        ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
            if (!event.getPlayer().equals(player)) {
                return false;
            }
            else {
                final String check = event.getCheck().getName();
                return check.equals("flight") || check.equals("speed");
            }
        });
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.HashMap;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Arrow;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.util.function.Predicate;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.MovementHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.Location;
import java.util.Map;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthGrab extends EarthAbility
{
    private static final Map<Location, EarthGrab> ABILITY_MAP;
    private static final Set<Material> CROPS;
    private LivingEntity target;
    private long cooldown;
    private long lastHit;
    private long interval;
    private double range;
    private double dragSpeed;
    private double trapHP;
    private double trappedHP;
    private double damageThreshold;
    private GrabMode mode;
    private boolean initiated;
    private MovementHandler mHandler;
    private Location origin;
    private Vector direction;
    private Location trapLocation;
    private Predicate<VulcanFlagEvent> predicateAntiCheatBypass;
    
    public EarthGrab(final Player player, final GrabMode mode) {
        super(player);
        this.lastHit = 0L;
        this.initiated = false;
        if (CoreAbility.hasAbility(player, EarthGrab.class)) {
            CoreAbility.getAbility(player, EarthGrab.class).remove();
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        if (!this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            return;
        }
        this.mode = mode;
        this.setFields();
        this.start();
    }
    
    public static List<EarthGrab> getAbilitiesByHitLocation(final Location location) {
        final List<EarthGrab> result = new ArrayList<EarthGrab>();
        for (final Map.Entry<Location, EarthGrab> entry : EarthGrab.ABILITY_MAP.entrySet()) {
            final Location earthGrabLoc = entry.getKey();
            if (!earthGrabLoc.getWorld().equals(location.getWorld())) {
                continue;
            }
            if (earthGrabLoc.distance(location) > 0.3) {
                continue;
            }
            result.add(entry.getValue());
        }
        return result;
    }
    
    private void setFields() {
        this.range = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthGrab.Range");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.EarthGrab.Cooldown");
        this.dragSpeed = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthGrab.DragSpeed");
        this.interval = CoreAbility.getConfig().getLong("Abilities.Earth.EarthGrab.TrapHitInterval");
        this.trapHP = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthGrab.TrapHP");
        this.damageThreshold = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthGrab.DamageThreshold");
        this.origin = this.player.getLocation().clone();
        this.direction = this.player.getLocation().getDirection().setY(0).normalize();
        this.trapLocation = null;
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.target != null) {
            final LivingEntity target = this.target;
            if (target instanceof final Player pt) {
                if (!pt.isOnline()) {
                    this.remove();
                    return;
                }
            }
            if (this.target.isDead()) {
                this.remove();
                return;
            }
        }
        switch (this.mode) {
            case PROJECTING: {
                this.project();
                break;
            }
            case TRAP: {
                this.trap();
                break;
            }
            case DRAG: {
                this.drag();
                break;
            }
        }
    }
    
    public void project() {
        this.origin = this.origin.add(this.direction);
        Block top = GeneralMethods.getTopBlock(this.origin, 2);
        if (this.origin.distance(this.player.getLocation()) > this.range) {
            this.remove();
            return;
        }
        if (!this.isTransparent(top.getRelative(BlockFace.UP))) {
            this.remove();
            return;
        }
        if (top.getType() == Material.FIRE) {
            top.setType(Material.AIR);
        }
        int attempts = 0;
        while (!this.isEarthbendable(top)) {
            if (attempts >= 20) {
                this.remove();
                return;
            }
            ++attempts;
            if (!this.isTransparent(top)) {
                this.remove();
                return;
            }
            top = top.getRelative(BlockFace.DOWN);
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.origin)) {
            this.remove();
            return;
        }
        this.origin.setY((double)(top.getY() + 1));
        ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(this.origin.getBlock().getRelative(BlockFace.DOWN).getType()), 0.2f, 0.5f, 0.2f, 0.0f, 27, this.origin, 256.0);
        EarthAbility.playEarthbendingSound(this.origin);
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.origin, 1.0)) {
            if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && this.isEarthbendable(entity.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
                if (entity instanceof Player && BendingPlayer.getBendingPlayer((Player)entity) != null && CoreAbility.hasAbility((Player)entity, AvatarState.class)) {
                    continue;
                }
                this.target = (LivingEntity)entity;
                this.trappedHP = this.target.getHealth();
                this.mode = GrabMode.TRAP;
                this.origin = this.target.getLocation().clone();
            }
        }
    }
    
    public void trap() {
        if (!this.initiated) {
            final Material m = this.target.getLocation().getBlock().getRelative(BlockFace.DOWN).getType();
            if (this.trapLocation == null) {
                this.trapLocation = this.target.getLocation();
            }
            EarthGrab.ABILITY_MAP.put(this.trapLocation, this);
            TempBlockManager.createTempBlock(this.target.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock(), this.target.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock().getType());
            this.bypassAntiCheat((Entity)this.target);
            (this.mHandler = new MovementHandler(this.target, this)).stop(String.valueOf(Element.EARTH.getColor()) + "§a* §a§l\u0412\u044b \u0432 \u043b\u043e\u0432\u0443\u0448\u043a\u0435! §6\u041a\u043b\u0438\u043a\u0430\u0439\u0442\u0435 \u0441\u043d\u0438\u0437\u0443 \u043f\u043e \u043d\u0435\u0439 \u041f\u041a\u041c \u0447\u0442\u043e\u0431\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c\u0441\u044f! §a*");
            EarthAbility.playEarthbendingSound(this.target.getLocation());
            this.initiated = true;
        }
        ParticleEffect.BLOCK_DUST.display(new ParticleEffect.BlockData(this.target.getLocation().getBlock().getRelative(BlockFace.DOWN).getType()), 0.3f, 0.6f, 0.3f, 0.0f, 36, this.target.getLocation(), 256.0);
        if (!this.isEarthbendable(this.target.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            this.remove();
            return;
        }
        if (this.trappedHP - this.target.getHealth() >= this.damageThreshold) {
            this.remove();
            return;
        }
        if (this.trapHP <= 0.0) {
            this.remove();
            return;
        }
        if (this.player.getLocation().distance(this.target.getLocation()) > this.range) {
            this.remove();
            return;
        }
        if (!GeneralMethods.isSolid(this.target.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            this.remove();
            return;
        }
        if (GeneralMethods.isSolid(this.target.getLocation().getBlock())) {
            this.remove();
        }
    }
    
    public void drag() {
        if (!this.player.isOnGround()) {
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, this.player.getLocation())) {
            this.remove();
            return;
        }
        for (final Location l : GeneralMethods.getCircle(this.player.getLocation(), (int)Math.floor(this.range), 2, false, false, 0)) {
            if (!EarthGrab.CROPS.contains(l.getBlock().getType())) {
                continue;
            }
            final Block b = l.getBlock();
            if (b.getData() != 7 && b.getType() != Material.MELON && b.getType() != Material.PUMPKIN) {
                continue;
            }
            b.breakNaturally();
        }
        final List<Entity> entities = GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.range);
        if (entities.isEmpty()) {
            this.remove();
            return;
        }
        for (Entity entity : entities) {
            if (!ElementalAbility.isEarth(entity.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock()) && this.bPlayer.canSandbend() && !ElementalAbility.isSand(entity.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock()) && entity.getLocation().clone().subtract(0.0, 1.0, 0.0).getBlock().getType() != Material.FARMLAND) {
                continue;
            }
            if (entity instanceof Arrow) {
                final Location i = entity.getLocation();
                entity.remove();
                entity = (Entity)i.getWorld().dropItem(i, new ItemStack(Material.ARROW, 1));
            }
            else if (!(entity instanceof Item)) {
                continue;
            }
            final Block b2 = entity.getLocation().getBlock().getRelative(BlockFace.DOWN);
            entity.setVelocity(GeneralMethods.getDirection(entity.getLocation(), this.player.getLocation()).normalize().multiply(this.dragSpeed));
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(b2.getType()), 0.0f, 0.0f, 0.0f, 0.0f, 1, entity.getLocation(), 256.0);
            EarthAbility.playEarthbendingSound(entity.getLocation());
        }
    }
    
    public void damageTrap() {
        if (System.currentTimeMillis() >= this.lastHit + this.interval) {
            --this.trapHP;
            this.lastHit = System.currentTimeMillis();
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.target.getLocation().getBlock().getRelative(BlockFace.DOWN).getType()), 0.1f, 0.5f, 0.1f, 0.0f, 17, this.target.getLocation().clone().add(0.0, 1.0, 0.0), 256.0);
            EarthAbility.playEarthbendingSound(this.target.getLocation());
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.mode == GrabMode.TRAP) {
            this.bPlayer.addCooldown(this);
            this.mHandler.reset();
            EarthGrab.ABILITY_MAP.remove(this.trapLocation, this);
        }
        this.bPlayer.addCooldown(this);
        this.removeBypassAntiCheat();
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "EarthGrab";
    }
    
    @Override
    public Location getLocation() {
        return (this.target == null) ? null : this.target.getLocation();
    }
    
    public GrabMode getMode() {
        return this.mode;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public LivingEntity getTarget() {
        return this.target;
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player player) {
            this.predicateAntiCheatBypass = (event -> {
                if (!event.getPlayer().equals(player)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("velocity");
                }
            });
            ProjectKorra.vulcanBypassManager.applyBypass(this.predicateAntiCheatBypass);
        }
    }
    
    private void removeBypassAntiCheat() {
        if (this.predicateAntiCheatBypass == null) {
            return;
        }
        ProjectKorra.vulcanBypassManager.removeBypass(this.predicateAntiCheatBypass);
    }
    
    static {
        ABILITY_MAP = new HashMap<Location, EarthGrab>();
        CROPS = new HashSet<Material>(Arrays.asList(Material.BEETROOTS, Material.CARROT, Material.POTATO, Material.SUGAR_CANE, Material.MELON, Material.PUMPKIN));
    }
    
    public enum GrabMode
    {
        TRAP, 
        DRAG, 
        PROJECTING;
    }
}

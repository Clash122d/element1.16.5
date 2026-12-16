// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyhole;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.inventory.ItemStack;
import java.util.Optional;
import ru.bd.energy.listener.Handler;
import org.bukkit.material.MaterialData;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import java.util.Comparator;
import java.util.function.Predicate;
import org.bukkit.block.Container;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.function.Consumer;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import ru.bd.energy.HeadsContainer;
import java.util.ArrayList;
import org.bukkit.util.EulerAngle;
import org.bukkit.Location;
import org.bukkit.entity.FallingBlock;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.entity.Player;
import org.bukkit.entity.ArmorStand;

public class Hole
{
    public static final double MAX_DISTANCE = 64.0;
    private final EnergyHole ability;
    private final double power;
    private final int radius;
    private final long explodeTime;
    private final ArmorStand head;
    private final Player player;
    private final Vector startDirection;
    private final int damage;
    private final List<TempBlock> tempBlocks;
    private final List<FallingBlock> fallingBlocks;
    private Location location;
    private EulerAngle rotation;
    private long ticks;
    private boolean isStopped;
    
    public Hole(final EnergyHole ability, final double power, final int radius, final Vector startDirection, final Player player, final int damage) {
        this.ability = ability;
        this.power = power;
        this.radius = radius;
        this.explodeTime = 160L;
        this.location = player.getLocation().add(0.0, 4.0, 0.0);
        this.rotation = new EulerAngle(0.0, 0.0, 0.0);
        this.player = player;
        this.ticks = 0L;
        this.startDirection = startDirection;
        this.damage = damage;
        this.isStopped = false;
        this.tempBlocks = new ArrayList<TempBlock>();
        this.fallingBlocks = new ArrayList<FallingBlock>();
        HeadsContainer.add(this.head = (ArmorStand)this.location.getWorld().spawn(this.location.clone().add(0.0, -1.0, 0.0), (Class)ArmorStand.class, entity -> {
            entity.setInvulnerable(true);
            entity.getEquipment().setHelmet(this.getArmorstandHead());
            entity.setGravity(false);
            entity.setSmall(true);
            entity.setVisible(false);
            entity.setMetadata("ArmorStand", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)ability));
        }));
    }
    
    public void update() {
        if (this.isStopped) {
            return;
        }
        if (this.checkDistance()) {
            this.isStopped = true;
            this.remove();
            return;
        }
        this.setHeadPose();
        this.updateLocation();
        this.updateEntities();
        final FallingBlock fallingBlock = this.updateBlocks();
        if (fallingBlock != null) {
            this.fallingBlocks.add(fallingBlock);
        }
        if (this.explodeTime - this.ticks <= 5L) {
            if (this.explodeTime - this.ticks == 5L) {
                Methods.playSound(Sound.ENTITY_WITHER_DEATH, this.location, 4000L);
            }
            this.stop();
        }
        ++this.ticks;
    }
    
    public void stop() {
        final long radius = 6L - (this.explodeTime - this.ticks);
        Methods.getSphere((float)radius, this.location, 13, 1.5).forEach(Methods::spawnDarkPurpleParticles);
        Entity entity = null;
        this.location.getWorld().getNearbyEntities(this.location, (double)radius, (double)radius, (double)radius).stream().filter(entity -> entity instanceof LivingEntity).filter(entity -> !entity.equals(this.player) && !entity.equals(this.head)).forEach(entity -> DamageHandler.damageEntity(entity, (double)this.damage, (Ability)this.ability));
        if (this.ticks == this.explodeTime) {
            final Random rnd = new Random();
            final Iterator<Entity> iterator = this.getEntities().iterator();
            while (iterator.hasNext()) {
                entity = iterator.next();
                entity.setVelocity(new Vector(rnd.nextDouble() * 2.0 - 1.0, rnd.nextDouble(), rnd.nextDouble() * 2.0 - 1.0));
            }
            this.isStopped = true;
            this.remove();
        }
    }
    
    public boolean checkDistance() {
        final Location current = this.ability.getPlayer().getLocation();
        return this.location.getWorld() != current.getWorld() || this.location.distanceSquared(current) >= 4096.0;
    }
    
    public void remove() {
        this.head.remove();
        HeadsContainer.remove(this.head);
        this.tempBlocks.forEach(TempBlock::revertBlock);
        this.tempBlocks.clear();
        Methods.stopSound(Sound.BLOCK_PORTAL_TRIGGER);
    }
    
    public boolean isStopped() {
        return this.isStopped;
    }
    
    private void setHeadPose() {
        this.head.setHeadPose(this.rotation);
        this.rotation = this.rotation.add(Math.toRadians(10.0), Math.toRadians(15.0), Math.toRadians(7.5));
    }
    
    private void updateLocation() {
        if (this.ticks <= 20L) {
            this.location = this.location.add(this.startDirection.multiply(0.9));
            this.head.teleport(this.head.getLocation().add(this.startDirection.multiply(0.9)));
        }
    }
    
    private void updateEntities() {
        final Collection<Entity> entities = this.getEntities();
        if (!entities.isEmpty()) {
            Methods.playSound(Sound.BLOCK_PORTAL_TRIGGER, this.location);
        }
        for (final Entity entity : entities) {
            this.setVelocity(entity);
            final Location entityLocation = entity.getLocation();
            Methods.spawnDarkPurpleParticles(entityLocation);
            if (this.ticks == 140L) {
                if (!(entity instanceof LivingEntity)) {
                    continue;
                }
                for (final Location loc : Methods.getSphere(3.0f, entityLocation, 20, 2.0)) {
                    Methods.spawnDarkPurpleParticles(loc);
                }
            }
        }
        this.fallingBlocks.forEach((Consumer<? super Object>)this::setVelocity);
    }
    
    private FallingBlock updateBlocks() {
        if (this.ticks < 60L) {
            return null;
        }
        final Random rnd = new Random();
        if (rnd.nextInt(3) != 1) {
            return null;
        }
        final Block block;
        final Optional<Block> blockOptional = GeneralMethods.getBlocksAroundPoint(this.location, (double)this.radius).stream().filter(block -> !block.getType().equals((Object)Material.AIR)).filter(block -> !(block.getState() instanceof Container)).filter(Methods::isBlockCanExplode).min(Comparator.comparingDouble(o -> o.getLocation().distance(this.location)));
        if (blockOptional.isEmpty()) {
            return null;
        }
        block = blockOptional.get();
        if (TempBlockManager.isTempBlock(block) || GeneralMethods.isRegionProtectedFromBuild((Ability)this.ability, block.getLocation())) {
            return null;
        }
        final Location blockLoc = block.getLocation();
        final FallingBlock fallingBlock = blockLoc.getWorld().spawnFallingBlock(blockLoc, new MaterialData(block.getType()));
        fallingBlock.setDropItem(false);
        fallingBlock.setHurtEntities(false);
        Handler.addFallingBlock(fallingBlock);
        final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.AIR);
        this.tempBlocks.add(tempBlock);
        return fallingBlock;
    }
    
    private void setVelocity(final Entity entity) {
        final Vector direction = this.location.toVector().subtract(entity.getLocation().toVector()).normalize();
        direction.multiply(this.power);
        entity.setVelocity(entity.getVelocity().add(direction));
    }
    
    private ItemStack getArmorstandHead() {
        return Methods.getSkullByUrl("http://textures.minecraft.net/texture/6201ae1a8a04df52656f5e4813e1fbcf97877dbbfbc4268d04316d6f9f753");
    }
    
    private Collection<Entity> getEntities() {
        final Collection<Entity> foundEntities = this.location.getWorld().getNearbyEntities(this.location, (double)this.radius, (double)this.radius, (double)this.radius);
        final List<Entity> filteredEntities = new ArrayList<Entity>();
        for (final Entity entity : foundEntities) {
            if (entity == this.player) {
                continue;
            }
            if (entity == this.head) {
                continue;
            }
            if (entity instanceof FallingBlock) {
                continue;
            }
            if (entity instanceof final Player foundPlayer) {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this.ability, foundPlayer.getLocation())) {
                    continue;
                }
            }
            filteredEntities.add(entity);
        }
        return filteredEntities;
    }
}

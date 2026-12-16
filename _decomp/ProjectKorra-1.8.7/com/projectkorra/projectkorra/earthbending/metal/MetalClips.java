// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending.metal;

import java.util.Collection;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import org.bukkit.Color;
import com.destroystokyo.paper.ParticleBuilder;
import org.bukkit.Particle;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Zombie;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempArmor;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.entity.Item;
import java.util.List;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Material;
import java.util.Set;
import org.bukkit.entity.Entity;
import java.util.Map;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class MetalClips extends MetalAbility
{
    private static final Map<Entity, Integer> ENTITY_CLIPS_COUNT;
    private static final Map<Entity, MetalClips> TARGET_TO_ABILITY;
    private static final Set<Material> METAL_ITEMS;
    private boolean isBeingWorn;
    private boolean isControlling;
    private boolean canThrow;
    private boolean isMagnetized;
    private boolean canUse4Clips;
    private boolean canLoot;
    private boolean hasSnuck;
    private int metalClipsCount;
    private int abilityType;
    private int armorTime;
    private int magnetRange;
    private long armorStartTime;
    private long cooldown;
    private long shootCooldown;
    private long crushCooldown;
    private long magnetCooldown;
    private double magnetPower;
    private double range;
    private double crushDamage;
    private double damage;
    private LivingEntity targetEntity;
    private List<Item> trackedIngots;
    private static final int MAX_CLIPS_COUNT = 4;
    private static final List<Set<Vector>> SPHERES;
    
    public MetalClips(final Player player, final int abilityType) {
        super(player);
        if (CoreAbility.hasAbility(player, MetalClips.class)) {
            return;
        }
        this.abilityType = abilityType;
        this.canLoot = player.hasPermission("bending.ability.MetalClips.loot");
        this.canUse4Clips = player.hasPermission("bending.ability.MetalClips.4clips");
        this.armorTime = CoreAbility.getConfig().getInt("Abilities.Earth.MetalClips.Duration");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Earth.MetalClips.Range");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.MetalClips.Cooldown");
        this.shootCooldown = 600L;
        this.crushCooldown = CoreAbility.getConfig().getLong("Abilities.Earth.MetalClips.CrushCooldown");
        this.magnetCooldown = CoreAbility.getConfig().getLong("Abilities.Earth.MetalClips.MagnetCooldown");
        this.magnetRange = CoreAbility.getConfig().getInt("Abilities.Earth.MetalClips.MagnetRange");
        this.magnetPower = CoreAbility.getConfig().getDouble("Abilities.Earth.MetalClips.MagnetPower");
        this.crushDamage = CoreAbility.getConfig().getDouble("Abilities.Earth.MetalClips.CrushDamage");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Earth.MetalClips.Damage");
        this.canThrow = (CoreAbility.getConfig().getBoolean("Abilities.Earth.MetalClips.ThrowEnabled") && player.hasPermission("bending.ability.metalclips.throw"));
        this.trackedIngots = new ArrayList<Item>();
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.MetalClips.Cooldown");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Earth.MetalClips.Range");
            this.crushDamage = (double)CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.MetalClips.CrushDamage");
        }
        if (abilityType == 0) {
            if (!this.bPlayer.canBend(this)) {
                return;
            }
            if (!player.getInventory().containsAtLeast(new ItemStack(Material.IRON_INGOT), 1)) {
                return;
            }
            this.shootMetal();
        }
        else if (abilityType == 1) {
            if (this.bPlayer.isOnCooldown("MetalClips Magnet")) {
                return;
            }
            this.isMagnetized = true;
        }
        this.start();
    }
    
    public static boolean isControlled(final LivingEntity player) {
        return player != null && MetalClips.TARGET_TO_ABILITY.containsKey(player);
    }
    
    public static boolean isControllingEntity(final Player player) {
        final MetalClips clips = CoreAbility.getAbility(player, MetalClips.class);
        return clips != null && player.isSneaking() && clips.targetEntity != null;
    }
    
    public static Map<Entity, Integer> getEntityClipsCount() {
        return MetalClips.ENTITY_CLIPS_COUNT;
    }
    
    public static Map<Entity, MetalClips> getTargetToAbility() {
        return MetalClips.TARGET_TO_ABILITY;
    }
    
    public static boolean removeControlledEnitity(final LivingEntity entity) {
        if (entity == null) {
            return false;
        }
        for (final MetalClips metalclips : CoreAbility.getAbilities(MetalClips.class)) {
            if (metalclips.targetEntity == entity) {
                metalclips.remove();
                return true;
            }
        }
        return false;
    }
    
    public void shootMetal() {
        if (this.bPlayer.isOnCooldown("MetalClips Shoot")) {
            return;
        }
        this.bPlayer.addCooldown("MetalClips Shoot", this.shootCooldown);
        final ItemStack is = new ItemStack(Material.IRON_INGOT, 1);
        if (!this.player.getInventory().containsAtLeast(is, 1)) {
            return;
        }
        final Item item = this.player.getWorld().dropItemNaturally(this.player.getLocation().add(0.0, 1.0, 0.0), is);
        final Entity targetedEntity = GeneralMethods.getTargetedEntity(this.player, this.range);
        Vector vector;
        if (targetedEntity != null) {
            vector = GeneralMethods.getDirection(this.player.getLocation(), targetedEntity.getLocation());
        }
        else {
            vector = GeneralMethods.getDirection(this.player.getLocation(), GeneralMethods.getTargetedLocation(this.player, this.range, new Material[0]));
        }
        item.setVelocity(vector.normalize().add(new Vector(0.0, 0.1, 0.0).multiply(1.2)));
        this.trackedIngots.add(item);
        this.player.getInventory().removeItem(new ItemStack[] { is });
    }
    
    public void formArmor() {
        if (this.metalClipsCount >= 4) {
            return;
        }
        if (this.metalClipsCount == 3 && !this.canUse4Clips) {
            return;
        }
        if (this.targetEntity != null && GeneralMethods.isRegionProtectedFromBuild(this, this.targetEntity.getLocation())) {
            return;
        }
        this.metalClipsCount = ((this.metalClipsCount < 4) ? (this.metalClipsCount + 1) : 4);
        this.armorStartTime = System.currentTimeMillis();
        this.isBeingWorn = true;
    }
    
    public void resetArmor() {
        if (!this.isMagnetized) {
            this.bPlayer.addCooldown(this);
        }
        if (this.targetEntity == null || !TempArmor.hasTempArmor(this.targetEntity) || this.targetEntity.isDead()) {
            return;
        }
        TempArmor.getVisibleTempArmor(this.targetEntity).revert();
        this.dropIngots(this.targetEntity.getLocation());
        this.isBeingWorn = false;
    }
    
    public void launch() {
        if (!this.canThrow) {
            return;
        }
        if (this.targetEntity == null) {
            return;
        }
        final Location location = this.player.getLocation();
        final Location target = this.targetEntity.getLocation().clone();
        final double dx = target.getX() - location.getX();
        final double dy = target.getY() - location.getY();
        final double dz = target.getZ() - location.getZ();
        final Vector vector = new Vector(dx, dy, dz);
        vector.normalize();
        this.targetEntity.setVelocity(vector.multiply(this.metalClipsCount / 2).normalize());
        this.remove();
    }
    
    public void crush() {
        if (this.bPlayer.isOnCooldown("MetalClips Crush")) {
            return;
        }
        this.bPlayer.addCooldown("MetalClips Crush", this.crushCooldown);
        DamageHandler.damageEntity((Entity)this.targetEntity, this.player, this.crushDamage, this);
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.targetEntity != null) {
            if ((this.targetEntity instanceof Player && !((Player)this.targetEntity).isOnline()) || this.targetEntity.isDead()) {
                this.remove();
                return;
            }
            if (this.metalClipsCount > 0) {
                spawnArmor(this.targetEntity.getLocation(), this.metalClipsCount);
            }
        }
        if (this.player.isSneaking()) {
            this.hasSnuck = true;
        }
        if (!this.player.isSneaking()) {
            if (this.isMagnetized) {
                this.bPlayer.addCooldown("MetalClips Magnet", this.magnetCooldown);
                this.remove();
                return;
            }
            this.isControlling = false;
            this.isMagnetized = false;
            if (this.metalClipsCount < 4 && this.hasSnuck && this.abilityType == 0) {
                this.launch();
            }
        }
        if (this.isMagnetized) {
            if (GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.magnetRange).size() == 0) {
                this.remove();
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), this.magnetRange)) {
                final Vector vector = GeneralMethods.getDirection(entity.getLocation(), this.player.getLocation());
                final ItemStack itemInHand = this.player.getInventory().getItemInMainHand();
                if (entity instanceof Player && this.canLoot && itemInHand.getType() == Material.IRON_INGOT && itemInHand.hasItemMeta() && itemInHand.getItemMeta().getDisplayName().equalsIgnoreCase("Magnet")) {
                    final Player targetPlayer = (Player)entity;
                    if (targetPlayer.getEntityId() == this.player.getEntityId()) {
                        continue;
                    }
                    final ItemStack[] contents;
                    final ItemStack[] inventory = contents = targetPlayer.getInventory().getContents();
                    for (final ItemStack is : contents) {
                        if (is != null) {
                            if (MetalClips.METAL_ITEMS.contains(is.getType())) {
                                targetPlayer.getWorld().dropItem(targetPlayer.getLocation(), is);
                                is.setType(Material.AIR);
                                is.setAmount(0);
                            }
                        }
                    }
                    targetPlayer.getInventory().setContents(inventory);
                    final ItemStack[] armorContents;
                    final ItemStack[] armor = armorContents = targetPlayer.getInventory().getArmorContents();
                    for (final ItemStack is2 : armorContents) {
                        if (MetalClips.METAL_ITEMS.contains(is2.getType())) {
                            targetPlayer.getWorld().dropItem(targetPlayer.getLocation(), is2);
                            is2.setType(Material.AIR);
                        }
                    }
                    targetPlayer.getInventory().setArmorContents(armor);
                    if (MetalClips.METAL_ITEMS.contains(targetPlayer.getInventory().getItemInMainHand().getType())) {
                        targetPlayer.getWorld().dropItem(targetPlayer.getLocation(), targetPlayer.getEquipment().getItemInMainHand());
                        targetPlayer.getEquipment().setItemInMainHand(new ItemStack(Material.AIR, 1));
                    }
                }
                if ((entity instanceof Zombie || entity instanceof Skeleton) && this.canLoot && itemInHand.getType() == Material.IRON_INGOT && itemInHand.getItemMeta().getDisplayName().equalsIgnoreCase("Magnet")) {
                    final LivingEntity livingEntity = (LivingEntity)entity;
                    final ItemStack[] armorContents2;
                    final ItemStack[] armor2 = armorContents2 = livingEntity.getEquipment().getArmorContents();
                    for (final ItemStack istack : armorContents2) {
                        if (MetalClips.METAL_ITEMS.contains(istack.getType())) {
                            livingEntity.getWorld().dropItem(livingEntity.getLocation(), istack);
                            istack.setType(Material.AIR);
                        }
                    }
                    livingEntity.getEquipment().setArmorContents(armor2);
                    if (MetalClips.METAL_ITEMS.contains(livingEntity.getEquipment().getItemInMainHand().getType())) {
                        livingEntity.getWorld().dropItem(livingEntity.getLocation(), livingEntity.getEquipment().getItemInMainHand());
                        livingEntity.getEquipment().setItemInMainHand(new ItemStack(Material.AIR, 1));
                    }
                }
                if (entity instanceof final Item iron) {
                    if (!MetalClips.METAL_ITEMS.contains(iron.getItemStack().getType())) {
                        continue;
                    }
                    iron.setVelocity(vector.normalize().multiply(this.magnetPower).add(new Vector(0.0, 0.2, 0.0)));
                }
            }
        }
        if (this.isBeingWorn && System.currentTimeMillis() > this.armorStartTime + this.armorTime) {
            this.remove();
            return;
        }
        if (this.isControlling && this.player.isSneaking()) {
            if (this.metalClipsCount == 1) {
                Location loc;
                final Location oldLocation = loc = this.targetEntity.getLocation();
                if (this.player.getWorld().equals(oldLocation.getWorld())) {
                    loc = GeneralMethods.getTargetedLocation(this.player, (int)this.player.getLocation().distance(oldLocation));
                }
                double distance = 0.0;
                if (loc.getWorld().equals(oldLocation.getWorld())) {
                    distance = loc.distance(oldLocation);
                }
                final Vector vector2 = GeneralMethods.getDirection(this.targetEntity.getLocation(), this.player.getLocation());
                if (distance > 0.5) {
                    this.targetEntity.setVelocity(vector2.normalize().multiply(0.2));
                }
            }
            if (this.metalClipsCount == 2) {
                Location loc;
                final Location oldLocation = loc = this.targetEntity.getLocation();
                if (this.player.getWorld().equals(oldLocation.getWorld())) {
                    loc = GeneralMethods.getTargetedLocation(this.player, (int)this.player.getLocation().distance(oldLocation));
                }
                double distance = 0.0;
                if (loc.getWorld().equals(oldLocation.getWorld())) {
                    distance = loc.distance(oldLocation);
                }
                final Vector vector2 = GeneralMethods.getDirection(this.targetEntity.getLocation(), GeneralMethods.getTargetedLocation(this.player, 10));
                if (distance > 1.2) {
                    this.targetEntity.setVelocity(vector2.normalize().multiply(0.2));
                }
            }
            if (this.metalClipsCount >= 3) {
                Location loc;
                final Location oldLocation = loc = this.targetEntity.getLocation();
                if (this.player.getWorld().equals(oldLocation.getWorld())) {
                    loc = GeneralMethods.getTargetedLocation(this.player, (int)this.player.getLocation().distance(oldLocation));
                }
                double distance = 0.0;
                if (loc.getWorld().equals(oldLocation.getWorld())) {
                    distance = loc.distance(oldLocation);
                }
                final Vector vector2 = GeneralMethods.getDirection(oldLocation, GeneralMethods.getTargetedLocation(this.player, 10));
                if (distance > 1.2) {
                    this.targetEntity.setVelocity(vector2.normalize().multiply(0.5));
                }
                else {
                    this.targetEntity.setVelocity(new Vector(0, 0, 0));
                }
                this.targetEntity.setFallDistance(0.0f);
            }
        }
        for (int i = this.trackedIngots.size() - 1; i >= 0; --i) {
            final Item ii = this.trackedIngots.get(i);
            if (ii.isOnGround()) {
                this.trackedIngots.remove(i);
            }
            else if (ii.getItemStack().getType() == Material.IRON_INGOT) {
                if (GeneralMethods.getEntitiesAroundPoint(ii.getLocation(), 2.0).size() == 0) {
                    this.remove();
                    return;
                }
                for (final Entity e : GeneralMethods.getEntitiesAroundPoint(ii.getLocation(), 2.0)) {
                    if (e instanceof LivingEntity && e.getEntityId() != this.player.getEntityId()) {
                        if (e instanceof Player || e instanceof Zombie || e instanceof Skeleton) {
                            if (this.targetEntity == null) {
                                this.targetEntity = (LivingEntity)e;
                                MetalClips.TARGET_TO_ABILITY.put((Entity)this.targetEntity, this);
                                this.formArmor();
                            }
                            else if (this.targetEntity == e) {
                                this.formArmor();
                            }
                            else {
                                this.dropIngots(e.getLocation());
                                MetalClips.TARGET_TO_ABILITY.get(this.targetEntity).remove();
                            }
                        }
                        else {
                            DamageHandler.damageEntity(e, this.player, this.damage, this);
                            this.dropIngots(e.getLocation(), ii.getItemStack().getAmount());
                            this.remove();
                        }
                        ii.remove();
                        break;
                    }
                }
            }
        }
        this.removeDeadIngots();
    }
    
    public void dropIngots(final Location loc) {
        this.dropIngots(loc, (this.metalClipsCount == 0) ? 1 : this.metalClipsCount);
    }
    
    public void dropIngots(final Location loc, final int amount) {
        final Item i = this.player.getWorld().dropItem(loc, new ItemStack(Material.IRON_INGOT, amount));
        i.setPickupDelay(61);
    }
    
    public void removeDeadIngots() {
        for (int i = 0; i < this.trackedIngots.size(); ++i) {
            final Item ii = this.trackedIngots.get(i);
            if (ii.isDead()) {
                this.trackedIngots.remove(ii);
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.resetArmor();
        this.trackedIngots.clear();
        this.metalClipsCount = 0;
        if (this.targetEntity != null) {
            MetalClips.ENTITY_CLIPS_COUNT.remove(this.targetEntity);
            MetalClips.TARGET_TO_ABILITY.remove(this.targetEntity);
        }
    }
    
    @Override
    public String getName() {
        return "MetalClips";
    }
    
    @Override
    public Location getLocation() {
        if (this.targetEntity != null) {
            return this.targetEntity.getLocation();
        }
        if (this.player != null) {
            return this.player.getLocation();
        }
        return null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    public long getShootCooldown() {
        return this.shootCooldown;
    }
    
    public long getCrushCooldown() {
        return this.crushCooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isBeingWorn() {
        return this.isBeingWorn;
    }
    
    public void setBeingWorn(final boolean isBeingWorn) {
        this.isBeingWorn = isBeingWorn;
    }
    
    public boolean isControlling() {
        return this.isControlling;
    }
    
    public void setControlling(final boolean isControlling) {
        this.isControlling = isControlling;
    }
    
    public boolean isCanThrow() {
        return this.canThrow;
    }
    
    public void setCanThrow(final boolean canThrow) {
        this.canThrow = canThrow;
    }
    
    public boolean isMagnetized() {
        return this.isMagnetized;
    }
    
    public void setMagnetized(final boolean isMagnetized) {
        this.isMagnetized = isMagnetized;
    }
    
    public boolean isCanUse4Clips() {
        return this.canUse4Clips;
    }
    
    public void setCanUse4Clips(final boolean canUse4Clips) {
        this.canUse4Clips = canUse4Clips;
    }
    
    public boolean isCanLoot() {
        return this.canLoot;
    }
    
    public void setCanLoot(final boolean canLoot) {
        this.canLoot = canLoot;
    }
    
    public int getMetalClipsCount() {
        return this.metalClipsCount;
    }
    
    public void setMetalClipsCount(final int metalClipsCount) {
        this.metalClipsCount = metalClipsCount;
    }
    
    public int getAbilityType() {
        return this.abilityType;
    }
    
    public void setAbilityType(final int abilityType) {
        this.abilityType = abilityType;
    }
    
    public int getArmorTime() {
        return this.armorTime;
    }
    
    public void setArmorTime(final int armorTime) {
        this.armorTime = armorTime;
    }
    
    public double getCrushDamage() {
        return this.crushDamage;
    }
    
    public void setCrushDamage(final double crushDamage) {
        this.crushDamage = crushDamage;
    }
    
    public int getMagnetRange() {
        return this.magnetRange;
    }
    
    public void setMagnetRange(final int magnetRange) {
        this.magnetRange = magnetRange;
    }
    
    public long getArmorStartTime() {
        return this.armorStartTime;
    }
    
    public void setArmorStartTime(final long armorStartTime) {
        this.armorStartTime = armorStartTime;
    }
    
    public double getMagnetPower() {
        return this.magnetPower;
    }
    
    public void setMagnetPower(final double magnetPower) {
        this.magnetPower = magnetPower;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public LivingEntity getTargetEntity() {
        return this.targetEntity;
    }
    
    public void setTargetEntity(final LivingEntity targetEntity) {
        this.targetEntity = targetEntity;
    }
    
    public List<Item> getTrackedIngots() {
        return this.trackedIngots;
    }
    
    private static void spawnArmor(final Location location, final int count) {
        final Set<Vector> vectors = MetalClips.SPHERES.get(4 - count);
        for (final Vector vector : vectors) {
            new ParticleBuilder(Particle.REDSTONE).count(0).location(location.clone().add(vector)).color(Color.SILVER).spawn();
        }
    }
    
    private static Set<Vector> createSphere(final double halfCount) {
        final double rH = 1.2;
        final double rX = 0.65;
        final Set<Vector> loc = new HashSet<Vector>();
        for (double phi = 0.0; phi <= 3.141592653589793; phi += 0.7853981633974483) {
            double y = rH * Math.cos(phi) + 1.5;
            y = ((halfCount > 0.0) ? (y / halfCount) : y);
            for (double theta = 0.0; theta <= 6.283185307179586; theta += 0.7853981633974483) {
                final double x = rX * Math.cos(theta) * Math.sin(phi);
                final double z = rX * Math.sin(theta) * Math.sin(phi);
                loc.add(new Vector(x, y, z));
            }
        }
        return loc;
    }
    
    static {
        ENTITY_CLIPS_COUNT = new ConcurrentHashMap<Entity, Integer>();
        TARGET_TO_ABILITY = new ConcurrentHashMap<Entity, MetalClips>();
        METAL_ITEMS = new HashSet<Material>(Arrays.asList(Material.IRON_INGOT, Material.IRON_HELMET, Material.IRON_CHESTPLATE, Material.IRON_LEGGINGS, Material.IRON_BOOTS, Material.IRON_BLOCK, Material.IRON_AXE, Material.IRON_PICKAXE, Material.IRON_SWORD, Material.IRON_HOE, Material.IRON_SHOVEL, Material.IRON_DOOR));
        final List<Set<Vector>> spheres = new ArrayList<Set<Vector>>();
        for (int i = 0; i < 4; ++i) {
            spheres.add(createSphere(i + 1));
        }
        SPHERES = spheres;
    }
}

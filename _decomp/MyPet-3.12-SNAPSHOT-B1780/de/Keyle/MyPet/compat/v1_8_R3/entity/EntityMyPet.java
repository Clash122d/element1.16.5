// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import de.Keyle.MyPet.api.entity.JumpHelper;
import java.math.BigDecimal;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import de.Keyle.MyPet.api.skill.skills.Ride;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedSoundEffect;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.BlockPosition;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import java.util.Random;
import net.minecraft.server.v1_8_R3.MathHelper;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.api.player.DonateCheck;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.RideImpl;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAttachEntity;
import net.minecraft.server.v1_8_R3.Items;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.event.MyPetSitEvent;
import net.minecraft.server.v1_8_R3.DamageSource;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import java.util.Collection;
import net.minecraft.server.v1_8_R3.PotionBrewer;
import org.bukkit.Color;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import org.bukkit.entity.Item;
import de.Keyle.MyPet.api.entity.MyPetEquipment;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.ConfigItem;
import net.minecraft.server.v1_8_R3.ItemStack;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftLivingEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.BehaviorDuelTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.BehaviorFarmTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.BehaviorAggressiveTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.ControlTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.HurtByTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.target.OwnerHurtByTarget;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.RandomLookaround;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.LookAtPlayer;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.FollowOwner;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.Control;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.attack.RangedAttack;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.Sprint;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.Float;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.navigation.VanillaNavigation;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.World;
import java.lang.reflect.Field;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.Sit;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import net.minecraft.server.v1_8_R3.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.AIGoalSelector;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_8_R3.IAnimal;
import net.minecraft.server.v1_8_R3.EntityCreature;

public abstract class EntityMyPet extends EntityCreature implements IAnimal, MyPetMinecraftEntity
{
    protected AIGoalSelector petPathfinderSelector;
    protected AIGoalSelector petTargetSelector;
    protected EntityLiving target;
    protected TargetPriority targetPriority;
    protected double walkSpeed;
    protected boolean hasRider;
    protected boolean isMyPet;
    protected boolean isFlying;
    protected boolean canFly;
    protected boolean isInvisible;
    protected MyPet myPet;
    protected int jumpDelay;
    protected int idleSoundTimer;
    protected int flyCheckCounter;
    protected int sitCounter;
    protected AbstractNavigation petNavigation;
    protected Sit sitPathfinder;
    protected int donatorParticleCounter;
    protected float limitCounter;
    private static Field jump;
    
    public EntityMyPet(final World world, final MyPet myPet) {
        super(world);
        this.target = null;
        this.targetPriority = TargetPriority.None;
        this.walkSpeed = 0.30000001192092896;
        this.hasRider = false;
        this.isMyPet = false;
        this.isFlying = false;
        this.canFly = true;
        this.isInvisible = false;
        this.jumpDelay = 0;
        this.idleSoundTimer = 0;
        this.flyCheckCounter = 0;
        this.sitCounter = 0;
        this.donatorParticleCounter = 0;
        this.limitCounter = 0.0f;
        try {
            this.setSize();
            this.myPet = myPet;
            this.isMyPet = true;
            this.petPathfinderSelector = new AIGoalSelector(0);
            this.petTargetSelector = new AIGoalSelector(Configuration.Entity.SKIP_TARGET_AI_TICKS);
            this.walkSpeed = MyPetApi.getMyPetInfo().getSpeed(myPet.getPetType());
            this.petNavigation = new VanillaNavigation(this);
            this.sitPathfinder = new Sit(this);
            this.getAttributeInstance(GenericAttributes.maxHealth).setValue(2.147483647E9);
            this.setHealth((float)myPet.getHealth());
            this.updateNameTag();
            this.getAttributeInstance(GenericAttributes.MOVEMENT_SPEED).setValue(this.walkSpeed);
            this.setPathfinder();
            this.updateVisuals();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean isMyPet() {
        return this.isMyPet;
    }
    
    public void setPathfinder() {
        this.petPathfinderSelector.addGoal("Float", new Float(this));
        this.petPathfinderSelector.addGoal("Sit", this.sitPathfinder);
        this.petPathfinderSelector.addGoal("Sprint", new Sprint(this, 0.25f));
        this.petPathfinderSelector.addGoal("RangedTarget", new RangedAttack(this, -0.1f, 12.0f));
        this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.1f, this.width + 1.3, 20));
        this.petPathfinderSelector.addGoal("Control", new Control(this, 0.1f));
        this.petPathfinderSelector.addGoal("FollowOwner", new FollowOwner(this, Configuration.Entity.MYPET_FOLLOW_START_DISTANCE, 2.0f, 16.0f));
        this.petPathfinderSelector.addGoal("LookAtPlayer", new LookAtPlayer(this, 8.0f));
        this.petPathfinderSelector.addGoal("RandomLookaround", new RandomLookaround(this));
        this.petTargetSelector.addGoal("OwnerHurtByTarget", new OwnerHurtByTarget(this));
        this.petTargetSelector.addGoal("HurtByTarget", new HurtByTarget(this));
        this.petTargetSelector.addGoal("ControlTarget", new ControlTarget(this, 1.0f));
        this.petTargetSelector.addGoal("AggressiveTarget", new BehaviorAggressiveTarget(this, 15.0f));
        this.petTargetSelector.addGoal("FarmTarget", new BehaviorFarmTarget(this, 15.0f));
        this.petTargetSelector.addGoal("DuelTarget", new BehaviorDuelTarget(this, 5.0f));
    }
    
    public AbstractNavigation getPetNavigation() {
        return this.petNavigation;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public void setSize() {
        final EntitySize es = this.getClass().getAnnotation(EntitySize.class);
        if (es != null) {
            final float width = es.width();
            final float height = (es.height() == java.lang.Float.NaN) ? width : es.height();
            this.setSize(width, height);
        }
    }
    
    public float getHeadHeight() {
        float height = super.getHeadHeight();
        if (this.hasRider()) {
            ++height;
        }
        return height;
    }
    
    public boolean hasRider() {
        return this.passenger != null && this.getOwner().equals(this.passenger);
    }
    
    public void setLocation(final Location loc) {
        this.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getPitch(), loc.getYaw());
    }
    
    public AIGoalSelector getPathfinder() {
        return this.petPathfinderSelector;
    }
    
    public AIGoalSelector getTargetSelector() {
        return this.petTargetSelector;
    }
    
    public boolean hasTarget() {
        if (this.target != null) {
            if (this.target.isAlive()) {
                return true;
            }
            this.target = null;
        }
        return false;
    }
    
    public TargetPriority getTargetPriority() {
        return this.targetPriority;
    }
    
    public LivingEntity getMyPetTarget() {
        if (this.target != null) {
            if (this.target.isAlive()) {
                return (LivingEntity)this.target.getBukkitEntity();
            }
            this.target = null;
        }
        return null;
    }
    
    public void setMyPetTarget(final LivingEntity entity, final TargetPriority priority) {
        if (entity == null || entity.isDead() || entity instanceof ArmorStand || !(entity instanceof CraftLivingEntity)) {
            this.forgetTarget();
            return;
        }
        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (Entity)entity)) {
            this.forgetTarget();
            return;
        }
        if (priority.getPriority() > this.getTargetPriority().getPriority()) {
            this.target = ((CraftLivingEntity)entity).getHandle();
        }
    }
    
    public void forgetTarget() {
        this.target = null;
        this.targetPriority = TargetPriority.None;
    }
    
    public void setCustomName(final String ignored) {
        this.updateNameTag();
    }
    
    public void updateNameTag() {
        try {
            if (this.getCustomNameVisible()) {
                String prefix = Configuration.Name.Tag.PREFIX;
                String suffix = Configuration.Name.Tag.SUFFIX;
                prefix = prefix.replace("<owner>", this.getOwner().getName());
                prefix = prefix.replace("<level>", "" + this.getMyPet().getExperience().getLevel());
                suffix = suffix.replace("<owner>", this.getOwner().getName());
                suffix = suffix.replace("<level>", "" + this.getMyPet().getExperience().getLevel());
                this.setCustomNameVisible(this.getCustomNameVisible());
                String name = this.myPet.getPetName();
                if (!Permissions.has(this.getOwner(), "MyPet.command.name.color")) {
                    name = ChatColor.stripColor(name);
                }
                super.setCustomName(Util.cutString(prefix + name + suffix, 64));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public String getCustomName() {
        try {
            return this.myPet.getPetName();
        }
        catch (final Exception e) {
            return super.getCustomName();
        }
    }
    
    public boolean getCustomNameVisible() {
        return Configuration.Name.Tag.SHOW;
    }
    
    public void setCustomNameVisible(final boolean ignored) {
        super.setCustomNameVisible(Configuration.Name.Tag.SHOW);
    }
    
    public boolean canMove() {
        return !this.sitPathfinder.isSitting();
    }
    
    public double getWalkSpeed() {
        return this.walkSpeed;
    }
    
    public boolean canEat(final ItemStack itemstack) {
        final List<ConfigItem> foodList = MyPetApi.getMyPetInfo().getFood(this.myPet.getPetType());
        for (final ConfigItem foodItem : foodList) {
            if (foodItem.compare(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean canEquip() {
        return Permissions.hasExtended(this.getOwner().getPlayer(), "MyPet.extended.equip") && this.canUseItem();
    }
    
    public void dropEquipment() {
        if (this.myPet instanceof MyPetEquipment) {
            final org.bukkit.World world = this.getBukkitEntity().getWorld();
            final Location loc = this.getBukkitEntity().getLocation();
            for (final org.bukkit.inventory.ItemStack is : ((MyPetEquipment)this.myPet).getEquipment()) {
                if (is != null) {
                    final Item i = world.dropItem(loc, is);
                    if (i != null) {
                        i.setPickupDelay(10);
                    }
                }
            }
        }
    }
    
    public boolean canUseItem() {
        final MyPetInventoryActionEvent event = new MyPetInventoryActionEvent(this.myPet, MyPetInventoryActionEvent.Action.Use);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
    
    public boolean playIdleSound() {
        if (this.idleSoundTimer-- <= 0) {
            this.idleSoundTimer = 5;
            return true;
        }
        return false;
    }
    
    public void showPotionParticles(final Color color) {
        this.getDataWatcher().watch(7, (Object)color.asRGB());
    }
    
    public void hidePotionParticles() {
        int potionEffects = 0;
        if (!this.effects.isEmpty()) {
            potionEffects = PotionBrewer.a((Collection)this.effects.values());
        }
        this.getDataWatcher().watch(7, (Object)potionEffects);
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public boolean attack(final net.minecraft.server.v1_8_R3.Entity entity) {
        boolean damageEntity = false;
        try {
            final double damage = this.isMyPet() ? this.myPet.getDamage() : 0.0;
            if (entity instanceof EntityPlayer) {
                final Player victim = (Player)entity.getBukkitEntity();
                if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), victim, true)) {
                    if (this.myPet.hasTarget()) {
                        this.setGoalTarget((EntityLiving)null);
                    }
                    return false;
                }
            }
            damageEntity = entity.damageEntity(DamageSource.mobAttack((EntityLiving)this), (float)damage);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return damageEntity;
    }
    
    public void updateVisuals() {
    }
    
    public boolean toggleSitting() {
        final MyPetSitEvent sitEvent = new MyPetSitEvent(this.getMyPet(), this.sitPathfinder.isSitting() ? MyPetSitEvent.Action.Follow : MyPetSitEvent.Action.Stay);
        Bukkit.getPluginManager().callEvent((Event)sitEvent);
        if (!sitEvent.isCancelled()) {
            this.sitPathfinder.toggleSitting();
            if (this.sitPathfinder.isSitting()) {
                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Sit.Stay", this.myPet.getOwner()), this.getMyPet().getPetName()));
            }
            else {
                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Sit.Follow", this.myPet.getOwner()), this.getMyPet().getPetName()));
            }
            this.sitCounter = 0;
        }
        return !sitEvent.isCancelled();
    }
    
    public void setSitting(final boolean sitting) {
        if (this.isSitting() != sitting) {
            final MyPetSitEvent sitEvent = new MyPetSitEvent(this.getMyPet(), sitting ? MyPetSitEvent.Action.Follow : MyPetSitEvent.Action.Stay);
            Bukkit.getPluginManager().callEvent((Event)sitEvent);
            if (!sitEvent.isCancelled()) {
                this.sitPathfinder.toggleSitting();
                this.sitCounter = 0;
            }
        }
    }
    
    public boolean isSitting() {
        return this.sitPathfinder.isSitting();
    }
    
    public boolean isPersistent() {
        return false;
    }
    
    public CraftMyPet getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new CraftMyPet(this.world.getServer(), this);
        }
        return (CraftMyPet)this.bukkitEntity;
    }
    
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        new BukkitRunnable() {
            public void run() {
                final EntityPlayer player = (EntityPlayer)entityhuman;
                if (player.getBukkitEntity().isOnline()) {
                    player.updateInventory(entityhuman.defaultContainer);
                }
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (itemStack != null && itemStack.getItem() == Items.LEAD) {
            ((EntityPlayer)entityhuman).playerConnection.sendPacket((Packet)new PacketPlayOutAttachEntity(1, (net.minecraft.server.v1_8_R3.Entity)this, (net.minecraft.server.v1_8_R3.Entity)null));
        }
        if (this.isMyPet() && this.myPet.getOwner().equals(entityhuman)) {
            final Player owner = this.getOwner().getPlayer();
            if (((Configuration.Skilltree.Skill.Ride.RIDE_ITEM == null && !this.canEat(itemStack) && !owner.isSneaking()) || (Configuration.Skilltree.Skill.Ride.RIDE_ITEM != null && Configuration.Skilltree.Skill.Ride.RIDE_ITEM.compare(itemStack))) && this.myPet.getSkills().isActive(RideImpl.class) && this.canMove()) {
                if (Permissions.hasExtended(owner, "MyPet.extended.ride")) {
                    entityhuman.mount((net.minecraft.server.v1_8_R3.Entity)this);
                    return true;
                }
                this.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner()), 2000);
            }
            if (Configuration.Skilltree.Skill.CONTROL_ITEM.compare(itemStack) && this.myPet.getSkills().isActive(ControlImpl.class)) {
                return true;
            }
            if (itemStack != null) {
                if (itemStack.getItem() == Items.NAME_TAG && itemStack.hasName() && Permissions.has(this.getOwner(), "MyPet.command.name") && Permissions.hasExtended(this.getOwner(), "MyPet.extended.nametag")) {
                    final String name = itemStack.getName();
                    this.getMyPet().setPetName(name);
                    access$001(this, "-");
                    this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", this.myPet.getOwner()), name));
                    if (!entityhuman.abilities.canInstantlyBuild) {
                        final ItemStack itemStack2 = itemStack;
                        --itemStack2.count;
                    }
                    if (itemStack.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                    new BukkitRunnable() {
                        public void run() {
                            EntityMyPet.this.updateNameTag();
                        }
                    }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
                    return true;
                }
                if (this.canEat(itemStack) && this.canUseItem()) {
                    if (owner != null && !Permissions.hasExtended(owner, "MyPet.extended.feed")) {
                        return false;
                    }
                    if (this.petTargetSelector.hasGoal("DuelTarget")) {
                        final BehaviorDuelTarget duelTarget = (BehaviorDuelTarget)this.petTargetSelector.getGoal("DuelTarget");
                        if (duelTarget.getDuelOpponent() != null) {
                            return true;
                        }
                    }
                    boolean used = false;
                    double saturation = Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED;
                    if (saturation > 0.0 && this.myPet.getSaturation() < 100.0) {
                        final MyPetFeedEvent feedEvent = new MyPetFeedEvent(this.getMyPet(), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(itemStack), saturation, MyPetFeedEvent.Result.Eat);
                        Bukkit.getPluginManager().callEvent((Event)feedEvent);
                        if (!feedEvent.isCancelled()) {
                            saturation = feedEvent.getSaturation();
                            final double missingSaturation = 100.0 - this.myPet.getSaturation();
                            this.myPet.setSaturation(this.myPet.getSaturation() + saturation);
                            saturation = Math.max(0.0, saturation - missingSaturation);
                            used = true;
                        }
                    }
                    if (saturation > 0.0 && this.getHealth() < this.myPet.getMaxHealth()) {
                        final MyPetFeedEvent feedEvent = new MyPetFeedEvent(this.getMyPet(), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(itemStack), saturation, MyPetFeedEvent.Result.Heal);
                        Bukkit.getPluginManager().callEvent((Event)feedEvent);
                        if (!feedEvent.isCancelled()) {
                            saturation = feedEvent.getSaturation();
                            final float missingHealth = (float)(this.myPet.getMaxHealth() - this.getHealth());
                            this.heal(Math.min((float)saturation, missingHealth), EntityRegainHealthEvent.RegainReason.EATING);
                            used = true;
                        }
                    }
                    if (used) {
                        if (!entityhuman.abilities.canInstantlyBuild) {
                            final ItemStack itemStack3 = itemStack;
                            if (--itemStack3.count <= 0) {
                                entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                            }
                        }
                        MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, (double)this.getHeadHeight(), 0.0), ParticleCompat.HEART.get(), 0.5f, 0.5f, 0.5f, 0.5f, 5, 20);
                        return true;
                    }
                }
            }
            if (!owner.isSneaking() && !Configuration.Misc.RIGHT_CLICK_COMMAND.isEmpty()) {
                String command = Configuration.Misc.RIGHT_CLICK_COMMAND;
                command = command.replaceAll("%pet_name%", this.myPet.getPetName());
                command = command.replaceAll("%pet_owner%", this.myPet.getOwner().getName());
                command = command.replaceAll("%pet_level%", "" + this.myPet.getExperience().getLevel());
                command = command.replaceAll("%pet_status%", "" + this.myPet.getStatus().name());
                command = command.replaceAll("%pet_type%", this.myPet.getPetType().name());
                command = command.replaceAll("%pet_uuid%", this.myPet.getUUID().toString());
                command = command.replaceAll("%pet_world_group%", this.myPet.getWorldGroup());
                command = command.replaceAll("%pet_skilltree_name%", (this.myPet.getSkilltree() != null) ? this.myPet.getSkilltree().getName() : "");
                return owner.performCommand(command);
            }
        }
        else if (itemStack != null && itemStack.getItem() == Items.NAME_TAG && itemStack.hasName()) {
            access$101(this, "-");
            new BukkitRunnable() {
                public void run() {
                    EntityMyPet.this.updateNameTag();
                }
            }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
            return false;
        }
        return false;
    }
    
    public void onLivingUpdate() {
        if (this.hasRider) {
            if (!(this.passenger instanceof EntityPlayer)) {
                this.hasRider = false;
                this.S = 0.5f;
                final Location playerLoc = this.getOwner().getPlayer().getLocation();
                final Location petLoc = this.getBukkitEntity().getLocation();
                petLoc.setYaw(playerLoc.getYaw());
                petLoc.setPitch(playerLoc.getPitch());
            }
        }
        else if (this.passenger != null) {
            if (this.passenger instanceof EntityPlayer) {
                if (this.getOwner().equals(this.passenger)) {
                    this.hasRider = true;
                    this.S = 1.0f;
                    this.petTargetSelector.finish();
                    this.petPathfinderSelector.finish();
                }
                else {
                    this.passenger.mount((net.minecraft.server.v1_8_R3.Entity)null);
                }
            }
            else {
                this.passenger.mount((net.minecraft.server.v1_8_R3.Entity)null);
            }
        }
        if (this.sitPathfinder.isSitting() && this.sitCounter-- <= 0) {
            MyPetApi.getPlatformHelper().playParticleEffect(this.getOwner().getPlayer(), this.getBukkitEntity().getLocation().add(0.0, (double)(this.getHeadHeight() + 1.0f), 0.0), ParticleCompat.BARRIER.get(), 0.0f, 0.0f, 0.0f, 5.0f, 1, 32);
            this.sitCounter = 60;
        }
        final Player p = this.myPet.getOwner().getPlayer();
        if (p != null && p.isOnline() && !p.isDead()) {
            if (p.isSneaking() != this.isSneaking()) {
                this.setSneaking(!this.isSneaking());
            }
            if (Configuration.Misc.INVISIBLE_LIKE_OWNER) {
                if (!this.isInvisible && p.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                    this.isInvisible = true;
                    this.getBukkitEntity().addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, false));
                }
                else if (this.isInvisible && !p.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                    this.getBukkitEntity().removePotionEffect(PotionEffectType.INVISIBILITY);
                    this.isInvisible = false;
                }
            }
            if (!this.isInvisible() && this.getOwner().getDonationRank() != DonateCheck.DonationRank.None && this.donatorParticleCounter-- <= 0) {
                this.donatorParticleCounter = 20 + this.getRandom().nextInt(10);
                MyPetApi.getPlatformHelper().playParticleEffect(this.getBukkitEntity().getLocation().add(0.0, 1.0, 0.0), ParticleCompat.VILLAGER_HAPPY.get(), 0.4f, 0.4f, 0.4f, 0.4f, 5, 10);
            }
        }
    }
    
    public void burnFromLava() {
        if (this.getMyPet() instanceof MyPetLavaEntity) {
            return;
        }
        super.burnFromLava();
    }
    
    public void setHealth(final float f) {
        double deltaHealth = this.getHealth();
        final double maxHealth = this.myPet.getMaxHealth();
        final boolean silent = this.getAttributeInstance(GenericAttributes.maxHealth).getValue() != maxHealth;
        this.getAttributeInstance(GenericAttributes.maxHealth).setValue(maxHealth);
        this.datawatcher.watch(6, (Object)MathHelper.a(f, 0.0f, (float)maxHealth));
        final double health = this.getHealth();
        if (deltaHealth > maxHealth) {
            deltaHealth = 0.0;
        }
        else {
            deltaHealth = health - deltaHealth;
        }
        if (!silent && !Configuration.Misc.DISABLE_ALL_ACTIONBAR_MESSAGES) {
            String msg = this.myPet.getPetName() + ChatColor.RESET + ": ";
            if (health > maxHealth / 3.0 * 2.0) {
                msg += ChatColor.GREEN;
            }
            else if (health > maxHealth / 3.0) {
                msg += ChatColor.YELLOW;
            }
            else {
                msg += ChatColor.RED;
            }
            if (health > 0.0) {
                msg = msg + String.format("%1.2f", health) + ChatColor.WHITE + "/" + String.format("%1.2f", maxHealth);
                if (!this.myPet.getOwner().isHealthBarActive()) {
                    if (deltaHealth > 0.0) {
                        msg = msg + " (" + ChatColor.GREEN + "+" + String.format("%1.2f", deltaHealth) + ChatColor.RESET + ")";
                    }
                    else {
                        msg = msg + " (" + ChatColor.RED + String.format("%1.2f", deltaHealth) + ChatColor.RESET + ")";
                    }
                }
            }
            else {
                msg += Translation.getString("Name.Dead", this.getOwner());
            }
            MyPetApi.getPlatformHelper().sendMessageActionBar(this.getOwner().getPlayer(), msg);
        }
    }
    
    protected void initDatawatcher() {
    }
    
    public Random getRandom() {
        return this.random;
    }
    
    public float getSoundSpeed() {
        float pitchAddition = 0.0f;
        if (this.getMyPet() instanceof MyPetBaby && ((MyPetBaby)this.getMyPet()).isBaby()) {
            pitchAddition += 0.5f;
        }
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f + pitchAddition;
    }
    
    protected abstract String getLivingSound();
    
    protected abstract String getHurtSound();
    
    protected abstract String getDeathSound();
    
    public void playStepSound() {
    }
    
    public void playStepSound(final BlockPosition blockposition, final Block block) {
        this.playStepSound();
    }
    
    private void makeLivingSound() {
        for (int j = 0; j < this.world.players.size(); ++j) {
            final EntityPlayer entityplayer = this.world.players.get(j);
            float volume = 1.0f;
            if (MyPetApi.getPlayerManager().isMyPetPlayer((Player)entityplayer.getBukkitEntity())) {
                volume = MyPetApi.getPlayerManager().getMyPetPlayer((Player)entityplayer.getBukkitEntity()).getPetLivingSoundVolume();
            }
            final double deltaX = this.locX - entityplayer.locX;
            final double deltaY = this.locY - entityplayer.locY;
            final double deltaZ = this.locZ - entityplayer.locZ;
            final double maxDistance = (volume > 1.0f) ? (16.0f * volume) : 16.0;
            if (deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ < maxDistance * maxDistance) {
                entityplayer.playerConnection.sendPacket((Packet)new PacketPlayOutNamedSoundEffect(this.getLivingSound(), this.locX, this.locY, this.locZ, volume, this.getSoundSpeed()));
            }
        }
    }
    
    private void ride(final float motionSideways, final float motionForward, final float speedModifier) {
        if (this.V()) {
            final double locY = this.locY;
            final float speed = 0.8f;
            final float swimmSpeed = 0.02f;
            this.a(motionSideways, motionForward, swimmSpeed);
            this.move(this.motX, this.motY, this.motZ);
            this.motX *= speed;
            this.motY *= 0.800000011920929;
            this.motZ *= speed;
            this.motY -= 0.02;
            if (this.positionChanged && this.c(this.motX, this.motY + 0.6000000238418579 - this.locY + locY, this.motZ)) {
                this.motY = 0.30000001192092896;
            }
        }
        else if (this.ab()) {
            final double locY = this.locY;
            this.a(motionSideways, motionForward, 0.02f);
            this.move(this.motX, this.motY, this.motZ);
            this.motX *= 0.5;
            this.motY *= 0.5;
            this.motZ *= 0.5;
            this.motY -= 0.02;
            if (this.positionChanged && this.c(this.motX, this.motY + 0.6000000238418579 - this.locY + locY, this.motZ)) {
                this.motY = 0.30000001192092896;
            }
        }
        else {
            float friction = 0.91f;
            if (this.onGround) {
                friction = this.world.getType(new BlockPosition(MathHelper.floor(this.locX), MathHelper.floor(this.getBoundingBox().b) - 1, MathHelper.floor(this.locZ))).getBlock().frictionFactor * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(motionSideways, motionForward, speed);
            friction = 0.91f;
            if (this.onGround) {
                friction = this.world.getType(new BlockPosition(MathHelper.floor(this.locX), MathHelper.floor(this.getBoundingBox().b) - 1, MathHelper.floor(this.locZ))).getBlock().frictionFactor * 0.91f;
            }
            if (this.k_()) {
                final float swimmSpeed = 0.15f;
                this.motX = MathHelper.a(this.motX, (double)(-swimmSpeed), (double)swimmSpeed);
                this.motZ = MathHelper.a(this.motZ, (double)(-swimmSpeed), (double)swimmSpeed);
                this.fallDistance = 0.0f;
                if (this.motY < -0.15) {
                    this.motY = -0.15;
                }
            }
            this.move(this.motX, this.motY, this.motZ);
            if (this.positionChanged && this.k_()) {
                this.motY = 0.2;
            }
            this.motY -= 0.08;
            this.motY *= 0.9800000190734863;
            this.motX *= friction;
            this.motZ *= friction;
        }
        this.aA = this.aB;
        final double locY = this.locX - this.lastX;
        final double d1 = this.locZ - this.lastZ;
        float f2 = MathHelper.sqrt(locY * locY + d1 * d1) * 4.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.aB += (f2 - this.aB) * 0.4f;
        this.aC += this.aB;
    }
    
    protected void h() {
        super.h();
        try {
            this.initDatawatcher();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected boolean a(final EntityHuman entityhuman) {
        try {
            boolean result = this.handlePlayerInteraction(entityhuman);
            if (!result && this.getMyPet().getOwner().equals(entityhuman) && entityhuman.isSneaking()) {
                result = this.toggleSitting();
            }
            return result;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    protected void a(final BlockPosition blockposition, final Block block) {
        try {
            this.playStepSound(blockposition, block);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected String bo() {
        try {
            return this.getHurtSound();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    protected String bp() {
        try {
            return this.getDeathSound();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    protected float bC() {
        try {
            return this.getSoundSpeed();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return super.bC();
        }
    }
    
    public void m() {
        if (this.jumpDelay > 0) {
            --this.jumpDelay;
        }
        if (this.bc > 0) {
            final double d0 = this.locX + (this.bd - this.locX) / this.bc;
            final double d2 = this.locY + (this.be - this.locY) / this.bc;
            final double d3 = this.locZ + (this.bf - this.locZ) / this.bc;
            final double d4 = MathHelper.g(this.bg - this.yaw);
            this.yaw += (float)(d4 / this.bc);
            this.pitch += (float)((this.bh - this.pitch) / this.bc);
            --this.bc;
            this.setPosition(d0, d2, d3);
            this.setYawPitch(this.yaw, this.pitch);
        }
        else if (!this.bM()) {
            this.motX *= 0.98;
            this.motY *= 0.98;
            this.motZ *= 0.98;
        }
        if (Math.abs(this.motX) < 0.005) {
            this.motX = 0.0;
        }
        if (Math.abs(this.motY) < 0.005) {
            this.motY = 0.0;
        }
        if (Math.abs(this.motZ) < 0.005) {
            this.motZ = 0.0;
        }
        this.world.methodProfiler.a("ai");
        this.doMyPetTick();
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("jump");
        if (this.aY) {
            if (this.V()) {
                this.bG();
            }
            else if (this.ab()) {
                this.bH();
            }
            else if (this.onGround && this.jumpDelay == 0) {
                this.bF();
                this.jumpDelay = 10;
            }
        }
        else {
            this.jumpDelay = 0;
        }
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("travel");
        this.aZ *= 0.98f;
        this.ba *= 0.98f;
        this.bb *= 0.9f;
        this.g(this.aZ, this.ba);
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("push");
        this.bL();
        this.world.methodProfiler.b();
    }
    
    public boolean cb() {
        return false;
    }
    
    protected void doMyPetTick() {
        try {
            ++this.ticksFarFromPlayer;
            if (this.isAlive()) {
                this.getEntitySenses().a();
                final Player p = this.getOwner().getPlayer();
                if (p == null || !p.isOnline()) {
                    MyPetApi.getLogger().warning("==========================================");
                    MyPetApi.getLogger().warning("Please report this to the MyPet developer!");
                    MyPetApi.getLogger().warning("MyPet: " + this.getMyPet());
                    MyPetApi.getLogger().warning("MyPetOwner: " + this.getOwner());
                    MyPetApi.getLogger().warning("Owner online: " + ((this.getOwner() != null) ? Boolean.valueOf(this.getOwner().isOnline()) : "null"));
                    MyPetApi.getLogger().warning("==========================================");
                    this.die();
                    return;
                }
                if (!this.hasRider()) {
                    this.petTargetSelector.tick();
                    this.petPathfinderSelector.tick();
                    this.petNavigation.tick();
                }
                final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
                if (this.onGround && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter += (float)rideSkill.getFlyRegenRate().getValue().doubleValue();
                    if (this.limitCounter > rideSkill.getFlyLimit().getValue().doubleValue()) {
                        this.limitCounter = rideSkill.getFlyLimit().getValue().floatValue();
                    }
                }
            }
            this.E();
            this.getControllerMove().c();
            this.getControllerLook().a();
            this.getControllerJump().b();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean d(final NBTTagCompound nbttagcompound) {
        return false;
    }
    
    public void e(final float f, final float f1) {
        if (!this.isFlying) {
            super.e(f, f1);
        }
    }
    
    public void g(float motionSideways, float motionForward) {
        if (!this.hasRider || this.passenger == null) {
            super.g(motionSideways, motionForward);
            return;
        }
        if (this.onGround && this.isFlying) {
            this.isFlying = false;
            this.fallDistance = 0.0f;
        }
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill == null || !rideSkill.getActive().getValue()) {
            this.passenger.mount((net.minecraft.server.v1_8_R3.Entity)null);
            return;
        }
        final float yaw = this.passenger.yaw;
        this.yaw = yaw;
        this.lastYaw = yaw;
        this.pitch = this.passenger.pitch * 0.5f;
        this.setYawPitch(this.yaw, this.pitch);
        final float yaw2 = this.yaw;
        this.aG = yaw2;
        this.aI = yaw2;
        motionSideways = ((EntityLiving)this.passenger).aZ * 0.5f;
        motionForward = ((EntityLiving)this.passenger).ba;
        if (motionForward <= 0.0f) {
            motionForward *= 0.25f;
        }
        motionSideways *= 0.85f;
        float speed = 0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f);
        double jumpHeight = Util.clamp(1.0 + rideSkill.getJumpHeight().getValue().doubleValue(), 0.0, 10.0);
        float ascendSpeed = 0.2f;
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.HungerSystem.AFFECT_RIDE_SPEED) {
            final double factor = Math.log10(this.myPet.getSaturation()) / 2.0;
            speed *= (float)factor;
            jumpHeight *= factor;
            ascendSpeed *= (float)factor;
        }
        this.ride(motionSideways, motionForward, speed);
        if (EntityMyPet.jump != null && this.passenger != null) {
            boolean doJump = false;
            try {
                doJump = EntityMyPet.jump.getBoolean(this.passenger);
            }
            catch (final IllegalAccessException ex) {}
            if (doJump) {
                if (this.onGround) {
                    jumpHeight = new BigDecimal(jumpHeight).setScale(1, 4).doubleValue();
                    final String jumpHeightString = JumpHelper.JUMP_FORMAT.format(jumpHeight);
                    Double jumpVelocity = JumpHelper.JUMP_MAP.get(jumpHeightString);
                    jumpVelocity = ((jumpVelocity == null) ? 0.44161199999510264 : jumpVelocity);
                    this.motY = jumpVelocity;
                }
                else if (rideSkill.getCanFly().getValue()) {
                    if (this.limitCounter <= 0.0f && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                        this.canFly = false;
                    }
                    else if (this.flyCheckCounter-- <= 0) {
                        this.canFly = MyPetApi.getHookHelper().canMyPetFlyAt(this.getBukkitEntity().getLocation());
                        if (this.canFly && !Permissions.hasExtended(this.getOwner().getPlayer(), "MyPet.extended.ride.fly")) {
                            this.canFly = false;
                        }
                        this.flyCheckCounter = 5;
                    }
                    if (this.canFly) {
                        this.motY = ascendSpeed;
                        this.fallDistance = 0.0f;
                        this.isFlying = true;
                    }
                }
            }
            else {
                this.flyCheckCounter = 0;
            }
        }
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER > 0.0) {
            final double dX = this.locX - this.lastX;
            final double dY = Math.max(0.0, this.locY - this.lastY);
            final double dZ = this.locZ - this.lastZ;
            if (dX != 0.0 || dY != 0.0 || dZ != 0.0) {
                final double distance = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                if (this.isFlying && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter -= (float)distance;
                }
                this.myPet.decreaseSaturation(Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER * distance);
            }
        }
    }
    
    public void t_() {
        super.t_();
        try {
            this.onLivingUpdate();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected String z() {
        try {
            if (this.getLivingSound() != null && this.playIdleSound()) {
                this.makeLivingSound();
            }
            return null;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    static /* synthetic */ void access$001(final EntityMyPet x0, final String x1) {
        x0.setCustomName(x1);
    }
    
    static /* synthetic */ void access$101(final EntityMyPet x0, final String x1) {
        x0.setCustomName(x1);
    }
    
    static {
        EntityMyPet.jump = ReflectionUtil.getField(EntityLiving.class, "aY");
    }
}

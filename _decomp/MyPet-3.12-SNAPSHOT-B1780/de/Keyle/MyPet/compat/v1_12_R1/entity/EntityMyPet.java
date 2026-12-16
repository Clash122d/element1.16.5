// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.api.entity.JumpHelper;
import java.math.BigDecimal;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import de.Keyle.MyPet.compat.v1_12_R1.PlatformHelper;
import de.Keyle.MyPet.api.skill.skills.Ride;
import net.minecraft.server.v1_12_R1.EnumMoveType;
import net.minecraft.server.v1_12_R1.PacketPlayOutNamedSoundEffect;
import net.minecraft.server.v1_12_R1.SoundCategory;
import net.minecraft.server.v1_12_R1.MinecraftKey;
import net.minecraft.server.v1_12_R1.SoundEffect;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.BlockPosition;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import net.minecraft.server.v1_12_R1.MathHelper;
import de.Keyle.MyPet.api.player.DonateCheck;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySeat;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.RideImpl;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.PacketPlayOutAttachEntity;
import net.minecraft.server.v1_12_R1.Items;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.event.MyPetSitEvent;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import java.util.Collection;
import net.minecraft.server.v1_12_R1.PotionUtil;
import org.bukkit.Color;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.ConfigItem;
import net.minecraft.server.v1_12_R1.ItemStack;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.BehaviorDuelTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.BehaviorFarmTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.BehaviorAggressiveTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.ControlTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.HurtByTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.target.OwnerHurtByTarget;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.RandomLookaround;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.LookAtPlayer;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.FollowOwner;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.Control;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.attack.RangedAttack;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.Sprint;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.Float;
import net.minecraft.server.v1_12_R1.GenericAttributes;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.navigation.VanillaNavigation;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.World;
import java.lang.reflect.Field;
import net.minecraft.server.v1_12_R1.DamageSource;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.Sit;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.AIGoalSelector;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.server.v1_12_R1.IAnimal;
import net.minecraft.server.v1_12_R1.EntityCreature;

public abstract class EntityMyPet extends EntityCreature implements IAnimal, MyPetMinecraftEntity
{
    protected static final DataWatcherObject<Byte> POTION_PARTICLE_WATCHER;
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
    protected DamageSource deathReason;
    protected boolean indirectRiding;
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
        this.deathReason = null;
        this.indirectRiding = false;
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
        return this.isVehicle();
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
    
    public boolean canUseItem() {
        final MyPetInventoryActionEvent event = new MyPetInventoryActionEvent(this.myPet, MyPetInventoryActionEvent.Action.Use);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
    
    public boolean playIdleSound() {
        if (this.getLivingSound() != null && this.idleSoundTimer-- <= 0) {
            this.idleSoundTimer = 5;
            return true;
        }
        return false;
    }
    
    public void showPotionParticles(final Color color) {
        this.getDataWatcher().set((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)color.asRGB());
    }
    
    public void hidePotionParticles() {
        int potionEffects = 0;
        if (!this.effects.isEmpty()) {
            potionEffects = PotionUtil.a((Collection)this.effects.values());
        }
        this.getDataWatcher().set((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)potionEffects);
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public boolean attack(final net.minecraft.server.v1_12_R1.Entity entity) {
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
        final MyPetSitEvent sitEvent = new MyPetSitEvent(this.getMyPet(), this.isSitting() ? MyPetSitEvent.Action.Follow : MyPetSitEvent.Action.Stay);
        Bukkit.getPluginManager().callEvent((Event)sitEvent);
        if (!sitEvent.isCancelled()) {
            this.sitPathfinder.toggleSitting();
            if (this.isSitting()) {
                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Sit.Stay", this.myPet.getOwner()), this.getMyPet().getPetName()));
            }
            else {
                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Sit.Follow", this.myPet.getOwner().getLanguage()), this.getMyPet().getPetName()));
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
    
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        new BukkitRunnable() {
            public void run() {
                final EntityPlayer player = (EntityPlayer)entityhuman;
                if (player.getBukkitEntity().isOnline()) {
                    player.updateInventory(entityhuman.defaultContainer);
                }
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
        if (itemStack != null && itemStack.getItem() == Items.LEAD) {
            ((EntityPlayer)entityhuman).playerConnection.sendPacket((Packet)new PacketPlayOutAttachEntity((net.minecraft.server.v1_12_R1.Entity)this, (net.minecraft.server.v1_12_R1.Entity)null));
        }
        if (enumhand == EnumHand.OFF_HAND) {
            return true;
        }
        final Player owner = this.getOwner().getPlayer();
        if (this.isMyPet() && this.myPet.getOwner().equals(entityhuman)) {
            if (((Configuration.Skilltree.Skill.Ride.RIDE_ITEM == null && !this.canEat(itemStack) && !owner.isSneaking()) || (Configuration.Skilltree.Skill.Ride.RIDE_ITEM != null && Configuration.Skilltree.Skill.Ride.RIDE_ITEM.compare(itemStack))) && this.myPet.getSkills().isActive(RideImpl.class) && this.canMove()) {
                if (Permissions.hasExtended(owner, "MyPet.extended.ride")) {
                    ((CraftPlayer)owner).getHandle().startRiding((net.minecraft.server.v1_12_R1.Entity)this);
                    return true;
                }
                this.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner().getLanguage()), 2000);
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
                        itemStack.subtract(1);
                    }
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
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
                            itemStack.subtract(1);
                            if (itemStack.getCount() <= 0) {
                                entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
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
            if (!this.isVehicle()) {
                this.hasRider = false;
                this.P = 0.5f;
                final Location playerLoc = this.getOwner().getPlayer().getLocation();
                final Location petLoc = this.getBukkitEntity().getLocation();
                petLoc.setYaw(playerLoc.getYaw());
                petLoc.setPitch(playerLoc.getPitch());
            }
        }
        else if (this.isVehicle()) {
            for (final net.minecraft.server.v1_12_R1.Entity e : this.passengers) {
                final net.minecraft.server.v1_12_R1.Entity ridingEntity = (e instanceof EntityMySeat) ? e.bF().get(0) : e;
                if (ridingEntity instanceof EntityPlayer && this.getOwner().equals(ridingEntity)) {
                    this.hasRider = true;
                    this.P = 1.0f;
                    this.petTargetSelector.finish();
                    this.petPathfinderSelector.finish();
                }
                else {
                    ridingEntity.stopRiding();
                }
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
    
    public void setHealth(final float f) {
        double deltaHealth = this.getHealth();
        final double maxHealth = this.myPet.getMaxHealth();
        final boolean silent = this.getAttributeInstance(GenericAttributes.maxHealth).getValue() != maxHealth;
        this.getAttributeInstance(GenericAttributes.maxHealth).setValue(maxHealth);
        this.datawatcher.set(EntityMyPet.HEALTH, (Object)MathHelper.a(f, 0.0f, (float)maxHealth));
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
                    else if (deltaHealth < 0.0) {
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
    
    public void die(final DamageSource damagesource) {
        super.die(this.deathReason = damagesource);
    }
    
    protected void initDatawatcher() {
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
    
    public void playPetStepSound() {
    }
    
    public void playStepSound(final BlockPosition blockposition, final Block block) {
        this.playPetStepSound();
    }
    
    private void makeLivingSound() {
        if (this.getLivingSound() != null) {
            final SoundEffect se = (SoundEffect)SoundEffect.a.get((Object)new MinecraftKey(this.getLivingSound()));
            if (se != null) {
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
                        entityplayer.playerConnection.sendPacket((Packet)new PacketPlayOutNamedSoundEffect(se, SoundCategory.HOSTILE, this.locX, this.locY, this.locZ, volume, this.getSoundSpeed()));
                    }
                }
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + this.getLivingSound() + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    private void ride(final float motionSideways, final float f, final float motionForward, final float speedModifier) {
        if (this.isInWater()) {
            final double locY = this.locY;
            final float speed = 0.8f;
            final float swimmSpeed = 0.02f;
            this.b(motionSideways, motionForward, f, swimmSpeed);
            this.move(EnumMoveType.SELF, this.motX, this.motY, this.motZ);
            this.motX *= speed;
            this.motY *= 0.800000011920929;
            this.motZ *= speed;
            this.motY -= 0.02;
            if (this.positionChanged && this.c(this.motX, this.motY + 0.6000000238418579 - this.locY + locY, this.motZ)) {
                this.motY = 0.30000001192092896;
            }
        }
        else if (this.au()) {
            final double locY = this.locY;
            this.b(motionSideways, motionForward, f, 0.02f);
            this.move(EnumMoveType.SELF, this.motX, this.motY, this.motZ);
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
            this.b(motionSideways, motionForward, f, speed);
            friction = 0.91f;
            if (this.onGround) {
                friction = this.world.getType(new BlockPosition(MathHelper.floor(this.locX), MathHelper.floor(this.getBoundingBox().b) - 1, MathHelper.floor(this.locZ))).getBlock().frictionFactor * 0.91f;
            }
            if (this.m_()) {
                final float swimmSpeed = 0.15f;
                this.motX = MathHelper.a(this.motX, (double)(-swimmSpeed), (double)swimmSpeed);
                this.motZ = MathHelper.a(this.motZ, (double)(-swimmSpeed), (double)swimmSpeed);
                this.fallDistance = 0.0f;
                if (this.motY < -0.15) {
                    this.motY = -0.15;
                }
            }
            this.move(EnumMoveType.SELF, this.motX, this.motY, this.motZ);
            if (this.positionChanged && this.m_()) {
                this.motY = 0.2;
            }
            this.motY -= 0.08;
            this.motY *= 0.9800000190734863;
            this.motX *= friction;
            this.motZ *= friction;
        }
        this.aF = this.aG;
        final double locY = this.locX - this.lastX;
        final double d1 = this.locZ - this.lastZ;
        float f2 = MathHelper.sqrt(locY * locY + d1 * d1) * 4.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.aG += (f2 - this.aG) * 0.4f;
        this.aH += this.aG;
    }
    
    public void makeSound(final String sound, final float volume, final float pitch) {
        if (sound != null) {
            final SoundEffect se = (SoundEffect)SoundEffect.a.get((Object)new MinecraftKey(sound));
            if (se != null) {
                this.a(se, volume, pitch);
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + sound + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    protected boolean isDropExperience() {
        return false;
    }
    
    protected void dropDeathLoot(final boolean flag, final int i) {
    }
    
    protected void dropEquipment(final boolean flag, final int i) {
    }
    
    protected void i() {
        super.i();
        try {
            this.initDatawatcher();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean a(final EntityHuman entityhuman) {
        return false;
    }
    
    public boolean a(final EntityHuman entityhuman, final EnumHand enumhand) {
        try {
            final ItemStack itemstack = entityhuman.b(enumhand);
            boolean result = this.handlePlayerInteraction(entityhuman, enumhand, itemstack);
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
    
    protected SoundEffect d(final DamageSource damagesource) {
        try {
            return (SoundEffect)SoundEffect.a.get((Object)new MinecraftKey(this.getHurtSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected SoundEffect cf() {
        try {
            return (SoundEffect)SoundEffect.a.get((Object)new MinecraftKey(this.getDeathSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected float cr() {
        try {
            return this.getSoundSpeed();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return super.cr();
        }
    }
    
    public void n() {
        if (this.jumpDelay > 0) {
            --this.jumpDelay;
        }
        if (this.bi > 0 && !this.bI()) {
            final double d0 = this.locX + (this.bj - this.locX) / this.bi;
            final double d2 = this.locY + (this.bk - this.locY) / this.bi;
            final double d3 = this.locZ + (this.bl - this.locZ) / this.bi;
            final double d4 = MathHelper.g(this.bm - this.yaw);
            this.yaw += (float)(d4 / this.bi);
            this.pitch += (float)((this.bn - this.pitch) / this.bi);
            --this.bi;
            this.setPosition(d0, d2, d3);
            this.setYawPitch(this.yaw, this.pitch);
        }
        else if (!this.cC()) {
            this.motX *= 0.98;
            this.motY *= 0.98;
            this.motZ *= 0.98;
        }
        if (Math.abs(this.motX) < 0.003) {
            this.motX = 0.0;
        }
        if (Math.abs(this.motY) < 0.003) {
            this.motY = 0.0;
        }
        if (Math.abs(this.motZ) < 0.003) {
            this.motZ = 0.0;
        }
        this.world.methodProfiler.a("ai");
        this.world.methodProfiler.a("newAi");
        this.doMyPetTick();
        this.world.methodProfiler.b();
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("jump");
        if (this.bd) {
            if (this.isInWater() || this.au()) {
                this.cv();
            }
            else if (this.onGround && this.jumpDelay == 0) {
                this.cu();
                this.jumpDelay = 10;
            }
        }
        else {
            this.jumpDelay = 0;
        }
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("travel");
        this.be *= 0.98f;
        this.bg *= 0.98f;
        this.bh *= 0.9f;
        this.r();
        this.a(this.be, this.bf, this.bg);
        this.world.methodProfiler.b();
        this.world.methodProfiler.a("push");
        this.cB();
        this.world.methodProfiler.b();
    }
    
    protected void o(final net.minecraft.server.v1_12_R1.Entity entity) {
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill != null && entity instanceof EntityPlayer && this.getOwner().equals(entity)) {
            this.mountOwner(entity);
        }
        if (rideSkill != null && entity instanceof EntityMySeat) {
            super.o(entity);
        }
    }
    
    protected void p(final net.minecraft.server.v1_12_R1.Entity entity) {
        super.p(entity);
        final PlatformHelper platformHelper = (PlatformHelper)MyPetApi.getPlatformHelper();
        AxisAlignedBB bb = entity.getBoundingBox();
        bb = this.getBBAtPosition(bb, this.locX, this.locY, this.locZ);
        if (!platformHelper.canSpawn(this.getBukkitEntity().getLocation(), bb)) {
            entity.a((net.minecraft.server.v1_12_R1.Entity)this, true);
        }
        else {
            entity.setPosition(this.locX, this.locY, this.locZ);
        }
    }
    
    protected AxisAlignedBB getBBAtPosition(final AxisAlignedBB bb, final double x, final double y, final double z) {
        final double width = (bb.d - bb.a) / 2.0;
        final double height = bb.e - bb.b;
        final double depth = (bb.f - bb.c) / 2.0;
        return new AxisAlignedBB(x - width, y, z - depth, x + width, y + height, z + width);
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
            this.M();
            this.getControllerMove().a();
            this.getControllerLook().a();
            this.getControllerJump().b();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public net.minecraft.server.v1_12_R1.Entity bw() {
        return this.bF().isEmpty() ? null : this.bF().get(0);
    }
    
    public boolean d(final NBTTagCompound nbttagcompound) {
        return false;
    }
    
    public void e(final float f, final float f1) {
        if (!this.isFlying) {
            super.e(f, f1);
        }
    }
    
    public void a(float motionSideways, float motionForward, final float f) {
        if (!this.hasRider || !this.isVehicle()) {
            super.a(motionSideways, motionForward, f);
            return;
        }
        if (this.onGround && this.isFlying) {
            this.isFlying = false;
            this.fallDistance = 0.0f;
        }
        EntityLiving passenger = null;
        if (!this.indirectRiding) {
            passenger = (EntityLiving)this.bw();
        }
        else {
            if (this.bw().bF().isEmpty()) {
                super.a(motionSideways, motionForward, f);
                return;
            }
            passenger = this.bw().bF().get(0);
        }
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill == null || !rideSkill.getActive().getValue()) {
            passenger.stopRiding();
            return;
        }
        if (this.indirectRiding && this.bw() instanceof EntityMySeat) {
            final EntityMySeat entityMySeat2;
            final EntityMySeat entityMySeat;
            final EntityMySeat seat = entityMySeat = (entityMySeat2 = (EntityMySeat)this.bw());
            final float yaw = passenger.yaw;
            entityMySeat.yaw = yaw;
            entityMySeat2.lastYaw = yaw;
            seat.pitch = passenger.pitch * 0.5f;
            final EntityMySeat entityMySeat3 = seat;
            final float yaw2 = this.yaw;
            this.aN = yaw2;
            entityMySeat3.aP = yaw2;
        }
        final float yaw3 = passenger.yaw;
        this.yaw = yaw3;
        this.lastYaw = yaw3;
        this.pitch = passenger.pitch * 0.5f;
        this.setYawPitch(this.yaw, this.pitch);
        final float yaw4 = this.yaw;
        this.aN = yaw4;
        this.aP = yaw4;
        motionSideways = passenger.be * 0.5f;
        motionForward = passenger.bg;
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
        this.ride(motionSideways, motionForward, f, speed);
        if (Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING) {
            final double delta = Math.pow(this.locX - this.lastX, 2.0) + Math.pow(this.locY - this.lastY, 2.0) + Math.pow(this.locZ - this.lastZ, 2.0);
            final float deltaAngle = Math.abs(this.yaw - this.lastYaw) + Math.abs(this.pitch - this.lastPitch);
            if (delta > 0.00390625 || deltaAngle > 10.0f) {
                final Location to = this.getBukkitEntity().getLocation();
                final Location from = new Location((org.bukkit.World)this.world.getWorld(), this.lastX, this.lastY, this.lastZ, this.lastYaw, this.lastPitch);
                if (from.getX() != Double.MAX_VALUE) {
                    final Location oldTo = to.clone();
                    final PlayerMoveEvent event = new PlayerMoveEvent((Player)passenger.getBukkitEntity(), from, to);
                    Bukkit.getPluginManager().callEvent((Event)event);
                    if (event.isCancelled()) {
                        passenger.getBukkitEntity().teleport(from);
                        return;
                    }
                    if (!oldTo.equals((Object)event.getTo()) && !event.isCancelled()) {
                        passenger.getBukkitEntity().teleport(event.getTo(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                        return;
                    }
                }
            }
        }
        if (EntityMyPet.jump != null && this.isVehicle()) {
            boolean doJump = false;
            if (EntityMyPet.jump != null) {
                try {
                    doJump = EntityMyPet.jump.getBoolean(passenger);
                }
                catch (final IllegalAccessException ex) {}
            }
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
                    if (this.canFly && this.motY < ascendSpeed) {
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
                final double factor2 = Math.log10(this.myPet.getSaturation()) / 2.0;
                this.getAttributeInstance(GenericAttributes.MOVEMENT_SPEED).setValue(0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f) * factor2);
            }
        }
    }
    
    public void B_() {
        super.B_();
        try {
            this.onLivingUpdate();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected SoundEffect F() {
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
    
    public DamageSource ce() {
        final DamageSource source = super.ce();
        if (this.deathReason != null) {
            return this.deathReason;
        }
        return source;
    }
    
    public void burnFromLava() {
        if (this.getMyPet() instanceof MyPetLavaEntity) {
            return;
        }
        super.burnFromLava();
    }
    
    public UUID getUniqueID() {
        return this.uniqueID;
    }
    
    public void mountOwner(final net.minecraft.server.v1_12_R1.Entity owner) {
        this.ejectPassengers();
        if (owner != null) {
            if (!this.indirectRiding) {
                super.o(owner);
            }
            else {
                EntityMySeat.mountToPet(owner, (net.minecraft.server.v1_12_R1.Entity)this);
            }
        }
    }
    
    static /* synthetic */ void access$001(final EntityMyPet x0, final String x1) {
        x0.setCustomName(x1);
    }
    
    static /* synthetic */ void access$101(final EntityMyPet x0, final String x1) {
        x0.setCustomName(x1);
    }
    
    static {
        POTION_PARTICLE_WATCHER = EntityMyPet.at;
        EntityMyPet.jump = ReflectionUtil.getField(EntityLiving.class, "bd");
    }
}

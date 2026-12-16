// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity;

import org.bukkit.event.Cancellable;
import org.spigotmc.event.entity.EntityMountEvent;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.compat.v1_17_R1.entity.types.EntityMyDolphin;
import de.Keyle.MyPet.api.entity.JumpHelper;
import java.math.BigDecimal;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.phys.AxisAlignedBB;
import de.Keyle.MyPet.compat.v1_17_R1.PlatformHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.MyPetAquaticMoveControl;
import com.google.common.base.Preconditions;
import de.Keyle.MyPet.api.skill.skills.Ride;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.tags.Tag;
import net.minecraft.tags.TagsFluid;
import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundCategory;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.IRegistry;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import net.minecraft.util.MathHelper;
import de.Keyle.MyPet.api.player.DonateCheck;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import de.Keyle.MyPet.compat.v1_17_R1.entity.types.EntityMySeat;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.RideImpl;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutAttachEntity;
import net.minecraft.world.item.Items;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.event.MyPetSitEvent;
import org.bukkit.entity.Player;
import net.minecraft.server.level.EntityPlayer;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import net.minecraft.world.item.alchemy.PotionUtil;
import org.bukkit.Color;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.ConfigItem;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftChatMessage;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.player.Permissions;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.BehaviorDuelTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.BehaviorFarmTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.BehaviorAggressiveTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.ControlTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.HurtByTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.target.OwnerHurtByTarget;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.RandomLookaround;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.LookAtPlayer;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.MyPetRandomStroll;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.FollowOwner;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.Control;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.attack.RangedAttack;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.Sprint;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.Float;
import org.bukkit.craftbukkit.v1_17_R1.attribute.CraftAttributeMap;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.navigation.VanillaNavigation;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.World;
import java.lang.reflect.Field;
import net.minecraft.world.entity.ai.attributes.AttributeMapBase;
import net.minecraft.world.damagesource.DamageSource;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.Sit;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.entity.ai.AIGoalSelector;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import net.minecraft.world.entity.EntityCreature;

public abstract class EntityMyPet extends EntityCreature implements MyPetMinecraftEntity
{
    protected static final DataWatcherObject<Byte> POTION_PARTICLE_WATCHER;
    protected AIGoalSelector petPathfinderSelector;
    protected AIGoalSelector petTargetSelector;
    protected EntityLiving bV;
    protected int interactCooldown;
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
    protected CraftMyPet bukkitEntity;
    protected AttributeMapBase attributeMap;
    protected boolean indirectRiding;
    private static final Field jump;
    
    public EntityMyPet(final World world, final MyPet myPet) {
        super((EntityTypes)((EntityRegistry)MyPetApi.getEntityRegistry()).getEntityType(myPet.getPetType()), world);
        this.bV = null;
        this.interactCooldown = 0;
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
        this.bukkitEntity = null;
        this.indirectRiding = false;
        try {
            this.replaceCraftAttributes();
            this.myPet = myPet;
            this.isMyPet = true;
            this.updateSize();
            this.petPathfinderSelector = new AIGoalSelector(0);
            this.petTargetSelector = new AIGoalSelector(Configuration.Entity.SKIP_TARGET_AI_TICKS);
            this.walkSpeed = MyPetApi.getMyPetInfo().getSpeed(myPet.getPetType());
            this.bO = this.setSpecialNav();
            this.petNavigation = new VanillaNavigation(this);
            this.sitPathfinder = new Sit(this);
            this.getAttributeInstance(GenericAttributes.a).setValue(2.147483647E9);
            this.setHealth((float)myPet.getHealth());
            this.updateNameTag();
            this.getAttributeInstance(GenericAttributes.d).setValue(this.walkSpeed);
            this.setPathfinder();
            this.updateVisuals();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void replaceCraftAttributes() {
        final Field craftAttributesField = ReflectionUtil.getField(EntityLiving.class, "craftAttributes");
        final CraftAttributeMap craftAttributes = new CraftAttributeMap(this.getAttributeMap());
        ReflectionUtil.setFinalFieldValue(craftAttributesField, this, craftAttributes);
    }
    
    protected void initAttributes() {
    }
    
    public boolean isMyPet() {
        return this.isMyPet;
    }
    
    public void setPathfinder() {
        this.petPathfinderSelector.addGoal("Float", new Float(this));
        this.petPathfinderSelector.addGoal("Sit", this.sitPathfinder);
        this.petPathfinderSelector.addGoal("Sprint", new Sprint(this, 0.25f));
        this.petPathfinderSelector.addGoal("RangedTarget", new RangedAttack(this, -0.1f, 12.0f));
        this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.1f, this.getWidth() + 1.3, 20));
        this.petPathfinderSelector.addGoal("Control", new Control(this, 0.1f));
        this.petPathfinderSelector.addGoal("FollowOwner", new FollowOwner(this, Configuration.Entity.MYPET_FOLLOW_START_DISTANCE, 2.0f, 16.0f));
        if (!(this instanceof EntityMyAquaticPet)) {
            this.petPathfinderSelector.addGoal("RandomStroll", new MyPetRandomStroll(this, (int)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE));
        }
        this.petPathfinderSelector.addGoal("LookAtPlayer", new LookAtPlayer(this, 8.0f));
        this.petPathfinderSelector.addGoal("RandomLookaround", new RandomLookaround(this));
        this.petTargetSelector.addGoal("OwnerHurtByTarget", new OwnerHurtByTarget(this));
        this.petTargetSelector.addGoal("HurtByTarget", new HurtByTarget(this));
        this.petTargetSelector.addGoal("ControlTarget", new ControlTarget(this, 1.0f));
        this.petTargetSelector.addGoal("AggressiveTarget", new BehaviorAggressiveTarget(this, 16.0f));
        this.petTargetSelector.addGoal("FarmTarget", new BehaviorFarmTarget(this, 16.0f));
        this.petTargetSelector.addGoal("DuelTarget", new BehaviorDuelTarget(this, 5.0f));
    }
    
    public AttributeMapBase getAttributeMap() {
        if (this.attributeMap == null) {
            final EntityRegistry entityRegistry = (EntityRegistry)MyPetApi.getEntityRegistry();
            final MyPetType type = entityRegistry.getMyPetType(this.getClass());
            final EntityTypes<?> types = (EntityTypes<?>)entityRegistry.entityTypes.get(type);
            final AttributeProvider attributeProvider = MyAttributeDefaults.getAttribute(types);
            this.attributeMap = new AttributeMapBase(attributeProvider);
        }
        return this.attributeMap;
    }
    
    public static void setupAttributes(final EntityMyPet pet, final EntityTypes<? extends EntityLiving> types) {
        pet.initAttributes();
    }
    
    public AbstractNavigation getPetNavigation() {
        return this.petNavigation;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public boolean hasRider() {
        return this.isVehicle();
    }
    
    public void setLocation(final Location loc) {
        this.setPosition(loc.getX(), loc.getY(), loc.getZ());
        this.setYawPitch(loc.getPitch(), loc.getYaw());
    }
    
    public AIGoalSelector getPathfinder() {
        return this.petPathfinderSelector;
    }
    
    public AIGoalSelector getTargetSelector() {
        return this.petTargetSelector;
    }
    
    public boolean hasTarget() {
        if (this.bV != null) {
            if (this.bV.isAlive()) {
                return true;
            }
            this.bV = null;
        }
        return false;
    }
    
    public TargetPriority getTargetPriority() {
        return this.targetPriority;
    }
    
    public LivingEntity getMyPetTarget() {
        if (this.bV != null) {
            if (this.bV.isAlive()) {
                return (LivingEntity)this.bV.getBukkitEntity();
            }
            this.bV = null;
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
            this.bV = ((CraftLivingEntity)entity).getHandle();
        }
    }
    
    public void forgetTarget() {
        this.bV = null;
        this.targetPriority = TargetPriority.None;
    }
    
    public void setCustomName(final IChatBaseComponent ignored) {
        this.updateNameTag();
    }
    
    public void updateNameTag() {
        try {
            if (this.getCustomNameVisible()) {
                String prefix = Configuration.Name.Tag.PREFIX;
                String suffix = Configuration.Name.Tag.SUFFIX;
                prefix = prefix.replace("<owner>", this.getOwner().getName());
                prefix = prefix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                suffix = suffix.replace("<owner>", this.getOwner().getName());
                suffix = suffix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                this.setCustomNameVisible(this.getCustomNameVisible());
                String name = this.myPet.getPetName();
                if (!Permissions.has(this.getOwner(), "MyPet.command.name.color")) {
                    name = ChatColor.stripColor(name);
                }
                super.setCustomName(CraftChatMessage.fromStringOrNull(Util.cutString(prefix + name + suffix, 64)));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public IChatBaseComponent getCustomName() {
        try {
            return CraftChatMessage.fromStringOrNull(this.myPet.getPetName());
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
        if (!this.getEffects().isEmpty()) {
            potionEffects = PotionUtil.a(this.getEffects());
        }
        this.getDataWatcher().set((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)potionEffects);
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public boolean attack(final net.minecraft.world.entity.Entity entity) {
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
            this.bukkitEntity = new CraftMyPet(this.t.getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        new BukkitRunnable() {
            public void run() {
                final EntityPlayer player = (EntityPlayer)entityhuman;
                if (player.getBukkitEntity().isOnline()) {
                    player.initMenu(entityhuman.bV);
                }
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
        if (itemStack != null && itemStack.getItem() == Items.rP) {
            ((EntityPlayer)entityhuman).b.sendPacket((Packet)new PacketPlayOutAttachEntity((net.minecraft.world.entity.Entity)this, (net.minecraft.world.entity.Entity)null));
        }
        if (enumhand == EnumHand.b) {
            return EnumInteractionResult.a;
        }
        final Player owner = this.getOwner().getPlayer();
        if (this.isMyPet() && this.myPet.getOwner().equals(entityhuman)) {
            if (((Configuration.Skilltree.Skill.Ride.RIDE_ITEM == null && !this.canEat(itemStack) && !owner.isSneaking()) || (Configuration.Skilltree.Skill.Ride.RIDE_ITEM != null && Configuration.Skilltree.Skill.Ride.RIDE_ITEM.compare(itemStack))) && this.myPet.getSkills().isActive(RideImpl.class) && this.canMove()) {
                if (Permissions.hasExtended(owner, "MyPet.extended.ride")) {
                    ((CraftPlayer)owner).getHandle().startRiding((net.minecraft.world.entity.Entity)this);
                    return EnumInteractionResult.b;
                }
                this.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner()), 2000);
            }
            if (Configuration.Skilltree.Skill.CONTROL_ITEM.compare(itemStack) && this.myPet.getSkills().isActive(ControlImpl.class)) {
                return EnumInteractionResult.b;
            }
            if (itemStack != null) {
                if (itemStack.getItem() == Items.rQ && itemStack.hasName() && Permissions.has(this.getOwner(), "MyPet.command.name") && Permissions.hasExtended(this.getOwner(), "MyPet.extended.nametag")) {
                    final String name = itemStack.getName().getString();
                    this.getMyPet().setPetName(name);
                    access$001(this, CraftChatMessage.fromStringOrNull("-"));
                    this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", this.myPet.getOwner()), name));
                    if (!entityhuman.getAbilities().d) {
                        itemStack.subtract(1);
                    }
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                    new BukkitRunnable() {
                        public void run() {
                            EntityMyPet.this.updateNameTag();
                        }
                    }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
                    return EnumInteractionResult.b;
                }
                if (this.canEat(itemStack) && this.canUseItem()) {
                    if (owner != null && !Permissions.hasExtended(owner, "MyPet.extended.feed")) {
                        return EnumInteractionResult.b;
                    }
                    if (this.petTargetSelector.hasGoal("DuelTarget")) {
                        final BehaviorDuelTarget duelTarget = (BehaviorDuelTarget)this.petTargetSelector.getGoal("DuelTarget");
                        if (duelTarget.getDuelOpponent() != null) {
                            return EnumInteractionResult.b;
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
                            final double missingHealth = this.myPet.getMaxHealth() - this.getHealth();
                            this.heal((float)Math.min(saturation, missingHealth), EntityRegainHealthEvent.RegainReason.EATING);
                            used = true;
                        }
                    }
                    if (used) {
                        if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                            itemStack.subtract(1);
                            if (itemStack.getCount() <= 0) {
                                entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                            }
                        }
                        MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, (double)this.getHeadHeight(), 0.0), ParticleCompat.HEART.get(), 0.5f, 0.5f, 0.5f, 0.5f, 5, 20);
                        return EnumInteractionResult.b;
                    }
                }
            }
            if (!owner.isSneaking() && !Configuration.Misc.RIGHT_CLICK_COMMAND.isEmpty()) {
                String command = Configuration.Misc.RIGHT_CLICK_COMMAND;
                command = command.replaceAll("%pet_name%", this.myPet.getPetName());
                command = command.replaceAll("%pet_owner%", this.myPet.getOwner().getName());
                command = command.replaceAll("%pet_level%", "" + this.myPet.getExperience().getLevel());
                command = command.replaceAll("%pet_status%", this.myPet.getStatus().name());
                command = command.replaceAll("%pet_type%", this.myPet.getPetType().name());
                command = command.replaceAll("%pet_uuid%", this.myPet.getUUID().toString());
                command = command.replaceAll("%pet_world_group%", this.myPet.getWorldGroup());
                command = command.replaceAll("%pet_skilltree_name%", (this.myPet.getSkilltree() != null) ? this.myPet.getSkilltree().getName() : "");
                return owner.performCommand(command) ? EnumInteractionResult.b : EnumInteractionResult.d;
            }
        }
        else if (itemStack != null && itemStack.getItem() == Items.rQ && itemStack.hasName()) {
            access$101(this, CraftChatMessage.fromStringOrNull("-"));
            new BukkitRunnable() {
                public void run() {
                    EntityMyPet.this.updateNameTag();
                }
            }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
            return EnumInteractionResult.d;
        }
        return EnumInteractionResult.d;
    }
    
    public void onLivingUpdate() {
        if (this.hasRider) {
            if (!this.isVehicle()) {
                this.hasRider = false;
                this.O = 0.5f;
                final Location playerLoc = this.getOwner().getPlayer().getLocation();
                final Location petLoc = this.getBukkitEntity().getLocation();
                petLoc.setYaw(playerLoc.getYaw());
                petLoc.setPitch(playerLoc.getPitch());
            }
        }
        else if (this.isVehicle()) {
            for (final net.minecraft.world.entity.Entity e : this.getPassengers()) {
                final net.minecraft.world.entity.Entity ridingEntity = (e instanceof EntityMySeat) ? e.cB() : e;
                if (ridingEntity instanceof EntityPlayer && this.getOwner().equals(ridingEntity)) {
                    this.hasRider = true;
                    this.O = 1.0f;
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
    
    public float getHealth() {
        double health = super.getHealth();
        final double maxHealth = this.myPet.getMaxHealth();
        if (health > maxHealth) {
            this.setHealth((float)maxHealth);
            health = super.getHealth();
        }
        return (float)health;
    }
    
    public void setHealth(final float f) {
        double deltaHealth = super.getHealth();
        final double maxHealth = this.myPet.getMaxHealth();
        final boolean silent = this.getAttributeInstance(GenericAttributes.a).getValue() != maxHealth;
        this.getAttributeInstance(GenericAttributes.a).setValue(maxHealth);
        super.setHealth(MathHelper.a(f, 0.0f, (float)maxHealth));
        final double health = super.getHealth();
        if (deltaHealth > maxHealth) {
            deltaHealth = 0.0;
        }
        else {
            deltaHealth = health - deltaHealth;
        }
        if (!silent && !Configuration.Misc.DISABLE_ALL_ACTIONBAR_MESSAGES) {
            String msg = this.myPet.getPetName() + String.valueOf(ChatColor.RESET) + ": ";
            if (health > maxHealth / 3.0 * 2.0) {
                msg += String.valueOf(ChatColor.GREEN);
            }
            else if (health > maxHealth / 3.0) {
                msg += String.valueOf(ChatColor.YELLOW);
            }
            else {
                msg += String.valueOf(ChatColor.RED);
            }
            if (health > 0.0) {
                msg = msg + String.format("%1.2f", health) + String.valueOf(ChatColor.WHITE) + "/" + String.format("%1.2f", maxHealth);
                if (!this.myPet.getOwner().isHealthBarActive()) {
                    if (deltaHealth > 0.0) {
                        msg = msg + " (" + String.valueOf(ChatColor.GREEN) + "+" + String.format("%1.2f", deltaHealth) + String.valueOf(ChatColor.RESET);
                    }
                    else if (deltaHealth < 0.0) {
                        msg = msg + " (" + String.valueOf(ChatColor.RED) + String.format("%1.2f", deltaHealth) + String.valueOf(ChatColor.RESET);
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
    
    public float getSoundSpeed() {
        float pitchAddition = 0.0f;
        if (this.getMyPet() instanceof MyPetBaby && ((MyPetBaby)this.getMyPet()).isBaby()) {
            pitchAddition += 0.5f;
        }
        return (this.Q.nextFloat() - this.Q.nextFloat()) * 0.2f + 1.0f + pitchAddition;
    }
    
    protected abstract String getLivingSound();
    
    protected abstract String getHurtSound();
    
    protected abstract String getMyPetDeathSound();
    
    public void playPetStepSound() {
    }
    
    public void playMyPetStepSound(final BlockPosition blockposition, final IBlockData blockdata) {
        this.playPetStepSound();
    }
    
    private void makeLivingSound() {
        if (this.getLivingSound() != null) {
            final SoundEffect se = (SoundEffect)IRegistry.T.get(new MinecraftKey(this.getLivingSound()));
            if (se != null) {
                for (int j = 0; j < this.t.getPlayers().size(); ++j) {
                    final EntityPlayer entityplayer = this.t.getPlayers().get(j);
                    float volume = 1.0f;
                    if (MyPetApi.getPlayerManager().isMyPetPlayer((Player)entityplayer.getBukkitEntity())) {
                        volume = MyPetApi.getPlayerManager().getMyPetPlayer((Player)entityplayer.getBukkitEntity()).getPetLivingSoundVolume();
                    }
                    final double deltaX = this.locX() - entityplayer.locX();
                    final double deltaY = this.locY() - entityplayer.locY();
                    final double deltaZ = this.locZ() - entityplayer.locZ();
                    final double maxDistance = (volume > 1.0f) ? (16.0f * volume) : 16.0;
                    if (deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ < maxDistance * maxDistance) {
                        entityplayer.b.sendPacket((Packet)new PacketPlayOutNamedSoundEffect(se, SoundCategory.f, this.locX(), this.locY(), this.locZ(), volume, this.getSoundSpeed()));
                    }
                }
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + this.getLivingSound() + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    public net.minecraft.world.entity.Entity cB() {
        return this.getPassengers().isEmpty() ? null : this.getPassengers().get(0);
    }
    
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.a((Tag)TagsFluid.b)) {
            final double locY = this.locY();
            final float speed = 0.8f;
            final float swimmSpeed = 0.02f;
            this.a(swimmSpeed, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.move(EnumMoveType.a, this.getMot());
            final double motX = this.getMot().getX() * speed;
            double motY = this.getMot().getY() * 0.800000011920929;
            final double motZ = this.getMot().getZ() * speed;
            motY -= 0.02;
            if (this.A && this.f(this.getMot().getX(), this.getMot().getY() + 0.6000000238418579 - this.locY() + locY, this.getMot().getZ())) {
                motY = 0.30000001192092896;
            }
            this.setMot(motX, motY, motZ);
        }
        else if (this.a((Tag)TagsFluid.c)) {
            final double locY = this.locY();
            this.a(0.02f, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.move(EnumMoveType.a, this.getMot());
            final double motX = this.getMot().getX() * 0.5;
            double motY = this.getMot().getY() * 0.5;
            final double motZ = this.getMot().getZ() * 0.5;
            motY -= 0.02;
            if (this.A && this.f(this.getMot().getX(), this.getMot().getY() + 0.6000000238418579 - this.locY() + locY, this.getMot().getZ())) {
                motY = 0.30000001192092896;
            }
            this.setMot(motX, motY, motZ);
        }
        else {
            final double minY = this.getBoundingBox().b;
            float friction = 0.91f;
            if (this.z) {
                friction = this.t.getType(new BlockPosition(MathHelper.floor(this.locX()), MathHelper.floor(minY) - 1, MathHelper.floor(this.locZ()))).getBlock().getFrictionFactor() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX2 = this.getMot().getX();
            double motY2 = this.getMot().getY();
            double motZ2 = this.getMot().getZ();
            if (this.isClimbing()) {
                final float swimmSpeed = 0.16f;
                motX2 = MathHelper.a(motX2, (double)(-swimmSpeed), (double)swimmSpeed);
                motZ2 = MathHelper.a(motZ2, (double)(-swimmSpeed), (double)swimmSpeed);
                this.J = 0.0f;
                if (motY2 < -0.16) {
                    motY2 = -0.16;
                }
            }
            final Vec3D mot = new Vec3D(motX2, motY2, motZ2);
            this.move(EnumMoveType.a, mot);
            if (this.A && this.isClimbing()) {
                motY2 = 0.2;
            }
            motY2 -= 0.08;
            motY2 *= 0.9800000190734863;
            motX2 *= friction;
            motZ2 *= friction;
            this.setMot(motX2, motY2, motZ2);
        }
        this.a((net.minecraft.world.entity.Entity)this, false);
    }
    
    public void makeSound(final String sound, final float volume, final float pitch) {
        if (sound != null) {
            final SoundEffect se = (SoundEffect)IRegistry.T.get(new MinecraftKey(sound));
            if (se != null) {
                this.playSound(se, volume, pitch);
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + sound + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    protected boolean isDropExperience() {
        return false;
    }
    
    protected void dropDeathLoot(final DamageSource damagesource, final int i, final boolean flag) {
    }
    
    public EntitySize a(final EntityPose entitypose) {
        final de.Keyle.MyPet.api.entity.EntitySize es = this.getClass().getAnnotation(de.Keyle.MyPet.api.entity.EntitySize.class);
        if (es != null) {
            final float width = es.width();
            final float height = java.lang.Float.isNaN(es.height()) ? width : es.height();
            return new EntitySize(width, height, false);
        }
        return super.a(entitypose);
    }
    
    public boolean a(final EntityHuman entityhuman) {
        return false;
    }
    
    public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
        if (this.checkInteractCooldown()) {
            return EnumInteractionResult.e;
        }
        try {
            final ItemStack itemstack = entityhuman.b(enumhand);
            EnumInteractionResult result = this.handlePlayerInteraction(entityhuman, enumhand, itemstack);
            if (!result.a() && this.getMyPet().getOwner().equals(entityhuman) && entityhuman.isSneaking()) {
                result = EnumInteractionResult.a(this.toggleSitting());
            }
            return result;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return EnumInteractionResult.e;
        }
    }
    
    protected boolean checkInteractCooldown() {
        return this.interactCooldown > 0;
    }
    
    protected void b(final BlockPosition blockposition, final IBlockData iblockdata) {
        try {
            this.playMyPetStepSound(blockposition, iblockdata);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected SoundEffect getSoundHurt(final DamageSource damagesource) {
        try {
            return (SoundEffect)IRegistry.T.get(new MinecraftKey(this.getHurtSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected SoundEffect getSoundDeath() {
        try {
            return (SoundEffect)IRegistry.T.get(new MinecraftKey(this.getMyPetDeathSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected float sp() {
        try {
            return this.getSoundSpeed();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return 1.0f;
        }
    }
    
    public void movementTick() {
        if (this.jumpDelay > 0) {
            --this.jumpDelay;
        }
        if (this.dn()) {
            this.bs = 0.0;
            this.d(this.locX(), this.locY(), this.locZ());
        }
        if (this.bs > 0.0) {
            final double newX = this.locX() + (this.bA - this.locX()) / this.bs;
            final double newY = this.locY() + (this.bB - this.locY()) / this.bs;
            final double newZ = this.locZ() + (this.bC - this.locZ()) / this.bs;
            final double d3 = MathHelper.g(this.aW - (double)this.getYRot());
            this.setYRot((float)(this.getYRot() + d3 / this.bs));
            this.setXRot((float)(this.getXRot() + (this.aT - (double)this.getXRot()) / this.bs));
            --this.bs;
            this.setPosition(newX, newY, newZ);
            this.setYawPitch(this.getYRot(), this.getXRot());
        }
        else {
            this.setMot(this.getMot().a(0.98));
        }
        final Vec3D vec3d = this.getMot();
        double motX = vec3d.getX();
        double motY = vec3d.getY();
        double motZ = vec3d.getZ();
        if (Math.abs(vec3d.getX()) < 0.003) {
            motX = 0.0;
        }
        if (Math.abs(vec3d.getY()) < 0.003) {
            motY = 0.0;
        }
        if (Math.abs(vec3d.getZ()) < 0.003) {
            motZ = 0.0;
        }
        this.setMot(motX, motY, motZ);
        this.doMyPetTick();
        if (this.bn) {
            double d4;
            if (this.aX()) {
                d4 = this.b((Tag)TagsFluid.c);
            }
            else {
                d4 = this.b((Tag)TagsFluid.b);
            }
            final boolean flag = this.isInWater() && d4 > 0.0;
            final double d5 = this.cN();
            if (flag && (!this.z || d4 > d5)) {
                this.c((Tag)TagsFluid.b);
            }
            else if (this.aX() && (!this.z || d4 > d5)) {
                this.c((Tag)TagsFluid.c);
            }
            else if ((this.z || (flag && d4 <= d5)) && this.jumpDelay == 0) {
                this.jump();
                this.jumpDelay = 10;
            }
        }
        else {
            this.jumpDelay = 0;
        }
        this.bo *= 0.98f;
        this.bq *= 0.98f;
        this.g(new Vec3D((double)this.bo, (double)this.bp, (double)this.bq));
        this.collideNearby();
    }
    
    protected boolean addPassenger(final net.minecraft.world.entity.Entity entity) {
        boolean returnVal = false;
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill != null && entity instanceof EntityPlayer && this.getOwner().equals(entity)) {
            if (entity.getVehicle() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.getPassengers().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            if (cancelled) {
                returnVal = false;
            }
            else {
                if (this.getControllerMove() instanceof MyPetAquaticMoveControl) {
                    this.switchMovement(new ControllerMove((EntityInsentient)this));
                }
                returnVal = this.mountOwner(entity);
            }
        }
        if (rideSkill != null && entity instanceof EntityMySeat) {
            if (entity.getVehicle() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.getPassengers().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            returnVal = (!cancelled && super.addPassenger(entity));
        }
        return returnVal;
    }
    
    protected boolean removePassenger(final net.minecraft.world.entity.Entity entity) {
        final boolean result = super.removePassenger(entity);
        if (this.aO() && this instanceof EntityMyAquaticPet && !(this.getControllerMove() instanceof MyPetAquaticMoveControl)) {
            this.switchMovement(new MyPetAquaticMoveControl(this));
        }
        final PlatformHelper platformHelper = (PlatformHelper)MyPetApi.getPlatformHelper();
        AxisAlignedBB bb = entity.getBoundingBox();
        bb = this.getBBAtPosition(bb, this.locX(), this.locY(), this.locZ());
        if (!platformHelper.canSpawn(this.getBukkitEntity().getLocation(), this)) {
            entity.a((net.minecraft.world.entity.Entity)this, true);
        }
        else {
            entity.setPosition(this.locX(), this.locY(), this.locZ());
        }
        return result;
    }
    
    protected AxisAlignedBB getBBAtPosition(final AxisAlignedBB bb, final double x, final double y, final double z) {
        final double width = bb.b() / 2.0;
        final double height = bb.c();
        final double depth = bb.d() / 2.0;
        return new AxisAlignedBB(x - width, y, z - depth, x + width, y + height, z + width);
    }
    
    protected void doMyPetTick() {
        try {
            ++this.bf;
            if (this.isAlive()) {
                this.getEntitySenses().a();
                final Player p = this.getOwner().getPlayer();
                if (p == null || !p.isOnline()) {
                    this.die();
                    return;
                }
                if (this.interactCooldown > 0) {
                    --this.interactCooldown;
                }
                if (!this.hasRider()) {
                    this.petTargetSelector.tick();
                    this.petPathfinderSelector.tick();
                    this.petNavigation.tick();
                }
                final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
                if (this.z && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter += (float)rideSkill.getFlyRegenRate().getValue().doubleValue();
                    if (this.limitCounter > rideSkill.getFlyLimit().getValue().doubleValue()) {
                        this.limitCounter = rideSkill.getFlyLimit().getValue().floatValue();
                    }
                }
            }
            this.mobTick();
            this.getControllerMove().a();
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
    
    public int d(final float f, final float f1) {
        if (!this.isFlying) {
            return super.d(f, f1);
        }
        return 0;
    }
    
    public void g(final Vec3D vec3d) {
        if (!this.hasRider || !this.isVehicle()) {
            super.g(vec3d);
            return;
        }
        if (this.z && this.isFlying) {
            this.isFlying = false;
            this.J = 0.0f;
        }
        EntityLiving passenger = null;
        if (!this.indirectRiding) {
            passenger = (EntityLiving)this.cB();
        }
        else {
            passenger = (EntityLiving)this.cB().cB();
        }
        if (passenger == null) {
            super.g(vec3d);
            return;
        }
        if (this.a((Tag)TagsFluid.b) && !this.bC()) {
            this.setMot(this.getMot().add(0.0, 0.4, 0.0));
        }
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill == null || !rideSkill.getActive().getValue()) {
            passenger.stopRiding();
            return;
        }
        if (this.indirectRiding) {
            final net.minecraft.world.entity.Entity cb = this.cB();
            if (cb instanceof final EntityMySeat seat) {
                seat.x = this.getYRot();
                seat.setYRot(passenger.getYRot());
                seat.setXRot(passenger.getXRot() * 0.5f);
                final EntityMySeat entityMySeat = seat;
                final float yRot = this.getYRot();
                this.aX = yRot;
                entityMySeat.aZ = yRot;
            }
        }
        this.x = this.getYRot();
        this.setYRot(passenger.getYRot());
        this.setXRot(passenger.getXRot() * 0.5f);
        this.setYawPitch(this.getYRot(), this.getXRot());
        final float yRot2 = this.getYRot();
        this.aX = yRot2;
        this.aZ = yRot2;
        final double motionSideways = passenger.bo;
        double motionForward = passenger.bq * 2.0f;
        if (motionForward <= 0.0) {
            motionForward *= 0.5;
        }
        float speed = 0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f);
        double jumpHeight = Util.clamp(1.0 + rideSkill.getJumpHeight().getValue().doubleValue(), 0.0, 10.0);
        float ascendSpeed = 0.2f;
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.HungerSystem.AFFECT_RIDE_SPEED) {
            final double factor = Math.log10(this.myPet.getSaturation()) / 2.0;
            speed *= (float)factor;
            jumpHeight *= factor;
            ascendSpeed *= (float)factor;
        }
        this.ride(motionSideways, motionForward, vec3d.getY(), speed);
        if (Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING) {
            final double delta = Math.pow(this.locX() - this.u, 2.0) + Math.pow(this.locY() - this.v, 2.0) + Math.pow(this.locZ() - this.w, 2.0);
            final float deltaAngle = Math.abs(this.getYRot() - this.x) + Math.abs(this.getXRot() - this.y);
            if (delta > 0.00390625 || deltaAngle > 10.0f) {
                final Location to = this.getBukkitEntity().getLocation();
                final Location from = new Location((org.bukkit.World)this.t.getWorld(), this.u, this.v, this.w, this.x, this.y);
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
                if (this.z) {
                    jumpHeight = new BigDecimal(jumpHeight).setScale(1, 4).doubleValue();
                    final String jumpHeightString = JumpHelper.JUMP_FORMAT.format(jumpHeight);
                    Double jumpVelocity = JumpHelper.JUMP_MAP.get(jumpHeightString);
                    jumpVelocity = ((jumpVelocity == null) ? 0.44161199999510264 : jumpVelocity);
                    this.setMot(this.getMot().getX(), (double)jumpVelocity, this.getMot().getZ());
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
                    if (this.canFly && this.getMot().getY() < ascendSpeed) {
                        this.setMot(this.getMot().getX(), (double)ascendSpeed, this.getMot().getZ());
                        this.J = 0.0f;
                        this.isFlying = true;
                    }
                }
                else if (this.bC() && this.aO()) {
                    if (this.getMot().getY() < ascendSpeed) {
                        this.setMot(this.getMot().getX(), (double)ascendSpeed, this.getMot().getZ());
                    }
                }
                else if (this instanceof EntityMyDolphin && this.t.getType(this.ay()).getMaterial().isLiquid() && ((EntityMyDolphin)this).canDolphinjump) {
                    this.setMot(this.getMot().getX(), (double)(ascendSpeed * 4.0f), this.getMot().getZ());
                    ((EntityMyDolphin)this).canDolphinjump = false;
                }
            }
            else {
                this.flyCheckCounter = 0;
            }
        }
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER > 0.0) {
            final double dX = this.locX() - this.u;
            final double dY = Math.max(0.0, this.locY() - this.v);
            final double dZ = this.locZ() - this.w;
            if (dX != 0.0 || dY != 0.0 || dZ != 0.0) {
                final double distance = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                if (this.isFlying && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter -= (float)distance;
                }
                this.myPet.decreaseSaturation(Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER * distance);
                final double factor2 = Math.log10(this.myPet.getSaturation()) / 2.0;
                this.getAttributeInstance(GenericAttributes.d).setValue(0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f) * factor2);
                this.r((float)this.getAttributeInstance(GenericAttributes.d).getValue());
            }
        }
    }
    
    public void tick() {
        super.tick();
        try {
            this.onLivingUpdate();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected SoundEffect getSoundAmbient() {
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
    
    public void burnFromLava() {
        if (!(this.getMyPet() instanceof MyPetLavaEntity)) {
            super.burnFromLava();
        }
    }
    
    public DamageSource dW() {
        if (this.deathReason != null) {
            return this.deathReason;
        }
        return super.dW();
    }
    
    public UUID getUniqueID() {
        return this.aj;
    }
    
    public boolean floatsInLava() {
        return false;
    }
    
    public boolean specialFloat() {
        return false;
    }
    
    public void switchMovement(final ControllerMove mvcontrol) {
        this.bM = mvcontrol;
    }
    
    protected NavigationAbstract setSpecialNav() {
        return this.bO;
    }
    
    public boolean mountOwner(final net.minecraft.world.entity.Entity owner) {
        this.ejectPassengers();
        if (owner == null) {
            return false;
        }
        if (!this.indirectRiding) {
            return super.addPassenger(owner);
        }
        return EntityMySeat.mountToPet(owner, (net.minecraft.world.entity.Entity)this);
    }
    
    static /* synthetic */ void access$001(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.setCustomName(x1);
    }
    
    static /* synthetic */ void access$101(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.setCustomName(x1);
    }
    
    static {
        POTION_PARTICLE_WATCHER = EntityInsentient.Z;
        jump = ReflectionUtil.getField(EntityLiving.class, "bn");
    }
    
    private static class MountEventWrapper
    {
        public static boolean callEvent(final CraftEntity player, final CraftMyPet pet) {
            final Event event = (Event)new EntityMountEvent((Entity)player, (Entity)pet);
            Bukkit.getPluginManager().callEvent(event);
            return ((Cancellable)event).isCancelled();
        }
    }
}

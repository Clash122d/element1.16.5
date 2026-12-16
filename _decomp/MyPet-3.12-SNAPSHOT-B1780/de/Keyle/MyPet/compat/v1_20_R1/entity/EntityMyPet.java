// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity;

import org.bukkit.event.Cancellable;
import org.spigotmc.event.entity.EntityMountEvent;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftEntity;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.compat.v1_20_R1.entity.types.EntityMyDolphin;
import de.Keyle.MyPet.api.entity.JumpHelper;
import java.math.BigDecimal;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.phys.AxisAlignedBB;
import de.Keyle.MyPet.compat.v1_20_R1.PlatformHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.MyPetFlyingMoveControl;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.MyPetAquaticMoveControl;
import com.google.common.base.Preconditions;
import de.Keyle.MyPet.api.skill.skills.Ride;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.tags.TagsFluid;
import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundCategory;
import net.minecraft.core.Holder;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import de.Keyle.MyPet.api.entity.MyPetBaby;
import net.minecraft.util.MathHelper;
import de.Keyle.MyPet.api.player.DonateCheck;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import de.Keyle.MyPet.compat.v1_20_R1.entity.types.EntityMySeat;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftPlayer;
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
import org.bukkit.craftbukkit.v1_20_R1.util.CraftChatMessage;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.player.Permissions;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftLivingEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.BehaviorDuelTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.BehaviorFarmTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.BehaviorAggressiveTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.ControlTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.HurtByTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.target.OwnerHurtByTarget;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.RandomLookaround;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.LookAtPlayer;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.MyPetRandomStroll;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.FollowOwner;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.Control;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.attack.RangedAttack;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.Sprint;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.Float;
import org.bukkit.craftbukkit.v1_20_R1.attribute.CraftAttributeMap;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.navigation.VanillaNavigation;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.World;
import java.lang.reflect.Field;
import net.minecraft.world.entity.ai.attributes.AttributeMapBase;
import net.minecraft.world.damagesource.DamageSource;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.Sit;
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
    protected EntityLiving bU;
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
    protected float maxTurn;
    private static final Field jump;
    
    public EntityMyPet(final World world, final MyPet myPet) {
        super((EntityTypes)((EntityRegistry)MyPetApi.getEntityRegistry()).getEntityType(myPet.getPetType()), world);
        this.bU = null;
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
        this.maxTurn = 20.0f;
        try {
            this.replaceCraftAttributes();
            this.myPet = myPet;
            this.isMyPet = true;
            this.d_();
            this.petPathfinderSelector = new AIGoalSelector(0);
            this.petTargetSelector = new AIGoalSelector(Configuration.Entity.SKIP_TARGET_AI_TICKS);
            this.walkSpeed = MyPetApi.getMyPetInfo().getSpeed(myPet.getPetType());
            this.bN = this.setSpecialNav();
            this.petNavigation = new VanillaNavigation(this);
            this.sitPathfinder = new Sit(this);
            this.a(GenericAttributes.a).a(2.147483647E9);
            this.t((float)myPet.getHealth());
            this.updateNameTag();
            this.a(GenericAttributes.d).a(this.walkSpeed);
            this.setPathfinder();
            this.updateVisuals();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void replaceCraftAttributes() {
        final Field craftAttributesField = ReflectionUtil.getField(EntityLiving.class, "craftAttributes");
        final CraftAttributeMap craftAttributes = new CraftAttributeMap(this.eM());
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
        this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.1f, this.dd() + 1.3, 20));
        this.petPathfinderSelector.addGoal("Control", new Control(this, 0.1f));
        this.petPathfinderSelector.addGoal("FollowOwner", new FollowOwner(this, Configuration.Entity.MYPET_FOLLOW_START_DISTANCE, 2.0f, 16.0f));
        if (!(this instanceof EntityMyAquaticPet) && !(this instanceof EntityMyFlyingPet)) {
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
    
    public AttributeMapBase eM() {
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
        return this.bN();
    }
    
    public void setLocation(final Location loc) {
        this.e(loc.getX(), loc.getY(), loc.getZ());
        this.a(loc.getPitch(), loc.getYaw());
    }
    
    public AIGoalSelector getPathfinder() {
        return this.petPathfinderSelector;
    }
    
    public AIGoalSelector getTargetSelector() {
        return this.petTargetSelector;
    }
    
    public boolean hasTarget() {
        if (this.bU != null) {
            if (this.bU.bs()) {
                return true;
            }
            this.bU = null;
        }
        return false;
    }
    
    public TargetPriority getTargetPriority() {
        return this.targetPriority;
    }
    
    public LivingEntity getMyPetTarget() {
        if (this.bU != null) {
            if (this.bU.bs()) {
                return (LivingEntity)this.bU.getBukkitEntity();
            }
            this.bU = null;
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
            this.bU = ((CraftLivingEntity)entity).getHandle();
        }
    }
    
    public void forgetTarget() {
        this.bU = null;
        this.targetPriority = TargetPriority.None;
    }
    
    public void b(final IChatBaseComponent ignored) {
        this.updateNameTag();
    }
    
    public void updateNameTag() {
        try {
            if (this.cy()) {
                String prefix = Configuration.Name.Tag.PREFIX;
                String suffix = Configuration.Name.Tag.SUFFIX;
                prefix = prefix.replace("<owner>", this.getOwner().getName());
                prefix = prefix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                suffix = suffix.replace("<owner>", this.getOwner().getName());
                suffix = suffix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                this.n(this.cy());
                String name = this.myPet.getPetName();
                if (!Permissions.has(this.getOwner(), "MyPet.command.name.color")) {
                    name = ChatColor.stripColor(name);
                }
                super.b(CraftChatMessage.fromStringOrNull(Util.cutString(prefix + name + suffix, 64)));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public IChatBaseComponent ab() {
        try {
            return CraftChatMessage.fromStringOrNull(this.myPet.getPetName());
        }
        catch (final Exception e) {
            return super.ab();
        }
    }
    
    public boolean cy() {
        return Configuration.Name.Tag.SHOW;
    }
    
    public void n(final boolean ignored) {
        super.n(Configuration.Name.Tag.SHOW);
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
        this.aj().b((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)color.asRGB());
    }
    
    public void hidePotionParticles() {
        int potionEffects = 0;
        if (!this.eo().isEmpty()) {
            potionEffects = PotionUtil.a(this.eo());
        }
        this.aj().b((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)potionEffects);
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
                        this.h((EntityLiving)null);
                    }
                    return false;
                }
            }
            damageEntity = entity.a(this.dJ().b((EntityLiving)this), (float)damage);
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
    
    public boolean fH() {
        return false;
    }
    
    public CraftMyPet getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPet(this.dI().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        new BukkitRunnable() {
            public void run() {
                final EntityPlayer player = (EntityPlayer)entityhuman;
                if (player.getBukkitEntity().isOnline()) {
                    player.a(entityhuman.bR);
                }
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
        if (itemStack != null && itemStack.d() == Items.tQ) {
            ((EntityPlayer)entityhuman).c.a((Packet)new PacketPlayOutAttachEntity((net.minecraft.world.entity.Entity)this, (net.minecraft.world.entity.Entity)null));
        }
        if (enumhand == EnumHand.b) {
            return EnumInteractionResult.a;
        }
        final Player owner = this.getOwner().getPlayer();
        if (this.isMyPet() && this.myPet.getOwner().equals(entityhuman)) {
            if (((Configuration.Skilltree.Skill.Ride.RIDE_ITEM == null && !this.canEat(itemStack) && !owner.isSneaking()) || (Configuration.Skilltree.Skill.Ride.RIDE_ITEM != null && Configuration.Skilltree.Skill.Ride.RIDE_ITEM.compare(itemStack))) && this.myPet.getSkills().isActive(RideImpl.class) && this.canMove()) {
                if (Permissions.hasExtended(owner, "MyPet.extended.ride")) {
                    ((CraftPlayer)owner).getHandle().k((net.minecraft.world.entity.Entity)this);
                    return EnumInteractionResult.b;
                }
                this.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner()), 2000);
            }
            if (Configuration.Skilltree.Skill.CONTROL_ITEM.compare(itemStack) && this.myPet.getSkills().isActive(ControlImpl.class)) {
                return EnumInteractionResult.b;
            }
            if (itemStack != null) {
                if (itemStack.d() == Items.tR && itemStack.A() && Permissions.has(this.getOwner(), "MyPet.command.name") && Permissions.hasExtended(this.getOwner(), "MyPet.extended.nametag")) {
                    final String name = itemStack.y().getString();
                    this.getMyPet().setPetName(name);
                    access$001(this, CraftChatMessage.fromStringOrNull("-"));
                    this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", this.myPet.getOwner()), name));
                    if (!entityhuman.fO().d) {
                        itemStack.h(1);
                    }
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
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
                    if (saturation > 0.0 && this.er() < this.myPet.getMaxHealth()) {
                        final MyPetFeedEvent feedEvent = new MyPetFeedEvent(this.getMyPet(), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(itemStack), saturation, MyPetFeedEvent.Result.Heal);
                        Bukkit.getPluginManager().callEvent((Event)feedEvent);
                        if (!feedEvent.isCancelled()) {
                            saturation = feedEvent.getSaturation();
                            final double missingHealth = this.myPet.getMaxHealth() - this.er();
                            this.heal((float)Math.min(saturation, missingHealth), EntityRegainHealthEvent.RegainReason.EATING);
                            used = true;
                        }
                    }
                    if (used) {
                        if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                            itemStack.h(1);
                            if (itemStack.L() <= 0) {
                                entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                            }
                        }
                        MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, (double)this.cF(), 0.0), ParticleCompat.HEART.get(), 0.5f, 0.5f, 0.5f, 0.5f, 5, 20);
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
        else if (itemStack != null && itemStack.d() == Items.tR && itemStack.A()) {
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
            if (!this.bN()) {
                this.hasRider = false;
                this.r(0.5f);
                final Location playerLoc = this.getOwner().getPlayer().getLocation();
                final Location petLoc = this.getBukkitEntity().getLocation();
                petLoc.setYaw(playerLoc.getYaw());
                petLoc.setPitch(playerLoc.getPitch());
            }
        }
        else if (this.bN()) {
            for (final net.minecraft.world.entity.Entity e : this.cN()) {
                final net.minecraft.world.entity.Entity ridingEntity = (e instanceof EntityMySeat) ? e.cO() : e;
                if (ridingEntity instanceof EntityPlayer && this.getOwner().equals(ridingEntity)) {
                    this.hasRider = true;
                    this.r(1.0f);
                    this.petTargetSelector.finish();
                    this.petPathfinderSelector.finish();
                }
                else {
                    ridingEntity.Y();
                }
            }
        }
        if (this.sitPathfinder.isSitting() && this.sitCounter-- <= 0) {
            MyPetApi.getPlatformHelper().playParticleEffect(this.getOwner().getPlayer(), this.getBukkitEntity().getLocation().add(0.0, (double)(this.cF() + 1.0f), 0.0), ParticleCompat.BARRIER.get(), 0.0f, 0.0f, 0.0f, 5.0f, 1, 32, ParticleCompat.BARRIER_BLOCK_DATA);
            this.sitCounter = 60;
        }
        final Player p = this.myPet.getOwner().getPlayer();
        if (p != null && p.isOnline() && !p.isDead()) {
            if (p.isSneaking() != this.bP()) {
                this.f(!this.bP());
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
            if (!this.cb() && this.getOwner().getDonationRank() != DonateCheck.DonationRank.None && this.donatorParticleCounter-- <= 0) {
                this.donatorParticleCounter = 20 + this.ec().a(10);
                MyPetApi.getPlatformHelper().playParticleEffect(this.getBukkitEntity().getLocation().add(0.0, 1.0, 0.0), ParticleCompat.VILLAGER_HAPPY.get(), 0.4f, 0.4f, 0.4f, 0.4f, 5, 10);
            }
        }
    }
    
    public float er() {
        double health = super.er();
        final double maxHealth = this.myPet.getMaxHealth();
        if (health > maxHealth) {
            this.t((float)maxHealth);
            health = super.er();
        }
        return (float)health;
    }
    
    public void t(final float f) {
        double deltaHealth = super.er();
        final double maxHealth = this.myPet.getMaxHealth();
        final boolean silent = this.a(GenericAttributes.a).f() != maxHealth;
        this.a(GenericAttributes.a).a(maxHealth);
        super.t(MathHelper.a(f, 0.0f, (float)maxHealth));
        final double health = super.er();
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
    
    public void a(final DamageSource damagesource) {
        super.a(this.deathReason = damagesource);
    }
    
    public float getSoundSpeed() {
        float pitchAddition = 0.0f;
        if (this.getMyPet() instanceof MyPetBaby && ((MyPetBaby)this.getMyPet()).isBaby()) {
            pitchAddition += 0.5f;
        }
        return (this.af.i() - this.af.i()) * 0.2f + 1.0f + pitchAddition;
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
            final SoundEffect se = (SoundEffect)BuiltInRegistries.c.a(new MinecraftKey(this.getLivingSound()));
            if (se != null) {
                for (int j = 0; j < this.dI().v().size(); ++j) {
                    final EntityPlayer entityplayer = this.dI().v().get(j);
                    float volume = 1.0f;
                    if (MyPetApi.getPlayerManager().isMyPetPlayer((Player)entityplayer.getBukkitEntity())) {
                        volume = MyPetApi.getPlayerManager().getMyPetPlayer((Player)entityplayer.getBukkitEntity()).getPetLivingSoundVolume();
                    }
                    final double deltaX = this.dn() - entityplayer.dn();
                    final double deltaY = this.dp() - entityplayer.dp();
                    final double deltaZ = this.dt() - entityplayer.dt();
                    final double maxDistance = (volume > 1.0f) ? (16.0f * volume) : 16.0;
                    if (deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ < maxDistance * maxDistance) {
                        entityplayer.c.a((Packet)new PacketPlayOutNamedSoundEffect(Holder.a((Object)se), SoundCategory.f, this.dn(), this.dp(), this.dt(), volume, this.getSoundSpeed(), 1L));
                    }
                }
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + this.getLivingSound() + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    public net.minecraft.world.entity.Entity cO() {
        return this.cN().isEmpty() ? null : this.cN().get(0);
    }
    
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.a(TagsFluid.a)) {
            final double locY = this.dp();
            final float speed = 0.8f;
            final float swimmSpeed = 0.02f;
            this.a(swimmSpeed, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.a(EnumMoveType.a, this.dl());
            final double motX = this.dl().a() * speed;
            double motY = this.dl().b() * 0.800000011920929;
            final double motZ = this.dl().c() * speed;
            motY -= 0.02;
            if (this.O && this.g(this.dl().a(), this.dl().b() + 0.6000000238418579 - this.dp() + locY, this.dl().c())) {
                motY = 0.30000001192092896;
            }
            this.o(motX, motY, motZ);
        }
        else if (this.a(TagsFluid.b)) {
            final double locY = this.dp();
            this.a(0.02f, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.a(EnumMoveType.a, this.dl());
            final double motX = this.dl().a() * 0.5;
            double motY = this.dl().b() * 0.5;
            final double motZ = this.dl().c() * 0.5;
            motY -= 0.02;
            if (this.O && this.g(this.dl().a(), this.dl().b() + 0.6000000238418579 - this.dp() + locY, this.dl().c())) {
                motY = 0.30000001192092896;
            }
            this.o(motX, motY, motZ);
        }
        else {
            final double minY = this.cE().b;
            float friction = 0.91f;
            if (this.aJ) {
                friction = this.dI().a_(new BlockPosition(MathHelper.a(this.dn()), MathHelper.a(minY) - 1, MathHelper.a(this.dt()))).b().h() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX2 = this.dl().a();
            double motY2 = this.dl().b();
            double motZ2 = this.dl().c();
            if (this.i_()) {
                final float swimmSpeed = 0.16f;
                motX2 = MathHelper.a(motX2, (double)(-swimmSpeed), (double)swimmSpeed);
                motZ2 = MathHelper.a(motZ2, (double)(-swimmSpeed), (double)swimmSpeed);
                this.Z = 0.0f;
                if (motY2 < -0.16) {
                    motY2 = -0.16;
                }
            }
            final Vec3D mot = new Vec3D(motX2, motY2, motZ2);
            this.a(EnumMoveType.a, mot);
            if (this.O && this.i_()) {
                motY2 = 0.2;
            }
            motY2 -= 0.08;
            motY2 *= 0.9800000190734863;
            motX2 *= friction;
            motZ2 *= friction;
            this.o(motX2, motY2, motZ2);
        }
        this.a((net.minecraft.world.entity.Entity)this, false);
    }
    
    public void makeSound(final String sound, final float volume, final float pitch) {
        if (sound != null) {
            final SoundEffect se = (SoundEffect)BuiltInRegistries.c.a(new MinecraftKey(sound));
            if (se != null) {
                this.a(se, volume, pitch);
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + sound + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    public boolean dY() {
        return false;
    }
    
    protected void a(final DamageSource damagesource, final int i, final boolean flag) {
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
            if (!result.a() && this.getMyPet().getOwner().equals(entityhuman) && entityhuman.bP()) {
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
    
    protected SoundEffect d(final DamageSource damagesource) {
        try {
            return (SoundEffect)BuiltInRegistries.c.a(new MinecraftKey(this.getHurtSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected SoundEffect g_() {
        try {
            return (SoundEffect)BuiltInRegistries.c.a(new MinecraftKey(this.getMyPetDeathSound()));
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
    
    public void b_() {
        if (this.jumpDelay > 0) {
            --this.jumpDelay;
        }
        if (this.dH()) {
            this.bp = 0.0;
            this.f(this.dn(), this.dp(), this.dt());
        }
        if (this.bp > 0.0) {
            final double newX = this.dn() + (this.bx - this.dn()) / this.bp;
            final double newY = this.dp() + (this.by - this.dp()) / this.bp;
            final double newZ = this.dt() + (this.bz - this.dt()) / this.bp;
            final double d3 = MathHelper.e(this.aU - (double)this.dy());
            this.a_((float)(this.dy() + d3 / this.bp));
            this.b_((float)(this.dA() + (this.aR.b() - (double)this.dA()) / this.bp));
            --this.bp;
            this.e(newX, newY, newZ);
            this.a(this.dy(), this.dA());
        }
        else {
            this.f(this.dl().a(0.98));
        }
        final Vec3D vec3d = this.dl();
        double motX = vec3d.a();
        double motY = vec3d.b();
        double motZ = vec3d.c();
        if (Math.abs(vec3d.a()) < 0.003) {
            motX = 0.0;
        }
        if (Math.abs(vec3d.b()) < 0.003) {
            motY = 0.0;
        }
        if (Math.abs(vec3d.c()) < 0.003) {
            motZ = 0.0;
        }
        this.o(motX, motY, motZ);
        this.doMyPetTick();
        if (this.bk) {
            double d4;
            if (this.bi()) {
                d4 = this.b(TagsFluid.b);
            }
            else {
                d4 = this.b(TagsFluid.a);
            }
            final boolean flag = this.aV() && d4 > 0.0;
            final double d5 = this.dc();
            if (flag && (!this.aJ || d4 > d5)) {
                this.c(TagsFluid.a);
            }
            else if (this.bi() && (!this.aJ || d4 > d5)) {
                this.c(TagsFluid.b);
            }
            else if ((this.aJ || (flag && d4 <= d5)) && this.jumpDelay == 0) {
                this.eW();
                this.jumpDelay = 10;
            }
        }
        else {
            this.jumpDelay = 0;
        }
        this.bl *= 0.98f;
        this.bn *= 0.98f;
        this.h(new Vec3D((double)this.bl, (double)this.bm, (double)this.bn));
        this.fd();
    }
    
    protected void m(final net.minecraft.world.entity.Entity entity) {
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill != null && entity instanceof EntityPlayer && this.getOwner().equals(entity)) {
            if (entity.cW() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.cN().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            if (!cancelled) {
                if (this.G() instanceof MyPetAquaticMoveControl || this.G() instanceof MyPetFlyingMoveControl) {
                    this.switchMovement(new ControllerMove((EntityInsentient)this));
                }
                this.mountOwner(entity);
            }
        }
        if (rideSkill != null && entity instanceof EntityMySeat) {
            if (entity.cW() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.cN().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            if (!cancelled) {
                super.m(entity);
            }
        }
    }
    
    protected boolean removePassenger(final net.minecraft.world.entity.Entity entity) {
        final boolean result = super.removePassenger(entity);
        if (this.aY() && this instanceof EntityMyAquaticPet && !(this.G() instanceof MyPetAquaticMoveControl)) {
            this.switchMovement(new MyPetAquaticMoveControl(this));
        }
        if (this instanceof EntityMyFlyingPet && !(this.G() instanceof MyPetFlyingMoveControl)) {
            this.switchMovement(new MyPetFlyingMoveControl(this, this.maxTurn));
        }
        final PlatformHelper platformHelper = (PlatformHelper)MyPetApi.getPlatformHelper();
        AxisAlignedBB bb = entity.cE();
        bb = this.getBBAtPosition(bb, this.dn(), this.dp(), this.dt());
        if (!platformHelper.canSpawn(this.getBukkitEntity().getLocation(), this)) {
            entity.a((net.minecraft.world.entity.Entity)this, true);
        }
        else {
            entity.e(this.dn(), this.dp(), this.dt());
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
            ++this.bc;
            if (this.bs()) {
                this.K().a();
                final Player p = this.getOwner().getPlayer();
                if (p == null || !p.isOnline()) {
                    this.ai();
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
                if (this.aJ && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter += (float)rideSkill.getFlyRegenRate().getValue().doubleValue();
                    if (this.limitCounter > rideSkill.getFlyLimit().getValue().doubleValue()) {
                        this.limitCounter = rideSkill.getFlyLimit().getValue().floatValue();
                    }
                }
            }
            this.W();
            this.G().a();
            this.E().a();
            this.I().b();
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
    
    public void h(final Vec3D vec3d) {
        if (!this.hasRider || !this.bN()) {
            super.h(vec3d);
            return;
        }
        if (this.aJ && this.isFlying) {
            this.isFlying = false;
            this.Z = 0.0f;
        }
        EntityLiving passenger = null;
        if (!this.indirectRiding) {
            passenger = (EntityLiving)this.cO();
        }
        else {
            passenger = (EntityLiving)this.cO().cO();
        }
        if (passenger == null) {
            super.h(vec3d);
            return;
        }
        if (this.a(TagsFluid.a) && this.bO()) {
            this.f(this.dl().b(0.0, 0.4, 0.0));
        }
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill == null || !rideSkill.getActive().getValue()) {
            passenger.Y();
            return;
        }
        if (this.indirectRiding) {
            final net.minecraft.world.entity.Entity co = this.cO();
            if (co instanceof final EntityMySeat seat) {
                seat.M = this.dy();
                seat.a_(passenger.dy());
                seat.b_(passenger.dA() * 0.5f);
                final EntityMySeat entityMySeat = seat;
                final float dy = this.dy();
                this.aV = dy;
                entityMySeat.aX = dy;
            }
        }
        this.M = this.dy();
        this.a_(passenger.dy());
        this.b_(passenger.dA() * 0.5f);
        this.a(this.dy(), this.dA());
        final float dy2 = this.dy();
        this.aV = dy2;
        this.aX = dy2;
        final double motionSideways = passenger.bl;
        double motionForward = passenger.bn * 2.0f;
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
        this.ride(motionSideways, motionForward, vec3d.b(), speed);
        if (Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING) {
            final double delta = Math.pow(this.dn() - this.J, 2.0) + Math.pow(this.dp() - this.K, 2.0) + Math.pow(this.dt() - this.L, 2.0);
            final float deltaAngle = Math.abs(this.dy() - this.M) + Math.abs(this.dA() - this.N);
            if (delta > 0.00390625 || deltaAngle > 10.0f) {
                final Location to = this.getBukkitEntity().getLocation();
                final Location from = new Location((org.bukkit.World)this.dI().getWorld(), this.J, this.K, this.L, this.M, this.N);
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
        if (EntityMyPet.jump != null && this.bN()) {
            boolean doJump = false;
            if (EntityMyPet.jump != null) {
                try {
                    doJump = EntityMyPet.jump.getBoolean(passenger);
                }
                catch (final IllegalAccessException ex) {}
            }
            if (doJump) {
                if (this.aJ) {
                    jumpHeight = new BigDecimal(jumpHeight).setScale(1, 4).doubleValue();
                    final String jumpHeightString = JumpHelper.JUMP_FORMAT.format(jumpHeight);
                    Double jumpVelocity = JumpHelper.JUMP_MAP.get(jumpHeightString);
                    jumpVelocity = ((jumpVelocity == null) ? 0.44161199999510264 : jumpVelocity);
                    this.o(this.dl().a(), (double)jumpVelocity, this.dl().c());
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
                    if (this.canFly && this.dl().b() < ascendSpeed) {
                        this.o(this.dl().a(), (double)ascendSpeed, this.dl().c());
                        this.Z = 0.0f;
                        this.isFlying = true;
                    }
                }
                else if (!this.bO() && this.aY()) {
                    if (this.dl().b() < ascendSpeed) {
                        this.o(this.dl().a(), (double)ascendSpeed, this.dl().c());
                    }
                }
                else if (this instanceof EntityMyDolphin && this.dI().a_(this.aE()).k() && ((EntityMyDolphin)this).canDolphinjump) {
                    this.o(this.dl().a(), (double)(ascendSpeed * 4.0f), this.dl().c());
                    ((EntityMyDolphin)this).canDolphinjump = false;
                }
            }
            else {
                this.flyCheckCounter = 0;
            }
        }
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER > 0.0) {
            final double dX = this.dn() - this.J;
            final double dY = Math.max(0.0, this.dp() - this.K);
            final double dZ = this.dt() - this.L;
            if (dX != 0.0 || dY != 0.0 || dZ != 0.0) {
                final double distance = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                if (this.isFlying && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter -= (float)distance;
                }
                this.myPet.decreaseSaturation(Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER * distance);
                final double factor2 = Math.log10(this.myPet.getSaturation()) / 2.0;
                this.a(GenericAttributes.d).a(0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f) * factor2);
                this.w((float)this.a(GenericAttributes.d).f());
            }
        }
    }
    
    public void l() {
        super.l();
        try {
            this.onLivingUpdate();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected SoundEffect s() {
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
    
    public void au() {
        if (!(this.getMyPet() instanceof MyPetLavaEntity)) {
            super.au();
        }
    }
    
    public DamageSource et() {
        if (this.deathReason != null) {
            return this.deathReason;
        }
        return super.et();
    }
    
    public UUID getUniqueID() {
        return this.ax;
    }
    
    public boolean floatsInLava() {
        return false;
    }
    
    public boolean specialFloat() {
        return false;
    }
    
    public void switchMovement(final ControllerMove mvcontrol) {
        this.bL = mvcontrol;
    }
    
    protected NavigationAbstract setSpecialNav() {
        return this.bN;
    }
    
    public void mountOwner(final net.minecraft.world.entity.Entity owner) {
        this.bz();
        if (owner != null) {
            if (!this.indirectRiding) {
                super.m(owner);
            }
            else {
                EntityMySeat.mountToPet(owner, (net.minecraft.world.entity.Entity)this);
            }
        }
    }
    
    public boolean bO() {
        return true;
    }
    
    static /* synthetic */ void access$001(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.b(x1);
    }
    
    static /* synthetic */ void access$101(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.b(x1);
    }
    
    static {
        POTION_PARTICLE_WATCHER = EntityInsentient.an;
        jump = ReflectionUtil.getField(EntityLiving.class, "bk");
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

// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity;

import org.bukkit.event.Cancellable;
import org.bukkit.event.entity.EntityMountEvent;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftEntity;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetLavaEntity;
import de.Keyle.MyPet.compat.v1_21_R1.entity.types.EntityMyDolphin;
import de.Keyle.MyPet.api.entity.JumpHelper;
import java.math.BigDecimal;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.phys.AxisAlignedBB;
import de.Keyle.MyPet.compat.v1_21_R1.PlatformHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.MyPetFlyingMoveControl;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.MyPetAquaticMoveControl;
import com.google.common.base.Preconditions;
import de.Keyle.MyPet.api.skill.skills.Ride;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.server.level.WorldServer;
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
import de.Keyle.MyPet.compat.v1_21_R1.entity.types.EntityMySeat;
import java.util.Objects;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftItemStack;
import net.minecraft.core.component.DataComponents;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftPlayer;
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
import net.minecraft.world.item.alchemy.PotionContents;
import org.bukkit.Color;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetInventoryActionEvent;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.ConfigItem;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.v1_21_R1.util.CraftChatMessage;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.player.Permissions;
import net.minecraft.network.chat.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_21_R1.entity.CraftLivingEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.BehaviorDuelTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.BehaviorFarmTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.BehaviorAggressiveTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.ControlTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.HurtByTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.target.OwnerHurtByTarget;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.RandomLookaround;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.LookAtPlayer;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.MyPetRandomStroll;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.FollowOwner;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.Control;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.attack.RangedAttack;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.Sprint;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.Float;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_21_R1.attribute.CraftAttributeMap;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.navigation.VanillaNavigation;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.World;
import java.lang.reflect.Field;
import net.minecraft.world.entity.ai.attributes.AttributeMapBase;
import net.minecraft.world.damagesource.DamageSource;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.Sit;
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
    protected EntityLiving ce;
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
        this.ce = null;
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
            this.setBukkitEntity();
            this.myPet = myPet;
            this.isMyPet = true;
            this.i_();
            this.petPathfinderSelector = new AIGoalSelector(0);
            this.petTargetSelector = new AIGoalSelector(Configuration.Entity.SKIP_TARGET_AI_TICKS);
            this.walkSpeed = MyPetApi.getMyPetInfo().getSpeed(myPet.getPetType());
            this.bV = this.setSpecialNav();
            this.petNavigation = new VanillaNavigation(this);
            this.sitPathfinder = new Sit(this);
            this.f(GenericAttributes.s).a(2.147483647E9);
            this.v((float)myPet.getHealth());
            this.updateNameTag();
            this.f(GenericAttributes.v).a(this.walkSpeed);
            this.setPathfinder();
            this.updateVisuals();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void replaceCraftAttributes() {
        final Field craftAttributesField = ReflectionUtil.getField(EntityLiving.class, "craftAttributes");
        final CraftAttributeMap craftAttributes = new CraftAttributeMap(this.eS());
        ReflectionUtil.setFinalFieldValue(craftAttributesField, this, craftAttributes);
    }
    
    protected void initAttributes() {
    }
    
    protected void setBukkitEntity() {
        final Field leField = ReflectionUtil.getField(Entity.class, "bukkitEntity");
        ReflectionUtil.setFieldValue(leField, this, this.getBukkitEntity());
    }
    
    public boolean isMyPet() {
        return this.isMyPet;
    }
    
    public void setPathfinder() {
        this.petPathfinderSelector.addGoal("Float", new Float(this));
        this.petPathfinderSelector.addGoal("Sit", this.sitPathfinder);
        this.petPathfinderSelector.addGoal("Sprint", new Sprint(this, 0.25f));
        this.petPathfinderSelector.addGoal("RangedTarget", new RangedAttack(this, -0.1f, 12.0f));
        this.petPathfinderSelector.addGoal("Control", new Control(this, 0.1f));
        this.petPathfinderSelector.addGoal("FollowOwner", new FollowOwner(this, Configuration.Entity.MYPET_FOLLOW_START_DISTANCE, 2.0f, 16.0f));
        if (!(this instanceof EntityMyAquaticPet) && !(this instanceof EntityMyFlyingPet)) {
            this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.1f, this.dj() + 1.3, 20));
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
    
    public AttributeMapBase eS() {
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
        return this.bT();
    }
    
    public void setLocation(final Location loc) {
        this.a_(loc.getX(), loc.getY(), loc.getZ());
        this.a(loc.getPitch(), loc.getYaw());
    }
    
    public AIGoalSelector getPathfinder() {
        return this.petPathfinderSelector;
    }
    
    public AIGoalSelector getTargetSelector() {
        return this.petTargetSelector;
    }
    
    public boolean hasTarget() {
        if (this.ce != null) {
            if (this.ce.bE()) {
                return true;
            }
            this.ce = null;
        }
        return false;
    }
    
    public TargetPriority getTargetPriority() {
        return this.targetPriority;
    }
    
    public LivingEntity getMyPetTarget() {
        if (this.ce != null) {
            if (this.ce.bE()) {
                return (LivingEntity)this.ce.getBukkitEntity();
            }
            this.ce = null;
        }
        return null;
    }
    
    public void setMyPetTarget(final LivingEntity entity, final TargetPriority priority) {
        if (entity == null || entity.isDead() || entity instanceof ArmorStand || !(entity instanceof CraftLivingEntity)) {
            this.forgetTarget();
            return;
        }
        if (!MyPetApi.getHookHelper().canHurt(this.myPet.getOwner().getPlayer(), (org.bukkit.entity.Entity)entity)) {
            this.forgetTarget();
            return;
        }
        if (priority.getPriority() > this.getTargetPriority().getPriority()) {
            this.ce = ((CraftLivingEntity)entity).getHandle();
        }
    }
    
    public void forgetTarget() {
        this.ce = null;
        this.targetPriority = TargetPriority.None;
    }
    
    public void b(final IChatBaseComponent ignored) {
        this.updateNameTag();
    }
    
    public void updateNameTag() {
        try {
            if (this.cE()) {
                String prefix = Configuration.Name.Tag.PREFIX;
                String suffix = Configuration.Name.Tag.SUFFIX;
                prefix = prefix.replace("<owner>", this.getOwner().getName());
                prefix = prefix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                suffix = suffix.replace("<owner>", this.getOwner().getName());
                suffix = suffix.replace((CharSequence)"<level>", "" + this.getMyPet().getExperience().getLevel());
                this.p(this.cE());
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
    
    public IChatBaseComponent aj() {
        try {
            return (IChatBaseComponent)IChatBaseComponent.b(this.myPet.getPetName());
        }
        catch (final Exception e) {
            return super.aj();
        }
    }
    
    public boolean cE() {
        return Configuration.Name.Tag.SHOW;
    }
    
    public void p(final boolean ignored) {
        super.p(Configuration.Name.Tag.SHOW);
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
        this.ar().a((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)color.asRGB());
    }
    
    public void hidePotionParticles() {
        int potionEffects = 0;
        if (!this.et().isEmpty()) {
            potionEffects = PotionContents.a((Iterable)this.et());
        }
        this.ar().a((DataWatcherObject)EntityMyPet.POTION_PARTICLE_WATCHER, (Object)(byte)potionEffects);
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public boolean attack(final Entity entity) {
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
            damageEntity = entity.a(this.dP().b((EntityLiving)this), (float)damage);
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
    
    public boolean fT() {
        return false;
    }
    
    public CraftMyPet getBukkitEntity() {
        if (this.bukkitEntity == null) {
            this.bukkitEntity = new CraftMyPet(this.dO().getCraftServer(), this);
        }
        return this.bukkitEntity;
    }
    
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        new BukkitRunnable(this) {
            public void run() {
                final EntityPlayer player = (EntityPlayer)entityhuman;
                if (player.getBukkitEntity().isOnline()) {
                    player.a(entityhuman.cd);
                }
            }
        }.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
        if (itemStack != null && itemStack.g() == Items.uK) {
            ((EntityPlayer)entityhuman).c.b((Packet)new PacketPlayOutAttachEntity((Entity)this, (Entity)null));
        }
        if (enumhand == EnumHand.b) {
            return EnumInteractionResult.a;
        }
        final Player owner = this.getOwner().getPlayer();
        if (this.isMyPet() && this.myPet.getOwner().equals(entityhuman)) {
            if (((Configuration.Skilltree.Skill.Ride.RIDE_ITEM == null && !this.canEat(itemStack) && !owner.isSneaking()) || (Configuration.Skilltree.Skill.Ride.RIDE_ITEM != null && Configuration.Skilltree.Skill.Ride.RIDE_ITEM.compare(itemStack))) && this.myPet.getSkills().isActive(RideImpl.class) && this.canMove()) {
                if (Permissions.hasExtended(owner, "MyPet.extended.ride")) {
                    ((CraftPlayer)owner).getHandle().n((Entity)this);
                    return EnumInteractionResult.c;
                }
                this.getOwner().sendMessage(Translation.getString("Message.No.CanUse", this.myPet.getOwner()), 2000);
            }
            if (Configuration.Skilltree.Skill.CONTROL_ITEM.compare(itemStack) && this.myPet.getSkills().isActive(ControlImpl.class)) {
                return EnumInteractionResult.c;
            }
            if (itemStack != null) {
                if (itemStack.g() == Items.uL && itemStack.b(DataComponents.g) && Permissions.has(this.getOwner(), "MyPet.command.name") && Permissions.hasExtended(this.getOwner(), "MyPet.extended.nametag")) {
                    final String name = itemStack.w().getString();
                    this.getMyPet().setPetName(name);
                    access$001(this, CraftChatMessage.fromStringOrNull("-"));
                    this.myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", this.myPet.getOwner()), name));
                    if (!entityhuman.fZ().d) {
                        itemStack.h(1);
                    }
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                    new BukkitRunnable() {
                        public void run() {
                            EntityMyPet.this.updateNameTag();
                        }
                    }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
                    return EnumInteractionResult.c;
                }
                if (this.canEat(itemStack) && this.canUseItem()) {
                    if (owner != null && !Permissions.hasExtended(owner, "MyPet.extended.feed")) {
                        return EnumInteractionResult.c;
                    }
                    if (this.petTargetSelector.hasGoal("DuelTarget")) {
                        final BehaviorDuelTarget duelTarget = (BehaviorDuelTarget)this.petTargetSelector.getGoal("DuelTarget");
                        if (duelTarget.getDuelOpponent() != null) {
                            return EnumInteractionResult.c;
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
                    if (saturation > 0.0 && this.ew() < this.myPet.getMaxHealth()) {
                        final MyPetFeedEvent feedEvent = new MyPetFeedEvent(this.getMyPet(), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(itemStack), saturation, MyPetFeedEvent.Result.Heal);
                        Bukkit.getPluginManager().callEvent((Event)feedEvent);
                        if (!feedEvent.isCancelled()) {
                            saturation = feedEvent.getSaturation();
                            final double missingHealth = this.myPet.getMaxHealth() - this.ew();
                            this.heal((float)Math.min(saturation, missingHealth), EntityRegainHealthEvent.RegainReason.EATING);
                            used = true;
                        }
                    }
                    if (used) {
                        if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                            itemStack.h(1);
                            if (itemStack.H() <= 0) {
                                entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                            }
                        }
                        MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, (double)this.cL(), 0.0), ParticleCompat.HEART.get(), 0.5f, 0.5f, 0.5f, 0.5f, 5, 20);
                        return EnumInteractionResult.c;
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
                return owner.performCommand(command) ? EnumInteractionResult.c : EnumInteractionResult.e;
            }
        }
        else if (itemStack != null && itemStack.g() == Items.uL && itemStack.b(DataComponents.g)) {
            access$101(this, CraftChatMessage.fromStringOrNull("-"));
            new BukkitRunnable() {
                public void run() {
                    EntityMyPet.this.updateNameTag();
                }
            }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
            return EnumInteractionResult.e;
        }
        return EnumInteractionResult.e;
    }
    
    public void setMaxUpStep(final float f) {
        Objects.requireNonNull(this.f(GenericAttributes.B)).a((double)f);
    }
    
    public void onLivingUpdate() {
        if (this.hasRider) {
            if (!this.bT()) {
                this.hasRider = false;
                this.setMaxUpStep(0.5f);
                final Location playerLoc = this.getOwner().getPlayer().getLocation();
                final Location petLoc = this.getBukkitEntity().getLocation();
                petLoc.setYaw(playerLoc.getYaw());
                petLoc.setPitch(playerLoc.getPitch());
            }
        }
        else if (this.bT()) {
            for (final Entity e : this.cS()) {
                final Entity ridingEntity = (e instanceof EntityMySeat) ? e.cT() : e;
                if (ridingEntity instanceof EntityPlayer && this.getOwner().equals(ridingEntity)) {
                    this.hasRider = true;
                    this.setMaxUpStep(1.0f);
                    this.petTargetSelector.finish();
                    this.petPathfinderSelector.finish();
                }
                else {
                    ridingEntity.ad();
                }
            }
        }
        if (this.sitPathfinder.isSitting() && this.sitCounter-- <= 0) {
            MyPetApi.getPlatformHelper().playParticleEffect(this.getOwner().getPlayer(), this.getBukkitEntity().getLocation().add(0.0, (double)(this.cL() + 1.0f), 0.0), ParticleCompat.BARRIER.get(), 0.0f, 0.0f, 0.0f, 5.0f, 1, 32, ParticleCompat.BARRIER_BLOCK_DATA);
            this.sitCounter = 60;
        }
        final Player p = this.myPet.getOwner().getPlayer();
        if (p != null && p.isOnline() && !p.isDead()) {
            if (p.isSneaking() != this.bW()) {
                this.g(!this.bW());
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
            if (!this.ci() && this.getOwner().getDonationRank() != DonateCheck.DonationRank.None && this.donatorParticleCounter-- <= 0) {
                this.donatorParticleCounter = 20 + this.dR().a(10);
                MyPetApi.getPlatformHelper().playParticleEffect(this.getBukkitEntity().getLocation().add(0.0, 1.0, 0.0), ParticleCompat.VILLAGER_HAPPY.get(), 0.4f, 0.4f, 0.4f, 0.4f, 5, 10);
            }
        }
    }
    
    public float ew() {
        double health = super.ew();
        final double maxHealth = this.myPet.getMaxHealth();
        if (health > maxHealth) {
            this.v((float)maxHealth);
            health = super.ew();
        }
        return (float)health;
    }
    
    public void v(final float f) {
        double deltaHealth = super.ew();
        final double maxHealth = this.myPet.getMaxHealth();
        final boolean silent = this.f(GenericAttributes.s).f() != maxHealth;
        this.f(GenericAttributes.s).a(maxHealth);
        super.v(MathHelper.a(f, 0.0f, (float)maxHealth));
        final double health = super.ew();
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
        return (this.ah.i() - this.ah.i()) * 0.2f + 1.0f + pitchAddition;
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
            final SoundEffect se = (SoundEffect)BuiltInRegistries.b.a(MinecraftKey.c(this.getLivingSound()));
            if (se != null) {
                for (int j = 0; j < this.dO().x().size(); ++j) {
                    final EntityPlayer entityplayer = this.dO().x().get(j);
                    float volume = 1.0f;
                    if (MyPetApi.getPlayerManager().isMyPetPlayer((Player)entityplayer.getBukkitEntity())) {
                        volume = MyPetApi.getPlayerManager().getMyPetPlayer((Player)entityplayer.getBukkitEntity()).getPetLivingSoundVolume();
                    }
                    final double deltaX = this.dt() - entityplayer.dt();
                    final double deltaY = this.dv() - entityplayer.dv();
                    final double deltaZ = this.dz() - entityplayer.dz();
                    final double maxDistance = (volume > 1.0f) ? (16.0f * volume) : 16.0;
                    if (deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ < maxDistance * maxDistance) {
                        entityplayer.c.b((Packet)new PacketPlayOutNamedSoundEffect(Holder.a((Object)se), SoundCategory.f, this.dt(), this.dv(), this.dz(), volume, this.getSoundSpeed(), 1L));
                    }
                }
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + this.getLivingSound() + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    public Entity cT() {
        return this.cS().isEmpty() ? null : this.cS().get(0);
    }
    
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.a(TagsFluid.a)) {
            final double locY = this.dv();
            final float speed = 0.8f;
            final float swimmSpeed = 0.02f;
            this.a(swimmSpeed, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.a(EnumMoveType.a, this.dr());
            final double motX = this.dr().a() * speed;
            double motY = this.dr().b() * 0.800000011920929;
            final double motZ = this.dr().c() * speed;
            motY -= 0.02;
            if (this.Q && this.g(this.dr().a(), this.dr().b() + 0.6000000238418579 - this.dv() + locY, this.dr().c())) {
                motY = 0.30000001192092896;
            }
            this.n(motX, motY, motZ);
        }
        else if (this.a(TagsFluid.b)) {
            final double locY = this.dv();
            this.a(0.02f, new Vec3D(motionSideways, motionUpwards, motionForward));
            this.a(EnumMoveType.a, this.dr());
            final double motX = this.dr().a() * 0.5;
            double motY = this.dr().b() * 0.5;
            final double motZ = this.dr().c() * 0.5;
            motY -= 0.02;
            if (this.Q && this.g(this.dr().a(), this.dr().b() + 0.6000000238418579 - this.dv() + locY, this.dr().c())) {
                motY = 0.30000001192092896;
            }
            this.n(motX, motY, motZ);
        }
        else {
            final double minY = this.cK().b;
            float friction = 0.91f;
            if (this.aG) {
                friction = this.dO().a_(new BlockPosition(MathHelper.a(this.dt()), MathHelper.a(minY) - 1, MathHelper.a(this.dz()))).b().h() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX2 = this.dr().a();
            double motY2 = this.dr().b();
            double motZ2 = this.dr().c();
            if (this.p_()) {
                final float swimmSpeed = 0.16f;
                motX2 = MathHelper.a(motX2, (double)(-swimmSpeed), (double)swimmSpeed);
                motZ2 = MathHelper.a(motZ2, (double)(-swimmSpeed), (double)swimmSpeed);
                this.ab = 0.0f;
                if (motY2 < -0.16) {
                    motY2 = -0.16;
                }
            }
            final Vec3D mot = new Vec3D(motX2, motY2, motZ2);
            this.a(EnumMoveType.a, mot);
            if (this.Q && this.p_()) {
                motY2 = 0.2;
            }
            motY2 -= 0.08;
            motY2 *= 0.9800000190734863;
            motX2 *= friction;
            motZ2 *= friction;
            this.n(motX2, motY2, motZ2);
        }
        this.a((Entity)this, false);
    }
    
    public void makeSound(final String sound, final float volume, final float pitch) {
        if (sound != null) {
            final SoundEffect se = (SoundEffect)BuiltInRegistries.b.a(MinecraftKey.c(sound));
            if (se != null) {
                this.a(se, volume, pitch);
            }
            else {
                MyPetApi.getLogger().warning("Sound \"" + sound + "\" not found. Please report this to the developer.");
            }
        }
    }
    
    public boolean ee() {
        return false;
    }
    
    protected void a(final WorldServer worldserver, final DamageSource damagesource, final boolean flag) {
    }
    
    public EntitySize e(final EntityPose entitypose) {
        final de.Keyle.MyPet.api.entity.EntitySize es = this.getClass().getAnnotation(de.Keyle.MyPet.api.entity.EntitySize.class);
        if (es != null) {
            final float width = es.width();
            final float height = java.lang.Float.isNaN(es.height()) ? width : es.height();
            return new EntitySize(width, height, 0.85f * height, EntityAttachments.a(width, height), false);
        }
        return super.a(entitypose);
    }
    
    public boolean y() {
        return false;
    }
    
    public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
        if (this.checkInteractCooldown()) {
            return EnumInteractionResult.f;
        }
        try {
            final ItemStack itemstack = entityhuman.b(enumhand);
            EnumInteractionResult result = this.handlePlayerInteraction(entityhuman, enumhand, itemstack);
            if (!result.a() && this.getMyPet().getOwner().equals(entityhuman) && entityhuman.bW()) {
                result = EnumInteractionResult.a(this.toggleSitting());
            }
            return result;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return EnumInteractionResult.f;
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
            return (SoundEffect)BuiltInRegistries.b.a(MinecraftKey.c(this.getHurtSound()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected SoundEffect n_() {
        try {
            return (SoundEffect)BuiltInRegistries.b.a(MinecraftKey.c(this.getMyPetDeathSound()));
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
    
    public void m_() {
        if (this.jumpDelay > 0) {
            --this.jumpDelay;
        }
        if (this.dN()) {
            this.bs = 0.0;
            this.f(this.dt(), this.dv(), this.dz());
        }
        if (this.bs > 0.0) {
            final double newX = this.dt() + (this.bA - this.dt()) / this.bs;
            final double newY = this.dv() + (this.bB - this.dv()) / this.bs;
            final double newZ = this.dz() + (this.bC - this.dz()) / this.bs;
            final double d3 = MathHelper.e(this.aX - (double)this.dE());
            this.t((float)(this.dE() + d3 / this.bs));
            this.u((float)(this.dG() + (this.aU.b() - (double)this.dG()) / this.bs));
            --this.bs;
            this.a_(newX, newY, newZ);
            this.a(this.dE(), this.dG());
        }
        else {
            this.i(this.dr().a(0.98));
        }
        final Vec3D vec3d = this.dr();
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
        this.n(motX, motY, motZ);
        this.doMyPetTick();
        if (this.bn) {
            double d4;
            if (this.bt()) {
                d4 = this.b(TagsFluid.b);
            }
            else {
                d4 = this.b(TagsFluid.a);
            }
            final boolean flag = this.bf() && d4 > 0.0;
            final double d5 = this.di();
            if (flag && (!this.aG || d4 > d5)) {
                this.c(TagsFluid.a);
            }
            else if (this.bt() && (!this.aG || d4 > d5)) {
                this.c(TagsFluid.b);
            }
            else if ((this.aG || (flag && d4 <= d5)) && this.jumpDelay == 0) {
                this.ff();
                this.jumpDelay = 10;
            }
        }
        else {
            this.jumpDelay = 0;
        }
        this.bo *= 0.98f;
        this.bq *= 0.98f;
        this.a(new Vec3D((double)this.bo, (double)this.bp, (double)this.bq));
        this.r();
    }
    
    protected void p(final Entity entity) {
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill != null && entity instanceof EntityPlayer && this.getOwner().equals(entity)) {
            if (entity.dc() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.cS().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            if (!cancelled) {
                if (this.J() instanceof MyPetAquaticMoveControl || this.J() instanceof MyPetFlyingMoveControl) {
                    this.switchMovement(new ControllerMove((EntityInsentient)this));
                }
                this.mountOwner(entity);
            }
        }
        if (rideSkill != null && entity instanceof EntityMySeat) {
            if (entity.dc() != this) {
                throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
            }
            Preconditions.checkState(!entity.cS().contains(this), "Circular entity riding! %s %s", (Object)this, (Object)entity);
            boolean cancelled = false;
            if (MyPetApi.getPlatformHelper().isSpigot()) {
                cancelled = MountEventWrapper.callEvent(entity.getBukkitEntity(), this.getBukkitEntity());
            }
            if (!cancelled) {
                super.p(entity);
            }
        }
    }
    
    protected boolean removePassenger(final Entity entity) {
        final boolean result = super.removePassenger(entity);
        if (this.bi() && this instanceof EntityMyAquaticPet && !(this.J() instanceof MyPetAquaticMoveControl)) {
            this.switchMovement(new MyPetAquaticMoveControl(this));
        }
        if (this instanceof EntityMyFlyingPet && !(this.J() instanceof MyPetFlyingMoveControl)) {
            this.switchMovement(new MyPetFlyingMoveControl(this, this.maxTurn));
        }
        final PlatformHelper platformHelper = (PlatformHelper)MyPetApi.getPlatformHelper();
        AxisAlignedBB bb = entity.cK();
        bb = this.getBBAtPosition(bb, this.dt(), this.dv(), this.dz());
        if (!platformHelper.canSpawn(this.getBukkitEntity().getLocation(), this)) {
            entity.a((Entity)this, true);
        }
        else {
            entity.a_(this.dt(), this.dv(), this.dz());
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
            if (this.bE()) {
                this.O().a();
                final Player p = this.getOwner().getPlayer();
                if (p == null || !p.isOnline()) {
                    this.aq();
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
                if (this.aG && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter += (float)rideSkill.getFlyRegenRate().getValue().doubleValue();
                    if (this.limitCounter > rideSkill.getFlyLimit().getValue().doubleValue()) {
                        this.limitCounter = rideSkill.getFlyLimit().getValue().floatValue();
                    }
                }
            }
            this.ab();
            this.J().a();
            this.I().a();
            this.L().b();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean d(final NBTTagCompound nbttagcompound) {
        return false;
    }
    
    public int e(final float f, final float f1) {
        if (!this.isFlying) {
            return super.e(f, f1);
        }
        return 0;
    }
    
    public void a(final Vec3D vec3d) {
        if (!this.hasRider || !this.bT()) {
            super.a(vec3d);
            return;
        }
        if (this.aG && this.isFlying) {
            this.isFlying = false;
            this.ab = 0.0f;
        }
        EntityLiving passenger = null;
        if (!this.indirectRiding) {
            passenger = (EntityLiving)this.cT();
        }
        else {
            passenger = (EntityLiving)this.cT().cT();
        }
        if (passenger == null) {
            super.a(vec3d);
            return;
        }
        if (this.a(TagsFluid.a) && this.bU()) {
            this.i(this.dr().b(0.0, 0.4, 0.0));
        }
        final Ride rideSkill = this.myPet.getSkills().get(RideImpl.class);
        if (rideSkill == null || !rideSkill.getActive().getValue()) {
            passenger.ad();
            return;
        }
        if (this.indirectRiding) {
            final Entity ct = this.cT();
            if (ct instanceof final EntityMySeat seat) {
                seat.O = this.dE();
                seat.t(passenger.dE());
                seat.u(passenger.dG() * 0.5f);
                final EntityMySeat entityMySeat = seat;
                final float de = this.dE();
                this.aY = de;
                entityMySeat.ba = de;
            }
        }
        this.O = this.dE();
        this.t(passenger.dE());
        this.u(passenger.dG() * 0.5f);
        this.a(this.dE(), this.dG());
        final float de2 = this.dE();
        this.aY = de2;
        this.ba = de2;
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
        this.ride(motionSideways, motionForward, vec3d.b(), speed);
        if (Configuration.Misc.THROW_PLAYER_MOVE_EVENT_WHILE_RIDING) {
            final double delta = Math.pow(this.dt() - this.L, 2.0) + Math.pow(this.dv() - this.M, 2.0) + Math.pow(this.dz() - this.N, 2.0);
            final float deltaAngle = Math.abs(this.dE() - this.O) + Math.abs(this.dG() - this.P);
            if (delta > 0.00390625 || deltaAngle > 10.0f) {
                final Location to = this.getBukkitEntity().getLocation();
                final Location from = new Location((org.bukkit.World)this.dO().getWorld(), this.L, this.M, this.N, this.O, this.P);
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
        if (EntityMyPet.jump != null && this.bT()) {
            boolean doJump = false;
            if (EntityMyPet.jump != null) {
                try {
                    doJump = EntityMyPet.jump.getBoolean(passenger);
                }
                catch (final IllegalAccessException ex) {}
            }
            if (doJump) {
                if (this.aG) {
                    jumpHeight = new BigDecimal(jumpHeight).setScale(1, 4).doubleValue();
                    final String jumpHeightString = JumpHelper.JUMP_FORMAT.format(jumpHeight);
                    Double jumpVelocity = JumpHelper.JUMP_MAP.get(jumpHeightString);
                    jumpVelocity = ((jumpVelocity == null) ? 0.44161199999510264 : jumpVelocity);
                    this.n(this.dr().a(), (double)jumpVelocity, this.dr().c());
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
                    if (this.canFly && this.dr().b() < ascendSpeed) {
                        this.n(this.dr().a(), (double)ascendSpeed, this.dr().c());
                        this.ab = 0.0f;
                        this.isFlying = true;
                    }
                }
                else if (!this.bU() && this.bi()) {
                    if (this.dr().b() < ascendSpeed) {
                        this.n(this.dr().a(), (double)ascendSpeed, this.dr().c());
                    }
                }
                else if (this instanceof EntityMyDolphin && this.dO().a_(this.aL()).k() && ((EntityMyDolphin)this).canDolphinjump) {
                    this.n(this.dr().a(), (double)(ascendSpeed * 4.0f), this.dr().c());
                    ((EntityMyDolphin)this).canDolphinjump = false;
                }
            }
            else {
                this.flyCheckCounter = 0;
            }
        }
        if (Configuration.HungerSystem.USE_HUNGER_SYSTEM && Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER > 0.0) {
            final double dX = this.dt() - this.L;
            final double dY = Math.max(0.0, this.dv() - this.M);
            final double dZ = this.dz() - this.N;
            if (dX != 0.0 || dY != 0.0 || dZ != 0.0) {
                final double distance = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                if (this.isFlying && rideSkill.getFlyLimit().getValue().doubleValue() > 0.0) {
                    this.limitCounter -= (float)distance;
                }
                this.myPet.decreaseSaturation(Configuration.Skilltree.Skill.Ride.HUNGER_PER_METER * distance);
                final double factor2 = Math.log10(this.myPet.getSaturation()) / 2.0;
                this.f(GenericAttributes.v).a(0.22222f * (1.0f + rideSkill.getSpeedIncrease().getValue() / 100.0f) * factor2);
                this.A((float)this.f(GenericAttributes.v).f());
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
    
    protected SoundEffect v() {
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
    
    public void aB() {
        if (!(this.getMyPet() instanceof MyPetLavaEntity)) {
            super.aB();
        }
    }
    
    public DamageSource ey() {
        if (this.deathReason != null) {
            return this.deathReason;
        }
        return super.ey();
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
        this.bT = mvcontrol;
    }
    
    protected NavigationAbstract setSpecialNav() {
        return this.bV;
    }
    
    public void mountOwner(final Entity owner) {
        this.bI();
        if (owner != null) {
            if (!this.indirectRiding) {
                super.p(owner);
            }
            else {
                EntityMySeat.mountToPet(owner, (Entity)this);
            }
        }
    }
    
    public boolean bU() {
        return true;
    }
    
    public IChatBaseComponent S_() {
        return (IChatBaseComponent)this.ah().f();
    }
    
    static /* synthetic */ void access$001(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.b(x1);
    }
    
    static /* synthetic */ void access$101(final EntityMyPet x0, final IChatBaseComponent x1) {
        x0.b(x1);
    }
    
    static {
        POTION_PARTICLE_WATCHER = EntityInsentient.ap;
        jump = ReflectionUtil.getField(EntityLiving.class, "bn");
    }
    
    private static class MountEventWrapper
    {
        public static boolean callEvent(final CraftEntity player, final CraftMyPet pet) {
            final Event event = (Event)new EntityMountEvent((org.bukkit.entity.Entity)player, (org.bukkit.entity.Entity)pet);
            Bukkit.getPluginManager().callEvent(event);
            return ((Cancellable)event).isCancelled();
        }
    }
}

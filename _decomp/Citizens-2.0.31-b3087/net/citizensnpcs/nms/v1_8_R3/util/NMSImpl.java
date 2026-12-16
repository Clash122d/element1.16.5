// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.util;

import net.minecraft.server.v1_8_R3.IInventory;
import net.citizensnpcs.api.gui.ForwardingInventory;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventoryAnvil;
import net.minecraft.server.v1_8_R3.EntityTypes;
import net.minecraft.server.v1_8_R3.EntityTracker;
import org.bukkit.craftbukkit.v1_8_R3.block.CraftBlock;
import java.util.EnumSet;
import net.minecraft.server.v1_8_R3.ControllerLook;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.server.v1_8_R3.EntityMinecartAbstract;
import java.util.function.Supplier;
import java.net.SocketAddress;
import io.netty.channel.Channel;
import net.citizensnpcs.util.EmptyChannel;
import net.minecraft.server.v1_8_R3.NetworkManager;
import net.citizensnpcs.api.jnbt.EndTag;
import net.minecraft.server.v1_8_R3.NBTTagEnd;
import net.citizensnpcs.api.jnbt.ListTag;
import net.minecraft.server.v1_8_R3.NBTTagList;
import net.citizensnpcs.api.jnbt.StringTag;
import net.minecraft.server.v1_8_R3.NBTTagString;
import net.citizensnpcs.api.jnbt.IntArrayTag;
import net.minecraft.server.v1_8_R3.NBTTagIntArray;
import net.citizensnpcs.api.jnbt.ByteArrayTag;
import net.minecraft.server.v1_8_R3.NBTTagByteArray;
import net.citizensnpcs.api.jnbt.ByteTag;
import net.minecraft.server.v1_8_R3.NBTTagByte;
import net.citizensnpcs.api.jnbt.ShortTag;
import net.minecraft.server.v1_8_R3.NBTTagShort;
import net.citizensnpcs.api.jnbt.LongTag;
import net.minecraft.server.v1_8_R3.NBTTagLong;
import net.citizensnpcs.api.jnbt.DoubleTag;
import net.minecraft.server.v1_8_R3.NBTTagDouble;
import net.citizensnpcs.api.jnbt.FloatTag;
import net.minecraft.server.v1_8_R3.NBTTagFloat;
import net.citizensnpcs.api.jnbt.IntTag;
import net.minecraft.server.v1_8_R3.NBTTagInt;
import net.minecraft.server.v1_8_R3.NBTBase;
import net.citizensnpcs.api.jnbt.Tag;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.minecraft.server.v1_8_R3.PathfinderGoalSelector;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.event.inventory.InventoryType;
import net.minecraft.server.v1_8_R3.ChatComponentText;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import org.bukkit.Material;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_8_R3.PacketPlayOutBed;
import org.bukkit.block.BlockFace;
import org.bukkit.event.player.PlayerJoinEvent;
import net.citizensnpcs.api.LocationLookup;
import java.util.function.BiConsumer;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.v1_8_R3.EntityWither;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftWither;
import org.bukkit.entity.Wither;
import net.minecraft.server.v1_8_R3.ScoreboardTeamBase;
import net.minecraft.server.v1_8_R3.EntityTameableAnimal;
import org.bukkit.entity.Ocelot;
import net.minecraft.server.v1_8_R3.ControllerJump;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.EntityDim;
import net.minecraft.server.v1_8_R3.PacketPlayOutScoreboardTeam;
import net.minecraft.server.v1_8_R3.ScoreboardTeam;
import net.citizensnpcs.util.NMS;
import org.bukkit.scoreboard.Team;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import java.util.Collection;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntity;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.EntityFishingHook;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import com.google.common.base.Preconditions;
import net.minecraft.server.v1_8_R3.CrashReportSystemDetails;
import net.minecraft.server.v1_8_R3.ReportedException;
import net.minecraft.server.v1_8_R3.CrashReport;
import org.bukkit.entity.Tameable;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_8_R3.ChatMessage;
import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.entity.HumanEntity;
import net.minecraft.server.v1_8_R3.Slot;
import net.minecraft.server.v1_8_R3.PlayerInventory;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventoryView;
import net.minecraft.server.v1_8_R3.ContainerAnvil;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import net.citizensnpcs.trait.RotationTrait;
import net.minecraft.server.v1_8_R3.EntityEnderDragon;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_8_R3.entity.ZombieController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.WitherSkullController;
import net.citizensnpcs.nms.v1_8_R3.entity.WitherController;
import net.citizensnpcs.nms.v1_8_R3.entity.WitchController;
import net.citizensnpcs.nms.v1_8_R3.entity.WolfController;
import net.citizensnpcs.nms.v1_8_R3.entity.VillagerController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.TNTPrimedController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.ThrownExpBottleController;
import net.citizensnpcs.nms.v1_8_R3.entity.SquidController;
import net.citizensnpcs.nms.v1_8_R3.entity.SpiderController;
import net.citizensnpcs.nms.v1_8_R3.entity.SnowmanController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.SnowballController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.SmallFireballController;
import net.citizensnpcs.nms.v1_8_R3.entity.SlimeController;
import net.citizensnpcs.nms.v1_8_R3.entity.SkeletonController;
import net.citizensnpcs.nms.v1_8_R3.entity.SilverfishController;
import net.citizensnpcs.nms.v1_8_R3.entity.SheepController;
import net.citizensnpcs.nms.v1_8_R3.entity.RabbitController;
import net.citizensnpcs.nms.v1_8_R3.entity.HumanController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.SplashPotionController;
import net.citizensnpcs.nms.v1_8_R3.entity.PigZombieController;
import net.citizensnpcs.nms.v1_8_R3.entity.PigController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.PaintingController;
import net.citizensnpcs.nms.v1_8_R3.entity.OcelotController;
import net.citizensnpcs.nms.v1_8_R3.entity.MushroomCowController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartTNTController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartHopperController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartFurnaceController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartCommandController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartChestController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.MinecartRideableController;
import net.citizensnpcs.nms.v1_8_R3.entity.MagmaCubeController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.LeashController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.ItemFrameController;
import net.citizensnpcs.nms.v1_8_R3.entity.IronGolemController;
import net.citizensnpcs.nms.v1_8_R3.entity.HorseController;
import net.citizensnpcs.nms.v1_8_R3.entity.GuardianController;
import net.citizensnpcs.nms.v1_8_R3.entity.GiantController;
import net.citizensnpcs.nms.v1_8_R3.entity.GhastController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.FishingHookController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.LargeFireballController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.FireworkController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.FallingBlockController;
import net.citizensnpcs.nms.v1_8_R3.entity.EndermiteController;
import net.citizensnpcs.nms.v1_8_R3.entity.EndermanController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.EnderSignalController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.EnderPearlController;
import net.citizensnpcs.nms.v1_8_R3.entity.EnderDragonController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.EnderCrystalController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.EggController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.ItemController;
import net.citizensnpcs.nms.v1_8_R3.entity.CreeperController;
import net.citizensnpcs.nms.v1_8_R3.entity.CowController;
import net.citizensnpcs.nms.v1_8_R3.entity.ChickenController;
import net.citizensnpcs.nms.v1_8_R3.entity.CaveSpiderController;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.BoatController;
import net.citizensnpcs.nms.v1_8_R3.entity.BlazeController;
import net.citizensnpcs.nms.v1_8_R3.entity.BatController;
import net.citizensnpcs.nms.v1_8_R3.entity.ArmorStandController;
import net.citizensnpcs.npc.EntityController;
import net.citizensnpcs.npc.EntityControllers;
import net.citizensnpcs.nms.v1_8_R3.entity.nonliving.ArrowController;
import net.citizensnpcs.api.command.CommandManager;
import net.citizensnpcs.npc.ai.MCTargetStrategy;
import net.minecraft.server.v1_8_R3.EntityHorse;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.minecraft.server.v1_8_R3.Navigation;
import net.minecraft.server.v1_8_R3.NavigationAbstract;
import net.minecraft.server.v1_8_R3.PathEntity;
import com.google.common.collect.Iterables;
import com.google.common.base.Function;
import net.minecraft.server.v1_8_R3.PathPoint;
import net.citizensnpcs.npc.ai.MCNavigationStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_8_R3.command.CraftBlockCommandSender;
import org.bukkit.command.BlockCommandSender;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.craftbukkit.v1_8_R3.CraftSound;
import org.bukkit.Sound;
import org.bukkit.inventory.meta.SkullMeta;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.citizensnpcs.api.jnbt.CompoundTag;
import com.mojang.authlib.GameProfileRepository;
import net.minecraft.server.v1_8_R3.ControllerMove;
import net.minecraft.server.v1_8_R3.World;
import net.minecraft.server.v1_8_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftMagicNumbers;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.citizensnpcs.api.util.BoundingBox;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.block.Block;
import net.citizensnpcs.Settings;
import java.net.URL;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.google.common.collect.Multimap;
import com.mojang.authlib.yggdrasil.response.MinecraftProfilePropertiesResponse;
import com.mojang.authlib.HttpAuthenticationService;
import com.mojang.util.UUIDTypeAdapter;
import com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import org.bukkit.Bukkit;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.ItemStack;
import com.google.common.collect.Maps;
import net.minecraft.server.v1_8_R3.EntityTrackerEntry;
import net.minecraft.server.v1_8_R3.WorldServer;
import net.citizensnpcs.util.EntityPacketTracker;
import net.citizensnpcs.nms.v1_8_R3.entity.EntityHumanNPC;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.minecraft.server.v1_8_R3.AttributeInstance;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.minecraft.server.v1_8_R3.EnchantmentManager;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import org.bukkit.entity.Player;
import net.citizensnpcs.util.PlayerAnimation;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_8_R3.EntityHuman;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.Entity;
import java.util.Random;
import java.lang.reflect.Field;
import org.bukkit.Location;
import java.util.Map;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;
import org.bukkit.entity.EntityType;
import java.util.Set;
import net.citizensnpcs.util.NMSBridge;

public class NMSImpl implements NMSBridge
{
    private static final Set<EntityType> BAD_CONTROLLER_LOOK;
    private static final float DEFAULT_SPEED = 1.0f;
    public static MethodHandle ENDERDRAGON_CHECK_WALLS;
    private static Method ENTITY_ATTACK_A;
    private static Map<Class<?>, Integer> ENTITY_CLASS_TO_INT;
    private static Map<Class<?>, String> ENTITY_CLASS_TO_NAME;
    private static final Location FROM_LOCATION;
    private static Method GET_NMS_BLOCK;
    private static Field GOAL_FIELD;
    private static final Field JUMP_FIELD;
    private static final MethodHandle LOOK_CONTROL_SETTER;
    private static Method MAKE_REQUEST;
    private static Field MOVE_CONTROLLER_MOVING;
    private static Field NAVIGATION_WORLD_FIELD;
    private static Field NETWORK_ADDRESS;
    private static final Location PACKET_CACHE_LOCATION;
    private static Field PATHFINDING_RANGE;
    private static final Random RANDOM;
    private static final MethodHandle REPAIR_INVENTORY;
    private static final MethodHandle RESULT_INVENTORY;
    private static Field SKULL_PROFILE_FIELD;
    private static Field TEAM_FIELD;
    private static Field TRACKED_ENTITY_SET;
    
    public NMSImpl() {
        this.loadEntityTypes();
    }
    
    @Override
    public boolean addEntityToWorld(final Entity entity, final CreatureSpawnEvent.SpawnReason custom) {
        return getHandle(entity).world.addEntity(getHandle(entity), custom);
    }
    
    @Override
    public void addOrRemoveFromPlayerList(final Entity entity, final boolean remove) {
        if (entity == null) {
            return;
        }
        final EntityHuman handle = (EntityHuman)getHandle(entity);
        if (handle.world == null) {
            return;
        }
        if (remove) {
            handle.world.players.remove(handle);
        }
        else if (!handle.world.players.contains(handle)) {
            handle.world.players.add(handle);
        }
    }
    
    @Override
    public void attack(final LivingEntity attacker, final LivingEntity btarget) {
        final EntityLiving handle = getHandle(attacker);
        final EntityLiving target = getHandle(btarget);
        if (handle instanceof EntityPlayer) {
            final EntityPlayer humanHandle = (EntityPlayer)handle;
            humanHandle.attack((net.minecraft.server.v1_8_R3.Entity)target);
            PlayerAnimation.ARM_SWING.play((Player)humanHandle.getBukkitEntity());
            return;
        }
        final AttributeInstance attackDamage = handle.getAttributeInstance(GenericAttributes.ATTACK_DAMAGE);
        float f = (float)((attackDamage == null) ? 1.0 : attackDamage.getValue());
        int i = 0;
        if (target instanceof EntityLiving) {
            f += EnchantmentManager.a(handle.bA(), target.getMonsterType());
            i += EnchantmentManager.a(handle);
        }
        final boolean flag = target.damageEntity(DamageSource.mobAttack(handle), f);
        if (!flag) {
            return;
        }
        if (i > 0) {
            target.g(-Math.sin(handle.yaw * 3.141592653589793 / 180.0) * i * 0.5, 0.1, Math.cos(handle.yaw * 3.141592653589793 / 180.0) * i * 0.5);
            final EntityLiving entityLiving = handle;
            entityLiving.motX *= 0.6;
            final EntityLiving entityLiving2 = handle;
            entityLiving2.motZ *= 0.6;
        }
        final int fireAspectLevel = EnchantmentManager.getFireAspectEnchantmentLevel(handle);
        if (fireAspectLevel > 0) {
            target.setOnFire(fireAspectLevel * 4);
        }
        if (NMSImpl.ENTITY_ATTACK_A != null) {
            try {
                NMSImpl.ENTITY_ATTACK_A.invoke(handle, handle, target);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
    }
    
    @Override
    public void cancelMoveDestination(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle instanceof EntityInsentient) {
            try {
                NMSImpl.MOVE_CONTROLLER_MOVING.set(((EntityInsentient)handle).getControllerMove(), false);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        else if (handle instanceof EntityHumanNPC) {
            ((EntityHumanNPC)handle).getControllerMove().f = false;
        }
    }
    
    @Override
    public EntityPacketTracker createPacketTracker(final Entity entity, final EntityPacketTracker.PacketAggregator agg) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        final int visibleDistance = (handle instanceof EntityPlayer) ? 512 : 80;
        final boolean deltaTracking = !(handle instanceof EntityPlayer);
        final EntityTrackerEntry tracker = new EntityTrackerEntry(handle, visibleDistance, ((WorldServer)handle.world).getMinecraftServer().getPlayerList().d(), deltaTracking);
        final Map<Integer, ItemStack> equipment = Maps.newHashMap();
        return new EntityPacketTracker() {
            @Override
            public void link(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                handle.dead = false;
                tracker.updatePlayer(p);
                handle.dead = true;
            }
            
            @Override
            public void run() {
                if (handle instanceof EntityLiving) {
                    boolean changed = false;
                    final EntityLiving entity = (EntityLiving)handle;
                    for (int i = 0; i < entity.getEquipment().length; ++i) {
                        final ItemStack old = equipment.get(i);
                        final ItemStack curr = entity.getEquipment()[i];
                        if (!changed && !ItemStack.matches(old, curr)) {
                            changed = true;
                        }
                        equipment.put(i, curr);
                    }
                    if (changed) {
                        for (int i = 0; i < entity.getEquipment().length; ++i) {
                            agg.send(new PacketPlayOutEntityEquipment(handle.getId(), i, (ItemStack)equipment.get(i)));
                        }
                    }
                }
                tracker.track((List)Lists.newArrayList((Iterable)tracker.trackedPlayers));
            }
            
            @Override
            public void unlink(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                tracker.clear(p);
                tracker.trackedPlayers.remove(p);
            }
            
            @Override
            public void unlinkAll(final Consumer<Player> callback) {
                handle.die();
                for (final EntityPlayer link : Lists.newArrayList((Iterable)tracker.trackedPlayers)) {
                    final Player entity = (Player)link.getBukkitEntity();
                    this.unlink(entity);
                    if (callback != null) {
                        callback.accept(entity);
                    }
                }
                tracker.trackedPlayers.clear();
            }
        };
    }
    
    @Override
    public GameProfile fillProfileProperties(final GameProfile profile, final boolean requireSecure) throws Exception {
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalStateException("NMS.fillProfileProperties cannot be invoked from the main thread.");
        }
        final MinecraftSessionService sessionService = ((CraftServer)Bukkit.getServer()).getServer().aD();
        if (!(sessionService instanceof YggdrasilMinecraftSessionService)) {
            return sessionService.fillProfileProperties(profile, requireSecure);
        }
        final YggdrasilAuthenticationService auth = ((YggdrasilMinecraftSessionService)sessionService).getAuthenticationService();
        URL url = HttpAuthenticationService.constantURL(this.getAuthServerBaseUrl() + UUIDTypeAdapter.fromUUID(profile.getId()));
        url = HttpAuthenticationService.concatenateURL(url, "unsigned=" + !requireSecure);
        final MinecraftProfilePropertiesResponse response = (MinecraftProfilePropertiesResponse)NMSImpl.MAKE_REQUEST.invoke(auth, url, null, MinecraftProfilePropertiesResponse.class);
        if (response == null) {
            return profile;
        }
        final GameProfile result = new GameProfile(response.getId(), response.getName());
        result.getProperties().putAll((Multimap)response.getProperties());
        profile.getProperties().putAll((Multimap)response.getProperties());
        return result;
    }
    
    public String getAuthServerBaseUrl() {
        return Settings.Setting.AUTH_SERVER_URL.asString();
    }
    
    @Override
    public BlockBreaker getBlockBreaker(final Entity entity, final Block targetBlock, final BlockBreaker.BlockBreakerConfiguration config) {
        return new CitizensBlockBreaker(entity, targetBlock, config);
    }
    
    @Override
    public BoundingBox getBoundingBox(final Entity handle) {
        final AxisAlignedBB bb = getHandle(handle).getBoundingBox();
        return new BoundingBox(bb.a, bb.b, bb.c, bb.d, bb.e, bb.f);
    }
    
    @Override
    public BoundingBox getCollisionBox(final Block block) {
        final WorldServer world = ((CraftWorld)block.getWorld()).getHandle();
        final net.minecraft.server.v1_8_R3.Block type = CraftMagicNumbers.getBlock(block);
        final BlockPosition pos = new BlockPosition(block.getX(), block.getY(), block.getZ());
        final AxisAlignedBB aabb = type.a((World)world, pos, world.getType(pos));
        return (aabb == null) ? BoundingBox.EMPTY : new BoundingBox(aabb.a, aabb.b, aabb.c, aabb.d, aabb.e, aabb.f);
    }
    
    @Override
    public Location getDestination(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        final ControllerMove controller = (handle instanceof EntityInsentient) ? ((EntityInsentient)handle).getControllerMove() : ((handle instanceof EntityHumanNPC) ? ((EntityHumanNPC)handle).getControllerMove() : null);
        if (controller == null || !controller.a()) {
            return null;
        }
        return new Location(entity.getWorld(), controller.d(), controller.e(), controller.f());
    }
    
    @Override
    public GameProfileRepository getGameProfileRepository() {
        return ((CraftServer)Bukkit.getServer()).getServer().getGameProfileRepository();
    }
    
    @Override
    public float getHeadYaw(final Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return entity.getLocation().getYaw();
        }
        return getHandle((LivingEntity)entity).aK;
    }
    
    @Override
    public double getHeight(final Entity entity) {
        return getHandle(entity).length;
    }
    
    @Override
    public float getHorizontalMovement(final Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        final EntityLiving handle = getHandle((LivingEntity)entity);
        return handle.ba;
    }
    
    @Override
    public CompoundTag getNBT(final org.bukkit.inventory.ItemStack item) {
        return convertNBT(CraftItemStack.asNMSCopy(item).getTag());
    }
    
    @Override
    public NPC getNPC(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        return (handle instanceof NPCHolder) ? ((NPCHolder)handle).getNPC() : null;
    }
    
    @Override
    public EntityPacketTracker getPacketTracker(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).getWorld();
        final EntityTrackerEntry entry = (EntityTrackerEntry)server.getTracker().trackedEntities.get(entity.getEntityId());
        if (entry == null) {
            return null;
        }
        return new EntityPacketTracker() {
            @Override
            public void link(final Player player) {
                entry.updatePlayer((EntityPlayer)getHandle((LivingEntity)player));
            }
            
            @Override
            public void run() {
            }
            
            @Override
            public void unlink(final Player player) {
                entry.clear((EntityPlayer)getHandle((LivingEntity)player));
            }
            
            @Override
            public void unlinkAll(final Consumer<Player> callback) {
                entry.a();
            }
        };
    }
    
    @Override
    public List<Entity> getPassengers(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity passenger = getHandle(entity).passenger;
        if (passenger == null) {
            return Collections.emptyList();
        }
        return (List<Entity>)ImmutableList.of((Object)passenger.getBukkitEntity());
    }
    
    @Override
    public GameProfile getProfile(final Player player) {
        return ((EntityHuman)getHandle((LivingEntity)player)).getProfile();
    }
    
    @Override
    public GameProfile getProfile(final SkullMeta meta) {
        if (NMSImpl.SKULL_PROFILE_FIELD == null) {
            try {
                (NMSImpl.SKULL_PROFILE_FIELD = meta.getClass().getDeclaredField("profile")).setAccessible(true);
            }
            catch (final Exception e) {
                return null;
            }
        }
        try {
            return (GameProfile)NMSImpl.SKULL_PROFILE_FIELD.get(meta);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    @Override
    public String getSound(final String flag) throws CommandException {
        try {
            final String ret = CraftSound.getSound(Sound.valueOf(flag.toUpperCase()));
            if (ret == null) {
                throw new CommandException("citizens.commands.npc.sound.invalid-sound");
            }
            return ret;
        }
        catch (final Exception e) {
            throw new CommandException("citizens.commands.npc.sound.invalid-sound");
        }
    }
    
    @Override
    public Entity getSource(final BlockCommandSender sender) {
        final net.minecraft.server.v1_8_R3.Entity source = ((CraftBlockCommandSender)sender).getTileEntity().f();
        return (Entity)((source != null) ? source.getBukkitEntity() : null);
    }
    
    @Override
    public float getSpeedFor(final NPC npc) {
        if (!npc.isSpawned() || !(npc.getEntity() instanceof LivingEntity)) {
            return 1.0f;
        }
        final EntityLiving handle = getHandle((LivingEntity)npc.getEntity());
        if (handle == null) {
            return 1.0f;
        }
        return 1.0f;
    }
    
    @Override
    public float getStepHeight(final Entity entity) {
        return getHandle(entity).S;
    }
    
    @Override
    public MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Iterable<Vector> dest, final NavigatorParameters params) {
        final PathEntity path = new PathEntity((PathPoint[])Iterables.toArray(Iterables.transform((Iterable)dest, (Function)new Function<Vector, PathPoint>() {
            public PathPoint apply(final Vector input) {
                return new PathPoint(input.getBlockX(), input.getBlockY(), input.getBlockZ());
            }
        }), (Class)PathPoint.class));
        return this.getTargetNavigator(entity, params, (Function<NavigationAbstract, Boolean>)new Function<NavigationAbstract, Boolean>() {
            public Boolean apply(final NavigationAbstract input) {
                return input.a(path, (double)params.speed());
            }
        });
    }
    
    @Override
    public MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Location dest, final NavigatorParameters params) {
        return this.getTargetNavigator(entity, params, (Function<NavigationAbstract, Boolean>)new Function<NavigationAbstract, Boolean>() {
            public Boolean apply(final NavigationAbstract input) {
                return input.a(dest.getX(), dest.getY(), dest.getZ(), (double)params.speed());
            }
        });
    }
    
    private MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final NavigatorParameters params, final Function<NavigationAbstract, Boolean> function) {
        final net.minecraft.server.v1_8_R3.Entity raw = getHandle(entity);
        raw.onGround = true;
        final NavigationAbstract navigation = getNavigation(entity);
        final boolean oldAvoidsWater = navigation instanceof Navigation && ((Navigation)navigation).e();
        if (navigation instanceof Navigation) {
            ((Navigation)navigation).a(params.avoidWater());
        }
        return new MCNavigationStrategy.MCNavigator() {
            float lastSpeed;
            CancelReason reason;
            
            @Override
            public CancelReason getCancelReason() {
                return this.reason;
            }
            
            @Override
            public Iterable<Vector> getPath() {
                return new NavigationIterable(navigation);
            }
            
            @Override
            public void stop() {
                if (navigation instanceof Navigation) {
                    ((Navigation)navigation).a(oldAvoidsWater);
                }
                NMSImpl.stopNavigation(navigation);
            }
            
            @Override
            public boolean update() {
                if (params.speed() != this.lastSpeed) {
                    final net.minecraft.server.v1_8_R3.Entity handle = NMSImpl.getHandle(entity);
                    final float oldWidth = handle.width;
                    if (handle instanceof EntityHorse) {
                        handle.width = Math.min(0.99f, oldWidth);
                    }
                    if (!(boolean)function.apply((Object)navigation)) {
                        this.reason = CancelReason.STUCK;
                    }
                    handle.width = oldWidth;
                    this.lastSpeed = params.speed();
                }
                navigation.a(params.speed());
                return NMSImpl.isNavigationFinished(navigation);
            }
        };
    }
    
    @Override
    public MCTargetStrategy.TargetNavigator getTargetNavigator(final Entity entity, final Entity target, final NavigatorParameters parameters) {
        final NavigationAbstract navigation = getNavigation(entity);
        return (navigation == null) ? null : new NavigationFieldWrapper(entity, navigation, target, parameters);
    }
    
    @Override
    public Entity getVehicle(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return null;
        }
        final net.minecraft.server.v1_8_R3.Entity e = handle.vehicle;
        return (Entity)((e == handle || e == null) ? null : e.getBukkitEntity());
    }
    
    @Override
    public float getVerticalMovement(final Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        final EntityLiving handle = getHandle((LivingEntity)entity);
        return handle.aZ;
    }
    
    @Override
    public double getWidth(final Entity entity) {
        return getHandle(entity).width;
    }
    
    @Override
    public float getYaw(final Entity entity) {
        return getHandle(entity).yaw;
    }
    
    @Override
    public boolean isOnGround(final Entity entity) {
        return getHandle(entity).onGround;
    }
    
    @Override
    public boolean isSolid(final Block in) {
        if (NMSImpl.GET_NMS_BLOCK == null) {
            return in.getType().isSolid();
        }
        net.minecraft.server.v1_8_R3.Block block;
        try {
            block = (net.minecraft.server.v1_8_R3.Block)NMSImpl.GET_NMS_BLOCK.invoke(in, new Object[0]);
        }
        catch (final Exception e) {
            return in.getType().isSolid();
        }
        return block.w();
    }
    
    @Override
    public boolean isValid(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        return handle.valid && handle.isAlive();
    }
    
    @Override
    public void load(final CommandManager commands) {
    }
    
    private void loadEntityTypes() {
        EntityControllers.setEntityControllerForType(EntityType.ARROW, ArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.ARMOR_STAND, ArmorStandController.class);
        EntityControllers.setEntityControllerForType(EntityType.BAT, BatController.class);
        EntityControllers.setEntityControllerForType(EntityType.BLAZE, BlazeController.class);
        EntityControllers.setEntityControllerForType(EntityType.BOAT, BoatController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAVE_SPIDER, CaveSpiderController.class);
        EntityControllers.setEntityControllerForType(EntityType.CHICKEN, ChickenController.class);
        EntityControllers.setEntityControllerForType(EntityType.COW, CowController.class);
        EntityControllers.setEntityControllerForType(EntityType.CREEPER, CreeperController.class);
        EntityControllers.setEntityControllerForType(EntityType.DROPPED_ITEM, ItemController.class);
        EntityControllers.setEntityControllerForType(EntityType.EGG, EggController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_CRYSTAL, EnderCrystalController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_DRAGON, EnderDragonController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_PEARL, EnderPearlController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_SIGNAL, EnderSignalController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDERMAN, EndermanController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDERMITE, EndermiteController.class);
        EntityControllers.setEntityControllerForType(EntityType.FALLING_BLOCK, FallingBlockController.class);
        EntityControllers.setEntityControllerForType(EntityType.FIREWORK, FireworkController.class);
        EntityControllers.setEntityControllerForType(EntityType.FIREBALL, LargeFireballController.class);
        EntityControllers.setEntityControllerForType(EntityType.FISHING_HOOK, FishingHookController.class);
        EntityControllers.setEntityControllerForType(EntityType.GHAST, GhastController.class);
        EntityControllers.setEntityControllerForType(EntityType.GIANT, GiantController.class);
        EntityControllers.setEntityControllerForType(EntityType.GUARDIAN, GuardianController.class);
        EntityControllers.setEntityControllerForType(EntityType.HORSE, HorseController.class);
        EntityControllers.setEntityControllerForType(EntityType.IRON_GOLEM, IronGolemController.class);
        EntityControllers.setEntityControllerForType(EntityType.ITEM_FRAME, ItemFrameController.class);
        EntityControllers.setEntityControllerForType(EntityType.LEASH_HITCH, LeashController.class);
        EntityControllers.setEntityControllerForType(EntityType.MAGMA_CUBE, MagmaCubeController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART, MinecartRideableController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_CHEST, MinecartChestController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_COMMAND, MinecartCommandController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_FURNACE, MinecartFurnaceController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_HOPPER, MinecartHopperController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_TNT, MinecartTNTController.class);
        EntityControllers.setEntityControllerForType(EntityType.MUSHROOM_COW, MushroomCowController.class);
        EntityControllers.setEntityControllerForType(EntityType.OCELOT, OcelotController.class);
        EntityControllers.setEntityControllerForType(EntityType.PAINTING, PaintingController.class);
        EntityControllers.setEntityControllerForType(EntityType.PIG, PigController.class);
        EntityControllers.setEntityControllerForType(EntityType.PIG_ZOMBIE, PigZombieController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPLASH_POTION, SplashPotionController.class);
        EntityControllers.setEntityControllerForType(EntityType.PLAYER, HumanController.class);
        EntityControllers.setEntityControllerForType(EntityType.RABBIT, RabbitController.class);
        EntityControllers.setEntityControllerForType(EntityType.SHEEP, SheepController.class);
        EntityControllers.setEntityControllerForType(EntityType.SILVERFISH, SilverfishController.class);
        EntityControllers.setEntityControllerForType(EntityType.SKELETON, SkeletonController.class);
        EntityControllers.setEntityControllerForType(EntityType.SLIME, SlimeController.class);
        EntityControllers.setEntityControllerForType(EntityType.SMALL_FIREBALL, SmallFireballController.class);
        EntityControllers.setEntityControllerForType(EntityType.SNOWBALL, SnowballController.class);
        EntityControllers.setEntityControllerForType(EntityType.SNOWMAN, SnowmanController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPIDER, SpiderController.class);
        EntityControllers.setEntityControllerForType(EntityType.SQUID, SquidController.class);
        EntityControllers.setEntityControllerForType(EntityType.THROWN_EXP_BOTTLE, ThrownExpBottleController.class);
        EntityControllers.setEntityControllerForType(EntityType.PRIMED_TNT, TNTPrimedController.class);
        EntityControllers.setEntityControllerForType(EntityType.VILLAGER, VillagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.WOLF, WolfController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITCH, WitchController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER, WitherController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER_SKULL, WitherSkullController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE, ZombieController.class);
    }
    
    @Override
    public void look(final Entity entity, float yaw, final float pitch) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        yaw = Util.clamp(yaw);
        this.setHeadYaw(entity, handle.yaw = yaw);
        handle.pitch = pitch;
    }
    
    @Override
    public void look(final Entity entity, final Location to, final boolean headOnly, final boolean immediate) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (immediate || headOnly || NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof EntityHumanNPC))) {
            final Location fromLocation = entity.getLocation(NMSImpl.FROM_LOCATION);
            final double xDiff = to.getX() - fromLocation.getX();
            final double yDiff = to.getY() - fromLocation.getY();
            final double zDiff = to.getZ() - fromLocation.getZ();
            final double distanceXZ = Math.sqrt(xDiff * xDiff + zDiff * zDiff);
            final double distanceY = Math.sqrt(distanceXZ * distanceXZ + yDiff * yDiff);
            double yaw = Math.toDegrees(Math.acos(xDiff / distanceXZ));
            final double pitch = Math.toDegrees(Math.acos(yDiff / distanceY)) - 90.0;
            if (zDiff < 0.0) {
                yaw += Math.abs(180.0 - yaw) * 2.0;
            }
            if (handle instanceof EntityEnderDragon) {
                yaw = Util.getDragonYaw((Entity)handle.getBukkitEntity(), xDiff, zDiff);
            }
            else {
                yaw -= 90.0;
            }
            if (headOnly) {
                this.setHeadYaw(entity, (float)yaw);
            }
            else {
                this.look(entity, (float)yaw, (float)pitch);
            }
            return;
        }
        if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).getControllerLook().a(to.getX(), to.getY(), to.getZ(), 10.0f, (float)((EntityInsentient)handle).bQ());
            while (((EntityInsentient)handle).aK >= 180.0f) {
                final EntityInsentient entityInsentient = (EntityInsentient)handle;
                entityInsentient.aK -= 360.0f;
            }
            while (((EntityInsentient)handle).aK < -180.0f) {
                final EntityInsentient entityInsentient2 = (EntityInsentient)handle;
                entityInsentient2.aK += 360.0f;
            }
        }
        else if (handle instanceof EntityHumanNPC) {
            ((EntityHumanNPC)handle).getNPC().getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToFace(to);
        }
    }
    
    @Override
    public void look(final Entity from, final Entity to) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(from);
        final net.minecraft.server.v1_8_R3.Entity target = getHandle(to);
        if (NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof EntityHumanNPC))) {
            if (to instanceof LivingEntity) {
                this.look(from, ((LivingEntity)to).getEyeLocation(), false, true);
            }
            else {
                this.look(from, to.getLocation(), false, true);
            }
        }
        else if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).getControllerLook().a(target, 10.0f, (float)((EntityInsentient)handle).bQ());
            while (((EntityLiving)handle).aK >= 180.0f) {
                final EntityLiving entityLiving = (EntityLiving)handle;
                entityLiving.aK -= 360.0f;
            }
            while (((EntityLiving)handle).aK < -180.0f) {
                final EntityLiving entityLiving2 = (EntityLiving)handle;
                entityLiving2.aK += 360.0f;
            }
        }
        else if (handle instanceof EntityHumanNPC) {
            ((EntityHumanNPC)handle).getNPC().getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToFace(to);
        }
    }
    
    @Override
    public void mount(final Entity entity, final Entity passenger) {
        if (getHandle(passenger) == null) {
            return;
        }
        getHandle(passenger).mount(getHandle(entity));
    }
    
    @Override
    public InventoryView openAnvilInventory(final Player player, final Inventory anvil, final String title) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        final ContainerAnvil container = new ContainerAnvil(handle.inventory, handle.world, new BlockPosition(0, 0, 0), handle) {
            private CraftInventoryView bukkitEntity;
            
            public void b(final EntityHuman entityhuman) {
            }
            
            public void e() {
                super.e();
                this.getBukkitView().getTopInventory().setItem(2, (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(this.c.get(2).getItem()));
            }
            
            public CraftInventoryView getBukkitView() {
                if (this.bukkitEntity != null) {
                    return this.bukkitEntity;
                }
                try {
                    this.bukkitEntity = new CraftInventoryView((HumanEntity)player, (Inventory)new CitizensInventoryAnvil(new Location(player.getWorld(), 0.0, 0.0, 0.0), NMSImpl.REPAIR_INVENTORY.invoke(this), NMSImpl.RESULT_INVENTORY.invoke(this), this, anvil), (Container)this);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                    return super.getBukkitView();
                }
                return this.bukkitEntity;
            }
        };
        container.windowId = handle.nextContainerCounter();
        container.getBukkitView().setItem(0, anvil.getItem(0));
        container.getBukkitView().setItem(1, anvil.getItem(1));
        container.checkReachable = false;
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(container.windowId, "minecraft:anvil", (IChatBaseComponent)new ChatMessage(title, new Object[0])));
        handle.activeContainer = (Container)container;
        handle.syncInventory();
        return (InventoryView)container.getBukkitView();
    }
    
    @Override
    public void openHorseScreen(final Tameable horse, final Player equipper) {
        final EntityLiving handle = getHandle((LivingEntity)horse);
        final EntityLiving equipperHandle = getHandle((LivingEntity)equipper);
        if (handle == null || equipperHandle == null) {
            return;
        }
        final boolean wasTamed = horse.isTamed();
        horse.setTamed(true);
        ((EntityHorse)handle).g((EntityHuman)equipperHandle);
        horse.setTamed(wasTamed);
    }
    
    @Override
    public void playAnimation(final PlayerAnimation animation, final Player player, final int radius) {
        PlayerAnimationImpl.play(animation, player, radius);
    }
    
    @Override
    public Runnable playerTicker(final Player next) {
        return () -> {
            final EntityPlayer entity = (EntityPlayer)getHandle((LivingEntity)next);
            final boolean removeFromPlayerList = ((NPCHolder)entity).getNPC().data().get("removefromplayerlist", Settings.Setting.REMOVE_PLAYERS_FROM_PLAYER_LIST.asBoolean());
            entity.l();
            if (!(!removeFromPlayerList)) {
                if (!entity.dead) {
                    try {
                        entity.world.g((net.minecraft.server.v1_8_R3.Entity)entity);
                    }
                    catch (final Throwable throwable) {
                        final CrashReport crashreport = CrashReport.a(throwable, "Ticking player");
                        final CrashReportSystemDetails crashreportsystemdetails = crashreport.a("Player being ticked");
                        entity.appendEntityCrashDetails(crashreportsystemdetails);
                        throw new ReportedException(crashreport);
                    }
                }
                if (entity.dead) {
                    entity.world.removeEntity((net.minecraft.server.v1_8_R3.Entity)entity);
                }
                else if (!removeFromPlayerList) {
                    if (!entity.world.players.contains(entity)) {
                        entity.world.players.add(entity);
                    }
                }
                else {
                    entity.world.players.remove(entity);
                }
            }
        };
    }
    
    @Override
    public void registerEntityClass(final Class<?> clazz) {
        if (NMSImpl.ENTITY_CLASS_TO_INT == null || NMSImpl.ENTITY_CLASS_TO_INT.containsKey(clazz)) {
            return;
        }
        Class<?> search = clazz;
        while ((search = search.getSuperclass()) != null && net.minecraft.server.v1_8_R3.Entity.class.isAssignableFrom(search)) {
            if (!NMSImpl.ENTITY_CLASS_TO_INT.containsKey(search)) {
                continue;
            }
            final int code = NMSImpl.ENTITY_CLASS_TO_INT.get(search);
            NMSImpl.ENTITY_CLASS_TO_INT.put(clazz, code);
            NMSImpl.ENTITY_CLASS_TO_NAME.put(clazz, NMSImpl.ENTITY_CLASS_TO_NAME.get(search));
            return;
        }
        throw new IllegalArgumentException("unable to find valid entity superclass for class " + clazz.toString());
    }
    
    @Override
    public void remove(final Entity entity) {
        getHandle(entity).die();
    }
    
    @Override
    public void removeFromServerPlayerList(final Player player) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        ((CraftServer)Bukkit.getServer()).getHandle().players.remove(handle);
    }
    
    @Override
    public void removeFromWorld(final Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        final net.minecraft.server.v1_8_R3.Entity nmsEntity = ((CraftEntity)entity).getHandle();
        nmsEntity.world.removeEntity(nmsEntity);
    }
    
    @Override
    public void removeHookIfNecessary(final NPCRegistry npcRegistry, final FishHook entity) {
        final EntityFishingHook hook = (EntityFishingHook)getHandle((Entity)entity);
        if (hook.hooked == null) {
            return;
        }
        final NPC npc = npcRegistry.getNPC((Entity)hook.hooked.getBukkitEntity());
        if (npc == null) {
            return;
        }
        if (npc.isProtected()) {
            hook.hooked = null;
            hook.die();
        }
    }
    
    @Override
    public void replaceTrackerEntry(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).getWorld();
        final EntityTrackerEntry entry = (EntityTrackerEntry)server.getTracker().trackedEntities.get(entity.getEntityId());
        if (entry == null) {
            return;
        }
        final PlayerlistTrackerEntry replace = new PlayerlistTrackerEntry(entry);
        server.getTracker().trackedEntities.a(entity.getEntityId(), (Object)replace);
        if (NMSImpl.TRACKED_ENTITY_SET != null) {
            try {
                final Set<Object> set = (Set<Object>)NMSImpl.TRACKED_ENTITY_SET.get(server.getTracker());
                set.remove(entry);
                set.add(replace);
            }
            catch (final IllegalArgumentException e) {
                e.printStackTrace();
            }
            catch (final IllegalAccessException e2) {
                e2.printStackTrace();
            }
        }
        if (getHandle(entity) instanceof EntityHumanNPC) {
            ((EntityHumanNPC)getHandle(entity)).setTracked(replace);
        }
    }
    
    @Override
    public void sendPositionUpdate(final Entity from, final boolean position, Float bodyYaw, Float pitch, final Float headYaw) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(from);
        if (bodyYaw == null) {
            bodyYaw = handle.yaw;
        }
        if (pitch == null) {
            pitch = handle.pitch;
        }
        final List<Packet<?>> toSend = Lists.newArrayList();
        if (position) {
            final EntityTrackerEntry entry = (EntityTrackerEntry)((WorldServer)handle.world).getTracker().trackedEntities.get(handle.getId());
            final long dx = MathHelper.floor(handle.locX * 32.0) - entry.xLoc;
            final long dy = MathHelper.floor(handle.locY * 32.0) - entry.yLoc;
            final long dz = MathHelper.floor(handle.locZ * 32.0) - entry.zLoc;
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(handle.getId(), (byte)dx, (byte)dy, (byte)dz, (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.onGround));
        }
        else {
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutEntityLook(handle.getId(), (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.onGround));
        }
        if (headYaw != null) {
            toSend.add((Packet<?>)new PacketPlayOutEntityHeadRotation(handle, (byte)(headYaw * 256.0f / 360.0f)));
        }
        sendPacketsNearby(null, from.getLocation(), toSend, 64.0);
    }
    
    @Override
    public boolean sendTabListAdd(final Player recipient, final Player listPlayer) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)listPlayer);
        final EntityPlayer entity = ((CraftPlayer)listPlayer).getHandle();
        sendPacket(recipient, (Packet<?>)new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, new EntityPlayer[] { entity }));
        return true;
    }
    
    @Override
    public void sendTabListRemove(final Player recipient, final Collection<? extends SkinnableEntity> skinnableNPCs) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)skinnableNPCs);
        final EntityPlayer[] entities = new EntityPlayer[skinnableNPCs.size()];
        int i = 0;
        for (final SkinnableEntity skinnable : skinnableNPCs) {
            entities[i] = (EntityPlayer)skinnable;
            ++i;
        }
        sendPacket(recipient, (Packet<?>)new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, entities));
    }
    
    @Override
    public void sendTabListRemove(final Player recipient, final Player listPlayer) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)listPlayer);
        final EntityPlayer entity = ((CraftPlayer)listPlayer).getHandle();
        sendPacket(recipient, (Packet<?>)new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER, new EntityPlayer[] { entity }));
    }
    
    @Override
    public void sendTeamPacket(final Player recipient, final Team team, final int mode) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)team);
        if (NMSImpl.TEAM_FIELD == null) {
            NMSImpl.TEAM_FIELD = NMS.getField(team.getClass(), "team");
        }
        try {
            final ScoreboardTeam nmsTeam = (ScoreboardTeam)NMSImpl.TEAM_FIELD.get(team);
            sendPacket(recipient, (Packet<?>)new PacketPlayOutScoreboardTeam(nmsTeam, mode));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void setBodyYaw(final Entity entity, final float yaw) {
        getHandle(entity).yaw = yaw;
    }
    
    @Override
    public void setBoundingBox(final Entity entity, final BoundingBox box) {
        getHandle(entity).a(new AxisAlignedBB(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ));
    }
    
    @Override
    public void setCustomName(final Entity entity, final Object component, final String string) {
        getHandle(entity).setCustomName(string);
    }
    
    @Override
    public void setDestination(final Entity entity, final double x, final double y, final double z, final float speed) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).getControllerMove().a(x, y, z, (double)speed);
        }
        else if (handle instanceof EntityHumanNPC) {
            ((EntityHumanNPC)handle).setMoveDestination(x, y, z, speed);
        }
    }
    
    @Override
    public void setDimensions(final Entity bentity, final EntityDim desired) {
        setSize(getHandle(bentity), desired.width, desired.height, false);
    }
    
    @Override
    public void setEndermanAngry(final Enderman enderman, final boolean angry) {
        getHandle((LivingEntity)enderman).getDataWatcher().watch(17, (Object)(byte)(angry ? 1 : 0));
    }
    
    @Override
    public void setHeadYaw(final Entity entity, float yaw) {
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final EntityLiving handle = (EntityLiving)getHandle(entity);
        yaw = Util.clamp(yaw);
        handle.aJ = yaw;
        if (!(handle instanceof EntityHuman)) {
            handle.aI = yaw;
        }
        handle.aK = yaw;
    }
    
    @Override
    public void setKnockbackResistance(final LivingEntity entity, final double d) {
        final EntityLiving handle = getHandle(entity);
        handle.getAttributeInstance(GenericAttributes.c).setValue(d);
    }
    
    @Override
    public void setLocationDirectly(final Entity entity, final Location location) {
        getHandle(entity).setPositionRotation(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    @Override
    public void setNavigationTarget(final Entity handle, final Entity target, final float speed) {
        getNavigation(handle).a(getHandle(target), (double)speed);
    }
    
    @Override
    public void setNoGravity(final Entity entity, final boolean enabled) {
        if (!enabled || ((NPCHolder)entity).getNPC().getNavigator().isNavigating()) {
            return;
        }
        final Vector vector = entity.getVelocity();
        vector.setY(Math.max(0.0, vector.getY()));
        entity.setVelocity(vector);
    }
    
    @Override
    public void setPitch(final Entity entity, final float pitch) {
        getHandle(entity).pitch = pitch;
    }
    
    @Override
    public void setProfile(final SkullMeta meta, final GameProfile profile) {
        if (NMSImpl.SKULL_PROFILE_FIELD == null) {
            try {
                (NMSImpl.SKULL_PROFILE_FIELD = meta.getClass().getDeclaredField("profile")).setAccessible(true);
            }
            catch (final Exception e) {
                return;
            }
        }
        try {
            NMSImpl.SKULL_PROFILE_FIELD.set(meta, profile);
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public void setShouldJump(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (handle instanceof EntityInsentient) {
            final ControllerJump controller = ((EntityInsentient)handle).getControllerJump();
            controller.a();
        }
        else if (handle instanceof EntityHumanNPC) {
            ((EntityHumanNPC)handle).setShouldJump();
        }
    }
    
    @Override
    public void setSitting(final Ocelot ocelot, final boolean sitting) {
        this.setSitting((Tameable)ocelot, sitting);
    }
    
    @Override
    public void setSitting(final Tameable tameable, final boolean sitting) {
        ((EntityTameableAnimal)getHandle((LivingEntity)tameable)).setSitting(sitting);
    }
    
    @Override
    public void setSneaking(final Entity entity, final boolean sneaking) {
        if (entity instanceof Player) {
            ((Player)entity).setSneaking(sneaking);
        }
    }
    
    @Override
    public void setStepHeight(final Entity entity, final float height) {
        getHandle(entity).S = height;
    }
    
    @Override
    public void setTeamNameTagVisible(final Team team, final boolean visible) {
        if (NMSImpl.TEAM_FIELD == null) {
            NMSImpl.TEAM_FIELD = NMS.getField(team.getClass(), "team");
        }
        try {
            final ScoreboardTeam nmsTeam = (ScoreboardTeam)NMSImpl.TEAM_FIELD.get(team);
            nmsTeam.setNameTagVisibility(visible ? ScoreboardTeamBase.EnumNameTagVisibility.ALWAYS : ScoreboardTeamBase.EnumNameTagVisibility.NEVER);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void setVerticalMovement(final Entity bukkitEntity, final double d) {
        if (!bukkitEntity.getType().isAlive()) {
            return;
        }
        final EntityLiving handle = getHandle((LivingEntity)bukkitEntity);
        handle.aZ = (float)d;
    }
    
    @Override
    public void setWitherCharged(final Wither wither, final boolean charged) {
        final EntityWither handle = ((CraftWither)wither).getHandle();
        handle.r(charged ? 20 : 0);
    }
    
    @Override
    public boolean shouldJump(final Entity entity) {
        if (NMSImpl.JUMP_FIELD == null || !(entity instanceof LivingEntity)) {
            return false;
        }
        try {
            return NMSImpl.JUMP_FIELD.getBoolean(getHandle(entity));
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
        return false;
    }
    
    @Override
    public void shutdown() {
    }
    
    @Override
    public void sleep(final Player entity, final boolean sleep) {
        final EntityPlayer from = (EntityPlayer)getHandle((LivingEntity)entity);
        final LocationLookup.PerPlayerMetadata<Long> meta = CitizensAPI.getLocationLookup().registerMetadata("sleeping", (BiConsumer<LocationLookup.PerPlayerMetadata<Long>, PlayerJoinEvent>)null);
        if (sleep) {
            final List<Player> nearbyPlayers = Lists.newArrayList(Iterables.filter((Iterable)CitizensAPI.getLocationLookup().getNearbyPlayers(entity.getLocation(), 64.0), p -> {
                final Long time = meta.getMarker(p.getUniqueId(), entity.getUniqueId().toString());
                if (time == null || Math.abs(System.currentTimeMillis() - time) > 5000L) {
                    return true;
                }
                meta.set(p.getUniqueId(), entity.getUniqueId().toString(), System.currentTimeMillis());
                return false;
            }));
            if (nearbyPlayers.size() == 0) {
                return;
            }
            final Location loc = from.getBukkitEntity().getLocation().clone();
            final BlockFace[] axis = { BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST };
            final BlockFace facing = axis[Math.round(loc.getYaw() / 90.0f) & 0x3].getOppositeFace();
            byte facingByte = 0;
            switch (facing) {
                case EAST: {
                    facingByte = 1;
                    break;
                }
                case SOUTH: {
                    facingByte = 2;
                    break;
                }
                case WEST: {
                    facingByte = 3;
                    break;
                }
            }
            final Location bedLoc = loc.clone().add(0.0, -loc.getY(), 0.0);
            final PacketPlayOutBed bed = new PacketPlayOutBed((EntityHuman)from, new BlockPosition(bedLoc.getBlockX(), bedLoc.getBlockY(), bedLoc.getBlockZ()));
            final List<Packet<?>> list = Lists.newArrayListWithCapacity(3);
            from.locX = bedLoc.getBlockX();
            from.locY = bedLoc.getBlockY();
            from.locZ = bedLoc.getBlockZ();
            list.add((Packet<?>)new PacketPlayOutEntityTeleport((net.minecraft.server.v1_8_R3.Entity)from));
            list.add((Packet<?>)bed);
            from.locX = loc.getX();
            from.locY = loc.getY();
            from.locZ = loc.getZ();
            list.add((Packet<?>)new PacketPlayOutEntityTeleport((net.minecraft.server.v1_8_R3.Entity)from));
            for (final Player nearby : nearbyPlayers) {
                nearby.sendBlockChange(bedLoc, Material.BED_BLOCK, facingByte);
                final PacketPlayOutAnimation packet;
                list.forEach(packet -> sendPacket(nearby, (Packet<?>)packet));
                meta.set(nearby.getUniqueId(), entity.getUniqueId().toString(), System.currentTimeMillis());
            }
        }
        else {
            final PacketPlayOutAnimation packet = new PacketPlayOutAnimation((net.minecraft.server.v1_8_R3.Entity)from, 2);
            sendPacketNearby(entity, entity.getLocation(), (Packet<?>)packet, 64.0);
            for (final Player player : Bukkit.getOnlinePlayers()) {
                if (meta.remove(player.getUniqueId(), entity.getUniqueId().toString())) {
                    sendPacket(player, (Packet<?>)packet);
                }
            }
        }
    }
    
    @Override
    public void trySwim(final Entity entity) {
        this.trySwim(entity, 0.04f);
    }
    
    @Override
    public void trySwim(final Entity entity, final float power) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (NMSImpl.RANDOM.nextFloat() <= 0.85f && (handle.W() || handle.ab())) {
            final net.minecraft.server.v1_8_R3.Entity entity2 = handle;
            entity2.motY += power;
        }
    }
    
    @Override
    public void updateInventoryTitle(final Player player, final InventoryView view, final String newTitle) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        final Container active = handle.activeContainer;
        final InventoryType type = view.getTopInventory().getType();
        final Packet<?> packet = (Packet<?>)new PacketPlayOutOpenWindow(active.windowId, "minecraft:" + type.name().toLowerCase(), (IChatBaseComponent)new ChatComponentText(newTitle), view.getTopInventory().getSize());
        handle.playerConnection.sendPacket((Packet)packet);
        player.updateInventory();
    }
    
    @Override
    public void updateNavigationWorld(final Entity entity, final org.bukkit.World world) {
        if (NMSImpl.NAVIGATION_WORLD_FIELD == null) {
            return;
        }
        final net.minecraft.server.v1_8_R3.Entity en = getHandle(entity);
        if (en == null || !(en instanceof EntityInsentient)) {
            return;
        }
        final EntityInsentient handle = (EntityInsentient)en;
        final WorldServer worldHandle = ((CraftWorld)world).getHandle();
        try {
            NMSImpl.NAVIGATION_WORLD_FIELD.set(handle.getNavigation(), worldHandle);
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.updating-navigation-world", e.getMessage());
        }
    }
    
    @Override
    public void updatePathfindingRange(final NPC npc, final float pathfindingRange) {
        if (!npc.isSpawned() || !npc.getEntity().getType().isAlive()) {
            return;
        }
        final EntityLiving en = getHandle((LivingEntity)npc.getEntity());
        if (!(en instanceof EntityInsentient)) {
            if (en instanceof EntityHumanNPC) {
                ((EntityHumanNPC)en).updatePathfindingRange(pathfindingRange);
            }
            return;
        }
        if (NMSImpl.PATHFINDING_RANGE == null) {
            return;
        }
        final EntityInsentient handle = (EntityInsentient)en;
        final NavigationAbstract navigation = handle.getNavigation();
        try {
            final AttributeInstance inst = (AttributeInstance)NMSImpl.PATHFINDING_RANGE.get(navigation);
            inst.setValue((double)pathfindingRange);
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
    }
    
    public static void checkAndUpdateHeight(final EntityLiving living, final boolean flag, final Consumer<Boolean> cb) {
        final float oldw = living.width;
        final float oldl = living.length;
        cb.accept(flag);
        if (oldw != living.width || living.length != oldl) {
            living.setPosition(living.locX - 0.01, living.locY, living.locZ - 0.01);
            living.setPosition(living.locX + 0.01, living.locY, living.locZ + 0.01);
        }
    }
    
    public static void clearGoals(final PathfinderGoalSelector... goalSelectors) {
        if (NMSImpl.GOAL_FIELD == null || goalSelectors == null) {
            return;
        }
        for (final PathfinderGoalSelector selector : goalSelectors) {
            try {
                final Collection<?> list = (Collection<?>)NMSImpl.GOAL_FIELD.get(selector);
                list.clear();
            }
            catch (final Exception e) {
                Messaging.logTr("citizens.nms-errors.clearing-goals", e.getLocalizedMessage());
            }
        }
    }
    
    private static CompoundTag convertNBT(final NBTTagCompound tag) {
        if (tag == null) {
            return new CompoundTag("", Collections.EMPTY_MAP);
        }
        final Map<String, Tag> tags = Maps.newHashMap();
        for (final String key : tag.c()) {
            tags.put(key, convertNBT(key, tag.get(key)));
        }
        return new CompoundTag("", tags);
    }
    
    private static Tag convertNBT(final String key, final NBTBase base) {
        if (base instanceof NBTTagInt) {
            return new IntTag(key, ((NBTTagInt)base).d());
        }
        if (base instanceof NBTTagFloat) {
            return new FloatTag(key, ((NBTTagFloat)base).h());
        }
        if (base instanceof NBTTagDouble) {
            return new DoubleTag(key, ((NBTTagDouble)base).g());
        }
        if (base instanceof NBTTagLong) {
            return new LongTag(key, ((NBTTagLong)base).c());
        }
        if (base instanceof NBTTagShort) {
            return new ShortTag(key, ((NBTTagShort)base).e());
        }
        if (base instanceof NBTTagByte) {
            return new ByteTag(key, ((NBTTagByte)base).f());
        }
        if (base instanceof NBTTagByteArray) {
            return new ByteArrayTag(key, ((NBTTagByteArray)base).c());
        }
        if (base instanceof NBTTagIntArray) {
            return new IntArrayTag(key, ((NBTTagIntArray)base).c());
        }
        if (base instanceof NBTTagString) {
            return new StringTag(key, base.toString());
        }
        if (base instanceof NBTTagList) {
            final List<NBTBase> list = (List<NBTBase>)base;
            final List<Tag> converted = Lists.newArrayList();
            if (list.size() > 0) {
                final Class<? extends Tag> tagType = convertNBT("", list.get(0)).getClass();
                for (int i = 0; i < list.size(); ++i) {
                    converted.add(convertNBT("", list.get(i)));
                }
                return new ListTag(key, tagType, converted);
            }
            return null;
        }
        else {
            if (base instanceof NBTTagCompound) {
                return convertNBT((NBTTagCompound)base);
            }
            if (base instanceof NBTTagEnd) {
                return new EndTag();
            }
            return null;
        }
    }
    
    public static void flyingMoveLogic(final EntityLiving entity, final float f, final float f1) {
        if (entity.bM()) {
            if (entity.V()) {
                final double d0 = entity.locY;
                float f2 = 0.8f;
                float f3 = 0.02f;
                float f4 = (float)EnchantmentManager.b((net.minecraft.server.v1_8_R3.Entity)entity);
                if (f4 > 3.0f) {
                    f4 = 3.0f;
                }
                if (!entity.onGround) {
                    f4 *= 0.5f;
                }
                if (f4 > 0.0f) {
                    f2 += (0.54600006f - f2) * f4 / 3.0f;
                    f3 += (entity.bI() * 1.0f - f3) * f4 / 3.0f;
                }
                entity.a(f, f1, f3);
                entity.move(entity.motX, entity.motY, entity.motZ);
                entity.motX *= f2;
                entity.motY *= 0.800000011920929;
                entity.motZ *= f2;
                entity.motY -= 0.02;
                if (entity.positionChanged && entity.c(entity.motX, entity.motY + 0.6000000238418579 - entity.locY + d0, entity.motZ)) {
                    entity.motY = 0.30000001192092896;
                }
            }
            else if (entity.ab()) {
                final double d0 = entity.locY;
                entity.a(f, f1, 0.02f);
                entity.move(entity.motX, entity.motY, entity.motZ);
                entity.motX *= 0.5;
                entity.motY *= 0.5;
                entity.motZ *= 0.5;
                entity.motY -= 0.02;
                if (entity.positionChanged && entity.c(entity.motX, entity.motY + 0.6000000238418579 - entity.locY + d0, entity.motZ)) {
                    entity.motY = 0.30000001192092896;
                }
            }
            else {
                float f5 = 0.91f;
                if (entity.onGround) {
                    f5 = entity.world.getType(new BlockPosition(MathHelper.floor(entity.locX), MathHelper.floor(entity.getBoundingBox().b) - 1, MathHelper.floor(entity.locZ))).getBlock().frictionFactor * 0.91f;
                }
                final float f6 = 0.16277136f / (f5 * f5 * f5);
                float f2;
                if (entity.onGround) {
                    f2 = entity.bI() * f6;
                }
                else {
                    f2 = entity.aM;
                }
                entity.a(f, f1, f2);
                f5 = 0.91f;
                if (entity.onGround) {
                    f5 = entity.world.getType(new BlockPosition(MathHelper.floor(entity.locX), MathHelper.floor(entity.getBoundingBox().b) - 1, MathHelper.floor(entity.locZ))).getBlock().frictionFactor * 0.91f;
                }
                if (entity.k_()) {
                    final float f3 = 0.15f;
                    entity.motX = MathHelper.a(entity.motX, (double)(-f3), (double)f3);
                    entity.motZ = MathHelper.a(entity.motZ, (double)(-f3), (double)f3);
                    entity.fallDistance = 0.0f;
                    if (entity.motY < -0.15) {
                        entity.motY = -0.15;
                    }
                    final boolean flag = entity.isSneaking() && entity instanceof EntityHuman;
                    if (flag && entity.motY < 0.0) {
                        entity.motY = 0.0;
                    }
                }
                entity.move(entity.motX, entity.motY, entity.motZ);
                if (entity.positionChanged && entity.k_()) {
                    entity.motY = 0.2;
                }
                if (entity.world.isClientSide && (!entity.world.isLoaded(new BlockPosition((int)entity.locX, 0, (int)entity.locZ)) || !entity.world.getChunkAtWorldCoords(new BlockPosition((int)entity.locX, 0, (int)entity.locZ)).o())) {
                    if (entity.locY > 0.0) {
                        entity.motY = -0.1;
                    }
                    else {
                        entity.motY = 0.0;
                    }
                }
                else {
                    entity.motY -= 0.08;
                }
                entity.motY *= 0.9800000190734863;
                entity.motX *= f5;
                entity.motZ *= f5;
            }
        }
        entity.aA = entity.aB;
        final double d0 = entity.locX - entity.lastX;
        final double d2 = entity.locZ - entity.lastZ;
        float f4 = MathHelper.sqrt(d0 * d0 + d2 * d2) * 4.0f;
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        entity.aB += (f4 - entity.aB) * 0.4f;
        entity.aC += entity.aB;
    }
    
    private static EntityLiving getHandle(final LivingEntity entity) {
        return (EntityLiving)getHandle((Entity)entity);
    }
    
    public static net.minecraft.server.v1_8_R3.Entity getHandle(final Entity entity) {
        if (!(entity instanceof CraftEntity)) {
            return null;
        }
        return ((CraftEntity)entity).getHandle();
    }
    
    public static NavigationAbstract getNavigation(final Entity entity) {
        final net.minecraft.server.v1_8_R3.Entity handle = getHandle(entity);
        return (handle instanceof EntityInsentient) ? ((EntityInsentient)handle).getNavigation() : ((handle instanceof EntityHumanNPC) ? ((EntityHumanNPC)handle).getNavigation() : null);
    }
    
    public static String getSoundEffect(final NPC npc, final String snd, final NPC.Metadata meta) {
        return (npc == null || !npc.data().has(meta)) ? snd : npc.data().get(meta, (snd == null) ? "" : snd.toString());
    }
    
    public static void initNetworkManager(final NetworkManager network) {
        if (NMSImpl.NETWORK_ADDRESS == null) {
            return;
        }
        try {
            network.channel = (Channel)new EmptyChannel(null);
            NMSImpl.NETWORK_ADDRESS.set(network, new SocketAddress() {
                private static final long serialVersionUID = 8207338859896320185L;
            });
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
    }
    
    public static boolean isLeashed(final NPC npc, final Supplier<Boolean> isLeashed, final EntityInsentient entity) {
        return NMS.isLeashed(npc, isLeashed, () -> entity.unleash(true, false));
    }
    
    public static boolean isNavigationFinished(final NavigationAbstract navigation) {
        return navigation.m();
    }
    
    public static void minecartItemLogic(final EntityMinecartAbstract minecart) {
        final NPC npc = ((NPCHolder)minecart).getNPC();
        if (npc == null) {
            return;
        }
        final Material mat = Material.getMaterial((String)npc.data().get(NPC.Metadata.MINECART_ITEM, ""));
        final int data = npc.data().get(NPC.Metadata.MINECART_ITEM_DATA, 0);
        final int offset = npc.data().get(NPC.Metadata.MINECART_OFFSET, 0);
        minecart.a(mat != null);
        if (mat != null) {
            minecart.setDisplayBlock(net.minecraft.server.v1_8_R3.Block.getById(mat.getId()).fromLegacyData(data));
        }
        minecart.SetDisplayBlockOffset(offset);
    }
    
    public static void sendPacket(final Player player, final Packet<?> packet) {
        if (packet == null) {
            return;
        }
        ((EntityPlayer)getHandle((LivingEntity)player)).playerConnection.sendPacket((Packet)packet);
    }
    
    public static void sendPacketNearby(final Player from, final Location location, final Packet<?> packet) {
        sendPacketNearby(from, location, packet, 64.0);
    }
    
    public static void sendPacketNearby(final Player from, final Location location, final Packet<?> packet, final double radius) {
        final List<Packet<?>> list = new ArrayList<Packet<?>>();
        list.add(packet);
        sendPacketsNearby(from, location, list, radius);
    }
    
    public static void sendPacketsNearby(final Player from, final Location location, final Collection<Packet<?>> packets, double radius) {
        radius *= radius;
        final org.bukkit.World world = location.getWorld();
        for (final Player player : CitizensAPI.getLocationLookup().getNearbyPlayers(location, radius)) {
            if (world == player.getWorld() && (from == null || player.canSee(from))) {
                if (location.distanceSquared(player.getLocation(NMSImpl.PACKET_CACHE_LOCATION)) > radius) {
                    continue;
                }
                for (final Packet<?> packet : packets) {
                    sendPacket(player, packet);
                }
            }
        }
    }
    
    public static void sendPacketsNearby(final Player from, final Location location, final Packet<?>... packets) {
        sendPacketsNearby(from, location, Arrays.asList(packets), 64.0);
    }
    
    public static void setLookControl(final EntityInsentient mob, final ControllerLook control) {
        try {
            NMSImpl.LOOK_CONTROL_SETTER.invoke(mob, control);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setSize(final net.minecraft.server.v1_8_R3.Entity entity, final float f, final float f1, final boolean justCreated) {
        if (f != entity.width || f1 != entity.length) {
            final float f2 = entity.width;
            entity.width = f;
            entity.length = f1;
            entity.a(new AxisAlignedBB(entity.getBoundingBox().a, entity.getBoundingBox().b, entity.getBoundingBox().c, entity.getBoundingBox().a + entity.width, entity.getBoundingBox().b + entity.length, entity.getBoundingBox().c + entity.width));
            if (entity.width > f2 && !justCreated && !entity.world.isClientSide) {
                entity.move((double)((f2 - entity.width) / 2.0f), 0.0, (double)((f2 - entity.width) / 2.0f));
            }
        }
    }
    
    public static void stopNavigation(final NavigationAbstract navigation) {
        navigation.n();
    }
    
    public static void updateAI(final EntityLiving entity) {
        if (entity instanceof EntityInsentient) {
            final EntityInsentient handle = (EntityInsentient)entity;
            handle.getEntitySenses().a();
            updateNavigation(handle.getNavigation());
            handle.getControllerMove().c();
            handle.getControllerLook().a();
            handle.getControllerJump().b();
        }
        else if (entity instanceof EntityHumanNPC) {
            ((EntityHumanNPC)entity).updateAI();
        }
    }
    
    public static void updateNavigation(final NavigationAbstract navigation) {
        navigation.k();
    }
    
    static {
        BAD_CONTROLLER_LOOK = EnumSet.of(EntityType.SILVERFISH, new EntityType[] { EntityType.ENDERMITE, EntityType.ENDER_DRAGON, EntityType.BAT, EntityType.SLIME, EntityType.MAGMA_CUBE, EntityType.HORSE, EntityType.GHAST });
        NMSImpl.ENDERDRAGON_CHECK_WALLS = NMS.getFirstMethodHandleWithReturnType(EntityEnderDragon.class, true, Boolean.TYPE, AxisAlignedBB.class);
        NMSImpl.ENTITY_ATTACK_A = NMS.getMethod(net.minecraft.server.v1_8_R3.Entity.class, "a", true, EntityLiving.class, net.minecraft.server.v1_8_R3.Entity.class);
        FROM_LOCATION = new Location((org.bukkit.World)null, 0.0, 0.0, 0.0);
        NMSImpl.GET_NMS_BLOCK = NMS.getMethod(CraftBlock.class, "getNMSBlock", false, (Class<?>[])new Class[0]);
        NMSImpl.GOAL_FIELD = NMS.getField(PathfinderGoalSelector.class, "b");
        JUMP_FIELD = NMS.getField(EntityLiving.class, "aY");
        LOOK_CONTROL_SETTER = NMS.getFirstSetter(EntityInsentient.class, ControllerLook.class);
        NMSImpl.MOVE_CONTROLLER_MOVING = NMS.getField(ControllerMove.class, "f");
        NMSImpl.NAVIGATION_WORLD_FIELD = NMS.getField(NavigationAbstract.class, "c");
        NMSImpl.NETWORK_ADDRESS = NMS.getField(NetworkManager.class, "l");
        PACKET_CACHE_LOCATION = new Location((org.bukkit.World)null, 0.0, 0.0, 0.0);
        NMSImpl.PATHFINDING_RANGE = NMS.getField(NavigationAbstract.class, "a");
        RANDOM = Util.getFastRandom();
        REPAIR_INVENTORY = NMS.getGetter(ContainerAnvil.class, "h");
        RESULT_INVENTORY = NMS.getGetter(ContainerAnvil.class, "g");
        NMSImpl.TRACKED_ENTITY_SET = NMS.getField(EntityTracker.class, "c");
        try {
            Field field = NMS.getField(EntityTypes.class, "f");
            NMSImpl.ENTITY_CLASS_TO_INT = (Map)field.get(null);
            field = NMS.getField(EntityTypes.class, "d");
            NMSImpl.ENTITY_CLASS_TO_NAME = (Map)field.get(null);
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.getting-id-mapping", e.getMessage());
        }
        try {
            (NMSImpl.MAKE_REQUEST = YggdrasilAuthenticationService.class.getDeclaredMethod("makeRequest", URL.class, Object.class, Class.class)).setAccessible(true);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private static class CitizensInventoryAnvil extends CraftInventoryAnvil implements ForwardingInventory
    {
        private final Inventory wrapped;
        
        public CitizensInventoryAnvil(final Location location, final IInventory inventory, final IInventory resultInventory, final ContainerAnvil container, final Inventory wrapped) {
            super(inventory, resultInventory);
            this.wrapped = wrapped;
        }
        
        public Inventory getWrapped() {
            return this.wrapped;
        }
        
        public void setItem(final int slot, final org.bukkit.inventory.ItemStack item) {
            this.wrapped.setItem(slot, item);
            super.setItem(slot, item);
        }
    }
    
    private static class NavigationFieldWrapper implements MCTargetStrategy.TargetNavigator
    {
        private final Entity entity;
        private final NavigationAbstract navigation;
        private final NavigatorParameters parameters;
        private final Entity target;
        
        private NavigationFieldWrapper(final Entity entity, final NavigationAbstract navigation, final Entity target, final NavigatorParameters parameters) {
            this.entity = entity;
            this.navigation = navigation;
            this.target = target;
            this.parameters = parameters;
        }
        
        @Override
        public Location getCurrentDestination() {
            return NMS.getDestination(this.entity);
        }
        
        @Override
        public Iterable<Vector> getPath() {
            return new NavigationIterable(this.navigation);
        }
        
        @Override
        public void setPath() {
            final Location location = this.parameters.entityTargetLocationMapper().apply(this.target);
            if (location == null) {
                throw new IllegalStateException("mapper should not return null");
            }
            this.navigation.a(location.getX(), location.getY(), location.getZ(), (double)this.parameters.speed());
        }
        
        @Override
        public void stop() {
            NMSImpl.stopNavigation(this.navigation);
        }
        
        @Override
        public void update() {
            NMSImpl.updateNavigation(this.navigation);
        }
    }
    
    private static class NavigationIterable implements Iterable<Vector>
    {
        private final NavigationAbstract navigation;
        
        public NavigationIterable(final NavigationAbstract nav) {
            this.navigation = nav;
        }
        
        @Override
        public Iterator<Vector> iterator() {
            final int npoints = (this.navigation.j() == null) ? 0 : this.navigation.j().d();
            return new Iterator<Vector>() {
                PathPoint curr = (npoints > 0) ? NavigationIterable.this.navigation.j().a(0) : null;
                int i = 0;
                
                @Override
                public boolean hasNext() {
                    return this.curr != null;
                }
                
                @Override
                public Vector next() {
                    final PathPoint old = this.curr;
                    this.curr = ((this.i + 1 < npoints) ? NavigationIterable.this.navigation.j().a(++this.i) : null);
                    return new Vector(old.a, old.b, old.c);
                }
                
                @Override
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }
}

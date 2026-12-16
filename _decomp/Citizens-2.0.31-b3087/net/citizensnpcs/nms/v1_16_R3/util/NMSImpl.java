// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.citizensnpcs.api.gui.ForwardingInventory;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryAnvil;
import net.minecraft.server.v1_16_R3.EntityEnderman;
import net.minecraft.server.v1_16_R3.EntityRabbit;
import net.minecraft.server.v1_16_R3.EntityFishSchool;
import net.minecraft.server.v1_16_R3.EntityEnderDragon;
import org.bukkit.craftbukkit.v1_16_R3.boss.CraftBossBar;
import net.minecraft.server.v1_16_R3.BehaviorController;
import java.util.EnumSet;
import net.minecraft.server.v1_16_R3.AttributeMapBase;
import java.util.SortedMap;
import net.minecraft.server.v1_16_R3.EntityFish;
import net.minecraft.server.v1_16_R3.ControllerLook;
import net.minecraft.server.v1_16_R3.AttributeProvider;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.v1_16_R3.AttributeBase;
import net.minecraft.server.v1_16_R3.AdvancementDataPlayer;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.EntityPufferFish;
import net.minecraft.server.v1_16_R3.EntityTurtle;
import net.minecraft.server.v1_16_R3.EntityMinecartAbstract;
import java.net.SocketAddress;
import io.netty.channel.Channel;
import net.citizensnpcs.util.EmptyChannel;
import net.minecraft.server.v1_16_R3.NetworkManager;
import java.util.TreeMap;
import net.minecraft.server.v1_16_R3.Fluid;
import net.minecraft.server.v1_16_R3.EntityBird;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import net.minecraft.server.v1_16_R3.TagsFluid;
import net.minecraft.server.v1_16_R3.EnumMoveType;
import net.minecraft.server.v1_16_R3.MobEffects;
import java.util.function.Supplier;
import net.citizensnpcs.api.jnbt.EndTag;
import net.minecraft.server.v1_16_R3.NBTTagEnd;
import net.citizensnpcs.api.jnbt.ListTag;
import net.minecraft.server.v1_16_R3.NBTTagList;
import net.citizensnpcs.api.jnbt.StringTag;
import net.minecraft.server.v1_16_R3.NBTTagString;
import net.citizensnpcs.api.jnbt.IntArrayTag;
import net.minecraft.server.v1_16_R3.NBTTagIntArray;
import net.citizensnpcs.api.jnbt.ByteArrayTag;
import net.minecraft.server.v1_16_R3.NBTTagByteArray;
import net.citizensnpcs.api.jnbt.ByteTag;
import net.minecraft.server.v1_16_R3.NBTTagByte;
import net.citizensnpcs.api.jnbt.ShortTag;
import net.minecraft.server.v1_16_R3.NBTTagShort;
import net.citizensnpcs.api.jnbt.LongTag;
import net.minecraft.server.v1_16_R3.NBTTagLong;
import net.citizensnpcs.api.jnbt.DoubleTag;
import net.minecraft.server.v1_16_R3.NBTTagDouble;
import net.citizensnpcs.api.jnbt.FloatTag;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import net.citizensnpcs.api.jnbt.IntTag;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.citizensnpcs.api.jnbt.Tag;
import java.util.Collections;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.minecraft.server.v1_16_R3.PathfinderGoalSelector;
import net.minecraft.server.v1_16_R3.MathHelper;
import net.citizensnpcs.api.util.Messaging;
import net.minecraft.server.v1_16_R3.ChatComponentText;
import net.minecraft.server.v1_16_R3.Containers;
import net.minecraft.server.v1_16_R3.RegistryBlocks;
import net.minecraft.server.v1_16_R3.IRegistry;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftWither;
import org.bukkit.entity.Wither;
import net.minecraft.server.v1_16_R3.EntityPose;
import net.minecraft.server.v1_16_R3.EntityTameableAnimal;
import org.bukkit.entity.Ocelot;
import net.minecraft.server.v1_16_R3.ControllerJump;
import net.minecraft.server.v1_16_R3.EntityPolarBear;
import net.minecraft.server.v1_16_R3.EntityPiglin;
import org.bukkit.entity.Piglin;
import net.minecraft.server.v1_16_R3.EntityShulker;
import net.minecraft.server.v1_16_R3.EntityPanda;
import net.minecraft.server.v1_16_R3.ControllerMoveFlying;
import net.minecraft.server.v1_16_R3.EntityCat;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.EntityDim;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.ScoreboardTeam;
import net.minecraft.server.v1_16_R3.PacketPlayOutScoreboardTeam;
import org.bukkit.scoreboard.Team;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.minecraft.server.v1_16_R3.PacketPlayOutPlayerInfo;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.Vec3D;
import java.util.Collection;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntity;
import net.citizensnpcs.nms.v1_16_R3.entity.EntityHumanNPC;
import net.minecraft.server.v1_16_R3.EntityFishingHook;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import com.google.common.base.Preconditions;
import net.citizensnpcs.api.trait.TraitInfo;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.v1_16_R3.EntityHorseAbstract;
import org.bukkit.entity.Tameable;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_16_R3.ChatMessage;
import net.minecraft.server.v1_16_R3.Container;
import org.bukkit.entity.HumanEntity;
import net.minecraft.server.v1_16_R3.Slot;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.PlayerInventory;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryView;
import net.minecraft.server.v1_16_R3.ContainerAnvil;
import net.minecraft.server.v1_16_R3.ContainerAccess;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import net.citizensnpcs.trait.RotationTrait;
import net.citizensnpcs.nms.v1_16_R3.entity.ZombieVillagerController;
import net.citizensnpcs.nms.v1_16_R3.entity.ZombieController;
import net.citizensnpcs.nms.v1_16_R3.entity.SkeletonWitherController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.WitherSkullController;
import net.citizensnpcs.nms.v1_16_R3.entity.WitherController;
import net.citizensnpcs.nms.v1_16_R3.entity.WitchController;
import net.citizensnpcs.nms.v1_16_R3.entity.WolfController;
import net.citizensnpcs.nms.v1_16_R3.entity.VindicatorController;
import net.citizensnpcs.nms.v1_16_R3.entity.VillagerController;
import net.citizensnpcs.nms.v1_16_R3.entity.VexController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.TNTPrimedController;
import net.citizensnpcs.nms.v1_16_R3.entity.TurtleController;
import net.citizensnpcs.nms.v1_16_R3.entity.TropicalFishController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ThrownTridentController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ThrownExpBottleController;
import net.citizensnpcs.nms.v1_16_R3.entity.SquidController;
import net.citizensnpcs.nms.v1_16_R3.entity.SpiderController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.SpectralArrowController;
import net.citizensnpcs.nms.v1_16_R3.entity.SnowmanController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.SnowballController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.SmallFireballController;
import net.citizensnpcs.nms.v1_16_R3.entity.SlimeController;
import net.citizensnpcs.nms.v1_16_R3.entity.StriderController;
import net.citizensnpcs.nms.v1_16_R3.entity.SkeletonStrayController;
import net.citizensnpcs.nms.v1_16_R3.entity.SkeletonController;
import net.citizensnpcs.nms.v1_16_R3.entity.SilverfishController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ShulkerBulletController;
import net.citizensnpcs.nms.v1_16_R3.entity.ShulkerController;
import net.citizensnpcs.nms.v1_16_R3.entity.SheepController;
import net.citizensnpcs.nms.v1_16_R3.entity.SalmonController;
import net.citizensnpcs.nms.v1_16_R3.entity.RavagerController;
import net.citizensnpcs.nms.v1_16_R3.entity.RabbitController;
import net.citizensnpcs.nms.v1_16_R3.entity.PufferFishController;
import net.citizensnpcs.nms.v1_16_R3.entity.HumanController;
import net.citizensnpcs.nms.v1_16_R3.entity.PolarBearController;
import net.citizensnpcs.nms.v1_16_R3.entity.ZoglinController;
import net.citizensnpcs.nms.v1_16_R3.entity.PigZombieController;
import net.citizensnpcs.nms.v1_16_R3.entity.HoglinController;
import net.citizensnpcs.nms.v1_16_R3.entity.PiglinBruteController;
import net.citizensnpcs.nms.v1_16_R3.entity.PiglinController;
import net.citizensnpcs.nms.v1_16_R3.entity.PigController;
import net.citizensnpcs.nms.v1_16_R3.entity.PillagerController;
import net.citizensnpcs.nms.v1_16_R3.entity.PhantomController;
import net.citizensnpcs.nms.v1_16_R3.entity.ParrotController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.PaintingController;
import net.citizensnpcs.nms.v1_16_R3.entity.PandaController;
import net.citizensnpcs.nms.v1_16_R3.entity.OcelotController;
import net.citizensnpcs.nms.v1_16_R3.entity.MushroomCowController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartTNTController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartHopperController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartFurnaceController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartCommandController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartChestController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.MinecartRideableController;
import net.citizensnpcs.nms.v1_16_R3.entity.MagmaCubeController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ThrownPotionController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.LlamaSpitController;
import net.citizensnpcs.nms.v1_16_R3.entity.WanderingTraderController;
import net.citizensnpcs.nms.v1_16_R3.entity.TraderLlamaController;
import net.citizensnpcs.nms.v1_16_R3.entity.LlamaController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.LeashController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ItemFrameController;
import net.citizensnpcs.nms.v1_16_R3.entity.IllusionerController;
import net.citizensnpcs.nms.v1_16_R3.entity.IronGolemController;
import net.citizensnpcs.nms.v1_16_R3.entity.ZombieHuskController;
import net.citizensnpcs.nms.v1_16_R3.entity.HorseZombieController;
import net.citizensnpcs.nms.v1_16_R3.entity.HorseSkeletonController;
import net.citizensnpcs.nms.v1_16_R3.entity.HorseMuleController;
import net.citizensnpcs.nms.v1_16_R3.entity.HorseDonkeyController;
import net.citizensnpcs.nms.v1_16_R3.entity.HorseController;
import net.citizensnpcs.nms.v1_16_R3.entity.GuardianController;
import net.citizensnpcs.nms.v1_16_R3.entity.GiantController;
import net.citizensnpcs.nms.v1_16_R3.entity.GhastController;
import net.citizensnpcs.nms.v1_16_R3.entity.FoxController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.FishingHookController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.LargeFireballController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.FireworkController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.FallingBlockController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.EvokerFangsController;
import net.citizensnpcs.nms.v1_16_R3.entity.EvokerController;
import net.citizensnpcs.nms.v1_16_R3.entity.EndermiteController;
import net.citizensnpcs.nms.v1_16_R3.entity.EndermanController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.EnderSignalController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.EnderPearlController;
import net.citizensnpcs.nms.v1_16_R3.entity.EnderDragonController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.EnderCrystalController;
import net.citizensnpcs.nms.v1_16_R3.entity.GuardianElderController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.EggController;
import net.citizensnpcs.nms.v1_16_R3.entity.DrownedController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.ItemController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.DragonFireballController;
import net.citizensnpcs.nms.v1_16_R3.entity.DolphinController;
import net.citizensnpcs.nms.v1_16_R3.entity.CreeperController;
import net.citizensnpcs.nms.v1_16_R3.entity.CowController;
import net.citizensnpcs.nms.v1_16_R3.entity.CodController;
import net.citizensnpcs.nms.v1_16_R3.entity.ChickenController;
import net.citizensnpcs.nms.v1_16_R3.entity.CaveSpiderController;
import net.citizensnpcs.nms.v1_16_R3.entity.CatController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.BoatController;
import net.citizensnpcs.nms.v1_16_R3.entity.BlazeController;
import net.citizensnpcs.nms.v1_16_R3.entity.BeeController;
import net.citizensnpcs.nms.v1_16_R3.entity.BatController;
import net.citizensnpcs.nms.v1_16_R3.entity.ArmorStandController;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.TippedArrowController;
import net.citizensnpcs.npc.EntityController;
import net.citizensnpcs.npc.EntityControllers;
import net.citizensnpcs.nms.v1_16_R3.entity.nonliving.AreaEffectCloudController;
import net.citizensnpcs.trait.versioned.VillagerTrait;
import net.citizensnpcs.trait.versioned.TropicalFishTrait;
import net.citizensnpcs.trait.versioned.SnowmanTrait;
import net.citizensnpcs.trait.versioned.ShulkerTrait;
import net.citizensnpcs.trait.versioned.SpellcasterTrait;
import net.citizensnpcs.trait.versioned.PufferFishTrait;
import net.citizensnpcs.trait.versioned.PolarBearTrait;
import net.citizensnpcs.trait.versioned.PhantomTrait;
import net.citizensnpcs.trait.versioned.PiglinTrait;
import net.citizensnpcs.trait.versioned.PandaTrait;
import net.citizensnpcs.trait.versioned.ParrotTrait;
import net.citizensnpcs.trait.versioned.MushroomCowTrait;
import net.citizensnpcs.trait.versioned.LlamaTrait;
import net.citizensnpcs.trait.versioned.FoxTrait;
import net.citizensnpcs.trait.versioned.CatTrait;
import net.citizensnpcs.trait.versioned.BossBarTrait;
import net.citizensnpcs.trait.versioned.BeeTrait;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.versioned.EnderDragonTrait;
import net.citizensnpcs.api.command.CommandManager;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.citizensnpcs.npc.ai.MCTargetStrategy;
import net.minecraft.server.v1_16_R3.EntitySize;
import net.minecraft.server.v1_16_R3.EntityHorse;
import org.bukkit.Material;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import net.citizensnpcs.api.astar.pathfinder.DoorExaminer;
import net.minecraft.server.v1_16_R3.PathType;
import net.minecraft.server.v1_16_R3.NavigationAbstract;
import net.minecraft.server.v1_16_R3.PathEntity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import com.google.common.collect.Iterables;
import net.minecraft.server.v1_16_R3.PathPoint;
import net.citizensnpcs.npc.ai.MCNavigationStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.command.CraftBlockCommandSender;
import org.bukkit.command.BlockCommandSender;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.CraftSound;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.Sound;
import net.citizensnpcs.util.NMS;
import org.bukkit.inventory.meta.SkullMeta;
import net.minecraft.server.v1_16_R3.EntityHuman;
import com.google.common.base.Function;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.citizensnpcs.api.jnbt.CompoundTag;
import com.mojang.authlib.GameProfileRepository;
import net.minecraft.server.v1_16_R3.ControllerMove;
import net.minecraft.server.v1_16_R3.VoxelShape;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlock;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import net.citizensnpcs.api.util.BoundingBox;
import net.minecraft.server.v1_16_R3.BossBattleServer;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import net.minecraft.server.v1_16_R3.EnderDragonBattle;
import net.minecraft.server.v1_16_R3.EntityWither;
import org.bukkit.boss.BossBar;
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
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.Bukkit;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import com.mojang.datafixers.util.Pair;
import com.google.common.collect.Lists;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.Packet;
import com.google.common.collect.Maps;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import java.util.function.Consumer;
import net.minecraft.server.v1_16_R3.EntityTrackerEntry;
import java.util.Objects;
import com.google.common.collect.Sets;
import net.citizensnpcs.util.EntityPacketTracker;
import net.minecraft.server.v1_16_R3.AttributeModifiable;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.Enchantments;
import net.minecraft.server.v1_16_R3.EnchantmentManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.GenericAttributes;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.citizensnpcs.util.PlayerAnimation;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.PlayerChunkMap;
import net.minecraft.server.v1_16_R3.ChunkProviderServer;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import org.bukkit.entity.Entity;
import java.lang.reflect.Field;
import java.util.Random;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.util.Map;
import org.bukkit.entity.EntityType;
import java.util.Set;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.util.NMSBridge;

public class NMSImpl implements NMSBridge
{
    private static final MethodHandle ADVANCEMENT_PLAYER_FIELD;
    private static final MethodHandle ATTRIBUTE_MAP;
    private static final MethodHandle ATTRIBUTE_PROVIDER_MAP;
    private static final MethodHandle ATTRIBUTE_PROVIDER_MAP_SETTER;
    private static final Set<EntityType> BAD_CONTROLLER_LOOK;
    private static final MethodHandle BEHAVIOR_MAP;
    private static final MethodHandle BUKKITENTITY_FIELD_SETTER;
    private static final MethodHandle CHUNKMAP_UPDATE_PLAYER_STATUS;
    private static final Map<Class<?>, EntityTypes<?>> CITIZENS_ENTITY_TYPES;
    private static final MethodHandle CRAFT_BOSSBAR_HANDLE_FIELD;
    private static MethodHandle CRAFTSOUND_GETSOUND;
    private static final float DEFAULT_SPEED = 1.0f;
    private static final MethodHandle ENDERDRAGON_BATTLE_FIELD;
    public static MethodHandle ENDERDRAGON_CHECK_WALLS;
    private static DataWatcherObject<Boolean> ENDERMAN_ANGRY;
    private static final MethodHandle ENTITY_FISH_NUM_IN_SCHOOL;
    private static final MethodHandle ENTITY_GET_SOUND_FALL;
    private static CustomEntityRegistry ENTITY_REGISTRY;
    private static final MethodHandle ENTITY_SETPOSE_METHOD;
    private static final MethodHandle ENTITY_TRACKER_ENTRY_GETTER;
    private static final MethodHandle FISHING_HOOK_HOOKED;
    private static final MethodHandle FISHING_HOOK_HOOKED_SETTER;
    private static final MethodHandle FLYING_MOVECONTROL_FLOAT_GETTER;
    private static final MethodHandle FLYING_MOVECONTROL_FLOAT_SETTER;
    private static final Location FROM_LOCATION;
    private static final MethodHandle GOAL_SET_FIELD;
    private static final MethodHandle HEAD_HEIGHT;
    private static final MethodHandle HEAD_HEIGHT_METHOD;
    private static final MethodHandle JUMP_FIELD;
    private static final MethodHandle LOOK_CONTROL_SETTER;
    private static final MethodHandle MAKE_REQUEST;
    private static MethodHandle MOVE_CONTROLLER_MOVING;
    private static final MethodHandle NAVIGATION_A;
    private static final MethodHandle NAVIGATION_S;
    private static final MethodHandle NAVIGATION_WORLD_FIELD;
    public static final Location PACKET_CACHE_LOCATION;
    private static final MethodHandle PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER;
    private static final MethodHandle PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER;
    private static final MethodHandle PUFFERFISH_C;
    private static final MethodHandle PUFFERFISH_D;
    private static final MethodHandle RABBIT_DATAWATCHER_FIELD;
    private static final Random RANDOM;
    private static MethodHandle SET_PROFILE_METHOD;
    private static final MethodHandle SIZE_FIELD_GETTER;
    private static final MethodHandle SIZE_FIELD_SETTER;
    private static Field SKULL_PROFILE_FIELD;
    private static MethodHandle SOUNDEFFECT_KEY;
    private static MethodHandle TEAM_FIELD;
    
    public NMSImpl() {
        this.loadEntityTypes();
    }
    
    @Override
    public void activate(final Entity entity) {
        getHandle(entity).activatedTick = MinecraftServer.currentTick;
    }
    
    @Override
    public boolean addEntityToWorld(final Entity entity, final CreatureSpawnEvent.SpawnReason custom) {
        int viewDistance = -1;
        PlayerChunkMap chunkMap = null;
        try {
            if (entity instanceof Player) {
                chunkMap = ((ChunkProviderServer)getHandle(entity).world.getChunkProvider()).playerChunkMap;
                viewDistance = NMSImpl.PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER.invoke(chunkMap);
                NMSImpl.PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER.invoke(chunkMap, -1);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        final boolean success = getHandle(entity).world.addEntity(getHandle(entity), custom);
        try {
            if (chunkMap != null) {
                NMSImpl.PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER.invoke(chunkMap, viewDistance);
            }
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
        return success;
    }
    
    @Override
    public void addOrRemoveFromPlayerList(final Entity entity, final boolean remove) {
        if (entity == null) {
            return;
        }
        final EntityPlayer handle = (EntityPlayer)getHandle(entity);
        if (handle.world == null) {
            return;
        }
        if (remove) {
            handle.world.getPlayers().remove(handle);
        }
        else if (!handle.world.getPlayers().contains(handle)) {
            handle.world.getPlayers().add(handle);
        }
        try {
            NMSImpl.CHUNKMAP_UPDATE_PLAYER_STATUS.invoke(((WorldServer)handle.world).getChunkProvider().playerChunkMap, handle, !remove);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void attack(final LivingEntity attacker, final LivingEntity btarget) {
        final EntityLiving handle = getHandle(attacker);
        final EntityLiving target = getHandle(btarget);
        if (handle instanceof EntityPlayer) {
            ((EntityPlayer)handle).attack((net.minecraft.server.v1_16_R3.Entity)target);
            PlayerAnimation.ARM_SWING.play((Player)handle.getBukkitEntity());
            return;
        }
        if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).attackEntity((net.minecraft.server.v1_16_R3.Entity)target);
            return;
        }
        final AttributeModifiable attackDamage = handle.getAttributeInstance(GenericAttributes.ATTACK_DAMAGE);
        float f = (float)((attackDamage == null) ? 1.0 : attackDamage.getValue());
        int i = 0;
        if (target instanceof EntityLiving) {
            f += EnchantmentManager.a(handle.getItemInMainHand(), target.getMonsterType());
            i += EnchantmentManager.a(Enchantments.KNOCKBACK, handle);
        }
        final boolean flag = target.damageEntity(DamageSource.mobAttack(handle), f);
        if (!flag) {
            return;
        }
        if (i > 0) {
            target.f(-Math.sin(handle.yaw * 3.141592653589793 / 180.0) * i * 0.5, 0.1, Math.cos(handle.yaw * 3.141592653589793 / 180.0) * i * 0.5);
            handle.setMot(handle.getMot().d(0.6, 1.0, 0.6));
        }
        final int fireAspectLevel = EnchantmentManager.getFireAspectEnchantmentLevel(handle);
        if (fireAspectLevel > 0) {
            target.setOnFire(fireAspectLevel * 4);
        }
    }
    
    @Override
    public void cancelMoveDestination(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        final MobAI ai = MobAI.from(handle);
        if (ai.getMoveControl() instanceof EntityMoveControl) {
            ((EntityMoveControl)ai.getMoveControl()).f = false;
        }
        else {
            try {
                NMSImpl.MOVE_CONTROLLER_MOVING.invoke(ai.getMoveControl(), (Void)null);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
    }
    
    @Override
    public EntityPacketTracker createPacketTracker(final Entity entity, final EntityPacketTracker.PacketAggregator agg) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        final Set<EntityPlayer> linked = Sets.newIdentityHashSet();
        final WorldServer worldServer = (WorldServer)handle.world;
        final net.minecraft.server.v1_16_R3.Entity entity2 = handle;
        final int updateInterval = handle.getEntityType().getUpdateInterval();
        final boolean deltaTracking = handle.getEntityType().isDeltaTracking();
        Objects.requireNonNull(agg);
        final EntityTrackerEntry tracker = new EntityTrackerEntry(worldServer, entity2, updateInterval, deltaTracking, (Consumer)agg::send, (Set)linked);
        final Map<EnumItemSlot, ItemStack> equipment = Maps.newEnumMap((Class)EnumItemSlot.class);
        return new EntityPacketTracker() {
            @Override
            public void link(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                handle.dead = false;
                tracker.b(p);
                linked.add(p);
                agg.add(p.getUniqueID(), packet -> p.playerConnection.sendPacket((Packet)packet));
                handle.dead = true;
            }
            
            @Override
            public void run() {
                if (handle instanceof EntityLiving) {
                    boolean changed = false;
                    final EntityLiving entity = (EntityLiving)handle;
                    for (final EnumItemSlot slot : EnumItemSlot.values()) {
                        final ItemStack old = equipment.getOrDefault(slot, ItemStack.b);
                        final ItemStack curr = entity.getEquipment(slot);
                        if (!changed && !ItemStack.matches(old, curr)) {
                            changed = true;
                        }
                        equipment.put(slot, curr);
                    }
                    if (changed) {
                        final List<Pair<EnumItemSlot, ItemStack>> vals = Lists.newArrayList();
                        for (final EnumItemSlot slot2 : EnumItemSlot.values()) {
                            vals.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)slot2, (Object)equipment.get(slot2)));
                        }
                        agg.send(new PacketPlayOutEntityEquipment(handle.getId(), (List)vals));
                    }
                }
                tracker.a();
            }
            
            @Override
            public void unlink(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                tracker.a(p);
                linked.remove(p);
                agg.removeConnection(p.getUniqueID());
            }
            
            @Override
            public void unlinkAll(final Consumer<Player> callback) {
                handle.die();
                for (final EntityPlayer link : Lists.newArrayList((Iterable)linked)) {
                    final Player entity = (Player)link.getBukkitEntity();
                    this.unlink(entity);
                    if (callback != null) {
                        callback.accept(entity);
                    }
                }
                linked.clear();
            }
        };
    }
    
    @Override
    public GameProfile fillProfileProperties(final GameProfile profile, final boolean requireSecure) throws Throwable {
        if (Bukkit.isPrimaryThread()) {
            throw new IllegalStateException("NMS.fillProfileProperties cannot be invoked from the main thread.");
        }
        final MinecraftSessionService sessionService = ((CraftServer)Bukkit.getServer()).getServer().getMinecraftSessionService();
        if (!(sessionService instanceof YggdrasilMinecraftSessionService)) {
            return sessionService.fillProfileProperties(profile, requireSecure);
        }
        final YggdrasilAuthenticationService auth = ((YggdrasilMinecraftSessionService)sessionService).getAuthenticationService();
        URL url = HttpAuthenticationService.constantURL(this.getAuthServerBaseUrl() + UUIDTypeAdapter.fromUUID(profile.getId()));
        url = HttpAuthenticationService.concatenateURL(url, "unsigned=" + !requireSecure);
        final MinecraftProfilePropertiesResponse response = NMSImpl.MAKE_REQUEST.invoke(auth, url, (Void)null, (Class)MinecraftProfilePropertiesResponse.class);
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
    public BossBar getBossBar(final Entity entity) {
        BossBattleServer bserver = null;
        try {
            if (entity.getType() == EntityType.WITHER) {
                bserver = ((EntityWither)getHandle(entity)).bossBattle;
            }
            else if (entity.getType() == EntityType.ENDER_DRAGON) {
                final Object battleObject = NMSImpl.ENDERDRAGON_BATTLE_FIELD.invoke(getHandle(entity));
                if (battleObject == null) {
                    return null;
                }
                bserver = ((EnderDragonBattle)battleObject).bossBattle;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        if (bserver == null) {
            return null;
        }
        final BossBar ret = Bukkit.createBossBar("", BarColor.BLUE, BarStyle.SEGMENTED_10, new BarFlag[0]);
        try {
            NMSImpl.CRAFT_BOSSBAR_HANDLE_FIELD.invoke(ret, bserver);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
        return ret;
    }
    
    @Override
    public BoundingBox getBoundingBox(final Entity handle) {
        return NMSBoundingBox.wrap(getHandle(handle).getBoundingBox());
    }
    
    @Override
    public BoundingBox getCollisionBox(final Block block) {
        final WorldServer world = ((CraftWorld)block.getWorld()).getHandle();
        final VoxelShape shape = ((CraftBlock)block).getNMS().getCollisionShape((IBlockAccess)world, ((CraftBlock)block).getPosition());
        return shape.isEmpty() ? BoundingBox.EMPTY : NMSBoundingBox.wrap(shape.getBoundingBox());
    }
    
    @Override
    public Location getDestination(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        final ControllerMove controller = (handle instanceof EntityInsentient) ? ((EntityInsentient)handle).getControllerMove() : ((handle instanceof MobAI) ? ((MobAI)handle).getMoveControl() : null);
        if (controller == null || !controller.b()) {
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
        return getHandle((LivingEntity)entity).getHeadRotation();
    }
    
    @Override
    public double getHeight(final Entity entity) {
        return entity.getHeight();
    }
    
    @Override
    public float getHorizontalMovement(final Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        final EntityLiving handle = getHandle((LivingEntity)entity);
        return handle.aT;
    }
    
    @Override
    public CompoundTag getNBT(final org.bukkit.inventory.ItemStack item) {
        return convertNBT(CraftItemStack.asNMSCopy(item).getTag());
    }
    
    @Override
    public NPC getNPC(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        return (handle instanceof NPCHolder) ? ((NPCHolder)handle).getNPC() : null;
    }
    
    @Override
    public EntityPacketTracker getPacketTracker(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).getWorld();
        final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)server.getChunkProvider().playerChunkMap.trackedEntities.get(entity.getEntityId());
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
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null || handle.passengers == null) {
            return Lists.newArrayList();
        }
        return Lists.transform(handle.passengers, (Function)new Function<net.minecraft.server.v1_16_R3.Entity, Entity>() {
            public Entity apply(final net.minecraft.server.v1_16_R3.Entity input) {
                return (Entity)input.getBukkitEntity();
            }
        });
    }
    
    @Override
    public GameProfile getProfile(final Player player) {
        return ((EntityHuman)getHandle((LivingEntity)player)).getProfile();
    }
    
    @Override
    public GameProfile getProfile(final SkullMeta meta) {
        if (NMSImpl.SKULL_PROFILE_FIELD == null) {
            NMSImpl.SKULL_PROFILE_FIELD = NMS.getField(meta.getClass(), "profile", false);
            if (NMSImpl.SKULL_PROFILE_FIELD == null) {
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
            final Sound sound = Sound.valueOf(flag.toUpperCase());
            if (NMSImpl.CRAFTSOUND_GETSOUND != null) {
                final String ret = NMSImpl.CRAFTSOUND_GETSOUND.invoke(sound);
                if (ret == null) {
                    throw new CommandException("citizens.commands.npc.sound.invalid-sound");
                }
                return ret;
            }
            else {
                final SoundEffect effect = CraftSound.getSoundEffect(sound);
                if (effect == null) {
                    throw new CommandException("citizens.commands.npc.sound.invalid-sound");
                }
                final MinecraftKey key = NMSImpl.SOUNDEFFECT_KEY.invoke(effect);
                return key.getKey();
            }
        }
        catch (final Throwable e) {
            throw new CommandException("citizens.commands.npc.sound.invalid-sound");
        }
    }
    
    @Override
    public Entity getSource(final BlockCommandSender sender) {
        final net.minecraft.server.v1_16_R3.Entity source = ((CraftBlockCommandSender)sender).getWrapper().getEntity();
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
        return getHandle(entity).G;
    }
    
    @Override
    public MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Iterable<Vector> dest, final NavigatorParameters params) {
        final List<PathPoint> list = Lists.newArrayList(Iterables.transform((Iterable)dest, (Function)new Function<Vector, PathPoint>() {
            public PathPoint apply(final Vector input) {
                return new PathPoint(input.getBlockX(), input.getBlockY(), input.getBlockZ());
            }
        }));
        final PathPoint last = (list.size() > 0) ? list.get(list.size() - 1) : null;
        final PathEntity path = new PathEntity((List)list, (last != null) ? new BlockPosition(last.a, last.b, last.c) : null, true);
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
        final net.minecraft.server.v1_16_R3.Entity raw = getHandle(entity);
        raw.setOnGround(true);
        final NavigationAbstract navigation = getNavigation(entity);
        final float oldWater = (raw instanceof EntityPlayer) ? ((MobAI)raw).getPathfindingMalus(PathType.WATER) : ((EntityInsentient)raw).a(PathType.WATER);
        if (params.avoidWater() && oldWater >= 0.0f) {
            if (raw instanceof MobAI) {
                ((MobAI)raw).setPathfindingMalus(PathType.WATER, oldWater + 1.0f);
            }
            else {
                ((EntityInsentient)raw).a(PathType.WATER, oldWater + 1.0f);
            }
        }
        navigation.q().b(params.hasExaminer(DoorExaminer.class));
        return new MCNavigationStrategy.MCNavigator() {
            float lastSpeed;
            CancelReason reason;
            
            private List<Block> getBlocks(final Entity entity, final NavigationAbstract navigation) {
                final List<Block> blocks = Lists.newArrayList();
                for (int i = 0; i < navigation.k().e(); ++i) {
                    final PathPoint pp = navigation.k().a(i);
                    blocks.add(entity.getWorld().getBlockAt(pp.a, pp.b, pp.c));
                }
                return blocks;
            }
            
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
                if (params.debug() && navigation.k() != null) {
                    final List<Block> blocks = this.getBlocks(entity, navigation);
                    Util.sendBlockChanges(blocks, null);
                }
                if (oldWater >= 0.0f) {
                    if (raw instanceof MobAI) {
                        ((MobAI)raw).setPathfindingMalus(PathType.WATER, oldWater);
                    }
                    else {
                        ((EntityInsentient)raw).a(PathType.WATER, oldWater);
                    }
                }
                NMSImpl.stopNavigation(navigation);
            }
            
            @Override
            public boolean update() {
                if (params.speed() != this.lastSpeed) {
                    final net.minecraft.server.v1_16_R3.Entity handle = NMSImpl.getHandle(entity);
                    EntitySize size = null;
                    try {
                        size = NMSImpl.SIZE_FIELD_GETTER.invoke(handle);
                        if (handle instanceof EntityHorse) {
                            NMSImpl.SIZE_FIELD_SETTER.invoke(handle, new EntitySize(Math.min(0.99f, size.width), size.height, false));
                        }
                    }
                    catch (final Throwable e) {
                        e.printStackTrace();
                    }
                    if (!(boolean)function.apply((Object)navigation)) {
                        this.reason = CancelReason.STUCK;
                    }
                    try {
                        NMSImpl.SIZE_FIELD_SETTER.invoke(handle, size);
                    }
                    catch (final Throwable e) {
                        e.printStackTrace();
                    }
                    this.lastSpeed = params.speed();
                }
                if (params.debug() && !NMSImpl.isNavigationFinished(navigation)) {
                    Util.sendBlockChanges(this.getBlocks(entity, navigation), Material.DANDELION);
                }
                navigation.a((double)params.speed());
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
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return null;
        }
        final net.minecraft.server.v1_16_R3.Entity e = handle.getVehicle();
        return (Entity)((e == handle || e == null) ? null : e.getBukkitEntity());
    }
    
    @Override
    public float getVerticalMovement(final Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        final EntityLiving handle = getHandle((LivingEntity)entity);
        return handle.aR;
    }
    
    @Override
    public double getWidth(final Entity entity) {
        return entity.getWidth();
    }
    
    @Override
    public float getYaw(final Entity entity) {
        return getHandle(entity).yaw;
    }
    
    @Override
    public boolean isOnGround(final Entity entity) {
        return getHandle(entity).isOnGround();
    }
    
    @Override
    public boolean isSolid(final Block in) {
        final IBlockData data = ((CraftBlock)in).getNMS();
        return data.o((IBlockAccess)((CraftWorld)in.getWorld()).getHandle(), new BlockPosition(in.getX(), in.getY(), in.getZ()));
    }
    
    @Override
    public boolean isValid(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        return handle.valid && handle.isAlive();
    }
    
    @Override
    public void load(final CommandManager manager) {
        this.registerTraitWithCommand(manager, EnderDragonTrait.class);
        this.registerTraitWithCommand(manager, BeeTrait.class);
        this.registerTraitWithCommand(manager, BossBarTrait.class);
        this.registerTraitWithCommand(manager, CatTrait.class);
        this.registerTraitWithCommand(manager, FoxTrait.class);
        this.registerTraitWithCommand(manager, LlamaTrait.class);
        this.registerTraitWithCommand(manager, MushroomCowTrait.class);
        this.registerTraitWithCommand(manager, ParrotTrait.class);
        this.registerTraitWithCommand(manager, PandaTrait.class);
        this.registerTraitWithCommand(manager, PiglinTrait.class);
        this.registerTraitWithCommand(manager, PhantomTrait.class);
        this.registerTraitWithCommand(manager, PolarBearTrait.class);
        this.registerTraitWithCommand(manager, PufferFishTrait.class);
        this.registerTraitWithCommand(manager, SpellcasterTrait.class);
        this.registerTraitWithCommand(manager, ShulkerTrait.class);
        this.registerTraitWithCommand(manager, SnowmanTrait.class);
        this.registerTraitWithCommand(manager, TropicalFishTrait.class);
        this.registerTraitWithCommand(manager, VillagerTrait.class);
    }
    
    private void loadEntityTypes() {
        EntityControllers.setEntityControllerForType(EntityType.AREA_EFFECT_CLOUD, AreaEffectCloudController.class);
        EntityControllers.setEntityControllerForType(EntityType.ARROW, TippedArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.ARMOR_STAND, ArmorStandController.class);
        EntityControllers.setEntityControllerForType(EntityType.BAT, BatController.class);
        EntityControllers.setEntityControllerForType(EntityType.BEE, BeeController.class);
        EntityControllers.setEntityControllerForType(EntityType.BLAZE, BlazeController.class);
        EntityControllers.setEntityControllerForType(EntityType.BOAT, BoatController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAT, CatController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAVE_SPIDER, CaveSpiderController.class);
        EntityControllers.setEntityControllerForType(EntityType.CHICKEN, ChickenController.class);
        EntityControllers.setEntityControllerForType(EntityType.COD, CodController.class);
        EntityControllers.setEntityControllerForType(EntityType.COW, CowController.class);
        EntityControllers.setEntityControllerForType(EntityType.CREEPER, CreeperController.class);
        EntityControllers.setEntityControllerForType(EntityType.DOLPHIN, DolphinController.class);
        EntityControllers.setEntityControllerForType(EntityType.DRAGON_FIREBALL, DragonFireballController.class);
        EntityControllers.setEntityControllerForType(EntityType.DROPPED_ITEM, ItemController.class);
        EntityControllers.setEntityControllerForType(EntityType.DROWNED, DrownedController.class);
        EntityControllers.setEntityControllerForType(EntityType.EGG, EggController.class);
        EntityControllers.setEntityControllerForType(EntityType.ELDER_GUARDIAN, GuardianElderController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_CRYSTAL, EnderCrystalController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_DRAGON, EnderDragonController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_PEARL, EnderPearlController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDER_SIGNAL, EnderSignalController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDERMAN, EndermanController.class);
        EntityControllers.setEntityControllerForType(EntityType.ENDERMITE, EndermiteController.class);
        EntityControllers.setEntityControllerForType(EntityType.EVOKER, EvokerController.class);
        EntityControllers.setEntityControllerForType(EntityType.EVOKER_FANGS, EvokerFangsController.class);
        EntityControllers.setEntityControllerForType(EntityType.FALLING_BLOCK, FallingBlockController.class);
        EntityControllers.setEntityControllerForType(EntityType.FIREWORK, FireworkController.class);
        EntityControllers.setEntityControllerForType(EntityType.FIREBALL, LargeFireballController.class);
        EntityControllers.setEntityControllerForType(EntityType.FISHING_HOOK, FishingHookController.class);
        EntityControllers.setEntityControllerForType(EntityType.FOX, FoxController.class);
        EntityControllers.setEntityControllerForType(EntityType.GHAST, GhastController.class);
        EntityControllers.setEntityControllerForType(EntityType.GIANT, GiantController.class);
        EntityControllers.setEntityControllerForType(EntityType.GUARDIAN, GuardianController.class);
        EntityControllers.setEntityControllerForType(EntityType.HORSE, HorseController.class);
        EntityControllers.setEntityControllerForType(EntityType.DONKEY, HorseDonkeyController.class);
        EntityControllers.setEntityControllerForType(EntityType.MULE, HorseMuleController.class);
        EntityControllers.setEntityControllerForType(EntityType.SKELETON_HORSE, HorseSkeletonController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE_HORSE, HorseZombieController.class);
        EntityControllers.setEntityControllerForType(EntityType.HUSK, ZombieHuskController.class);
        EntityControllers.setEntityControllerForType(EntityType.IRON_GOLEM, IronGolemController.class);
        EntityControllers.setEntityControllerForType(EntityType.ILLUSIONER, IllusionerController.class);
        EntityControllers.setEntityControllerForType(EntityType.ITEM_FRAME, ItemFrameController.class);
        EntityControllers.setEntityControllerForType(EntityType.LEASH_HITCH, LeashController.class);
        EntityControllers.setEntityControllerForType(EntityType.LLAMA, LlamaController.class);
        EntityControllers.setEntityControllerForType(EntityType.TRADER_LLAMA, TraderLlamaController.class);
        EntityControllers.setEntityControllerForType(EntityType.WANDERING_TRADER, WanderingTraderController.class);
        EntityControllers.setEntityControllerForType(EntityType.LLAMA_SPIT, LlamaSpitController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPLASH_POTION, ThrownPotionController.class);
        EntityControllers.setEntityControllerForType(EntityType.MAGMA_CUBE, MagmaCubeController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART, MinecartRideableController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_CHEST, MinecartChestController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_COMMAND, MinecartCommandController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_FURNACE, MinecartFurnaceController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_HOPPER, MinecartHopperController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_TNT, MinecartTNTController.class);
        EntityControllers.setEntityControllerForType(EntityType.MUSHROOM_COW, MushroomCowController.class);
        EntityControllers.setEntityControllerForType(EntityType.OCELOT, OcelotController.class);
        EntityControllers.setEntityControllerForType(EntityType.PANDA, PandaController.class);
        EntityControllers.setEntityControllerForType(EntityType.PAINTING, PaintingController.class);
        EntityControllers.setEntityControllerForType(EntityType.PARROT, ParrotController.class);
        EntityControllers.setEntityControllerForType(EntityType.PHANTOM, PhantomController.class);
        EntityControllers.setEntityControllerForType(EntityType.PILLAGER, PillagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.PIG, PigController.class);
        EntityControllers.setEntityControllerForType(EntityType.PIGLIN, PiglinController.class);
        EntityControllers.setEntityControllerForType(EntityType.PIGLIN_BRUTE, PiglinBruteController.class);
        EntityControllers.setEntityControllerForType(EntityType.HOGLIN, HoglinController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIFIED_PIGLIN, PigZombieController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOGLIN, ZoglinController.class);
        EntityControllers.setEntityControllerForType(EntityType.POLAR_BEAR, PolarBearController.class);
        EntityControllers.setEntityControllerForType(EntityType.PLAYER, HumanController.class);
        EntityControllers.setEntityControllerForType(EntityType.PUFFERFISH, PufferFishController.class);
        EntityControllers.setEntityControllerForType(EntityType.RABBIT, RabbitController.class);
        EntityControllers.setEntityControllerForType(EntityType.RAVAGER, RavagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.SALMON, SalmonController.class);
        EntityControllers.setEntityControllerForType(EntityType.SHEEP, SheepController.class);
        EntityControllers.setEntityControllerForType(EntityType.SHULKER, ShulkerController.class);
        EntityControllers.setEntityControllerForType(EntityType.SHULKER_BULLET, ShulkerBulletController.class);
        EntityControllers.setEntityControllerForType(EntityType.SILVERFISH, SilverfishController.class);
        EntityControllers.setEntityControllerForType(EntityType.SKELETON, SkeletonController.class);
        EntityControllers.setEntityControllerForType(EntityType.STRAY, SkeletonStrayController.class);
        EntityControllers.setEntityControllerForType(EntityType.STRIDER, StriderController.class);
        EntityControllers.setEntityControllerForType(EntityType.SLIME, SlimeController.class);
        EntityControllers.setEntityControllerForType(EntityType.SMALL_FIREBALL, SmallFireballController.class);
        EntityControllers.setEntityControllerForType(EntityType.SNOWBALL, SnowballController.class);
        EntityControllers.setEntityControllerForType(EntityType.SNOWMAN, SnowmanController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPECTRAL_ARROW, SpectralArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPIDER, SpiderController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPLASH_POTION, ThrownPotionController.class);
        EntityControllers.setEntityControllerForType(EntityType.SQUID, SquidController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPECTRAL_ARROW, TippedArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.THROWN_EXP_BOTTLE, ThrownExpBottleController.class);
        EntityControllers.setEntityControllerForType(EntityType.TRIDENT, ThrownTridentController.class);
        EntityControllers.setEntityControllerForType(EntityType.TROPICAL_FISH, TropicalFishController.class);
        EntityControllers.setEntityControllerForType(EntityType.TURTLE, TurtleController.class);
        EntityControllers.setEntityControllerForType(EntityType.PRIMED_TNT, TNTPrimedController.class);
        EntityControllers.setEntityControllerForType(EntityType.VEX, VexController.class);
        EntityControllers.setEntityControllerForType(EntityType.VILLAGER, VillagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.VINDICATOR, VindicatorController.class);
        EntityControllers.setEntityControllerForType(EntityType.WOLF, WolfController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITCH, WitchController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER, WitherController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER_SKULL, WitherSkullController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER_SKELETON, SkeletonWitherController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE, ZombieController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE_VILLAGER, ZombieVillagerController.class);
    }
    
    @Override
    public void look(final Entity entity, float yaw, final float pitch) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        yaw = Util.clamp(yaw);
        this.setHeadYaw(entity, handle.yaw = yaw);
        handle.pitch = pitch;
    }
    
    @Override
    public void look(final Entity entity, final Location to, final boolean headOnly, final boolean immediate) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (immediate || headOnly || NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof MobAI))) {
            final Location fromLocation = entity.getLocation(NMSImpl.FROM_LOCATION);
            final double xDiff = to.getX() - fromLocation.getX();
            final double yDiff = to.getY() - fromLocation.getY();
            final double zDiff = to.getZ() - fromLocation.getZ();
            final double distanceXZ = Math.sqrt(xDiff * xDiff + zDiff * zDiff);
            final double distanceY = Math.sqrt(distanceXZ * distanceXZ + yDiff * yDiff);
            double yaw = Math.toDegrees(Math.acos(xDiff / distanceXZ));
            final double pitch = Math.toDegrees(Math.acos(yDiff / distanceY)) - ((handle.getBukkitEntity().getType() == EntityType.PHANTOM) ? 45 : 90);
            if (zDiff < 0.0) {
                yaw += Math.abs(180.0 - yaw) * 2.0;
            }
            if (handle.getBukkitEntity().getType() == EntityType.ENDER_DRAGON) {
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
            ((EntityInsentient)handle).getControllerLook().a(to.getX(), to.getY(), to.getZ(), (float)((EntityInsentient)handle).ep(), (float)((EntityInsentient)handle).O());
            while (((EntityLiving)handle).aC >= 180.0f) {
                final EntityLiving entityLiving = (EntityLiving)handle;
                entityLiving.aC -= 360.0f;
            }
            while (((EntityLiving)handle).aC < -180.0f) {
                final EntityLiving entityLiving2 = (EntityLiving)handle;
                entityLiving2.aC += 360.0f;
            }
        }
        else if (handle instanceof NPCHolder) {
            ((NPCHolder)handle).getNPC().getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToFace(to);
        }
    }
    
    @Override
    public void look(final Entity from, final Entity to) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(from);
        final net.minecraft.server.v1_16_R3.Entity target = getHandle(to);
        if (NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof MobAI))) {
            if (to instanceof LivingEntity) {
                this.look(from, ((LivingEntity)to).getEyeLocation(), false, true);
            }
            else {
                this.look(from, to.getLocation(), false, true);
            }
        }
        else if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).getControllerLook().a(target, (float)((EntityInsentient)handle).ep(), (float)((EntityInsentient)handle).O());
            while (((EntityLiving)handle).aC >= 180.0f) {
                final EntityLiving entityLiving = (EntityLiving)handle;
                entityLiving.aC -= 360.0f;
            }
            while (((EntityLiving)handle).aC < -180.0f) {
                final EntityLiving entityLiving2 = (EntityLiving)handle;
                entityLiving2.aC += 360.0f;
            }
        }
        else if (handle instanceof NPCHolder) {
            ((NPCHolder)handle).getNPC().getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToFace(to);
        }
    }
    
    @Override
    public void mount(final Entity entity, final Entity passenger) {
        if (getHandle(passenger) == null) {
            return;
        }
        getHandle(passenger).startRiding(getHandle(entity));
    }
    
    @Override
    public InventoryView openAnvilInventory(final Player player, final Inventory anvil, final String title) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        final ContainerAnvil container = new ContainerAnvil(handle.nextContainerCounter(), handle.inventory, ContainerAccess.at(handle.world, new BlockPosition(0, 0, 0))) {
            private CraftInventoryView bukkitEntity;
            
            protected void a(final EntityHuman entityhuman, final World world, final IInventory iinventory) {
            }
            
            public void e() {
                super.e();
                this.levelCost.set(0);
                this.getBukkitView().getTopInventory().setItem(2, (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(this.slots.get(2).getItem()));
            }
            
            public CraftInventoryView getBukkitView() {
                if (this.bukkitEntity != null) {
                    return this.bukkitEntity;
                }
                return this.bukkitEntity = new CraftInventoryView((HumanEntity)this.player.getBukkitEntity(), (Inventory)new CitizensInventoryAnvil(this.containerAccess.getLocation(), this.repairInventory, (IInventory)this.resultInventory, this, anvil), (Container)this);
            }
        };
        container.getBukkitView().setItem(0, anvil.getItem(0));
        container.getBukkitView().setItem(1, anvil.getItem(1));
        container.checkReachable = false;
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(container.windowId, container.getType(), (IChatBaseComponent)new ChatMessage(title)));
        handle.activeContainer = (Container)container;
        handle.syncInventory();
        return (InventoryView)container.getBukkitView();
    }
    
    @Override
    public void openHorseScreen(final Tameable horse, final Player equipper) {
        final EntityLiving handle = getHandle(horse);
        final EntityHuman equipperHandle = (EntityHuman)getHandle((LivingEntity)equipper);
        if (handle == null || equipperHandle == null) {
            return;
        }
        final boolean wasTamed = horse.isTamed();
        horse.setTamed(true);
        ((EntityHorseAbstract)handle).f(equipperHandle);
        horse.setTamed(wasTamed);
    }
    
    @Override
    public void playAnimation(final PlayerAnimation animation, final Player player, final int radius) {
        PlayerAnimationImpl.play(animation, player, radius);
    }
    
    @Override
    public Runnable playerTicker(final Player entity) {
        final EntityPlayer obj = (EntityPlayer)getHandle((LivingEntity)entity);
        Objects.requireNonNull(obj);
        return obj::playerTick;
    }
    
    @Override
    public void registerEntityClass(final Class<?> clazz) {
        if (NMSImpl.ENTITY_REGISTRY == null) {
            return;
        }
        Class<?> search = clazz;
        while ((search = search.getSuperclass()) != null && net.minecraft.server.v1_16_R3.Entity.class.isAssignableFrom(search)) {
            final EntityTypes<?> type = (EntityTypes<?>)NMSImpl.ENTITY_REGISTRY.findType(search);
            final MinecraftKey key = NMSImpl.ENTITY_REGISTRY.getKey(type);
            if (key != null) {
                if (type == null) {
                    continue;
                }
                NMSImpl.CITIZENS_ENTITY_TYPES.put(clazz, type);
                final int code = NMSImpl.ENTITY_REGISTRY.a(type);
                NMSImpl.ENTITY_REGISTRY.put(code, key, type);
                return;
            }
        }
        throw new IllegalArgumentException("unable to find valid entity superclass for class " + clazz.toString());
    }
    
    private void registerTraitWithCommand(final CommandManager manager, final Class<? extends Trait> clazz) {
        CitizensAPI.getTraitFactory().registerTrait(TraitInfo.create(clazz));
        manager.register(clazz);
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
        final net.minecraft.server.v1_16_R3.Entity nmsEntity = ((CraftEntity)entity).getHandle();
        ((WorldServer)nmsEntity.world).removeEntity(nmsEntity);
    }
    
    @Override
    public void removeHookIfNecessary(final NPCRegistry npcRegistry, final FishHook entity) {
        if (NMSImpl.FISHING_HOOK_HOOKED == null) {
            return;
        }
        final EntityFishingHook hook = (EntityFishingHook)getHandle((Entity)entity);
        net.minecraft.server.v1_16_R3.Entity hooked = null;
        try {
            hooked = NMSImpl.FISHING_HOOK_HOOKED.invoke(hook);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        if (hooked == null) {
            return;
        }
        final NPC npc = npcRegistry.getNPC((Entity)hooked.getBukkitEntity());
        if (npc == null) {
            return;
        }
        if (npc.isProtected()) {
            try {
                NMSImpl.FISHING_HOOK_HOOKED_SETTER.invoke(hook, (Void)null);
            }
            catch (final Throwable e2) {
                e2.printStackTrace();
            }
            hook.die();
        }
    }
    
    @Override
    public void replaceTrackerEntry(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).getWorld();
        final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)server.getChunkProvider().playerChunkMap.trackedEntities.get(entity.getEntityId());
        if (entry == null) {
            return;
        }
        final PlayerlistTracker replace = new PlayerlistTracker(server.getChunkProvider().playerChunkMap, entry);
        server.getChunkProvider().playerChunkMap.trackedEntities.put(entity.getEntityId(), (Object)replace);
        if (getHandle(entity) instanceof EntityHumanNPC) {
            ((EntityHumanNPC)getHandle(entity)).setTracked(replace);
        }
    }
    
    @Override
    public void sendPositionUpdate(final Entity from, final boolean position, Float bodyYaw, Float pitch, final Float headYaw) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(from);
        if (bodyYaw == null) {
            bodyYaw = handle.yaw;
        }
        if (pitch == null) {
            pitch = handle.pitch;
        }
        final List<Packet<?>> toSend = Lists.newArrayList();
        if (position) {
            final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)((WorldServer)handle.world).getChunkProvider().playerChunkMap.trackedEntities.get(handle.getId());
            EntityTrackerEntry ete = null;
            try {
                ete = NMSImpl.ENTITY_TRACKER_ENTRY_GETTER.invoke(entry);
            }
            catch (final Throwable e) {
                e.printStackTrace();
                return;
            }
            final Vec3D pos = handle.getPositionVector().d(ete.b());
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(handle.getId(), (short)pos.x, (short)pos.y, (short)pos.z, (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.isOnGround()));
        }
        else {
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutEntityLook(handle.getId(), (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.isOnGround()));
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
            NMSImpl.TEAM_FIELD = NMS.getGetter(team.getClass(), "team");
        }
        try {
            final ScoreboardTeam nmsTeam = NMSImpl.TEAM_FIELD.invoke(team);
            sendPacket(recipient, (Packet<?>)new PacketPlayOutScoreboardTeam(nmsTeam, mode));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void setAggressive(final Entity entity, final boolean aggro) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (!(handle instanceof EntityInsentient)) {
            return;
        }
        ((EntityInsentient)handle).setAggressive(aggro);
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
        getHandle(entity).setCustomName((IChatBaseComponent)component);
    }
    
    @Override
    public void setDestination(final Entity entity, final double x, final double y, final double z, final float speed) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).getControllerMove().a(x, y, z, (double)speed);
        }
        else if (handle instanceof MobAI) {
            ((MobAI)handle).getMoveControl().a(x, y, z, (double)speed);
        }
    }
    
    @Override
    public void setDimensions(final Entity entity, final EntityDim desired) {
        setSize(getHandle(entity), new EntitySize(desired.width, desired.height, true));
    }
    
    @Override
    public void setEndermanAngry(final Enderman enderman, final boolean angry) {
        if (NMSImpl.ENDERMAN_ANGRY == null) {
            return;
        }
        getHandle((LivingEntity)enderman).getDataWatcher().set((DataWatcherObject)NMSImpl.ENDERMAN_ANGRY, (Object)angry);
    }
    
    @Override
    public void setHeadYaw(final Entity entity, float yaw) {
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final EntityLiving handle = (EntityLiving)getHandle(entity);
        yaw = Util.clamp(yaw);
        handle.aB = yaw;
        if (!(handle instanceof EntityHuman)) {
            handle.aA = yaw;
        }
        handle.setHeadRotation(yaw);
    }
    
    @Override
    public void setKnockbackResistance(final LivingEntity entity, final double d) {
        final EntityLiving handle = getHandle(entity);
        handle.getAttributeInstance(GenericAttributes.KNOCKBACK_RESISTANCE).setValue(d);
    }
    
    @Override
    public void setLocationDirectly(final Entity entity, final Location location) {
        getHandle(entity).setPositionRotation(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    @Override
    public void setLyingDown(final Entity cat, final boolean lying) {
        ((EntityCat)getHandle(cat)).x(lying);
    }
    
    @Override
    public void setNavigationTarget(final Entity handle, final Entity target, final float speed) {
        getNavigation(handle).a(getHandle(target), (double)speed);
    }
    
    @Override
    public void setNoGravity(final Entity entity, final boolean enabled) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        handle.setNoGravity(enabled);
        if (!(handle instanceof EntityInsentient) || !(entity instanceof NPCHolder)) {
            return;
        }
        final EntityInsentient mob = (EntityInsentient)handle;
        final NPC npc = ((NPCHolder)entity).getNPC();
        if (!(mob.getControllerMove() instanceof ControllerMoveFlying) || npc.data().has("flying-nogravity-float")) {
            return;
        }
        try {
            if (enabled) {
                final boolean old = NMSImpl.FLYING_MOVECONTROL_FLOAT_GETTER.invoke(mob.getControllerMove());
                NMSImpl.FLYING_MOVECONTROL_FLOAT_SETTER.invoke(mob.getControllerMove(), true);
                npc.data().set("flying-nogravity-float", old);
            }
            else if (npc.data().has("flying-nogravity-float")) {
                NMSImpl.FLYING_MOVECONTROL_FLOAT_SETTER.invoke(mob.getControllerMove(), npc.data().get("flying-nogravity-float"));
                npc.data().remove("flying-nogravity-float");
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    @Override
    public void setPandaSitting(final Entity entity, final boolean sitting) {
        ((EntityPanda)getHandle(entity)).t(sitting);
    }
    
    @Override
    public void setPeekShulker(final Entity shulker, final int peek) {
        ((EntityShulker)getHandle(shulker)).a(peek);
    }
    
    @Override
    public void setPiglinDancing(final Entity entity, final boolean dancing) {
        if (!(getHandle(entity) instanceof Piglin)) {
            return;
        }
        ((EntityPiglin)getHandle(entity)).u(dancing);
    }
    
    @Override
    public void setPitch(final Entity entity, final float pitch) {
        getHandle(entity).pitch = pitch;
    }
    
    @Override
    public void setPolarBearRearing(final Entity entity, final boolean rearing) {
        ((EntityPolarBear)getHandle(entity)).t(rearing);
    }
    
    @Override
    public void setProfile(final SkullMeta meta, final GameProfile profile) {
        if (NMSImpl.SET_PROFILE_METHOD == null) {
            NMSImpl.SET_PROFILE_METHOD = NMS.getMethodHandle(meta.getClass(), "setProfile", true, GameProfile.class);
            if (NMSImpl.SET_PROFILE_METHOD == null) {
                return;
            }
        }
        try {
            NMSImpl.SET_PROFILE_METHOD.invoke(meta, profile);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    @Override
    public void setShouldJump(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (handle instanceof EntityInsentient) {
            final ControllerJump controller = ((EntityInsentient)handle).getControllerJump();
            controller.jump();
        }
        else if (handle instanceof MobAI) {
            ((MobAI)handle).getJumpControl().jump();
        }
    }
    
    @Override
    public void setSitting(final Ocelot ocelot, final boolean sitting) {
        this.setSneaking((Entity)ocelot, sitting);
    }
    
    @Override
    public void setSitting(final Tameable tameable, final boolean sitting) {
        ((EntityTameableAnimal)getHandle(tameable)).setSitting(sitting);
    }
    
    @Override
    public void setSneaking(final Entity entity, final boolean sneaking) {
        if (entity instanceof Player) {
            ((Player)entity).setSneaking(sneaking);
        }
        final EntityPose pose = sneaking ? EntityPose.CROUCHING : EntityPose.STANDING;
        getHandle(entity).setPose(pose);
    }
    
    @Override
    public void setStepHeight(final Entity entity, final float height) {
        getHandle(entity).G = height;
    }
    
    @Override
    public void setVerticalMovement(final Entity bukkitEntity, final double d) {
        if (!bukkitEntity.getType().isAlive()) {
            return;
        }
        final EntityLiving handle = getHandle((LivingEntity)bukkitEntity);
        handle.aR = (float)d;
    }
    
    @Override
    public void setWitherCharged(final Wither wither, final boolean charged) {
        final EntityWither handle = ((CraftWither)wither).getHandle();
        handle.setInvul(charged ? 20 : 0);
    }
    
    @Override
    public boolean shouldJump(final Entity entity) {
        if (NMSImpl.JUMP_FIELD == null || !(entity instanceof LivingEntity)) {
            return false;
        }
        try {
            return NMSImpl.JUMP_FIELD.invoke(getHandle(entity));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public void shutdown() {
        if (NMSImpl.ENTITY_REGISTRY == null) {
            return;
        }
        final MethodHandle field = NMS.getFinalSetter(IRegistry.class, "ENTITY_TYPE");
        try {
            field.invoke((Void)null, (RegistryBlocks)NMSImpl.ENTITY_REGISTRY.get());
        }
        catch (final Throwable t) {}
    }
    
    @Override
    public void sleep(final Player player, final boolean sleep) {
        try {
            NMSImpl.ENTITY_SETPOSE_METHOD.invoke(getHandle((LivingEntity)player), (Object)(sleep ? EntityPose.SLEEPING : EntityPose.STANDING));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void trySwim(final Entity entity) {
        this.trySwim(entity, 0.04f);
    }
    
    @Override
    public void trySwim(final Entity entity, final float power) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (NMSImpl.RANDOM.nextFloat() <= 0.85f && handle.isInWater()) {
            handle.setMot(handle.getMot().getX(), handle.getMot().getY() + power, handle.getMot().getZ());
        }
    }
    
    @Override
    public void updateInventoryTitle(final Player player, final InventoryView view, final String newTitle) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        Containers<?> menuType = null;
        switch (view.getTopInventory().getType()) {
            case ANVIL: {
                menuType = (Containers<?>)Containers.ANVIL;
                break;
            }
            case BARREL: {
                menuType = (Containers<?>)Containers.GENERIC_9X3;
                break;
            }
            case BEACON: {
                menuType = (Containers<?>)Containers.BEACON;
                break;
            }
            case BLAST_FURNACE: {
                menuType = (Containers<?>)Containers.BLAST_FURNACE;
                break;
            }
            case BREWING: {
                menuType = (Containers<?>)Containers.BREWING_STAND;
                break;
            }
            case CARTOGRAPHY: {
                menuType = (Containers<?>)Containers.CARTOGRAPHY_TABLE;
                break;
            }
            case CHEST: {
                final int sz = view.getTopInventory().getSize();
                if (sz > 45) {
                    menuType = (Containers<?>)Containers.GENERIC_9X6;
                    break;
                }
                if (sz > 36) {
                    menuType = (Containers<?>)Containers.GENERIC_9X5;
                    break;
                }
                if (sz > 27) {
                    menuType = (Containers<?>)Containers.GENERIC_9X4;
                    break;
                }
                if (sz > 18) {
                    menuType = (Containers<?>)Containers.GENERIC_9X3;
                    break;
                }
                if (sz > 9) {
                    menuType = (Containers<?>)Containers.GENERIC_9X2;
                    break;
                }
                menuType = (Containers<?>)Containers.GENERIC_9X1;
                break;
            }
            case PLAYER:
            case CRAFTING:
            case CREATIVE: {
                return;
            }
            case DISPENSER:
            case DROPPER: {
                menuType = (Containers<?>)Containers.GENERIC_3X3;
                break;
            }
            case ENCHANTING: {
                menuType = (Containers<?>)Containers.ENCHANTMENT;
                break;
            }
            case ENDER_CHEST: {
                menuType = (Containers<?>)Containers.GENERIC_9X3;
                break;
            }
            case FURNACE: {
                menuType = (Containers<?>)Containers.FURNACE;
                break;
            }
            case GRINDSTONE: {
                menuType = (Containers<?>)Containers.GRINDSTONE;
                break;
            }
            case HOPPER: {
                menuType = (Containers<?>)Containers.HOPPER;
                break;
            }
            case LECTERN: {
                menuType = (Containers<?>)Containers.LECTERN;
                break;
            }
            case LOOM: {
                menuType = (Containers<?>)Containers.LOOM;
                break;
            }
            case MERCHANT: {
                menuType = (Containers<?>)Containers.MERCHANT;
                break;
            }
            case SHULKER_BOX: {
                menuType = (Containers<?>)Containers.SHULKER_BOX;
                break;
            }
            case SMITHING: {
                menuType = (Containers<?>)Containers.SMITHING;
                break;
            }
            case SMOKER: {
                menuType = (Containers<?>)Containers.SMOKER;
                break;
            }
            case STONECUTTER: {
                menuType = (Containers<?>)Containers.STONECUTTER;
                break;
            }
            case WORKBENCH: {
                menuType = (Containers<?>)Containers.CRAFTING;
                break;
            }
        }
        final Container active = handle.activeContainer;
        handle.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(active.windowId, (Containers)menuType, (IChatBaseComponent)new ChatComponentText(newTitle)));
        player.updateInventory();
    }
    
    @Override
    public void updateNavigationWorld(final Entity entity, final org.bukkit.World world) {
        if (NMSImpl.NAVIGATION_WORLD_FIELD == null) {
            return;
        }
        final net.minecraft.server.v1_16_R3.Entity en = getHandle(entity);
        if (en == null || !(en instanceof EntityInsentient)) {
            return;
        }
        final EntityInsentient handle = (EntityInsentient)en;
        final WorldServer worldHandle = ((CraftWorld)world).getHandle();
        try {
            NMSImpl.NAVIGATION_WORLD_FIELD.invoke(handle.getNavigation(), worldHandle);
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.nms-errors.updating-navigation-world", e.getMessage());
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
    }
    
    @Override
    public void updatePathfindingRange(final NPC npc, final float pathfindingRange) {
        if (!npc.isSpawned() || !npc.getEntity().getType().isAlive()) {
            return;
        }
        final EntityLiving en = getHandle((LivingEntity)npc.getEntity());
        if (en instanceof MobAI) {
            ((MobAI)en).updatePathfindingRange(pathfindingRange);
            return;
        }
        if (NMSImpl.NAVIGATION_S == null) {
            return;
        }
        final NavigationAbstract navigation = ((EntityInsentient)en).getNavigation();
        final AttributeModifiable inst = en.getAttributeInstance(GenericAttributes.FOLLOW_RANGE);
        inst.setValue((double)pathfindingRange);
        final int mc = MathHelper.floor(en.b(GenericAttributes.FOLLOW_RANGE) * 16.0);
        try {
            NMSImpl.NAVIGATION_S.invoke(navigation, NMSImpl.NAVIGATION_A.invoke(navigation, mc));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void checkAndUpdateHeight(final EntityLiving living, final DataWatcherObject<?> datawatcherobject, final Consumer<DataWatcherObject<?>> cb) {
        EntitySize size;
        try {
            size = NMSImpl.SIZE_FIELD_GETTER.invoke(living);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return;
        }
        final float oldw = size.width;
        final float oldl = size.height;
        cb.accept(datawatcherobject);
        if (oldw != size.width || size.height != oldl) {
            living.setPosition(living.locX() - 0.01, living.locY(), living.locZ() - 0.01);
            living.setPosition(living.locX() + 0.01, living.locY(), living.locZ() + 0.01);
        }
    }
    
    public static void clearGoals(final NPC npc, final PathfinderGoalSelector... goalSelectors) {
        if (NMSImpl.GOAL_SET_FIELD == null || goalSelectors == null) {
            return;
        }
        int i = 0;
        for (final PathfinderGoalSelector selector : goalSelectors) {
            try {
                final Collection<?> list = NMSImpl.GOAL_SET_FIELD.invoke(selector);
                if (!list.isEmpty()) {
                    npc.data().set("selector" + i, Lists.newArrayList((Iterable)list));
                }
                list.clear();
            }
            catch (final Exception e) {
                Messaging.logTr("citizens.nms-errors.clearing-goals", e.getLocalizedMessage());
            }
            catch (final Throwable e2) {
                Messaging.logTr("citizens.nms-errors.clearing-goals", e2.getLocalizedMessage());
            }
            ++i;
        }
    }
    
    private static CompoundTag convertNBT(final NBTTagCompound tag) {
        if (tag == null) {
            return new CompoundTag("", Collections.EMPTY_MAP);
        }
        final Map<String, Tag> tags = Maps.newHashMap();
        for (final String key : tag.getKeys()) {
            tags.put(key, convertNBT(key, tag.get(key)));
        }
        return new CompoundTag("", tags);
    }
    
    private static Tag convertNBT(final String key, final NBTBase base) {
        if (base instanceof NBTTagInt) {
            return new IntTag(key, ((NBTTagInt)base).asInt());
        }
        if (base instanceof NBTTagFloat) {
            return new FloatTag(key, ((NBTTagFloat)base).asFloat());
        }
        if (base instanceof NBTTagDouble) {
            return new DoubleTag(key, ((NBTTagDouble)base).asDouble());
        }
        if (base instanceof NBTTagLong) {
            return new LongTag(key, ((NBTTagLong)base).asLong());
        }
        if (base instanceof NBTTagShort) {
            return new ShortTag(key, ((NBTTagShort)base).asShort());
        }
        if (base instanceof NBTTagByte) {
            return new ByteTag(key, ((NBTTagByte)base).asByte());
        }
        if (base instanceof NBTTagByteArray) {
            return new ByteArrayTag(key, ((NBTTagByteArray)base).getBytes());
        }
        if (base instanceof NBTTagIntArray) {
            return new IntArrayTag(key, ((NBTTagIntArray)base).getInts());
        }
        if (base instanceof NBTTagString) {
            return new StringTag(key, base.asString());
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
    
    public static boolean fluidPush(final NPC npc, final net.minecraft.server.v1_16_R3.Entity entity, final Supplier<Boolean> func) {
        if (npc == null) {
            return func.get();
        }
        final Vec3D old = entity.getMot().add(0.0, 0.0, 0.0);
        final boolean res = func.get();
        if (!npc.isPushableByFluids()) {
            entity.setMot(old);
        }
        return res;
    }
    
    public static void flyingMoveLogic(final EntityLiving entity, final Vec3D vec3d) {
        if (entity.doAITick() || entity.cs()) {
            double d0 = 0.08;
            final boolean flag = entity.getMot().y <= 0.0;
            if (flag && entity.hasEffect(MobEffects.SLOW_FALLING)) {
                d0 = 0.01;
                entity.fallDistance = 0.0f;
            }
            final Fluid fluid = entity.world.getFluid(entity.getChunkCoordinates());
            if (entity.isInWater() && !entity.a(fluid.getType())) {
                final double d2 = entity.locY();
                float f = entity.isSprinting() ? 0.9f : 0.8f;
                float f2 = 0.02f;
                float f3 = (float)EnchantmentManager.e(entity);
                if (f3 > 3.0f) {
                    f3 = 3.0f;
                }
                if (!entity.isOnGround()) {
                    f3 *= 0.5f;
                }
                if (f3 > 0.0f) {
                    f += (0.54600006f - f) * f3 / 3.0f;
                    f2 += (entity.dN() - f2) * f3 / 3.0f;
                }
                if (entity.hasEffect(MobEffects.DOLPHINS_GRACE)) {
                    f = 0.96f;
                }
                entity.a(f2, vec3d);
                entity.move(EnumMoveType.SELF, entity.getMot());
                Vec3D vec3d2 = entity.getMot();
                if (entity.positionChanged && entity.isClimbing()) {
                    vec3d2 = new Vec3D(vec3d2.x, 0.2, vec3d2.z);
                }
                entity.setMot(vec3d2.d((double)f, 0.800000011920929, (double)f));
                final Vec3D vec3d3 = entity.a(d0, flag, entity.getMot());
                entity.setMot(vec3d3);
                if (entity.positionChanged && entity.e(vec3d3.x, vec3d3.y + 0.6 - entity.locY() + d2, vec3d3.z)) {
                    entity.setMot(vec3d3.x, 0.30000001192092896, vec3d3.z);
                }
            }
            else if (entity.aQ() && !entity.a(fluid.getType())) {
                final double d2 = entity.locY();
                entity.a(0.02f, vec3d);
                entity.move(EnumMoveType.SELF, entity.getMot());
                if (entity.b((net.minecraft.server.v1_16_R3.Tag)TagsFluid.LAVA) <= entity.cx()) {
                    entity.setMot(entity.getMot().d(0.5, 0.8, 0.5));
                    final Vec3D vec3D = entity.a(d0, flag, entity.getMot());
                    entity.setMot(vec3D);
                }
                else {
                    entity.setMot(entity.getMot().a(0.5));
                }
                if (!entity.isNoGravity()) {
                    entity.setMot(entity.getMot().add(0.0, -d0 / 4.0, 0.0));
                }
                final Vec3D vec3d4 = entity.getMot();
                if (entity.positionChanged && entity.e(vec3d4.x, vec3d4.y + 0.6 - entity.locY() + d2, vec3d4.z)) {
                    entity.setMot(vec3d4.x, 0.3, vec3d4.z);
                }
            }
            else if (entity.isGliding()) {
                Vec3D vec3d5 = entity.getMot();
                if (vec3d5.y > -0.5) {
                    entity.fallDistance = 1.0f;
                }
                final Vec3D vec3d6 = entity.getLookDirection();
                final float f = entity.pitch * 0.017453292f;
                final double d3 = Math.sqrt(vec3d6.x * vec3d6.x + vec3d6.z * vec3d6.z);
                final double d4 = Math.sqrt(net.minecraft.server.v1_16_R3.Entity.c(vec3d5));
                final double d5 = vec3d6.f();
                float f4 = MathHelper.cos(f);
                f4 = (float)(f4 * f4 * Math.min(1.0, d5 / 0.4));
                vec3d5 = entity.getMot().add(0.0, d0 * (-1.0 + f4 * 0.75), 0.0);
                if (vec3d5.y < 0.0 && d3 > 0.0) {
                    final double d6 = vec3d5.y * -0.1 * f4;
                    vec3d5 = vec3d5.add(vec3d6.x * d6 / d3, d6, vec3d6.z * d6 / d3);
                }
                if (f < 0.0f && d3 > 0.0) {
                    final double d6 = d4 * -MathHelper.sin(f) * 0.04;
                    vec3d5 = vec3d5.add(-vec3d6.x * d6 / d3, d6 * 3.2, -vec3d6.z * d6 / d3);
                }
                if (d3 > 0.0) {
                    vec3d5 = vec3d5.add((vec3d6.x / d3 * d4 - vec3d5.x) * 0.1, 0.0, (vec3d6.z / d3 * d4 - vec3d5.z) * 0.1);
                }
                entity.setMot(vec3d5.d(0.9900000095367432, 0.9800000190734863, 0.9900000095367432));
                entity.move(EnumMoveType.SELF, entity.getMot());
                if (entity.positionChanged && !entity.world.isClientSide) {
                    final double d6 = Math.sqrt(net.minecraft.server.v1_16_R3.Entity.c(entity.getMot()));
                    final double d7 = d4 - d6;
                    final float f5 = (float)(d7 * 10.0 - 3.0);
                    if (f5 > 0.0f) {
                        try {
                            entity.playSound(NMSImpl.ENTITY_GET_SOUND_FALL.invoke(entity, (int)f5), 1.0f, 1.0f);
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                        entity.damageEntity(DamageSource.FLY_INTO_WALL, f5);
                    }
                }
                if (entity.isOnGround() && !entity.world.isClientSide && entity.getFlag(7) && !CraftEventFactory.callToggleGlideEvent(entity, false).isCancelled()) {
                    entity.setFlag(7, false);
                }
            }
            else {
                final BlockPosition blockposition = new BlockPosition(entity.locX(), entity.getBoundingBox().minY - 0.5000001, entity.locZ());
                final float f6 = entity.world.getType(blockposition).getBlock().getFrictionFactor();
                final float f = entity.isOnGround() ? (f6 * 0.91f) : 0.91f;
                final Vec3D vec3d7 = entity.a(vec3d, f6);
                double d8 = vec3d7.y;
                if (entity.hasEffect(MobEffects.LEVITATION)) {
                    d8 += (0.05 * (entity.getEffect(MobEffects.LEVITATION).getAmplifier() + 1) - vec3d7.y) * 0.2;
                    entity.fallDistance = 0.0f;
                }
                else if (entity.world.isClientSide && !entity.world.isLoaded(blockposition)) {
                    if (entity.locY() > 0.0) {
                        d8 = -0.1;
                    }
                    else {
                        d8 = 0.0;
                    }
                }
                else if (!entity.isNoGravity()) {
                    d8 -= d0;
                }
                entity.setMot(vec3d7.x * f, d8 * 0.9800000190734863, vec3d7.z * f);
            }
        }
        entity.a(entity, entity instanceof EntityBird);
    }
    
    public static TreeMap<?, ?> getBehaviorMap(final EntityLiving entity) {
        try {
            return NMSImpl.BEHAVIOR_MAP.invoke(entity.getBehaviorController());
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static <T extends net.minecraft.server.v1_16_R3.Entity> EntityTypes<T> getEntityType(final Class<?> clazz) {
        return (EntityTypes<T>)NMSImpl.CITIZENS_ENTITY_TYPES.get(clazz);
    }
    
    private static EntityLiving getHandle(final LivingEntity entity) {
        return (EntityLiving)getHandle((Entity)entity);
    }
    
    public static net.minecraft.server.v1_16_R3.Entity getHandle(final Entity entity) {
        if (!(entity instanceof CraftEntity)) {
            return null;
        }
        return ((CraftEntity)entity).getHandle();
    }
    
    private static EntityLiving getHandle(final Tameable entity) {
        return (EntityLiving)getHandle((Entity)entity);
    }
    
    public static NavigationAbstract getNavigation(final Entity entity) {
        final net.minecraft.server.v1_16_R3.Entity handle = getHandle(entity);
        return (handle instanceof EntityInsentient) ? ((EntityInsentient)handle).getNavigation() : ((handle instanceof MobAI) ? ((MobAI)handle).getNavigation() : null);
    }
    
    public static DataWatcherObject<Integer> getRabbitTypeField() {
        if (NMSImpl.RABBIT_DATAWATCHER_FIELD == null) {
            return null;
        }
        try {
            return (DataWatcherObject<Integer>)NMSImpl.RABBIT_DATAWATCHER_FIELD.invoke();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static EntitySize getSize(final net.minecraft.server.v1_16_R3.Entity entity) {
        try {
            return NMSImpl.SIZE_FIELD_GETTER.invoke(entity);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static SoundEffect getSoundEffect(final NPC npc, final SoundEffect snd, final NPC.Metadata meta) {
        return (SoundEffect)((npc == null || !npc.data().has(meta)) ? snd : IRegistry.SOUND_EVENT.get(new MinecraftKey((String)npc.data().get(meta, (snd == null) ? "" : snd.toString()))));
    }
    
    public static void initNetworkManager(final NetworkManager network) {
        network.channel = (Channel)new EmptyChannel(null);
        final SocketAddress socketAddress = new SocketAddress() {
            private static final long serialVersionUID = 8207338859896320185L;
        };
        network.socketAddress = socketAddress;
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
            minecart.setDisplayBlock(net.minecraft.server.v1_16_R3.Block.getByCombinedId(mat.getId()).getBlock().getBlockData());
        }
        minecart.setDisplayBlockOffset(offset);
    }
    
    public static boolean moveFish(final NPC npc, final EntityInsentient handle, final Vec3D vec3d) {
        return moveFish(npc, handle, vec3d, -1.0f);
    }
    
    public static boolean moveFish(final NPC npc, final EntityInsentient handle, final Vec3D vec3d, final float speed) {
        if (npc == null) {
            return false;
        }
        if (!npc.useMinecraftAI() && handle.isInWater() && !npc.getNavigator().isNavigating()) {
            handle.a((speed > 0.0f) ? speed : ((handle instanceof EntityTurtle) ? 0.1f : 0.01f), vec3d);
            handle.move(EnumMoveType.SELF, handle.getMot());
            handle.setMot(handle.getMot().a(0.9));
            return true;
        }
        return false;
    }
    
    public static void resetPuffTicks(final EntityPufferFish fish) {
        try {
            NMSImpl.PUFFERFISH_C.invoke(fish, 0);
            NMSImpl.PUFFERFISH_D.invoke(fish, 0);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void restoreGoals(final NPC npc, final PathfinderGoalSelector... goalSelectors) {
        if (NMSImpl.GOAL_SET_FIELD == null || goalSelectors == null) {
            return;
        }
        int i = 0;
        for (final PathfinderGoalSelector selector : goalSelectors) {
            try {
                final Collection<Object> list = NMSImpl.GOAL_SET_FIELD.invoke(selector);
                list.clear();
                final Collection<Object> old = npc.data().get("selector" + i);
                if (old != null) {
                    list.addAll(old);
                }
            }
            catch (final Exception e) {
                Messaging.logTr("citizens.nms-errors.restoring-goals", e.getLocalizedMessage());
            }
            catch (final Throwable e2) {
                Messaging.logTr("citizens.nms-errors.restoring-goals", e2.getLocalizedMessage());
            }
            ++i;
        }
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
    
    public static void setAdvancement(final Player entity, final AdvancementDataPlayer instance) {
        try {
            NMSImpl.ADVANCEMENT_PLAYER_FIELD.invoke(getHandle((LivingEntity)entity), instance);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setAttribute(final EntityLiving entity, final AttributeBase attribute, final double value) {
        AttributeModifiable range = entity.getAttributeInstance(attribute);
        if (range == null) {
            try {
                final AttributeProvider provider = NMSImpl.ATTRIBUTE_MAP.invoke(entity.getAttributeMap());
                final Map<AttributeBase, AttributeModifiable> all = Maps.newHashMap(NMSImpl.ATTRIBUTE_PROVIDER_MAP.invoke(provider));
                all.put(GenericAttributes.FOLLOW_RANGE, new AttributeModifiable(GenericAttributes.FOLLOW_RANGE, (Consumer)new Consumer<AttributeModifiable>() {
                    @Override
                    public void accept(final AttributeModifiable att) {
                        throw new UnsupportedOperationException("Tried to change value for default attribute instance FOLLOW_RANGE");
                    }
                }));
                NMSImpl.ATTRIBUTE_PROVIDER_MAP_SETTER.invoke(provider, ImmutableMap.copyOf((Map)all));
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            range = entity.getAttributeMap().a(attribute);
        }
        range.setValue(value);
    }
    
    public static void setBukkitEntity(final net.minecraft.server.v1_16_R3.Entity entity, final CraftEntity bukkitEntity) {
        try {
            NMSImpl.BUKKITENTITY_FIELD_SETTER.invoke(entity, bukkitEntity);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setLookControl(final EntityInsentient mob, final ControllerLook control) {
        try {
            NMSImpl.LOOK_CONTROL_SETTER.invoke(mob, control);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setNotInSchool(final EntityFish entity) {
        try {
            if (NMSImpl.ENTITY_FISH_NUM_IN_SCHOOL != null) {
                NMSImpl.ENTITY_FISH_NUM_IN_SCHOOL.invoke(entity, 2);
            }
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    public static void setSize(final net.minecraft.server.v1_16_R3.Entity entity, final boolean justCreated) {
        try {
            final EntitySize entitysize = NMSImpl.SIZE_FIELD_GETTER.invoke(entity);
            final EntityPose entitypose = entity.getPose();
            final EntitySize entitysize2 = entity.a(entitypose);
            NMSImpl.SIZE_FIELD_SETTER.invoke(entity, entitysize2);
            NMSImpl.HEAD_HEIGHT.invoke(entity, NMSImpl.HEAD_HEIGHT_METHOD.invoke(entity, entitypose, entitysize2));
            if (entitysize2.width < entitysize.width) {}
            final AxisAlignedBB axisalignedbb = entity.getBoundingBox();
            entity.a(new AxisAlignedBB(axisalignedbb.minX, axisalignedbb.minY, axisalignedbb.minZ, axisalignedbb.minX + entitysize2.width, axisalignedbb.minY + entitysize2.height, axisalignedbb.minZ + entitysize2.width));
            if (entitysize2.width > entitysize.width && !justCreated && !entity.world.isClientSide) {
                final float f = entitysize.width - entitysize2.width;
                entity.move(EnumMoveType.SELF, new Vec3D((double)f, 0.0, (double)f));
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setSize(final net.minecraft.server.v1_16_R3.Entity entity, final EntitySize size) {
        try {
            NMSImpl.SIZE_FIELD_SETTER.invoke(entity, size);
            NMSImpl.HEAD_HEIGHT.invoke(entity, NMSImpl.HEAD_HEIGHT_METHOD.invoke(entity, entity.getPose(), entity.a(entity.getPose())));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void stopNavigation(final NavigationAbstract navigation) {
        navigation.o();
    }
    
    public static void updateAI(final EntityLiving entity) {
        if (entity instanceof EntityInsentient) {
            final EntityInsentient handle = (EntityInsentient)entity;
            handle.getEntitySenses().a();
            updateNavigation(handle.getNavigation());
            handle.getControllerMove().a();
            handle.getControllerLook().a();
            handle.getControllerJump().b();
        }
        else if (entity instanceof MobAI) {
            ((MobAI)entity).tickAI();
        }
    }
    
    public static void updateMinecraftAIState(final NPC npc, final EntityInsentient entity) {
        if (npc == null) {
            return;
        }
        if (npc.useMinecraftAI()) {
            restoreGoals(npc, entity.goalSelector, entity.targetSelector);
            if (npc.data().has("behavior-map")) {
                final TreeMap behavior = npc.data().get("behavior-map");
                getBehaviorMap((EntityLiving)entity).putAll(behavior);
                npc.data().remove("behavior-map");
            }
        }
        else {
            clearGoals(npc, entity.goalSelector, entity.targetSelector);
            final TreeMap behaviorMap = getBehaviorMap((EntityLiving)entity);
            if (behaviorMap.size() > 0) {
                npc.data().set("behavior-map", new TreeMap(behaviorMap));
                behaviorMap.clear();
            }
        }
    }
    
    public static void updateNavigation(final NavigationAbstract navigation) {
        navigation.c();
    }
    
    static {
        ADVANCEMENT_PLAYER_FIELD = NMS.getFinalSetter(EntityPlayer.class, "advancementDataPlayer");
        ATTRIBUTE_MAP = NMS.getGetter(AttributeMapBase.class, "d");
        ATTRIBUTE_PROVIDER_MAP = NMS.getGetter(AttributeProvider.class, "a");
        ATTRIBUTE_PROVIDER_MAP_SETTER = NMS.getFinalSetter(AttributeProvider.class, "a");
        BAD_CONTROLLER_LOOK = EnumSet.of(EntityType.POLAR_BEAR, EntityType.BEE, EntityType.SILVERFISH, EntityType.SHULKER, EntityType.ENDERMITE, EntityType.ENDER_DRAGON, EntityType.BAT, EntityType.SLIME, EntityType.DOLPHIN, EntityType.MAGMA_CUBE, EntityType.HORSE, EntityType.GHAST, EntityType.SHULKER, EntityType.PHANTOM);
        BEHAVIOR_MAP = NMS.getGetter(BehaviorController.class, "e");
        BUKKITENTITY_FIELD_SETTER = NMS.getSetter(net.minecraft.server.v1_16_R3.Entity.class, "bukkitEntity");
        CHUNKMAP_UPDATE_PLAYER_STATUS = NMS.getMethodHandle(PlayerChunkMap.class, "a", true, EntityPlayer.class, Boolean.TYPE);
        CITIZENS_ENTITY_TYPES = Maps.newHashMap();
        CRAFT_BOSSBAR_HANDLE_FIELD = NMS.getSetter(CraftBossBar.class, "handle");
        NMSImpl.CRAFTSOUND_GETSOUND = NMS.getMethodHandle(CraftSound.class, "getSound", false, Sound.class);
        ENDERDRAGON_BATTLE_FIELD = NMS.getGetter(EntityEnderDragon.class, "bF");
        NMSImpl.ENDERDRAGON_CHECK_WALLS = NMS.getFirstMethodHandleWithReturnType(EntityEnderDragon.class, true, Boolean.TYPE, AxisAlignedBB.class);
        NMSImpl.ENDERMAN_ANGRY = null;
        ENTITY_FISH_NUM_IN_SCHOOL = NMS.getSetter(EntityFishSchool.class, "c", false);
        ENTITY_GET_SOUND_FALL = NMS.getMethodHandle(EntityLiving.class, "getSoundFall", true, Integer.TYPE);
        ENTITY_SETPOSE_METHOD = NMS.getMethodHandle(net.minecraft.server.v1_16_R3.Entity.class, "setPose", true, EntityPose.class);
        ENTITY_TRACKER_ENTRY_GETTER = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, EntityTrackerEntry.class);
        FISHING_HOOK_HOOKED = NMS.getGetter(EntityFishingHook.class, "hooked");
        FISHING_HOOK_HOOKED_SETTER = NMS.getSetter(EntityFishingHook.class, "hooked");
        FLYING_MOVECONTROL_FLOAT_GETTER = NMS.getFirstGetter(ControllerMoveFlying.class, Boolean.TYPE);
        FLYING_MOVECONTROL_FLOAT_SETTER = NMS.getFirstSetter(ControllerMoveFlying.class, Boolean.TYPE);
        FROM_LOCATION = new Location((org.bukkit.World)null, 0.0, 0.0, 0.0);
        GOAL_SET_FIELD = NMS.getGetter(PathfinderGoalSelector.class, "d");
        HEAD_HEIGHT = NMS.getSetter(net.minecraft.server.v1_16_R3.Entity.class, "headHeight");
        HEAD_HEIGHT_METHOD = NMS.getMethodHandle(net.minecraft.server.v1_16_R3.Entity.class, "getHeadHeight", true, EntityPose.class, EntitySize.class);
        JUMP_FIELD = NMS.getGetter(EntityLiving.class, "jumping");
        LOOK_CONTROL_SETTER = NMS.getFirstSetter(EntityInsentient.class, ControllerLook.class);
        MAKE_REQUEST = NMS.getMethodHandle(YggdrasilAuthenticationService.class, "makeRequest", true, URL.class, Object.class, Class.class);
        NMSImpl.MOVE_CONTROLLER_MOVING = NMS.getSetter(ControllerMove.class, "h");
        NAVIGATION_A = NMS.getMethodHandle(NavigationAbstract.class, "a", true, Integer.TYPE);
        NAVIGATION_S = NMS.getFinalSetter(NavigationAbstract.class, "s");
        NAVIGATION_WORLD_FIELD = NMS.getSetter(NavigationAbstract.class, "b");
        PACKET_CACHE_LOCATION = new Location((org.bukkit.World)null, 0.0, 0.0, 0.0);
        PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER = NMS.getGetter(PlayerChunkMap.class, "viewDistance");
        PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER = NMS.getSetter(PlayerChunkMap.class, "viewDistance");
        PUFFERFISH_C = NMS.getSetter(EntityPufferFish.class, "c");
        PUFFERFISH_D = NMS.getSetter(EntityPufferFish.class, "d");
        RABBIT_DATAWATCHER_FIELD = NMS.getGetter(EntityRabbit.class, "bo");
        RANDOM = Util.getFastRandom();
        SIZE_FIELD_GETTER = NMS.getGetter(net.minecraft.server.v1_16_R3.Entity.class, "size");
        SIZE_FIELD_SETTER = NMS.getSetter(net.minecraft.server.v1_16_R3.Entity.class, "size");
        NMSImpl.SOUNDEFFECT_KEY = NMS.getGetter(SoundEffect.class, "b");
        try {
            NMSImpl.ENTITY_REGISTRY = new CustomEntityRegistry((RegistryBlocks<EntityTypes<?>>)NMS.getGetter(IRegistry.class, "ENTITY_TYPE").invoke());
            NMS.getFinalSetter(IRegistry.class, "ENTITY_TYPE").invoke(NMSImpl.ENTITY_REGISTRY);
        }
        catch (final Throwable e) {
            Messaging.logTr("citizens.nms-errors.getting-id-mapping", e.getMessage());
        }
        try {
            NMSImpl.ENDERMAN_ANGRY = (DataWatcherObject<Boolean>)NMS.getField(EntityEnderman.class, "bo").get(null);
        }
        catch (final IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        catch (final IllegalAccessException e3) {
            e3.printStackTrace();
        }
    }
    
    private static class CitizensInventoryAnvil extends CraftInventoryAnvil implements ForwardingInventory
    {
        private final Inventory wrapped;
        
        public CitizensInventoryAnvil(final Location location, final IInventory inventory, final IInventory resultInventory, final ContainerAnvil container, final Inventory wrapped) {
            super(location, inventory, resultInventory, container);
            this.wrapped = wrapped;
        }
        
        public Inventory getWrapped() {
            return this.wrapped;
        }
        
        public void setItem(final int slot, final org.bukkit.inventory.ItemStack item) {
            super.setItem(slot, item);
            this.wrapped.setItem(slot, item);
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
            final int npoints = (this.navigation.k() == null) ? 0 : this.navigation.k().e();
            return new Iterator<Vector>() {
                PathPoint curr = (npoints > 0) ? NavigationIterable.this.navigation.k().a(0) : null;
                int i = 0;
                
                @Override
                public boolean hasNext() {
                    return this.curr != null;
                }
                
                @Override
                public Vector next() {
                    final PathPoint old = this.curr;
                    this.curr = ((this.i + 1 < npoints) ? NavigationIterable.this.navigation.k().a(++this.i) : null);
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

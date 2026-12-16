// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import net.citizensnpcs.api.gui.ForwardingInventory;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftInventoryAnvil;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.core.RegistryBlocks;
import net.minecraft.world.level.pathfinder.Pathfinder;
import net.minecraft.world.entity.animal.EntityFishSchool;
import org.bukkit.craftbukkit.v1_19_R3.boss.CraftBossBar;
import net.minecraft.world.entity.ai.BehaviorController;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.attributes.AttributeMapBase;
import java.util.SortedMap;
import net.citizensnpcs.api.event.DespawnReason;
import net.minecraft.world.level.portal.ShapeDetectorShape;
import org.bukkit.craftbukkit.v1_19_R3.event.CraftPortalEvent;
import net.minecraft.core.Position;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.entity.animal.EntityFish;
import net.minecraft.world.entity.ai.control.ControllerLook;
import net.minecraft.world.entity.item.EntityFallingBlock;
import net.minecraft.world.entity.ai.attributes.AttributeProvider;
import com.google.common.collect.ImmutableMap;
import net.minecraft.world.entity.ai.attributes.AttributeBase;
import net.minecraft.server.AdvancementDataPlayer;
import java.util.ArrayList;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import java.net.SocketAddress;
import io.netty.channel.Channel;
import net.citizensnpcs.util.EmptyChannel;
import net.minecraft.network.NetworkManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.protocol.game.PacketPlayOutEntityHeadRotation;
import net.minecraft.network.protocol.game.PacketPlayOutEntity;
import java.util.TreeMap;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.entity.animal.EntityBird;
import org.bukkit.craftbukkit.v1_19_R3.event.CraftEventFactory;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3D;
import java.util.function.Supplier;
import net.citizensnpcs.api.jnbt.EndTag;
import net.minecraft.nbt.NBTTagEnd;
import net.citizensnpcs.api.jnbt.ListTag;
import net.minecraft.nbt.NBTTagList;
import net.citizensnpcs.api.jnbt.StringTag;
import net.minecraft.nbt.NBTTagString;
import net.citizensnpcs.api.jnbt.IntArrayTag;
import net.minecraft.nbt.NBTTagIntArray;
import net.citizensnpcs.api.jnbt.ByteArrayTag;
import net.minecraft.nbt.NBTTagByteArray;
import net.citizensnpcs.api.jnbt.ByteTag;
import net.minecraft.nbt.NBTTagByte;
import net.citizensnpcs.api.jnbt.ShortTag;
import net.minecraft.nbt.NBTTagShort;
import net.citizensnpcs.api.jnbt.LongTag;
import net.minecraft.nbt.NBTTagLong;
import net.citizensnpcs.api.jnbt.DoubleTag;
import net.minecraft.nbt.NBTTagDouble;
import net.citizensnpcs.api.jnbt.FloatTag;
import net.minecraft.nbt.NBTTagFloat;
import net.citizensnpcs.api.jnbt.IntTag;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTBase;
import net.citizensnpcs.api.jnbt.Tag;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.ai.goal.PathfinderGoalSelector;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.util.MathHelper;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.World;
import net.minecraft.world.inventory.Containers;
import net.minecraft.core.DefaultedMappedRegistry;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftWither;
import org.bukkit.entity.Wither;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.citizensnpcs.trait.versioned.SnifferTrait;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.world.entity.EntityTameableAnimal;
import org.bukkit.entity.Ocelot;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.ai.control.ControllerMoveFlying;
import net.minecraft.world.entity.animal.EntityCat;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.EntityDim;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.scores.ScoreboardTeam;
import net.minecraft.network.protocol.game.PacketPlayOutScoreboardTeam;
import org.bukkit.scoreboard.Team;
import java.util.UUID;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import java.util.Arrays;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import net.minecraft.world.entity.projectile.EntityFishingHook;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import com.google.common.base.Preconditions;
import net.citizensnpcs.api.trait.TraitInfo;
import net.minecraft.resources.MinecraftKey;
import org.bukkit.entity.Tameable;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.minecraft.world.inventory.Container;
import org.bukkit.entity.HumanEntity;
import net.minecraft.world.IInventory;
import net.minecraft.world.entity.player.PlayerInventory;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftInventoryView;
import net.minecraft.world.inventory.ContainerAnvil;
import net.minecraft.world.inventory.ContainerAccess;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import com.mojang.authlib.properties.Property;
import java.util.Collection;
import net.citizensnpcs.trait.MirrorTrait;
import net.minecraft.network.chat.IChatBaseComponent;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.citizensnpcs.trait.RotationTrait;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.InteractionController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ItemDisplayController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.TextDisplayController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.BlockDisplayController;
import net.citizensnpcs.nms.v1_19_R3.entity.SnifferController;
import net.citizensnpcs.nms.v1_19_R3.entity.ZombieVillagerController;
import net.citizensnpcs.nms.v1_19_R3.entity.ZombieController;
import net.citizensnpcs.nms.v1_19_R3.entity.SkeletonWitherController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.WitherSkullController;
import net.citizensnpcs.nms.v1_19_R3.entity.WitherController;
import net.citizensnpcs.nms.v1_19_R3.entity.WitchController;
import net.citizensnpcs.nms.v1_19_R3.entity.WolfController;
import net.citizensnpcs.nms.v1_19_R3.entity.WardenController;
import net.citizensnpcs.nms.v1_19_R3.entity.VindicatorController;
import net.citizensnpcs.nms.v1_19_R3.entity.VillagerController;
import net.citizensnpcs.nms.v1_19_R3.entity.VexController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.TNTPrimedController;
import net.citizensnpcs.nms.v1_19_R3.entity.TurtleController;
import net.citizensnpcs.nms.v1_19_R3.entity.TropicalFishController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ThrownTridentController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ThrownExpBottleController;
import net.citizensnpcs.nms.v1_19_R3.entity.GlowSquidController;
import net.citizensnpcs.nms.v1_19_R3.entity.SquidController;
import net.citizensnpcs.nms.v1_19_R3.entity.SpiderController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.SpectralArrowController;
import net.citizensnpcs.nms.v1_19_R3.entity.SnowmanController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.SnowballController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.SmallFireballController;
import net.citizensnpcs.nms.v1_19_R3.entity.SlimeController;
import net.citizensnpcs.nms.v1_19_R3.entity.StriderController;
import net.citizensnpcs.nms.v1_19_R3.entity.SkeletonStrayController;
import net.citizensnpcs.nms.v1_19_R3.entity.SkeletonController;
import net.citizensnpcs.nms.v1_19_R3.entity.SilverfishController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ShulkerBulletController;
import net.citizensnpcs.nms.v1_19_R3.entity.ShulkerController;
import net.citizensnpcs.nms.v1_19_R3.entity.SheepController;
import net.citizensnpcs.nms.v1_19_R3.entity.SalmonController;
import net.citizensnpcs.nms.v1_19_R3.entity.RavagerController;
import net.citizensnpcs.nms.v1_19_R3.entity.RabbitController;
import net.citizensnpcs.nms.v1_19_R3.entity.PufferFishController;
import net.citizensnpcs.nms.v1_19_R3.entity.HumanController;
import net.citizensnpcs.nms.v1_19_R3.entity.PolarBearController;
import net.citizensnpcs.nms.v1_19_R3.entity.ZoglinController;
import net.citizensnpcs.nms.v1_19_R3.entity.PigZombieController;
import net.citizensnpcs.nms.v1_19_R3.entity.HoglinController;
import net.citizensnpcs.nms.v1_19_R3.entity.PiglinBruteController;
import net.citizensnpcs.nms.v1_19_R3.entity.PiglinController;
import net.citizensnpcs.nms.v1_19_R3.entity.PigController;
import net.citizensnpcs.nms.v1_19_R3.entity.PillagerController;
import net.citizensnpcs.nms.v1_19_R3.entity.PhantomController;
import net.citizensnpcs.nms.v1_19_R3.entity.ParrotController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.PaintingController;
import net.citizensnpcs.nms.v1_19_R3.entity.PandaController;
import net.citizensnpcs.nms.v1_19_R3.entity.OcelotController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ThrownPotionController;
import net.citizensnpcs.nms.v1_19_R3.entity.MushroomCowController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartTNTController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartHopperController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartFurnaceController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartCommandController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartChestController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MinecartRideableController;
import net.citizensnpcs.nms.v1_19_R3.entity.MagmaCubeController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.MarkerController;
import net.citizensnpcs.nms.v1_19_R3.entity.WanderingTraderController;
import net.citizensnpcs.nms.v1_19_R3.entity.TraderLlamaController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.LlamaSpitController;
import net.citizensnpcs.nms.v1_19_R3.entity.LlamaController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.LeashController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.GlowItemFrameController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ItemFrameController;
import net.citizensnpcs.nms.v1_19_R3.entity.IllusionerController;
import net.citizensnpcs.nms.v1_19_R3.entity.IronGolemController;
import net.citizensnpcs.nms.v1_19_R3.entity.ZombieHuskController;
import net.citizensnpcs.nms.v1_19_R3.entity.HorseZombieController;
import net.citizensnpcs.nms.v1_19_R3.entity.HorseSkeletonController;
import net.citizensnpcs.nms.v1_19_R3.entity.HorseMuleController;
import net.citizensnpcs.nms.v1_19_R3.entity.HorseDonkeyController;
import net.citizensnpcs.nms.v1_19_R3.entity.HorseController;
import net.citizensnpcs.nms.v1_19_R3.entity.GuardianController;
import net.citizensnpcs.nms.v1_19_R3.entity.GoatController;
import net.citizensnpcs.nms.v1_19_R3.entity.GiantController;
import net.citizensnpcs.nms.v1_19_R3.entity.GhastController;
import net.citizensnpcs.nms.v1_19_R3.entity.TadpoleController;
import net.citizensnpcs.nms.v1_19_R3.entity.FrogController;
import net.citizensnpcs.nms.v1_19_R3.entity.FoxController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.FishingHookController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.LargeFireballController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.FireworkController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.FallingBlockController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.EvokerFangsController;
import net.citizensnpcs.nms.v1_19_R3.entity.EvokerController;
import net.citizensnpcs.nms.v1_19_R3.entity.EndermiteController;
import net.citizensnpcs.nms.v1_19_R3.entity.EndermanController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.EnderSignalController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.EnderPearlController;
import net.citizensnpcs.nms.v1_19_R3.entity.EnderDragonController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.EnderCrystalController;
import net.citizensnpcs.nms.v1_19_R3.entity.GuardianElderController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.EggController;
import net.citizensnpcs.nms.v1_19_R3.entity.DrownedController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ItemController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.DragonFireballController;
import net.citizensnpcs.nms.v1_19_R3.entity.DolphinController;
import net.citizensnpcs.nms.v1_19_R3.entity.CreeperController;
import net.citizensnpcs.nms.v1_19_R3.entity.CowController;
import net.citizensnpcs.nms.v1_19_R3.entity.CodController;
import net.citizensnpcs.nms.v1_19_R3.entity.ChickenController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.ChestBoatController;
import net.citizensnpcs.nms.v1_19_R3.entity.CaveSpiderController;
import net.citizensnpcs.nms.v1_19_R3.entity.CamelController;
import net.citizensnpcs.nms.v1_19_R3.entity.CatController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.BoatController;
import net.citizensnpcs.nms.v1_19_R3.entity.BlazeController;
import net.citizensnpcs.nms.v1_19_R3.entity.BeeController;
import net.citizensnpcs.nms.v1_19_R3.entity.BatController;
import net.citizensnpcs.nms.v1_19_R3.entity.AxolotlController;
import net.citizensnpcs.nms.v1_19_R3.entity.ArmorStandController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.TippedArrowController;
import net.citizensnpcs.nms.v1_19_R3.entity.nonliving.AreaEffectCloudController;
import net.citizensnpcs.npc.EntityController;
import net.citizensnpcs.npc.EntityControllers;
import net.citizensnpcs.nms.v1_19_R3.entity.AllayController;
import net.citizensnpcs.trait.versioned.WardenTrait;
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
import net.citizensnpcs.trait.versioned.GoatTrait;
import net.citizensnpcs.trait.versioned.FrogTrait;
import net.citizensnpcs.trait.versioned.FoxTrait;
import net.citizensnpcs.trait.versioned.CatTrait;
import net.citizensnpcs.trait.versioned.CamelTrait;
import net.citizensnpcs.trait.versioned.BossBarTrait;
import net.citizensnpcs.trait.versioned.BeeTrait;
import net.citizensnpcs.trait.versioned.AxolotlTrait;
import net.citizensnpcs.trait.versioned.AllayTrait;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.versioned.EnderDragonTrait;
import net.citizensnpcs.api.command.CommandManager;
import net.minecraft.world.level.block.state.IBlockData;
import net.citizensnpcs.npc.ai.MCTargetStrategy;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.animal.horse.EntityHorseAbstract;
import org.bukkit.Material;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.pathfinder.BlockExaminer;
import net.citizensnpcs.api.astar.pathfinder.DoorExaminer;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.pathfinder.PathPoint;
import com.google.common.collect.Iterables;
import net.citizensnpcs.npc.ai.MCNavigationStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_19_R3.command.CraftBlockCommandSender;
import org.bukkit.command.BlockCommandSender;
import net.minecraft.sounds.SoundEffect;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.craftbukkit.v1_19_R3.CraftSound;
import org.bukkit.Sound;
import net.citizensnpcs.util.NMS;
import org.bukkit.inventory.meta.SkullMeta;
import net.minecraft.world.entity.player.EntityHuman;
import com.google.common.base.Function;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftItemStack;
import net.citizensnpcs.api.jnbt.CompoundTag;
import com.mojang.authlib.GameProfileRepository;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.IBlockAccess;
import org.bukkit.craftbukkit.v1_19_R3.block.CraftBlock;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import net.citizensnpcs.api.util.BoundingBox;
import net.minecraft.world.level.dimension.end.EnderDragonBattle;
import net.minecraft.server.level.BossBattleServer;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.boss.wither.EntityWither;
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
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import org.bukkit.Bukkit;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import com.mojang.datafixers.util.Pair;
import com.google.common.collect.Lists;
import net.minecraft.network.protocol.Packet;
import com.google.common.collect.Maps;
import net.minecraft.world.entity.EnumItemSlot;
import java.util.function.Consumer;
import net.minecraft.server.level.EntityTrackerEntry;
import java.util.Objects;
import com.google.common.collect.Sets;
import net.citizensnpcs.util.EntityPacketTracker;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemAxe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentManager;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.util.PlayerAnimation;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.server.level.ChunkProviderServer;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent;
import net.minecraft.server.MinecraftServer;
import org.bukkit.entity.Entity;
import java.util.Random;
import org.bukkit.Location;
import net.minecraft.network.syncher.DataWatcherObject;
import net.minecraft.world.entity.EntityTypes;
import java.util.Map;
import org.bukkit.entity.EntityType;
import java.util.Set;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.util.NMSBridge;

public class NMSImpl implements NMSBridge
{
    private static final MethodHandle ADVANCEMENTS_PLAYER_SETTER;
    private static final MethodHandle ATTRIBUTE_PROVIDER_MAP;
    private static final MethodHandle ATTRIBUTE_PROVIDER_MAP_SETTER;
    private static final MethodHandle ATTRIBUTE_SUPPLIER;
    private static final Set<EntityType> BAD_CONTROLLER_LOOK;
    private static final MethodHandle BEHAVIOR_TREE_MAP;
    private static final MethodHandle BUKKITENTITY_FIELD_SETTER;
    private static final MethodHandle CHUNKMAP_UPDATE_PLAYER_STATUS;
    private static final Map<Class<?>, EntityTypes<?>> CITIZENS_ENTITY_TYPES;
    private static final MethodHandle CRAFT_BOSSBAR_HANDLE_FIELD;
    private static final float DEFAULT_SPEED = 1.0f;
    public static MethodHandle ENDERDRAGON_CHECK_WALLS;
    private static DataWatcherObject<Boolean> ENDERMAN_CREEPY;
    private static final MethodHandle ENTITY_FISH_NUM_IN_SCHOOL;
    private static CustomEntityRegistry ENTITY_REGISTRY;
    private static MethodHandle ENTITY_REGISTRY_SETTER;
    private static final MethodHandle FALLING_BLOCK_STATE_SETTER;
    private static final MethodHandle FIND_DIMENSION_ENTRY_POINT;
    private static final MethodHandle FISHING_HOOK_LIFE;
    private static final MethodHandle FLYING_MOVECONTROL_FLOAT_GETTER;
    private static final MethodHandle FLYING_MOVECONTROL_FLOAT_SETTER;
    private static final Location FROM_LOCATION;
    private static final MethodHandle HEAD_HEIGHT;
    private static final MethodHandle HEAD_HEIGHT_METHOD;
    private static final MethodHandle JUMP_FIELD;
    private static final MethodHandle LOOK_CONTROL_SETTER;
    private static final MethodHandle MAKE_REQUEST;
    private static MethodHandle MOVE_CONTROLLER_OPERATION;
    private static final MethodHandle NAVIGATION_CREATE_PATHFINDER;
    private static MethodHandle NAVIGATION_PATH;
    private static final MethodHandle NAVIGATION_PATHFINDER;
    private static final MethodHandle NAVIGATION_WORLD_FIELD;
    private static final Location PACKET_CACHE_LOCATION;
    private static final MethodHandle PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER;
    private static final MethodHandle PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER;
    private static final MethodHandle PLAYER_INFO_ENTRIES_LIST;
    private static final MethodHandle PLAYERINFO_ENTRIES;
    private static MethodHandle PORTAL_ENTRANCE_POS_GETTER;
    private static MethodHandle PORTAL_ENTRANCE_POS_SETTER;
    private static final MethodHandle POSITION_CODEC_GETTER;
    private static final MethodHandle PUFFERFISH_C;
    private static final MethodHandle PUFFERFISH_D;
    private static DataWatcherObject<Integer> RABBIT_TYPE_DATAWATCHER;
    private static final Random RANDOM;
    private static final MethodHandle SERVER_ENTITY_GETTER;
    private static MethodHandle SET_PROFILE_METHOD;
    private static final MethodHandle SIZE_FIELD_GETTER;
    private static final MethodHandle SIZE_FIELD_SETTER;
    private static MethodHandle SKULL_META_PROFILE;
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
                chunkMap = ((ChunkProviderServer)getHandle(entity).H.I()).a;
                viewDistance = NMSImpl.PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER.invoke(chunkMap);
                NMSImpl.PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER.invoke(chunkMap, -1);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        final boolean success = getHandle(entity).H.addFreshEntity(getHandle(entity), custom);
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
        if (handle.H == null) {
            return;
        }
        if (remove) {
            handle.H.v().remove(handle);
        }
        else if (!handle.H.v().contains(handle)) {
            handle.H.v().add(handle);
        }
        try {
            NMSImpl.CHUNKMAP_UPDATE_PLAYER_STATUS.invoke(((WorldServer)handle.H).k().a, handle, !remove);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void attack(final LivingEntity attacker, final LivingEntity btarget) {
        final EntityLiving source = getHandle(attacker);
        final EntityLiving target = getHandle(btarget);
        if (source instanceof EntityPlayer) {
            ((EntityPlayer)source).d((net.minecraft.world.entity.Entity)target);
            PlayerAnimation.ARM_SWING.play((Player)source.getBukkitEntity());
            return;
        }
        if (source instanceof EntityInsentient) {
            ((EntityInsentient)source).z((net.minecraft.world.entity.Entity)target);
            return;
        }
        float f = (float)(source.eI().b(GenericAttributes.f) ? source.b(GenericAttributes.f) : 1.0);
        int i = 0;
        f += EnchantmentManager.a(source.eK(), target.eJ());
        i += EnchantmentManager.c(source);
        final boolean flag = target.a(target.dG().b(source), f);
        if (!flag) {
            return;
        }
        if (i > 0) {
            target.q(-Math.sin(source.dw() * 3.141592653589793 / 180.0) * i * 0.5, 0.1, Math.cos(source.dw() * 3.141592653589793 / 180.0) * i * 0.5);
            source.f(source.dj().d(0.6, 1.0, 0.6));
        }
        final int fireAspectLevel = EnchantmentManager.d(source);
        if (fireAspectLevel > 0) {
            target.setSecondsOnFire(fireAspectLevel * 4, false);
        }
        if (target instanceof EntityPlayer) {
            final EntityPlayer entityhuman = (EntityPlayer)target;
            final ItemStack itemstack = source.eK();
            final ItemStack itemstack2 = entityhuman.fe() ? entityhuman.fg() : ItemStack.b;
            if (!itemstack.b() && !itemstack2.b() && itemstack.c() instanceof ItemAxe && itemstack2.a(Items.ut)) {
                final float f2 = 0.25f + EnchantmentManager.g(source) * 0.05f;
                if (new Random().nextFloat() < f2) {
                    entityhuman.ge().a(Items.ut, 100);
                    source.H.a((net.minecraft.world.entity.Entity)entityhuman, (byte)30);
                }
            }
        }
        EnchantmentManager.a(source, (net.minecraft.world.entity.Entity)target);
        EnchantmentManager.b(target, (net.minecraft.world.entity.Entity)source);
    }
    
    @Override
    public void cancelMoveDestination(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        final MobAI ai = MobAI.from(handle);
        final ControllerMove control = (ai != null) ? ai.getMoveControl() : null;
        if (control instanceof EntityMoveControl) {
            ((EntityMoveControl)control).moving = false;
        }
        else {
            try {
                NMSImpl.MOVE_CONTROLLER_OPERATION.invoke(control, (Void)null);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
    }
    
    @Override
    public Iterable<Object> createBundlePacket(final List source) {
        return (Iterable<Object>)(source.isEmpty() ? ImmutableList.of() : ImmutableList.of((Object)new ClientboundBundlePacket((Iterable)source)));
    }
    
    @Override
    public EntityPacketTracker createPacketTracker(final Entity entity, final EntityPacketTracker.PacketAggregator agg) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        final Set<ServerPlayerConnection> linked = Sets.newIdentityHashSet();
        final WorldServer worldServer = (WorldServer)handle.H;
        final net.minecraft.world.entity.Entity entity2 = handle;
        final int p = handle.ae().p();
        final boolean q = handle.ae().q();
        Objects.requireNonNull(agg);
        final EntityTrackerEntry tracker = new EntityTrackerEntry(worldServer, entity2, p, q, (Consumer)agg::send, (Set)linked);
        final Map<EnumItemSlot, ItemStack> equipment = Maps.newEnumMap((Class)EnumItemSlot.class);
        return new EntityPacketTracker() {
            @Override
            public void link(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                handle.dD();
                tracker.b(p);
                linked.add(p.b);
                agg.add(p.cs(), packet -> p.b.a((Packet)packet));
            }
            
            @Override
            public void run() {
                if (handle instanceof EntityLiving) {
                    boolean changed = false;
                    final EntityLiving entity = (EntityLiving)handle;
                    for (final EnumItemSlot slot : EnumItemSlot.values()) {
                        final ItemStack old = equipment.getOrDefault(slot, ItemStack.b);
                        final ItemStack curr = entity.c(slot);
                        if (!changed && entity.a(old, curr)) {
                            changed = true;
                        }
                        equipment.put(slot, curr);
                    }
                    if (changed) {
                        final List<Pair<EnumItemSlot, ItemStack>> vals = Lists.newArrayList();
                        for (final EnumItemSlot slot2 : EnumItemSlot.values()) {
                            vals.add((Pair<EnumItemSlot, ItemStack>)Pair.of((Object)slot2, (Object)equipment.get(slot2)));
                        }
                        agg.send(new PacketPlayOutEntityEquipment(handle.af(), (List)vals));
                    }
                }
                tracker.a();
            }
            
            @Override
            public void unlink(final Player player) {
                final EntityPlayer p = (EntityPlayer)getHandle((LivingEntity)player);
                tracker.a(p);
                linked.remove(p.b);
                agg.removeConnection(p.cs());
            }
            
            @Override
            public void unlinkAll(final Consumer<Player> callback) {
                handle.a(net.minecraft.world.entity.Entity.RemovalReason.a);
                for (final ServerPlayerConnection link : Lists.newArrayList((Iterable)linked)) {
                    final Player entity = (Player)link.f().getBukkitEntity();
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
        final MinecraftSessionService sessionService = ((CraftServer)Bukkit.getServer()).getServer().am();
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
                bserver = ((EntityWither)getHandle(entity)).cb;
            }
            else if (entity.getType() == EntityType.ENDER_DRAGON) {
                final EnderDragonBattle df = ((EntityEnderDragon)getHandle(entity)).fQ();
                if (df != null) {
                    bserver = df.k;
                }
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
        return NMSBoundingBox.wrap(getHandle(handle).cD());
    }
    
    @Override
    public BoundingBox getCollisionBox(final Block block) {
        final WorldServer world = ((CraftWorld)block.getWorld()).getHandle();
        final VoxelShape shape = ((CraftBlock)block).getNMS().k((IBlockAccess)world, ((CraftBlock)block).getPosition());
        return shape.b() ? BoundingBox.EMPTY : NMSBoundingBox.wrap(shape.a());
    }
    
    @Override
    public Location getDestination(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        final MobAI ai = MobAI.from(handle);
        final ControllerMove controller = (ai != null) ? ai.getMoveControl() : null;
        if (controller == null || !controller.b()) {
            return null;
        }
        return new Location(entity.getWorld(), controller.d(), controller.e(), controller.f());
    }
    
    @Override
    public GameProfileRepository getGameProfileRepository() {
        return ((CraftServer)Bukkit.getServer()).getServer().ao();
    }
    
    @Override
    public float getHeadYaw(final Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return entity.getLocation().getYaw();
        }
        return getHandle((LivingEntity)entity).ck();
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
        return handle.bl;
    }
    
    @Override
    public CompoundTag getNBT(final org.bukkit.inventory.ItemStack item) {
        return convertNBT(CraftItemStack.asNMSCopy(item).u());
    }
    
    @Override
    public NPC getNPC(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        return (handle instanceof NPCHolder) ? ((NPCHolder)handle).getNPC() : null;
    }
    
    @Override
    public EntityPacketTracker getPacketTracker(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).H;
        final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)server.k().a.L.get(entity.getEntityId());
        if (entry == null) {
            return null;
        }
        return new EntityPacketTracker() {
            @Override
            public void link(final Player player) {
                entry.b((EntityPlayer)getHandle((LivingEntity)player));
            }
            
            @Override
            public void run() {
            }
            
            @Override
            public void unlink(final Player player) {
                entry.a((EntityPlayer)getHandle((LivingEntity)player));
            }
            
            @Override
            public void unlinkAll(final Consumer<Player> callback) {
                entry.a();
            }
        };
    }
    
    @Override
    public List<Entity> getPassengers(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null || handle.r == null) {
            return Lists.newArrayList();
        }
        return Lists.transform((List)handle.r, (Function)new Function<net.minecraft.world.entity.Entity, Entity>() {
            public Entity apply(final net.minecraft.world.entity.Entity input) {
                return (Entity)input.getBukkitEntity();
            }
        });
    }
    
    @Override
    public GameProfile getProfile(final Player player) {
        return ((EntityHuman)getHandle((LivingEntity)player)).fI();
    }
    
    @Override
    public GameProfile getProfile(final SkullMeta meta) {
        if (NMSImpl.SKULL_META_PROFILE == null) {
            NMSImpl.SKULL_META_PROFILE = NMS.getFirstGetter(meta.getClass(), GameProfile.class);
            if (NMSImpl.SKULL_META_PROFILE == null) {
                return null;
            }
        }
        try {
            return NMSImpl.SKULL_META_PROFILE.invoke(meta);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public String getSound(final String flag) throws CommandException {
        try {
            final Sound sound = Sound.valueOf(flag.toUpperCase());
            final SoundEffect effect = CraftSound.getSoundEffect(sound);
            if (effect == null) {
                throw new CommandException("citizens.commands.npc.sound.invalid-sound");
            }
            return effect.a().a();
        }
        catch (final Throwable e) {
            throw new CommandException("citizens.commands.npc.sound.invalid-sound");
        }
    }
    
    @Override
    public Entity getSource(final BlockCommandSender sender) {
        final net.minecraft.world.entity.Entity source = ((CraftBlockCommandSender)sender).getWrapper().f();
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
        return getHandle(entity).dA();
    }
    
    @Override
    public MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Iterable<Vector> nodes, final NavigatorParameters params) {
        final List<PathPoint> list = Lists.newArrayList(Iterables.transform((Iterable)nodes, input -> new PathPoint(input.getBlockX(), input.getBlockY(), input.getBlockZ())));
        final PathPoint last = (list.size() > 0) ? list.get(list.size() - 1) : null;
        final PathEntity path = new PathEntity((List)list, (last != null) ? new BlockPosition(last.a, last.b, last.c) : null, true);
        return this.getTargetNavigator(entity, params, (Function<NavigationAbstract, Boolean>)(input -> input.a(path, (double)params.speed())));
    }
    
    @Override
    public MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final Location dest, final NavigatorParameters params) {
        return this.getTargetNavigator(entity, params, (Function<NavigationAbstract, Boolean>)(input -> input.a(dest.getX(), dest.getY(), dest.getZ(), (double)params.speed())));
    }
    
    private MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity entity, final NavigatorParameters params, final Function<NavigationAbstract, Boolean> function) {
        final net.minecraft.world.entity.Entity raw = getHandle(entity);
        raw.c(true);
        final NavigationAbstract navigation = getNavigation(entity);
        final float oldWater = (raw instanceof MobAI) ? ((MobAI)raw).getPathfindingMalus(PathType.j) : ((EntityInsentient)raw).a(PathType.j);
        if (params.avoidWater() && oldWater >= 0.0f) {
            if (raw instanceof MobAI) {
                ((MobAI)raw).setPathfindingMalus(PathType.j, oldWater + 1.0f);
            }
            else {
                ((EntityInsentient)raw).a(PathType.j, oldWater + 1.0f);
            }
        }
        navigation.p().b(params.hasExaminer(DoorExaminer.class));
        return new MCNavigationStrategy.MCNavigator() {
            float lastSpeed;
            CancelReason reason;
            
            private List<Block> getBlocks(final Entity entity, final PathEntity path) {
                final List<Block> blocks = Lists.newArrayList();
                for (int i = 0; i < path.e(); ++i) {
                    final PathPoint pp = path.a(i);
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
                final PathEntity path = getPathEntity(navigation);
                if (params.debug() && path != null) {
                    final List<Block> blocks = this.getBlocks(entity, path);
                    Util.sendBlockChanges(blocks, null);
                }
                if (oldWater >= 0.0f) {
                    if (raw instanceof MobAI) {
                        ((MobAI)raw).setPathfindingMalus(PathType.j, oldWater);
                    }
                    else {
                        ((EntityInsentient)raw).a(PathType.j, oldWater);
                    }
                }
                navigation.n();
            }
            
            @Override
            public boolean update() {
                if (params.speed() != this.lastSpeed) {
                    final net.minecraft.world.entity.Entity handle = NMSImpl.getHandle(entity);
                    EntitySize size = null;
                    try {
                        size = NMSImpl.SIZE_FIELD_GETTER.invoke(handle);
                        if (handle instanceof EntityHorseAbstract) {
                            NMSImpl.SIZE_FIELD_SETTER.invoke(handle, new EntitySize(Math.min(0.99f, size.a), size.b, false));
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
                if (params.debug() && !navigation.l()) {
                    Util.sendBlockChanges(this.getBlocks(entity, getPathEntity(navigation)), Material.DANDELION);
                }
                navigation.a((double)params.speed());
                return navigation.l();
            }
        };
    }
    
    @Override
    public MCTargetStrategy.TargetNavigator getTargetNavigator(final Entity entity, final Entity target, final NavigatorParameters parameters) {
        final NavigationAbstract navigation = getNavigation(entity);
        return (navigation == null) ? null : new MCTargetNavigator(entity, navigation, target, parameters);
    }
    
    @Override
    public Entity getVehicle(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null) {
            return null;
        }
        final net.minecraft.world.entity.Entity e = handle.cV();
        return (Entity)((e == handle || e == null) ? null : e.getBukkitEntity());
    }
    
    @Override
    public float getVerticalMovement(final Entity entity) {
        if (!entity.getType().isAlive()) {
            return Float.NaN;
        }
        final EntityLiving handle = getHandle((LivingEntity)entity);
        return handle.bj;
    }
    
    @Override
    public double getWidth(final Entity entity) {
        return entity.getWidth();
    }
    
    @Override
    public float getYaw(final Entity entity) {
        return getHandle(entity).dw();
    }
    
    @Override
    public boolean isOnGround(final Entity entity) {
        return getHandle(entity).ax();
    }
    
    @Override
    public boolean isSolid(final Block in) {
        final IBlockData data = ((CraftBlock)in).getNMS();
        return data.o((IBlockAccess)((CraftWorld)in.getWorld()).getHandle(), new BlockPosition(in.getX(), in.getY(), in.getZ()));
    }
    
    @Override
    public boolean isValid(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        return handle.valid && handle.bq();
    }
    
    @Override
    public void load(final CommandManager manager) {
        this.registerTraitWithCommand(manager, EnderDragonTrait.class);
        this.registerTraitWithCommand(manager, AllayTrait.class);
        this.registerTraitWithCommand(manager, AxolotlTrait.class);
        this.registerTraitWithCommand(manager, BeeTrait.class);
        this.registerTraitWithCommand(manager, BossBarTrait.class);
        this.registerTraitWithCommand(manager, CamelTrait.class);
        this.registerTraitWithCommand(manager, CatTrait.class);
        this.registerTraitWithCommand(manager, FoxTrait.class);
        this.registerTraitWithCommand(manager, FrogTrait.class);
        this.registerTraitWithCommand(manager, GoatTrait.class);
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
        this.registerTraitWithCommand(manager, WardenTrait.class);
    }
    
    private void loadEntityTypes() {
        EntityControllers.setEntityControllerForType(EntityType.ALLAY, AllayController.class);
        EntityControllers.setEntityControllerForType(EntityType.AREA_EFFECT_CLOUD, AreaEffectCloudController.class);
        EntityControllers.setEntityControllerForType(EntityType.ARROW, TippedArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.ARMOR_STAND, ArmorStandController.class);
        EntityControllers.setEntityControllerForType(EntityType.AXOLOTL, AxolotlController.class);
        EntityControllers.setEntityControllerForType(EntityType.BAT, BatController.class);
        EntityControllers.setEntityControllerForType(EntityType.BEE, BeeController.class);
        EntityControllers.setEntityControllerForType(EntityType.BLAZE, BlazeController.class);
        EntityControllers.setEntityControllerForType(EntityType.BOAT, BoatController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAT, CatController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAMEL, CamelController.class);
        EntityControllers.setEntityControllerForType(EntityType.CAVE_SPIDER, CaveSpiderController.class);
        EntityControllers.setEntityControllerForType(EntityType.CHEST_BOAT, ChestBoatController.class);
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
        EntityControllers.setEntityControllerForType(EntityType.FROG, FrogController.class);
        EntityControllers.setEntityControllerForType(EntityType.TADPOLE, TadpoleController.class);
        EntityControllers.setEntityControllerForType(EntityType.GHAST, GhastController.class);
        EntityControllers.setEntityControllerForType(EntityType.GIANT, GiantController.class);
        EntityControllers.setEntityControllerForType(EntityType.GOAT, GoatController.class);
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
        EntityControllers.setEntityControllerForType(EntityType.GLOW_ITEM_FRAME, GlowItemFrameController.class);
        EntityControllers.setEntityControllerForType(EntityType.LEASH_HITCH, LeashController.class);
        EntityControllers.setEntityControllerForType(EntityType.LLAMA, LlamaController.class);
        EntityControllers.setEntityControllerForType(EntityType.LLAMA_SPIT, LlamaSpitController.class);
        EntityControllers.setEntityControllerForType(EntityType.TRADER_LLAMA, TraderLlamaController.class);
        EntityControllers.setEntityControllerForType(EntityType.WANDERING_TRADER, WanderingTraderController.class);
        EntityControllers.setEntityControllerForType(EntityType.MARKER, MarkerController.class);
        EntityControllers.setEntityControllerForType(EntityType.MAGMA_CUBE, MagmaCubeController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART, MinecartRideableController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_CHEST, MinecartChestController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_COMMAND, MinecartCommandController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_FURNACE, MinecartFurnaceController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_HOPPER, MinecartHopperController.class);
        EntityControllers.setEntityControllerForType(EntityType.MINECART_TNT, MinecartTNTController.class);
        EntityControllers.setEntityControllerForType(EntityType.MUSHROOM_COW, MushroomCowController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPLASH_POTION, ThrownPotionController.class);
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
        EntityControllers.setEntityControllerForType(EntityType.GLOW_SQUID, GlowSquidController.class);
        EntityControllers.setEntityControllerForType(EntityType.SPECTRAL_ARROW, TippedArrowController.class);
        EntityControllers.setEntityControllerForType(EntityType.THROWN_EXP_BOTTLE, ThrownExpBottleController.class);
        EntityControllers.setEntityControllerForType(EntityType.TRIDENT, ThrownTridentController.class);
        EntityControllers.setEntityControllerForType(EntityType.TROPICAL_FISH, TropicalFishController.class);
        EntityControllers.setEntityControllerForType(EntityType.TURTLE, TurtleController.class);
        EntityControllers.setEntityControllerForType(EntityType.PRIMED_TNT, TNTPrimedController.class);
        EntityControllers.setEntityControllerForType(EntityType.VEX, VexController.class);
        EntityControllers.setEntityControllerForType(EntityType.VILLAGER, VillagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.VINDICATOR, VindicatorController.class);
        EntityControllers.setEntityControllerForType(EntityType.WARDEN, WardenController.class);
        EntityControllers.setEntityControllerForType(EntityType.WOLF, WolfController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITCH, WitchController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER, WitherController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER_SKULL, WitherSkullController.class);
        EntityControllers.setEntityControllerForType(EntityType.WITHER_SKELETON, SkeletonWitherController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE, ZombieController.class);
        EntityControllers.setEntityControllerForType(EntityType.ZOMBIE_VILLAGER, ZombieVillagerController.class);
        EntityControllers.setEntityControllerForType(EntityType.SNIFFER, SnifferController.class);
        EntityControllers.setEntityControllerForType(EntityType.BLOCK_DISPLAY, BlockDisplayController.class);
        EntityControllers.setEntityControllerForType(EntityType.TEXT_DISPLAY, TextDisplayController.class);
        EntityControllers.setEntityControllerForType(EntityType.ITEM_DISPLAY, ItemDisplayController.class);
        EntityControllers.setEntityControllerForType(EntityType.INTERACTION, InteractionController.class);
    }
    
    @Override
    public void look(final Entity entity, float yaw, final float pitch) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        yaw = Util.clamp(yaw);
        handle.f(yaw);
        this.setHeadYaw(entity, yaw);
        handle.e(pitch);
    }
    
    @Override
    public void look(final Entity entity, final Location to, final boolean headOnly, final boolean immediate) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (immediate || headOnly || NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof MobAI))) {
            final Location fromLocation = entity.getLocation(NMSImpl.FROM_LOCATION);
            final double xDiff = to.getX() - fromLocation.getX();
            final double yDiff = to.getY() - fromLocation.getY();
            final double zDiff = to.getZ() - fromLocation.getZ();
            final double distanceXZ = Math.sqrt(xDiff * xDiff + zDiff * zDiff);
            final double distanceY = Math.sqrt(distanceXZ * distanceXZ + yDiff * yDiff);
            double yaw = (distanceXZ == 0.0) ? 0.0 : Math.toDegrees(Math.acos(xDiff / distanceXZ));
            final double pitch = (distanceY == 0.0) ? 0.0 : (Math.toDegrees(Math.acos(yDiff / distanceY)) - ((handle.getBukkitEntity().getType() == EntityType.PHANTOM) ? 45 : 90));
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
            ((EntityInsentient)handle).C().a(to.getX(), to.getY(), to.getZ(), (float)((EntityInsentient)handle).X(), (float)((EntityInsentient)handle).V());
            while (((EntityLiving)handle).aV >= 180.0f) {
                final EntityLiving entityLiving = (EntityLiving)handle;
                entityLiving.aV -= 360.0f;
            }
            while (((EntityLiving)handle).aV < -180.0f) {
                final EntityLiving entityLiving2 = (EntityLiving)handle;
                entityLiving2.aV += 360.0f;
            }
        }
        else if (handle instanceof NPCHolder) {
            ((NPCHolder)handle).getNPC().getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToFace(to);
        }
    }
    
    @Override
    public void look(final Entity from, final Entity to) {
        final net.minecraft.world.entity.Entity handle = getHandle(from);
        final net.minecraft.world.entity.Entity target = getHandle(to);
        if (NMSImpl.BAD_CONTROLLER_LOOK.contains(handle.getBukkitEntity().getType()) || (!(handle instanceof EntityInsentient) && !(handle instanceof MobAI))) {
            if (to instanceof LivingEntity) {
                this.look(from, ((LivingEntity)to).getEyeLocation(), false, true);
            }
            else {
                this.look(from, to.getLocation(), false, true);
            }
        }
        else if (handle instanceof EntityInsentient) {
            ((EntityInsentient)handle).C().a(target, (float)((EntityInsentient)handle).X(), (float)((EntityInsentient)handle).V());
            while (((EntityLiving)handle).aV >= 180.0f) {
                final EntityLiving entityLiving = (EntityLiving)handle;
                entityLiving.aV -= 360.0f;
            }
            while (((EntityLiving)handle).aV < -180.0f) {
                final EntityLiving entityLiving2 = (EntityLiving)handle;
                entityLiving2.aV += 360.0f;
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
        getHandle(passenger).k(getHandle(entity));
    }
    
    @Override
    public void onPlayerInfoAdd(final Player player, final Object raw) {
        final ClientboundPlayerInfoUpdatePacket packet = (ClientboundPlayerInfoUpdatePacket)raw;
        final List<ClientboundPlayerInfoUpdatePacket.b> list = Lists.newArrayList((Iterable)packet.c());
        boolean changed = false;
        for (int i = 0; i < list.size(); ++i) {
            final ClientboundPlayerInfoUpdatePacket.b info = list.get(i);
            if (info != null) {
                final NPC npc = CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(info.a());
                if (npc != null) {
                    if (npc.isSpawned()) {
                        if (Settings.Setting.DISABLE_TABLIST.asBoolean() != info.c()) {
                            list.set(i, new ClientboundPlayerInfoUpdatePacket.b(info.a(), info.b(), !Settings.Setting.DISABLE_TABLIST.asBoolean(), info.d(), info.e(), (IChatBaseComponent)(Settings.Setting.DISABLE_TABLIST.asBoolean() ? IChatBaseComponent.h() : info.f()), info.g()));
                            changed = true;
                        }
                        final MirrorTrait trait = npc.getTraitNullable(MirrorTrait.class);
                        if (trait != null) {
                            if (trait.isMirroring(player)) {
                                final GameProfile profile = NMS.getProfile(player);
                                if (trait.mirrorName()) {
                                    list.set(i, new ClientboundPlayerInfoUpdatePacket.b(info.a(), profile, !Settings.Setting.DISABLE_TABLIST.asBoolean(), info.d(), info.e(), (IChatBaseComponent)IChatBaseComponent.b(profile.getName()), info.g()));
                                    changed = true;
                                }
                                else {
                                    final Collection<Property> textures = profile.getProperties().get((Object)"textures");
                                    if (textures != null) {
                                        if (textures.size() != 0) {
                                            info.b().getProperties().clear();
                                            for (final String key : profile.getProperties().keySet()) {
                                                info.b().getProperties().putAll((Object)key, (Iterable)profile.getProperties().get((Object)key));
                                            }
                                            changed = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (changed) {
            try {
                NMSImpl.PLAYER_INFO_ENTRIES_LIST.invoke(packet, (List)list);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public InventoryView openAnvilInventory(final Player player, final Inventory anvil, final String title) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        final ContainerAnvil container = new ContainerAnvil(handle.nextContainerCounter(), handle.fJ(), ContainerAccess.a(handle.H, new BlockPosition(0, 0, 0))) {
            private CraftInventoryView bukkitEntity;
            
            protected void a(final EntityHuman entityhuman, final IInventory iinventory) {
            }
            
            public void m() {
                super.m();
                this.w.a(0);
            }
            
            public CraftInventoryView getBukkitView() {
                if (this.bukkitEntity == null) {
                    this.bukkitEntity = new CraftInventoryView((HumanEntity)this.p.getBukkitEntity(), (Inventory)new CitizensInventoryAnvil(this.o.getLocation(), this.q, (IInventory)this.r, this, anvil), (Container)this);
                }
                return this.bukkitEntity;
            }
        };
        container.setTitle((IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents((title == null) ? "" : title)));
        container.getBukkitView().setItem(0, anvil.getItem(0));
        container.getBukkitView().setItem(1, anvil.getItem(1));
        container.checkReachable = false;
        handle.b.a((Packet)new PacketPlayOutOpenWindow(container.j, container.a(), (IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents(title))));
        handle.a(handle.bP = (Container)container);
        return (InventoryView)container.getBukkitView();
    }
    
    @Override
    public void openHorseScreen(final Tameable horse, final Player equipper) {
        final EntityLiving handle = getHandle(horse);
        final EntityPlayer equipperHandle = (EntityPlayer)getHandle((LivingEntity)equipper);
        if (handle == null || equipperHandle == null) {
            return;
        }
        final boolean wasTamed = horse.isTamed();
        horse.setTamed(true);
        ((EntityHorseAbstract)handle).b((EntityHuman)equipperHandle);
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
        return obj::m;
    }
    
    @Override
    public void registerEntityClass(final Class<?> clazz) {
        if (NMSImpl.ENTITY_REGISTRY == null) {
            return;
        }
        Class<?> search = clazz;
        while ((search = search.getSuperclass()) != null && net.minecraft.world.entity.Entity.class.isAssignableFrom(search)) {
            final EntityTypes<?> type = (EntityTypes<?>)NMSImpl.ENTITY_REGISTRY.findType(search);
            final MinecraftKey key = NMSImpl.ENTITY_REGISTRY.getKey(type);
            if (key != null) {
                if (type == null) {
                    continue;
                }
                NMSImpl.CITIZENS_ENTITY_TYPES.put(clazz, type);
                final int code = NMSImpl.ENTITY_REGISTRY.getId(type);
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
        getHandle(entity).a(net.minecraft.world.entity.Entity.RemovalReason.a);
    }
    
    @Override
    public void removeFromServerPlayerList(final Player player) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        ((CraftServer)Bukkit.getServer()).getHandle().k.remove(handle);
    }
    
    @Override
    public void removeFromWorld(final Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        final net.minecraft.world.entity.Entity nmsEntity = ((CraftEntity)entity).getHandle();
        ((WorldServer)nmsEntity.H).k().a(nmsEntity);
    }
    
    @Override
    public void removeHookIfNecessary(final NPCRegistry npcRegistry, final FishHook entity) {
        final EntityFishingHook hook = (EntityFishingHook)getHandle((Entity)entity);
        final net.minecraft.world.entity.Entity hooked = hook.k();
        if (hooked == null) {
            return;
        }
        final NPC npc = npcRegistry.getNPC((Entity)hooked.getBukkitEntity());
        if (npc != null && npc.isProtected()) {
            hook.o = null;
            hook.b(net.minecraft.world.entity.Entity.RemovalReason.a);
        }
    }
    
    @Override
    public void replaceTrackerEntry(final Entity entity) {
        final WorldServer server = (WorldServer)getHandle(entity).H;
        final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)server.k().a.L.get(entity.getEntityId());
        if (entry == null) {
            return;
        }
        final CitizensEntityTracker replace = new CitizensEntityTracker(server.k().a, entry);
        server.k().a.L.put(entity.getEntityId(), (Object)replace);
    }
    
    @Override
    public void sendPositionUpdate(final Entity from, final boolean position, final Float bodyYaw, final Float pitch, final Float headYaw) {
        final List<Packet<?>> toSend = getPositionUpdate(from, position, bodyYaw, pitch, headYaw);
        sendPacketsNearby(null, from.getLocation(), toSend, 64.0);
    }
    
    @Override
    public boolean sendTabListAdd(final Player recipient, final Player listPlayer) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)listPlayer);
        final EntityPlayer from = ((CraftPlayer)listPlayer).getHandle();
        final ClientboundPlayerInfoUpdatePacket packet = ClientboundPlayerInfoUpdatePacket.a((Collection)Arrays.asList(from));
        final boolean list = from instanceof NPCHolder && !((NPCHolder)from).getNPC().data().get("removefromtablist", Settings.Setting.DISABLE_TABLIST.asBoolean());
        final ClientboundPlayerInfoUpdatePacket.b entry = new ClientboundPlayerInfoUpdatePacket.b(from.cs(), from.fI(), list, from.e, from.d.b(), (IChatBaseComponent)(list ? from.J() : IChatBaseComponent.h()), (from.X() == null) ? null : from.X().b());
        try {
            NMSImpl.PLAYERINFO_ENTRIES.invoke(packet, Lists.newArrayList((Object[])new ClientboundPlayerInfoUpdatePacket.b[] { entry }));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        sendPacket(recipient, (Packet<?>)packet);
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
        sendPacket(recipient, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)skinnableNPCs.stream().map(e -> ((EntityPlayer)e).cs()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
    }
    
    @Override
    public void sendTabListRemove(final Player recipient, final Player listPlayer) {
        Preconditions.checkNotNull((Object)recipient);
        Preconditions.checkNotNull((Object)listPlayer);
        sendPacket(recipient, (Packet<?>)new ClientboundPlayerInfoRemovePacket((List)Arrays.asList(getHandle((LivingEntity)listPlayer).cs())));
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
            if (mode == 1) {
                sendPacket(recipient, (Packet<?>)PacketPlayOutScoreboardTeam.a(nmsTeam));
            }
            else {
                sendPacket(recipient, (Packet<?>)PacketPlayOutScoreboardTeam.a(nmsTeam, mode == 0));
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void setAggressive(final Entity entity, final boolean aggro) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (!(handle instanceof EntityInsentient)) {
            return;
        }
        ((EntityInsentient)handle).v(aggro);
    }
    
    @Override
    public void setAllayDancing(final Entity entity, final boolean dancing) {
        final Allay allay = (Allay)getHandle(entity);
        allay.w(dancing);
    }
    
    @Override
    public void setBodyYaw(final Entity entity, final float yaw) {
        getHandle(entity).f(yaw);
    }
    
    @Override
    public void setBoundingBox(final Entity entity, final BoundingBox box) {
        getHandle(entity).a(NMSBoundingBox.convert(box));
    }
    
    @Override
    public void setCamelPose(final Entity entity, final CamelTrait.CamelPose pose) {
        if (entity.getType() != EntityType.CAMEL) {
            throw new IllegalStateException();
        }
        final Camel camel = (Camel)getHandle(entity);
        switch (pose) {
            case STANDING: {
                if (!camel.gl()) {
                    camel.ge();
                }
                return;
            }
            case SITTING: {
                if (!camel.ga()) {
                    camel.gd();
                }
                return;
            }
            case PANIC: {
                if (!camel.fS()) {
                    camel.gf();
                }
            }
            default: {}
        }
    }
    
    @Override
    public void setCustomName(final Entity entity, final Object component, final String string) {
        if (getHandle(entity) instanceof Display.TextDisplay) {
            final Display.TextDisplay disp = (Display.TextDisplay)getHandle(entity);
            disp.c((IChatBaseComponent)component);
        }
        else {
            getHandle(entity).b((IChatBaseComponent)component);
        }
    }
    
    @Override
    public void setDestination(final Entity entity, final double x, final double y, final double z, final float speed) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        final MobAI ai = MobAI.from(handle);
        if (ai != null) {
            ai.getMoveControl().a(x, y, z, (double)speed);
        }
    }
    
    @Override
    public void setDimensions(final Entity entity, final EntityDim desired) {
        setSize(getHandle(entity), new EntitySize(desired.width, desired.height, true));
    }
    
    @Override
    public void setEndermanAngry(final Enderman enderman, final boolean angry) {
        if (NMSImpl.ENDERMAN_CREEPY == null) {
            return;
        }
        getHandle((LivingEntity)enderman).aj().b((DataWatcherObject)NMSImpl.ENDERMAN_CREEPY, (Object)angry);
    }
    
    @Override
    public void setHeadYaw(final Entity entity, float yaw) {
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        final EntityLiving handle = (EntityLiving)getHandle(entity);
        yaw = Util.clamp(yaw);
        handle.aU = yaw;
        if (!(handle instanceof EntityHuman)) {
            handle.s(yaw);
        }
        handle.r(yaw);
    }
    
    @Override
    public void setKnockbackResistance(final LivingEntity entity, final double d) {
        final EntityLiving handle = getHandle(entity);
        handle.a(GenericAttributes.c).a(d);
    }
    
    @Override
    public void setLocationDirectly(final Entity entity, final Location location) {
        getHandle(entity).e(location.getX(), location.getY(), location.getZ());
        getHandle(entity).b(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    @Override
    public void setLyingDown(final Entity cat, final boolean lying) {
        ((EntityCat)getHandle(cat)).A(lying);
    }
    
    @Override
    public void setNavigationTarget(final Entity handle, final Entity target, final float speed) {
        getNavigation(handle).a(getHandle(target), (double)speed);
    }
    
    @Override
    public void setNoGravity(final Entity entity, final boolean nogravity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        handle.e(nogravity);
        if (!(handle instanceof EntityInsentient) || !(entity instanceof NPCHolder)) {
            return;
        }
        final EntityInsentient mob = (EntityInsentient)handle;
        final NPC npc = ((NPCHolder)entity).getNPC();
        if (!(mob.D() instanceof ControllerMoveFlying) || npc.data().has("flying-nogravity-float")) {
            return;
        }
        try {
            if (nogravity) {
                final boolean old = NMSImpl.FLYING_MOVECONTROL_FLOAT_GETTER.invoke(mob.D());
                NMSImpl.FLYING_MOVECONTROL_FLOAT_SETTER.invoke(mob.D(), true);
                npc.data().set("flying-nogravity-float", old);
            }
            else if (npc.data().has("flying-nogravity-float")) {
                NMSImpl.FLYING_MOVECONTROL_FLOAT_SETTER.invoke(mob.D(), npc.data().get("flying-nogravity-float"));
                npc.data().remove("flying-nogravity-float");
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    @Override
    public void setPandaSitting(final Entity entity, final boolean sitting) {
        ((EntityPanda)getHandle(entity)).w(sitting);
    }
    
    @Override
    public void setPeekShulker(final Entity shulker, final int peek) {
        ((EntityShulker)getHandle(shulker)).b(peek);
    }
    
    @Override
    public void setPiglinDancing(final Entity entity, final boolean dancing) {
        if (!(getHandle(entity) instanceof EntityPiglin)) {
            return;
        }
        ((EntityPiglin)getHandle(entity)).x(dancing);
    }
    
    @Override
    public void setPitch(final Entity entity, final float pitch) {
        getHandle(entity).e(pitch);
    }
    
    @Override
    public void setPolarBearRearing(final Entity entity, final boolean rearing) {
        ((EntityPolarBear)getHandle(entity)).w(rearing);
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
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (handle instanceof EntityInsentient) {
            final ControllerJump controller = ((EntityInsentient)handle).E();
            controller.a();
        }
        else {
            ((EntityLiving)handle).r(true);
        }
    }
    
    @Override
    public void setSitting(final Ocelot ocelot, final boolean sitting) {
        this.setSneaking((Entity)ocelot, sitting);
    }
    
    @Override
    public void setSitting(final Tameable tameable, final boolean sitting) {
        ((EntityTameableAnimal)getHandle(tameable)).y(sitting);
    }
    
    @Override
    public void setSneaking(final Entity entity, final boolean sneaking) {
        if (entity instanceof Player) {
            ((Player)entity).setSneaking(sneaking);
        }
        final EntityPose pose = sneaking ? EntityPose.f : EntityPose.a;
        getHandle(entity).b(pose);
    }
    
    @Override
    public void setSnifferState(final Entity entity, final SnifferTrait.SnifferState state) {
        final Sniffer handle = (Sniffer)getHandle(entity);
        handle.a(Sniffer.a.valueOf(state.name()));
    }
    
    @Override
    public void setStepHeight(final Entity entity, final float height) {
        getHandle(entity).v(height);
    }
    
    @Override
    public void setVerticalMovement(final Entity bukkitEntity, final double d) {
        if (!bukkitEntity.getType().isAlive()) {
            return;
        }
        final EntityLiving handle = getHandle((LivingEntity)bukkitEntity);
        handle.bj = (float)d;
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
        try {
            NMSImpl.ENTITY_REGISTRY_SETTER.invoke((Void)null, (DefaultedMappedRegistry)NMSImpl.ENTITY_REGISTRY.get());
        }
        catch (final Throwable t) {}
    }
    
    @Override
    public void sleep(final Player player, final boolean sleeping) {
        getHandle((LivingEntity)player).b(sleeping ? EntityPose.c : EntityPose.a);
    }
    
    @Override
    public void trySwim(final Entity entity) {
        this.trySwim(entity, 0.04f);
    }
    
    @Override
    public void trySwim(final Entity entity, final float power) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        if (handle == null) {
            return;
        }
        if (NMSImpl.RANDOM.nextFloat() <= 0.85f && handle.aT()) {
            handle.o(handle.dj().c, handle.dj().d + power, handle.dj().e);
        }
    }
    
    @Override
    public void updateInventoryTitle(final Player player, final InventoryView view, final String newTitle) {
        final EntityPlayer handle = (EntityPlayer)getHandle((LivingEntity)player);
        Containers<?> menuType = null;
        switch (view.getTopInventory().getType()) {
            case ANVIL: {
                menuType = (Containers<?>)Containers.h;
                break;
            }
            case BARREL: {
                menuType = (Containers<?>)Containers.c;
                break;
            }
            case BEACON: {
                menuType = (Containers<?>)Containers.i;
                break;
            }
            case BLAST_FURNACE: {
                menuType = (Containers<?>)Containers.j;
                break;
            }
            case BREWING: {
                menuType = (Containers<?>)Containers.k;
                break;
            }
            case CARTOGRAPHY: {
                menuType = (Containers<?>)Containers.x;
                break;
            }
            case CHEST: {
                final int sz = view.getTopInventory().getSize();
                if (sz > 45) {
                    menuType = (Containers<?>)Containers.f;
                    break;
                }
                if (sz > 36) {
                    menuType = (Containers<?>)Containers.e;
                    break;
                }
                if (sz > 27) {
                    menuType = (Containers<?>)Containers.d;
                    break;
                }
                if (sz > 18) {
                    menuType = (Containers<?>)Containers.c;
                    break;
                }
                if (sz > 9) {
                    menuType = (Containers<?>)Containers.b;
                    break;
                }
                menuType = (Containers<?>)Containers.a;
                break;
            }
            case PLAYER:
            case CRAFTING:
            case CREATIVE: {
                return;
            }
            case DISPENSER:
            case DROPPER: {
                menuType = (Containers<?>)Containers.g;
                break;
            }
            case ENCHANTING: {
                menuType = (Containers<?>)Containers.m;
                break;
            }
            case ENDER_CHEST: {
                menuType = (Containers<?>)Containers.c;
                break;
            }
            case FURNACE: {
                menuType = (Containers<?>)Containers.n;
                break;
            }
            case GRINDSTONE: {
                menuType = (Containers<?>)Containers.o;
                break;
            }
            case HOPPER: {
                menuType = (Containers<?>)Containers.p;
                break;
            }
            case LECTERN: {
                menuType = (Containers<?>)Containers.q;
                break;
            }
            case LOOM: {
                menuType = (Containers<?>)Containers.r;
                break;
            }
            case MERCHANT: {
                menuType = (Containers<?>)Containers.s;
                break;
            }
            case SHULKER_BOX: {
                menuType = (Containers<?>)Containers.t;
                break;
            }
            case SMITHING: {
                menuType = (Containers<?>)Containers.v;
                break;
            }
            case SMOKER: {
                menuType = (Containers<?>)Containers.w;
                break;
            }
            case STONECUTTER: {
                menuType = (Containers<?>)Containers.y;
                break;
            }
            case WORKBENCH: {
                menuType = (Containers<?>)Containers.l;
                break;
            }
        }
        handle.b.a((Packet)new PacketPlayOutOpenWindow(handle.bP.j, (Containers)menuType, (IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents(newTitle))));
        player.updateInventory();
    }
    
    @Override
    public void updateNavigationWorld(final Entity entity, final World world) {
        if (NMSImpl.NAVIGATION_WORLD_FIELD == null) {
            return;
        }
        final net.minecraft.world.entity.Entity en = getHandle(entity);
        if (en == null || !(en instanceof EntityInsentient)) {
            return;
        }
        final EntityInsentient handle = (EntityInsentient)en;
        final WorldServer worldHandle = ((CraftWorld)world).getHandle();
        try {
            NMSImpl.NAVIGATION_WORLD_FIELD.invoke(handle.G(), worldHandle);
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
        if (NMSImpl.NAVIGATION_PATHFINDER == null) {
            return;
        }
        final NavigationAbstract navigation = ((EntityInsentient)en).G();
        final AttributeModifiable inst = en.a(GenericAttributes.b);
        inst.a((double)pathfindingRange);
        final int mc = MathHelper.a(en.c(GenericAttributes.b) * 16.0);
        try {
            NMSImpl.NAVIGATION_PATHFINDER.invoke(navigation, NMSImpl.NAVIGATION_CREATE_PATHFINDER.invoke(navigation, mc));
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
        final float oldw = size.a;
        final float oldl = size.b;
        cb.accept(datawatcherobject);
        if (oldw != size.a || size.b != oldl) {
            living.e(living.dl() - 0.01, living.dn(), living.dr() - 0.01);
            living.e(living.dl() + 0.01, living.dn(), living.dr() + 0.01);
        }
    }
    
    public static void clearGoals(final NPC npc, final PathfinderGoalSelector... goalSelectors) {
        if (goalSelectors == null) {
            return;
        }
        int i = 0;
        for (final PathfinderGoalSelector selector : goalSelectors) {
            try {
                final Collection<?> list = selector.b();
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
        for (final String key : tag.e()) {
            tags.put(key, convertNBT(key, tag.c(key)));
        }
        return new CompoundTag("", tags);
    }
    
    private static Tag convertNBT(final String key, final NBTBase base) {
        if (base instanceof NBTTagInt) {
            return new IntTag(key, ((NBTTagInt)base).g());
        }
        if (base instanceof NBTTagFloat) {
            return new FloatTag(key, ((NBTTagFloat)base).k());
        }
        if (base instanceof NBTTagDouble) {
            return new DoubleTag(key, ((NBTTagDouble)base).j());
        }
        if (base instanceof NBTTagLong) {
            return new LongTag(key, ((NBTTagLong)base).f());
        }
        if (base instanceof NBTTagShort) {
            return new ShortTag(key, ((NBTTagShort)base).h());
        }
        if (base instanceof NBTTagByte) {
            return new ByteTag(key, ((NBTTagByte)base).i());
        }
        if (base instanceof NBTTagByteArray) {
            return new ByteArrayTag(key, ((NBTTagByteArray)base).e());
        }
        if (base instanceof NBTTagIntArray) {
            return new IntArrayTag(key, ((NBTTagIntArray)base).g());
        }
        if (base instanceof NBTTagString) {
            return new StringTag(key, base.f_());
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
    
    public static boolean fluidPush(final NPC npc, final net.minecraft.world.entity.Entity entity, final Supplier<Boolean> func) {
        if (npc == null) {
            return func.get();
        }
        final Vec3D old = entity.dj().b(0.0, 0.0, 0.0);
        final boolean res = func.get();
        if (!npc.isPushableByFluids()) {
            entity.f(old);
        }
        return res;
    }
    
    public static void flyingMoveLogic(final EntityLiving entity, final Vec3D vec3d) {
        if (entity.cU() || entity.cT()) {
            double d0 = 0.08;
            final boolean flag = entity.dj().d <= 0.0;
            if (flag && entity.a(MobEffects.B)) {
                d0 = 0.01;
                entity.aa = 0.0f;
            }
            final Fluid fluid = entity.H.b_(entity.dg());
            if (entity.aT() && !entity.a(fluid)) {
                final double d2 = entity.dn();
                float f = entity.bU() ? 0.9f : 0.8f;
                float f2 = 0.02f;
                float f3 = (float)EnchantmentManager.f(entity);
                if (f3 > 3.0f) {
                    f3 = 3.0f;
                }
                if (!entity.ax()) {
                    f3 *= 0.5f;
                }
                if (f3 > 0.0f) {
                    f += (0.546f - f) * f3 / 3.0f;
                    f2 += (entity.eW() - f2) * f3 / 3.0f;
                }
                if (entity.a(MobEffects.D)) {
                    f = 0.96f;
                }
                entity.a(f2, vec3d);
                entity.a(EnumMoveType.a, entity.dj());
                Vec3D vec3d2 = entity.dj();
                if (entity.O && entity.z_()) {
                    vec3d2 = new Vec3D(vec3d2.c, 0.2, vec3d2.e);
                }
                entity.f(vec3d2.d((double)f, 0.8, (double)f));
                final Vec3D vec3d3 = entity.a(d0, flag, entity.dj());
                entity.f(vec3d3);
                if (entity.O && entity.g(vec3d3.c, vec3d3.d + 0.6 - entity.dn() + d2, vec3d3.e)) {
                    entity.o(vec3d3.c, 0.3, vec3d3.e);
                }
            }
            else if (entity.bg() && !entity.a(fluid)) {
                final double d2 = entity.dn();
                entity.a(0.02f, vec3d);
                entity.a(EnumMoveType.a, entity.dj());
                if (entity.b(TagsFluid.b) <= entity.db()) {
                    entity.f(entity.dj().d(0.5, 0.8, 0.5));
                    final Vec3D vec3 = entity.a(d0, flag, entity.dj());
                    entity.f(vec3);
                }
                else {
                    entity.f(entity.dj().a(0.5));
                }
                if (!entity.aP()) {
                    entity.f(entity.dj().b(0.0, -d0 / 4.0, 0.0));
                }
                final Vec3D vec3d4 = entity.dj();
                if (entity.O && entity.g(vec3d4.c, vec3d4.d + 0.6 - entity.dn() + d2, vec3d4.e)) {
                    entity.o(vec3d4.c, 0.3, vec3d4.e);
                }
            }
            else if (entity.fn()) {
                Vec3D vec3d5 = entity.dj();
                if (vec3d5.d > -0.5) {
                    entity.aa = 1.0f;
                }
                final Vec3D vec3d6 = entity.bC();
                final float f = entity.dy() * 0.017453292f;
                final double d3 = Math.sqrt(vec3d6.c * vec3d6.c + vec3d6.e * vec3d6.e);
                final double d4 = vec3d5.h();
                final double d5 = vec3d6.f();
                float f4 = MathHelper.b(f);
                f4 = (float)(f4 * f4 * Math.min(1.0, d5 / 0.4));
                vec3d5 = entity.dj().b(0.0, d0 * (-1.0 + f4 * 0.75), 0.0);
                if (vec3d5.d < 0.0 && d3 > 0.0) {
                    final double d6 = vec3d5.d * -0.1 * f4;
                    vec3d5 = vec3d5.b(vec3d6.c * d6 / d3, d6, vec3d6.e * d6 / d3);
                }
                if (f < 0.0f && d3 > 0.0) {
                    final double d6 = d4 * -MathHelper.a(f) * 0.04;
                    vec3d5 = vec3d5.b(-vec3d6.c * d6 / d3, d6 * 3.2, -vec3d6.e * d6 / d3);
                }
                if (d3 > 0.0) {
                    vec3d5 = vec3d5.b((vec3d6.c / d3 * d4 - vec3d5.c) * 0.1, 0.0, (vec3d6.e / d3 * d4 - vec3d5.e) * 0.1);
                }
                entity.f(vec3d5.d(0.99, 0.98, 0.99));
                entity.a(EnumMoveType.a, entity.dj());
                if (entity.O && !entity.H.B) {
                    final double d6 = entity.dj().h();
                    final double d7 = d4 - d6;
                    final float f5 = (float)(d7 * 10.0 - 3.0);
                    if (f5 > 0.0f) {
                        entity.a(entity.getFallDamageSound0((int)f5), 1.0f, 1.0f);
                        entity.a(entity.dG().l(), f5);
                    }
                }
                if (entity.ax() && !entity.H.B && entity.h(7) && !CraftEventFactory.callToggleGlideEvent(entity, false).isCancelled()) {
                    entity.b(7, false);
                }
            }
            else {
                final BlockPosition blockposition = BlockPosition.a(entity.dl(), entity.cD().b - 0.5, entity.dr());
                final float f6 = entity.H.a_(blockposition).b().i();
                final float f = entity.ax() ? (f6 * 0.91f) : 0.91f;
                final Vec3D vec3d7 = entity.a(vec3d, f6);
                double d8 = vec3d7.d;
                if (entity.a(MobEffects.y)) {
                    d8 += (0.05 * (entity.b(MobEffects.y).e() + 1) - vec3d7.d) * 0.2;
                    entity.aa = 0.0f;
                }
                else if (entity.H.B && !entity.H.D(blockposition)) {
                    if (entity.dn() > entity.H.v_()) {
                        d8 = -0.1;
                    }
                    else {
                        d8 = 0.0;
                    }
                }
                else if (!entity.aP()) {
                    d8 -= d0;
                }
                if (entity.ef()) {
                    entity.o(vec3d7.c, d8, vec3d7.e);
                }
                else {
                    entity.o(vec3d7.c * f, d8 * 0.98, vec3d7.e * f);
                }
            }
        }
        entity.q(entity instanceof EntityBird);
    }
    
    public static TreeMap<?, ?> getBehaviorMap(final EntityLiving entity) {
        try {
            return NMSImpl.BEHAVIOR_TREE_MAP.invoke(entity.dH());
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static <T extends net.minecraft.world.entity.Entity> EntityTypes<T> getEntityType(final Class<?> clazz) {
        return (EntityTypes<T>)NMSImpl.CITIZENS_ENTITY_TYPES.get(clazz);
    }
    
    public static net.minecraft.world.entity.Entity getHandle(final Entity entity) {
        if (!(entity instanceof CraftEntity)) {
            return null;
        }
        return ((CraftEntity)entity).getHandle();
    }
    
    private static EntityLiving getHandle(final LivingEntity entity) {
        return (EntityLiving)getHandle((Entity)entity);
    }
    
    private static EntityLiving getHandle(final Tameable entity) {
        return (EntityLiving)getHandle((Entity)entity);
    }
    
    public static NavigationAbstract getNavigation(final Entity entity) {
        final net.minecraft.world.entity.Entity handle = getHandle(entity);
        return (handle instanceof EntityInsentient) ? ((EntityInsentient)handle).G() : ((handle instanceof MobAI) ? ((MobAI)handle).getNavigation() : null);
    }
    
    private static PathEntity getPathEntity(final NavigationAbstract nav) {
        try {
            return (nav instanceof EntityNavigation) ? ((EntityNavigation)nav).getPathEntity() : NMSImpl.NAVIGATION_PATH.invoke(nav);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static List<Packet<?>> getPositionUpdate(final Entity from, final boolean position, Float bodyYaw, Float pitch, final Float headYaw) {
        final net.minecraft.world.entity.Entity handle = getHandle(from);
        if (bodyYaw == null) {
            bodyYaw = handle.dw();
        }
        if (pitch == null) {
            pitch = handle.dy();
        }
        final List<Packet<?>> toSend = Lists.newArrayList();
        if (position) {
            final PlayerChunkMap.EntityTracker entry = (PlayerChunkMap.EntityTracker)((WorldServer)handle.H).k().a.L.get(handle.af());
            VecDeltaCodec vdc = null;
            try {
                vdc = NMSImpl.POSITION_CODEC_GETTER.invoke(NMSImpl.SERVER_ENTITY_GETTER.invoke(entry));
            }
            catch (final Throwable e) {
                e.printStackTrace();
                return Collections.emptyList();
            }
            final Vec3D pos = handle.df();
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutRelEntityMoveLook(handle.af(), (short)vdc.a(pos), (short)vdc.b(pos), (short)vdc.c(pos), (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.N));
        }
        else {
            toSend.add((Packet<?>)new PacketPlayOutEntity.PacketPlayOutEntityLook(handle.af(), (byte)(bodyYaw * 256.0f / 360.0f), (byte)(pitch * 256.0f / 360.0f), handle.N));
        }
        if (headYaw != null) {
            toSend.add((Packet<?>)new PacketPlayOutEntityHeadRotation(handle, (byte)(headYaw * 256.0f / 360.0f)));
        }
        return toSend;
    }
    
    public static DataWatcherObject<Integer> getRabbitTypeField() {
        return NMSImpl.RABBIT_TYPE_DATAWATCHER;
    }
    
    public static EntitySize getSize(final net.minecraft.world.entity.Entity entity) {
        try {
            return NMSImpl.SIZE_FIELD_GETTER.invoke(entity);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static SoundEffect getSoundEffect(final NPC npc, final SoundEffect snd, final NPC.Metadata meta) {
        return (SoundEffect)((npc == null || !npc.data().has(meta)) ? snd : BuiltInRegistries.c.a(new MinecraftKey((String)npc.data().get(meta, (snd == null) ? "" : snd.toString()))));
    }
    
    public static void initNetworkManager(final NetworkManager network) {
        network.m = (Channel)new EmptyChannel(null);
        final SocketAddress socketAddress = new SocketAddress() {
            private static final long serialVersionUID = 8207338859896320185L;
        };
        network.n = socketAddress;
    }
    
    public static boolean isLeashed(final NPC npc, final Supplier<Boolean> isLeashed, final EntityInsentient entity) {
        return NMS.isLeashed(npc, isLeashed, () -> entity.a(true, false));
    }
    
    public static void minecartItemLogic(final EntityMinecartAbstract minecart) {
        final NPC npc = ((NPCHolder)minecart).getNPC();
        if (npc == null) {
            return;
        }
        final Material mat = Material.getMaterial((String)npc.data().get(NPC.Metadata.MINECART_ITEM, ""), false);
        final int data = npc.data().get(NPC.Metadata.MINECART_ITEM_DATA, 0);
        final int offset = npc.data().get(NPC.Metadata.MINECART_OFFSET, 0);
        minecart.a(mat != null);
        if (mat != null) {
            minecart.b(((net.minecraft.world.level.block.Block)BuiltInRegistries.f.a(mat.getId())).o());
        }
        minecart.l(offset);
    }
    
    public static boolean moveFish(final NPC npc, final EntityInsentient handle, final Vec3D vec3d) {
        if (npc == null) {
            return false;
        }
        if (!npc.useMinecraftAI() && handle.aT() && !npc.getNavigator().isNavigating()) {
            handle.a((handle instanceof EntityDolphin || handle instanceof Axolotl) ? handle.eW() : ((handle instanceof EntityTurtle) ? 0.1f : 0.01f), vec3d);
            handle.a(EnumMoveType.a, handle.dj());
            handle.f(handle.dj().a(0.9));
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
        if (goalSelectors == null) {
            return;
        }
        int i = 0;
        for (final PathfinderGoalSelector selector : goalSelectors) {
            try {
                final Collection<?> list = selector.b();
                list.clear();
                final Collection old = npc.data().get("selector" + i);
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
        ((EntityPlayer)getHandle((LivingEntity)player)).b.a((Packet)packet);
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
        final World world = location.getWorld();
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
            NMSImpl.ADVANCEMENTS_PLAYER_SETTER.invoke(getHandle((LivingEntity)entity), instance);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setAttribute(final EntityLiving entity, final AttributeBase attribute, final double value) {
        AttributeModifiable attr = entity.a(attribute);
        if (attr == null) {
            try {
                final AttributeProvider provider = NMSImpl.ATTRIBUTE_SUPPLIER.invoke(entity.eI());
                final Map<AttributeBase, AttributeModifiable> all = Maps.newHashMap(NMSImpl.ATTRIBUTE_PROVIDER_MAP.invoke(provider));
                all.put(attribute, new AttributeModifiable(attribute, att -> {
                    throw new UnsupportedOperationException("Tried to change value for default attribute instance FOLLOW_RANGE");
                }));
                NMSImpl.ATTRIBUTE_PROVIDER_MAP_SETTER.invoke(provider, ImmutableMap.copyOf((Map)all));
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            attr = entity.a(attribute);
        }
        attr.a(value);
    }
    
    public static void setBukkitEntity(final net.minecraft.world.entity.Entity entity, final CraftEntity bukkitEntity) {
        try {
            NMSImpl.BUKKITENTITY_FIELD_SETTER.invoke(entity, bukkitEntity);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setFallingBlockState(final EntityFallingBlock handle, final IBlockData state) {
        try {
            NMSImpl.FALLING_BLOCK_STATE_SETTER.invoke(handle, state);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setLife(final EntityFishingHook entity, final int life) {
        try {
            NMSImpl.FISHING_HOOK_LIFE.invoke(entity, life);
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
    
    public static void setSize(final net.minecraft.world.entity.Entity entity, final boolean justCreated) {
        try {
            final EntitySize entitysize = NMSImpl.SIZE_FIELD_GETTER.invoke(entity);
            final EntityPose entitypose = entity.al();
            final EntitySize entitysize2 = entity.a(entitypose);
            NMSImpl.SIZE_FIELD_SETTER.invoke(entity, entitysize2);
            NMSImpl.HEAD_HEIGHT.invoke(entity, NMSImpl.HEAD_HEIGHT_METHOD.invoke(entity, entitypose, entitysize2));
            if (entitysize2.a < entitysize.a) {}
            final AxisAlignedBB axisalignedbb = entity.cD();
            entity.a(new AxisAlignedBB(axisalignedbb.a, axisalignedbb.b, axisalignedbb.c, axisalignedbb.a + entitysize2.a, axisalignedbb.b + entitysize2.b, axisalignedbb.c + entitysize2.a));
            if (entitysize2.a > entitysize.a && !justCreated && !entity.H.B) {
                final float f = entitysize.a - entitysize2.a;
                entity.a(EnumMoveType.a, new Vec3D((double)f, 0.0, (double)f));
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static void setSize(final net.minecraft.world.entity.Entity entity, final EntitySize size) {
        try {
            NMSImpl.SIZE_FIELD_SETTER.invoke(entity, size);
            NMSImpl.HEAD_HEIGHT.invoke(entity, NMSImpl.HEAD_HEIGHT_METHOD.invoke(entity, entity.al(), entity.a(entity.al())));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static net.minecraft.world.entity.Entity teleportAcrossWorld(final net.minecraft.world.entity.Entity entity, final WorldServer worldserver, final Position location) {
        if (NMSImpl.FIND_DIMENSION_ENTRY_POINT == null || entity.dB()) {
            return null;
        }
        final NPC npc = ((NPCHolder)entity).getNPC();
        ShapeDetectorShape sds = null;
        try {
            ShapeDetectorShape invoke;
            if (location == null) {
                invoke = NMSImpl.FIND_DIMENSION_ENTRY_POINT.invoke(entity, worldserver);
            }
            else {
                final Vec3D vec3D;
                invoke = new ShapeDetectorShape(vec3D, Vec3D.b, entity.dw(), entity.dy(), worldserver, (CraftPortalEvent)null);
                vec3D = new Vec3D(location.a(), location.b(), location.c());
            }
            sds = invoke;
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        if (npc == null || sds == null) {
            return null;
        }
        npc.despawn(DespawnReason.PENDING_RESPAWN);
        npc.spawn(new Location((World)worldserver.getWorld(), sds.a.c, sds.a.d, sds.a.e, sds.c, sds.d));
        final net.minecraft.world.entity.Entity handle = ((CraftEntity)npc.getEntity()).getHandle();
        handle.f(sds.b);
        handle.aY = entity.aY;
        try {
            NMSImpl.PORTAL_ENTRANCE_POS_SETTER.invoke(handle, NMSImpl.PORTAL_ENTRANCE_POS_GETTER.invoke(entity));
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
        return handle;
    }
    
    public static void updateAI(final EntityLiving entity) {
        if (entity instanceof EntityInsentient) {
            final EntityInsentient handle = (EntityInsentient)entity;
            handle.I().a();
            handle.G().c();
            handle.D().a();
            handle.C().a();
            handle.E().b();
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
            restoreGoals(npc, entity.bN, entity.bO);
            if (npc.data().has("behavior-map")) {
                final TreeMap behavior = npc.data().get("behavior-map");
                getBehaviorMap((EntityLiving)entity).putAll(behavior);
                npc.data().remove("behavior-map");
            }
        }
        else {
            clearGoals(npc, entity.bN, entity.bO);
            final TreeMap behaviorMap = getBehaviorMap((EntityLiving)entity);
            if (behaviorMap.size() > 0) {
                npc.data().set("behavior-map", new TreeMap(behaviorMap));
                behaviorMap.clear();
            }
        }
    }
    
    static {
        ADVANCEMENTS_PLAYER_SETTER = NMS.getFirstFinalSetter(EntityPlayer.class, AdvancementDataPlayer.class);
        ATTRIBUTE_PROVIDER_MAP = NMS.getFirstGetter(AttributeProvider.class, Map.class);
        ATTRIBUTE_PROVIDER_MAP_SETTER = NMS.getFirstFinalSetter(AttributeProvider.class, Map.class);
        ATTRIBUTE_SUPPLIER = NMS.getFirstGetter(AttributeMapBase.class, AttributeProvider.class);
        BAD_CONTROLLER_LOOK = EnumSet.of(EntityType.POLAR_BEAR, EntityType.BEE, EntityType.SILVERFISH, EntityType.SHULKER, EntityType.ENDERMITE, EntityType.ENDER_DRAGON, EntityType.BAT, EntityType.SLIME, EntityType.DOLPHIN, EntityType.MAGMA_CUBE, EntityType.HORSE, EntityType.GHAST, EntityType.SHULKER, EntityType.PHANTOM);
        BEHAVIOR_TREE_MAP = NMS.getGetter(BehaviorController.class, "f");
        BUKKITENTITY_FIELD_SETTER = NMS.getSetter(net.minecraft.world.entity.Entity.class, "bukkitEntity");
        CHUNKMAP_UPDATE_PLAYER_STATUS = NMS.getMethodHandle(PlayerChunkMap.class, "a", true, EntityPlayer.class, Boolean.TYPE);
        CITIZENS_ENTITY_TYPES = Maps.newHashMap();
        CRAFT_BOSSBAR_HANDLE_FIELD = NMS.getFirstSetter(CraftBossBar.class, BossBattleServer.class);
        NMSImpl.ENDERDRAGON_CHECK_WALLS = NMS.getFirstMethodHandleWithReturnType(EntityEnderDragon.class, true, Boolean.TYPE, AxisAlignedBB.class);
        NMSImpl.ENDERMAN_CREEPY = null;
        ENTITY_FISH_NUM_IN_SCHOOL = NMS.getFirstSetter(EntityFishSchool.class, Integer.TYPE);
        FALLING_BLOCK_STATE_SETTER = NMS.getFirstSetter(EntityFallingBlock.class, IBlockData.class);
        FIND_DIMENSION_ENTRY_POINT = NMS.getFirstMethodHandleWithReturnType(net.minecraft.world.entity.Entity.class, true, ShapeDetectorShape.class, WorldServer.class);
        FISHING_HOOK_LIFE = NMS.getSetter(EntityFishingHook.class, "i");
        FLYING_MOVECONTROL_FLOAT_GETTER = NMS.getFirstGetter(ControllerMoveFlying.class, Boolean.TYPE);
        FLYING_MOVECONTROL_FLOAT_SETTER = NMS.getFirstSetter(ControllerMoveFlying.class, Boolean.TYPE);
        FROM_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        HEAD_HEIGHT = NMS.getSetter(net.minecraft.world.entity.Entity.class, "bf");
        HEAD_HEIGHT_METHOD = NMS.getFirstMethodHandle(net.minecraft.world.entity.Entity.class, true, EntityPose.class, EntitySize.class);
        JUMP_FIELD = NMS.getGetter(EntityLiving.class, "bi");
        LOOK_CONTROL_SETTER = NMS.getFirstSetter(EntityInsentient.class, ControllerLook.class);
        MAKE_REQUEST = NMS.getMethodHandle(YggdrasilAuthenticationService.class, "makeRequest", true, URL.class, Object.class, Class.class);
        NMSImpl.MOVE_CONTROLLER_OPERATION = NMS.getSetter(ControllerMove.class, "k");
        NAVIGATION_CREATE_PATHFINDER = NMS.getFirstMethodHandleWithReturnType(NavigationAbstract.class, true, Pathfinder.class, Integer.TYPE);
        NMSImpl.NAVIGATION_PATH = NMS.getFirstGetter(NavigationAbstract.class, PathEntity.class);
        NAVIGATION_PATHFINDER = NMS.getFirstFinalSetter(NavigationAbstract.class, Pathfinder.class);
        NAVIGATION_WORLD_FIELD = NMS.getFirstSetter(NavigationAbstract.class, net.minecraft.world.level.World.class);
        PACKET_CACHE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        PLAYER_CHUNK_MAP_VIEW_DISTANCE_GETTER = NMS.getFirstGetter(PlayerChunkMap.class, Integer.TYPE);
        PLAYER_CHUNK_MAP_VIEW_DISTANCE_SETTER = NMS.getFirstSetter(PlayerChunkMap.class, Integer.TYPE);
        PLAYER_INFO_ENTRIES_LIST = NMS.getFirstFinalSetter(ClientboundPlayerInfoUpdatePacket.class, List.class);
        PLAYERINFO_ENTRIES = NMSImpl.PLAYER_INFO_ENTRIES_LIST;
        NMSImpl.PORTAL_ENTRANCE_POS_GETTER = NMS.getGetter(net.minecraft.world.entity.Entity.class, "aw");
        NMSImpl.PORTAL_ENTRANCE_POS_SETTER = NMS.getSetter(net.minecraft.world.entity.Entity.class, "aw");
        POSITION_CODEC_GETTER = NMS.getFirstGetter(EntityTrackerEntry.class, VecDeltaCodec.class);
        PUFFERFISH_C = NMS.getSetter(EntityPufferFish.class, "bS");
        PUFFERFISH_D = NMS.getSetter(EntityPufferFish.class, "bT");
        NMSImpl.RABBIT_TYPE_DATAWATCHER = null;
        RANDOM = Util.getFastRandom();
        SERVER_ENTITY_GETTER = NMS.getFirstGetter(PlayerChunkMap.EntityTracker.class, EntityTrackerEntry.class);
        SIZE_FIELD_GETTER = NMS.getFirstGetter(net.minecraft.world.entity.Entity.class, EntitySize.class);
        SIZE_FIELD_SETTER = NMS.getFirstSetter(net.minecraft.world.entity.Entity.class, EntitySize.class);
        try {
            NMSImpl.ENTITY_REGISTRY = new CustomEntityRegistry((RegistryBlocks<EntityTypes<?>>)BuiltInRegistries.h);
            (NMSImpl.ENTITY_REGISTRY_SETTER = NMS.getFinalSetter(BuiltInRegistries.class, "h")).invoke(NMSImpl.ENTITY_REGISTRY);
        }
        catch (final Throwable e) {
            Messaging.logTr("citizens.nms-errors.getting-id-mapping", e.getMessage());
            e.printStackTrace();
        }
        try {
            NMSImpl.ENDERMAN_CREEPY = (DataWatcherObject<Boolean>)NMS.getField(EntityEnderman.class, "bU").get(null);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        try {
            NMSImpl.RABBIT_TYPE_DATAWATCHER = (DataWatcherObject<Integer>)NMS.getFirstStaticGetter(EntityRabbit.class, DataWatcherObject.class).invoke();
        }
        catch (final Throwable e) {
            e.printStackTrace();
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
    
    private static class MCTargetNavigator implements MCTargetStrategy.TargetNavigator
    {
        private final Entity entity;
        private final NavigationAbstract navigation;
        private final NavigatorParameters parameters;
        private final Entity target;
        
        private MCTargetNavigator(final Entity entity, final NavigationAbstract navigation, final Entity target, final NavigatorParameters parameters) {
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
            this.navigation.n();
        }
        
        @Override
        public void update() {
            this.navigation.c();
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
            final PathEntity path = getPathEntity(this.navigation);
            final int npoints = (path == null) ? 0 : path.e();
            return new Iterator<Vector>() {
                PathPoint curr = (npoints > 0) ? path.a(0) : null;
                int i = 0;
                
                @Override
                public boolean hasNext() {
                    return this.curr != null;
                }
                
                @Override
                public Vector next() {
                    final PathPoint old = this.curr;
                    this.curr = ((this.i + 1 < npoints) ? path.a(++this.i) : null);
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

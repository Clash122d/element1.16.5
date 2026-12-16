// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import java.util.Random;
import net.Zrips.CMILib.Attributes.Attribute;
import com.google.common.collect.Maps;
import java.util.Collections;
import net.minecraft.world.level.storage.loot.LootDataManager;
import com.google.gson.JsonElement;
import org.bukkit.NamespacedKey;
import com.google.gson.JsonObject;
import java.util.Set;
import java.util.Collection;
import net.minecraft.network.protocol.game.PacketPlayOutAdvancements;
import net.minecraft.advancements.AdvancementHolder;
import java.util.HashMap;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementRequirements;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.advancements.AdvancementDisplay;
import net.minecraft.advancements.AdvancementFrameType;
import java.util.HashSet;
import net.minecraft.resources.MinecraftKey;
import net.Zrips.CMILib.Advancements.CMIAdvancement;
import org.bukkit.Effect;
import net.Zrips.CMILib.Effects.CMIEffectManager;
import org.bukkit.Particle;
import net.Zrips.CMILib.Effects.CMIEffect;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.entity.EntityType;
import org.bukkit.Sound;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.minecraft.network.chat.IChatBaseComponent;
import net.Zrips.CMILib.RawMessages.RawMessage;
import java.util.List;
import java.util.Iterator;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.block.Block;
import com.mojang.authlib.properties.Property;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.inventory.meta.SkullMeta;
import java.util.Base64;
import org.bukkit.profile.PlayerTextures;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import org.bukkit.profile.PlayerProfile;
import net.minecraft.locale.LocaleLanguage;
import org.bukkit.Location;
import org.bukkit.Server;
import com.mojang.authlib.GameProfile;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.NBT.CMINBT;
import net.Zrips.CMILib.Container.CMIServerProperties;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.dedicated.PropertyManager;
import net.minecraft.stats.ServerStatisticManager;
import net.minecraft.stats.Statistic;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.dimension.DimensionManager;
import net.minecraft.server.level.WorldServer;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.ChatDeserializer;
import net.minecraft.server.AdvancementDataWorld;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.inventory.Containers;
import net.minecraft.world.inventory.Container;
import net.minecraft.network.protocol.game.PacketPlayOutWorldParticles;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import net.minecraft.network.protocol.game.PacketPlayOutSetSlot;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.server.MinecraftServer;
import org.bukkit.Bukkit;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.World;
import net.Zrips.CMILib.Version.Version;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.lang.reflect.Method;

public class Reflections
{
    private Class<?> CraftServerClass;
    private Class<?> CraftWorldClass;
    private Class<?> WorldServerClass;
    private Object CraftServer;
    private Class<?> CraftStatistic;
    private Class<?> Statistics;
    private Class<?> MinecraftServerClass;
    private Class<?> PropertyManagerClass;
    private Object MinecraftServer;
    private Class<?> ServerStatisticManager;
    private Class<?> CraftPlayer;
    private Class<?> CraftEntity;
    private Class<?> CEntity;
    private Class<?> nbtTagCompound;
    private Class<?> NBTBase;
    private Class<?> EntityLiving;
    private Class<?> BlockPosition;
    private Class<?> CraftBeehive;
    private Class<?> CraftNamespacedKey;
    private Class<?> Item;
    private Class<?> IStack;
    private Class<?> nmsChatSerializer;
    private Class<?> dimensionManager;
    private Class<?> CraftContainer;
    private Class<?> CraftContainers;
    private Class<?> PacketPlayOutOpenWindow;
    private Class<?> PacketPlayOutEntityTeleport;
    private Class<?> PacketPlayOutSpawnEntityLiving;
    private Class<?> PacketPlayOutEntityMetadata;
    private Class<?> PacketPlayOutSetSlot;
    private Class<?> DataWatcher;
    private Method sendPacket;
    private Class<?> PacketPlayOutWorldParticles;
    private Class<?> EnumParticle;
    private Class<?> ParticleParam;
    private Class<?> CraftParticle;
    private Class<?> AdvancementDataWorld;
    private Class<?> ChatDeserializer;
    private Class<?> SerializedAdvancement;
    private Class<?> LootDeserializationContext;
    private Class<?> world;
    private Object advancementRegistry;
    private CMILib plugin;
    private static final Map<Class<?>, Class<?>> CORRESPONDING_TYPES;
    private Method teleportMethod;
    private Constructor<?> teleportPacket;
    Constructor<?> effectConstructor;
    Method CraftParticleMethod;
    
    public Reflections(final CMILib plugin) {
        this.teleportMethod = null;
        this.teleportPacket = null;
        this.effectConstructor = null;
        this.CraftParticleMethod = null;
        this.plugin = plugin;
        this.initialize();
    }
    
    private void initialize() {
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            try {
                this.world = World.class;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                    this.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("b", Packet.class);
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
                    this.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("a", Packet.class);
                }
                else {
                    this.sendPacket = Class.forName("net.minecraft.server.network.PlayerConnection").getMethod("sendPacket", Packet.class);
                }
                this.CraftServerClass = getBukkitClass("CraftServer");
                this.CraftServer = this.CraftServerClass.cast(Bukkit.getServer());
                this.CraftWorldClass = getBukkitClass("CraftWorld");
                this.MinecraftServerClass = MinecraftServer.class;
                this.CraftBeehive = getBukkitClass("block.impl.CraftBeehive");
                this.CraftNamespacedKey = getBukkitClass("util.CraftNamespacedKey");
                this.PacketPlayOutEntityTeleport = PacketPlayOutEntityTeleport.class;
                if (Version.isCurrentEqualOrLower(Version.v1_18_R2)) {
                    this.PacketPlayOutSpawnEntityLiving = Class.forName("net.minecraft.network.protocol.game.PacketPlayOutSpawnEntityLiving");
                }
                else {
                    this.PacketPlayOutSpawnEntityLiving = PacketPlayOutSpawnEntity.class;
                }
                this.PacketPlayOutEntityMetadata = PacketPlayOutEntityMetadata.class;
                this.PacketPlayOutSetSlot = PacketPlayOutSetSlot.class;
                this.PacketPlayOutOpenWindow = PacketPlayOutOpenWindow.class;
                this.PacketPlayOutWorldParticles = PacketPlayOutWorldParticles.class;
                this.CraftContainer = Container.class;
                this.CraftContainers = Containers.class;
                this.DataWatcher = DataWatcher.class;
                this.AdvancementDataWorld = AdvancementDataWorld.class;
                this.ChatDeserializer = ChatDeserializer.class;
                this.SerializedAdvancement = Advancement.SerializedAdvancement.class;
                if (Version.isCurrentEqualOrLower(Version.v1_20_R2)) {
                    this.LootDeserializationContext = Class.forName("net.minecraft.advancements.critereon.LootDeserializationContext");
                }
                this.CraftParticle = getBukkitClass("CraftParticle");
                this.ParticleParam = ParticleParam.class;
                this.WorldServerClass = WorldServer.class;
                this.dimensionManager = DimensionManager.class;
                this.BlockPosition = BlockPosition.class;
                this.nmsChatSerializer = Class.forName("net.minecraft.network.chat.IChatBaseComponent$ChatSerializer");
                this.MinecraftServer = this.CraftServer.getClass().getMethod("getServer", (Class<?>[])new Class[0]).invoke(this.CraftServer, new Object[0]);
                this.CraftStatistic = getBukkitClass("CraftStatistic");
                this.CraftPlayer = getBukkitClass("entity.CraftPlayer");
                this.CraftEntity = getBukkitClass("entity.CraftEntity");
                this.Statistics = Statistic.class;
                this.ServerStatisticManager = ServerStatisticManager.class;
                this.PropertyManagerClass = PropertyManager.class;
                this.CEntity = Entity.class;
                this.nbtTagCompound = NBTTagCompound.class;
                this.NBTBase = NBTBase.class;
                this.EntityLiving = EntityLiving.class;
                this.Item = Item.class;
                this.IStack = ItemStack.class;
                String variable = "ax";
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R3)) {
                    variable = "aB";
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_19_R3)) {
                    variable = "az";
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
                    variable = "ay";
                }
                else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                    variable = "az";
                }
                else if (Version.isCurrentLower(Version.v1_18_R1)) {
                    variable = "getAdvancementData";
                }
                final Object advancementData = this.MinecraftServer.getClass().getMethod(variable, (Class<?>[])new Class[0]).invoke(this.MinecraftServer, new Object[0]);
                this.advancementRegistry = advancementData.getClass().getField("c").get(advancementData);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                this.CraftServerClass = getBukkitClass("CraftServer");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftWorldClass = getBukkitClass("CraftWorld");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftBeehive = getBukkitClass("block.impl.CraftBeehive");
            }
            catch (final Throwable t) {}
            try {
                this.PacketPlayOutWorldParticles = this.getMinecraftClass("PacketPlayOutWorldParticles");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftNamespacedKey = getBukkitClass("util.CraftNamespacedKey");
            }
            catch (final Throwable t2) {}
            try {
                this.CraftContainer = this.getMinecraftClass("Container");
            }
            catch (final Throwable t3) {}
            try {
                this.AdvancementDataWorld = this.getMinecraftClass("AdvancementDataWorld");
            }
            catch (final Throwable t4) {}
            try {
                this.ChatDeserializer = this.getMinecraftClass("ChatDeserializer");
            }
            catch (final Throwable t5) {}
            try {
                this.SerializedAdvancement = this.getMinecraftClass("Advancement$SerializedAdvancement");
            }
            catch (final Throwable t6) {}
            try {
                this.LootDeserializationContext = this.getMinecraftClass("LootDeserializationContext");
            }
            catch (final Throwable t7) {}
            try {
                this.CraftContainers = this.getMinecraftClass("Containers");
            }
            catch (final Throwable t8) {}
            try {
                if (Version.isCurrentEqualOrLower(Version.v1_12_R1)) {
                    this.EnumParticle = this.getMinecraftClass("EnumParticle");
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            if (Version.isCurrentHigher(Version.v1_12_R1)) {
                try {
                    this.CraftParticle = getBukkitClass("CraftParticle");
                }
                catch (final Throwable t9) {}
                try {
                    this.ParticleParam = this.getMinecraftClass("ParticleParam");
                }
                catch (final Throwable t10) {}
            }
            try {
                this.PacketPlayOutEntityTeleport = this.getMinecraftClass("PacketPlayOutEntityTeleport");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.PacketPlayOutSpawnEntityLiving = this.getMinecraftClass("PacketPlayOutSpawnEntityLiving");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.DataWatcher = this.getMinecraftClass("DataWatcher");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.PacketPlayOutEntityMetadata = this.getMinecraftClass("PacketPlayOutEntityMetadata");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.PacketPlayOutSetSlot = this.getMinecraftClass("PacketPlayOutSetSlot");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.PacketPlayOutOpenWindow = this.getMinecraftClass("PacketPlayOutOpenWindow");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.WorldServerClass = this.getMinecraftClass("WorldServer");
            }
            catch (final Throwable t11) {}
            try {
                this.dimensionManager = this.getMinecraftClass("DimensionManager");
            }
            catch (final Throwable t12) {}
            try {
                this.BlockPosition = this.getMinecraftClass("BlockPosition");
            }
            catch (final Throwable t13) {}
            try {
                this.CraftServer = this.CraftServerClass.cast(Bukkit.getServer());
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.MinecraftServerClass = this.getMinecraftClass("MinecraftServer");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                if (!Version.isCurrentHigher(Version.v1_8_R2)) {
                    this.nmsChatSerializer = this.getMinecraftClass("ChatSerializer");
                }
                else {
                    this.nmsChatSerializer = this.getMinecraftClass("IChatBaseComponent$ChatSerializer");
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.MinecraftServer = this.CraftServer.getClass().getMethod("getServer", (Class<?>[])new Class[0]).invoke(this.CraftServer, new Object[0]);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftStatistic = getBukkitClass("CraftStatistic");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.Statistics = this.getMinecraftClass("Statistic");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.ServerStatisticManager = this.getMinecraftClass("ServerStatisticManager");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.PropertyManagerClass = this.getMinecraftClass("PropertyManager");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftPlayer = getBukkitClass("entity.CraftPlayer");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CraftEntity = getBukkitClass("entity.CraftEntity");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.CEntity = this.getMinecraftClass("Entity");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.nbtTagCompound = this.getMinecraftClass("NBTTagCompound");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.NBTBase = this.getMinecraftClass("NBTBase");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.EntityLiving = this.getMinecraftClass("EntityLiving");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.Item = this.getMinecraftClass("Item");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            try {
                this.IStack = this.getMinecraftClass("ItemStack");
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    public String serializeText(final String text) {
        try {
            final Object serialized = this.nmsChatSerializer.getMethod("a", String.class).invoke(null, CMIChatColor.translate(text));
            return (String)serialized.getClass().getMethod("e", (Class<?>[])new Class[0]).invoke(serialized, new Object[0]);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            return text;
        }
    }
    
    public Object textToIChatBaseComponent(final String text) {
        try {
            return this.nmsChatSerializer.getMethod("a", String.class).invoke(null, CMIChatColor.translate(text));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return text;
        }
    }
    
    public int getCurrentTick() {
        try {
            return this.MinecraftServer.getClass().getField("currentTick").getInt(this.CraftServer);
        }
        catch (final IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
            e.printStackTrace();
            return (int)(System.currentTimeMillis() / 50L);
        }
    }
    
    public Object getItemInfo(final int id, final String fieldName) {
        try {
            final Field field = this.getMinecraftClass("Block").getDeclaredField(fieldName);
            field.setAccessible(true);
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R2)) {
                final Method method = this.getMinecraftClass("Block").getDeclaredMethod("getByCombinedId", Integer.TYPE);
                Object res = method.invoke(this.getMinecraftClass("Block"), id);
                res = res.getClass().getMethod("getBlock", (Class<?>[])new Class[0]).invoke(res, new Object[0]);
                return field.get(res);
            }
            final Method method = this.getMinecraftClass("Block").getDeclaredMethod("getById", Integer.TYPE);
            Object res = method.invoke(this.getMinecraftClass("Block"), id);
            return field.get(res);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Class<?> getBukkitClass(final String nmsClassString) {
        try {
            return Class.forName("org.bukkit.craftbukkit." + Version.getCurrent().toString() + "." + nmsClassString);
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public Class<?> getMinecraftClass(final String nmsClassString) {
        try {
            return Class.forName("net.minecraft.server." + Version.getCurrent().toString() + "." + nmsClassString);
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public void setServerProperties(final CMIServerProperties setting, final Object value, final boolean save) {
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            try {
                Object field1 = null;
                if (Version.isCurrentEqualOrHigher(Version.v1_20_R3)) {
                    field1 = this.MinecraftServer.getClass().getField("s").get(this.MinecraftServer);
                }
                else {
                    field1 = this.MinecraftServer.getClass().getField("u").get(this.MinecraftServer);
                }
                final Object prop = field1.getClass().getMethod("a", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("Z").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("u").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("a", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("Y").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("u").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("a", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("X").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R2)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("y").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("a", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("Y").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("z").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("a", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("Y").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("x").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("getProperties", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("X").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("save", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
            try {
                final Object field1 = this.MinecraftServer.getClass().getField("propertyManager").get(this.MinecraftServer);
                final Object prop = field1.getClass().getMethod("getProperties", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                final Object field2 = prop.getClass().getField("properties").get(prop);
                final Method setPropertyMethod = field2.getClass().getDeclaredMethod("setProperty", String.class, String.class);
                setPropertyMethod.invoke(field2, setting.getPath(), String.valueOf(value));
                if (save) {
                    field1.getClass().getMethod("save", (Class<?>[])new Class[0]).invoke(field1, new Object[0]);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        try {
            final Method getServerMethod = this.MinecraftServerClass.getDeclaredMethod("getServer", (Class<?>[])new Class[0]);
            final Method getPropertyManagerMethod = this.MinecraftServerClass.getDeclaredMethod("getPropertyManager", (Class<?>[])new Class[0]);
            final Method setPropertyMethod2 = this.PropertyManagerClass.getDeclaredMethod("setProperty", String.class, Object.class);
            final Method savePropertiesFileMethod = this.PropertyManagerClass.getDeclaredMethod("savePropertiesFile", (Class<?>[])new Class[0]);
            final Object manager = getPropertyManagerMethod.invoke(getServerMethod.invoke(null, new Object[0]), new Object[0]);
            setPropertyMethod2.invoke(manager, setting.getPath(), value);
            if (save) {
                savePropertiesFileMethod.invoke(manager, new Object[0]);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public boolean isNbtSimilar(final org.bukkit.inventory.ItemStack is, final org.bukkit.inventory.ItemStack is2) {
        return CMINBT.isNBTSimilar(is, is2);
    }
    
    public GameProfile getProfile(final Player player) {
        final Object craftPlayer = this.CraftPlayer.cast(player);
        try {
            final Method method = this.CraftPlayer.getMethod("getProfile", (Class<?>[])new Class[0]);
            final Object profile = method.invoke(craftPlayer, new Object[0]);
            return (GameProfile)profile;
        }
        catch (final NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getCraftPlayer(final Player player) {
        try {
            return this.CraftPlayer.cast(player);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getPlayerHandle(final Player player) {
        Object handle = null;
        try {
            handle = player.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(player, new Object[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return handle;
    }
    
    public Object getEntityHandle(final org.bukkit.entity.Entity ent) {
        Object handle = null;
        try {
            handle = this.CraftEntity.cast(ent).getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(this.CraftEntity.cast(ent), new Object[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return handle;
    }
    
    public Object getPlayerConnection(final Player player) {
        Object connection = null;
        try {
            final Object handle = this.getPlayerHandle(player);
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                connection = handle.getClass().getField("c").get(handle);
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                connection = handle.getClass().getField("b").get(handle);
            }
            else {
                connection = handle.getClass().getField("playerConnection").get(handle);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    public Object getDimensionManager(final org.bukkit.World world) {
        Object dm = null;
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
                switch (world.getEnvironment()) {
                    case NETHER: {
                        return this.dimensionManager.getField("NETHER").get(this.dimensionManager);
                    }
                    case NORMAL: {
                        return this.dimensionManager.getField("OVERWORLD").get(this.dimensionManager);
                    }
                    case THE_END: {
                        return this.dimensionManager.getField("NETHER").get(this.dimensionManager);
                    }
                }
            }
            final Object worldServer = this.getCraftWorld(world).getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(this.getCraftWorld(world), new Object[0]);
            dm = worldServer.getClass().getField(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "G" : "dimension").get(worldServer);
        }
        catch (final Throwable t) {}
        return dm;
    }
    
    public String getServerName() {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R2)) {
            final Server srv = Bukkit.getServer();
            try {
                final Object res = srv.getClass().getMethod("getServerName", (Class<?>[])new Class[0]).invoke(srv, new Object[0]);
                return (String)res;
            }
            catch (final Throwable e) {
                e.printStackTrace();
                return Bukkit.getName();
            }
        }
        try {
            final Object worldServer = this.getCraftWorld(Bukkit.getWorlds().get(0));
            return (String)worldServer.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(worldServer, new Object[0]);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
            return Bukkit.getName();
        }
    }
    
    public Object getCraftWorld(final org.bukkit.World world) {
        return this.CraftWorldClass.cast(world);
    }
    
    public Object getWorldServer(final org.bukkit.World world) {
        final Object obj = this.getCraftWorld(world);
        try {
            return this.WorldServerClass.cast(obj.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(obj, new Object[0]));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getMineCraftWorld(final org.bukkit.World world) {
        final Object obj = this.getCraftWorld(world);
        try {
            final Object handle = this.WorldServerClass.cast(obj.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(obj, new Object[0]));
            return this.world.cast(handle.getClass().getMethod("getMinecraftWorld", (Class<?>[])new Class[0]).invoke(handle, new Object[0]));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private Object getBlockPosition(final Location loc) {
        try {
            final Constructor<?> constructor = this.BlockPosition.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE);
            return constructor.newInstance(loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getTileEntityAt(final Location loc) {
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R2)) {
                try {
                    final Object ncw = this.getWorldServer(loc.getWorld());
                    final Method meth = ncw.getClass().getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "c_" : "getTileEntity", this.BlockPosition);
                    final Object res = meth.invoke(ncw, this.getBlockPosition(loc));
                    return res;
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
            final Object cw = this.getCraftWorld(loc.getWorld());
            final Method meth = cw.getClass().getMethod("getTileEntityAt", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Object res = meth.invoke(cw, loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
            return res;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void sendPlayerPacket(final Player player, final Object packet) throws Exception {
        this.sendPacket(this.getPlayerConnection(player), packet);
    }
    
    public void sendPacket(final Object connection, final Object packet) {
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                this.sendPacket.invoke(connection, packet);
            }
            else {
                connection.getClass().getMethod("sendPacket", this.getClass("{nms}.Packet")).invoke(connection, packet);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public String toJson(final org.bukkit.inventory.ItemStack item) {
        return CMINBT.toJson(item);
    }
    
    public String getItemMinecraftName(final org.bukkit.inventory.ItemStack item) {
        try {
            final Object nmsStack = this.asNMSCopy(item);
            if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                final Field field = this.Item.getField("REGISTRY");
                final Object reg = field.get(field);
                final Method meth = reg.getClass().getMethod("b", Object.class);
                meth.setAccessible(true);
                final Method secmeth = nmsStack.getClass().getMethod("getItem", (Class<?>[])new Class[0]);
                final Object res2 = secmeth.invoke(nmsStack, new Object[0]);
                final Object res3 = meth.invoke(reg, res2);
                return res3.toString();
            }
            final Object pre = nmsStack.getClass().getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "c" : "getItem", (Class<?>[])new Class[0]).invoke(nmsStack, new Object[0]);
            final Object n = pre.getClass().getMethod(Version.isCurrentEqualOrHigher(Version.v1_18_R1) ? "a" : "getName", (Class<?>[])new Class[0]).invoke(pre, new Object[0]);
            Class<?> ll = null;
            if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
                ll = LocaleLanguage.class;
            }
            else {
                ll = Class.forName("net.minecraft.server." + Version.getCurrent() + ".LocaleLanguage");
            }
            final Object lla = ll.getMethod("a", (Class<?>[])new Class[0]).invoke(ll, new Object[0]);
            if (Version.isCurrentEqualOrHigher(Version.v1_16_R1)) {
                final Method method = lla.getClass().getMethod("a", String.class);
                method.setAccessible(true);
                return (String)method.invoke(lla, n);
            }
            return (String)lla.getClass().getMethod("a", String.class).invoke(lla, n);
        }
        catch (final Throwable e) {
            return null;
        }
    }
    
    public void updateItemWithPacket(final Player player, final org.bukkit.inventory.ItemStack item, final int slot) {
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
            try {
                final Constructor<?> packet = this.PacketPlayOutSetSlot.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, this.IStack);
                final Object newPack = packet.newInstance(this.getActiveContainerId(player), this.getActiveContainerStateId(player), slot, CMINBT.asNMSCopy(item));
                this.sendPlayerPacket(player, newPack);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            return;
        }
        try {
            final Constructor<?> packet = this.PacketPlayOutSetSlot.getConstructor(Integer.TYPE, Integer.TYPE, this.IStack);
            final Object newPack = packet.newInstance(this.getActiveContainerId(player), slot, CMINBT.asNMSCopy(item));
            this.sendPlayerPacket(player, newPack);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public org.bukkit.inventory.ItemStack setTag(final org.bukkit.inventory.ItemStack item, final Object tag) {
        return CMINBT.setTag(item, tag);
    }
    
    @Deprecated
    public Object getNbt(final org.bukkit.entity.Entity entity) {
        return CMINBT.getNbt(entity);
    }
    
    @Deprecated
    public Object getNbt(final org.bukkit.inventory.ItemStack item) {
        return CMINBT.getNbt(item);
    }
    
    private static PlayerProfile getProfile(final String url) {
        final PlayerProfile profile = Bukkit.createPlayerProfile(UUID.nameUUIDFromBytes(url.getBytes()));
        final PlayerTextures textures = profile.getTextures();
        try {
            textures.setSkin(new URL(url));
        }
        catch (final MalformedURLException exception) {
            throw new RuntimeException("Invalid URL", exception);
        }
        profile.setTextures(textures);
        return profile;
    }
    
    public org.bukkit.inventory.ItemStack setSkullTexture(org.bukkit.inventory.ItemStack item, final String customProfileName, final String texture) {
        if (item == null) {
            return null;
        }
        try {
            GameProfile prof = null;
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                final String decodedString = new String(Base64.getMimeDecoder().decode(texture)).replace("\n", "").replace(" ", "");
                if (decodedString.contains("url\":\"")) {
                    final SkullMeta meta = (SkullMeta)item.getItemMeta();
                    meta.setOwnerProfile(getProfile(decodedString.split("url\":\"", 2)[1].split("\"", 2)[0]));
                    if (CMILibConfig.playerNameForItemStack && customProfileName != null && !customProfileName.isEmpty() && !customProfileName.contains(" ") && !customProfileName.contains("-")) {
                        meta.setDisplayName(LC.info_playerHeadName.get("[playerName]", customProfileName));
                    }
                    item.setItemMeta((ItemMeta)meta);
                }
                return item;
            }
            prof = new GameProfile(UUID.nameUUIDFromBytes(texture.getBytes()), (String)null);
            prof.getProperties().removeAll((Object)"textures");
            prof.getProperties().put((Object)"textures", (Object)new Property("textures", texture));
            final SkullMeta headMeta = (SkullMeta)item.getItemMeta();
            Field profileField = null;
            try {
                profileField = headMeta.getClass().getDeclaredField("profile");
            }
            catch (final NoSuchFieldException | SecurityException e) {
                e.printStackTrace();
            }
            if (profileField != null) {
                profileField.setAccessible(true);
                try {
                    profileField.set(headMeta, prof);
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            if (CMILibConfig.playerNameForItemStack && customProfileName != null && !customProfileName.isEmpty() && !customProfileName.contains(" ") && !customProfileName.contains("-")) {
                headMeta.setDisplayName(LC.info_playerHeadName.get("[playerName]", customProfileName));
            }
            item.setItemMeta((ItemMeta)headMeta);
            try {
                final byte[] decodedBytes = Base64.getMimeDecoder().decode(texture);
                final String decodedString2 = new String(decodedBytes);
                if (decodedString2.contains("profileName\" : \"")) {
                    final String name = decodedString2.split("profileName\" : \"", 2)[1].split("\"", 2)[0];
                    item = (org.bukkit.inventory.ItemStack)new CMINBT(item).setString("SkullOwner.Name", name);
                }
            }
            catch (final Throwable t) {}
            final Object i = new CMINBT(item).setString("Id", UUID.nameUUIDFromBytes(texture.getBytes()).toString());
            return (i == null) ? null : ((org.bukkit.inventory.ItemStack)i);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
            return item;
        }
    }
    
    @Deprecated
    public Object getNbt(final Block block) {
        return CMINBT.getNbt(block);
    }
    
    public void updateTileEntity(final Location loadValue, final Object tag) {
        if (tag == null) {
            return;
        }
        try {
            final Object ent = this.getTileEntityAt(loadValue);
            String ff = "load";
            switch (Version.getCurrent()) {
                case v1_10_R1:
                case v1_9_R1:
                case v1_9_R2:
                case v1_8_R1:
                case v1_8_R3:
                case v1_8_R2:
                case v1_11_R1: {
                    ff = "a";
                    break;
                }
                case v1_12_R1: {
                    ff = "load";
                    break;
                }
                case v1_13_R2:
                case v1_13_R1: {
                    ff = "create";
                    break;
                }
                case v1_7_R1:
                case v1_7_R2:
                case v1_7_R3:
                case v1_7_R4: {
                    ff = "a";
                    break;
                }
            }
            final Method meth = ent.getClass().getMethod(ff, this.nbtTagCompound);
            meth.invoke(ent, tag);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public Object asNMSCopy(final org.bukkit.inventory.ItemStack item) {
        return CMINBT.asNMSCopy(item);
    }
    
    @Deprecated
    public Object asBukkitCopy(final Object item) {
        return CMINBT.asBukkitCopy(item);
    }
    
    public Object getCraftServer() {
        return this.CraftServer;
    }
    
    public org.bukkit.inventory.ItemStack getItemInMainHand(final Player player) {
        if (player == null) {
            return null;
        }
        if (Version.isCurrentHigher(Version.v1_8_R3)) {
            return player.getInventory().getItemInMainHand();
        }
        return player.getItemInHand();
    }
    
    public void setItemInMainHand(final Player player, final org.bukkit.inventory.ItemStack item) {
        if (player == null) {
            return;
        }
        if (Version.isCurrentHigher(Version.v1_8_R3)) {
            player.getInventory().setItemInMainHand(item);
        }
        else {
            player.setItemInHand(item);
        }
    }
    
    public void setItemInOffHand(final Player player, final org.bukkit.inventory.ItemStack item) {
        if (player == null) {
            return;
        }
        if (Version.isCurrentHigher(Version.v1_8_R3)) {
            player.getInventory().setItemInOffHand(item);
        }
    }
    
    public org.bukkit.inventory.ItemStack getItemInOffHand(final Player player) {
        if (player == null) {
            return null;
        }
        if (Version.isCurrentLower(Version.v1_9_R1)) {
            return null;
        }
        return player.getInventory().getItemInOffHand();
    }
    
    public Class<?> getClass(final String classname) {
        try {
            final String version = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
            final String path = classname.replace("{nms}", "net.minecraft.server." + version).replace("{nm}", "net.minecraft." + version).replace("{cb}", "org.bukkit.craftbukkit.." + version);
            return Class.forName(path);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    public Object getNmsPlayer(final Player p) throws Exception {
        final Method getHandle = p.getClass().getMethod("getHandle", (Class<?>[])new Class[0]);
        return getHandle.invoke(p, new Object[0]);
    }
    
    public Object getNmsScoreboard(final Scoreboard s) throws Exception {
        final Method getHandle = s.getClass().getMethod("getHandle", (Class<?>[])new Class[0]);
        return getHandle.invoke(s, new Object[0]);
    }
    
    public Object getFieldValue(final Object instance, final String fieldName) throws Exception {
        final Field field = instance.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(instance);
    }
    
    public <T> T getFieldValue(final Field field, final Object obj) {
        try {
            return (T)field.get(obj);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Field getField(final Class<?> clazz, final String fieldName) throws Exception {
        final Field field = clazz.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field;
    }
    
    public void setValue(final Object instance, final String field, final Object value) {
        try {
            final Field f = instance.getClass().getDeclaredField(field);
            f.setAccessible(true);
            f.set(instance, value);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    public void sendAllPacket(final Object packet) throws Exception {
        for (final Player p : Bukkit.getOnlinePlayers()) {
            final Object nmsPlayer = this.getNmsPlayer(p);
            final Object connection = nmsPlayer.getClass().getField("playerConnection").get(nmsPlayer);
            if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                this.sendPacket.invoke(connection, packet);
            }
            else {
                connection.getClass().getMethod("sendPacket", this.getClass("{nms}.Packet")).invoke(connection, packet);
            }
        }
    }
    
    public void sendListPacket(final List<String> players, final Object packet) {
        try {
            for (final String name : players) {
                final Object nmsPlayer = this.getNmsPlayer(Bukkit.getPlayer(name));
                final Object connection = nmsPlayer.getClass().getField("playerConnection").get(nmsPlayer);
                if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                    this.sendPacket.invoke(connection, packet);
                }
                else {
                    connection.getClass().getMethod("sendPacket", this.getClass("{nms}.Packet")).invoke(connection, packet);
                }
            }
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
    
    public Class<?> getPrimitiveType(final Class<?> Class) {
        return Reflections.CORRESPONDING_TYPES.containsKey(Class) ? Reflections.CORRESPONDING_TYPES.get(Class) : Class;
    }
    
    public Method getMethod(final String MethodName, final Class<?> Class, final Class<?>... Parameters) {
        final Class<?>[] T = this.toPrimitiveTypeArray(Parameters);
        for (final Method M : Class.getMethods()) {
            if (M.getName().equals(MethodName) && this.equalsTypeArray(this.toPrimitiveTypeArray(M.getParameterTypes()), T)) {
                return M;
            }
        }
        return null;
    }
    
    public boolean equalsTypeArray(final Class<?>[] Value1, final Class<?>[] Value2) {
        if (Value1.length != Value2.length) {
            return false;
        }
        for (int i = 0; i < Value1.length; ++i) {
            if (!Value1[i].equals(Value2[i]) && !Value1[i].isAssignableFrom(Value2[i])) {
                return false;
            }
        }
        return true;
    }
    
    public Class<?>[] toPrimitiveTypeArray(final Class<?>[] Classes) {
        final int L = (Classes != null) ? Classes.length : 0;
        final Class<?>[] T = new Class[L];
        for (int i = 0; i < L; ++i) {
            if (Classes != null) {
                T[i] = this.getPrimitiveType(Classes[i]);
            }
        }
        return T;
    }
    
    public Object invokeMethod(final String MethodName, final Object Parameter) {
        try {
            return this.getMethod(MethodName, Parameter.getClass(), (Class<?>[])new Class[0]).invoke(Parameter, new Object[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Object getPlayerField(final Player Player, final String Field) {
        try {
            final Object P = Player.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(Player, new Object[0]);
            return P.getClass().getField(Field).get(P);
        }
        catch (final Error | Exception e) {
            return null;
        }
    }
    
    private Integer getActiveContainerStateId(final Player player) {
        try {
            return this.getActiveContainerStateId(this.CraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(player, new Object[0]));
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private Integer getActiveContainerStateId(final Object entityplayer) {
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                try {
                    final Field field = entityplayer.getClass().getField("bU");
                    final Object container = this.CraftContainer.cast(field.get(entityplayer));
                    final Method field2 = container.getClass().getMethod("j", (Class<?>[])new Class[0]);
                    final Object ids = field2.invoke(container, new Object[0]);
                    return (int)ids;
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public Integer getActiveContainerId(final Player player) {
        try {
            return this.getActiveContainerId(this.CraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(player, new Object[0]));
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private Integer getActiveContainerId(final Object entityplayer) {
        String activeContainer = "activeContainer";
        String windowId = "windowId";
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                windowId = "j";
            }
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
                activeContainer = "bS";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
                activeContainer = "bR";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_19_R3)) {
                activeContainer = "bP";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                activeContainer = "bU";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_18_R2)) {
                activeContainer = "bV";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
                activeContainer = "bW";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                activeContainer = "bV";
            }
            final Object container = this.CraftContainer.cast(entityplayer.getClass().getField(activeContainer).get(entityplayer));
            return (int)container.getClass().getField(windowId).get(container);
        }
        catch (final Throwable e) {
            if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                e.printStackTrace();
            }
            return null;
        }
    }
    
    private Object getContainer(final String name) {
        try {
            final Field field = this.CraftContainers.getDeclaredField(name);
            return field.get(this.CraftContainers);
        }
        catch (final IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void updateInventoryTitle(final Player p, String title) {
        if (Version.isCurrentEqualOrHigher(Version.v1_16_R1)) {
            if (CMIChatColor.stripColor(title).length() > 64) {
                title = title.substring(0, 63) + "~";
            }
        }
        else if (title.length() > 32) {
            title = title.substring(0, 31) + "~";
        }
        try {
            if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
                final Object entityplayer = this.CraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(p, new Object[0]);
                Object s = null;
                if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                    switch (p.getOpenInventory().getTopInventory().getSize()) {
                        case 9: {
                            s = this.getContainer("a");
                            break;
                        }
                        case 18: {
                            s = this.getContainer("b");
                            break;
                        }
                        case 27: {
                            s = this.getContainer("c");
                            break;
                        }
                        case 36: {
                            s = this.getContainer("d");
                            break;
                        }
                        case 45: {
                            s = this.getContainer("e");
                            break;
                        }
                        case 54: {
                            s = this.getContainer("f");
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                }
                else {
                    switch (p.getOpenInventory().getTopInventory().getSize()) {
                        case 9: {
                            s = this.getContainer("GENERIC_9X1");
                            break;
                        }
                        case 18: {
                            s = this.getContainer("GENERIC_9X2");
                            break;
                        }
                        case 27: {
                            s = this.getContainer("GENERIC_9X3");
                            break;
                        }
                        case 36: {
                            s = this.getContainer("GENERIC_9X4");
                            break;
                        }
                        case 45: {
                            s = this.getContainer("GENERIC_9X5");
                            break;
                        }
                        case 54: {
                            s = this.getContainer("GENERIC_9X6");
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                }
                if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
                    final RawMessage rm = new RawMessage();
                    rm.addText(title);
                    final Constructor<?> packet = this.PacketPlayOutOpenWindow.getConstructor(Integer.TYPE, this.CraftContainers, IChatBaseComponent.class);
                    final Object newPack = packet.newInstance(this.getActiveContainerId(entityplayer), s, this.textToIChatBaseComponent(rm.getRaw()));
                    this.sendPlayerPacket(p, newPack);
                    p.updateInventory();
                }
                else {
                    final RawMessage rm = new RawMessage();
                    rm.addText(title);
                    final Constructor<?> packet = this.PacketPlayOutOpenWindow.getConstructor(Integer.TYPE, this.CraftContainers, this.getMinecraftClass("IChatBaseComponent"));
                    final Object newPack = packet.newInstance(this.getActiveContainerId(entityplayer), s, this.textToIChatBaseComponent(rm.getRaw()));
                    this.sendPlayerPacket(p, newPack);
                    final Field field = entityplayer.getClass().getField("activeContainer");
                    final Object container = this.CraftContainer.cast(field.get(entityplayer));
                    final Method meth = entityplayer.getClass().getMethod("updateInventory", this.CraftContainer);
                    meth.invoke(entityplayer, container);
                }
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_8_R2)) {
                final Object entityplayer = this.CraftPlayer.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(p, new Object[0]);
                final RawMessage rm2 = new RawMessage();
                rm2.addText(title);
                final Constructor<?> packet2 = this.PacketPlayOutOpenWindow.getConstructor(Integer.TYPE, String.class, this.getMinecraftClass("IChatBaseComponent"), Integer.TYPE);
                final Object newPack2 = packet2.newInstance(this.getActiveContainerId(entityplayer), "minecraft:chest", this.textToIChatBaseComponent(rm2.getRaw()), p.getOpenInventory().getTopInventory().getSize());
                this.sendPlayerPacket(p, newPack2);
                final Field field2 = entityplayer.getClass().getField("activeContainer");
                final Object container2 = this.CraftContainer.cast(field2.get(entityplayer));
                final Method meth2 = entityplayer.getClass().getMethod("updateInventory", this.CraftContainer);
                meth2.invoke(entityplayer, container2);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @Deprecated
    public org.bukkit.inventory.ItemStack HideFlag(final org.bukkit.inventory.ItemStack item, final int state) {
        return CMINBT.HideFlag(item, state);
    }
    
    public void superficialEntityTeleport(final Player player, final Object entity, final Location targetLoc) {
        try {
            if (entity == null || !this.CEntity.isInstance(entity)) {
                return;
            }
            final Object centity = this.CEntity.cast(entity);
            if (this.teleportMethod == null) {
                if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
                    this.teleportMethod = centity.getClass().getMethod("a", Double.TYPE, Double.TYPE, Double.TYPE);
                }
                else {
                    this.teleportMethod = centity.getClass().getMethod("setPosition", Double.TYPE, Double.TYPE, Double.TYPE);
                }
            }
            this.teleportMethod.invoke(centity, targetLoc.getX(), targetLoc.getY(), targetLoc.getZ());
            if (this.teleportPacket == null) {
                this.teleportPacket = this.PacketPlayOutEntityTeleport.getConstructor(this.CEntity);
            }
            final Object packet = this.teleportPacket.newInstance(centity);
            try {
                this.setValue(packet, "e", (byte)((int)targetLoc.getYaw() * 256.0f / 360.0f));
                this.setValue(packet, "f", (byte)((int)targetLoc.getPitch() * 256.0f / 360.0f));
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            this.sendPlayerPacket(player, packet);
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
    }
    
    public void spawnInEntityData(final Player player, final org.bukkit.entity.Entity entity) {
        if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
            return;
        }
        try {
            Constructor<?> packet = null;
            if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
                packet = this.PacketPlayOutSpawnEntityLiving.getConstructor(this.CEntity);
            }
            else {
                packet = this.PacketPlayOutSpawnEntityLiving.getConstructor(this.EntityLiving);
            }
            final Object craftEntity = this.CraftEntity.cast(entity);
            final Object craftEntityHandle = this.CraftEntity.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(craftEntity, new Object[0]);
            if (this.EntityLiving.isInstance(craftEntityHandle)) {
                final Object living = this.EntityLiving.cast(craftEntityHandle);
                final Object newPack = packet.newInstance(living);
                this.sendPlayerPacket(player, newPack);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        try {
            final Object craftEntity2 = this.CraftEntity.cast(entity);
            final int id = (int)this.CraftEntity.getMethod("getEntityId", (Class<?>[])new Class[0]).invoke(craftEntity2, new Object[0]);
            final Object craftEntityHandle = this.CraftEntity.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(craftEntity2, new Object[0]);
            String methodName = "getDataWatcher";
            if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
                methodName = "al";
            }
            else if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
                methodName = "ai";
            }
            final Object watcher = craftEntityHandle.getClass().getMethod(methodName, (Class<?>[])new Class[0]).invoke(craftEntityHandle, new Object[0]);
            Constructor<?> packet2 = null;
            Object newPack2 = null;
            if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
                packet2 = this.PacketPlayOutEntityMetadata.getConstructor(Integer.TYPE, List.class);
                newPack2 = packet2.newInstance(id, watcher.getClass().getMethod("b", (Class<?>[])new Class[0]).invoke(watcher, new Object[0]));
            }
            else {
                packet2 = this.PacketPlayOutEntityMetadata.getConstructor(Integer.TYPE, this.DataWatcher, Boolean.TYPE);
                newPack2 = packet2.newInstance(id, watcher, true);
            }
            final Object pack = newPack2;
            this.sendPlayerPacket(player, pack);
            CMIScheduler.get().runTaskLater(() -> {
                try {
                    this.sendPlayerPacket(player, pack);
                }
                catch (final Throwable e2) {
                    e2.printStackTrace();
                }
            }, 20L);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public void playSound(final Player player, final Location location, final Sound sound, final float volume, final float pitch) {
        final Object cPlayer = this.getCraftPlayer(player);
        CMIScheduler.runTask(() -> {
            try {
                cPlayer.getClass().getMethod("playSound", Location.class, Sound.class, Float.TYPE, Float.TYPE).invoke(cPlayer, location, sound, volume, pitch);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        });
    }
    
    public int getEggId(final org.bukkit.inventory.ItemStack item) {
        final EntityType type = this.getEggType(item);
        return (type == null) ? 0 : type.getTypeId();
    }
    
    @Deprecated
    public EntityType getEggType(final org.bukkit.inventory.ItemStack item) {
        return CMINBT.getEggType(item);
    }
    
    @Deprecated
    public org.bukkit.inventory.ItemStack setEggType(final org.bukkit.inventory.ItemStack item, final EntityType etype) {
        return CMINBT.setEggType(item, etype);
    }
    
    public org.bukkit.inventory.ItemStack modifyItemStack(final org.bukkit.inventory.ItemStack stack, final String arguments) {
        return CMINBT.modifyItemStack(stack, arguments);
    }
    
    public int getHoneyLevel(final Block block) {
        if (CMIMaterial.get(block) != CMIMaterial.BEE_NEST && CMIMaterial.get(block) != CMIMaterial.BEEHIVE) {
            return 0;
        }
        try {
            final Object nb = this.CraftBeehive.cast(block.getBlockData());
            final Method method = nb.getClass().getMethod("getHoneyLevel", (Class<?>[])new Class[0]);
            return (int)method.invoke(nb, new Object[0]);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int getMaxHoneyLevel(final Block block) {
        if (CMIMaterial.get(block) != CMIMaterial.BEE_NEST && CMIMaterial.get(block) != CMIMaterial.BEEHIVE) {
            return 0;
        }
        try {
            final Object nb = this.CraftBeehive.cast(block.getBlockData());
            final Method method = nb.getClass().getMethod("getMaximumHoneyLevel", (Class<?>[])new Class[0]);
            return (int)method.invoke(nb, new Object[0]);
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 5;
        }
    }
    
    public void playEffect(final Player player, final Location location, final CMIEffect ef) {
        if (location == null || ef == null || location.getWorld() == null || player == null || !player.isOnline()) {
            return;
        }
        if (!location.getWorld().equals(player.getWorld())) {
            return;
        }
        if (ef.getParticle() == null) {
            return;
        }
        if (!ef.getParticle().isParticle()) {
            return;
        }
        try {
            if (Version.isCurrentEqualOrLower(Version.v1_7_R4)) {
                final Effect effect = ef.getParticle().getEffect();
                if (effect == null) {
                    return;
                }
                if (this.effectConstructor == null) {
                    this.effectConstructor = this.PacketPlayOutWorldParticles.getConstructor(String.class, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE);
                }
                final Object newPack = this.effectConstructor.newInstance(effect.name(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), (float)ef.getOffset().getX(), (float)ef.getOffset().getY(), (float)ef.getOffset().getZ(), ef.getSpeed(), ef.getAmount());
                this.sendPlayerPacket(player, newPack);
            }
            else if (Version.isCurrentEqualOrLower(Version.v1_12_R1)) {
                final Effect effect = ef.getParticle().getEffect();
                if (effect == null) {
                    return;
                }
                Object particle = (ef.getParticle().getEnumParticle() == null) ? null : this.EnumParticle.cast(ef.getParticle().getEnumParticle());
                int[] extra = ef.getParticle().getExtra();
                if (particle == null) {
                    final?[] enumConstants = this.EnumParticle.getEnumConstants();
                    final int length = enumConstants.length;
                    int i = 0;
                    while (i < length) {
                        final Object p = enumConstants[i];
                        if (effect.name().replace("_", "").equalsIgnoreCase(p.toString().replace("_", "")) || ef.getParticle().getName().replace("_", "").equalsIgnoreCase(p.toString().replace("_", "")) || ef.getParticle().getSecondaryName().replace("_", "").equalsIgnoreCase(p.toString().replace("_", ""))) {
                            particle = p;
                            if (ef.getParticle().getEffect().getData() != null) {
                                extra = new int[] { 0 };
                                break;
                            }
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                    if (extra == null) {
                        extra = new int[0];
                    }
                }
                if (particle == null) {
                    return;
                }
                if (ef.getParticle().getEnumParticle() == null) {
                    ef.getParticle().setEnumParticle(particle);
                    ef.getParticle().setExtra(extra);
                }
                if (this.effectConstructor == null) {
                    this.effectConstructor = this.PacketPlayOutWorldParticles.getConstructor(this.EnumParticle, Boolean.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE, int[].class);
                }
                final Object newPack2 = this.effectConstructor.newInstance(particle, true, (float)location.getX(), (float)location.getY(), (float)location.getZ(), (float)ef.getOffset().getX(), (float)ef.getOffset().getY(), (float)ef.getOffset().getZ(), ef.getSpeed(), ef.getAmount(), extra);
                this.sendPlayerPacket(player, newPack2);
            }
            else if (Version.isCurrentEqualOrLower(Version.v1_14_R1)) {
                final Particle particle2 = ef.getParticle().getParticle();
                if (particle2 == null) {
                    return;
                }
                Particle.DustOptions dd = null;
                if (particle2.equals((Object)Particle.REDSTONE)) {
                    dd = new Particle.DustOptions(ef.getColor(), (float)ef.getSize());
                }
                if (this.CraftParticleMethod == null) {
                    this.CraftParticleMethod = this.CraftParticle.getMethod("toNMS", Particle.class, Object.class);
                }
                if (this.effectConstructor == null) {
                    this.effectConstructor = this.PacketPlayOutWorldParticles.getConstructor(this.ParticleParam, Boolean.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE);
                }
                final Object param = this.CraftParticleMethod.invoke(null, particle2, dd);
                final Object packet = this.effectConstructor.newInstance(param, true, (float)location.getX(), (float)location.getY(), (float)location.getZ(), (float)ef.getOffset().getX(), (float)ef.getOffset().getY(), (float)ef.getOffset().getZ(), ef.getSpeed(), ef.getAmount());
                this.sendPlayerPacket(player, packet);
            }
            else if (Version.isCurrentEqualOrLower(Version.v1_16_R3)) {
                final Particle particle2 = ef.getParticle().getParticle();
                if (particle2 == null) {
                    return;
                }
                Particle.DustOptions dd = null;
                if (particle2.equals((Object)Particle.REDSTONE)) {
                    dd = new Particle.DustOptions(ef.getColor(), (float)ef.getSize());
                }
                if (this.CraftParticleMethod == null) {
                    this.CraftParticleMethod = this.CraftParticle.getMethod("toNMS", Particle.class, Object.class);
                }
                if (this.effectConstructor == null) {
                    this.effectConstructor = this.PacketPlayOutWorldParticles.getConstructor(this.ParticleParam, Boolean.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Integer.TYPE);
                }
                final Object packet2 = this.effectConstructor.newInstance(this.CraftParticleMethod.invoke(null, particle2, dd), true, location.getX(), location.getY(), location.getZ(), (float)ef.getOffset().getX(), (float)ef.getOffset().getY(), (float)ef.getOffset().getZ(), ef.getSpeed(), ef.getAmount());
                this.sendPlayerPacket(player, packet2);
            }
            else {
                final Particle particle2 = ef.getParticle().getParticle();
                if (particle2 == null) {
                    return;
                }
                Object dd2 = null;
                if (particle2.equals((Object)Particle.REDSTONE)) {
                    dd2 = new Particle.DustOptions(ef.getColor(), (float)ef.getSize());
                }
                else if (ef.getParticle().getDataType().equals(CMIEffectManager.CMIParticleDataType.BlockData)) {
                    dd2 = Bukkit.createBlockData((ef.getMaterial() == null) ? CMIMaterial.STONE.getMaterial() : ef.getMaterial().getMaterial());
                }
                if (this.CraftParticleMethod == null) {
                    try {
                        this.CraftParticleMethod = this.CraftParticle.getMethod("toNMS", Particle.class, Object.class);
                    }
                    catch (final Throwable e) {
                        this.CraftParticleMethod = this.CraftParticle.getMethod("createParticleParam", Particle.class, Object.class);
                    }
                }
                final PacketPlayOutWorldParticles packet3 = new PacketPlayOutWorldParticles((ParticleParam)this.CraftParticleMethod.invoke(null, particle2, dd2), true, location.getX(), location.getY(), location.getZ(), (float)ef.getOffset().getX(), (float)ef.getOffset().getY(), (float)ef.getOffset().getZ(), ef.getSpeed(), ef.getAmount());
                this.sendPlayerPacket(player, packet3);
            }
        }
        catch (final Throwable e2) {
            e2.printStackTrace();
        }
    }
    
    public void removeAdvancement(final CMIAdvancement ad) {
        if (Version.isCurrentLower(Version.v1_12_R1) || Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            return;
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                final Map<MinecraftKey, Advancement> advancements = (Map<MinecraftKey, Advancement>)this.advancementRegistry.getClass().getField("b").get(this.advancementRegistry);
                if (ad.getId() != null) {
                    advancements.remove(new MinecraftKey(ad.getId().getNamespace(), ad.getId().getKey()));
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_14_R1)) {
            Bukkit.getUnsafe().removeAdvancement(ad.getId());
            try {
                final Object server = this.MinecraftServerClass.getDeclaredMethod("getServer", (Class<?>[])new Class[0]).invoke(this.MinecraftServer, new Object[0]);
                final Object AdvancementData = server.getClass().getMethod("getAdvancementData", (Class<?>[])new Class[0]).invoke(server, new Object[0]);
                final Object REGISTRY = AdvancementData.getClass().getField("REGISTRY").get(AdvancementData);
                final Map<Object, Object> advs = (Map<Object, Object>)REGISTRY.getClass().getField("advancements").get(REGISTRY);
                if (ad.getId() != null) {
                    advs.remove(new MinecraftKey(ad.getId().getNamespace(), ad.getId().getKey()));
                }
            }
            catch (final Exception | Error e) {
                e.printStackTrace();
            }
        }
    }
    
    public void showToast(final CMIAdvancement advancement, final Player... players) {
        if (!Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            return;
        }
        CMIScheduler.runTaskAsynchronously(() -> {
            if (Version.isCurrentEqualOrHigher(Version.v1_20_R3)) {
                final HashSet<MinecraftKey> removed = new HashSet<MinecraftKey>();
                final MinecraftKey minecraftkey = new MinecraftKey(advancement.getId().getNamespace(), advancement.getId().getKey());
                removed.add(minecraftkey);
                final MinecraftKey bg = new MinecraftKey(advancement.getBackground().getUrl());
                AdvancementFrameType frame = AdvancementFrameType.a;
                if (advancement.getFrame().equals(net.Zrips.CMILib.Advancements.AdvancementFrameType.GOAL)) {
                    frame = AdvancementFrameType.c;
                }
                else if (advancement.getFrame().equals(net.Zrips.CMILib.Advancements.AdvancementFrameType.CHALLENGE)) {
                    frame = AdvancementFrameType.b;
                }
                new AdvancementDisplay((ItemStack)CMINBT.asNMSCopy(CMIMaterial.get(advancement.getIcon()).newItemStack()), (IChatBaseComponent)this.textToIChatBaseComponent(new RawMessage().addText(advancement.getTitle()).getRaw()), (IChatBaseComponent)this.textToIChatBaseComponent(new RawMessage().addText(advancement.getDescription()).getRaw()), (Optional)Optional.of(bg), frame, true, false, false);
                final AdvancementDisplay advancementDisplay;
                final AdvancementDisplay display = advancementDisplay;
                final ArrayList<List<String>> adreq = new ArrayList<List<String>>();
                adreq.add(Arrays.asList("CMITOAST"));
                final AdvancementRequirements adhd = new AdvancementRequirements((List)adreq);
                final AdvancementProgress progress = new AdvancementProgress();
                progress.a(adhd);
                progress.a("CMITOAST");
                final HashMap<MinecraftKey, AdvancementProgress> progressMap = new HashMap<MinecraftKey, AdvancementProgress>();
                progressMap.put(minecraftkey, progress);
                final HashSet<AdvancementHolder> addedMap = new HashSet<AdvancementHolder>();
                final Advancement.SerializedAdvancement add = new Advancement.SerializedAdvancement();
                add.a(display);
                add.a(adhd);
                addedMap.add(add.b(minecraftkey));
                int i = 0;
                for (int length = players.length; i < length; ++i) {
                    final Player player = players[i];
                    final Object playerConnection;
                    final Object connection = playerConnection = CMILib.getInstance().getReflectionManager().getPlayerConnection(player);
                    new PacketPlayOutAdvancements(false, (Collection)addedMap, (Set)new HashSet(), (Map)progressMap);
                    final Object packet;
                    this.sendPacket(playerConnection, packet);
                    new PacketPlayOutAdvancements(false, (Collection)new HashSet(), (Set)removed, (Map)new HashMap());
                    final Object packet2;
                    final Object connection3;
                    this.sendPacket(connection3, packet2);
                }
            }
            else {
                final HashMap<MinecraftKey, AdvancementProgress> progressMap2 = new HashMap<MinecraftKey, AdvancementProgress>();
                final HashSet<MinecraftKey> removed2 = new HashSet<MinecraftKey>();
                final MinecraftKey minecraftkey2 = new MinecraftKey(advancement.getId().getNamespace(), advancement.getId().getKey());
                removed2.add(minecraftkey2);
                final HashSet<AdvancementHolder> addedMap2 = new HashSet<AdvancementHolder>();
                try {
                    final Method mt = Advancement.class.getMethod("a", JsonObject.class, this.LootDeserializationContext);
                    final Advancement adv = (Advancement)mt.invoke(null, advancement.getJSONObject(), null);
                    final AdvancementProgress progress2 = new AdvancementProgress();
                    progress2.a((AdvancementRequirements)adv.getClass().getMethod("g", (Class<?>[])new Class[0]).invoke(adv, new Object[0]));
                    progress2.c("CMITOAST").b();
                    progressMap2.put(minecraftkey2, progress2);
                    final AdvancementHolder holder = new AdvancementHolder(minecraftkey2, adv);
                    addedMap2.add(holder);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
                int j = 0;
                for (int length2 = players.length; j < length2; ++j) {
                    final Player player2 = players[j];
                    final Object playerConnection2;
                    final Object connection2 = playerConnection2 = CMILib.getInstance().getReflectionManager().getPlayerConnection(player2);
                    new PacketPlayOutAdvancements(false, (Collection)addedMap2, (Set)new HashSet(), (Map)progressMap2);
                    final Object packet3;
                    this.sendPacket(playerConnection2, packet3);
                    new PacketPlayOutAdvancements(false, (Collection)new HashSet(), (Set)removed2, (Map)new HashMap());
                    final Object packet4;
                    final Object connection4;
                    this.sendPacket(connection4, packet4);
                }
            }
        });
    }
    
    public void loadAdvancement(final CMIAdvancement ad, final String advancement) {
        if (Version.isCurrentLower(Version.v1_12_R1) || Version.isCurrentEqualOrHigher(Version.v1_20_R2)) {
            return;
        }
        if (Bukkit.getAdvancement(ad.getId()) != null) {
            return;
        }
        final NamespacedKey key = ad.getId();
        if (Version.isCurrentEqualOrHigher(Version.v1_20_R1)) {
            if (Bukkit.getAdvancement(key) != null) {
                return;
            }
            try {
                final MinecraftKey minecraftkey = (MinecraftKey)this.CraftNamespacedKey.getMethod("toMinecraft", NamespacedKey.class).invoke(this.CraftNamespacedKey, key);
                final Object fieldB = this.AdvancementDataWorld.getField("b").get(this.AdvancementDataWorld);
                final Object jsonelement = fieldB.getClass().getMethod("fromJson", String.class, Class.class).invoke(fieldB, advancement, JsonElement.class);
                final Object jsonobject = this.ChatDeserializer.getMethod("m", JsonElement.class, String.class).invoke(this.ChatDeserializer, jsonelement, "advancement");
                final Method meth = this.SerializedAdvancement.getMethod("a", jsonobject.getClass(), this.LootDeserializationContext);
                final Object LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aH", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                final Constructor<?> consts = this.LootDeserializationContext.getConstructor(MinecraftKey.class, LootDataManager.class);
                final Object LDC = consts.newInstance(minecraftkey, LootPredicateManager);
                final Advancement.SerializedAdvancement nms = (Advancement.SerializedAdvancement)meth.invoke(this.SerializedAdvancement, jsonobject, LDC);
                if (nms != null) {
                    final Object ax = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("az", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                    final Object c = ax.getClass().getField("c").get(ax);
                    c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            if (Bukkit.getAdvancement(key) != null) {
                return;
            }
            try {
                final MinecraftKey minecraftkey = (MinecraftKey)this.CraftNamespacedKey.getMethod("toMinecraft", NamespacedKey.class).invoke(this.CraftNamespacedKey, key);
                final Object fieldB = this.AdvancementDataWorld.getField("b").get(this.AdvancementDataWorld);
                final Object jsonelement = fieldB.getClass().getMethod("fromJson", String.class, Class.class).invoke(fieldB, advancement, JsonElement.class);
                final Object jsonobject = this.ChatDeserializer.getMethod("m", JsonElement.class, String.class).invoke(this.ChatDeserializer, jsonelement, "advancement");
                final Method meth = this.SerializedAdvancement.getMethod("a", jsonobject.getClass(), this.LootDeserializationContext);
                Object LootPredicateManager = null;
                if (Version.isCurrentEqualOrLower(Version.v1_18_R1)) {
                    LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aH", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                }
                else if (Version.isCurrentEqualOrLower(Version.v1_18_R2)) {
                    LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aG", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                }
                else if (Version.isCurrentEqualOrLower(Version.v1_19_R1)) {
                    LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aI", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                }
                else if (Version.isCurrentEqualOrLower(Version.v1_19_R2)) {
                    LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aH", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                }
                else if (Version.isCurrentEqualOrLower(Version.v1_19_R3)) {
                    LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("aI", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                }
                if (LootPredicateManager == null) {
                    return;
                }
                final Constructor<?> constructor = this.LootDeserializationContext.getConstructor(MinecraftKey.class, LootPredicateManager.getClass());
                final Object LDC = constructor.newInstance(minecraftkey, LootPredicateManager);
                final Advancement.SerializedAdvancement nms = (Advancement.SerializedAdvancement)meth.invoke(this.SerializedAdvancement, jsonobject, LDC);
                if (nms != null) {
                    if (Version.isCurrentEqualOrHigher(Version.v1_19_R3)) {
                        final Object az = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("az", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                        final Object c = az.getClass().getField("c").get(az);
                        c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
                    }
                    else if (Version.isCurrentEqualOrHigher(Version.v1_19_R2)) {
                        final Object ay = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("ay", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                        final Object c = ay.getClass().getField("c").get(ay);
                        c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
                    }
                    else if (Version.isCurrentEqualOrHigher(Version.v1_19_R1)) {
                        final Object ax = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("az", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                        final Object c = ax.getClass().getField("c").get(ax);
                        c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
                    }
                    else {
                        final Object ax = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("ax", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                        final Object c = ax.getClass().getField("c").get(ax);
                        c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
                    }
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            try {
                final MinecraftKey minecraftkey = (MinecraftKey)this.CraftNamespacedKey.getMethod("toMinecraft", NamespacedKey.class).invoke(this.CraftNamespacedKey, key);
                final Object fieldB = this.AdvancementDataWorld.getField("b").get(this.AdvancementDataWorld);
                final Object jsonelement = fieldB.getClass().getMethod("fromJson", String.class, Class.class).invoke(fieldB, advancement, JsonElement.class);
                final Object jsonobject = this.ChatDeserializer.getMethod("m", JsonElement.class, String.class).invoke(this.ChatDeserializer, jsonelement, "advancement");
                final Method meth = this.SerializedAdvancement.getMethod("a", jsonobject.getClass(), this.LootDeserializationContext);
                final Object LootPredicateManager = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("getLootPredicateManager", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                final Constructor<?> consts = this.LootDeserializationContext.getConstructor(MinecraftKey.class, LootDataManager.class);
                final Object LDC = consts.newInstance(minecraftkey, LootPredicateManager);
                final Advancement.SerializedAdvancement nms = (Advancement.SerializedAdvancement)meth.invoke(this.SerializedAdvancement, jsonobject, LDC);
                final Object data = net.minecraft.server.MinecraftServer.getServer().getClass().getMethod("getAdvancementData", (Class<?>[])new Class[0]).invoke(net.minecraft.server.MinecraftServer.getServer(), new Object[0]);
                final Object c = data.getClass().getField("c").get(data);
                c.getClass().getMethod("a", Map.class).invoke(c, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey, nms)));
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_16_R1)) {
            try {
                final Object minecraftkey2 = this.CraftNamespacedKey.getMethod("toMinecraft", NamespacedKey.class).invoke(this.CraftNamespacedKey, key);
                ad.setId((NamespacedKey)minecraftkey2);
                final Object DESERIALIZER = this.AdvancementDataWorld.getField("DESERIALIZER").get(this.AdvancementDataWorld);
                final Object jsonelement = DESERIALIZER.getClass().getMethod("fromJson", String.class, Class.class).invoke(DESERIALIZER, advancement, JsonElement.class);
                final Object jsonobject = this.ChatDeserializer.getMethod("m", JsonElement.class, String.class).invoke(this.ChatDeserializer, jsonelement, "advancement");
                final Object Server = this.MinecraftServerClass.getDeclaredMethod("getServer", (Class<?>[])new Class[0]).invoke(this.MinecraftServer, new Object[0]);
                final Object PredicateManager = Server.getClass().getMethod("getLootPredicateManager", (Class<?>[])new Class[0]).invoke(Server, new Object[0]);
                final Method meth2 = this.SerializedAdvancement.getMethod("a", jsonobject.getClass(), this.LootDeserializationContext);
                final Object LootDeserialization = this.LootDeserializationContext.getConstructor(minecraftkey2.getClass(), PredicateManager.getClass()).newInstance(minecraftkey2, PredicateManager);
                final Object nms2 = meth2.invoke(this.SerializedAdvancement, jsonobject, LootDeserialization);
                if (nms2 != null) {
                    final Object AdvancementData = Server.getClass().getMethod("getAdvancementData", (Class<?>[])new Class[0]).invoke(Server, new Object[0]);
                    final Object REGISTRY = AdvancementData.getClass().getField("REGISTRY").get(AdvancementData);
                    REGISTRY.getClass().getMethod("a", Map.class).invoke(REGISTRY, Maps.newHashMap((Map)Collections.singletonMap(minecraftkey2, nms2)));
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    public org.bukkit.inventory.ItemStack addAttributes(final List<Attribute> ls, org.bukkit.inventory.ItemStack item) {
        if (ls.isEmpty()) {
            return item;
        }
        try {
            final CMINBT nbt = new CMINBT(item);
            Object modifiers = nbt.getObjectList("AttributeModifiers", 10);
            if (modifiers == null) {
                modifiers = CMINBT.newNBTTagList(10);
            }
            final Method sizeMeth = modifiers.getClass().getMethod("size", (Class<?>[])new Class[0]);
            for (final Attribute one : ls) {
                final Object att = this.nbtTagCompound.newInstance();
                final CMINBT subNBT = new CMINBT(att);
                subNBT.setString("AttributeName", one.getType().getFullName());
                subNBT.setString("Name", "generic." + one.getType().getName());
                if (one.getSlot() != null) {
                    subNBT.setString("Slot", one.getSlot().getName());
                }
                if (one.getOperation() > 0 && one.getOperation() < 3) {
                    subNBT.setInt("Operation", one.getOperation());
                }
                if (Version.isCurrentEqualOrLower(Version.v1_15_R2)) {
                    final UUID uuid = UUID.randomUUID();
                    subNBT.setInt("UUIDLeast", (int)uuid.getLeastSignificantBits());
                    subNBT.setInt("UUIDMost", (int)uuid.getMostSignificantBits());
                }
                else {
                    final Random rand = new Random();
                    final int[] uuids = { rand.nextInt(160000), rand.nextInt(160000), rand.nextInt(160000), rand.nextInt(160000) };
                    subNBT.setIntArray("UUID", uuids);
                }
                subNBT.setDouble("Amount", one.getMod());
                CMINBT.addToList(modifiers, (int)sizeMeth.invoke(modifiers, new Object[0]), att);
            }
            item = (org.bukkit.inventory.ItemStack)nbt.set("AttributeModifiers", modifiers);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return item;
    }
    
    static {
        CORRESPONDING_TYPES = new HashMap<Class<?>, Class<?>>();
    }
}

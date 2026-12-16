// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl;

import com.mojang.datafixers.schemas.Schema;
import java.util.Iterator;
import com.google.gson.JsonArray;
import net.minecraft.server.v1_16_R3.IChatMutableComponent;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import net.minecraft.server.v1_16_R3.EnumColor;
import java.util.Locale;
import java.util.Random;
import com.google.gson.JsonParseException;
import net.minecraft.server.v1_16_R3.ChatDeserializer;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.ChatComponentText;
import net.minecraft.server.v1_16_R3.UtilColor;
import net.minecraft.server.v1_16_R3.EnumDirection;
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.UUID;
import com.google.common.collect.Lists;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.DataConverterRegistry;
import java.util.concurrent.Executor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.server.v1_16_R3.DataConverterTypes;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagList;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Dynamic;
import net.minecraft.server.v1_16_R3.NBTTagString;
import com.mojang.datafixers.DSL;
import net.minecraft.server.v1_16_R3.NBTBase;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import java.util.Map;
import net.minecraft.server.v1_16_R3.DynamicOpsNBT;
import com.sk89q.worldedit.world.DataFixer;
import com.mojang.datafixers.DataFixerBuilder;

class DataConverters_1_16_R3 extends DataFixerBuilder implements DataFixer
{
    private static final DynamicOpsNBT OPS_NBT;
    private static final int LEGACY_VERSION = 1343;
    private static final Map<String, LegacyType> DFU_TO_LEGACY;
    private static final Map<String, MinecraftKey> OLD_ID_TO_KEY_MAP;
    static DataConverters_1_16_R3 INSTANCE;
    private static int DATA_VERSION;
    private final Spigot_v1_16_R3 adapter;
    private final Map<LegacyType, List<DataConverter>> converters;
    private final Map<LegacyType, List<DataInspector>> inspectors;
    private com.mojang.datafixers.DataFixer fixer;
    
    DataConverters_1_16_R3(final int dataVersion, final Spigot_v1_16_R3 adapter) {
        super(dataVersion);
        this.converters = new EnumMap<LegacyType, List<DataConverter>>(LegacyType.class);
        this.inspectors = new EnumMap<LegacyType, List<DataInspector>>(LegacyType.class);
        DataConverters_1_16_R3.DATA_VERSION = dataVersion;
        DataConverters_1_16_R3.INSTANCE = this;
        this.adapter = adapter;
        this.registerConverters();
        this.registerInspectors();
    }
    
    private static NBTTagCompound stateToNBT(final String blockState) {
        final int propIdx = blockState.indexOf(91);
        final NBTTagCompound tag = new NBTTagCompound();
        if (propIdx < 0) {
            tag.setString("Name", blockState);
        }
        else {
            tag.setString("Name", blockState.substring(0, propIdx));
            final NBTTagCompound propTag = new NBTTagCompound();
            final String props = blockState.substring(propIdx + 1, blockState.length() - 1);
            final String[] split2;
            final String[] propArr = split2 = props.split(",");
            for (final String pair : split2) {
                final String[] split = pair.split("=");
                propTag.setString(split[0], split[1]);
            }
            tag.set("Properties", (NBTBase)propTag);
        }
        return tag;
    }
    
    private static String fixName(final String key, final int srcVer, final DSL.TypeReference type) {
        return ((NBTBase)DataConverters_1_16_R3.INSTANCE.fixer.update(type, new Dynamic((DynamicOps)DataConverters_1_16_R3.OPS_NBT, (Object)NBTTagString.a(key)), srcVer, DataConverters_1_16_R3.DATA_VERSION).getValue()).asString();
    }
    
    public static NBTTagCompound convert(final LegacyType type, final NBTTagCompound cmp) {
        return convert(type.getDFUType(), cmp);
    }
    
    public static NBTTagCompound convert(final LegacyType type, final NBTTagCompound cmp, final int sourceVer) {
        return convert(type.getDFUType(), cmp, sourceVer);
    }
    
    public static NBTTagCompound convert(final LegacyType type, final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
        return convert(type.getDFUType(), cmp, sourceVer, targetVer);
    }
    
    public static NBTTagCompound convert(final DSL.TypeReference type, final NBTTagCompound cmp) {
        final int i = cmp.hasKeyOfType("DataVersion", 99) ? cmp.getInt("DataVersion") : -1;
        return convert(type, cmp, i);
    }
    
    public static NBTTagCompound convert(final DSL.TypeReference type, final NBTTagCompound cmp, final int sourceVer) {
        return convert(type, cmp, sourceVer, DataConverters_1_16_R3.DATA_VERSION);
    }
    
    public static NBTTagCompound convert(final DSL.TypeReference type, final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
        if (sourceVer >= targetVer) {
            return cmp;
        }
        return (NBTTagCompound)DataConverters_1_16_R3.INSTANCE.fixer.update(type, new Dynamic((DynamicOps)DataConverters_1_16_R3.OPS_NBT, (Object)cmp), sourceVer, targetVer).getValue();
    }
    
    private static MinecraftKey getKey(final String type) {
        final MinecraftKey key = DataConverters_1_16_R3.OLD_ID_TO_KEY_MAP.get(type);
        if (key == null) {
            throw new IllegalArgumentException("Unknown mapping for " + type);
        }
        return key;
    }
    
    private static void convertCompound(final LegacyType type, final NBTTagCompound cmp, final String key, final int sourceVer, final int targetVer) {
        cmp.set(key, (NBTBase)convert(type, cmp.getCompound(key), sourceVer, targetVer));
    }
    
    private static void convertItem(final NBTTagCompound nbttagcompound, final String key, final int sourceVer, final int targetVer) {
        if (nbttagcompound.hasKeyOfType(key, 10)) {
            convertCompound(LegacyType.ITEM_INSTANCE, nbttagcompound, key, sourceVer, targetVer);
        }
    }
    
    private static void convertItems(final NBTTagCompound nbttagcompound, final String key, final int sourceVer, final int targetVer) {
        if (nbttagcompound.hasKeyOfType(key, 9)) {
            final NBTTagList nbttaglist = nbttagcompound.getList(key, 10);
            for (int j = 0; j < nbttaglist.size(); ++j) {
                nbttaglist.set(j, (NBTBase)convert(LegacyType.ITEM_INSTANCE, nbttaglist.getCompound(j), sourceVer, targetVer));
            }
        }
    }
    
    public <T> T fixUp(final FixType<T> type, final T original, final int srcVer) {
        if (type == FixTypes.CHUNK) {
            return (T)this.fixChunk((CompoundBinaryTag)original, srcVer);
        }
        if (type == FixTypes.BLOCK_ENTITY) {
            return (T)this.fixBlockEntity((CompoundBinaryTag)original, srcVer);
        }
        if (type == FixTypes.ENTITY) {
            return (T)this.fixEntity((CompoundBinaryTag)original, srcVer);
        }
        if (type == FixTypes.BLOCK_STATE) {
            return (T)this.fixBlockState((String)original, srcVer);
        }
        if (type == FixTypes.ITEM_TYPE) {
            return (T)this.fixItemType((String)original, srcVer);
        }
        if (type == FixTypes.BIOME) {
            return (T)this.fixBiome((String)original, srcVer);
        }
        return original;
    }
    
    private CompoundBinaryTag fixChunk(final CompoundBinaryTag originalChunk, final int srcVer) {
        final NBTTagCompound tag = (NBTTagCompound)this.adapter.fromNativeBinary((BinaryTag)originalChunk);
        final NBTTagCompound fixed = convert(LegacyType.CHUNK, tag, srcVer);
        return (CompoundBinaryTag)this.adapter.toNativeBinary((NBTBase)fixed);
    }
    
    private CompoundBinaryTag fixBlockEntity(final CompoundBinaryTag origTileEnt, final int srcVer) {
        final NBTTagCompound tag = (NBTTagCompound)this.adapter.fromNativeBinary((BinaryTag)origTileEnt);
        final NBTTagCompound fixed = convert(LegacyType.BLOCK_ENTITY, tag, srcVer);
        return (CompoundBinaryTag)this.adapter.toNativeBinary((NBTBase)fixed);
    }
    
    private CompoundBinaryTag fixEntity(final CompoundBinaryTag origEnt, final int srcVer) {
        final NBTTagCompound tag = (NBTTagCompound)this.adapter.fromNativeBinary((BinaryTag)origEnt);
        final NBTTagCompound fixed = convert(LegacyType.ENTITY, tag, srcVer);
        return (CompoundBinaryTag)this.adapter.toNativeBinary((NBTBase)fixed);
    }
    
    private String fixBlockState(final String blockState, final int srcVer) {
        final NBTTagCompound stateNBT = stateToNBT(blockState);
        final Dynamic<NBTBase> dynamic = (Dynamic<NBTBase>)new Dynamic((DynamicOps)DataConverters_1_16_R3.OPS_NBT, (Object)stateNBT);
        final NBTTagCompound fixed = (NBTTagCompound)DataConverters_1_16_R3.INSTANCE.fixer.update(DataConverterTypes.BLOCK_STATE, (Dynamic)dynamic, srcVer, DataConverters_1_16_R3.DATA_VERSION).getValue();
        return this.nbtToState(fixed);
    }
    
    private String nbtToState(final NBTTagCompound tagCompound) {
        final StringBuilder sb = new StringBuilder();
        sb.append(tagCompound.getString("Name"));
        if (tagCompound.hasKeyOfType("Properties", 10)) {
            sb.append('[');
            final NBTTagCompound props = tagCompound.getCompound("Properties");
            sb.append((String)props.getKeys().stream().map(k -> k + "=" + props.getString(k).replace("\"", "")).collect(Collectors.joining(",")));
            sb.append(']');
        }
        return sb.toString();
    }
    
    private String fixBiome(final String key, final int srcVer) {
        return fixName(key, srcVer, DataConverterTypes.BIOME);
    }
    
    private String fixItemType(final String key, final int srcVer) {
        return fixName(key, srcVer, DataConverterTypes.ITEM_NAME);
    }
    
    public com.mojang.datafixers.DataFixer build(final Executor executor) {
        return this.fixer = (com.mojang.datafixers.DataFixer)new WrappedDataFixer(DataConverterRegistry.a());
    }
    
    private void registerInspector(final LegacyType type, final DataInspector inspector) {
        this.inspectors.computeIfAbsent(type, k -> new ArrayList()).add(inspector);
    }
    
    private void registerConverter(final LegacyType type, final DataConverter converter) {
        final int version = converter.getDataVersion();
        final List<DataConverter> list = this.converters.computeIfAbsent(type, k -> new ArrayList());
        if (!list.isEmpty() && list.get(list.size() - 1).getDataVersion() > version) {
            for (int j = 0; j < list.size(); ++j) {
                if (list.get(j).getDataVersion() > version) {
                    list.add(j, converter);
                    break;
                }
            }
        }
        else {
            list.add(converter);
        }
    }
    
    private void registerInspectors() {
        this.registerEntityItemList("EntityHorseDonkey", "SaddleItem", "Items");
        this.registerEntityItemList("EntityHorseMule", "Items");
        this.registerEntityItemList("EntityMinecartChest", "Items");
        this.registerEntityItemList("EntityMinecartHopper", "Items");
        this.registerEntityItemList("EntityVillager", "Inventory");
        this.registerEntityItemListEquipment("EntityArmorStand");
        this.registerEntityItemListEquipment("EntityBat");
        this.registerEntityItemListEquipment("EntityBlaze");
        this.registerEntityItemListEquipment("EntityCaveSpider");
        this.registerEntityItemListEquipment("EntityChicken");
        this.registerEntityItemListEquipment("EntityCow");
        this.registerEntityItemListEquipment("EntityCreeper");
        this.registerEntityItemListEquipment("EntityEnderDragon");
        this.registerEntityItemListEquipment("EntityEnderman");
        this.registerEntityItemListEquipment("EntityEndermite");
        this.registerEntityItemListEquipment("EntityEvoker");
        this.registerEntityItemListEquipment("EntityGhast");
        this.registerEntityItemListEquipment("EntityGiantZombie");
        this.registerEntityItemListEquipment("EntityGuardian");
        this.registerEntityItemListEquipment("EntityGuardianElder");
        this.registerEntityItemListEquipment("EntityHorse");
        this.registerEntityItemListEquipment("EntityHorseDonkey");
        this.registerEntityItemListEquipment("EntityHorseMule");
        this.registerEntityItemListEquipment("EntityHorseSkeleton");
        this.registerEntityItemListEquipment("EntityHorseZombie");
        this.registerEntityItemListEquipment("EntityIronGolem");
        this.registerEntityItemListEquipment("EntityMagmaCube");
        this.registerEntityItemListEquipment("EntityMushroomCow");
        this.registerEntityItemListEquipment("EntityOcelot");
        this.registerEntityItemListEquipment("EntityPig");
        this.registerEntityItemListEquipment("EntityPigZombie");
        this.registerEntityItemListEquipment("EntityRabbit");
        this.registerEntityItemListEquipment("EntitySheep");
        this.registerEntityItemListEquipment("EntityShulker");
        this.registerEntityItemListEquipment("EntitySilverfish");
        this.registerEntityItemListEquipment("EntitySkeleton");
        this.registerEntityItemListEquipment("EntitySkeletonStray");
        this.registerEntityItemListEquipment("EntitySkeletonWither");
        this.registerEntityItemListEquipment("EntitySlime");
        this.registerEntityItemListEquipment("EntitySnowman");
        this.registerEntityItemListEquipment("EntitySpider");
        this.registerEntityItemListEquipment("EntitySquid");
        this.registerEntityItemListEquipment("EntityVex");
        this.registerEntityItemListEquipment("EntityVillager");
        this.registerEntityItemListEquipment("EntityVindicator");
        this.registerEntityItemListEquipment("EntityWitch");
        this.registerEntityItemListEquipment("EntityWither");
        this.registerEntityItemListEquipment("EntityWolf");
        this.registerEntityItemListEquipment("EntityZombie");
        this.registerEntityItemListEquipment("EntityZombieHusk");
        this.registerEntityItemListEquipment("EntityZombieVillager");
        this.registerEntityItemSingle("EntityFireworks", "FireworksItem");
        this.registerEntityItemSingle("EntityHorse", "ArmorItem");
        this.registerEntityItemSingle("EntityHorse", "SaddleItem");
        this.registerEntityItemSingle("EntityHorseMule", "SaddleItem");
        this.registerEntityItemSingle("EntityHorseSkeleton", "SaddleItem");
        this.registerEntityItemSingle("EntityHorseZombie", "SaddleItem");
        this.registerEntityItemSingle("EntityItem", "Item");
        this.registerEntityItemSingle("EntityItemFrame", "Item");
        this.registerEntityItemSingle("EntityPotion", "Potion");
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItem("TileEntityRecordPlayer", new String[] { "RecordItem" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityBrewingStand", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityChest", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityDispenser", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityDropper", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityFurnace", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityHopper", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorItemList("TileEntityShulkerBox", new String[] { "Items" }));
        this.registerInspector(LegacyType.BLOCK_ENTITY, new DataInspectorMobSpawnerMobs());
        this.registerInspector(LegacyType.CHUNK, new DataInspectorChunks());
        this.registerInspector(LegacyType.ENTITY, new DataInspectorCommandBlock());
        this.registerInspector(LegacyType.ENTITY, new DataInspectorEntityPassengers());
        this.registerInspector(LegacyType.ENTITY, new DataInspectorMobSpawnerMinecart());
        this.registerInspector(LegacyType.ENTITY, new DataInspectorVillagers());
        this.registerInspector(LegacyType.ITEM_INSTANCE, new DataInspectorBlockEntity());
        this.registerInspector(LegacyType.ITEM_INSTANCE, new DataInspectorEntity());
        this.registerInspector(LegacyType.LEVEL, new DataInspectorLevelPlayer());
        this.registerInspector(LegacyType.PLAYER, new DataInspectorPlayer());
        this.registerInspector(LegacyType.PLAYER, new DataInspectorPlayerVehicle());
        this.registerInspector(LegacyType.STRUCTURE, new DataInspectorStructure());
    }
    
    private void registerConverters() {
        this.registerConverter(LegacyType.ENTITY, new DataConverterEquipment());
        this.registerConverter(LegacyType.BLOCK_ENTITY, new DataConverterSignText());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterMaterialId());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterPotionId());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterSpawnEgg());
        this.registerConverter(LegacyType.ENTITY, new DataConverterMinecart());
        this.registerConverter(LegacyType.BLOCK_ENTITY, new DataConverterMobSpawner());
        this.registerConverter(LegacyType.ENTITY, new DataConverterUUID());
        this.registerConverter(LegacyType.ENTITY, new DataConverterHealth());
        this.registerConverter(LegacyType.ENTITY, new DataConverterSaddle());
        this.registerConverter(LegacyType.ENTITY, new DataConverterHanging());
        this.registerConverter(LegacyType.ENTITY, new DataConverterDropChances());
        this.registerConverter(LegacyType.ENTITY, new DataConverterRiding());
        this.registerConverter(LegacyType.ENTITY, new DataConverterArmorStand());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterBook());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterCookedFish());
        this.registerConverter(LegacyType.ENTITY, new DataConverterZombie());
        this.registerConverter(LegacyType.OPTIONS, new DataConverterVBO());
        this.registerConverter(LegacyType.ENTITY, new DataConverterGuardian());
        this.registerConverter(LegacyType.ENTITY, new DataConverterSkeleton());
        this.registerConverter(LegacyType.ENTITY, new DataConverterZombieType());
        this.registerConverter(LegacyType.ENTITY, new DataConverterHorse());
        this.registerConverter(LegacyType.BLOCK_ENTITY, new DataConverterTileEntity());
        this.registerConverter(LegacyType.ENTITY, new DataConverterEntity());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterBanner());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterPotionWater());
        this.registerConverter(LegacyType.ENTITY, new DataConverterShulker());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterShulkerBoxItem());
        this.registerConverter(LegacyType.BLOCK_ENTITY, new DataConverterShulkerBoxBlock());
        this.registerConverter(LegacyType.OPTIONS, new DataConverterLang());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterTotem());
        this.registerConverter(LegacyType.CHUNK, new DataConverterBedBlock());
        this.registerConverter(LegacyType.ITEM_INSTANCE, new DataConverterBedItem());
    }
    
    private void registerEntityItemList(final String type, final String... keys) {
        this.registerInspector(LegacyType.ENTITY, new DataInspectorItemList(type, keys));
    }
    
    private void registerEntityItemSingle(final String type, final String key) {
        this.registerInspector(LegacyType.ENTITY, new DataInspectorItem(type, new String[] { key }));
    }
    
    private void registerEntityItemListEquipment(final String type) {
        this.registerEntityItemList(type, "ArmorItems", "HandItems");
    }
    
    static {
        OPS_NBT = DynamicOpsNBT.a;
        DFU_TO_LEGACY = new HashMap<String, LegacyType>();
        OLD_ID_TO_KEY_MAP = new HashMap<String, MinecraftKey>();
        final Map<String, MinecraftKey> map = DataConverters_1_16_R3.OLD_ID_TO_KEY_MAP;
        map.put("EntityItem", new MinecraftKey("item"));
        map.put("EntityExperienceOrb", new MinecraftKey("xp_orb"));
        map.put("EntityAreaEffectCloud", new MinecraftKey("area_effect_cloud"));
        map.put("EntityGuardianElder", new MinecraftKey("elder_guardian"));
        map.put("EntitySkeletonWither", new MinecraftKey("wither_skeleton"));
        map.put("EntitySkeletonStray", new MinecraftKey("stray"));
        map.put("EntityEgg", new MinecraftKey("egg"));
        map.put("EntityLeash", new MinecraftKey("leash_knot"));
        map.put("EntityPainting", new MinecraftKey("painting"));
        map.put("EntityTippedArrow", new MinecraftKey("arrow"));
        map.put("EntitySnowball", new MinecraftKey("snowball"));
        map.put("EntityLargeFireball", new MinecraftKey("fireball"));
        map.put("EntitySmallFireball", new MinecraftKey("small_fireball"));
        map.put("EntityEnderPearl", new MinecraftKey("ender_pearl"));
        map.put("EntityEnderSignal", new MinecraftKey("eye_of_ender_signal"));
        map.put("EntityPotion", new MinecraftKey("potion"));
        map.put("EntityThrownExpBottle", new MinecraftKey("xp_bottle"));
        map.put("EntityItemFrame", new MinecraftKey("item_frame"));
        map.put("EntityWitherSkull", new MinecraftKey("wither_skull"));
        map.put("EntityTNTPrimed", new MinecraftKey("tnt"));
        map.put("EntityFallingBlock", new MinecraftKey("falling_block"));
        map.put("EntityFireworks", new MinecraftKey("fireworks_rocket"));
        map.put("EntityZombieHusk", new MinecraftKey("husk"));
        map.put("EntitySpectralArrow", new MinecraftKey("spectral_arrow"));
        map.put("EntityShulkerBullet", new MinecraftKey("shulker_bullet"));
        map.put("EntityDragonFireball", new MinecraftKey("dragon_fireball"));
        map.put("EntityZombieVillager", new MinecraftKey("zombie_villager"));
        map.put("EntityHorseSkeleton", new MinecraftKey("skeleton_horse"));
        map.put("EntityHorseZombie", new MinecraftKey("zombie_horse"));
        map.put("EntityArmorStand", new MinecraftKey("armor_stand"));
        map.put("EntityHorseDonkey", new MinecraftKey("donkey"));
        map.put("EntityHorseMule", new MinecraftKey("mule"));
        map.put("EntityEvokerFangs", new MinecraftKey("evocation_fangs"));
        map.put("EntityEvoker", new MinecraftKey("evocation_illager"));
        map.put("EntityVex", new MinecraftKey("vex"));
        map.put("EntityVindicator", new MinecraftKey("vindication_illager"));
        map.put("EntityIllagerIllusioner", new MinecraftKey("illusion_illager"));
        map.put("EntityMinecartCommandBlock", new MinecraftKey("commandblock_minecart"));
        map.put("EntityBoat", new MinecraftKey("boat"));
        map.put("EntityMinecartRideable", new MinecraftKey("minecart"));
        map.put("EntityMinecartChest", new MinecraftKey("chest_minecart"));
        map.put("EntityMinecartFurnace", new MinecraftKey("furnace_minecart"));
        map.put("EntityMinecartTNT", new MinecraftKey("tnt_minecart"));
        map.put("EntityMinecartHopper", new MinecraftKey("hopper_minecart"));
        map.put("EntityMinecartMobSpawner", new MinecraftKey("spawner_minecart"));
        map.put("EntityCreeper", new MinecraftKey("creeper"));
        map.put("EntitySkeleton", new MinecraftKey("skeleton"));
        map.put("EntitySpider", new MinecraftKey("spider"));
        map.put("EntityGiantZombie", new MinecraftKey("giant"));
        map.put("EntityZombie", new MinecraftKey("zombie"));
        map.put("EntitySlime", new MinecraftKey("slime"));
        map.put("EntityGhast", new MinecraftKey("ghast"));
        map.put("EntityPigZombie", new MinecraftKey("zombie_pigman"));
        map.put("EntityEnderman", new MinecraftKey("enderman"));
        map.put("EntityCaveSpider", new MinecraftKey("cave_spider"));
        map.put("EntitySilverfish", new MinecraftKey("silverfish"));
        map.put("EntityBlaze", new MinecraftKey("blaze"));
        map.put("EntityMagmaCube", new MinecraftKey("magma_cube"));
        map.put("EntityEnderDragon", new MinecraftKey("ender_dragon"));
        map.put("EntityWither", new MinecraftKey("wither"));
        map.put("EntityBat", new MinecraftKey("bat"));
        map.put("EntityWitch", new MinecraftKey("witch"));
        map.put("EntityEndermite", new MinecraftKey("endermite"));
        map.put("EntityGuardian", new MinecraftKey("guardian"));
        map.put("EntityShulker", new MinecraftKey("shulker"));
        map.put("EntityPig", new MinecraftKey("pig"));
        map.put("EntitySheep", new MinecraftKey("sheep"));
        map.put("EntityCow", new MinecraftKey("cow"));
        map.put("EntityChicken", new MinecraftKey("chicken"));
        map.put("EntitySquid", new MinecraftKey("squid"));
        map.put("EntityWolf", new MinecraftKey("wolf"));
        map.put("EntityMushroomCow", new MinecraftKey("mooshroom"));
        map.put("EntitySnowman", new MinecraftKey("snowman"));
        map.put("EntityOcelot", new MinecraftKey("ocelot"));
        map.put("EntityIronGolem", new MinecraftKey("villager_golem"));
        map.put("EntityHorse", new MinecraftKey("horse"));
        map.put("EntityRabbit", new MinecraftKey("rabbit"));
        map.put("EntityPolarBear", new MinecraftKey("polar_bear"));
        map.put("EntityLlama", new MinecraftKey("llama"));
        map.put("EntityLlamaSpit", new MinecraftKey("llama_spit"));
        map.put("EntityParrot", new MinecraftKey("parrot"));
        map.put("EntityVillager", new MinecraftKey("villager"));
        map.put("EntityEnderCrystal", new MinecraftKey("ender_crystal"));
        map.put("TileEntityFurnace", new MinecraftKey("furnace"));
        map.put("TileEntityChest", new MinecraftKey("chest"));
        map.put("TileEntityEnderChest", new MinecraftKey("ender_chest"));
        map.put("TileEntityRecordPlayer", new MinecraftKey("jukebox"));
        map.put("TileEntityDispenser", new MinecraftKey("dispenser"));
        map.put("TileEntityDropper", new MinecraftKey("dropper"));
        map.put("TileEntitySign", new MinecraftKey("sign"));
        map.put("TileEntityMobSpawner", new MinecraftKey("mob_spawner"));
        map.put("TileEntityNote", new MinecraftKey("noteblock"));
        map.put("TileEntityPiston", new MinecraftKey("piston"));
        map.put("TileEntityBrewingStand", new MinecraftKey("brewing_stand"));
        map.put("TileEntityEnchantTable", new MinecraftKey("enchanting_table"));
        map.put("TileEntityEnderPortal", new MinecraftKey("end_portal"));
        map.put("TileEntityBeacon", new MinecraftKey("beacon"));
        map.put("TileEntitySkull", new MinecraftKey("skull"));
        map.put("TileEntityLightDetector", new MinecraftKey("daylight_detector"));
        map.put("TileEntityHopper", new MinecraftKey("hopper"));
        map.put("TileEntityComparator", new MinecraftKey("comparator"));
        map.put("TileEntityFlowerPot", new MinecraftKey("flower_pot"));
        map.put("TileEntityBanner", new MinecraftKey("banner"));
        map.put("TileEntityStructure", new MinecraftKey("structure_block"));
        map.put("TileEntityEndGateway", new MinecraftKey("end_gateway"));
        map.put("TileEntityCommand", new MinecraftKey("command_block"));
        map.put("TileEntityShulkerBox", new MinecraftKey("shulker_box"));
        map.put("TileEntityBed", new MinecraftKey("bed"));
    }
    
    public enum LegacyType
    {
        LEVEL(DataConverterTypes.LEVEL), 
        PLAYER(DataConverterTypes.PLAYER), 
        CHUNK(DataConverterTypes.CHUNK), 
        BLOCK_ENTITY(DataConverterTypes.BLOCK_ENTITY), 
        ENTITY(DataConverterTypes.ENTITY), 
        ITEM_INSTANCE(DataConverterTypes.ITEM_STACK), 
        OPTIONS(DataConverterTypes.OPTIONS), 
        STRUCTURE(DataConverterTypes.STRUCTURE);
        
        private final DSL.TypeReference type;
        
        private LegacyType(final DSL.TypeReference type) {
            this.type = type;
            DataConverters_1_16_R3.DFU_TO_LEGACY.put(type.typeName(), this);
        }
        
        public DSL.TypeReference getDFUType() {
            return this.type;
        }
    }
    
    private static class DataConverterEquipment implements DataConverter
    {
        DataConverterEquipment() {
        }
        
        @Override
        public int getDataVersion() {
            return 100;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final NBTTagList nbttaglist = cmp.getList("Equipment", 10);
            if (!nbttaglist.isEmpty() && !cmp.hasKeyOfType("HandItems", 10)) {
                final NBTTagList nbttaglist2 = new NBTTagList();
                nbttaglist2.add((Object)nbttaglist.get(0));
                nbttaglist2.add((Object)new NBTTagCompound());
                cmp.set("HandItems", (NBTBase)nbttaglist2);
            }
            if (nbttaglist.size() > 1 && !cmp.hasKeyOfType("ArmorItem", 10)) {
                final NBTTagList nbttaglist2 = new NBTTagList();
                nbttaglist2.add((Object)nbttaglist.get(1));
                nbttaglist2.add((Object)nbttaglist.get(2));
                nbttaglist2.add((Object)nbttaglist.get(3));
                nbttaglist2.add((Object)nbttaglist.get(4));
                cmp.set("ArmorItems", (NBTBase)nbttaglist2);
            }
            cmp.remove("Equipment");
            if (cmp.hasKeyOfType("DropChances", 9)) {
                final NBTTagList nbttaglist2 = cmp.getList("DropChances", 5);
                if (!cmp.hasKeyOfType("HandDropChances", 10)) {
                    final NBTTagList nbttaglist3 = new NBTTagList();
                    nbttaglist3.add((Object)NBTTagFloat.a(nbttaglist2.i(0)));
                    nbttaglist3.add((Object)NBTTagFloat.a(0.0f));
                    cmp.set("HandDropChances", (NBTBase)nbttaglist3);
                }
                if (!cmp.hasKeyOfType("ArmorDropChances", 10)) {
                    final NBTTagList nbttaglist3 = new NBTTagList();
                    nbttaglist3.add((Object)NBTTagFloat.a(nbttaglist2.i(1)));
                    nbttaglist3.add((Object)NBTTagFloat.a(nbttaglist2.i(2)));
                    nbttaglist3.add((Object)NBTTagFloat.a(nbttaglist2.i(3)));
                    nbttaglist3.add((Object)NBTTagFloat.a(nbttaglist2.i(4)));
                    cmp.set("ArmorDropChances", (NBTBase)nbttaglist3);
                }
                cmp.remove("DropChances");
            }
            return cmp;
        }
    }
    
    private static class DataInspectorBlockEntity implements DataInspector
    {
        private static final Map<String, String> b;
        private static final Map<String, String> c;
        
        DataInspectorBlockEntity() {
        }
        
        @Nullable
        private static String convertEntityId(final int i, final String s) {
            final String key = new MinecraftKey(s).toString();
            if (i < 515 && DataInspectorBlockEntity.b.containsKey(key)) {
                return DataInspectorBlockEntity.b.get(key);
            }
            return DataInspectorBlockEntity.c.get(key);
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (!cmp.hasKeyOfType("tag", 10)) {
                return cmp;
            }
            final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
            if (nbttagcompound1.hasKeyOfType("BlockEntityTag", 10)) {
                final NBTTagCompound nbttagcompound2 = nbttagcompound1.getCompound("BlockEntityTag");
                final String s = cmp.getString("id");
                final String s2 = convertEntityId(sourceVer, s);
                boolean flag;
                if (s2 == null) {
                    flag = false;
                }
                else {
                    flag = !nbttagcompound2.hasKey("id");
                    nbttagcompound2.setString("id", s2);
                }
                DataConverters_1_16_R3.convert(LegacyType.BLOCK_ENTITY, nbttagcompound2, sourceVer, targetVer);
                if (flag) {
                    nbttagcompound2.remove("id");
                }
            }
            return cmp;
        }
        
        static {
            b = Maps.newHashMap();
            c = Maps.newHashMap();
            Map map = DataInspectorBlockEntity.b;
            map.put("minecraft:furnace", "Furnace");
            map.put("minecraft:lit_furnace", "Furnace");
            map.put("minecraft:chest", "Chest");
            map.put("minecraft:trapped_chest", "Chest");
            map.put("minecraft:ender_chest", "EnderChest");
            map.put("minecraft:jukebox", "RecordPlayer");
            map.put("minecraft:dispenser", "Trap");
            map.put("minecraft:dropper", "Dropper");
            map.put("minecraft:sign", "Sign");
            map.put("minecraft:mob_spawner", "MobSpawner");
            map.put("minecraft:noteblock", "Music");
            map.put("minecraft:brewing_stand", "Cauldron");
            map.put("minecraft:enhanting_table", "EnchantTable");
            map.put("minecraft:command_block", "CommandBlock");
            map.put("minecraft:beacon", "Beacon");
            map.put("minecraft:skull", "Skull");
            map.put("minecraft:daylight_detector", "DLDetector");
            map.put("minecraft:hopper", "Hopper");
            map.put("minecraft:banner", "Banner");
            map.put("minecraft:flower_pot", "FlowerPot");
            map.put("minecraft:repeating_command_block", "CommandBlock");
            map.put("minecraft:chain_command_block", "CommandBlock");
            map.put("minecraft:standing_sign", "Sign");
            map.put("minecraft:wall_sign", "Sign");
            map.put("minecraft:piston_head", "Piston");
            map.put("minecraft:daylight_detector_inverted", "DLDetector");
            map.put("minecraft:unpowered_comparator", "Comparator");
            map.put("minecraft:powered_comparator", "Comparator");
            map.put("minecraft:wall_banner", "Banner");
            map.put("minecraft:standing_banner", "Banner");
            map.put("minecraft:structure_block", "Structure");
            map.put("minecraft:end_portal", "Airportal");
            map.put("minecraft:end_gateway", "EndGateway");
            map.put("minecraft:shield", "Shield");
            map = DataInspectorBlockEntity.c;
            map.put("minecraft:furnace", "minecraft:furnace");
            map.put("minecraft:lit_furnace", "minecraft:furnace");
            map.put("minecraft:chest", "minecraft:chest");
            map.put("minecraft:trapped_chest", "minecraft:chest");
            map.put("minecraft:ender_chest", "minecraft:enderchest");
            map.put("minecraft:jukebox", "minecraft:jukebox");
            map.put("minecraft:dispenser", "minecraft:dispenser");
            map.put("minecraft:dropper", "minecraft:dropper");
            map.put("minecraft:sign", "minecraft:sign");
            map.put("minecraft:mob_spawner", "minecraft:mob_spawner");
            map.put("minecraft:noteblock", "minecraft:noteblock");
            map.put("minecraft:brewing_stand", "minecraft:brewing_stand");
            map.put("minecraft:enhanting_table", "minecraft:enchanting_table");
            map.put("minecraft:command_block", "minecraft:command_block");
            map.put("minecraft:beacon", "minecraft:beacon");
            map.put("minecraft:skull", "minecraft:skull");
            map.put("minecraft:daylight_detector", "minecraft:daylight_detector");
            map.put("minecraft:hopper", "minecraft:hopper");
            map.put("minecraft:banner", "minecraft:banner");
            map.put("minecraft:flower_pot", "minecraft:flower_pot");
            map.put("minecraft:repeating_command_block", "minecraft:command_block");
            map.put("minecraft:chain_command_block", "minecraft:command_block");
            map.put("minecraft:shulker_box", "minecraft:shulker_box");
            map.put("minecraft:white_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:orange_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:magenta_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:light_blue_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:yellow_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:lime_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:pink_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:gray_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:silver_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:cyan_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:purple_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:blue_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:brown_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:green_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:red_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:black_shulker_box", "minecraft:shulker_box");
            map.put("minecraft:bed", "minecraft:bed");
            map.put("minecraft:standing_sign", "minecraft:sign");
            map.put("minecraft:wall_sign", "minecraft:sign");
            map.put("minecraft:piston_head", "minecraft:piston");
            map.put("minecraft:daylight_detector_inverted", "minecraft:daylight_detector");
            map.put("minecraft:unpowered_comparator", "minecraft:comparator");
            map.put("minecraft:powered_comparator", "minecraft:comparator");
            map.put("minecraft:wall_banner", "minecraft:banner");
            map.put("minecraft:standing_banner", "minecraft:banner");
            map.put("minecraft:structure_block", "minecraft:structure_block");
            map.put("minecraft:end_portal", "minecraft:end_portal");
            map.put("minecraft:end_gateway", "minecraft:end_gateway");
            map.put("minecraft:shield", "minecraft:shield");
        }
    }
    
    private static class DataInspectorEntity implements DataInspector
    {
        private static final Logger a;
        
        DataInspectorEntity() {
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
            if (nbttagcompound1.hasKeyOfType("EntityTag", 10)) {
                final NBTTagCompound nbttagcompound2 = nbttagcompound1.getCompound("EntityTag");
                final String s = cmp.getString("id");
                String s2;
                if ("minecraft:armor_stand".equals(s)) {
                    s2 = ((sourceVer < 515) ? "ArmorStand" : "minecraft:armor_stand");
                }
                else {
                    if (!"minecraft:spawn_egg".equals(s)) {
                        return cmp;
                    }
                    s2 = nbttagcompound2.getString("id");
                }
                boolean flag;
                if (s2 == null) {
                    DataInspectorEntity.a.warn("Unable to resolve Entity for ItemInstance: {}", (Object)s);
                    flag = false;
                }
                else {
                    flag = !nbttagcompound2.hasKeyOfType("id", 8);
                    nbttagcompound2.setString("id", s2);
                }
                DataConverters_1_16_R3.convert(LegacyType.ENTITY, nbttagcompound2, sourceVer, targetVer);
                if (flag) {
                    nbttagcompound2.remove("id");
                }
            }
            return cmp;
        }
        
        static {
            a = LogManager.getLogger((Class)DataConverters_1_16_R3.class);
        }
    }
    
    private abstract static class DataInspectorTagged implements DataInspector
    {
        private final MinecraftKey key;
        
        DataInspectorTagged(final String type) {
            this.key = DataConverters_1_16_R3.getKey(type);
        }
        
        @Override
        public NBTTagCompound inspect(NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (this.key.equals((Object)new MinecraftKey(cmp.getString("id")))) {
                cmp = this.inspectChecked(cmp, sourceVer, targetVer);
            }
            return cmp;
        }
        
        abstract NBTTagCompound inspectChecked(final NBTTagCompound p0, final int p1, final int p2);
    }
    
    private static class DataInspectorItemList extends DataInspectorTagged
    {
        private final String[] keys;
        
        DataInspectorItemList(final String oclass, final String... astring) {
            super(oclass);
            this.keys = astring;
        }
        
        @Override
        NBTTagCompound inspectChecked(final NBTTagCompound nbttagcompound, final int sourceVer, final int targetVer) {
            for (final String s : this.keys) {
                DataConverters_1_16_R3.convertItems(nbttagcompound, s, sourceVer, targetVer);
            }
            return nbttagcompound;
        }
    }
    
    private static class DataInspectorItem extends DataInspectorTagged
    {
        private final String[] keys;
        
        DataInspectorItem(final String oclass, final String... astring) {
            super(oclass);
            this.keys = astring;
        }
        
        @Override
        NBTTagCompound inspectChecked(final NBTTagCompound nbttagcompound, final int sourceVer, final int targetVer) {
            for (final String key : this.keys) {
                DataConverters_1_16_R3.convertItem(nbttagcompound, key, sourceVer, targetVer);
            }
            return nbttagcompound;
        }
    }
    
    private static class DataConverterMaterialId implements DataConverter
    {
        private static final String[] materials;
        
        DataConverterMaterialId() {
        }
        
        @Override
        public int getDataVersion() {
            return 102;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (cmp.hasKeyOfType("id", 99)) {
                final short short0 = cmp.getShort("id");
                if (short0 > 0 && short0 < DataConverterMaterialId.materials.length && DataConverterMaterialId.materials[short0] != null) {
                    cmp.setString("id", DataConverterMaterialId.materials[short0]);
                }
            }
            return cmp;
        }
        
        static {
            (materials = new String[2268])[1] = "minecraft:stone";
            DataConverterMaterialId.materials[2] = "minecraft:grass";
            DataConverterMaterialId.materials[3] = "minecraft:dirt";
            DataConverterMaterialId.materials[4] = "minecraft:cobblestone";
            DataConverterMaterialId.materials[5] = "minecraft:planks";
            DataConverterMaterialId.materials[6] = "minecraft:sapling";
            DataConverterMaterialId.materials[7] = "minecraft:bedrock";
            DataConverterMaterialId.materials[8] = "minecraft:flowing_water";
            DataConverterMaterialId.materials[9] = "minecraft:water";
            DataConverterMaterialId.materials[10] = "minecraft:flowing_lava";
            DataConverterMaterialId.materials[11] = "minecraft:lava";
            DataConverterMaterialId.materials[12] = "minecraft:sand";
            DataConverterMaterialId.materials[13] = "minecraft:gravel";
            DataConverterMaterialId.materials[14] = "minecraft:gold_ore";
            DataConverterMaterialId.materials[15] = "minecraft:iron_ore";
            DataConverterMaterialId.materials[16] = "minecraft:coal_ore";
            DataConverterMaterialId.materials[17] = "minecraft:log";
            DataConverterMaterialId.materials[18] = "minecraft:leaves";
            DataConverterMaterialId.materials[19] = "minecraft:sponge";
            DataConverterMaterialId.materials[20] = "minecraft:glass";
            DataConverterMaterialId.materials[21] = "minecraft:lapis_ore";
            DataConverterMaterialId.materials[22] = "minecraft:lapis_block";
            DataConverterMaterialId.materials[23] = "minecraft:dispenser";
            DataConverterMaterialId.materials[24] = "minecraft:sandstone";
            DataConverterMaterialId.materials[25] = "minecraft:noteblock";
            DataConverterMaterialId.materials[27] = "minecraft:golden_rail";
            DataConverterMaterialId.materials[28] = "minecraft:detector_rail";
            DataConverterMaterialId.materials[29] = "minecraft:sticky_piston";
            DataConverterMaterialId.materials[30] = "minecraft:web";
            DataConverterMaterialId.materials[31] = "minecraft:tallgrass";
            DataConverterMaterialId.materials[32] = "minecraft:deadbush";
            DataConverterMaterialId.materials[33] = "minecraft:piston";
            DataConverterMaterialId.materials[35] = "minecraft:wool";
            DataConverterMaterialId.materials[37] = "minecraft:yellow_flower";
            DataConverterMaterialId.materials[38] = "minecraft:red_flower";
            DataConverterMaterialId.materials[39] = "minecraft:brown_mushroom";
            DataConverterMaterialId.materials[40] = "minecraft:red_mushroom";
            DataConverterMaterialId.materials[41] = "minecraft:gold_block";
            DataConverterMaterialId.materials[42] = "minecraft:iron_block";
            DataConverterMaterialId.materials[43] = "minecraft:double_stone_slab";
            DataConverterMaterialId.materials[44] = "minecraft:stone_slab";
            DataConverterMaterialId.materials[45] = "minecraft:brick_block";
            DataConverterMaterialId.materials[46] = "minecraft:tnt";
            DataConverterMaterialId.materials[47] = "minecraft:bookshelf";
            DataConverterMaterialId.materials[48] = "minecraft:mossy_cobblestone";
            DataConverterMaterialId.materials[49] = "minecraft:obsidian";
            DataConverterMaterialId.materials[50] = "minecraft:torch";
            DataConverterMaterialId.materials[51] = "minecraft:fire";
            DataConverterMaterialId.materials[52] = "minecraft:mob_spawner";
            DataConverterMaterialId.materials[53] = "minecraft:oak_stairs";
            DataConverterMaterialId.materials[54] = "minecraft:chest";
            DataConverterMaterialId.materials[56] = "minecraft:diamond_ore";
            DataConverterMaterialId.materials[57] = "minecraft:diamond_block";
            DataConverterMaterialId.materials[58] = "minecraft:crafting_table";
            DataConverterMaterialId.materials[60] = "minecraft:farmland";
            DataConverterMaterialId.materials[61] = "minecraft:furnace";
            DataConverterMaterialId.materials[62] = "minecraft:lit_furnace";
            DataConverterMaterialId.materials[65] = "minecraft:ladder";
            DataConverterMaterialId.materials[66] = "minecraft:rail";
            DataConverterMaterialId.materials[67] = "minecraft:stone_stairs";
            DataConverterMaterialId.materials[69] = "minecraft:lever";
            DataConverterMaterialId.materials[70] = "minecraft:stone_pressure_plate";
            DataConverterMaterialId.materials[72] = "minecraft:wooden_pressure_plate";
            DataConverterMaterialId.materials[73] = "minecraft:redstone_ore";
            DataConverterMaterialId.materials[76] = "minecraft:redstone_torch";
            DataConverterMaterialId.materials[77] = "minecraft:stone_button";
            DataConverterMaterialId.materials[78] = "minecraft:snow_layer";
            DataConverterMaterialId.materials[79] = "minecraft:ice";
            DataConverterMaterialId.materials[80] = "minecraft:snow";
            DataConverterMaterialId.materials[81] = "minecraft:cactus";
            DataConverterMaterialId.materials[82] = "minecraft:clay";
            DataConverterMaterialId.materials[84] = "minecraft:jukebox";
            DataConverterMaterialId.materials[85] = "minecraft:fence";
            DataConverterMaterialId.materials[86] = "minecraft:pumpkin";
            DataConverterMaterialId.materials[87] = "minecraft:netherrack";
            DataConverterMaterialId.materials[88] = "minecraft:soul_sand";
            DataConverterMaterialId.materials[89] = "minecraft:glowstone";
            DataConverterMaterialId.materials[90] = "minecraft:portal";
            DataConverterMaterialId.materials[91] = "minecraft:lit_pumpkin";
            DataConverterMaterialId.materials[95] = "minecraft:stained_glass";
            DataConverterMaterialId.materials[96] = "minecraft:trapdoor";
            DataConverterMaterialId.materials[97] = "minecraft:monster_egg";
            DataConverterMaterialId.materials[98] = "minecraft:stonebrick";
            DataConverterMaterialId.materials[99] = "minecraft:brown_mushroom_block";
            DataConverterMaterialId.materials[100] = "minecraft:red_mushroom_block";
            DataConverterMaterialId.materials[101] = "minecraft:iron_bars";
            DataConverterMaterialId.materials[102] = "minecraft:glass_pane";
            DataConverterMaterialId.materials[103] = "minecraft:melon_block";
            DataConverterMaterialId.materials[106] = "minecraft:vine";
            DataConverterMaterialId.materials[107] = "minecraft:fence_gate";
            DataConverterMaterialId.materials[108] = "minecraft:brick_stairs";
            DataConverterMaterialId.materials[109] = "minecraft:stone_brick_stairs";
            DataConverterMaterialId.materials[110] = "minecraft:mycelium";
            DataConverterMaterialId.materials[111] = "minecraft:waterlily";
            DataConverterMaterialId.materials[112] = "minecraft:nether_brick";
            DataConverterMaterialId.materials[113] = "minecraft:nether_brick_fence";
            DataConverterMaterialId.materials[114] = "minecraft:nether_brick_stairs";
            DataConverterMaterialId.materials[116] = "minecraft:enchanting_table";
            DataConverterMaterialId.materials[119] = "minecraft:end_portal";
            DataConverterMaterialId.materials[120] = "minecraft:end_portal_frame";
            DataConverterMaterialId.materials[121] = "minecraft:end_stone";
            DataConverterMaterialId.materials[122] = "minecraft:dragon_egg";
            DataConverterMaterialId.materials[123] = "minecraft:redstone_lamp";
            DataConverterMaterialId.materials[125] = "minecraft:double_wooden_slab";
            DataConverterMaterialId.materials[126] = "minecraft:wooden_slab";
            DataConverterMaterialId.materials[127] = "minecraft:cocoa";
            DataConverterMaterialId.materials[128] = "minecraft:sandstone_stairs";
            DataConverterMaterialId.materials[129] = "minecraft:emerald_ore";
            DataConverterMaterialId.materials[130] = "minecraft:ender_chest";
            DataConverterMaterialId.materials[131] = "minecraft:tripwire_hook";
            DataConverterMaterialId.materials[133] = "minecraft:emerald_block";
            DataConverterMaterialId.materials[134] = "minecraft:spruce_stairs";
            DataConverterMaterialId.materials[135] = "minecraft:birch_stairs";
            DataConverterMaterialId.materials[136] = "minecraft:jungle_stairs";
            DataConverterMaterialId.materials[137] = "minecraft:command_block";
            DataConverterMaterialId.materials[138] = "minecraft:beacon";
            DataConverterMaterialId.materials[139] = "minecraft:cobblestone_wall";
            DataConverterMaterialId.materials[141] = "minecraft:carrots";
            DataConverterMaterialId.materials[142] = "minecraft:potatoes";
            DataConverterMaterialId.materials[143] = "minecraft:wooden_button";
            DataConverterMaterialId.materials[145] = "minecraft:anvil";
            DataConverterMaterialId.materials[146] = "minecraft:trapped_chest";
            DataConverterMaterialId.materials[147] = "minecraft:light_weighted_pressure_plate";
            DataConverterMaterialId.materials[148] = "minecraft:heavy_weighted_pressure_plate";
            DataConverterMaterialId.materials[151] = "minecraft:daylight_detector";
            DataConverterMaterialId.materials[152] = "minecraft:redstone_block";
            DataConverterMaterialId.materials[153] = "minecraft:quartz_ore";
            DataConverterMaterialId.materials[154] = "minecraft:hopper";
            DataConverterMaterialId.materials[155] = "minecraft:quartz_block";
            DataConverterMaterialId.materials[156] = "minecraft:quartz_stairs";
            DataConverterMaterialId.materials[157] = "minecraft:activator_rail";
            DataConverterMaterialId.materials[158] = "minecraft:dropper";
            DataConverterMaterialId.materials[159] = "minecraft:stained_hardened_clay";
            DataConverterMaterialId.materials[160] = "minecraft:stained_glass_pane";
            DataConverterMaterialId.materials[161] = "minecraft:leaves2";
            DataConverterMaterialId.materials[162] = "minecraft:log2";
            DataConverterMaterialId.materials[163] = "minecraft:acacia_stairs";
            DataConverterMaterialId.materials[164] = "minecraft:dark_oak_stairs";
            DataConverterMaterialId.materials[170] = "minecraft:hay_block";
            DataConverterMaterialId.materials[171] = "minecraft:carpet";
            DataConverterMaterialId.materials[172] = "minecraft:hardened_clay";
            DataConverterMaterialId.materials[173] = "minecraft:coal_block";
            DataConverterMaterialId.materials[174] = "minecraft:packed_ice";
            DataConverterMaterialId.materials[175] = "minecraft:double_plant";
            DataConverterMaterialId.materials[256] = "minecraft:iron_shovel";
            DataConverterMaterialId.materials[257] = "minecraft:iron_pickaxe";
            DataConverterMaterialId.materials[258] = "minecraft:iron_axe";
            DataConverterMaterialId.materials[259] = "minecraft:flint_and_steel";
            DataConverterMaterialId.materials[260] = "minecraft:apple";
            DataConverterMaterialId.materials[261] = "minecraft:bow";
            DataConverterMaterialId.materials[262] = "minecraft:arrow";
            DataConverterMaterialId.materials[263] = "minecraft:coal";
            DataConverterMaterialId.materials[264] = "minecraft:diamond";
            DataConverterMaterialId.materials[265] = "minecraft:iron_ingot";
            DataConverterMaterialId.materials[266] = "minecraft:gold_ingot";
            DataConverterMaterialId.materials[267] = "minecraft:iron_sword";
            DataConverterMaterialId.materials[268] = "minecraft:wooden_sword";
            DataConverterMaterialId.materials[269] = "minecraft:wooden_shovel";
            DataConverterMaterialId.materials[270] = "minecraft:wooden_pickaxe";
            DataConverterMaterialId.materials[271] = "minecraft:wooden_axe";
            DataConverterMaterialId.materials[272] = "minecraft:stone_sword";
            DataConverterMaterialId.materials[273] = "minecraft:stone_shovel";
            DataConverterMaterialId.materials[274] = "minecraft:stone_pickaxe";
            DataConverterMaterialId.materials[275] = "minecraft:stone_axe";
            DataConverterMaterialId.materials[276] = "minecraft:diamond_sword";
            DataConverterMaterialId.materials[277] = "minecraft:diamond_shovel";
            DataConverterMaterialId.materials[278] = "minecraft:diamond_pickaxe";
            DataConverterMaterialId.materials[279] = "minecraft:diamond_axe";
            DataConverterMaterialId.materials[280] = "minecraft:stick";
            DataConverterMaterialId.materials[281] = "minecraft:bowl";
            DataConverterMaterialId.materials[282] = "minecraft:mushroom_stew";
            DataConverterMaterialId.materials[283] = "minecraft:golden_sword";
            DataConverterMaterialId.materials[284] = "minecraft:golden_shovel";
            DataConverterMaterialId.materials[285] = "minecraft:golden_pickaxe";
            DataConverterMaterialId.materials[286] = "minecraft:golden_axe";
            DataConverterMaterialId.materials[287] = "minecraft:string";
            DataConverterMaterialId.materials[288] = "minecraft:feather";
            DataConverterMaterialId.materials[289] = "minecraft:gunpowder";
            DataConverterMaterialId.materials[290] = "minecraft:wooden_hoe";
            DataConverterMaterialId.materials[291] = "minecraft:stone_hoe";
            DataConverterMaterialId.materials[292] = "minecraft:iron_hoe";
            DataConverterMaterialId.materials[293] = "minecraft:diamond_hoe";
            DataConverterMaterialId.materials[294] = "minecraft:golden_hoe";
            DataConverterMaterialId.materials[295] = "minecraft:wheat_seeds";
            DataConverterMaterialId.materials[296] = "minecraft:wheat";
            DataConverterMaterialId.materials[297] = "minecraft:bread";
            DataConverterMaterialId.materials[298] = "minecraft:leather_helmet";
            DataConverterMaterialId.materials[299] = "minecraft:leather_chestplate";
            DataConverterMaterialId.materials[300] = "minecraft:leather_leggings";
            DataConverterMaterialId.materials[301] = "minecraft:leather_boots";
            DataConverterMaterialId.materials[302] = "minecraft:chainmail_helmet";
            DataConverterMaterialId.materials[303] = "minecraft:chainmail_chestplate";
            DataConverterMaterialId.materials[304] = "minecraft:chainmail_leggings";
            DataConverterMaterialId.materials[305] = "minecraft:chainmail_boots";
            DataConverterMaterialId.materials[306] = "minecraft:iron_helmet";
            DataConverterMaterialId.materials[307] = "minecraft:iron_chestplate";
            DataConverterMaterialId.materials[308] = "minecraft:iron_leggings";
            DataConverterMaterialId.materials[309] = "minecraft:iron_boots";
            DataConverterMaterialId.materials[310] = "minecraft:diamond_helmet";
            DataConverterMaterialId.materials[311] = "minecraft:diamond_chestplate";
            DataConverterMaterialId.materials[312] = "minecraft:diamond_leggings";
            DataConverterMaterialId.materials[313] = "minecraft:diamond_boots";
            DataConverterMaterialId.materials[314] = "minecraft:golden_helmet";
            DataConverterMaterialId.materials[315] = "minecraft:golden_chestplate";
            DataConverterMaterialId.materials[316] = "minecraft:golden_leggings";
            DataConverterMaterialId.materials[317] = "minecraft:golden_boots";
            DataConverterMaterialId.materials[318] = "minecraft:flint";
            DataConverterMaterialId.materials[319] = "minecraft:porkchop";
            DataConverterMaterialId.materials[320] = "minecraft:cooked_porkchop";
            DataConverterMaterialId.materials[321] = "minecraft:painting";
            DataConverterMaterialId.materials[322] = "minecraft:golden_apple";
            DataConverterMaterialId.materials[323] = "minecraft:sign";
            DataConverterMaterialId.materials[324] = "minecraft:wooden_door";
            DataConverterMaterialId.materials[325] = "minecraft:bucket";
            DataConverterMaterialId.materials[326] = "minecraft:water_bucket";
            DataConverterMaterialId.materials[327] = "minecraft:lava_bucket";
            DataConverterMaterialId.materials[328] = "minecraft:minecart";
            DataConverterMaterialId.materials[329] = "minecraft:saddle";
            DataConverterMaterialId.materials[330] = "minecraft:iron_door";
            DataConverterMaterialId.materials[331] = "minecraft:redstone";
            DataConverterMaterialId.materials[332] = "minecraft:snowball";
            DataConverterMaterialId.materials[333] = "minecraft:boat";
            DataConverterMaterialId.materials[334] = "minecraft:leather";
            DataConverterMaterialId.materials[335] = "minecraft:milk_bucket";
            DataConverterMaterialId.materials[336] = "minecraft:brick";
            DataConverterMaterialId.materials[337] = "minecraft:clay_ball";
            DataConverterMaterialId.materials[338] = "minecraft:reeds";
            DataConverterMaterialId.materials[339] = "minecraft:paper";
            DataConverterMaterialId.materials[340] = "minecraft:book";
            DataConverterMaterialId.materials[341] = "minecraft:slime_ball";
            DataConverterMaterialId.materials[342] = "minecraft:chest_minecart";
            DataConverterMaterialId.materials[343] = "minecraft:furnace_minecart";
            DataConverterMaterialId.materials[344] = "minecraft:egg";
            DataConverterMaterialId.materials[345] = "minecraft:compass";
            DataConverterMaterialId.materials[346] = "minecraft:fishing_rod";
            DataConverterMaterialId.materials[347] = "minecraft:clock";
            DataConverterMaterialId.materials[348] = "minecraft:glowstone_dust";
            DataConverterMaterialId.materials[349] = "minecraft:fish";
            DataConverterMaterialId.materials[350] = "minecraft:cooked_fish";
            DataConverterMaterialId.materials[351] = "minecraft:dye";
            DataConverterMaterialId.materials[352] = "minecraft:bone";
            DataConverterMaterialId.materials[353] = "minecraft:sugar";
            DataConverterMaterialId.materials[354] = "minecraft:cake";
            DataConverterMaterialId.materials[355] = "minecraft:bed";
            DataConverterMaterialId.materials[356] = "minecraft:repeater";
            DataConverterMaterialId.materials[357] = "minecraft:cookie";
            DataConverterMaterialId.materials[358] = "minecraft:filled_map";
            DataConverterMaterialId.materials[359] = "minecraft:shears";
            DataConverterMaterialId.materials[360] = "minecraft:melon";
            DataConverterMaterialId.materials[361] = "minecraft:pumpkin_seeds";
            DataConverterMaterialId.materials[362] = "minecraft:melon_seeds";
            DataConverterMaterialId.materials[363] = "minecraft:beef";
            DataConverterMaterialId.materials[364] = "minecraft:cooked_beef";
            DataConverterMaterialId.materials[365] = "minecraft:chicken";
            DataConverterMaterialId.materials[366] = "minecraft:cooked_chicken";
            DataConverterMaterialId.materials[367] = "minecraft:rotten_flesh";
            DataConverterMaterialId.materials[368] = "minecraft:ender_pearl";
            DataConverterMaterialId.materials[369] = "minecraft:blaze_rod";
            DataConverterMaterialId.materials[370] = "minecraft:ghast_tear";
            DataConverterMaterialId.materials[371] = "minecraft:gold_nugget";
            DataConverterMaterialId.materials[372] = "minecraft:nether_wart";
            DataConverterMaterialId.materials[373] = "minecraft:potion";
            DataConverterMaterialId.materials[374] = "minecraft:glass_bottle";
            DataConverterMaterialId.materials[375] = "minecraft:spider_eye";
            DataConverterMaterialId.materials[376] = "minecraft:fermented_spider_eye";
            DataConverterMaterialId.materials[377] = "minecraft:blaze_powder";
            DataConverterMaterialId.materials[378] = "minecraft:magma_cream";
            DataConverterMaterialId.materials[379] = "minecraft:brewing_stand";
            DataConverterMaterialId.materials[380] = "minecraft:cauldron";
            DataConverterMaterialId.materials[381] = "minecraft:ender_eye";
            DataConverterMaterialId.materials[382] = "minecraft:speckled_melon";
            DataConverterMaterialId.materials[383] = "minecraft:spawn_egg";
            DataConverterMaterialId.materials[384] = "minecraft:experience_bottle";
            DataConverterMaterialId.materials[385] = "minecraft:fire_charge";
            DataConverterMaterialId.materials[386] = "minecraft:writable_book";
            DataConverterMaterialId.materials[387] = "minecraft:written_book";
            DataConverterMaterialId.materials[388] = "minecraft:emerald";
            DataConverterMaterialId.materials[389] = "minecraft:item_frame";
            DataConverterMaterialId.materials[390] = "minecraft:flower_pot";
            DataConverterMaterialId.materials[391] = "minecraft:carrot";
            DataConverterMaterialId.materials[392] = "minecraft:potato";
            DataConverterMaterialId.materials[393] = "minecraft:baked_potato";
            DataConverterMaterialId.materials[394] = "minecraft:poisonous_potato";
            DataConverterMaterialId.materials[395] = "minecraft:map";
            DataConverterMaterialId.materials[396] = "minecraft:golden_carrot";
            DataConverterMaterialId.materials[397] = "minecraft:skull";
            DataConverterMaterialId.materials[398] = "minecraft:carrot_on_a_stick";
            DataConverterMaterialId.materials[399] = "minecraft:nether_star";
            DataConverterMaterialId.materials[400] = "minecraft:pumpkin_pie";
            DataConverterMaterialId.materials[401] = "minecraft:fireworks";
            DataConverterMaterialId.materials[402] = "minecraft:firework_charge";
            DataConverterMaterialId.materials[403] = "minecraft:enchanted_book";
            DataConverterMaterialId.materials[404] = "minecraft:comparator";
            DataConverterMaterialId.materials[405] = "minecraft:netherbrick";
            DataConverterMaterialId.materials[406] = "minecraft:quartz";
            DataConverterMaterialId.materials[407] = "minecraft:tnt_minecart";
            DataConverterMaterialId.materials[408] = "minecraft:hopper_minecart";
            DataConverterMaterialId.materials[417] = "minecraft:iron_horse_armor";
            DataConverterMaterialId.materials[418] = "minecraft:golden_horse_armor";
            DataConverterMaterialId.materials[419] = "minecraft:diamond_horse_armor";
            DataConverterMaterialId.materials[420] = "minecraft:lead";
            DataConverterMaterialId.materials[421] = "minecraft:name_tag";
            DataConverterMaterialId.materials[422] = "minecraft:command_block_minecart";
            DataConverterMaterialId.materials[2256] = "minecraft:record_13";
            DataConverterMaterialId.materials[2257] = "minecraft:record_cat";
            DataConverterMaterialId.materials[2258] = "minecraft:record_blocks";
            DataConverterMaterialId.materials[2259] = "minecraft:record_chirp";
            DataConverterMaterialId.materials[2260] = "minecraft:record_far";
            DataConverterMaterialId.materials[2261] = "minecraft:record_mall";
            DataConverterMaterialId.materials[2262] = "minecraft:record_mellohi";
            DataConverterMaterialId.materials[2263] = "minecraft:record_stal";
            DataConverterMaterialId.materials[2264] = "minecraft:record_strad";
            DataConverterMaterialId.materials[2265] = "minecraft:record_ward";
            DataConverterMaterialId.materials[2266] = "minecraft:record_11";
            DataConverterMaterialId.materials[2267] = "minecraft:record_wait";
            DataConverterMaterialId.materials[409] = "minecraft:prismarine_shard";
            DataConverterMaterialId.materials[410] = "minecraft:prismarine_crystals";
            DataConverterMaterialId.materials[411] = "minecraft:rabbit";
            DataConverterMaterialId.materials[412] = "minecraft:cooked_rabbit";
            DataConverterMaterialId.materials[413] = "minecraft:rabbit_stew";
            DataConverterMaterialId.materials[414] = "minecraft:rabbit_foot";
            DataConverterMaterialId.materials[415] = "minecraft:rabbit_hide";
            DataConverterMaterialId.materials[416] = "minecraft:armor_stand";
            DataConverterMaterialId.materials[423] = "minecraft:mutton";
            DataConverterMaterialId.materials[424] = "minecraft:cooked_mutton";
            DataConverterMaterialId.materials[425] = "minecraft:banner";
            DataConverterMaterialId.materials[426] = "minecraft:end_crystal";
            DataConverterMaterialId.materials[427] = "minecraft:spruce_door";
            DataConverterMaterialId.materials[428] = "minecraft:birch_door";
            DataConverterMaterialId.materials[429] = "minecraft:jungle_door";
            DataConverterMaterialId.materials[430] = "minecraft:acacia_door";
            DataConverterMaterialId.materials[431] = "minecraft:dark_oak_door";
            DataConverterMaterialId.materials[432] = "minecraft:chorus_fruit";
            DataConverterMaterialId.materials[433] = "minecraft:chorus_fruit_popped";
            DataConverterMaterialId.materials[434] = "minecraft:beetroot";
            DataConverterMaterialId.materials[435] = "minecraft:beetroot_seeds";
            DataConverterMaterialId.materials[436] = "minecraft:beetroot_soup";
            DataConverterMaterialId.materials[437] = "minecraft:dragon_breath";
            DataConverterMaterialId.materials[438] = "minecraft:splash_potion";
            DataConverterMaterialId.materials[439] = "minecraft:spectral_arrow";
            DataConverterMaterialId.materials[440] = "minecraft:tipped_arrow";
            DataConverterMaterialId.materials[441] = "minecraft:lingering_potion";
            DataConverterMaterialId.materials[442] = "minecraft:shield";
            DataConverterMaterialId.materials[443] = "minecraft:elytra";
            DataConverterMaterialId.materials[444] = "minecraft:spruce_boat";
            DataConverterMaterialId.materials[445] = "minecraft:birch_boat";
            DataConverterMaterialId.materials[446] = "minecraft:jungle_boat";
            DataConverterMaterialId.materials[447] = "minecraft:acacia_boat";
            DataConverterMaterialId.materials[448] = "minecraft:dark_oak_boat";
            DataConverterMaterialId.materials[449] = "minecraft:totem_of_undying";
            DataConverterMaterialId.materials[450] = "minecraft:shulker_shell";
            DataConverterMaterialId.materials[452] = "minecraft:iron_nugget";
            DataConverterMaterialId.materials[453] = "minecraft:knowledge_book";
        }
    }
    
    private static class DataConverterArmorStand implements DataConverter
    {
        DataConverterArmorStand() {
        }
        
        @Override
        public int getDataVersion() {
            return 147;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("ArmorStand".equals(cmp.getString("id")) && cmp.getBoolean("Silent") && !cmp.getBoolean("Marker")) {
                cmp.remove("Silent");
            }
            return cmp;
        }
    }
    
    private static class DataConverterBanner implements DataConverter
    {
        DataConverterBanner() {
        }
        
        @Override
        public int getDataVersion() {
            return 804;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:banner".equals(cmp.getString("id")) && cmp.hasKeyOfType("tag", 10)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                if (nbttagcompound1.hasKeyOfType("BlockEntityTag", 10)) {
                    final NBTTagCompound nbttagcompound2 = nbttagcompound1.getCompound("BlockEntityTag");
                    if (nbttagcompound2.hasKeyOfType("Base", 99)) {
                        cmp.setShort("Damage", (short)(nbttagcompound2.getShort("Base") & 0xF));
                        if (nbttagcompound1.hasKeyOfType("display", 10)) {
                            final NBTTagCompound nbttagcompound3 = nbttagcompound1.getCompound("display");
                            if (nbttagcompound3.hasKeyOfType("Lore", 9)) {
                                final NBTTagList nbttaglist = nbttagcompound3.getList("Lore", 8);
                                if (nbttaglist.size() == 1 && "(+NBT)".equals(nbttaglist.getString(0))) {
                                    return cmp;
                                }
                            }
                        }
                        nbttagcompound2.remove("Base");
                        if (nbttagcompound2.isEmpty()) {
                            nbttagcompound1.remove("BlockEntityTag");
                        }
                        if (nbttagcompound1.isEmpty()) {
                            cmp.remove("tag");
                        }
                    }
                }
            }
            return cmp;
        }
    }
    
    private static class DataConverterPotionId implements DataConverter
    {
        private static final String[] potions;
        
        DataConverterPotionId() {
        }
        
        @Override
        public int getDataVersion() {
            return 102;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:potion".equals(cmp.getString("id"))) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                final short short0 = cmp.getShort("Damage");
                if (!nbttagcompound1.hasKeyOfType("Potion", 8)) {
                    final String s = DataConverterPotionId.potions[short0 & 0x7F];
                    nbttagcompound1.setString("Potion", (s == null) ? "minecraft:water" : s);
                    cmp.set("tag", (NBTBase)nbttagcompound1);
                    if ((short0 & 0x4000) == 0x4000) {
                        cmp.setString("id", "minecraft:splash_potion");
                    }
                }
                if (short0 != 0) {
                    cmp.setShort("Damage", (short)0);
                }
            }
            return cmp;
        }
        
        static {
            (potions = new String[128])[0] = "minecraft:water";
            DataConverterPotionId.potions[1] = "minecraft:regeneration";
            DataConverterPotionId.potions[2] = "minecraft:swiftness";
            DataConverterPotionId.potions[3] = "minecraft:fire_resistance";
            DataConverterPotionId.potions[4] = "minecraft:poison";
            DataConverterPotionId.potions[5] = "minecraft:healing";
            DataConverterPotionId.potions[6] = "minecraft:night_vision";
            DataConverterPotionId.potions[7] = null;
            DataConverterPotionId.potions[8] = "minecraft:weakness";
            DataConverterPotionId.potions[9] = "minecraft:strength";
            DataConverterPotionId.potions[10] = "minecraft:slowness";
            DataConverterPotionId.potions[11] = "minecraft:leaping";
            DataConverterPotionId.potions[12] = "minecraft:harming";
            DataConverterPotionId.potions[13] = "minecraft:water_breathing";
            DataConverterPotionId.potions[14] = "minecraft:invisibility";
            DataConverterPotionId.potions[15] = null;
            DataConverterPotionId.potions[16] = "minecraft:awkward";
            DataConverterPotionId.potions[17] = "minecraft:regeneration";
            DataConverterPotionId.potions[18] = "minecraft:swiftness";
            DataConverterPotionId.potions[19] = "minecraft:fire_resistance";
            DataConverterPotionId.potions[20] = "minecraft:poison";
            DataConverterPotionId.potions[21] = "minecraft:healing";
            DataConverterPotionId.potions[22] = "minecraft:night_vision";
            DataConverterPotionId.potions[23] = null;
            DataConverterPotionId.potions[24] = "minecraft:weakness";
            DataConverterPotionId.potions[25] = "minecraft:strength";
            DataConverterPotionId.potions[26] = "minecraft:slowness";
            DataConverterPotionId.potions[27] = "minecraft:leaping";
            DataConverterPotionId.potions[28] = "minecraft:harming";
            DataConverterPotionId.potions[29] = "minecraft:water_breathing";
            DataConverterPotionId.potions[30] = "minecraft:invisibility";
            DataConverterPotionId.potions[31] = null;
            DataConverterPotionId.potions[32] = "minecraft:thick";
            DataConverterPotionId.potions[33] = "minecraft:strong_regeneration";
            DataConverterPotionId.potions[34] = "minecraft:strong_swiftness";
            DataConverterPotionId.potions[35] = "minecraft:fire_resistance";
            DataConverterPotionId.potions[36] = "minecraft:strong_poison";
            DataConverterPotionId.potions[37] = "minecraft:strong_healing";
            DataConverterPotionId.potions[38] = "minecraft:night_vision";
            DataConverterPotionId.potions[39] = null;
            DataConverterPotionId.potions[40] = "minecraft:weakness";
            DataConverterPotionId.potions[41] = "minecraft:strong_strength";
            DataConverterPotionId.potions[42] = "minecraft:slowness";
            DataConverterPotionId.potions[43] = "minecraft:strong_leaping";
            DataConverterPotionId.potions[44] = "minecraft:strong_harming";
            DataConverterPotionId.potions[45] = "minecraft:water_breathing";
            DataConverterPotionId.potions[46] = "minecraft:invisibility";
            DataConverterPotionId.potions[47] = null;
            DataConverterPotionId.potions[48] = null;
            DataConverterPotionId.potions[49] = "minecraft:strong_regeneration";
            DataConverterPotionId.potions[50] = "minecraft:strong_swiftness";
            DataConverterPotionId.potions[51] = "minecraft:fire_resistance";
            DataConverterPotionId.potions[52] = "minecraft:strong_poison";
            DataConverterPotionId.potions[53] = "minecraft:strong_healing";
            DataConverterPotionId.potions[54] = "minecraft:night_vision";
            DataConverterPotionId.potions[55] = null;
            DataConverterPotionId.potions[56] = "minecraft:weakness";
            DataConverterPotionId.potions[57] = "minecraft:strong_strength";
            DataConverterPotionId.potions[58] = "minecraft:slowness";
            DataConverterPotionId.potions[59] = "minecraft:strong_leaping";
            DataConverterPotionId.potions[60] = "minecraft:strong_harming";
            DataConverterPotionId.potions[61] = "minecraft:water_breathing";
            DataConverterPotionId.potions[62] = "minecraft:invisibility";
            DataConverterPotionId.potions[63] = null;
            DataConverterPotionId.potions[64] = "minecraft:mundane";
            DataConverterPotionId.potions[65] = "minecraft:long_regeneration";
            DataConverterPotionId.potions[66] = "minecraft:long_swiftness";
            DataConverterPotionId.potions[67] = "minecraft:long_fire_resistance";
            DataConverterPotionId.potions[68] = "minecraft:long_poison";
            DataConverterPotionId.potions[69] = "minecraft:healing";
            DataConverterPotionId.potions[70] = "minecraft:long_night_vision";
            DataConverterPotionId.potions[71] = null;
            DataConverterPotionId.potions[72] = "minecraft:long_weakness";
            DataConverterPotionId.potions[73] = "minecraft:long_strength";
            DataConverterPotionId.potions[74] = "minecraft:long_slowness";
            DataConverterPotionId.potions[75] = "minecraft:long_leaping";
            DataConverterPotionId.potions[76] = "minecraft:harming";
            DataConverterPotionId.potions[77] = "minecraft:long_water_breathing";
            DataConverterPotionId.potions[78] = "minecraft:long_invisibility";
            DataConverterPotionId.potions[79] = null;
            DataConverterPotionId.potions[80] = "minecraft:awkward";
            DataConverterPotionId.potions[81] = "minecraft:long_regeneration";
            DataConverterPotionId.potions[82] = "minecraft:long_swiftness";
            DataConverterPotionId.potions[83] = "minecraft:long_fire_resistance";
            DataConverterPotionId.potions[84] = "minecraft:long_poison";
            DataConverterPotionId.potions[85] = "minecraft:healing";
            DataConverterPotionId.potions[86] = "minecraft:long_night_vision";
            DataConverterPotionId.potions[87] = null;
            DataConverterPotionId.potions[88] = "minecraft:long_weakness";
            DataConverterPotionId.potions[89] = "minecraft:long_strength";
            DataConverterPotionId.potions[90] = "minecraft:long_slowness";
            DataConverterPotionId.potions[91] = "minecraft:long_leaping";
            DataConverterPotionId.potions[92] = "minecraft:harming";
            DataConverterPotionId.potions[93] = "minecraft:long_water_breathing";
            DataConverterPotionId.potions[94] = "minecraft:long_invisibility";
            DataConverterPotionId.potions[95] = null;
            DataConverterPotionId.potions[96] = "minecraft:thick";
            DataConverterPotionId.potions[97] = "minecraft:regeneration";
            DataConverterPotionId.potions[98] = "minecraft:swiftness";
            DataConverterPotionId.potions[99] = "minecraft:long_fire_resistance";
            DataConverterPotionId.potions[100] = "minecraft:poison";
            DataConverterPotionId.potions[101] = "minecraft:strong_healing";
            DataConverterPotionId.potions[102] = "minecraft:long_night_vision";
            DataConverterPotionId.potions[103] = null;
            DataConverterPotionId.potions[104] = "minecraft:long_weakness";
            DataConverterPotionId.potions[105] = "minecraft:strength";
            DataConverterPotionId.potions[106] = "minecraft:long_slowness";
            DataConverterPotionId.potions[107] = "minecraft:leaping";
            DataConverterPotionId.potions[108] = "minecraft:strong_harming";
            DataConverterPotionId.potions[109] = "minecraft:long_water_breathing";
            DataConverterPotionId.potions[110] = "minecraft:long_invisibility";
            DataConverterPotionId.potions[111] = null;
            DataConverterPotionId.potions[112] = null;
            DataConverterPotionId.potions[113] = "minecraft:regeneration";
            DataConverterPotionId.potions[114] = "minecraft:swiftness";
            DataConverterPotionId.potions[115] = "minecraft:long_fire_resistance";
            DataConverterPotionId.potions[116] = "minecraft:poison";
            DataConverterPotionId.potions[117] = "minecraft:strong_healing";
            DataConverterPotionId.potions[118] = "minecraft:long_night_vision";
            DataConverterPotionId.potions[119] = null;
            DataConverterPotionId.potions[120] = "minecraft:long_weakness";
            DataConverterPotionId.potions[121] = "minecraft:strength";
            DataConverterPotionId.potions[122] = "minecraft:long_slowness";
            DataConverterPotionId.potions[123] = "minecraft:leaping";
            DataConverterPotionId.potions[124] = "minecraft:strong_harming";
            DataConverterPotionId.potions[125] = "minecraft:long_water_breathing";
            DataConverterPotionId.potions[126] = "minecraft:long_invisibility";
            DataConverterPotionId.potions[127] = null;
        }
    }
    
    private static class DataConverterSpawnEgg implements DataConverter
    {
        private static final String[] eggs;
        
        DataConverterSpawnEgg() {
        }
        
        @Override
        public int getDataVersion() {
            return 105;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:spawn_egg".equals(cmp.getString("id"))) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                final NBTTagCompound nbttagcompound2 = nbttagcompound1.getCompound("EntityTag");
                final short short0 = cmp.getShort("Damage");
                if (!nbttagcompound2.hasKeyOfType("id", 8)) {
                    final String s = DataConverterSpawnEgg.eggs[short0 & 0xFF];
                    if (s != null) {
                        nbttagcompound2.setString("id", s);
                        nbttagcompound1.set("EntityTag", (NBTBase)nbttagcompound2);
                        cmp.set("tag", (NBTBase)nbttagcompound1);
                    }
                }
                if (short0 != 0) {
                    cmp.setShort("Damage", (short)0);
                }
            }
            return cmp;
        }
        
        static {
            (eggs = new String[256])[1] = "Item";
            DataConverterSpawnEgg.eggs[2] = "XPOrb";
            DataConverterSpawnEgg.eggs[7] = "ThrownEgg";
            DataConverterSpawnEgg.eggs[8] = "LeashKnot";
            DataConverterSpawnEgg.eggs[9] = "Painting";
            DataConverterSpawnEgg.eggs[10] = "Arrow";
            DataConverterSpawnEgg.eggs[11] = "Snowball";
            DataConverterSpawnEgg.eggs[12] = "Fireball";
            DataConverterSpawnEgg.eggs[13] = "SmallFireball";
            DataConverterSpawnEgg.eggs[14] = "ThrownEnderpearl";
            DataConverterSpawnEgg.eggs[15] = "EyeOfEnderSignal";
            DataConverterSpawnEgg.eggs[16] = "ThrownPotion";
            DataConverterSpawnEgg.eggs[17] = "ThrownExpBottle";
            DataConverterSpawnEgg.eggs[18] = "ItemFrame";
            DataConverterSpawnEgg.eggs[19] = "WitherSkull";
            DataConverterSpawnEgg.eggs[20] = "PrimedTnt";
            DataConverterSpawnEgg.eggs[21] = "FallingSand";
            DataConverterSpawnEgg.eggs[22] = "FireworksRocketEntity";
            DataConverterSpawnEgg.eggs[23] = "TippedArrow";
            DataConverterSpawnEgg.eggs[24] = "SpectralArrow";
            DataConverterSpawnEgg.eggs[25] = "ShulkerBullet";
            DataConverterSpawnEgg.eggs[26] = "DragonFireball";
            DataConverterSpawnEgg.eggs[30] = "ArmorStand";
            DataConverterSpawnEgg.eggs[41] = "Boat";
            DataConverterSpawnEgg.eggs[42] = "MinecartRideable";
            DataConverterSpawnEgg.eggs[43] = "MinecartChest";
            DataConverterSpawnEgg.eggs[44] = "MinecartFurnace";
            DataConverterSpawnEgg.eggs[45] = "MinecartTNT";
            DataConverterSpawnEgg.eggs[46] = "MinecartHopper";
            DataConverterSpawnEgg.eggs[47] = "MinecartSpawner";
            DataConverterSpawnEgg.eggs[40] = "MinecartCommandBlock";
            DataConverterSpawnEgg.eggs[48] = "Mob";
            DataConverterSpawnEgg.eggs[49] = "Monster";
            DataConverterSpawnEgg.eggs[50] = "Creeper";
            DataConverterSpawnEgg.eggs[51] = "Skeleton";
            DataConverterSpawnEgg.eggs[52] = "Spider";
            DataConverterSpawnEgg.eggs[53] = "Giant";
            DataConverterSpawnEgg.eggs[54] = "Zombie";
            DataConverterSpawnEgg.eggs[55] = "Slime";
            DataConverterSpawnEgg.eggs[56] = "Ghast";
            DataConverterSpawnEgg.eggs[57] = "PigZombie";
            DataConverterSpawnEgg.eggs[58] = "Enderman";
            DataConverterSpawnEgg.eggs[59] = "CaveSpider";
            DataConverterSpawnEgg.eggs[60] = "Silverfish";
            DataConverterSpawnEgg.eggs[61] = "Blaze";
            DataConverterSpawnEgg.eggs[62] = "LavaSlime";
            DataConverterSpawnEgg.eggs[63] = "EnderDragon";
            DataConverterSpawnEgg.eggs[64] = "WitherBoss";
            DataConverterSpawnEgg.eggs[65] = "Bat";
            DataConverterSpawnEgg.eggs[66] = "Witch";
            DataConverterSpawnEgg.eggs[67] = "Endermite";
            DataConverterSpawnEgg.eggs[68] = "Guardian";
            DataConverterSpawnEgg.eggs[69] = "Shulker";
            DataConverterSpawnEgg.eggs[90] = "Pig";
            DataConverterSpawnEgg.eggs[91] = "Sheep";
            DataConverterSpawnEgg.eggs[92] = "Cow";
            DataConverterSpawnEgg.eggs[93] = "Chicken";
            DataConverterSpawnEgg.eggs[94] = "Squid";
            DataConverterSpawnEgg.eggs[95] = "Wolf";
            DataConverterSpawnEgg.eggs[96] = "MushroomCow";
            DataConverterSpawnEgg.eggs[97] = "SnowMan";
            DataConverterSpawnEgg.eggs[98] = "Ozelot";
            DataConverterSpawnEgg.eggs[99] = "VillagerGolem";
            DataConverterSpawnEgg.eggs[100] = "EntityHorse";
            DataConverterSpawnEgg.eggs[101] = "Rabbit";
            DataConverterSpawnEgg.eggs[120] = "Villager";
            DataConverterSpawnEgg.eggs[200] = "EnderCrystal";
        }
    }
    
    private static class DataConverterMinecart implements DataConverter
    {
        private static final List<String> a;
        
        DataConverterMinecart() {
        }
        
        @Override
        public int getDataVersion() {
            return 106;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("Minecart".equals(cmp.getString("id"))) {
                String s = "MinecartRideable";
                final int i = cmp.getInt("Type");
                if (i > 0 && i < DataConverterMinecart.a.size()) {
                    s = DataConverterMinecart.a.get(i);
                }
                cmp.setString("id", s);
                cmp.remove("Type");
            }
            return cmp;
        }
        
        static {
            a = Lists.newArrayList((Object[])new String[] { "MinecartRideable", "MinecartChest", "MinecartFurnace", "MinecartTNT", "MinecartSpawner", "MinecartHopper", "MinecartCommandBlock" });
        }
    }
    
    private static class DataConverterMobSpawner implements DataConverter
    {
        DataConverterMobSpawner() {
        }
        
        @Override
        public int getDataVersion() {
            return 107;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (!"MobSpawner".equals(cmp.getString("id"))) {
                return cmp;
            }
            if (cmp.hasKeyOfType("EntityId", 8)) {
                final String s = cmp.getString("EntityId");
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("SpawnData");
                nbttagcompound1.setString("id", s.isEmpty() ? "Pig" : s);
                cmp.set("SpawnData", (NBTBase)nbttagcompound1);
                cmp.remove("EntityId");
            }
            if (cmp.hasKeyOfType("SpawnPotentials", 9)) {
                final NBTTagList nbttaglist = cmp.getList("SpawnPotentials", 10);
                for (int i = 0; i < nbttaglist.size(); ++i) {
                    final NBTTagCompound nbttagcompound2 = nbttaglist.getCompound(i);
                    if (nbttagcompound2.hasKeyOfType("Type", 8)) {
                        final NBTTagCompound nbttagcompound3 = nbttagcompound2.getCompound("Properties");
                        nbttagcompound3.setString("id", nbttagcompound2.getString("Type"));
                        nbttagcompound2.set("Entity", (NBTBase)nbttagcompound3);
                        nbttagcompound2.remove("Type");
                        nbttagcompound2.remove("Properties");
                    }
                }
            }
            return cmp;
        }
    }
    
    private static class DataConverterUUID implements DataConverter
    {
        DataConverterUUID() {
        }
        
        @Override
        public int getDataVersion() {
            return 108;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (cmp.hasKeyOfType("UUID", 8)) {
                cmp.a("UUID", UUID.fromString(cmp.getString("UUID")));
            }
            return cmp;
        }
    }
    
    private static class DataConverterHealth implements DataConverter
    {
        private static final Set<String> a;
        
        DataConverterHealth() {
        }
        
        @Override
        public int getDataVersion() {
            return 109;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (DataConverterHealth.a.contains(cmp.getString("id"))) {
                float f;
                if (cmp.hasKeyOfType("HealF", 99)) {
                    f = cmp.getFloat("HealF");
                    cmp.remove("HealF");
                }
                else {
                    if (!cmp.hasKeyOfType("Health", 99)) {
                        return cmp;
                    }
                    f = cmp.getFloat("Health");
                }
                cmp.setFloat("Health", f);
            }
            return cmp;
        }
        
        static {
            a = Sets.newHashSet((Object[])new String[] { "ArmorStand", "Bat", "Blaze", "CaveSpider", "Chicken", "Cow", "Creeper", "EnderDragon", "Enderman", "Endermite", "EntityHorse", "Ghast", "Giant", "Guardian", "LavaSlime", "MushroomCow", "Ozelot", "Pig", "PigZombie", "Rabbit", "Sheep", "Shulker", "Silverfish", "Skeleton", "Slime", "SnowMan", "Spider", "Squid", "Villager", "VillagerGolem", "Witch", "WitherBoss", "Wolf", "Zombie" });
        }
    }
    
    private static class DataConverterSaddle implements DataConverter
    {
        DataConverterSaddle() {
        }
        
        @Override
        public int getDataVersion() {
            return 110;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("EntityHorse".equals(cmp.getString("id")) && !cmp.hasKeyOfType("SaddleItem", 10) && cmp.getBoolean("Saddle")) {
                final NBTTagCompound nbttagcompound1 = new NBTTagCompound();
                nbttagcompound1.setString("id", "minecraft:saddle");
                nbttagcompound1.setByte("Count", (byte)1);
                nbttagcompound1.setShort("Damage", (short)0);
                cmp.set("SaddleItem", (NBTBase)nbttagcompound1);
                cmp.remove("Saddle");
            }
            return cmp;
        }
    }
    
    private static class DataConverterHanging implements DataConverter
    {
        DataConverterHanging() {
        }
        
        @Override
        public int getDataVersion() {
            return 111;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final String s = cmp.getString("id");
            final boolean flag = "Painting".equals(s);
            final boolean flag2 = "ItemFrame".equals(s);
            if ((flag || flag2) && !cmp.hasKeyOfType("Facing", 99)) {
                EnumDirection enumdirection;
                if (cmp.hasKeyOfType("Direction", 99)) {
                    enumdirection = EnumDirection.fromType2((int)cmp.getByte("Direction"));
                    cmp.setInt("TileX", cmp.getInt("TileX") + enumdirection.getAdjacentX());
                    cmp.setInt("TileY", cmp.getInt("TileY") + enumdirection.getAdjacentY());
                    cmp.setInt("TileZ", cmp.getInt("TileZ") + enumdirection.getAdjacentZ());
                    cmp.remove("Direction");
                    if (flag2 && cmp.hasKeyOfType("ItemRotation", 99)) {
                        cmp.setByte("ItemRotation", (byte)(cmp.getByte("ItemRotation") * 2));
                    }
                }
                else {
                    enumdirection = EnumDirection.fromType2((int)cmp.getByte("Dir"));
                    cmp.remove("Dir");
                }
                cmp.setByte("Facing", (byte)enumdirection.get2DRotationValue());
            }
            return cmp;
        }
    }
    
    private static class DataConverterDropChances implements DataConverter
    {
        DataConverterDropChances() {
        }
        
        @Override
        public int getDataVersion() {
            return 113;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (cmp.hasKeyOfType("HandDropChances", 9)) {
                final NBTTagList nbttaglist = cmp.getList("HandDropChances", 5);
                if (nbttaglist.size() == 2 && nbttaglist.i(0) == 0.0f && nbttaglist.i(1) == 0.0f) {
                    cmp.remove("HandDropChances");
                }
            }
            if (cmp.hasKeyOfType("ArmorDropChances", 9)) {
                final NBTTagList nbttaglist = cmp.getList("ArmorDropChances", 5);
                if (nbttaglist.size() == 4 && nbttaglist.i(0) == 0.0f && nbttaglist.i(1) == 0.0f && nbttaglist.i(2) == 0.0f && nbttaglist.i(3) == 0.0f) {
                    cmp.remove("ArmorDropChances");
                }
            }
            return cmp;
        }
    }
    
    private static class DataConverterRiding implements DataConverter
    {
        DataConverterRiding() {
        }
        
        @Override
        public int getDataVersion() {
            return 135;
        }
        
        @Override
        public NBTTagCompound convert(NBTTagCompound cmp) {
            while (cmp.hasKeyOfType("Riding", 10)) {
                final NBTTagCompound nbttagcompound1 = this.b(cmp);
                this.convert(cmp, nbttagcompound1);
                cmp = nbttagcompound1;
            }
            return cmp;
        }
        
        protected void convert(final NBTTagCompound nbttagcompound, final NBTTagCompound nbttagcompound1) {
            final NBTTagList nbttaglist = new NBTTagList();
            nbttaglist.add((Object)nbttagcompound);
            nbttagcompound1.set("Passengers", (NBTBase)nbttaglist);
        }
        
        protected NBTTagCompound b(final NBTTagCompound nbttagcompound) {
            final NBTTagCompound nbttagcompound2 = nbttagcompound.getCompound("Riding");
            nbttagcompound.remove("Riding");
            return nbttagcompound2;
        }
    }
    
    private static class DataConverterBook implements DataConverter
    {
        DataConverterBook() {
        }
        
        @Override
        public int getDataVersion() {
            return 165;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:written_book".equals(cmp.getString("id"))) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                if (nbttagcompound1.hasKeyOfType("pages", 9)) {
                    final NBTTagList nbttaglist = nbttagcompound1.getList("pages", 8);
                    for (int i = 0; i < nbttaglist.size(); ++i) {
                        final String s = nbttaglist.getString(i);
                        Object object = null;
                        if (!"null".equals(s) && !UtilColor.b(s)) {
                            if ((s.charAt(0) != '\"' || s.charAt(s.length() - 1) != '\"') && (s.charAt(0) != '{' || s.charAt(s.length() - 1) != '}')) {
                                object = new ChatComponentText(s);
                            }
                            else {
                                try {
                                    object = ChatDeserializer.a(DataConverterSignText.a, s, (Class)IChatBaseComponent.class, true);
                                    if (object == null) {
                                        object = new ChatComponentText("");
                                    }
                                }
                                catch (final JsonParseException ex) {}
                                if (object == null) {
                                    try {
                                        object = IChatBaseComponent.ChatSerializer.a(s);
                                    }
                                    catch (final JsonParseException ex2) {}
                                }
                                if (object == null) {
                                    try {
                                        object = IChatBaseComponent.ChatSerializer.b(s);
                                    }
                                    catch (final JsonParseException ex3) {}
                                }
                                if (object == null) {
                                    object = new ChatComponentText(s);
                                }
                            }
                        }
                        else {
                            object = new ChatComponentText("");
                        }
                        nbttaglist.set(i, (NBTBase)NBTTagString.a(IChatBaseComponent.ChatSerializer.a((IChatBaseComponent)object)));
                    }
                    nbttagcompound1.set("pages", (NBTBase)nbttaglist);
                }
            }
            return cmp;
        }
    }
    
    private static class DataConverterCookedFish implements DataConverter
    {
        private static final MinecraftKey a;
        
        DataConverterCookedFish() {
        }
        
        @Override
        public int getDataVersion() {
            return 502;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (cmp.hasKeyOfType("id", 8) && DataConverterCookedFish.a.equals((Object)new MinecraftKey(cmp.getString("id")))) {
                cmp.setString("id", "minecraft:cooked_fish");
            }
            return cmp;
        }
        
        static {
            a = new MinecraftKey("cooked_fished");
        }
    }
    
    private static class DataConverterZombie implements DataConverter
    {
        private static final Random a;
        
        DataConverterZombie() {
        }
        
        @Override
        public int getDataVersion() {
            return 502;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("Zombie".equals(cmp.getString("id")) && cmp.getBoolean("IsVillager")) {
                if (!cmp.hasKeyOfType("ZombieType", 99)) {
                    int i = -1;
                    if (cmp.hasKeyOfType("VillagerProfession", 99)) {
                        try {
                            i = this.convert(cmp.getInt("VillagerProfession"));
                        }
                        catch (final RuntimeException ex) {}
                    }
                    if (i == -1) {
                        i = this.convert(DataConverterZombie.a.nextInt(6));
                    }
                    cmp.setInt("ZombieType", i);
                }
                cmp.remove("IsVillager");
            }
            return cmp;
        }
        
        private int convert(final int i) {
            return (i >= 0 && i < 6) ? i : -1;
        }
        
        static {
            a = new Random();
        }
    }
    
    private static class DataConverterVBO implements DataConverter
    {
        DataConverterVBO() {
        }
        
        @Override
        public int getDataVersion() {
            return 505;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            cmp.setString("useVbo", "true");
            return cmp;
        }
    }
    
    private static class DataConverterGuardian implements DataConverter
    {
        DataConverterGuardian() {
        }
        
        @Override
        public int getDataVersion() {
            return 700;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("Guardian".equals(cmp.getString("id"))) {
                if (cmp.getBoolean("Elder")) {
                    cmp.setString("id", "ElderGuardian");
                }
                cmp.remove("Elder");
            }
            return cmp;
        }
    }
    
    private static class DataConverterSkeleton implements DataConverter
    {
        DataConverterSkeleton() {
        }
        
        @Override
        public int getDataVersion() {
            return 701;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final String s = cmp.getString("id");
            if ("Skeleton".equals(s)) {
                final int i = cmp.getInt("SkeletonType");
                if (i == 1) {
                    cmp.setString("id", "WitherSkeleton");
                }
                else if (i == 2) {
                    cmp.setString("id", "Stray");
                }
                cmp.remove("SkeletonType");
            }
            return cmp;
        }
    }
    
    private static class DataConverterZombieType implements DataConverter
    {
        DataConverterZombieType() {
        }
        
        @Override
        public int getDataVersion() {
            return 702;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("Zombie".equals(cmp.getString("id"))) {
                final int i = cmp.getInt("ZombieType");
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5: {
                        cmp.setString("id", "ZombieVillager");
                        cmp.setInt("Profession", i - 1);
                        break;
                    }
                    case 6: {
                        cmp.setString("id", "Husk");
                        break;
                    }
                }
                cmp.remove("ZombieType");
            }
            return cmp;
        }
    }
    
    private static class DataConverterHorse implements DataConverter
    {
        DataConverterHorse() {
        }
        
        @Override
        public int getDataVersion() {
            return 703;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("EntityHorse".equals(cmp.getString("id"))) {
                final int i = cmp.getInt("Type");
                switch (i) {
                    default: {
                        cmp.setString("id", "Horse");
                        break;
                    }
                    case 1: {
                        cmp.setString("id", "Donkey");
                        break;
                    }
                    case 2: {
                        cmp.setString("id", "Mule");
                        break;
                    }
                    case 3: {
                        cmp.setString("id", "ZombieHorse");
                        break;
                    }
                    case 4: {
                        cmp.setString("id", "SkeletonHorse");
                        break;
                    }
                }
                cmp.remove("Type");
            }
            return cmp;
        }
    }
    
    private static class DataConverterTileEntity implements DataConverter
    {
        private static final Map<String, String> a;
        
        DataConverterTileEntity() {
        }
        
        @Override
        public int getDataVersion() {
            return 704;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final String s = DataConverterTileEntity.a.get(cmp.getString("id"));
            if (s != null) {
                cmp.setString("id", s);
            }
            return cmp;
        }
        
        static {
            (a = Maps.newHashMap()).put("Airportal", "minecraft:end_portal");
            DataConverterTileEntity.a.put("Banner", "minecraft:banner");
            DataConverterTileEntity.a.put("Beacon", "minecraft:beacon");
            DataConverterTileEntity.a.put("Cauldron", "minecraft:brewing_stand");
            DataConverterTileEntity.a.put("Chest", "minecraft:chest");
            DataConverterTileEntity.a.put("Comparator", "minecraft:comparator");
            DataConverterTileEntity.a.put("Control", "minecraft:command_block");
            DataConverterTileEntity.a.put("DLDetector", "minecraft:daylight_detector");
            DataConverterTileEntity.a.put("Dropper", "minecraft:dropper");
            DataConverterTileEntity.a.put("EnchantTable", "minecraft:enchanting_table");
            DataConverterTileEntity.a.put("EndGateway", "minecraft:end_gateway");
            DataConverterTileEntity.a.put("EnderChest", "minecraft:ender_chest");
            DataConverterTileEntity.a.put("FlowerPot", "minecraft:flower_pot");
            DataConverterTileEntity.a.put("Furnace", "minecraft:furnace");
            DataConverterTileEntity.a.put("Hopper", "minecraft:hopper");
            DataConverterTileEntity.a.put("MobSpawner", "minecraft:mob_spawner");
            DataConverterTileEntity.a.put("Music", "minecraft:noteblock");
            DataConverterTileEntity.a.put("Piston", "minecraft:piston");
            DataConverterTileEntity.a.put("RecordPlayer", "minecraft:jukebox");
            DataConverterTileEntity.a.put("Sign", "minecraft:sign");
            DataConverterTileEntity.a.put("Skull", "minecraft:skull");
            DataConverterTileEntity.a.put("Structure", "minecraft:structure_block");
            DataConverterTileEntity.a.put("Trap", "minecraft:dispenser");
        }
    }
    
    private static class DataConverterEntity implements DataConverter
    {
        private static final Map<String, String> a;
        
        DataConverterEntity() {
        }
        
        @Override
        public int getDataVersion() {
            return 704;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final String s = DataConverterEntity.a.get(cmp.getString("id"));
            if (s != null) {
                cmp.setString("id", s);
            }
            return cmp;
        }
        
        static {
            (a = Maps.newHashMap()).put("AreaEffectCloud", "minecraft:area_effect_cloud");
            DataConverterEntity.a.put("ArmorStand", "minecraft:armor_stand");
            DataConverterEntity.a.put("Arrow", "minecraft:arrow");
            DataConverterEntity.a.put("Bat", "minecraft:bat");
            DataConverterEntity.a.put("Blaze", "minecraft:blaze");
            DataConverterEntity.a.put("Boat", "minecraft:boat");
            DataConverterEntity.a.put("CaveSpider", "minecraft:cave_spider");
            DataConverterEntity.a.put("Chicken", "minecraft:chicken");
            DataConverterEntity.a.put("Cow", "minecraft:cow");
            DataConverterEntity.a.put("Creeper", "minecraft:creeper");
            DataConverterEntity.a.put("Donkey", "minecraft:donkey");
            DataConverterEntity.a.put("DragonFireball", "minecraft:dragon_fireball");
            DataConverterEntity.a.put("ElderGuardian", "minecraft:elder_guardian");
            DataConverterEntity.a.put("EnderCrystal", "minecraft:ender_crystal");
            DataConverterEntity.a.put("EnderDragon", "minecraft:ender_dragon");
            DataConverterEntity.a.put("Enderman", "minecraft:enderman");
            DataConverterEntity.a.put("Endermite", "minecraft:endermite");
            DataConverterEntity.a.put("EyeOfEnderSignal", "minecraft:eye_of_ender_signal");
            DataConverterEntity.a.put("FallingSand", "minecraft:falling_block");
            DataConverterEntity.a.put("Fireball", "minecraft:fireball");
            DataConverterEntity.a.put("FireworksRocketEntity", "minecraft:fireworks_rocket");
            DataConverterEntity.a.put("Ghast", "minecraft:ghast");
            DataConverterEntity.a.put("Giant", "minecraft:giant");
            DataConverterEntity.a.put("Guardian", "minecraft:guardian");
            DataConverterEntity.a.put("Horse", "minecraft:horse");
            DataConverterEntity.a.put("Husk", "minecraft:husk");
            DataConverterEntity.a.put("Item", "minecraft:item");
            DataConverterEntity.a.put("ItemFrame", "minecraft:item_frame");
            DataConverterEntity.a.put("LavaSlime", "minecraft:magma_cube");
            DataConverterEntity.a.put("LeashKnot", "minecraft:leash_knot");
            DataConverterEntity.a.put("MinecartChest", "minecraft:chest_minecart");
            DataConverterEntity.a.put("MinecartCommandBlock", "minecraft:commandblock_minecart");
            DataConverterEntity.a.put("MinecartFurnace", "minecraft:furnace_minecart");
            DataConverterEntity.a.put("MinecartHopper", "minecraft:hopper_minecart");
            DataConverterEntity.a.put("MinecartRideable", "minecraft:minecart");
            DataConverterEntity.a.put("MinecartSpawner", "minecraft:spawner_minecart");
            DataConverterEntity.a.put("MinecartTNT", "minecraft:tnt_minecart");
            DataConverterEntity.a.put("Mule", "minecraft:mule");
            DataConverterEntity.a.put("MushroomCow", "minecraft:mooshroom");
            DataConverterEntity.a.put("Ozelot", "minecraft:ocelot");
            DataConverterEntity.a.put("Painting", "minecraft:painting");
            DataConverterEntity.a.put("Pig", "minecraft:pig");
            DataConverterEntity.a.put("PigZombie", "minecraft:zombie_pigman");
            DataConverterEntity.a.put("PolarBear", "minecraft:polar_bear");
            DataConverterEntity.a.put("PrimedTnt", "minecraft:tnt");
            DataConverterEntity.a.put("Rabbit", "minecraft:rabbit");
            DataConverterEntity.a.put("Sheep", "minecraft:sheep");
            DataConverterEntity.a.put("Shulker", "minecraft:shulker");
            DataConverterEntity.a.put("ShulkerBullet", "minecraft:shulker_bullet");
            DataConverterEntity.a.put("Silverfish", "minecraft:silverfish");
            DataConverterEntity.a.put("Skeleton", "minecraft:skeleton");
            DataConverterEntity.a.put("SkeletonHorse", "minecraft:skeleton_horse");
            DataConverterEntity.a.put("Slime", "minecraft:slime");
            DataConverterEntity.a.put("SmallFireball", "minecraft:small_fireball");
            DataConverterEntity.a.put("SnowMan", "minecraft:snowman");
            DataConverterEntity.a.put("Snowball", "minecraft:snowball");
            DataConverterEntity.a.put("SpectralArrow", "minecraft:spectral_arrow");
            DataConverterEntity.a.put("Spider", "minecraft:spider");
            DataConverterEntity.a.put("Squid", "minecraft:squid");
            DataConverterEntity.a.put("Stray", "minecraft:stray");
            DataConverterEntity.a.put("ThrownEgg", "minecraft:egg");
            DataConverterEntity.a.put("ThrownEnderpearl", "minecraft:ender_pearl");
            DataConverterEntity.a.put("ThrownExpBottle", "minecraft:xp_bottle");
            DataConverterEntity.a.put("ThrownPotion", "minecraft:potion");
            DataConverterEntity.a.put("Villager", "minecraft:villager");
            DataConverterEntity.a.put("VillagerGolem", "minecraft:villager_golem");
            DataConverterEntity.a.put("Witch", "minecraft:witch");
            DataConverterEntity.a.put("WitherBoss", "minecraft:wither");
            DataConverterEntity.a.put("WitherSkeleton", "minecraft:wither_skeleton");
            DataConverterEntity.a.put("WitherSkull", "minecraft:wither_skull");
            DataConverterEntity.a.put("Wolf", "minecraft:wolf");
            DataConverterEntity.a.put("XPOrb", "minecraft:xp_orb");
            DataConverterEntity.a.put("Zombie", "minecraft:zombie");
            DataConverterEntity.a.put("ZombieHorse", "minecraft:zombie_horse");
            DataConverterEntity.a.put("ZombieVillager", "minecraft:zombie_villager");
        }
    }
    
    private static class DataConverterPotionWater implements DataConverter
    {
        DataConverterPotionWater() {
        }
        
        @Override
        public int getDataVersion() {
            return 806;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final String s = cmp.getString("id");
            if ("minecraft:potion".equals(s) || "minecraft:splash_potion".equals(s) || "minecraft:lingering_potion".equals(s) || "minecraft:tipped_arrow".equals(s)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                if (!nbttagcompound1.hasKeyOfType("Potion", 8)) {
                    nbttagcompound1.setString("Potion", "minecraft:water");
                }
                if (!cmp.hasKeyOfType("tag", 10)) {
                    cmp.set("tag", (NBTBase)nbttagcompound1);
                }
            }
            return cmp;
        }
    }
    
    private static class DataConverterShulker implements DataConverter
    {
        DataConverterShulker() {
        }
        
        @Override
        public int getDataVersion() {
            return 808;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:shulker".equals(cmp.getString("id")) && !cmp.hasKeyOfType("Color", 99)) {
                cmp.setByte("Color", (byte)10);
            }
            return cmp;
        }
    }
    
    private static class DataConverterShulkerBoxItem implements DataConverter
    {
        public static final String[] a;
        
        DataConverterShulkerBoxItem() {
        }
        
        @Override
        public int getDataVersion() {
            return 813;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:shulker_box".equals(cmp.getString("id")) && cmp.hasKeyOfType("tag", 10)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("tag");
                if (nbttagcompound1.hasKeyOfType("BlockEntityTag", 10)) {
                    final NBTTagCompound nbttagcompound2 = nbttagcompound1.getCompound("BlockEntityTag");
                    if (nbttagcompound2.getList("Items", 10).isEmpty()) {
                        nbttagcompound2.remove("Items");
                    }
                    final int i = nbttagcompound2.getInt("Color");
                    nbttagcompound2.remove("Color");
                    if (nbttagcompound2.isEmpty()) {
                        nbttagcompound1.remove("BlockEntityTag");
                    }
                    if (nbttagcompound1.isEmpty()) {
                        cmp.remove("tag");
                    }
                    cmp.setString("id", DataConverterShulkerBoxItem.a[i % 16]);
                }
            }
            return cmp;
        }
        
        static {
            a = new String[] { "minecraft:white_shulker_box", "minecraft:orange_shulker_box", "minecraft:magenta_shulker_box", "minecraft:light_blue_shulker_box", "minecraft:yellow_shulker_box", "minecraft:lime_shulker_box", "minecraft:pink_shulker_box", "minecraft:gray_shulker_box", "minecraft:silver_shulker_box", "minecraft:cyan_shulker_box", "minecraft:purple_shulker_box", "minecraft:blue_shulker_box", "minecraft:brown_shulker_box", "minecraft:green_shulker_box", "minecraft:red_shulker_box", "minecraft:black_shulker_box" };
        }
    }
    
    private static class DataConverterShulkerBoxBlock implements DataConverter
    {
        DataConverterShulkerBoxBlock() {
        }
        
        @Override
        public int getDataVersion() {
            return 813;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:shulker".equals(cmp.getString("id"))) {
                cmp.remove("Color");
            }
            return cmp;
        }
    }
    
    private static class DataConverterLang implements DataConverter
    {
        DataConverterLang() {
        }
        
        @Override
        public int getDataVersion() {
            return 816;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if (cmp.hasKeyOfType("lang", 8)) {
                cmp.setString("lang", cmp.getString("lang").toLowerCase(Locale.ROOT));
            }
            return cmp;
        }
    }
    
    private static class DataConverterTotem implements DataConverter
    {
        DataConverterTotem() {
        }
        
        @Override
        public int getDataVersion() {
            return 820;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:totem".equals(cmp.getString("id"))) {
                cmp.setString("id", "minecraft:totem_of_undying");
            }
            return cmp;
        }
    }
    
    private static class DataConverterBedBlock implements DataConverter
    {
        private static final Logger a;
        
        DataConverterBedBlock() {
        }
        
        @Override
        public int getDataVersion() {
            return 1125;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            final boolean flag = true;
            try {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("Level");
                final int i = nbttagcompound1.getInt("xPos");
                final int j = nbttagcompound1.getInt("zPos");
                final NBTTagList nbttaglist = nbttagcompound1.getList("TileEntities", 10);
                final NBTTagList nbttaglist2 = nbttagcompound1.getList("Sections", 10);
                for (int k = 0; k < nbttaglist2.size(); ++k) {
                    final NBTTagCompound nbttagcompound2 = nbttaglist2.getCompound(k);
                    final byte b0 = nbttagcompound2.getByte("Y");
                    final byte[] abyte = nbttagcompound2.getByteArray("Blocks");
                    for (int l = 0; l < abyte.length; ++l) {
                        if (416 == (abyte[l] & 0xFF) << 4) {
                            final int i2 = l & 0xF;
                            final int j2 = l >> 8 & 0xF;
                            final int k2 = l >> 4 & 0xF;
                            final NBTTagCompound nbttagcompound3 = new NBTTagCompound();
                            nbttagcompound3.setString("id", "bed");
                            nbttagcompound3.setInt("x", i2 + (i << 4));
                            nbttagcompound3.setInt("y", j2 + (b0 << 4));
                            nbttagcompound3.setInt("z", k2 + (j << 4));
                            nbttaglist.add((Object)nbttagcompound3);
                        }
                    }
                }
            }
            catch (final Exception exception) {
                DataConverterBedBlock.a.warn("Unable to datafix Bed blocks, level format may be missing tags.");
            }
            return cmp;
        }
        
        static {
            a = LogManager.getLogger((Class)DataConverters_1_16_R3.class);
        }
    }
    
    private static class DataConverterBedItem implements DataConverter
    {
        DataConverterBedItem() {
        }
        
        @Override
        public int getDataVersion() {
            return 1125;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("minecraft:bed".equals(cmp.getString("id")) && cmp.getShort("Damage") == 0) {
                cmp.setShort("Damage", (short)EnumColor.RED.getColorIndex());
            }
            return cmp;
        }
    }
    
    private static class DataConverterSignText implements DataConverter
    {
        public static final Gson a;
        
        DataConverterSignText() {
        }
        
        @Override
        public int getDataVersion() {
            return 101;
        }
        
        @Override
        public NBTTagCompound convert(final NBTTagCompound cmp) {
            if ("Sign".equals(cmp.getString("id"))) {
                this.convert(cmp, "Text1");
                this.convert(cmp, "Text2");
                this.convert(cmp, "Text3");
                this.convert(cmp, "Text4");
            }
            return cmp;
        }
        
        private void convert(final NBTTagCompound nbttagcompound, final String s) {
            final String s2 = nbttagcompound.getString(s);
            Object object = null;
            if (!"null".equals(s2) && !UtilColor.b(s2)) {
                if ((s2.charAt(0) != '\"' || s2.charAt(s2.length() - 1) != '\"') && (s2.charAt(0) != '{' || s2.charAt(s2.length() - 1) != '}')) {
                    object = new ChatComponentText(s2);
                }
                else {
                    try {
                        object = ChatDeserializer.a(DataConverterSignText.a, s2, (Class)IChatBaseComponent.class, true);
                        if (object == null) {
                            object = new ChatComponentText("");
                        }
                    }
                    catch (final JsonParseException ex) {}
                    if (object == null) {
                        try {
                            object = IChatBaseComponent.ChatSerializer.a(s2);
                        }
                        catch (final JsonParseException ex2) {}
                    }
                    if (object == null) {
                        try {
                            object = IChatBaseComponent.ChatSerializer.b(s2);
                        }
                        catch (final JsonParseException ex3) {}
                    }
                    if (object == null) {
                        object = new ChatComponentText(s2);
                    }
                }
            }
            else {
                object = new ChatComponentText("");
            }
            nbttagcompound.setString(s, IChatBaseComponent.ChatSerializer.a((IChatBaseComponent)object));
        }
        
        static {
            a = new GsonBuilder().registerTypeAdapter((Type)IChatBaseComponent.class, (Object)new JsonDeserializer() {
                IChatMutableComponent a(final JsonElement jsonelement, final Type type, final JsonDeserializationContext jsondeserializationcontext) throws JsonParseException {
                    if (jsonelement.isJsonPrimitive()) {
                        return (IChatMutableComponent)new ChatComponentText(jsonelement.getAsString());
                    }
                    if (jsonelement.isJsonArray()) {
                        final JsonArray jsonarray = jsonelement.getAsJsonArray();
                        IChatMutableComponent ichatbasecomponent = null;
                        for (final JsonElement jsonelement2 : jsonarray) {
                            final IChatMutableComponent ichatbasecomponent2 = this.a(jsonelement2, jsonelement2.getClass(), jsondeserializationcontext);
                            if (ichatbasecomponent == null) {
                                ichatbasecomponent = ichatbasecomponent2;
                            }
                            else {
                                ichatbasecomponent.addSibling((IChatBaseComponent)ichatbasecomponent2);
                            }
                        }
                        return ichatbasecomponent;
                    }
                    throw new JsonParseException("Don't know how to turn " + jsonelement + " into a Component");
                }
                
                public Object deserialize(final JsonElement jsonelement, final Type type, final JsonDeserializationContext jsondeserializationcontext) throws JsonParseException {
                    return this.a(jsonelement, type, jsondeserializationcontext);
                }
            }).create();
        }
    }
    
    private static class DataInspectorPlayerVehicle implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (cmp.hasKeyOfType("RootVehicle", 10)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("RootVehicle");
                if (nbttagcompound1.hasKeyOfType("Entity", 10)) {
                    DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, nbttagcompound1, "Entity", sourceVer, targetVer);
                }
            }
            return cmp;
        }
    }
    
    private static class DataInspectorLevelPlayer implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (cmp.hasKeyOfType("Player", 10)) {
                DataConverters_1_16_R3.convertCompound(LegacyType.PLAYER, cmp, "Player", sourceVer, targetVer);
            }
            return cmp;
        }
    }
    
    private static class DataInspectorStructure implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (cmp.hasKeyOfType("entities", 9)) {
                final NBTTagList nbttaglist = cmp.getList("entities", 10);
                for (int j = 0; j < nbttaglist.size(); ++j) {
                    final NBTTagCompound nbttagcompound1 = (NBTTagCompound)nbttaglist.get(j);
                    if (nbttagcompound1.hasKeyOfType("nbt", 10)) {
                        DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, nbttagcompound1, "nbt", sourceVer, targetVer);
                    }
                }
            }
            if (cmp.hasKeyOfType("blocks", 9)) {
                final NBTTagList nbttaglist = cmp.getList("blocks", 10);
                for (int j = 0; j < nbttaglist.size(); ++j) {
                    final NBTTagCompound nbttagcompound1 = (NBTTagCompound)nbttaglist.get(j);
                    if (nbttagcompound1.hasKeyOfType("nbt", 10)) {
                        DataConverters_1_16_R3.convertCompound(LegacyType.BLOCK_ENTITY, nbttagcompound1, "nbt", sourceVer, targetVer);
                    }
                }
            }
            return cmp;
        }
    }
    
    private static class DataInspectorChunks implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (cmp.hasKeyOfType("Level", 10)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("Level");
                if (nbttagcompound1.hasKeyOfType("Entities", 9)) {
                    final NBTTagList nbttaglist = nbttagcompound1.getList("Entities", 10);
                    for (int j = 0; j < nbttaglist.size(); ++j) {
                        nbttaglist.set(j, (NBTBase)DataConverters_1_16_R3.convert(LegacyType.ENTITY, (NBTTagCompound)nbttaglist.get(j), sourceVer, targetVer));
                    }
                }
                if (nbttagcompound1.hasKeyOfType("TileEntities", 9)) {
                    final NBTTagList nbttaglist = nbttagcompound1.getList("TileEntities", 10);
                    for (int j = 0; j < nbttaglist.size(); ++j) {
                        nbttaglist.set(j, (NBTBase)DataConverters_1_16_R3.convert(LegacyType.BLOCK_ENTITY, (NBTTagCompound)nbttaglist.get(j), sourceVer, targetVer));
                    }
                }
            }
            return cmp;
        }
    }
    
    private static class DataInspectorEntityPassengers implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (cmp.hasKeyOfType("Passengers", 9)) {
                final NBTTagList nbttaglist = cmp.getList("Passengers", 10);
                for (int j = 0; j < nbttaglist.size(); ++j) {
                    nbttaglist.set(j, (NBTBase)DataConverters_1_16_R3.convert(LegacyType.ENTITY, nbttaglist.getCompound(j), sourceVer, targetVer));
                }
            }
            return cmp;
        }
    }
    
    private static class DataInspectorPlayer implements DataInspector
    {
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            DataConverters_1_16_R3.convertItems(cmp, "Inventory", sourceVer, targetVer);
            DataConverters_1_16_R3.convertItems(cmp, "EnderItems", sourceVer, targetVer);
            if (cmp.hasKeyOfType("ShoulderEntityLeft", 10)) {
                DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, cmp, "ShoulderEntityLeft", sourceVer, targetVer);
            }
            if (cmp.hasKeyOfType("ShoulderEntityRight", 10)) {
                DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, cmp, "ShoulderEntityRight", sourceVer, targetVer);
            }
            return cmp;
        }
    }
    
    private static class DataInspectorVillagers implements DataInspector
    {
        MinecraftKey entityVillager;
        
        private DataInspectorVillagers() {
            this.entityVillager = DataConverters_1_16_R3.getKey("EntityVillager");
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (this.entityVillager.equals((Object)new MinecraftKey(cmp.getString("id"))) && cmp.hasKeyOfType("Offers", 10)) {
                final NBTTagCompound nbttagcompound1 = cmp.getCompound("Offers");
                if (nbttagcompound1.hasKeyOfType("Recipes", 9)) {
                    final NBTTagList nbttaglist = nbttagcompound1.getList("Recipes", 10);
                    for (int j = 0; j < nbttaglist.size(); ++j) {
                        final NBTTagCompound nbttagcompound2 = nbttaglist.getCompound(j);
                        DataConverters_1_16_R3.convertItem(nbttagcompound2, "buy", sourceVer, targetVer);
                        DataConverters_1_16_R3.convertItem(nbttagcompound2, "buyB", sourceVer, targetVer);
                        DataConverters_1_16_R3.convertItem(nbttagcompound2, "sell", sourceVer, targetVer);
                        nbttaglist.set(j, (NBTBase)nbttagcompound2);
                    }
                }
            }
            return cmp;
        }
    }
    
    private static class DataInspectorMobSpawnerMinecart implements DataInspector
    {
        MinecraftKey entityMinecartMobSpawner;
        MinecraftKey tileEntityMobSpawner;
        
        private DataInspectorMobSpawnerMinecart() {
            this.entityMinecartMobSpawner = DataConverters_1_16_R3.getKey("EntityMinecartMobSpawner");
            this.tileEntityMobSpawner = DataConverters_1_16_R3.getKey("TileEntityMobSpawner");
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            final String s = cmp.getString("id");
            if (this.entityMinecartMobSpawner.equals((Object)new MinecraftKey(s))) {
                cmp.setString("id", this.tileEntityMobSpawner.toString());
                DataConverters_1_16_R3.convert(LegacyType.BLOCK_ENTITY, cmp, sourceVer, targetVer);
                cmp.setString("id", s);
            }
            return cmp;
        }
    }
    
    private static class DataInspectorMobSpawnerMobs implements DataInspector
    {
        MinecraftKey tileEntityMobSpawner;
        
        private DataInspectorMobSpawnerMobs() {
            this.tileEntityMobSpawner = DataConverters_1_16_R3.getKey("TileEntityMobSpawner");
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (this.tileEntityMobSpawner.equals((Object)new MinecraftKey(cmp.getString("id")))) {
                if (cmp.hasKeyOfType("SpawnPotentials", 9)) {
                    final NBTTagList nbttaglist = cmp.getList("SpawnPotentials", 10);
                    for (int j = 0; j < nbttaglist.size(); ++j) {
                        final NBTTagCompound nbttagcompound1 = nbttaglist.getCompound(j);
                        DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, nbttagcompound1, "Entity", sourceVer, targetVer);
                    }
                }
                DataConverters_1_16_R3.convertCompound(LegacyType.ENTITY, cmp, "SpawnData", sourceVer, targetVer);
            }
            return cmp;
        }
    }
    
    private static class DataInspectorCommandBlock implements DataInspector
    {
        MinecraftKey tileEntityCommand;
        
        private DataInspectorCommandBlock() {
            this.tileEntityCommand = DataConverters_1_16_R3.getKey("TileEntityCommand");
        }
        
        @Override
        public NBTTagCompound inspect(final NBTTagCompound cmp, final int sourceVer, final int targetVer) {
            if (this.tileEntityCommand.equals((Object)new MinecraftKey(cmp.getString("id")))) {
                cmp.setString("id", "Control");
                DataConverters_1_16_R3.convert(LegacyType.BLOCK_ENTITY, cmp, sourceVer, targetVer);
                cmp.setString("id", "MinecartCommandBlock");
            }
            return cmp;
        }
    }
    
    private class WrappedDataFixer implements com.mojang.datafixers.DataFixer
    {
        private final com.mojang.datafixers.DataFixer realFixer;
        
        WrappedDataFixer(final com.mojang.datafixers.DataFixer realFixer) {
            this.realFixer = realFixer;
        }
        
        public <T> Dynamic<T> update(final DSL.TypeReference type, Dynamic<T> dynamic, int sourceVer, final int targetVer) {
            final LegacyType legacyType = DataConverters_1_16_R3.DFU_TO_LEGACY.get(type.typeName());
            if (sourceVer < 1343 && legacyType != null) {
                NBTTagCompound cmp = (NBTTagCompound)dynamic.getValue();
                final int desiredVersion = Math.min(targetVer, 1343);
                cmp = this.convert(legacyType, cmp, sourceVer, desiredVersion);
                sourceVer = desiredVersion;
                dynamic = (Dynamic<T>)new Dynamic((DynamicOps)DataConverters_1_16_R3.OPS_NBT, (Object)cmp);
            }
            return (Dynamic<T>)this.realFixer.update(type, (Dynamic)dynamic, sourceVer, targetVer);
        }
        
        private NBTTagCompound convert(final LegacyType type, NBTTagCompound cmp, final int sourceVer, final int desiredVersion) {
            final List<DataConverter> converters = DataConverters_1_16_R3.this.converters.get(type);
            if (converters != null && !converters.isEmpty()) {
                for (final DataConverter converter : converters) {
                    final int dataVersion = converter.getDataVersion();
                    if (dataVersion > sourceVer && dataVersion <= desiredVersion) {
                        cmp = converter.convert(cmp);
                    }
                }
            }
            final List<DataInspector> inspectors = DataConverters_1_16_R3.this.inspectors.get(type);
            if (inspectors != null && !inspectors.isEmpty()) {
                for (final DataInspector inspector : inspectors) {
                    cmp = inspector.inspect(cmp, sourceVer, desiredVersion);
                }
            }
            return cmp;
        }
        
        public Schema getSchema(final int i) {
            return this.realFixer.getSchema(i);
        }
    }
    
    public interface DataConverter
    {
        int getDataVersion();
        
        NBTTagCompound convert(final NBTTagCompound p0);
    }
    
    public interface DataInspector
    {
        NBTTagCompound inspect(final NBTTagCompound p0, final int p1, final int p2);
    }
}

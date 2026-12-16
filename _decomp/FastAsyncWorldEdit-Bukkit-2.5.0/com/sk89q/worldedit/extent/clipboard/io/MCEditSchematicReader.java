// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.sk89q.worldedit.extent.clipboard.io.legacycompat.Pre13HangingCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.BedBlockCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.BannerBlockCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.SkullBlockCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.NoteBlockCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.FlowerPotCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.SignCompatibilityHandler;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.util.Location;
import java.util.Set;
import com.google.common.collect.UnmodifiableIterator;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.jnbt.NamedTag;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.world.entity.EntityTypes;
import java.util.Locale;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.storage.NBTConversions;
import com.sk89q.worldedit.WorldEditException;
import java.util.Optional;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.HashSet;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.jnbt.AdventureNBTConverter;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.sk89q.jnbt.Tag;
import java.util.ArrayList;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.ByteArrayTag;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.ShortTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.CompoundTag;
import java.io.IOException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.EntityNBTCompatibilityHandler;
import com.sk89q.worldedit.extent.clipboard.io.legacycompat.NBTCompatibilityHandler;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.world.DataFixer;
import com.sk89q.jnbt.NBTInputStream;
import org.apache.logging.log4j.Logger;

public class MCEditSchematicReader extends NBTSchematicReader
{
    private static final Logger LOGGER;
    private final NBTInputStream inputStream;
    private final DataFixer fixer;
    private static final ImmutableList<NBTCompatibilityHandler> COMPATIBILITY_HANDLERS;
    private static final ImmutableList<EntityNBTCompatibilityHandler> ENTITY_COMPATIBILITY_HANDLERS;
    
    public MCEditSchematicReader(final NBTInputStream inputStream) {
        Preconditions.checkNotNull((Object)inputStream);
        this.inputStream = inputStream;
        this.fixer = null;
    }
    
    @Override
    public Clipboard read() throws IOException {
        final NamedTag rootTag = this.inputStream.readNamedTag();
        if (!rootTag.getName().equals("Schematic")) {
            throw new IOException("Tag 'Schematic' does not exist or is not first");
        }
        final CompoundTag schematicTag = (CompoundTag)rootTag.getTag();
        final Map<String, Tag> schematic = schematicTag.getValue();
        if (!schematic.containsKey("Blocks")) {
            throw new IOException("Schematic file is missing a 'Blocks' tag");
        }
        final String materials = NBTSchematicReader.requireTag(schematic, "Materials", StringTag.class).getValue();
        if (!materials.equals("Alpha")) {
            throw new IOException("Schematic file is not an Alpha schematic");
        }
        final short width = NBTSchematicReader.requireTag(schematic, "Width", ShortTag.class).getValue();
        final short height = NBTSchematicReader.requireTag(schematic, "Height", ShortTag.class).getValue();
        final short length = NBTSchematicReader.requireTag(schematic, "Length", ShortTag.class).getValue();
        BlockVector3 origin;
        Region region;
        try {
            final int originX = NBTSchematicReader.requireTag(schematic, "WEOriginX", IntTag.class).getValue();
            final int originY = NBTSchematicReader.requireTag(schematic, "WEOriginY", IntTag.class).getValue();
            final int originZ = NBTSchematicReader.requireTag(schematic, "WEOriginZ", IntTag.class).getValue();
            final BlockVector3 min = BlockVector3.at(originX, originY, originZ);
            final int offsetX = NBTSchematicReader.requireTag(schematic, "WEOffsetX", IntTag.class).getValue();
            final int offsetY = NBTSchematicReader.requireTag(schematic, "WEOffsetY", IntTag.class).getValue();
            final int offsetZ = NBTSchematicReader.requireTag(schematic, "WEOffsetZ", IntTag.class).getValue();
            final BlockVector3 offset = BlockVector3.at(offsetX, offsetY, offsetZ);
            origin = min.subtract(offset);
            region = new CuboidRegion(min, min.add(width, height, length).subtract(BlockVector3.ONE));
        }
        catch (final IOException ignored) {
            origin = BlockVector3.ZERO;
            region = new CuboidRegion(origin, origin.add(width, height, length).subtract(BlockVector3.ONE));
        }
        final byte[] blockId = NBTSchematicReader.requireTag(schematic, "Blocks", ByteArrayTag.class).getValue();
        final byte[] blockData = NBTSchematicReader.requireTag(schematic, "Data", ByteArrayTag.class).getValue();
        byte[] addId = new byte[0];
        final short[] blocks = new short[blockId.length];
        if (schematic.containsKey("AddBlocks")) {
            addId = NBTSchematicReader.requireTag(schematic, "AddBlocks", ByteArrayTag.class).getValue();
        }
        int index;
        for (index = 0; index < blockId.length; ++index) {
            if (index >> 1 >= addId.length) {
                blocks[index] = (short)(blockId[index] & 0xFF);
            }
            else if ((index & 0x1) == 0x0) {
                blocks[index] = (short)(((addId[index >> 1] & 0xF) << 8) + (blockId[index] & 0xFF));
            }
            else {
                blocks[index] = (short)(((addId[index >> 1] & 0xF0) << 4) + (blockId[index] & 0xFF));
            }
        }
        final ListTag tileEntityTag = NBTSchematicReader.getTag(schematic, "TileEntities", ListTag.class);
        final List<Tag> tileEntities = (tileEntityTag == null) ? new ArrayList<Tag>() : tileEntityTag.getValue();
        final BlockMap<BaseBlock> tileEntityBlocks = BlockMap.createForBaseBlock();
        for (final Tag tag : tileEntities) {
            if (!(tag instanceof CompoundTag)) {
                continue;
            }
            CompoundTag t = (CompoundTag)tag;
            final Map<String, Tag> values = new HashMap<String, Tag>(t.getValue());
            final String id = t.getString("id");
            values.put("id", new StringTag(this.convertBlockEntityId(id)));
            final int x = t.getInt("x");
            final int y = t.getInt("y");
            final int z = t.getInt("z");
            final int index2 = y * width * length + z * width + x;
            if (index2 >= blocks.length) {
                MCEditSchematicReader.LOGGER.warn("Skipping corrupt tile entity at position {} {} {} in schematic.", (Object)x, (Object)y, (Object)z);
            }
            else {
                BlockState newBlock;
                final BlockState block = newBlock = this.getBlockState(blocks[index2], blockData[index2]);
                if (newBlock != null) {
                    for (final NBTCompatibilityHandler handler : MCEditSchematicReader.COMPATIBILITY_HANDLERS) {
                        if (handler.isAffectedBlock(newBlock)) {
                            newBlock = handler.updateNBT(block, values).toImmutableState();
                            if (newBlock == null) {
                                break;
                            }
                            if (values.isEmpty()) {
                                break;
                            }
                            continue;
                        }
                    }
                }
                if (values.isEmpty()) {
                    t = null;
                }
                else {
                    t = new CompoundTag(values);
                }
                if (this.fixer != null && t != null) {
                    t = (CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.BLOCK_ENTITY, t.asBinaryTag(), -1));
                }
                final BlockVector3 vec = BlockVector3.at(x, y, z);
                final BlockState blockToInsert = (newBlock != null) ? newBlock : ((t != null) ? block : null);
                if (blockToInsert == null) {
                    continue;
                }
                final BaseBlock baseBlock = (t != null) ? blockToInsert.toBaseBlock(new CompoundTag(t.getValue())) : blockToInsert.toBaseBlock();
                tileEntityBlocks.put(vec, baseBlock);
            }
        }
        final BlockArrayClipboard clipboard = new BlockArrayClipboard(region);
        clipboard.setOrigin(origin);
        final Set<Integer> unknownBlocks = new HashSet<Integer>();
        for (int x2 = 0; x2 < width; ++x2) {
            for (int y2 = 0; y2 < height; ++y2) {
                for (int z2 = 0; z2 < length; ++z2) {
                    final int index3 = y2 * width * length + z2 * width + x2;
                    final BlockVector3 pt = BlockVector3.at(x2, y2, z2);
                    final BaseBlock state = Optional.ofNullable(tileEntityBlocks.get(pt)).orElseGet(() -> {
                        final BlockState blockState = this.getBlockState(blocks[index], blockData[index]);
                        return (blockState == null) ? null : blockState.toBaseBlock();
                    });
                    try {
                        if (state != null) {
                            clipboard.setBlock(region.getMinimumPoint().add(pt), state);
                        }
                        else {
                            final short block2 = blocks[index3];
                            final byte data = blockData[index3];
                            final int combined = block2 << 8 | data;
                            if (unknownBlocks.add(combined)) {
                                MCEditSchematicReader.LOGGER.warn("Unknown block when loading schematic: {} {}. This is most likely abad schematic.", (Object)block2, (Object)data);
                            }
                        }
                    }
                    catch (final WorldEditException ex) {}
                }
            }
        }
        final ListTag entityList = NBTSchematicReader.getTag(schematic, "Entities", ListTag.class);
        if (entityList != null) {
            final List<Tag> entityTags = entityList.getValue();
            for (Tag tag2 : entityTags) {
                if (tag2 instanceof CompoundTag compound) {
                    if (this.fixer != null) {
                        compound = (CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.ENTITY, compound.asBinaryTag(), -1));
                    }
                    final String id2 = this.convertEntityId(compound.getString("id"));
                    final Location location = NBTConversions.toLocation(clipboard, compound.getListTag("Pos"), compound.getListTag("Rotation"));
                    if (id2.isEmpty()) {
                        continue;
                    }
                    final EntityType entityType = EntityTypes.get(id2.toLowerCase(Locale.ROOT));
                    if (entityType != null) {
                        for (final EntityNBTCompatibilityHandler compatibilityHandler : MCEditSchematicReader.ENTITY_COMPATIBILITY_HANDLERS) {
                            if (compatibilityHandler.isAffectedEntity(entityType, compound)) {
                                compound = compatibilityHandler.updateNBT(entityType, compound);
                            }
                        }
                        final BaseEntity state2 = new BaseEntity(entityType, compound);
                        clipboard.createEntity(location, state2);
                    }
                    else {
                        MCEditSchematicReader.LOGGER.warn("Unknown entity when pasting schematic: " + id2.toLowerCase(Locale.ROOT));
                    }
                }
            }
        }
        return clipboard;
    }
    
    private String convertEntityId(final String id) {
        switch (id) {
            case "AreaEffectCloud": {
                return "area_effect_cloud";
            }
            case "ArmorStand": {
                return "armor_stand";
            }
            case "CaveSpider": {
                return "cave_spider";
            }
            case "MinecartChest": {
                return "chest_minecart";
            }
            case "DragonFireball": {
                return "dragon_fireball";
            }
            case "ThrownEgg": {
                return "egg";
            }
            case "EnderDragon": {
                return "ender_dragon";
            }
            case "ThrownEnderpearl": {
                return "ender_pearl";
            }
            case "FallingSand": {
                return "falling_block";
            }
            case "FireworksRocketEntity": {
                return "fireworks_rocket";
            }
            case "MinecartFurnace": {
                return "furnace_minecart";
            }
            case "MinecartHopper": {
                return "hopper_minecart";
            }
            case "EntityHorse": {
                return "horse";
            }
            case "ItemFrame": {
                return "item_frame";
            }
            case "LeashKnot": {
                return "leash_knot";
            }
            case "LightningBolt": {
                return "lightning_bolt";
            }
            case "LavaSlime": {
                return "magma_cube";
            }
            case "MinecartRideable": {
                return "minecart";
            }
            case "MushroomCow": {
                return "mooshroom";
            }
            case "Ozelot": {
                return "ocelot";
            }
            case "PolarBear": {
                return "polar_bear";
            }
            case "ThrownPotion": {
                return "potion";
            }
            case "ShulkerBullet": {
                return "shulker_bullet";
            }
            case "SmallFireball": {
                return "small_fireball";
            }
            case "MinecartSpawner": {
                return "spawner_minecart";
            }
            case "SpectralArrow": {
                return "spectral_arrow";
            }
            case "PrimedTnt": {
                return "tnt";
            }
            case "MinecartTNT": {
                return "tnt_minecart";
            }
            case "VillagerGolem": {
                return "villager_golem";
            }
            case "WitherBoss": {
                return "wither";
            }
            case "WitherSkull": {
                return "wither_skull";
            }
            case "PigZombie": {
                return "zombie_pigman";
            }
            case "XPOrb":
            case "xp_orb": {
                return "experience_orb";
            }
            case "ThrownExpBottle":
            case "xp_bottle": {
                return "experience_bottle";
            }
            case "EyeOfEnderSignal":
            case "eye_of_ender_signal": {
                return "eye_of_ender";
            }
            case "EnderCrystal":
            case "ender_crystal": {
                return "end_crystal";
            }
            case "fireworks_rocket": {
                return "firework_rocket";
            }
            case "MinecartCommandBlock":
            case "commandblock_minecart": {
                return "command_block_minecart";
            }
            case "snowman": {
                return "snow_golem";
            }
            case "villager_golem": {
                return "iron_golem";
            }
            case "evocation_fangs": {
                return "evoker_fangs";
            }
            case "evocation_illager": {
                return "evoker";
            }
            case "vindication_illager": {
                return "vindicator";
            }
            case "illusion_illager": {
                return "illusioner";
            }
            default: {
                return id;
            }
        }
    }
    
    private String convertBlockEntityId(final String id) {
        switch (id) {
            case "Cauldron": {
                return "brewing_stand";
            }
            case "Control": {
                return "command_block";
            }
            case "DLDetector": {
                return "daylight_detector";
            }
            case "Trap": {
                return "dispenser";
            }
            case "EnchantTable": {
                return "enchanting_table";
            }
            case "EndGateway": {
                return "end_gateway";
            }
            case "AirPortal": {
                return "end_portal";
            }
            case "EnderChest": {
                return "ender_chest";
            }
            case "FlowerPot": {
                return "flower_pot";
            }
            case "RecordPlayer": {
                return "jukebox";
            }
            case "MobSpawner": {
                return "mob_spawner";
            }
            case "Music":
            case "noteblock": {
                return "note_block";
            }
            case "Structure": {
                return "structure_block";
            }
            case "Chest": {
                return "chest";
            }
            case "Sign": {
                return "sign";
            }
            case "Banner": {
                return "banner";
            }
            case "Beacon": {
                return "beacon";
            }
            case "Comparator": {
                return "comparator";
            }
            case "Dropper": {
                return "dropper";
            }
            case "Furnace": {
                return "furnace";
            }
            case "Hopper": {
                return "hopper";
            }
            case "Skull": {
                return "skull";
            }
            default: {
                return id;
            }
        }
    }
    
    private BlockState getBlockState(final int id, final int data) {
        final BlockState foundBlock = LegacyMapper.getInstance().getBlockFromLegacy(id, data);
        if (foundBlock == null && data != 0) {
            return LegacyMapper.getInstance().getBlockFromLegacy(id, 0);
        }
        return foundBlock;
    }
    
    @Override
    public void close() throws IOException {
        this.inputStream.close();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        COMPATIBILITY_HANDLERS = ImmutableList.of((Object)new SignCompatibilityHandler(), (Object)new FlowerPotCompatibilityHandler(), (Object)new NoteBlockCompatibilityHandler(), (Object)new SkullBlockCompatibilityHandler(), (Object)new BannerBlockCompatibilityHandler(), (Object)new BedBlockCompatibilityHandler());
        ENTITY_COMPATIBILITY_HANDLERS = ImmutableList.of((Object)new Pre13HangingCompatibilityHandler());
    }
}

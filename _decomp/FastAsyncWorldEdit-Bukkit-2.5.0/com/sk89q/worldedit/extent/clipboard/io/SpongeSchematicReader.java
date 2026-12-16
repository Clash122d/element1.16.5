// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.storage.NBTConversions;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.jnbt.StringTag;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.jnbt.AdventureNBTConverter;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.google.common.collect.Maps;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.ByteArrayTag;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.HashMap;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.jnbt.IntArrayTag;
import com.sk89q.jnbt.ShortTag;
import com.sk89q.jnbt.NamedTag;
import java.util.OptionalInt;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.jnbt.Tag;
import java.util.Map;
import com.sk89q.jnbt.CompoundTag;
import java.io.IOException;
import com.sk89q.jnbt.IntTag;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.DataFixer;
import com.sk89q.jnbt.NBTInputStream;
import org.apache.logging.log4j.Logger;

@Deprecated
public class SpongeSchematicReader extends NBTSchematicReader
{
    private static final Logger LOGGER;
    private final NBTInputStream inputStream;
    private DataFixer fixer;
    private int schematicVersion;
    private int dataVersion;
    
    public SpongeSchematicReader(final NBTInputStream inputStream) {
        this.fixer = null;
        this.schematicVersion = -1;
        this.dataVersion = -1;
        Preconditions.checkNotNull((Object)inputStream);
        this.inputStream = inputStream;
    }
    
    @Override
    public Clipboard read() throws IOException {
        final CompoundTag schematicTag = this.getBaseTag();
        final Map<String, Tag> schematic = schematicTag.getValue();
        final Platform platform = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING);
        final int liveDataVersion = platform.getDataVersion();
        if (this.schematicVersion == 1) {
            this.dataVersion = 1631;
            this.fixer = platform.getDataFixer();
            return this.readVersion1(schematicTag);
        }
        if (this.schematicVersion == 2) {
            this.dataVersion = NBTSchematicReader.requireTag(schematic, "DataVersion", IntTag.class).getValue();
            if (this.dataVersion < 0) {
                SpongeSchematicReader.LOGGER.warn("Schematic has an unknown data version ({}). Data may be incompatible.", (Object)this.dataVersion);
                this.dataVersion = liveDataVersion;
            }
            if (this.dataVersion > liveDataVersion) {
                SpongeSchematicReader.LOGGER.warn("Schematic was made in a newer Minecraft version ({} > {}). Data may be incompatible.", (Object)this.dataVersion, (Object)liveDataVersion);
            }
            else if (this.dataVersion < liveDataVersion) {
                this.fixer = platform.getDataFixer();
                if (this.fixer != null) {
                    SpongeSchematicReader.LOGGER.info("Schematic was made in an older Minecraft version ({} < {}), will attempt DFU.", (Object)this.dataVersion, (Object)liveDataVersion);
                }
                else {
                    SpongeSchematicReader.LOGGER.info("Schematic was made in an older Minecraft version ({} < {}), but DFU is not available. Data may be incompatible.", (Object)this.dataVersion, (Object)liveDataVersion);
                }
            }
            final BlockArrayClipboard clip = this.readVersion1(schematicTag);
            return this.readVersion2(clip, schematicTag);
        }
        throw new IOException("This schematic version is not supported; Version: " + this.schematicVersion + ", DataVersion: " + this.dataVersion + ".It's very likely your schematic has an invalid file extension, if the schematic has been created on a version lower than1.13.2, the extension MUST be `.schematic`, elsewise the schematic can't be read properly.");
    }
    
    @Override
    public OptionalInt getDataVersion() {
        try {
            final CompoundTag schematicTag = this.getBaseTag();
            final Map<String, Tag> schematic = schematicTag.getValue();
            if (this.schematicVersion == 1) {
                return OptionalInt.of(1631);
            }
            if (this.schematicVersion != 2) {
                return OptionalInt.empty();
            }
            final int dataVersion = NBTSchematicReader.requireTag(schematic, "DataVersion", IntTag.class).getValue();
            if (dataVersion < 0) {
                return OptionalInt.empty();
            }
            return OptionalInt.of(dataVersion);
        }
        catch (final IOException e) {
            return OptionalInt.empty();
        }
    }
    
    private CompoundTag getBaseTag() throws IOException {
        final NamedTag rootTag = this.inputStream.readNamedTag();
        final CompoundTag schematicTag = (CompoundTag)rootTag.getTag();
        final Map<String, Tag> schematic = schematicTag.getValue();
        this.schematicVersion = NBTSchematicReader.requireTag(schematic, "Version", IntTag.class).getValue();
        return schematicTag;
    }
    
    private BlockArrayClipboard readVersion1(final CompoundTag schematicTag) throws IOException {
        final Map<String, Tag> schematic = schematicTag.getValue();
        final int width = NBTSchematicReader.requireTag(schematic, "Width", ShortTag.class).getValue();
        final int height = NBTSchematicReader.requireTag(schematic, "Height", ShortTag.class).getValue();
        final int length = NBTSchematicReader.requireTag(schematic, "Length", ShortTag.class).getValue();
        final IntArrayTag offsetTag = NBTSchematicReader.getTag(schematic, "Offset", IntArrayTag.class);
        int[] offsetParts;
        if (offsetTag != null) {
            offsetParts = offsetTag.getValue();
            if (offsetParts.length != 3) {
                throw new IOException("Invalid offset specified in schematic.");
            }
        }
        else {
            offsetParts = new int[] { 0, 0, 0 };
        }
        final BlockVector3 min = BlockVector3.at(offsetParts[0], offsetParts[1], offsetParts[2]);
        final CompoundTag metadataTag = NBTSchematicReader.getTag(schematic, "Metadata", CompoundTag.class);
        BlockVector3 origin;
        Region region;
        if (metadataTag != null && metadataTag.containsKey("WEOffsetX")) {
            final Map<String, Tag> metadata = metadataTag.getValue();
            final int offsetX = NBTSchematicReader.requireTag(metadata, "WEOffsetX", IntTag.class).getValue();
            final int offsetY = NBTSchematicReader.requireTag(metadata, "WEOffsetY", IntTag.class).getValue();
            final int offsetZ = NBTSchematicReader.requireTag(metadata, "WEOffsetZ", IntTag.class).getValue();
            final BlockVector3 offset = BlockVector3.at(offsetX, offsetY, offsetZ);
            origin = min.subtract(offset);
            region = new CuboidRegion(min, min.add(width, height, length).subtract(BlockVector3.ONE));
        }
        else {
            origin = min;
            region = new CuboidRegion(origin, origin.add(width, height, length).subtract(BlockVector3.ONE));
        }
        final IntTag paletteMaxTag = NBTSchematicReader.getTag(schematic, "PaletteMax", IntTag.class);
        final Map<String, Tag> paletteObject = NBTSchematicReader.requireTag(schematic, "Palette", CompoundTag.class).getValue();
        if (paletteMaxTag != null && paletteObject.size() != paletteMaxTag.getValue()) {
            throw new IOException("Block palette size does not match expected size.");
        }
        final Map<Integer, BlockState> palette = new HashMap<Integer, BlockState>();
        final ParserContext parserContext = new ParserContext();
        parserContext.setRestricted(false);
        parserContext.setTryLegacy(false);
        parserContext.setPreferringWildcard(false);
        for (String palettePart : paletteObject.keySet()) {
            final int id = NBTSchematicReader.requireTag(paletteObject, palettePart, IntTag.class).getValue();
            if (this.fixer != null) {
                palettePart = this.fixer.fixUp(DataFixer.FixTypes.BLOCK_STATE, palettePart, this.dataVersion);
            }
            BlockState state;
            try {
                state = WorldEdit.getInstance().getBlockFactory().parseFromInput(palettePart, parserContext).toImmutableState();
            }
            catch (final InputParseException e) {
                SpongeSchematicReader.LOGGER.warn("Invalid BlockState in palette: " + palettePart + ". Block will be replaced with air.");
                state = BlockTypes.AIR.getDefaultState();
            }
            palette.put(id, state);
        }
        final byte[] blocks = NBTSchematicReader.requireTag(schematic, "BlockData", ByteArrayTag.class).getValue();
        final Map<BlockVector3, Map<String, Tag>> tileEntitiesMap = new HashMap<BlockVector3, Map<String, Tag>>();
        ListTag tileEntities = NBTSchematicReader.getTag(schematic, "BlockEntities", ListTag.class);
        if (tileEntities == null) {
            tileEntities = NBTSchematicReader.getTag(schematic, "TileEntities", ListTag.class);
        }
        if (tileEntities != null) {
            final List<Map<String, Tag>> tileEntityTags = tileEntities.getValue().stream().map(tag -> tag).map((Function<? super Object, ?>)CompoundTag::getValue).collect((Collector<? super Object, ?, List<Map<String, Tag>>>)Collectors.toList());
            for (Map<String, Tag> tileEntity : tileEntityTags) {
                final int[] pos = NBTSchematicReader.requireTag(tileEntity, "Pos", IntArrayTag.class).getValue();
                final BlockVector3 pt = BlockVector3.at(pos[0], pos[1], pos[2]);
                final Map<String, Tag> values = Maps.newHashMap((Map)tileEntity);
                values.put("x", new IntTag(pt.getBlockX()));
                values.put("y", new IntTag(pt.getBlockY()));
                values.put("z", new IntTag(pt.getBlockZ()));
                Tag id2 = values.get("Id");
                if (id2 == null) {
                    id2 = values.get("id");
                }
                if (id2 == null) {
                    continue;
                }
                values.put("id", values.get("Id"));
                values.remove("Id");
                values.remove("Pos");
                if (this.fixer != null) {
                    tileEntity = ((CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.BLOCK_ENTITY, new CompoundTag(values).asBinaryTag(), this.dataVersion))).getValue();
                }
                else {
                    tileEntity = values;
                }
                tileEntitiesMap.put(pt, tileEntity);
            }
        }
        final BlockArrayClipboard clipboard = new BlockArrayClipboard(region);
        clipboard.setOrigin(origin);
        int index = 0;
        int i = 0;
        while (i < blocks.length) {
            int value = 0;
            int varintLength = 0;
            while (true) {
                value |= (blocks[i] & 0x7F) << varintLength++ * 7;
                if (varintLength > 5) {
                    throw new IOException("VarInt too big (probably corrupted data)");
                }
                if ((blocks[i] & 0x80) != 0x80) {
                    ++i;
                    final int y = index / (width * length);
                    final int z = index % (width * length) / width;
                    final int x = index % (width * length) % width;
                    final BlockState state2 = palette.get(value);
                    final BlockVector3 pt2 = BlockVector3.at(x, y, z);
                    try {
                        if (tileEntitiesMap.containsKey(pt2)) {
                            clipboard.setBlock(clipboard.getMinimumPoint().add(pt2), state2.toBaseBlock(new CompoundTag(tileEntitiesMap.get(pt2))));
                        }
                        else {
                            clipboard.setBlock(clipboard.getMinimumPoint().add(pt2), state2);
                        }
                    }
                    catch (final WorldEditException e2) {
                        throw new IOException("Failed to load a block in the schematic");
                    }
                    ++index;
                    break;
                }
                ++i;
            }
        }
        return clipboard;
    }
    
    private Clipboard readVersion2(final BlockArrayClipboard version1, final CompoundTag schematicTag) throws IOException {
        final Map<String, Tag> schematic = schematicTag.getValue();
        if (schematic.containsKey("BiomeData")) {
            this.readBiomes(version1, schematic);
        }
        if (schematic.containsKey("Entities")) {
            this.readEntities(version1, schematic);
        }
        return version1;
    }
    
    private void readBiomes(final BlockArrayClipboard clipboard, final Map<String, Tag> schematic) throws IOException {
        final ByteArrayTag dataTag = NBTSchematicReader.requireTag(schematic, "BiomeData", ByteArrayTag.class);
        final IntTag maxTag = NBTSchematicReader.requireTag(schematic, "BiomePaletteMax", IntTag.class);
        final CompoundTag paletteTag = NBTSchematicReader.requireTag(schematic, "BiomePalette", CompoundTag.class);
        final Map<Integer, BiomeType> palette = new HashMap<Integer, BiomeType>();
        if (maxTag.getValue() != paletteTag.getValue().size()) {
            throw new IOException("Biome palette size does not match expected size.");
        }
        for (Map.Entry<String, Tag> palettePart : paletteTag.getValue().entrySet()) {
            String key = palettePart.getKey();
            if (this.fixer != null) {
                key = this.fixer.fixUp(DataFixer.FixTypes.BIOME, key, this.dataVersion);
            }
            final BiomeType biome = BiomeTypes.get(key);
            if (biome == null) {
                SpongeSchematicReader.LOGGER.warn("Unknown biome type :" + key + " in palette. Are you missing a mod or using a schematic made in a newer version of Minecraft?");
            }
            final Tag idTag = palettePart.getValue();
            if (!(idTag instanceof IntTag)) {
                throw new IOException("Biome mapped to non-Int tag.");
            }
            palette.put(((IntTag)idTag).getValue(), biome);
        }
        final int width = clipboard.getDimensions().getX();
        final byte[] biomes = dataTag.getValue();
        int biomeIndex = 0;
        int biomeJ = 0;
        final BlockVector3 min = clipboard.getMinimumPoint();
        while (biomeJ < biomes.length) {
            int bVal = 0;
            int varIntLength = 0;
            while (true) {
                bVal |= (biomes[biomeJ] & 0x7F) << varIntLength++ * 7;
                if (varIntLength > 5) {
                    throw new IOException("VarInt too big (probably corrupted data)");
                }
                if ((biomes[biomeJ] & 0x80) != 0x80) {
                    ++biomeJ;
                    final int z = biomeIndex / width;
                    final int x = biomeIndex % width;
                    final BiomeType type = palette.get(bVal);
                    for (int y = 0; y < clipboard.getRegion().getHeight(); ++y) {
                        clipboard.setBiome(min.add(x, y, z), type);
                    }
                    ++biomeIndex;
                    break;
                }
                ++biomeJ;
            }
        }
    }
    
    private void readEntities(final BlockArrayClipboard clipboard, final Map<String, Tag> schematic) throws IOException {
        final List<Tag> entList = NBTSchematicReader.requireTag(schematic, "Entities", ListTag.class).getValue();
        if (entList.isEmpty()) {
            return;
        }
        for (Tag et : entList) {
            if (!(et instanceof CompoundTag)) {
                continue;
            }
            CompoundTag entityTag = (CompoundTag)et;
            final Map<String, Tag> tags = entityTag.getValue();
            final String id = NBTSchematicReader.requireTag(tags, "Id", StringTag.class).getValue();
            entityTag = entityTag.createBuilder().putString("id", id).remove("Id").build();
            if (this.fixer != null) {
                entityTag = (CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.ENTITY, entityTag.asBinaryTag(), this.dataVersion));
            }
            final EntityType entityType = EntityTypes.get(id);
            if (entityType != null) {
                final Location location = NBTConversions.toLocation(clipboard, NBTSchematicReader.requireTag(tags, "Pos", ListTag.class), NBTSchematicReader.requireTag(tags, "Rotation", ListTag.class));
                final BaseEntity state = new BaseEntity(entityType, entityTag);
                clipboard.createEntity(location, state);
            }
            else {
                SpongeSchematicReader.LOGGER.warn("Unknown entity when pasting schematic: " + id);
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        this.inputStream.close();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}

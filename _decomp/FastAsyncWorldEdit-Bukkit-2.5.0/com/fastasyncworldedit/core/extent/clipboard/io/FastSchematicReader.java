// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard.io;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.fastasyncworldedit.core.extent.clipboard.SimpleClipboard;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.extent.clipboard.LinearClipboard;
import java.io.InputStream;
import net.jpountz.lz4.LZ4BlockInputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArraysInputStream;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.util.function.Function;
import java.util.UUID;
import java.io.IOException;
import com.fastasyncworldedit.core.internal.io.FaweInputStream;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Iterator;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import java.util.ArrayList;
import java.io.OutputStream;
import net.jpountz.lz4.LZ4BlockOutputStream;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.jnbt.streamer.StreamDelegate;
import com.sk89q.jnbt.AdventureNBTConverter;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import java.util.List;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import com.sk89q.worldedit.world.DataFixer;
import com.sk89q.jnbt.NBTInputStream;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.extent.clipboard.io.NBTSchematicReader;

public class FastSchematicReader extends NBTSchematicReader
{
    private static final Logger LOGGER;
    private final NBTInputStream inputStream;
    private final DataFixer fixer;
    private int dataVersion;
    private int version;
    private int faweWritten;
    private FastByteArrayOutputStream blocksOut;
    private FaweOutputStream blocks;
    private FastByteArrayOutputStream biomesOut;
    private FaweOutputStream biomes;
    private List<Map<String, Object>> tiles;
    private List<Map<String, Object>> entities;
    private int width;
    private int height;
    private int length;
    private int offsetX;
    private int offsetY;
    private int offsetZ;
    private char[] palette;
    private char[] biomePalette;
    private BlockVector3 min;
    private boolean brokenEntities;
    private boolean isWorldEdit;
    
    public FastSchematicReader(final NBTInputStream inputStream) {
        this.dataVersion = -1;
        this.version = -1;
        this.faweWritten = -1;
        this.min = BlockVector3.ZERO;
        this.brokenEntities = false;
        this.isWorldEdit = false;
        Preconditions.checkNotNull((Object)inputStream);
        this.inputStream = inputStream;
        this.fixer = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getDataFixer();
    }
    
    public void setBrokenEntities(final boolean brokenEntities) {
        this.brokenEntities = brokenEntities;
    }
    
    private String fix(final String palettePart) {
        if (this.fixer == null || this.dataVersion == -1) {
            return palettePart;
        }
        return this.fixer.fixUp(DataFixer.FixTypes.BLOCK_STATE, palettePart, this.dataVersion);
    }
    
    private CompoundTag fixBlockEntity(final CompoundTag tag) {
        if (this.fixer == null || this.dataVersion == -1) {
            return tag;
        }
        return (CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.BLOCK_ENTITY, tag.asBinaryTag(), this.dataVersion));
    }
    
    private CompoundTag fixEntity(final CompoundTag tag) {
        if (this.fixer == null || this.dataVersion == -1) {
            return tag;
        }
        return (CompoundTag)AdventureNBTConverter.fromAdventure(this.fixer.fixUp(DataFixer.FixTypes.ENTITY, tag.asBinaryTag(), this.dataVersion));
    }
    
    private String fixBiome(final String biomePalettePart) {
        if (this.fixer == null || this.dataVersion == -1) {
            return biomePalettePart;
        }
        return this.fixer.fixUp(DataFixer.FixTypes.BIOME, biomePalettePart, this.dataVersion);
    }
    
    public StreamDelegate createVersionDelegate() {
        final StreamDelegate root = new StreamDelegate();
        final StreamDelegate schematic = root.add("Schematic");
        schematic.add("DataVersion").withInt((i, v) -> this.dataVersion = v);
        schematic.add("Version").withInt((i, v) -> {
            this.version = v;
            if (v == 1 && this.dataVersion == -1) {
                this.dataVersion = 1631;
            }
            return;
        });
        return root;
    }
    
    public StreamDelegate createDelegate() {
        final StreamDelegate root = new StreamDelegate();
        final StreamDelegate schematic = root.add("Schematic");
        schematic.add("Width").withInt((i, v) -> this.width = v);
        schematic.add("Height").withInt((i, v) -> this.height = v);
        schematic.add("Length").withInt((i, v) -> this.length = v);
        schematic.add("Offset").withValue((index, v) -> this.min = BlockVector3.at(v[0], v[1], v[2]));
        final StreamDelegate metadata = schematic.add("Metadata");
        metadata.add("WEOffsetX").withInt((i, v) -> this.offsetX = v);
        metadata.add("WEOffsetY").withInt((i, v) -> this.offsetY = v);
        metadata.add("WEOffsetZ").withInt((i, v) -> this.offsetZ = v);
        metadata.add("FAWEVersion").withInt((i, v) -> this.faweWritten = v);
        final StreamDelegate worldEditSection = metadata.add("WorldEdit");
        worldEditSection.withValue((index, v) -> this.isWorldEdit = true);
        final StreamDelegate paletteDelegate = schematic.add("Palette");
        paletteDelegate.withValue((ignore, v) -> {
            this.palette = new char[v.size()];
            v.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<String, Object> entry = iterator.next();
                final String palettePart = this.fix(entry.getKey());
                BlockState state;
                try {
                    state = BlockState.get(palettePart);
                }
                catch (final InputParseException ignored) {
                    FastSchematicReader.LOGGER.warn("Invalid BlockState in palette: {}. Block will be replaced with air.", (Object)palettePart);
                    state = BlockTypes.AIR.getDefaultState();
                }
                final int index2 = entry.getValue();
                this.palette[index2] = (char)state.getOrdinal();
            }
            return;
        });
        final StreamDelegate blockData = schematic.add("BlockData");
        blockData.withInfo((length, type) -> {
            this.blocksOut = new FastByteArrayOutputStream();
            new FaweOutputStream(new LZ4BlockOutputStream(this.blocksOut));
            final FaweOutputStream blocks;
            this.blocks = blocks;
            return;
        });
        blockData.withInt((index, value) -> this.blocks.write(value));
        final StreamDelegate tilesDelegate = schematic.add("BlockEntities");
        tilesDelegate.withInfo((length, type) -> this.tiles = new ArrayList<Map<String, Object>>(length));
        tilesDelegate.withElem((index, tile) -> this.tiles.add(tile));
        final StreamDelegate compatTilesDelegate = schematic.add("TileEntities");
        compatTilesDelegate.withInfo((length, type) -> this.tiles = new ArrayList<Map<String, Object>>(length));
        compatTilesDelegate.withElem((index, tile) -> this.tiles.add(tile));
        final StreamDelegate entitiesDelegate = schematic.add("Entities");
        entitiesDelegate.withInfo((length, type) -> this.entities = new ArrayList<Map<String, Object>>(length));
        entitiesDelegate.withElem((index, entity) -> this.entities.add(entity));
        final StreamDelegate biomePaletteDelegate = schematic.add("BiomePalette");
        biomePaletteDelegate.withValue((ignore, v) -> {
            this.biomePalette = new char[v.size()];
            v.entrySet().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Map.Entry<String, Object> entry2 = iterator2.next();
                BiomeType biome = null;
                try {
                    final String biomePalettePart = this.fixBiome(entry2.getKey());
                    biome = BiomeTypes.get(biomePalettePart);
                }
                catch (final InputParseException e) {
                    e.printStackTrace();
                }
                final int index3 = entry2.getValue();
                this.biomePalette[index3] = (char)biome.getInternalId();
            }
            return;
        });
        final StreamDelegate biomeData = schematic.add("BiomeData");
        biomeData.withInfo((length, type) -> {
            this.biomesOut = new FastByteArrayOutputStream();
            new FaweOutputStream(new LZ4BlockOutputStream(this.biomesOut));
            final FaweOutputStream biomes;
            this.biomes = biomes;
            return;
        });
        biomeData.withInt((index, value) -> this.biomes.write(value));
        return root;
    }
    
    private BlockState getBlockState(final int id) {
        return BlockTypesCache.states[this.palette[id]];
    }
    
    private BiomeType getBiomeType(final FaweInputStream fis) throws IOException {
        final char biomeId = this.biomePalette[fis.readVarInt()];
        return BiomeTypes.get(biomeId);
    }
    
    @Override
    public Clipboard read(final UUID uuid, final Function<BlockVector3, Clipboard> createOutput) throws IOException {
        final StreamDelegate root = this.createDelegate();
        final StreamDelegate versions = this.createVersionDelegate();
        this.inputStream.mark(Integer.MAX_VALUE);
        this.inputStream.readNamedTagLazy(versions);
        this.inputStream.reset();
        this.inputStream.readNamedTagLazy(root);
        if (this.version != 1 && this.version != 2) {
            throw new IOException("This schematic version is not supported; Version: " + this.version + ", DataVersion: " + this.dataVersion + ". It's very likely your schematic has an invalid file extension, if the schematic has been created on a version lower than 1.13.2, the extension MUST be `.schematic`, elsewise the schematic can't be read properly.");
        }
        if (this.blocks != null) {
            this.blocks.close();
        }
        if (this.biomes != null) {
            this.biomes.close();
        }
        this.blocks = null;
        this.biomes = null;
        final BlockVector3 dimensions = BlockVector3.at(this.width, this.height, this.length);
        BlockVector3 origin;
        if (this.offsetX != Integer.MIN_VALUE && this.offsetY != Integer.MIN_VALUE && this.offsetZ != Integer.MIN_VALUE) {
            origin = BlockVector3.at(-this.offsetX, -this.offsetY, -this.offsetZ);
        }
        else {
            origin = BlockVector3.ZERO;
        }
        Clipboard clipboard = createOutput.apply(dimensions);
        if (this.blocksOut != null && this.blocksOut.getSize() != 0) {
            try (final FaweInputStream fis = new FaweInputStream(new LZ4BlockInputStream(new FastByteArraysInputStream(this.blocksOut.toByteArrays())))) {
                if (clipboard instanceof final LinearClipboard linear) {
                    final int volume = this.width * this.height * this.length;
                    if (this.palette.length < 128) {
                        for (int index = 0; index < volume; ++index) {
                            final int ordinal = fis.read();
                            linear.setBlock(index, this.getBlockState(ordinal));
                        }
                    }
                    else {
                        for (int index = 0; index < volume; ++index) {
                            final int ordinal = fis.readVarInt();
                            linear.setBlock(index, this.getBlockState(ordinal));
                        }
                    }
                }
                else if (this.palette.length < 128) {
                    for (int y = 0; y < this.height; ++y) {
                        for (int z = 0; z < this.length; ++z) {
                            for (int x = 0; x < this.width; ++x) {
                                final int ordinal2 = fis.read();
                                clipboard.setBlock(x, y, z, this.getBlockState(ordinal2));
                            }
                        }
                    }
                }
                else {
                    for (int y = 0; y < this.height; ++y) {
                        for (int z = 0; z < this.length; ++z) {
                            for (int x = 0; x < this.width; ++x) {
                                final int ordinal2 = fis.readVarInt();
                                clipboard.setBlock(x, y, z, this.getBlockState(ordinal2));
                            }
                        }
                    }
                }
            }
        }
        if (this.biomesOut != null && this.biomesOut.getSize() != 0 && this.biomePalette != null && this.biomePalette.length > 0) {
            try (final FaweInputStream fis = new FaweInputStream(new LZ4BlockInputStream(new FastByteArraysInputStream(this.biomesOut.toByteArrays())))) {
                for (int z2 = 0; z2 < this.length; ++z2) {
                    for (int x2 = 0; x2 < this.width; ++x2) {
                        final BiomeType biome = this.getBiomeType(fis);
                        for (int y2 = 0; y2 < this.height; ++y2) {
                            clipboard.setBiome(x2, y2, z2, biome);
                        }
                    }
                }
            }
        }
        if (this.tiles != null && !this.tiles.isEmpty()) {
            for (final Map<String, Object> tileRaw : this.tiles) {
                final CompoundTag tile = FaweCache.INSTANCE.asTag(tileRaw);
                final int[] pos = tile.getIntArray("Pos");
                int x;
                int y3;
                int z3;
                if (pos.length != 3) {
                    if (!tile.containsKey("x") || !tile.containsKey("y") || !tile.containsKey("z")) {
                        return null;
                    }
                    x = tile.getInt("x");
                    y3 = tile.getInt("y");
                    z3 = tile.getInt("z");
                }
                else {
                    x = pos[0];
                    y3 = pos[1];
                    z3 = pos[2];
                }
                final Map<String, Tag> values = new HashMap<String, Tag>(tile.getValue());
                final Tag id = values.get("Id");
                if (id != null) {
                    values.put("x", new IntTag(x));
                    values.put("y", new IntTag(y3));
                    values.put("z", new IntTag(z3));
                    values.put("id", id);
                }
                else if (values.get("id") != null) {
                    values.put("x", new IntTag(x));
                    values.put("y", new IntTag(y3));
                    values.put("z", new IntTag(z3));
                }
                values.remove("Id");
                values.remove("Pos");
                clipboard.setTile(x, y3, z3, this.fixBlockEntity(new CompoundTag(values)));
            }
        }
        if (this.entities != null && !this.entities.isEmpty()) {
            for (final Map<String, Object> entRaw : this.entities) {
                final Map<String, Tag> value = new HashMap<String, Tag>(FaweCache.INSTANCE.asTag(entRaw).getValue());
                StringTag id2 = value.get("Id");
                if (id2 == null) {
                    id2 = value.get("id");
                    if (id2 == null) {
                        continue;
                    }
                }
                value.put("id", id2);
                value.remove("Id");
                final EntityType type = EntityTypes.parse(id2.getValue());
                if (type != null) {
                    final CompoundTag ent = this.fixEntity(new CompoundTag(value));
                    final BaseEntity state = new BaseEntity(type, ent);
                    final Location loc = ent.getEntityLocation(clipboard);
                    if (this.brokenEntities) {
                        clipboard.createEntity(loc, state);
                    }
                    else {
                        if (!this.isWorldEdit && this.faweWritten == -1) {
                            final int locX = loc.getBlockX();
                            final int locY = loc.getBlockY();
                            final int locZ = loc.getBlockZ();
                            final BlockVector3 max = this.min.add(dimensions).subtract(BlockVector3.ONE);
                            if (locX < this.min.getX() || locY < this.min.getY() || locZ < this.min.getZ() || locX > max.getX() || locY > max.getY() || locZ > max.getZ()) {
                                for (final Entity e : clipboard.getEntities()) {
                                    clipboard.removeEntity(e);
                                }
                                FastSchematicReader.LOGGER.error("Detected schematic entity outside clipboard region. FAWE will not load entities. Please try loading the schematic with the format \"legacyentity\"");
                                break;
                            }
                        }
                        clipboard.createEntity(loc.setPosition(loc.subtract(this.min.toVector3())), state);
                    }
                }
                else {
                    FastSchematicReader.LOGGER.error("Invalid entity: {}", (Object)id2);
                }
            }
        }
        clipboard.setOrigin(origin);
        if (clipboard instanceof SimpleClipboard && !this.min.equals(BlockVector3.ZERO)) {
            clipboard = new BlockArrayClipboard((SimpleClipboard)clipboard, this.min);
        }
        return clipboard;
    }
    
    @Override
    public void close() throws IOException {
        this.inputStream.close();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}

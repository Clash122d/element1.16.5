// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.BaseEntity;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import com.google.common.collect.Maps;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.regions.Region;
import java.util.List;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.ByteArrayTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import com.sk89q.jnbt.IntArrayTag;
import com.sk89q.jnbt.ShortTag;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.jnbt.IntTag;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import com.sk89q.jnbt.Tag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.google.common.base.Preconditions;
import com.sk89q.jnbt.NBTOutputStream;

@Deprecated
public class SpongeSchematicWriter implements ClipboardWriter
{
    private static final int CURRENT_VERSION = 2;
    private static final int MAX_SIZE = 65535;
    private final NBTOutputStream outputStream;
    
    public SpongeSchematicWriter(final NBTOutputStream outputStream) {
        Preconditions.checkNotNull((Object)outputStream);
        this.outputStream = outputStream;
    }
    
    @Override
    public void write(final Clipboard clipboard) throws IOException {
        clipboard.flush();
        this.outputStream.writeNamedTag("Schematic", new CompoundTag(this.write2(clipboard)));
    }
    
    private Map<String, Tag> write2(final Clipboard clipboard) {
        final Region region = clipboard.getRegion();
        final BlockVector3 origin = clipboard.getOrigin();
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 offset = min.subtract(origin);
        final int width = region.getWidth();
        final int height = region.getHeight();
        final int length = region.getLength();
        if (width > 65535) {
            throw new IllegalArgumentException("Width of region too large for a .schematic");
        }
        if (height > 65535) {
            throw new IllegalArgumentException("Height of region too large for a .schematic");
        }
        if (length > 65535) {
            throw new IllegalArgumentException("Length of region too large for a .schematic");
        }
        final Map<String, Tag> schematic = new HashMap<String, Tag>();
        schematic.put("Version", new IntTag(2));
        schematic.put("DataVersion", new IntTag(WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getDataVersion()));
        final Map<String, Tag> metadata = new HashMap<String, Tag>();
        metadata.put("WEOffsetX", new IntTag(offset.getBlockX()));
        metadata.put("WEOffsetY", new IntTag(offset.getBlockY()));
        metadata.put("WEOffsetZ", new IntTag(offset.getBlockZ()));
        metadata.put("FAWEVersion", new IntTag(Fawe.instance().getVersion().build));
        schematic.put("Metadata", new CompoundTag(metadata));
        schematic.put("Width", new ShortTag((short)width));
        schematic.put("Height", new ShortTag((short)height));
        schematic.put("Length", new ShortTag((short)length));
        schematic.put("Offset", new IntArrayTag(new int[] { min.getBlockX(), min.getBlockY(), min.getBlockZ() }));
        int paletteMax = 0;
        final Map<String, Integer> palette = new HashMap<String, Integer>();
        final List<CompoundTag> tileEntities = new ArrayList<CompoundTag>();
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream(width * height * length);
        for (int y = 0; y < height; ++y) {
            final int y2 = min.getBlockY() + y;
            for (int z = 0; z < length; ++z) {
                final int z2 = min.getBlockZ() + z;
                for (int x = 0; x < width; ++x) {
                    final int x2 = min.getBlockX() + x;
                    final BlockVector3 point = BlockVector3.at(x2, y2, z2);
                    final BaseBlock block = clipboard.getFullBlock(point);
                    if (block.getNbtData() != null) {
                        final Map<String, Tag> values = new HashMap<String, Tag>(block.getNbtData().getValue());
                        values.remove("id");
                        values.remove("x");
                        values.remove("y");
                        values.remove("z");
                        values.put("Id", new StringTag(block.getNbtId()));
                        values.put("Pos", new IntArrayTag(new int[] { x, y, z }));
                        tileEntities.add(new CompoundTag(values));
                    }
                    final String blockKey = block.toImmutableState().getAsString();
                    int blockId;
                    if (palette.containsKey(blockKey)) {
                        blockId = palette.get(blockKey);
                    }
                    else {
                        blockId = paletteMax;
                        palette.put(blockKey, blockId);
                        ++paletteMax;
                    }
                    while ((blockId & 0xFFFFFF80) != 0x0) {
                        buffer.write((blockId & 0x7F) | 0x80);
                        blockId >>>= 7;
                    }
                    buffer.write(blockId);
                }
            }
        }
        schematic.put("PaletteMax", new IntTag(paletteMax));
        final Map<String, Tag> paletteTag = new HashMap<String, Tag>();
        palette.forEach((key, value) -> paletteTag.put(key, new IntTag(value)));
        schematic.put("Palette", new CompoundTag(paletteTag));
        schematic.put("BlockData", new ByteArrayTag(buffer.toByteArray()));
        schematic.put("BlockEntities", new ListTag(CompoundTag.class, tileEntities));
        if (clipboard.hasBiomes()) {
            this.writeBiomes(clipboard, schematic);
        }
        if (!clipboard.getEntities().isEmpty()) {
            this.writeEntities(clipboard, schematic);
        }
        return schematic;
    }
    
    private void writeBiomes(final Clipboard clipboard, final Map<String, Tag> schematic) {
        final BlockVector3 min = clipboard.getMinimumPoint();
        final int width = clipboard.getRegion().getWidth();
        final int length = clipboard.getRegion().getLength();
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream(width * length);
        int paletteMax = 0;
        final Map<String, Integer> palette = new HashMap<String, Integer>();
        for (int z = 0; z < length; ++z) {
            final int z2 = min.getBlockZ() + z;
            for (int x = 0; x < width; ++x) {
                final int x2 = min.getBlockX() + x;
                final BlockVector3 pt = BlockVector3.at(x2, min.getBlockY(), z2);
                final BiomeType biome = clipboard.getBiome(pt);
                final String biomeKey = biome.getId();
                int biomeId;
                if (palette.containsKey(biomeKey)) {
                    biomeId = palette.get(biomeKey);
                }
                else {
                    biomeId = paletteMax;
                    palette.put(biomeKey, biomeId);
                    ++paletteMax;
                }
                while ((biomeId & 0xFFFFFF80) != 0x0) {
                    buffer.write((biomeId & 0x7F) | 0x80);
                    biomeId >>>= 7;
                }
                buffer.write(biomeId);
            }
        }
        schematic.put("BiomePaletteMax", new IntTag(paletteMax));
        final Map<String, Tag> paletteTag = new HashMap<String, Tag>();
        palette.forEach((key, value) -> paletteTag.put(key, new IntTag(value)));
        schematic.put("BiomePalette", new CompoundTag(paletteTag));
        schematic.put("BiomeData", new ByteArrayTag(buffer.toByteArray()));
    }
    
    private void writeEntities(final Clipboard clipboard, final Map<String, Tag> schematic) {
        final List<CompoundTag> entities = clipboard.getEntities().stream().map(e -> {
            final BaseEntity state = e.getState();
            if (state == null) {
                return null;
            }
            else {
                final Map<String, Tag> values = Maps.newHashMap();
                final CompoundTag rawData = state.getNbtData();
                if (rawData != null) {
                    values.putAll(rawData.getValue());
                }
                values.remove("id");
                values.put("Id", new StringTag(state.getType().getId()));
                final Location location = e.getLocation();
                values.put("Pos", this.writeVector(location.toVector()));
                values.put("Rotation", this.writeRotation(location));
                return new CompoundTag(values);
            }
        }).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<CompoundTag>>)Collectors.toList());
        if (entities.isEmpty()) {
            return;
        }
        schematic.put("Entities", new ListTag(CompoundTag.class, entities));
    }
    
    @Override
    public void close() throws IOException {
        this.outputStream.close();
    }
}

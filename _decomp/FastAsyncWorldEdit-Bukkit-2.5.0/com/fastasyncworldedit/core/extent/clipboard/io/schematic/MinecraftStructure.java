// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard.io.schematic;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.registry.state.AbstractProperty;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectArrayMap;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.jnbt.NamedTag;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.storage.NBTConversions;
import com.sk89q.jnbt.IntTag;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.jnbt.StringTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.jnbt.Tag;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.CompoundTag;
import java.io.IOException;
import java.util.UUID;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import javax.annotation.Nonnull;
import com.sk89q.jnbt.NBTOutputStream;
import com.sk89q.jnbt.NBTInputStream;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;

public class MinecraftStructure implements ClipboardReader, ClipboardWriter
{
    private static final Logger LOGGER;
    private static final int WARN_SIZE = 32;
    private NBTInputStream inputStream;
    private NBTOutputStream out;
    
    public MinecraftStructure(@Nonnull final NBTInputStream inputStream) {
        this.inputStream = inputStream;
    }
    
    public MinecraftStructure(final NBTOutputStream out) {
        this.out = out;
    }
    
    @Override
    public Clipboard read() throws IOException {
        return this.read(UUID.randomUUID());
    }
    
    @Override
    public Clipboard read(final UUID clipboardId) throws IOException {
        final NamedTag rootTag = this.inputStream.readNamedTag();
        if (!rootTag.getName().isEmpty()) {
            throw new IOException("Root tag has name - are you sure this is a structure?");
        }
        final Map<String, Tag> tags = ((CompoundTag)rootTag.getTag()).getValue();
        final ListTag size = tags.get("size");
        final int width = size.getInt(0);
        final int height = size.getInt(1);
        final int length = size.getInt(2);
        final BlockVector3 origin = BlockVector3.at(0, 0, 0);
        final CuboidRegion region = new CuboidRegion(origin, origin.add(width, height, length).subtract(BlockVector3.ONE));
        final Clipboard clipboard = new BlockArrayClipboard(region, clipboardId);
        final ListTag blocks = tags.get("blocks");
        if (blocks != null) {
            final List<CompoundTag> palette = (List<CompoundTag>)tags.get("palette").getValue();
            final BlockState[] combinedArray = new BlockState[palette.size()];
            for (int i = 0; i < palette.size(); ++i) {
                final CompoundTag compound = palette.get(i);
                final Map<String, Tag> map = compound.getValue();
                final String name = map.get("Name").getValue();
                final BlockType type = BlockTypes.get(name);
                BlockState state = type.getDefaultState();
                final CompoundTag properties = map.get("Properties");
                if (properties != null) {
                    for (final Map.Entry<String, Tag> entry : properties.getValue().entrySet()) {
                        final String key = entry.getKey();
                        final String value = entry.getValue().getValue();
                        final Property<Object> property = type.getProperty(key);
                        state = state.with(property, property.getValueFor(value));
                    }
                }
                combinedArray[i] = state;
            }
            final List<CompoundTag> blocksList = (List<CompoundTag>)tags.get("blocks").getValue();
            try {
                for (final CompoundTag compound2 : blocksList) {
                    final Map<String, Tag> blockMap = compound2.getValue();
                    final IntTag stateTag = blockMap.get("state");
                    final ListTag posTag = blockMap.get("pos");
                    final BlockState state2 = combinedArray[stateTag.getValue()];
                    final int x = posTag.getInt(0);
                    final int y = posTag.getInt(1);
                    final int z = posTag.getInt(2);
                    if (state2.getBlockType().getMaterial().hasContainer()) {
                        final CompoundTag nbt = blockMap.get("nbt");
                        if (nbt != null) {
                            final BaseBlock block = state2.toBaseBlock(nbt);
                            clipboard.setBlock(x, y, z, block);
                            continue;
                        }
                    }
                    clipboard.setBlock(x, y, z, state2);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        final ListTag entities = tags.get("entities");
        if (entities != null) {
            final List<CompoundTag> entityList = (List<CompoundTag>)entities.getValue();
            for (final CompoundTag entityEntry : entityList) {
                final Map<String, Tag> entityEntryMap = entityEntry.getValue();
                final ListTag posTag2 = entityEntryMap.get("pos");
                final CompoundTag nbtTag = entityEntryMap.get("nbt");
                final String id = nbtTag.getString("Id");
                final Location location = NBTConversions.toLocation(clipboard, posTag2, nbtTag.getListTag("Rotation"));
                if (!id.isEmpty()) {
                    final BaseEntity state3 = new BaseEntity(EntityTypes.get(id), nbtTag);
                    clipboard.createEntity(location, state3);
                }
            }
        }
        return clipboard;
    }
    
    @Override
    public void write(final Clipboard clipboard) throws IOException {
        clipboard.flush();
        this.write(clipboard, "FAWE");
    }
    
    public void write(final Clipboard clipboard, final String owner) throws IOException {
        final Region region = clipboard.getRegion();
        final int width = region.getWidth();
        final int height = region.getHeight();
        final int length = region.getLength();
        if (width > 32 || height > 32 || length > 32) {
            MinecraftStructure.LOGGER.info("A structure longer than 32 is unsupported by minecraft (but probably still works)");
        }
        final Map<String, Object> structure = FaweCache.INSTANCE.asMap("version", 1, "author", owner);
        final Int2ObjectArrayMap<Integer> indexes = new Int2ObjectArrayMap<Integer>();
        structure.put("size", Arrays.asList(width, height, length));
        final ArrayList<HashMap<String, Object>> palette = new ArrayList<HashMap<String, Object>>();
        for (final BlockVector3 point : region) {
            final BlockState block = clipboard.getBlock(point);
            final int combined = block.getInternalId();
            final BlockType type = block.getBlockType();
            if (type != BlockTypes.STRUCTURE_VOID) {
                if (indexes.containsKey(combined)) {
                    continue;
                }
                indexes.put(combined, palette.size());
                final HashMap<String, Object> paletteEntry = new HashMap<String, Object>();
                paletteEntry.put("Name", type.getId());
                if (block.getInternalId() != type.getInternalId()) {
                    Map<String, Object> properties = null;
                    for (final AbstractProperty property : type.getProperties()) {
                        final int propIndex = property.getIndex(block.getInternalId());
                        if (propIndex != 0) {
                            if (properties == null) {
                                properties = new HashMap<String, Object>();
                            }
                            final Object value = property.getValues().get(propIndex);
                            properties.put(property.getName(), value.toString());
                        }
                    }
                    if (properties != null) {
                        paletteEntry.put("Properties", properties);
                    }
                }
                palette.add(paletteEntry);
            }
        }
        if (!palette.isEmpty()) {
            structure.put("palette", palette);
        }
        final ArrayList<Map<String, Object>> blocks = new ArrayList<Map<String, Object>>();
        final BlockVector3 min = region.getMinimumPoint();
        for (final BlockVector3 point2 : region) {
            final BaseBlock block2 = clipboard.getFullBlock(point2);
            if (block2.getBlockType() != BlockTypes.STRUCTURE_VOID) {
                final int combined2 = block2.getInternalId();
                final int index = indexes.get(combined2);
                final List<Integer> pos = Arrays.asList(point2.getX() - min.getX(), point2.getY() - min.getY(), point2.getZ() - min.getZ());
                if (!block2.hasNbtData()) {
                    blocks.add(FaweCache.INSTANCE.asMap("state", index, "pos", pos));
                }
                else {
                    blocks.add(FaweCache.INSTANCE.asMap("state", index, "pos", pos, "nbt", block2.getNbtData()));
                }
            }
        }
        if (!blocks.isEmpty()) {
            structure.put("blocks", blocks);
        }
        final ArrayList<Map<String, Object>> entities = new ArrayList<Map<String, Object>>();
        for (final Entity entity : clipboard.getEntities()) {
            final Location loc = entity.getLocation();
            final List<Double> pos2 = Arrays.asList(loc.getX(), loc.getY(), loc.getZ());
            final List<Integer> blockPos = Arrays.asList(loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
            final BaseEntity state = entity.getState();
            if (state != null) {
                final CompoundTag nbt = state.getNbtData();
                final Map<String, Tag> nbtMap = nbt.getValue();
                nbtMap.put("Rotation", this.writeRotation(entity.getLocation()));
                nbtMap.put("id", new StringTag(state.getType().getId()));
                final Map<String, Object> entityMap = FaweCache.INSTANCE.asMap("pos", pos2, "blockPos", blockPos, "nbt", nbt);
                entities.add(entityMap);
            }
        }
        if (!entities.isEmpty()) {
            structure.put("entities", entities);
        }
        this.out.writeNamedTag("", FaweCache.INSTANCE.asTag(structure));
        this.close();
    }
    
    @Override
    public void close() throws IOException {
        if (this.inputStream != null) {
            this.inputStream.close();
        }
        if (this.out != null) {
            this.out.close();
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}

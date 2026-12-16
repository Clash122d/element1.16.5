// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.region;

import org.bukkit.block.Block;
import lombok.Generated;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.Iterator;
import java.io.Writer;
import java.io.FileWriter;
import java.io.BufferedWriter;
import ru.elementcraft.elementarenaregen.utils.FastBlockInteraction;
import me.lucko.helper.serialize.BlockRegion;
import java.io.IOException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.io.Reader;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.elementarenaregen.states.ScanChangedBlocksState;
import ru.elementcraft.elementarenaregen.states.WaitingState;
import java.util.HashMap;
import java.util.function.Consumer;
import ru.elementcraft.elementarenaregen.states.ZoneState;
import java.time.Duration;
import org.bukkit.block.data.BlockData;
import java.util.Map;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import org.bukkit.World;
import java.util.logging.Logger;
import java.io.File;

public class Zone implements Cuboid
{
    private final String name;
    private final File path;
    private final Logger logger;
    private World world;
    private BlockPosition min;
    private BlockPosition max;
    private final Map<BlockPosition, BlockData> blocks;
    private boolean saving;
    private boolean loaded;
    private Duration regenDelay;
    private int blocksPerTick;
    private ZoneState zoneState;
    private Consumer<ZoneState> stateListener;
    
    public Zone(final String name, final File directory, final Logger logger) {
        this.blocks = new HashMap<BlockPosition, BlockData>();
        this.saving = false;
        this.loaded = false;
        this.regenDelay = Duration.ofMillis(Long.MAX_VALUE);
        this.blocksPerTick = 100;
        this.stateListener = null;
        this.name = name;
        this.path = new File(directory, this.name + ".dat");
        this.logger = logger;
        this.zoneState = new WaitingState(this);
    }
    
    public Zone setZoneState(final ZoneState zoneState) {
        if (zoneState == null) {
            this.zoneState = new WaitingState(this);
            return this;
        }
        if (this.zoneState != null) {
            this.zoneState.onRemove();
        }
        (this.zoneState = zoneState).onAdded();
        if (this.stateListener != null) {
            this.stateListener.accept(this.zoneState);
        }
        return this;
    }
    
    public Zone setRegenDelay(final Duration regenDelay) {
        this.regenDelay = regenDelay;
        return this;
    }
    
    public Zone setBlocksPerTick(final int blocksPerTick) {
        this.blocksPerTick = blocksPerTick;
        return this;
    }
    
    public Zone setStateListener(final Consumer<ZoneState> stateListener) {
        this.stateListener = stateListener;
        return this;
    }
    
    public void scheduleRegen() {
        this.setZoneState(new ScanChangedBlocksState(this));
    }
    
    public void scheduleWaiting() {
        this.setZoneState(new WaitingState(this));
    }
    
    public void handle() {
        try {
            this.zoneState.handle();
        }
        catch (final Exception e) {
            this.setZoneState(new WaitingState(this));
            throw e;
        }
    }
    
    public CompletableFuture<Boolean> load() {
        if (!this.path.exists()) {
            return CompletableFuture.completedFuture(false);
        }
        return CompletableFuture.supplyAsync(() -> {
            this.blocks.clear();
            try {
                new BufferedReader(new FileReader(this.path));
                final BufferedReader bufferedReader;
                try (final BufferedReader reader = bufferedReader) {
                    this.world = Bukkit.getWorld(reader.readLine());
                    this.min = new BlockPosition(Integer.parseInt(reader.readLine()), Integer.parseInt(reader.readLine()), Integer.parseInt(reader.readLine()));
                    this.max = new BlockPosition(Integer.parseInt(reader.readLine()), Integer.parseInt(reader.readLine()), Integer.parseInt(reader.readLine()));
                    while (true) {
                        final String block = reader.readLine();
                        final Object o;
                        if (o != null) {
                            final String[] data = block.split("\t");
                            final String[] positionData = data[0].split(";");
                            final BlockPosition position = new BlockPosition(Integer.parseInt(positionData[0]), Integer.parseInt(positionData[1]), Integer.parseInt(positionData[2]));
                            final BlockData blockData = Bukkit.createBlockData(data[1]);
                            this.blocks.put(position, blockData);
                        }
                        else {
                            break;
                        }
                    }
                    true;
                    return;
                }
            }
            catch (final IOException e) {
                this.blocks.clear();
                this.logger.log(Level.SEVERE, "Exception on arena '" + this.name + "' loading", (Throwable)e);
                return Boolean.valueOf(false);
            }
        }).whenComplete((__, e) -> {
            if (e != null) {
                this.blocks.clear();
                this.logger.log(Level.SEVERE, "Exception on arena '" + this.name + "' loading", e);
            }
            else {
                this.loaded = true;
            }
        });
    }
    
    public void save(final BlockRegion region) {
        final me.lucko.helper.serialize.BlockPosition min = region.getMin();
        final me.lucko.helper.serialize.BlockPosition max = region.getMax();
        final World w = Bukkit.getWorld(min.getWorld());
        this.save(w, BlockPosition.from(min), BlockPosition.from(max));
    }
    
    public CompletableFuture<Boolean> save(final World world, final BlockPosition min, final BlockPosition max) {
        if (this.saving) {
            return CompletableFuture.completedFuture(false);
        }
        this.saving = true;
        final BlockPosition minPosition = new BlockPosition(Math.min(min.getX(), max.getX()), Math.min(min.getY(), max.getY()), Math.min(min.getZ(), max.getZ()));
        final BlockPosition maxPosition = new BlockPosition(Math.max(min.getX(), max.getX()), Math.max(min.getY(), max.getY()), Math.max(min.getZ(), max.getZ()));
        return CompletableFuture.supplyAsync(() -> {
            final HashMap<BlockPosition, BlockData> blocks = new HashMap<BlockPosition, BlockData>();
            FastBlockInteraction.runCuboid(world, minPosition, maxPosition, block -> {
                if (block.getType().isAir()) {
                    return;
                }
                else {
                    final BlockPosition blockPosition = new BlockPosition(block);
                    final BlockData blockData = block.getBlockData();
                    blocks.put(blockPosition, blockData);
                    return;
                }
            });
            return blocks;
        }).thenApplyAsync(blocks -> {
            this.blocks.clear();
            this.blocks.putAll(blocks);
            try {
                new BufferedWriter(new FileWriter(this.path));
                final BufferedWriter bufferedWriter;
                final BufferedWriter writer = bufferedWriter;
                try {
                    writer.write(world.getName());
                    writer.newLine();
                    writer.write(String.valueOf(min.getX()));
                    writer.newLine();
                    writer.write(String.valueOf(min.getY()));
                    writer.newLine();
                    writer.write(String.valueOf(min.getZ()));
                    writer.newLine();
                    writer.write(String.valueOf(max.getX()));
                    writer.newLine();
                    writer.write(String.valueOf(max.getY()));
                    writer.newLine();
                    writer.write(String.valueOf(max.getZ()));
                    writer.newLine();
                    blocks.keySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final BlockPosition blockPosition2 = iterator.next();
                        final BlockData blockData2 = blocks.get(blockPosition2);
                        writer.write(String.valueOf(blockPosition2) + "\t" + blockData2.getAsString());
                        writer.newLine();
                    }
                    writer.close();
                }
                catch (final Throwable t2) {
                    try {
                        writer.close();
                    }
                    catch (final Throwable exception) {
                        t2.addSuppressed(exception);
                    }
                    throw t2;
                }
            }
            catch (final IOException e) {
                this.logger.log(Level.SEVERE, "Exception on arena '" + this.name + "' saving", (Throwable)e);
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }).whenComplete((__, e) -> {
            this.saving = false;
            if (e != null) {
                this.blocks.clear();
                this.logger.log(Level.SEVERE, "Exception on arena '" + this.name + "' creating", e);
            }
            else {
                this.min = minPosition;
                this.max = maxPosition;
                this.world = world;
                this.loaded = true;
            }
        });
    }
    
    public Zone forceRegen() {
        if (!this.loaded) {
            return this;
        }
        final BlockData air = Material.AIR.createBlockData();
        FastBlockInteraction.runCuboid(this.world, this.min, this.max, block -> {
            final BlockPosition blockPosition = new BlockPosition(block);
            final BlockData blockData = this.blocks.get(blockPosition);
            if (blockData == null) {
                if (!block.getType().isAir()) {
                    FastBlockInteraction.setBlockFast(this.getWorld(), blockPosition.getX(), blockPosition.getY(), blockPosition.getZ(), air);
                }
                return;
            }
            else if (blockData.equals(block.getBlockData())) {
                return;
            }
            else {
                FastBlockInteraction.setBlockFast(this.getWorld(), blockPosition.getX(), blockPosition.getY(), blockPosition.getZ(), blockData);
                FastBlockInteraction.updateLighting(this.getWorld(), blockPosition.getX(), blockPosition.getY(), blockPosition.getZ());
                return;
            }
        });
        return this;
    }
    
    @Override
    public boolean isInside(final Location loc) {
        if (this.world == null || this.min == null || this.max == null) {
            return false;
        }
        if (loc.getWorld() != this.world) {
            return false;
        }
        final double xLocIn = loc.getX();
        final double yLocIn = loc.getY();
        final double zLocIn = loc.getZ();
        return xLocIn >= this.min.getX() && xLocIn <= this.max.getX() && yLocIn >= this.min.getY() && yLocIn <= this.max.getY() && zLocIn >= this.min.getZ() && zLocIn <= this.max.getZ();
    }
    
    public BlockData getSavedBlockData(final BlockPosition position) {
        return this.blocks.get(position);
    }
    
    public Set<Map.Entry<BlockPosition, BlockData>> getAllBlocks() {
        return this.blocks.entrySet();
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public File getPath() {
        return this.path;
    }
    
    @Generated
    public Logger getLogger() {
        return this.logger;
    }
    
    @Generated
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Generated
    @Override
    public BlockPosition getMin() {
        return this.min;
    }
    
    @Generated
    @Override
    public BlockPosition getMax() {
        return this.max;
    }
    
    @Generated
    public Map<BlockPosition, BlockData> getBlocks() {
        return this.blocks;
    }
    
    @Generated
    public boolean isSaving() {
        return this.saving;
    }
    
    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }
    
    @Generated
    public Duration getRegenDelay() {
        return this.regenDelay;
    }
    
    @Generated
    public int getBlocksPerTick() {
        return this.blocksPerTick;
    }
    
    @Generated
    public ZoneState getZoneState() {
        return this.zoneState;
    }
    
    @Generated
    public Consumer<ZoneState> getStateListener() {
        return this.stateListener;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Zone(name=" + this.getName() + ", path=" + String.valueOf(this.getPath()) + ", world=" + String.valueOf(this.getWorld()) + ", min=" + String.valueOf(this.getMin()) + ", max=" + String.valueOf(this.getMax()) + ", saving=" + this.isSaving() + ", loaded=" + this.isLoaded() + ", regenDelay=" + String.valueOf(this.getRegenDelay()) + ", blocksPerTick=" + this.getBlocksPerTick() + ", zoneState=" + String.valueOf(this.getZoneState());
    }
}

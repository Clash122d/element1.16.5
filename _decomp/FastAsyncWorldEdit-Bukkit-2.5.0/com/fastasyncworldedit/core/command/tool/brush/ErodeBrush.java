// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import java.util.function.Function;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Arrays;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.clipboard.CPUOptimizedClipboard;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class ErodeBrush implements Brush
{
    private static final BlockVector3[] FACES_TO_CHECK;
    private final int erodeFaces;
    private final int erodeRecursion;
    private final int fillFaces;
    private final int fillRecursion;
    
    public ErodeBrush() {
        this(2, 1, 5, 1);
    }
    
    public ErodeBrush(final int erodeFaces, final int erodeRecursion, final int fillFaces, final int fillRecursion) {
        this.erodeFaces = erodeFaces;
        this.erodeRecursion = erodeRecursion;
        this.fillFaces = fillFaces;
        this.fillRecursion = fillRecursion;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        this.erosion(editSession, this.erodeFaces, this.erodeRecursion, this.fillFaces, this.fillRecursion, position, size);
    }
    
    public void erosion(final EditSession es, final int erodeFaces, final int erodeRecursion, final int fillFaces, final int fillRecursion, final BlockVector3 target, final double size) {
        final int brushSize = (int)size;
        final int brushSizeSquared = (int)(size * size);
        final Location min = new Location(es.getWorld(), target.toVector3().subtract(size, size, size));
        final Location max = new Location(es.getWorld(), target.toVector3().add(size, size, size));
        final Region region = new CuboidRegion(es.getWorld(), min.toBlockPoint(), max.toBlockPoint());
        final Clipboard buffer1 = new CPUOptimizedClipboard(region);
        final Clipboard buffer2 = new CPUOptimizedClipboard(region);
        final int bx = target.getBlockX();
        final int by = target.getBlockY();
        final int bz = target.getBlockZ();
        for (int x = -brushSize, relx = 0; x <= brushSize; ++x, ++relx) {
            final int x2 = x + bx;
            for (int y = -brushSize, rely = 0; y <= brushSize; ++y, ++rely) {
                final int y2 = y + by;
                for (int z = -brushSize, relz = 0; z <= brushSize; ++z, ++relz) {
                    final int z2 = z + bz;
                    final BlockState state = es.getBlock(x2, y2, z2);
                    buffer1.setBlock(relx, rely, relz, state);
                    buffer2.setBlock(relx, rely, relz, state);
                }
            }
        }
        int swap = 0;
        for (int i = 0; i < erodeRecursion; ++i) {
            this.erosionIteration(brushSize, brushSizeSquared, erodeFaces, (swap % 2 == 0) ? buffer1 : buffer2, (swap % 2 == 1) ? buffer1 : buffer2);
            ++swap;
        }
        for (int i = 0; i < fillRecursion; ++i) {
            this.fillIteration(brushSize, brushSizeSquared, fillFaces, (swap % 2 == 0) ? buffer1 : buffer2, (swap % 2 == 1) ? buffer1 : buffer2);
            ++swap;
        }
        final Clipboard finalBuffer = (swap % 2 == 0) ? buffer1 : buffer2;
        for (final BlockVector3 pos : finalBuffer) {
            final BlockState block = pos.getBlock(finalBuffer);
            es.setBlock(pos.getX() + bx - brushSize, pos.getY() + by - brushSize, pos.getZ() + bz - brushSize, block);
        }
    }
    
    private void fillIteration(final int brushSize, final int brushSizeSquared, final int fillFaces, final Clipboard current, final Clipboard target) {
        int[] frequency = null;
        for (int x = -brushSize, relx = 0; x <= brushSize; ++x, ++relx) {
            final int x2 = x * x;
            for (int z = -brushSize, relz = 0; z <= brushSize; ++z, ++relz) {
                final int x2y2 = x2 + z * z;
                for (int y = -brushSize, rely = 0; y <= brushSize; ++y, ++rely) {
                    final int cube = x2y2 + y * y;
                    target.setBlock(relx, rely, relz, current.getBlock(relx, rely, relz));
                    if (cube < brushSizeSquared) {
                        final BaseBlock state = current.getFullBlock(relx, rely, relz);
                        if (!state.getBlockType().getMaterial().isMovementBlocker()) {
                            BaseBlock highestState = state;
                            if (frequency == null) {
                                frequency = new int[BlockTypes.size()];
                            }
                            else {
                                Arrays.fill(frequency, 0);
                            }
                            int total = 0;
                            int highest = 1;
                            for (final BlockVector3 offs : ErodeBrush.FACES_TO_CHECK) {
                                final BaseBlock next = current.getFullBlock(relx + offs.getBlockX(), rely + offs.getBlockY(), relz + offs.getBlockZ());
                                if (next.getBlockType().getMaterial().isMovementBlocker()) {
                                    ++total;
                                    final int count = ++frequency[next.getInternalBlockTypeId()];
                                    if (count >= highest) {
                                        highest = count;
                                        highestState = next;
                                    }
                                }
                            }
                            if (total >= fillFaces) {
                                target.setBlock(relx, rely, relz, highestState);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void erosionIteration(final int brushSize, final int brushSizeSquared, final int erodeFaces, final Clipboard current, final Clipboard target) {
        int[] frequency = null;
        for (int x = -brushSize, relx = 0; x <= brushSize; ++x, ++relx) {
            final int x2 = x * x;
            for (int z = -brushSize, relz = 0; z <= brushSize; ++z, ++relz) {
                final int x2y2 = x2 + z * z;
                for (int y = -brushSize, rely = 0; y <= brushSize; ++y, ++rely) {
                    final int cube = x2y2 + y * y;
                    target.setBlock(relx, rely, relz, current.getBlock(relx, rely, relz));
                    if (cube < brushSizeSquared) {
                        final BaseBlock state = current.getFullBlock(relx, rely, relz);
                        if (state.getMaterial().isMovementBlocker()) {
                            BaseBlock highestState = state;
                            if (frequency == null) {
                                frequency = new int[BlockTypes.size()];
                            }
                            else {
                                Arrays.fill(frequency, 0);
                            }
                            int highest = 1;
                            int total = 0;
                            for (final BlockVector3 offs : ErodeBrush.FACES_TO_CHECK) {
                                final BaseBlock next = current.getFullBlock(relx + offs.getBlockX(), rely + offs.getBlockY(), relz + offs.getBlockZ());
                                if (!next.getMaterial().isMovementBlocker()) {
                                    ++total;
                                    final int count = ++frequency[next.getInternalBlockTypeId()];
                                    if (count > highest) {
                                        highest = count;
                                        highestState = next;
                                    }
                                }
                            }
                            if (total >= erodeFaces) {
                                target.setBlock(relx, rely, relz, highestState);
                            }
                        }
                    }
                }
            }
        }
    }
    
    static {
        FACES_TO_CHECK = Direction.valuesOf(Direction.Flag.CARDINAL).stream().map((Function<? super Object, ?>)Direction::toBlockVector).toArray(BlockVector3[]::new);
    }
}

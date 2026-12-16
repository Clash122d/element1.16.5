// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Arrays;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.function.mask.CachedMask;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class BlendBall implements Brush
{
    private static final BlockState AIR;
    private final int minFreqDiff;
    private final boolean onlyAir;
    @Nullable
    private final CachedMask mask;
    
    public BlendBall() {
        this(1, false, null);
    }
    
    public BlendBall(final int minFreqDiff, final boolean onlyAir, @Nullable final CachedMask mask) {
        this.minFreqDiff = minFreqDiff;
        this.onlyAir = onlyAir;
        this.mask = mask;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final int outsetSize = (int)(size + 1.0);
        final double brushSizeSquared = size * size;
        final int tx = position.getBlockX();
        final int ty = position.getBlockY();
        final int tz = position.getBlockZ();
        final int[] frequency = new int[BlockTypes.size()];
        final int maxY = editSession.getMaxY();
        final int minY = editSession.getMinY();
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        for (int x = -outsetSize; x <= outsetSize; ++x) {
            final int x2 = x + tx;
            final int xx = x * x;
            for (int y = -outsetSize; y <= outsetSize; ++y) {
                final int y2 = y + ty;
                if (y2 + 1 >= minY) {
                    if (y2 - 1 <= maxY) {
                        final int yy = y * y;
                        final int xxyy = xx + yy;
                        if (xxyy < brushSizeSquared) {
                            for (int z = -outsetSize; z <= outsetSize; ++z) {
                                final int z2 = z + tz;
                                if (xxyy + z * z < brushSizeSquared) {
                                    if (!this.maskFails(editSession, mutable.setComponents(x2, y2, z2))) {
                                        int highest = 1;
                                        int currentBlockFrequency = 1;
                                        BlockState highestState;
                                        final BlockState currentState = highestState = editSession.getBlock(x2, y2, z2);
                                        final int currentStateID = currentState.getInternalBlockTypeId();
                                        Arrays.fill(frequency, 0);
                                        int air = 0;
                                        int total = 26;
                                        boolean tie = false;
                                        for (int ox = -1; ox <= 1; ++ox) {
                                            for (int oz = -1; oz <= 1; ++oz) {
                                                for (int oy = -1; oy <= 1; ++oy) {
                                                    if (ox != 0 || oy != 0 || oz != 0) {
                                                        if (oy + y2 < minY || oy + y2 > maxY) {
                                                            --total;
                                                        }
                                                        else {
                                                            final boolean masked = this.maskFails(editSession, mutable.setComponents(x2 + ox, y2 + oy, z2 + oz));
                                                            final BlockState state = masked ? BlendBall.AIR : editSession.getBlock(x2 + ox, y2 + oy, z2 + oz);
                                                            if (state.getBlockType().getMaterial().isAir()) {
                                                                ++air;
                                                            }
                                                            final int internalID = state.getInternalBlockTypeId();
                                                            int count = frequency[internalID];
                                                            if (internalID == currentStateID) {
                                                                ++currentBlockFrequency;
                                                            }
                                                            if (++count - highest >= this.minFreqDiff) {
                                                                highest = count;
                                                                highestState = state;
                                                                tie = false;
                                                            }
                                                            else if (count == highest) {
                                                                tie = true;
                                                            }
                                                            frequency[internalID] = count;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (this.onlyAir) {
                                            if (air * 2 - total >= this.minFreqDiff) {
                                                if (!currentState.isAir()) {
                                                    editSession.setBlock(x2, y2, z2, BlendBall.AIR);
                                                }
                                            }
                                            else if (currentState.isAir() && total - 2 * air >= this.minFreqDiff) {
                                                editSession.setBlock(x2, y2, z2, highestState);
                                            }
                                        }
                                        else if (highest - currentBlockFrequency >= this.minFreqDiff && !tie && currentState != highestState) {
                                            editSession.setBlock(x2, y2, z2, highestState);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean maskFails(final EditSession editSession, final MutableBlockVector3 mutable) {
        return this.mask != null && !this.mask.test(editSession, mutable);
    }
    
    static {
        AIR = BlockTypes.AIR.getDefaultState();
    }
}

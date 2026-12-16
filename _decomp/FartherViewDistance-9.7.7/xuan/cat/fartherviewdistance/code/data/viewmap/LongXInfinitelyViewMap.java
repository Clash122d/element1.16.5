// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data.viewmap;

import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;

public final class LongXInfinitelyViewMap extends ViewMap
{
    private final long[] viewData;
    private final int rowStack;
    private final int rowStackOffset;
    private final int maxRadius;
    private final int maxDiameter;
    
    public LongXInfinitelyViewMap(final ViewShape viewShape, final int row) {
        super(viewShape);
        this.rowStack = row;
        this.rowStackOffset = this.rowStack / 2;
        this.maxRadius = this.rowStackOffset * 64 - 1;
        this.maxDiameter = this.rowStack * 64 - 1;
        this.viewData = new long[this.maxDiameter << this.rowStackOffset];
    }
    
    @Override
    public List<Long> movePosition(final Location location) {
        return this.movePosition(this.blockToChunk(location.getX()), this.blockToChunk(location.getZ()));
    }
    
    @Override
    public List<Long> movePosition(final int moveX, final int moveZ) {
        if (moveX != this.centerX || moveZ != this.centerZ) {
            final int viewDistance = Math.min(this.maxRadius, this.extendDistance + 1);
            final List<Long> removeKeys = new ArrayList<Long>();
            final int hitDistance = Math.max(this.serverDistance, viewDistance + 1);
            for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
                for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                    final int chunkX = this.centerX - pointerX + this.maxRadius;
                    final int chunkZ = this.centerZ - pointerZ + this.maxRadius;
                    if (this.isSendSafe(pointerX, pointerZ) && !this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, hitDistance) && !this.viewShape.isInside(moveX, moveZ, chunkX, chunkZ, hitDistance) && this.markWaitSafe(pointerX, pointerZ)) {
                        removeKeys.add(ViewMap.getPositionKey(chunkX, chunkZ));
                    }
                }
            }
            final int offsetX = this.centerX - moveX;
            final int offsetZ = this.centerZ - moveZ;
            if (offsetX != 0) {
                final long[] dataX = new long[this.rowStack];
                for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                    for (int rowX = 0; rowX < this.rowStack; ++rowX) {
                        dataX[rowX] = this.viewData[pointerZ << this.rowStackOffset | rowX];
                    }
                    for (int rowX = 0; rowX < this.rowStack; ++rowX) {
                        long newX = 0L;
                        for (int migrate = 0; migrate < this.rowStack; ++migrate) {
                            final int redressX = -(rowX - migrate) * 64 - offsetX;
                            if (redressX >= -64) {
                                if (redressX <= 64) {
                                    if (redressX < 0) {
                                        newX |= dataX[migrate] << -redressX;
                                    }
                                    else if (redressX > 0) {
                                        newX |= dataX[migrate] >>> redressX;
                                    }
                                }
                            }
                        }
                        if (rowX == this.rowStack - 1) {
                            newX &= 0xFFFFFFFFFFFFFFFEL;
                        }
                        this.viewData[pointerZ << this.rowStackOffset | rowX] = newX;
                    }
                }
            }
            if (offsetZ < 0) {
                for (int pointerZ = this.maxDiameter - 1; pointerZ >= 0; --pointerZ) {
                    final int redressZ = pointerZ + offsetZ;
                    if (redressZ >= 0 && redressZ < this.maxDiameter) {
                        for (int rowX2 = 0; rowX2 < this.rowStack; ++rowX2) {
                            this.viewData[pointerZ << this.rowStackOffset | rowX2] = this.viewData[redressZ << this.rowStackOffset | rowX2];
                        }
                    }
                    else {
                        for (int rowX2 = 0; rowX2 < this.rowStack; ++rowX2) {
                            this.viewData[pointerZ << this.rowStackOffset | rowX2] = 0L;
                        }
                    }
                }
            }
            else if (offsetZ > 0) {
                for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                    final int redressZ = pointerZ + offsetZ;
                    if (redressZ >= 0 && redressZ < this.maxDiameter) {
                        for (int rowX2 = 0; rowX2 < this.rowStack; ++rowX2) {
                            this.viewData[pointerZ << this.rowStackOffset | rowX2] = this.viewData[redressZ << this.rowStackOffset | rowX2];
                        }
                    }
                    else {
                        for (int rowX2 = 0; rowX2 < this.rowStack; ++rowX2) {
                            this.viewData[pointerZ << this.rowStackOffset | rowX2] = 0L;
                        }
                    }
                }
            }
            if (moveX != this.centerX || moveZ != this.centerZ) {
                this.completedDistance.addAndGet(-Math.max(Math.abs(this.centerX - moveX), Math.abs(this.centerZ - moveZ)));
            }
            this.centerX = moveX;
            this.centerZ = moveZ;
            return removeKeys;
        }
        return new ArrayList<Long>(0);
    }
    
    @Override
    public Long get() {
        final int viewDistance = Math.min(this.maxRadius, this.extendDistance + 1);
        int edgeStepCount = 0;
        boolean notMiss = true;
        for (int distance = 0; distance <= this.maxRadius && distance <= viewDistance; ++distance) {
            if (distance > this.completedDistance.get()) {
                int readX = distance;
                int readZ = distance;
                int pointerX = this.maxRadius + distance;
                int pointerZ = this.maxRadius + distance;
                for (int stepCount = 0; stepCount < edgeStepCount; ++stepCount) {
                    final int chunkX = this.centerX - readX;
                    final int chunkZ = this.centerZ - readZ;
                    if (!this.viewShape.isInsideEdge(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance) && this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, viewDistance)) {
                        if (this.isWaitSafe(pointerX, pointerZ)) {
                            this.markSendSafe(pointerX, pointerZ);
                            return ViewMap.getPositionKey(chunkX, chunkZ);
                        }
                        notMiss = false;
                    }
                    --pointerZ;
                    --readZ;
                }
                for (int stepCount = 0; stepCount < edgeStepCount; ++stepCount) {
                    final int chunkX = this.centerX - readX;
                    final int chunkZ = this.centerZ - readZ;
                    if (!this.viewShape.isInsideEdge(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance) && this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, viewDistance)) {
                        if (this.isWaitSafe(pointerX, pointerZ)) {
                            this.markSendSafe(pointerX, pointerZ);
                            return ViewMap.getPositionKey(chunkX, chunkZ);
                        }
                        notMiss = false;
                    }
                    --pointerX;
                    --readX;
                }
                for (int stepCount = 0; stepCount < edgeStepCount; ++stepCount) {
                    final int chunkX = this.centerX - readX;
                    final int chunkZ = this.centerZ - readZ;
                    if (!this.viewShape.isInsideEdge(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance) && this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, viewDistance)) {
                        if (this.isWaitSafe(pointerX, pointerZ)) {
                            this.markSendSafe(pointerX, pointerZ);
                            return ViewMap.getPositionKey(chunkX, chunkZ);
                        }
                        notMiss = false;
                    }
                    ++pointerZ;
                    ++readZ;
                }
                for (int stepCount = 0; stepCount < edgeStepCount; ++stepCount) {
                    final int chunkX = this.centerX - readX;
                    final int chunkZ = this.centerZ - readZ;
                    if (!this.viewShape.isInsideEdge(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance) && this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, viewDistance)) {
                        if (this.isWaitSafe(pointerX, pointerZ)) {
                            this.markSendSafe(pointerX, pointerZ);
                            return ViewMap.getPositionKey(chunkX, chunkZ);
                        }
                        notMiss = false;
                    }
                    ++pointerX;
                    ++readX;
                }
                if (notMiss) {
                    this.completedDistance.set(distance);
                }
            }
            edgeStepCount += 2;
        }
        return null;
    }
    
    private int blockToChunk(final double location) {
        return this.blockToChunk((int)location);
    }
    
    private int blockToChunk(final int blockLocation) {
        return blockLocation >> 4;
    }
    
    @Override
    public boolean inPosition(final int positionX, final int positionZ) {
        final int pointerX = this.maxRadius + (this.centerX - positionX);
        final int pointerZ = this.maxRadius + (this.centerZ - positionZ);
        final int viewDistance = Math.min(this.maxRadius, this.extendDistance);
        return pointerX <= this.maxRadius + viewDistance && pointerX >= this.maxRadius - viewDistance && pointerZ <= this.maxRadius + viewDistance && pointerZ >= this.maxRadius - viewDistance;
    }
    
    @Override
    public boolean isWaitPosition(final long positionKey) {
        return this.isWaitPosition(ViewMap.getX(positionKey), ViewMap.getZ(positionKey));
    }
    
    @Override
    public boolean isWaitPosition(final int positionX, final int positionZ) {
        final int pointerX = this.maxRadius + (this.centerX - positionX);
        final int pointerZ = this.maxRadius + (this.centerZ - positionZ);
        return pointerX >= 0 && pointerX < this.maxDiameter && pointerZ >= 0 && pointerZ < this.maxDiameter && this.isWaitSafe(pointerX, pointerZ);
    }
    
    @Override
    public boolean isSendPosition(final long positionKey) {
        return this.isSendPosition(ViewMap.getX(positionKey), ViewMap.getZ(positionKey));
    }
    
    @Override
    public boolean isSendPosition(final int positionX, final int positionZ) {
        final int pointerX = this.maxRadius + (this.centerX - positionX);
        final int pointerZ = this.maxRadius + (this.centerZ - positionZ);
        return pointerX >= 0 && pointerX < this.maxDiameter && pointerZ >= 0 && pointerZ < this.maxDiameter && this.isSendSafe(pointerX, pointerZ);
    }
    
    @Override
    public void markWaitPosition(final long positionKey) {
        this.markWaitPosition(ViewMap.getX(positionKey), ViewMap.getZ(positionKey));
    }
    
    @Override
    public void markWaitPosition(final int positionX, final int positionZ) {
        final int pointerX = this.maxRadius + (this.centerX - positionX);
        final int pointerZ = this.maxRadius + (this.centerZ - positionZ);
        if (pointerX >= 0 && pointerX < this.maxDiameter && pointerZ >= 0 && pointerZ < this.maxDiameter) {
            this.markWaitSafe(pointerX, pointerZ);
        }
    }
    
    @Override
    public void markSendPosition(final long positionKey) {
        this.markSendPosition(ViewMap.getX(positionKey), ViewMap.getZ(positionKey));
    }
    
    @Override
    public void markSendPosition(final int positionX, final int positionZ) {
        final int pointerX = this.maxRadius + (this.centerX - positionX);
        final int pointerZ = this.maxRadius + (this.centerZ - positionZ);
        if (pointerX >= 0 && pointerX < this.maxDiameter && pointerZ >= 0 && pointerZ < this.maxDiameter) {
            this.markSendSafe(pointerX, pointerZ);
        }
    }
    
    private int toViewPointer(final int pointerX, final int pointerZ) {
        return pointerZ << this.rowStackOffset | pointerX >>> 6;
    }
    
    @Override
    public boolean isWaitSafe(final int pointerX, final int pointerZ) {
        return !this.isSendSafe(pointerX, pointerZ);
    }
    
    @Override
    public boolean isSendSafe(final int pointerX, final int pointerZ) {
        return (this.viewData[this.toViewPointer(pointerX, pointerZ)] << (pointerX & 0x3F) & Long.MIN_VALUE) == Long.MIN_VALUE;
    }
    
    @Override
    public boolean markWaitSafe(final int pointerX, final int pointerZ) {
        if (this.isSendSafe(pointerX, pointerZ)) {
            final long[] viewData = this.viewData;
            final int viewPointer = this.toViewPointer(pointerX, pointerZ);
            viewData[viewPointer] ^= Long.MIN_VALUE >>> (pointerX & 0x3F);
            return true;
        }
        return false;
    }
    
    @Override
    public void markSendSafe(final int pointerX, final int pointerZ) {
        final long[] viewData = this.viewData;
        final int viewPointer = this.toViewPointer(pointerX, pointerZ);
        viewData[viewPointer] |= Long.MIN_VALUE >>> (pointerX & 0x3F);
    }
    
    @Override
    public void markOutsideWait(int range) {
        if (range < 0) {
            range = Math.abs(range);
        }
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                if (!this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, range)) {
                    this.markWaitSafe(pointerX, pointerZ);
                }
            }
        }
    }
    
    @Override
    public void markOutsideSend(int range) {
        if (range < 0) {
            range = Math.abs(range);
        }
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                if (!this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, range)) {
                    this.markSendSafe(pointerX, pointerZ);
                }
            }
        }
    }
    
    @Override
    public void markInsideWait(int range) {
        if (range < 0) {
            range = Math.abs(range);
        }
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                if (this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, range)) {
                    this.markWaitSafe(pointerX, pointerZ);
                }
            }
        }
    }
    
    @Override
    public void markInsideSend(int range) {
        if (range < 0) {
            range = Math.abs(range);
        }
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                if (this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, range)) {
                    this.markSendSafe(pointerX, pointerZ);
                }
            }
        }
    }
    
    @Override
    public List<Long> getAll() {
        final List<Long> chunkList = new ArrayList<Long>();
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                chunkList.add(ViewMap.getPositionKey(chunkX, chunkZ));
            }
        }
        return chunkList;
    }
    
    @Override
    public List<Long> getAllNotServer() {
        final List<Long> chunkList = new ArrayList<Long>();
        for (int pointerX = 0; pointerX < this.maxDiameter; ++pointerX) {
            for (int pointerZ = 0; pointerZ < this.maxDiameter; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - this.maxRadius;
                final int chunkZ = this.centerZ + pointerZ - this.maxRadius;
                if (this.isSendSafe(pointerX, pointerZ) && !this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance)) {
                    chunkList.add(ViewMap.getPositionKey(chunkX, chunkZ));
                }
            }
        }
        return chunkList;
    }
    
    @Override
    public void clear() {
        System.arraycopy(new long[this.viewData.length], 0, this.viewData, 0, this.viewData.length);
        this.completedDistance.set(-1);
    }
    
    @Override
    public void debug(final CommandSender sender) {
        final StringBuilder builder = new StringBuilder();
        builder.append("LongXInfinitelyViewMap:\n");
        for (int index = 0; index < this.viewData.length; ++index) {
            if (index != 0 && index % this.rowStack == 0) {
                builder.append('\n');
            }
            final long value = this.viewData[index];
            for (int read = 63; read >= 0; --read) {
                builder.append(((value >> read & 0x1L) == 0x1L) ? '\u25a0' : '\u25a1');
            }
        }
        sender.sendMessage(builder.toString());
    }
}

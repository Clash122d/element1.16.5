// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data.viewmap;

import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;

public final class LongX31ViewMap extends ViewMap
{
    private static final int DISTANCE = 32;
    private static final int CENTER = 31;
    private static final int LENGTH = 63;
    private final long[] chunkMap;
    
    public LongX31ViewMap(final ViewShape viewShape) {
        super(viewShape);
        this.chunkMap = new long[63];
    }
    
    @Override
    public List<Long> movePosition(final Location location) {
        return this.movePosition(blockToChunk(location.getX()), blockToChunk(location.getZ()));
    }
    
    @Override
    public List<Long> movePosition(final int moveX, final int moveZ) {
        if (moveX != this.centerX || moveZ != this.centerZ) {
            final int viewDistance = Math.min(this.extendDistance + 1, 32);
            final List<Long> removeKeys = new ArrayList<Long>();
            final int hitDistance = Math.max(this.serverDistance, viewDistance + 1);
            for (int pointerX = 0; pointerX < 63; ++pointerX) {
                for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                    final int chunkX = this.centerX - pointerX + 31;
                    final int chunkZ = this.centerZ - pointerZ + 31;
                    if (this.isSendSafe(pointerX, pointerZ) && !this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, hitDistance) && !this.viewShape.isInside(moveX, moveZ, chunkX, chunkZ, hitDistance) && this.markWaitSafe(pointerX, pointerZ)) {
                        removeKeys.add(ViewMap.getPositionKey(chunkX, chunkZ));
                    }
                }
            }
            final int offsetX = this.centerX - moveX;
            final int offsetZ = this.centerZ - moveZ;
            if (offsetX != 0) {
                for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                    this.chunkMap[pointerZ] = ((offsetX > 0) ? (this.chunkMap[pointerZ] >> offsetX) : (this.chunkMap[pointerZ] << Math.abs(offsetX)));
                }
            }
            if (offsetZ != 0) {
                final long[] newChunkMap = new long[63];
                for (int pointerFromZ = 0; pointerFromZ < 63; ++pointerFromZ) {
                    final int pointerToZ = pointerFromZ - offsetZ;
                    if (pointerToZ >= 0 && pointerToZ < 63) {
                        newChunkMap[pointerToZ] = this.chunkMap[pointerFromZ];
                    }
                }
                System.arraycopy(newChunkMap, 0, this.chunkMap, 0, this.chunkMap.length);
            }
            if ((offsetX != 0 || offsetZ != 0) && offsetX < 0) {
                for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                    final long[] chunkMap = this.chunkMap;
                    final int n = pointerZ;
                    chunkMap[n] &= Long.MAX_VALUE;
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
        final int viewDistance = Math.min(this.extendDistance + 1, 32);
        int edgeStepCount = 0;
        boolean notMiss = true;
        for (int distance = 0; distance < 32 && distance < viewDistance; ++distance) {
            if (distance > this.completedDistance.get()) {
                int readX = distance;
                int readZ = distance;
                int pointerX = 31 + distance;
                int pointerZ = 31 + distance;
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
    
    @Override
    public boolean isWaitSafe(final int pointerX, final int pointerZ) {
        return !this.isSendSafe(pointerX, pointerZ);
    }
    
    @Override
    public boolean isSendSafe(final int pointerX, final int pointerZ) {
        return (this.chunkMap[pointerZ] >> pointerX & 0x1L) == 0x1L;
    }
    
    @Override
    public boolean markWaitSafe(final int pointerX, final int pointerZ) {
        if (this.isSendSafe(pointerX, pointerZ)) {
            final long[] chunkMap = this.chunkMap;
            chunkMap[pointerZ] ^= 1L << pointerX;
            return true;
        }
        return false;
    }
    
    @Override
    public void markSendSafe(final int pointerX, final int pointerZ) {
        final long[] chunkMap = this.chunkMap;
        chunkMap[pointerZ] |= 1L << pointerX;
    }
    
    @Override
    public boolean inPosition(final int positionX, final int positionZ) {
        final int pointerX = 31 + (this.centerX - positionX);
        final int pointerZ = 31 + (this.centerZ - positionZ);
        return pointerX <= 31 + this.extendDistance && pointerX >= 31 - this.extendDistance && pointerZ <= 31 + this.extendDistance && pointerZ >= 31 - this.extendDistance;
    }
    
    @Override
    public boolean isWaitPosition(final long positionKey) {
        final int x = ViewMap.getX(positionKey);
        final int z = ViewMap.getZ(positionKey);
        return this.isWaitPosition(x, z);
    }
    
    @Override
    public boolean isWaitPosition(final int positionX, final int positionZ) {
        final int pointerX = 31 + (this.centerX - positionX);
        final int pointerZ = 31 + (this.centerZ - positionZ);
        return pointerX >= 0 && pointerX < 63 && pointerZ >= 0 && pointerZ < 63 && this.isWaitSafe(pointerX, pointerZ);
    }
    
    @Override
    public boolean isSendPosition(final long positionKey) {
        final int x = ViewMap.getX(positionKey);
        final int z = ViewMap.getZ(positionKey);
        return this.isSendPosition(x, z);
    }
    
    @Override
    public boolean isSendPosition(final int positionX, final int positionZ) {
        final int pointerX = 31 + (this.centerX - positionX);
        final int pointerZ = 31 + (this.centerZ - positionZ);
        return pointerX >= 0 && pointerX < 63 && pointerZ >= 0 && pointerZ < 63 && this.isSendSafe(pointerX, pointerZ);
    }
    
    @Override
    public void markWaitPosition(final long positionKey) {
        final int x = ViewMap.getX(positionKey);
        final int z = ViewMap.getZ(positionKey);
        this.markWaitPosition(x, z);
    }
    
    @Override
    public void markWaitPosition(final int positionX, final int positionZ) {
        final int pointerX = 31 + (this.centerX - positionX);
        final int pointerZ = 31 + (this.centerZ - positionZ);
        if (pointerX >= 0 && pointerX < 63 && pointerZ >= 0 && pointerZ < 63) {
            this.markWaitSafe(pointerX, pointerZ);
        }
    }
    
    @Override
    public void markSendPosition(final long positionKey) {
        final int x = ViewMap.getX(positionKey);
        final int z = ViewMap.getZ(positionKey);
        this.markSendPosition(x, z);
    }
    
    @Override
    public void markSendPosition(final int positionX, final int positionZ) {
        final int pointerX = 31 + (this.centerX - positionX);
        final int pointerZ = 31 + (this.centerZ - positionZ);
        if (pointerX >= 0 && pointerX < 63 && pointerZ >= 0 && pointerZ < 63) {
            this.markSendSafe(pointerX, pointerZ);
        }
    }
    
    @Override
    public void markOutsideWait(int range) {
        if (range < 0) {
            range = Math.abs(range);
        }
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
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
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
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
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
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
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
                if (this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, range)) {
                    this.markSendSafe(pointerX, pointerZ);
                }
            }
        }
    }
    
    @Override
    public void clear() {
        System.arraycopy(new long[63], 0, this.chunkMap, 0, this.chunkMap.length);
        this.completedDistance.set(-1);
    }
    
    public long[] getChunkMap() {
        return this.chunkMap;
    }
    
    @Override
    public List<Long> getAll() {
        final List<Long> chunkList = new ArrayList<Long>();
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
                chunkList.add(ViewMap.getPositionKey(chunkX, chunkZ));
            }
        }
        return chunkList;
    }
    
    @Override
    public List<Long> getAllNotServer() {
        final List<Long> chunkList = new ArrayList<Long>();
        for (int pointerX = 0; pointerX < 63; ++pointerX) {
            for (int pointerZ = 0; pointerZ < 63; ++pointerZ) {
                final int chunkX = this.centerX + pointerX - 31;
                final int chunkZ = this.centerZ + pointerZ - 31;
                if (this.isSendSafe(pointerX, pointerZ) && !this.viewShape.isInside(this.centerX, this.centerZ, chunkX, chunkZ, this.serverDistance)) {
                    chunkList.add(ViewMap.getPositionKey(chunkX, chunkZ));
                }
            }
        }
        return chunkList;
    }
    
    public static int blockToChunk(final double blockLocation) {
        return blockToChunk((int)blockLocation);
    }
    
    public static int blockToChunk(final int blockLocation) {
        return blockLocation >> 4;
    }
    
    public static String debug(final long value) {
        final StringBuilder builder = new StringBuilder(63);
        for (int i = 63; i >= 0; --i) {
            builder.append(((value >> i & 0x1L) == 0x1L) ? '\u25a0' : '\u25a1');
        }
        return builder.toString();
    }
    
    @Override
    public void debug(final CommandSender sender) {
        final StringBuilder builder = new StringBuilder();
        builder.append("LongX31ViewMap:\n");
        for (int index = 0; index < 63; ++index) {
            if (index != 0) {
                builder.append('\n');
            }
            builder.append(debug(this.getChunkMap()[index]));
        }
        sender.sendMessage(builder.toString());
    }
}

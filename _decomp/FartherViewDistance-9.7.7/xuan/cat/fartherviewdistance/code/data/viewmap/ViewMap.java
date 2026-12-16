// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data.viewmap;

import org.bukkit.command.CommandSender;
import java.util.List;
import org.bukkit.Location;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class ViewMap
{
    public final ViewShape viewShape;
    public int extendDistance;
    public int serverDistance;
    public final AtomicInteger completedDistance;
    protected int centerX;
    protected int centerZ;
    
    protected ViewMap(final ViewShape viewShape) {
        this.extendDistance = 1;
        this.serverDistance = 1;
        this.completedDistance = new AtomicInteger(-1);
        this.centerX = 0;
        this.centerZ = 0;
        this.viewShape = viewShape;
    }
    
    public abstract List<Long> movePosition(final Location p0);
    
    public abstract List<Long> movePosition(final int p0, final int p1);
    
    public abstract Long get();
    
    public int getCenterX() {
        return this.centerX;
    }
    
    public int getCenterZ() {
        return this.centerZ;
    }
    
    public final void setCenter(final Location location) {
        this.setCenter(location.getBlockX() >> 4, location.getBlockZ() >> 4);
    }
    
    public final void setCenter(final int positionX, final int positionZ) {
        this.setCenterX(positionX);
        this.setCenterZ(positionZ);
    }
    
    public void setCenterX(final int centerX) {
        this.centerX = centerX;
    }
    
    public void setCenterZ(final int centerZ) {
        this.centerZ = centerZ;
    }
    
    public static int getX(final long positionKey) {
        return (int)positionKey;
    }
    
    public static int getZ(final long positionKey) {
        return (int)(positionKey >> 32);
    }
    
    public static long getPositionKey(final int x, final int z) {
        return ((long)z << 32 & 0xFFFFFFFF00000000L) | ((long)x & 0xFFFFFFFFL);
    }
    
    public abstract boolean inPosition(final int p0, final int p1);
    
    public abstract boolean isWaitPosition(final long p0);
    
    public abstract boolean isWaitPosition(final int p0, final int p1);
    
    public abstract boolean isSendPosition(final long p0);
    
    public abstract boolean isSendPosition(final int p0, final int p1);
    
    public abstract void markWaitPosition(final long p0);
    
    public abstract void markWaitPosition(final int p0, final int p1);
    
    public abstract void markSendPosition(final long p0);
    
    public abstract void markSendPosition(final int p0, final int p1);
    
    public abstract void markOutsideWait(final int p0);
    
    public abstract void markOutsideSend(final int p0);
    
    public abstract void markInsideWait(final int p0);
    
    public abstract void markInsideSend(final int p0);
    
    public abstract List<Long> getAll();
    
    public abstract List<Long> getAllNotServer();
    
    public abstract boolean isWaitSafe(final int p0, final int p1);
    
    public abstract boolean isSendSafe(final int p0, final int p1);
    
    public abstract boolean markWaitSafe(final int p0, final int p1);
    
    public abstract void markSendSafe(final int p0, final int p1);
    
    public abstract void clear();
    
    public abstract void debug(final CommandSender p0);
}

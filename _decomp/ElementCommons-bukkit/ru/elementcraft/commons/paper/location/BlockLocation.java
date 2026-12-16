// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.location;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import kotlin.Metadata;
import org.bukkit.Location;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/paper/location/BlockLocation;", "Lorg/bukkit/Location;", "world", "Lorg/bukkit/World;", "x", "", "y", "z", "<init>", "(Lorg/bukkit/World;III)V", "equals", "", "other", "", "hashCode", "paper" })
public final class BlockLocation extends Location
{
    public BlockLocation(@Nullable final World world, final int x, final int y, final int z) {
        super(world, (double)x, (double)y, (double)z);
    }
    
    public boolean equals(@Nullable final Object other) {
        if (!(other instanceof Location)) {
            return super.equals(other);
        }
        return Intrinsics.areEqual(this.getWorld(), ((Location)other).getWorld()) && this.getX() == ((Location)other).getX() && this.getY() == ((Location)other).getY() && this.getZ() == ((Location)other).getZ();
    }
    
    public int hashCode() {
        int hash = 3;
        hash = 19 * hash + ((this.getWorld() != null) ? this.getWorld().hashCode() : 0);
        hash = 19 * hash + (int)(Double.doubleToLongBits(this.getX()) ^ Double.doubleToLongBits(this.getX()) >>> 32);
        hash = 19 * hash + (int)(Double.doubleToLongBits(this.getY()) ^ Double.doubleToLongBits(this.getY()) >>> 32);
        hash = 19 * hash + (int)(Double.doubleToLongBits(this.getZ()) ^ Double.doubleToLongBits(this.getZ()) >>> 32);
        hash = 19 * hash + Float.floatToIntBits(this.getPitch());
        hash = 19 * hash + Float.floatToIntBits(this.getYaw());
        return hash;
    }
}

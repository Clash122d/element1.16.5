// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.location;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.Nullable;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import org.bukkit.Location;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0007
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	B;\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\rJ!\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J \u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J(\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0001H\u0016¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/commons/paper/location/UnmodifiableLocation;", "Lorg/bukkit/Location;", "world", "Lorg/bukkit/World;", "x", "", "y", "z", "<init>", "(Lorg/bukkit/World;DDD)V", "yaw", "", "pitch", "(Lorg/bukkit/World;DDDFF)V", "set", "setDirection", "vector", "Lorg/bukkit/util/Vector;", "setPitch", "", "setWorld", "setX", "setY", "setYaw", "setZ", "add", "vec", "base", "clone", "Companion", "paper" })
public final class UnmodifiableLocation extends Location
{
    @NotNull
    public static final Companion Companion;
    
    public UnmodifiableLocation(@Nullable final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    public UnmodifiableLocation(@Nullable final World world, final double x, final double y, final double z, final float yaw, final float pitch) {
        super(world, x, y, z, yaw, pitch);
    }
    
    @NotNull
    public Location set(final double x, final double y, final double z) {
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location setDirection(@NotNull final Vector vector) {
        Intrinsics.checkNotNullParameter(vector, "vector");
        throw new UnsupportedOperationException();
    }
    
    public void setPitch(final float pitch) {
        throw new UnsupportedOperationException();
    }
    
    public void setWorld(@Nullable final World world) {
        throw new UnsupportedOperationException();
    }
    
    public void setX(final double x) {
        throw new UnsupportedOperationException();
    }
    
    public void setY(final double y) {
        throw new UnsupportedOperationException();
    }
    
    public void setYaw(final float yaw) {
        throw new UnsupportedOperationException();
    }
    
    public void setZ(final double z) {
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location add(@NotNull final Vector vec) {
        Intrinsics.checkNotNullParameter(vec, "vec");
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location add(@NotNull final Location vec) {
        Intrinsics.checkNotNullParameter(vec, "vec");
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location add(final double x, final double y, final double z) {
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location add(@NotNull final Location base, final double x, final double y, final double z) {
        Intrinsics.checkNotNullParameter(base, "base");
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    public Location clone() {
        return new Location(this.getWorld(), this.getX(), this.getY(), this.getZ(), this.getYaw(), this.getPitch());
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/commons/paper/location/UnmodifiableLocation$Companion;", "", "<init>", "()V", "of", "Lru/elementcraft/commons/paper/location/UnmodifiableLocation;", "location", "Lorg/bukkit/Location;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final UnmodifiableLocation of(@NotNull final Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new UnmodifiableLocation(location.getWorld(), location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
        }
    }
}

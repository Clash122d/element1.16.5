// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.area;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.function.Function;
import org.bukkit.block.Block;
import java.util.stream.Stream;
import ru.elementcraft.commons.paper.location.Coordinate;
import org.bukkit.Chunk;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.Location;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.bukkit.World;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u000b\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u000b\u0010\u001bJ&\u0010 \u001a\u00020!2\u0006\u0010	\u001a\u00020
                                                   2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\u0011\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u000eH\u0086\u0002J\u0011\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#H\u0086\u0002J\u0011\u0010 \u001a\u00020!2\u0006\u0010$\u001a\u00020\u0000H\u0086\u0002J(\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003H\u0002J\u0006\u0010	\u001a\u00020
                                                   J\u0006\u0010\u0005\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0003J\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0007\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\u0003J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020#0+J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0+J\u0006\u00100\u001a\u000201J\b\u00102\u001a\u000203H\u0016R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u00064""" }, d2 = { "Lru/elementcraft/commons/paper/area/Area;", "", "minX", "", "maxX", "minY", "maxY", "minZ", "maxZ", "world", "Lorg/bukkit/World;", "<init>", "(IIIIIILorg/bukkit/World;)V", "from", "Lorg/bukkit/Location;", "to", "(Lorg/bukkit/Location;Lorg/bukkit/Location;Lorg/bukkit/World;)V", "location", "x", "y", "z", "(Lorg/bukkit/Location;III)V", "region", "Lcom/sk89q/worldedit/regions/Region;", "(Lcom/sk89q/worldedit/regions/Region;)V", "chunk", "Lorg/bukkit/Chunk;", "(Lorg/bukkit/Chunk;)V", "xRange", "Lkotlin/ranges/IntRange;", "yRange", "zRange", "contains", "", "coordinate", "Lru/elementcraft/commons/paper/location/Coordinate;", "area", "intersectsDimension", "aMin", "aMax", "bMin", "bMax", "blocksInside", "Ljava/util/stream/Stream;", "Lorg/bukkit/block/Block;", "coordinatesInside", "playersInside", "Lorg/bukkit/entity/Player;", "size", "", "toString", "", "paper" })
public final class Area
{
    @NotNull
    private final World world;
    @NotNull
    private final IntRange xRange;
    @NotNull
    private final IntRange yRange;
    @NotNull
    private final IntRange zRange;
    
    public Area(final int minX, final int maxX, final int minY, final int maxY, final int minZ, final int maxZ, @NotNull final World world) {
        Intrinsics.checkNotNullParameter(world, "world");
        this.world = world;
        this.xRange = new IntRange(minX, maxX);
        this.yRange = new IntRange(minY, maxY);
        this.zRange = new IntRange(minZ, maxZ);
    }
    
    public Area(@NotNull final Location from, @NotNull final Location to, @NotNull final World world) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(world, "world");
        this(from.getBlockX(), to.getBlockX(), from.getBlockY(), to.getBlockY(), from.getBlockZ(), to.getBlockZ(), world);
    }
    
    public Area(@NotNull final Location location, final int x, final int y, final int z) {
        Intrinsics.checkNotNullParameter(location, "location");
        final Location add = location.clone().add(-x, -y, -z);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        final Location add2 = location.clone().add((double)x, (double)y, (double)z);
        Intrinsics.checkNotNullExpressionValue(add2, "add(...)");
        final World world = location.getWorld();
        Intrinsics.checkNotNullExpressionValue(world, "getWorld(...)");
        this(add, add2, world);
    }
    
    public Area(@NotNull final Region region) {
        Intrinsics.checkNotNullParameter(region, "region");
        final com.sk89q.worldedit.world.World world = region.getWorld();
        Intrinsics.checkNotNull(world);
        final Location from = new Location(BukkitAdapter.adapt(world), (double)region.getMinimumPoint().getX(), (double)region.getMinimumPoint().getY(), (double)region.getMinimumPoint().getZ());
        final com.sk89q.worldedit.world.World world2 = region.getWorld();
        Intrinsics.checkNotNull(world2);
        final Location to = new Location(BukkitAdapter.adapt(world2), (double)region.getMaximumPoint().getX(), (double)region.getMaximumPoint().getY(), (double)region.getMaximumPoint().getZ());
        final com.sk89q.worldedit.world.World world3 = region.getWorld();
        Intrinsics.checkNotNull(world3);
        final World adapt = BukkitAdapter.adapt(world3);
        Intrinsics.checkNotNullExpressionValue(adapt, "adapt(...)");
        this(from, to, adapt);
    }
    
    public Area(@NotNull final Chunk chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        final Location location = chunk.getBlock(0, 0, 0).getLocation();
        Intrinsics.checkNotNullExpressionValue(location, "getLocation(...)");
        final Location location2 = chunk.getBlock(15, 255, 15).getLocation();
        Intrinsics.checkNotNullExpressionValue(location2, "getLocation(...)");
        final World world = chunk.getWorld();
        Intrinsics.checkNotNullExpressionValue(world, "getWorld(...)");
        this(location, location2, world);
    }
    
    public final boolean contains(@NotNull final World world, final int x, final int y, final int z) {
        Intrinsics.checkNotNullParameter(world, "world");
        return Intrinsics.areEqual(world, this.world()) && (this.xRange.contains(x) && this.yRange.contains(y) && this.zRange.contains(z));
    }
    
    public final boolean contains(@NotNull final Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        final World world = location.getWorld();
        Intrinsics.checkNotNullExpressionValue(world, "getWorld(...)");
        return this.contains(world, location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    public final boolean contains(@NotNull final Coordinate coordinate) {
        Intrinsics.checkNotNullParameter(coordinate, "coordinate");
        return this.contains(coordinate.getWorld(), coordinate.getX(), coordinate.getY(), coordinate.getZ());
    }
    
    public final boolean contains(@NotNull final Area area) {
        Intrinsics.checkNotNullParameter(area, "area");
        final int containerMinX = this.minX();
        final int containerMaxX = this.maxX();
        final int containerMinY = this.minY();
        final int containerMaxY = this.maxY();
        final int containerMinZ = this.minZ();
        final int containerMaxZ = this.maxZ();
        final int checkMinX = area.minX();
        final int checkMaxX = area.maxX();
        final int checkMinY = area.minY();
        final int checkMaxY = area.maxY();
        final int checkMinZ = area.minZ();
        final int checkMaxZ = area.maxZ();
        return this.intersectsDimension(containerMinX, containerMaxX, checkMinX, checkMaxX) && this.intersectsDimension(containerMinY, containerMaxY, checkMinY, checkMaxY) && this.intersectsDimension(containerMinZ, containerMaxZ, checkMinZ, checkMaxZ);
    }
    
    private final boolean intersectsDimension(final int aMin, final int aMax, final int bMin, final int bMax) {
        return aMin <= bMax && aMax >= bMin;
    }
    
    @NotNull
    public final World world() {
        return this.world;
    }
    
    public final int minY() {
        return this.yRange.getFirst();
    }
    
    public final int maxY() {
        return this.yRange.getLast();
    }
    
    public final int minX() {
        return this.xRange.getFirst();
    }
    
    public final int maxX() {
        return this.xRange.getLast();
    }
    
    public final int minZ() {
        return this.zRange.getFirst();
    }
    
    public final int maxZ() {
        return this.zRange.getLast();
    }
    
    @NotNull
    public final Stream<Block> blocksInside() {
        final Stream<Object> map = (Stream<Object>)this.coordinatesInside().map((Function<? super Coordinate, ? extends Block>)Area::blocksInside$lambda$1);
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return (Stream<Block>)map;
    }
    
    @NotNull
    public final Stream<Coordinate> coordinatesInside() {
        final Stream<Object> flatMap = (Stream<Object>)IntStream.rangeClosed(this.minX(), this.maxX()).mapToObj((IntFunction<?>)Area::coordinatesInside$lambda$4).flatMap((Function<? super Object, ? extends Stream<?>>)Area::coordinatesInside$lambda$6).flatMap((Function<? super Object, ? extends Stream<? extends Coordinate>>)Area::coordinatesInside$lambda$8);
        Intrinsics.checkNotNullExpressionValue(flatMap, "flatMap(...)");
        return (Stream<Coordinate>)flatMap;
    }
    
    @NotNull
    public final Stream<Player> playersInside() {
        final Stream map = Bukkit.getOnlinePlayers().stream().filter(Area::playersInside$lambda$9).map(Area::playersInside$lambda$10).filter(Area::playersInside$lambda$12).map(Area::playersInside$lambda$14);
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
    
    public final long size() {
        long result = 0L;
        for (int n = this.maxX() - this.minX(), i = 0; i < n; ++i) {
            final int it = i;
            final int n2 = 0;
            for (int n3 = this.maxY() - this.minY(), j = 0; j < n3; ++j) {
                final int it2 = j;
                final int n4 = 0;
                for (int n5 = this.maxZ() - this.minZ(), k = 0; k < n5; ++k) {
                    final int it3 = k;
                    final int n6 = 0;
                    ++result;
                }
            }
        }
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Area{world=" + this.world.getName() + ", xMin=" + this.minX() + ", xMax=" + this.maxX() + ", yMin=" + this.minY() + ", yMax=" + this.maxY() + ", zMin=" + this.minZ() + ", zMax=" + this.maxZ();
    }
    
    private static final Block blocksInside$lambda$0(final Area this$0, final Coordinate it) {
        return this$0.world.getBlockAt(it.getX(), it.getY(), it.getZ());
    }
    
    private static final Block blocksInside$lambda$1(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final Coordinate coordinatesInside$lambda$4$lambda$3$lambda$2(final Area this$0, final int $x, final int $y, final int z) {
        return new Coordinate(this$0.world, $x, $y, z);
    }
    
    private static final Stream coordinatesInside$lambda$4$lambda$3(final Area this$0, final int $x, final int y) {
        return IntStream.rangeClosed(this$0.minZ(), this$0.maxZ()).mapToObj((IntFunction<?>)Area::coordinatesInside$lambda$4$lambda$3$lambda$2);
    }
    
    private static final Stream coordinatesInside$lambda$4(final Area this$0, final int x) {
        return IntStream.rangeClosed(this$0.minY(), this$0.maxY()).mapToObj((IntFunction<?>)Area::coordinatesInside$lambda$4$lambda$3);
    }
    
    private static final Stream coordinatesInside$lambda$5(final Stream it) {
        return it;
    }
    
    private static final Stream coordinatesInside$lambda$6(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final Stream coordinatesInside$lambda$7(final Stream it) {
        return it;
    }
    
    private static final Stream coordinatesInside$lambda$8(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final boolean playersInside$lambda$9(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final Player playersInside$lambda$10(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final boolean playersInside$lambda$11(final Player it) {
        return it != null;
    }
    
    private static final boolean playersInside$lambda$12(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final Player playersInside$lambda$13(final Player it) {
        Intrinsics.checkNotNull(it);
        return it;
    }
    
    private static final Player playersInside$lambda$14(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
}

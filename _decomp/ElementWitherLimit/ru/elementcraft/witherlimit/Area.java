// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.witherlimit;

import lombok.Generated;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import java.util.function.Function;
import java.util.stream.IntStream;
import org.bukkit.block.Block;
import java.util.stream.Stream;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import com.sk89q.worldedit.regions.Region;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.World;
import org.apache.commons.lang.math.IntRange;

public class Area
{
    private final IntRange xRange;
    private final IntRange yRange;
    private final IntRange zRange;
    private final World world;
    
    public Area(@NotNull final Location from, @NotNull final Location to, final World world) {
        this(from.getBlockX(), to.getBlockX(), from.getBlockY(), to.getBlockY(), from.getBlockZ(), to.getBlockZ(), world);
    }
    
    public Area(final int minX, final int maxX, final int minY, final int maxY, final int minZ, final int maxZ, final World world) {
        this.world = world;
        this.xRange = new IntRange(minX, maxX);
        this.yRange = new IntRange(minY, maxY);
        this.zRange = new IntRange(minZ, maxZ);
    }
    
    public static Area rangeOf(final Location location, final int x, final int y, final int z) {
        return new Area(location.clone().add((double)(-x), (double)(-y), (double)(-z)), location.clone().add((double)x, (double)y, (double)z), location.getWorld());
    }
    
    public static Area of(final Region selection) {
        final World world = BukkitAdapter.adapt((com.sk89q.worldedit.world.World)Validate.notNull((Object)selection.getWorld()));
        final BlockVector3 min = selection.getMinimumPoint();
        final BlockVector3 max = selection.getMaximumPoint();
        final Location from = new Location(Bukkit.getWorld(world.getName()), (double)min.getX(), (double)min.getY(), (double)min.getZ());
        final Location to = new Location(Bukkit.getWorld(world.getName()), (double)max.getX(), (double)max.getY(), (double)max.getZ());
        return new Area(from, to, world);
    }
    
    public boolean contains(@NotNull final World world, final int x, final int y, final int z) {
        return world.equals(this.world()) && this.xRange.containsInteger(x) && this.yRange.containsInteger(y) && this.zRange.containsInteger(z);
    }
    
    public boolean contains(@NotNull final Location location) {
        return this.contains(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    @NotNull
    public World world() {
        return this.world;
    }
    
    public int minY() {
        return this.yRange.getMinimumInteger();
    }
    
    public int maxY() {
        return this.yRange.getMaximumInteger();
    }
    
    public int minX() {
        return this.xRange.getMinimumInteger();
    }
    
    public int maxX() {
        return this.xRange.getMaximumInteger();
    }
    
    public int minZ() {
        return this.zRange.getMinimumInteger();
    }
    
    public int maxZ() {
        return this.zRange.getMaximumInteger();
    }
    
    public Stream<Block> blocksInside() {
        return IntStream.range(this.xRange.getMinimumInteger(), this.xRange.getMaximumInteger() + 1).mapToObj(x -> IntStream.range(this.yRange.getMinimumInteger(), this.yRange.getMaximumInteger() + 1).mapToObj(y -> IntStream.range(this.zRange.getMinimumInteger(), this.zRange.getMaximumInteger() + 1).mapToObj(z -> this.world.getBlockAt(x, y, z)))).flatMap((Function<? super Object, ? extends Stream<?>>)Function.identity()).flatMap((Function<? super Object, ? extends Stream<? extends Block>>)Function.identity());
    }
    
    public Stream<Player> playersInside() {
        return Bukkit.getOnlinePlayers().stream().filter(player -> this.contains(player.getLocation())).map((Function<? super Object, ? extends Player>)OfflinePlayer::getPlayer);
    }
    
    @Override
    public String toString() {
        return "Area{xMin=%d, xMax=%d, yMin=%d, yMax=%d, zMin=%d, zMax=%d}".formatted(this.xRange.getMinimumInteger(), this.xRange.getMaximumInteger(), this.yRange.getMinimumInteger(), this.yRange.getMaximumInteger(), this.zRange.getMinimumInteger(), this.zRange.getMaximumInteger());
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Area)) {
            return false;
        }
        final Area other = (Area)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$xRange = this.xRange;
        final Object other$xRange = other.xRange;
        Label_0065: {
            if (this$xRange == null) {
                if (other$xRange == null) {
                    break Label_0065;
                }
            }
            else if (this$xRange.equals(other$xRange)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$yRange = this.yRange;
        final Object other$yRange = other.yRange;
        Label_0102: {
            if (this$yRange == null) {
                if (other$yRange == null) {
                    break Label_0102;
                }
            }
            else if (this$yRange.equals(other$yRange)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$zRange = this.zRange;
        final Object other$zRange = other.zRange;
        Label_0139: {
            if (this$zRange == null) {
                if (other$zRange == null) {
                    break Label_0139;
                }
            }
            else if (this$zRange.equals(other$zRange)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$world = this.world;
        final Object other$world = other.world;
        if (this$world == null) {
            if (other$world == null) {
                return true;
            }
        }
        else if (this$world.equals(other$world)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Area;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $xRange = this.xRange;
        result = result * 59 + (($xRange == null) ? 43 : $xRange.hashCode());
        final Object $yRange = this.yRange;
        result = result * 59 + (($yRange == null) ? 43 : $yRange.hashCode());
        final Object $zRange = this.zRange;
        result = result * 59 + (($zRange == null) ? 43 : $zRange.hashCode());
        final Object $world = this.world;
        result = result * 59 + (($world == null) ? 43 : $world.hashCode());
        return result;
    }
}

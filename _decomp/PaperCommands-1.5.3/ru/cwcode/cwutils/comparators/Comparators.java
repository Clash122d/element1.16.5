// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.comparators;

import ru.cwcode.cwutils.block.BlockUtils;
import org.bukkit.block.Block;
import javax.annotation.Nonnull;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.Comparator;

public abstract class Comparators
{
    public static class LocationByDistanceComparator implements Comparator<Location>
    {
        private final Location origin;
        
        public LocationByDistanceComparator(final Location origin) {
            this.origin = origin;
        }
        
        @Override
        public int compare(final Location o1, final Location o2) {
            return Double.compare(o1.distanceSquared(this.origin), o2.distanceSquared(this.origin));
        }
    }
    
    public static class EntityByDistanceComparator implements Comparator<Entity>
    {
        private final Location origin;
        
        public EntityByDistanceComparator(@Nonnull final Entity origin) {
            this.origin = origin.getLocation();
        }
        
        public EntityByDistanceComparator(@Nonnull final Location origin) {
            this.origin = origin;
        }
        
        @Override
        public int compare(final Entity o1, final Entity o2) {
            return Double.compare(o1.getLocation().distanceSquared(this.origin), o2.getLocation().distanceSquared(this.origin));
        }
    }
    
    public static class BlockByDistanceComparator implements Comparator<Block>
    {
        private final Location origin;
        
        public BlockByDistanceComparator(@Nonnull final Location origin) {
            this.origin = origin;
        }
        
        public BlockByDistanceComparator(@Nonnull final Block origin) {
            this.origin = BlockUtils.getCenter(origin);
        }
        
        @Override
        public int compare(final Block o1, final Block o2) {
            return Double.compare(BlockUtils.getCenter(o1).distanceSquared(this.origin), BlockUtils.getCenter(o2).distanceSquared(this.origin));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.Objects;
import java.util.Comparator;

public final class MapFactories
{
    private MapFactories() {
    }
    
    public static MapFactory unordered() {
        return DefaultFactory.UNORDERED;
    }
    
    public static MapFactory sorted(final Comparator<Object> comparator) {
        return new SortedMapFactory((Comparator)Objects.requireNonNull(comparator, "comparator"));
    }
    
    public static MapFactory sortedNatural() {
        return DefaultFactory.SORTED_NATURAL;
    }
    
    public static MapFactory insertionOrdered() {
        return DefaultFactory.INSERTION_ORDERED;
    }
    
    private enum DefaultFactory implements MapFactory
    {
        UNORDERED {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentHashMap<K, V>();
            }
        }, 
        SORTED_NATURAL {
            @Override
            public <K, V> ConcurrentMap<K, V> create() {
                return new ConcurrentSkipListMap<K, V>();
            }
        }, 
        INSERTION_ORDERED {
            @Override
            public <K, V> Map<K, V> create() {
                return new LinkedHashMap<K, V>();
            }
        };
    }
    
    private static final class SortedMapFactory implements MapFactory
    {
        private final Comparator<Object> comparator;
        
        private SortedMapFactory(final Comparator<Object> comparator) {
            this.comparator = comparator;
        }
        
        @Override
        public <K, V> ConcurrentMap<K, V> create() {
            return new ConcurrentSkipListMap<K, V>(this.comparator);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof SortedMapFactory && this.comparator.equals(((SortedMapFactory)obj).comparator);
        }
        
        @Override
        public int hashCode() {
            return this.comparator.hashCode();
        }
        
        @Override
        public String toString() {
            return "SortedMapFactory{comparator=" + this.comparator + '}';
        }
    }
}

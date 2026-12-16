// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments;

import java.time.Duration;
import java.util.function.Supplier;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import ru.cwcode.cwutils.cache.Cache;
import java.util.Map;
import org.bukkit.event.Event;

public interface ItemExtractor<T extends Event>
{
    Result extract(final T event);
    
    record Result(Map<String, Cache<List<ItemStack>>> items) {
        public static final Result EMPTY;
        
        public static Cache<List<ItemStack>> wrap(final Supplier<List<ItemStack>> supplier) {
            return (Cache<List<ItemStack>>)Cache.of((Supplier)supplier, Duration.ofDays(1L));
        }
        
        private static Result of(final ItemStack item) {
            if (item == null) {
                return Result.EMPTY;
            }
            return new Result(Map.of("undefined", wrap(() -> List.of(item))));
        }
        
        static {
            EMPTY = new Result(Map.of());
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.auction;

import org.by1337.bauction.db.kernel.SellItem;
import java.util.Comparator;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.util.NameKey;

record Sorting(SortingType type, String value, String selectedName, String unselectedName, int priority, NameKey nameKey) implements Comparable<Sorting> {
    @Override
    public int compareTo(@NotNull final Sorting o) {
        return Integer.compare(this.priority, o.priority());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof final Sorting sorting) {
            return this.priority == sorting.priority && this.type == sorting.type && Objects.equals(this.value, sorting.value) && Objects.equals(this.selectedName, sorting.selectedName) && Objects.equals(this.unselectedName, sorting.unselectedName) && Objects.equals(this.nameKey, sorting.nameKey);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.value, this.selectedName, this.unselectedName, this.priority, this.nameKey);
    }
    
    @Override
    public String toString() {
        return "Sorting{type=" + String.valueOf(this.type) + ", value='" + this.value + "', selectedName='" + this.selectedName + "', unselectedName='" + this.unselectedName + "', priority=" + this.priority;
    }
    
    public Comparator<SellItem> getComparator() {
        if (this.type == SortingType.COMPARE_MAX) {
            final String value = this.value;
            return switch (value) {
                case "{price}" -> (item, item1) -> Double.compare(item1.getPrice(), item.getPrice());
                case "{price_for_one}" -> (item, item1) -> Double.compare(item1.getPriceForOne(), item.getPriceForOne());
                case "{sale_time}" -> (item, item1) -> Double.compare(item1.getTimeListedForSale() / 1000.0, item.getTimeListedForSale() / 1000.0);
                default -> throw new IllegalArgumentException("unknown sorting type: " + String.valueOf(this));
            };
        }
        final String value2 = this.value;
        return switch (value2) {
            case "{price}" -> Comparator.comparingDouble(SellItem::getPrice);
            case "{price_for_one}" -> Comparator.comparingDouble(SellItem::getPriceForOne);
            case "{sale_time}" -> Comparator.comparingDouble(item -> item.getTimeListedForSale() / 1000.0);
            default -> throw new IllegalArgumentException("unknown sorting type: " + String.valueOf(this));
        };
    }
    
    public enum SortingType
    {
        COMPARE_MAX, 
        COMPARE_MIN;
        
        public static SortingType getByOrdinal(final int x) {
            for (final SortingType sortingType : values()) {
                if (sortingType.ordinal() == x) {
                    return sortingType;
                }
            }
            return SortingType.COMPARE_MAX;
        }
    }
}

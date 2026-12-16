// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db;

import java.util.Collection;
import java.util.Comparator;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.blib.util.NameKey;
import org.by1337.bauction.db.kernel.SellItem;
import java.util.TreeSet;

public class SortingItems
{
    private TreeSet<SellItem> items;
    private final NameKey sortingName;
    private final Sorting sorting;
    private final Comparator<SellItem> comparator;
    
    public SortingItems(final Sorting sorting) {
        this.sortingName = sorting.nameKey();
        this.sorting = sorting;
        this.comparator = sorting.getComparator();
        this.items = new TreeSet<SellItem>((o1, o2) -> {
            final int res = this.comparator.compare(o1, o2);
            if (res == 0) {
                return o1.getUniqueName().getKey().compareTo(o2.getUniqueName().getKey());
            }
            else {
                return res;
            }
        });
    }
    
    public void addItem(final SellItem sellItem) {
        this.items.add(sellItem);
    }
    
    public void remove(final SellItem sellItem) {
        this.items.remove(sellItem);
    }
    
    public void clear() {
        this.items.clear();
    }
    
    public Collection<SellItem> getItems() {
        return this.items;
    }
    
    public int size() {
        return this.items.size();
    }
    
    public NameKey getSortingName() {
        return this.sortingName;
    }
    
    public Sorting getSorting() {
        return this.sorting;
    }
}

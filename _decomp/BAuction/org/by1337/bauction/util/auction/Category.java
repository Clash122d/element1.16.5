// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.auction;

import org.by1337.bauction.db.kernel.SellItem;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.util.NameKey;
import java.util.Set;

public class Category implements Comparable<Category>
{
    private String selectedName;
    private String unselectedName;
    private String rawName;
    private int priority;
    private Set<String> tags;
    private NameKey nameKey;
    private boolean soft;
    
    public Category(final String selectedName, final String unselectedName, final String rawName, final int priority, final Set<String> tags, final NameKey nameKey) {
        this.soft = false;
        this.selectedName = selectedName;
        this.unselectedName = unselectedName;
        this.rawName = rawName;
        this.priority = priority;
        this.tags = tags;
        this.nameKey = nameKey;
    }
    
    @Override
    public int compareTo(@NotNull final Category o) {
        return Integer.compare(this.priority, o.priority());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof final Category category) {
            return this.priority == category.priority && Objects.equals(this.selectedName, category.selectedName) && Objects.equals(this.unselectedName, category.unselectedName) && Objects.equals(this.tags, category.tags) && Objects.equals(this.nameKey, category.nameKey);
        }
        return false;
    }
    
    public String selectedName() {
        return this.selectedName;
    }
    
    public String unselectedName() {
        return this.unselectedName;
    }
    
    public int priority() {
        return this.priority;
    }
    
    public Set<String> tags() {
        return this.tags;
    }
    
    public NameKey nameKey() {
        return this.nameKey;
    }
    
    public void setTags(final Set<String> tags) {
        this.tags = tags;
    }
    
    public boolean matches(final SellItem sellItem) {
        return TagUtil.matchesCategory(this, sellItem);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.selectedName, this.unselectedName, this.priority, this.tags, this.nameKey);
    }
    
    public boolean isSoft() {
        return this.soft;
    }
    
    public void setSoft(final boolean soft) {
        this.soft = soft;
    }
    
    public String rawName() {
        return this.rawName;
    }
    
    @Override
    public String toString() {
        return "Category{selectedName='" + this.selectedName + "', unselectedName='" + this.unselectedName + "', rawName='" + this.rawName + "', priority=" + this.priority + ", tags=" + String.valueOf(this.tags);
    }
}

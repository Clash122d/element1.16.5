// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Difference
{
    private Map<ItemType, Integer> diffs;
    
    public Difference() {
        this.diffs = new LinkedHashMap<ItemType, Integer>();
    }
    
    public Map<ItemType, Integer> getDifference() {
        return Collections.unmodifiableMap((Map<? extends ItemType, ? extends Integer>)this.diffs);
    }
    
    public boolean isEmpty() {
        return this.diffs == null || this.diffs.isEmpty() || this.diffs.values().stream().allMatch(Objects::isNull);
    }
    
    public void merge(final Difference other) {
        for (final Map.Entry<ItemType, Integer> entry : other.diffs.entrySet()) {
            this.accumulate(entry.getKey(), entry.getValue());
        }
    }
    
    public void accumulate(final ItemStack stack) {
        if (stack == null) {
            return;
        }
        this.accumulate(ItemType.of(stack), stack.getAmount());
    }
    
    public void accumulate(final ItemType itemType, final int amount) {
        if (itemType == null || amount == 0) {
            return;
        }
        this.diffs.merge(itemType, amount, (x, y) -> {
            final int sum = x + y;
            return (sum == 0) ? null : Integer.valueOf(sum);
        });
    }
    
    public static Difference calculate(final List<ItemStack> before, final List<ItemStack> after) {
        if (before.size() != after.size()) {
            throw new IllegalArgumentException("'before' and 'after' lists must have the same sizes");
        }
        final Difference res = new Difference();
        final Iterator<ItemStack> one = before.iterator();
        final Iterator<ItemStack> two = after.iterator();
        while (one.hasNext()) {
            assert two.hasNext();
            final ItemStack oldStack = one.next();
            final ItemStack newStack = two.next();
            if (Objects.equals(oldStack, newStack)) {
                continue;
            }
            res.accumulate(ItemType.of(newStack), newStack.getAmount());
            res.accumulate(ItemType.of(oldStack), -oldStack.getAmount());
        }
        return res;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Collection;
import java.util.Map;
import com.sk89q.worldedit.extension.platform.Actor;
import com.google.common.collect.Sets;
import java.util.Objects;
import java.util.Set;

public class SetFlag<T> extends Flag<Set<T>>
{
    private Flag<T> subFlag;
    
    public SetFlag(final String name, final RegionGroup defaultGroup, final Flag<T> subFlag) {
        super(name, defaultGroup);
        Objects.requireNonNull(subFlag, "SubFlag cannot be null.");
        this.subFlag = subFlag;
    }
    
    public SetFlag(final String name, final Flag<T> subFlag) {
        super(name);
        Objects.requireNonNull(subFlag, "SubFlag cannot be null.");
        this.subFlag = subFlag;
    }
    
    public Flag<T> getType() {
        return this.subFlag;
    }
    
    @Override
    public Set<T> parseInput(final FlagContext context) throws InvalidFlagFormat {
        final String input = context.getUserInput();
        if (input.isEmpty()) {
            return Sets.newHashSet();
        }
        final Set<T> items = Sets.newHashSet();
        for (final String str : input.split(",")) {
            final FlagContext copy = context.copyWith(null, str, null);
            items.add(this.subFlag.parseInput(copy));
        }
        return items;
    }
    
    @Override
    public Set<T> unmarshal(final Object o) {
        if (o instanceof Collection) {
            final Collection<?> collection = (Collection<?>)o;
            final Set<T> items = new HashSet<T>();
            for (final Object sub : collection) {
                final T item = this.subFlag.unmarshal(sub);
                if (item != null) {
                    items.add(item);
                }
            }
            return items;
        }
        return null;
    }
    
    @Override
    public Object marshal(final Set<T> o) {
        final List<Object> list = new ArrayList<Object>();
        for (final T item : o) {
            list.add(this.subFlag.marshal(item));
        }
        return list;
    }
}

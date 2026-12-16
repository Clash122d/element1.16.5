// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate;

import java.util.Objects;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import com.earth2me.essentials.libs.configurate.serialize.Scalars;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

final class ListConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> implements ConfigValue<N, A>
{
    static final AtomicReferenceFieldUpdater<ListConfigValue, List> VALUES_HANDLE;
    static final Object UNALLOCATED_IDX;
    private final A holder;
    volatile List<A> values;
    
    static boolean likelyNewListKey(final Object key) {
        return (key instanceof Integer && (int)key == 0) || key == ListConfigValue.UNALLOCATED_IDX;
    }
    
    static boolean likelyListKey(final ConfigValue<?, ?> configValue, final Object key) {
        if (!(configValue instanceof ListConfigValue)) {
            return false;
        }
        if (!(key instanceof Integer)) {
            return false;
        }
        final ListConfigValue<?, ?> listConfigValue = (ListConfigValue)configValue;
        final int keyAsInt = (int)key;
        return keyAsInt >= 0 && keyAsInt <= listConfigValue.values.size();
    }
    
    ListConfigValue(final A holder) {
        this.values = new ArrayList<A>();
        this.holder = holder;
    }
    
    ListConfigValue(final A holder, final Object startValue) {
        this.values = new ArrayList<A>();
        this.holder = holder;
        if (startValue != null) {
            final A child = ((AbstractConfigurationNode<N, A>)holder).createNode(0);
            child.attached = true;
            child.raw(startValue);
            this.values.add(child);
        }
    }
    
    @Override
    public Object get() {
        final List<A> values = this.values;
        synchronized (values) {
            final List<Object> ret = new ArrayList<Object>(values.size());
            for (final A obj : values) {
                ret.add(obj.raw());
            }
            return ret;
        }
    }
    
    public List<N> unwrapped() {
        final List<A> orig = this.values;
        synchronized (orig) {
            final List<N> ret = new ArrayList<N>(orig.size());
            for (final A element : orig) {
                ret.add(element.self());
            }
            return Collections.unmodifiableList((List<? extends N>)ret);
        }
    }
    
    @Override
    public void set(Object value) {
        if (!(value instanceof Collection)) {
            value = Collections.singleton(value);
        }
        final Collection<?> valueAsList = (Collection<?>)value;
        final List<A> newValue = new ArrayList<A>(valueAsList.size());
        int count = 0;
        for (final Object o : valueAsList) {
            if (o == null) {
                continue;
            }
            final A child = ((AbstractConfigurationNode<N, A>)this.holder).createNode(count);
            newValue.add(count, child);
            child.attached = true;
            child.raw(o);
            ++count;
        }
        this.detachNodes(ListConfigValue.VALUES_HANDLE.getAndSet(this, newValue));
    }
    
    @Override
    public A putChild(final Object key, final A value) {
        return this.putChildInternal(key, value, false);
    }
    
    @Override
    public A putChildIfAbsent(final Object key, final A value) {
        return this.putChildInternal(key, value, true);
    }
    
    private A putChildInternal(final Object index, final A value, final boolean onlyIfAbsent) {
        if (index == ListConfigValue.UNALLOCATED_IDX) {
            if (value != null) {
                List<A> values;
                do {
                    values = this.values;
                    values.add(value);
                    value.key = values.lastIndexOf(value);
                } while (!ListConfigValue.VALUES_HANDLE.compareAndSet(this, values, values));
            }
            return null;
        }
        return this.putChildInternal((int)index, value, onlyIfAbsent);
    }
    
    private A putChildInternal(final int index, final A value, final boolean onlyIfAbsent) {
        A ret = null;
        List<A> values;
        do {
            values = this.values;
            synchronized (values) {
                if (value == null) {
                    if (index < 0 || index >= values.size()) {
                        continue;
                    }
                    ret = values.remove(index);
                    for (int i = index; i < values.size(); ++i) {
                        values.get(i).key = index;
                    }
                }
                else if (index >= 0 && index < values.size()) {
                    if (onlyIfAbsent) {
                        return values.get(index);
                    }
                    ret = values.set(index, value);
                }
                else {
                    values.add(index, value);
                }
            }
        } while (!ListConfigValue.VALUES_HANDLE.compareAndSet(this, values, values));
        return ret;
    }
    
    @Override
    public A child(final Object key) {
        final Integer value = Scalars.INTEGER.tryDeserialize(key);
        if (value == null || value < 0) {
            return null;
        }
        final List<A> values = this.values;
        synchronized (values) {
            if (value >= values.size()) {
                return null;
            }
            return values.get(value);
        }
    }
    
    @Override
    public Iterable<A> iterateChildren() {
        final List<A> values = this.values;
        synchronized (values) {
            return UnmodifiableCollections.copyOf(values);
        }
    }
    
    @Override
    public ListConfigValue<N, A> copy(final A holder) {
        final ListConfigValue<N, A> copy = new ListConfigValue<N, A>(holder);
        final List<A> values = this.values;
        final List<A> copyValues;
        synchronized (values) {
            copyValues = new ArrayList<A>(values.size());
            for (final A obj : values) {
                copyValues.add(((AbstractConfigurationNode<N, A>)obj).copy(holder));
            }
        }
        copy.values = copyValues;
        return copy;
    }
    
    @Override
    public boolean isEmpty() {
        return this.values.isEmpty();
    }
    
    private void detachNodes(final List<? extends AbstractConfigurationNode<?, ?>> children) {
        synchronized (children) {
            for (final AbstractConfigurationNode<?, ?> node : children) {
                node.attached = false;
                if (Objects.equals(node.parent(), this.holder)) {
                    node.clear();
                }
            }
        }
    }
    
    @Override
    public void clear() {
        final List<A> oldValues = ListConfigValue.VALUES_HANDLE.getAndSet(this, new ArrayList());
        this.detachNodes(oldValues);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListConfigValue)) {
            return false;
        }
        final ListConfigValue<?, ?> that = (ListConfigValue<?, ?>)other;
        return Objects.equals(this.values, that.values);
    }
    
    @Override
    public int hashCode() {
        return this.values.hashCode();
    }
    
    @Override
    public String toString() {
        return "ListConfigValue{values=" + this.values.toString() + '}';
    }
    
    static {
        VALUES_HANDLE = AtomicReferenceFieldUpdater.newUpdater(ListConfigValue.class, List.class, "values");
        UNALLOCATED_IDX = new Object() {
            @Override
            public String toString() {
                return "<list unallocated>";
            }
        };
    }
}

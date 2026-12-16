// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.manager;

import java.util.NoSuchElementException;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.function.Predicate;
import java.util.ListIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import io.netty.channel.ChannelHandler;
import java.util.List;

final class ListeningList implements List<Object>
{
    private final List<Object> original;
    private final ChannelHandler channelHandler;
    
    public ListeningList(final List<Object> original, final ChannelHandler channelHandler) {
        this.original = original;
        this.channelHandler = channelHandler;
        original.forEach(this::processInsert);
    }
    
    @Override
    public int size() {
        synchronized (this) {
            return this.original.size();
        }
    }
    
    @Override
    public boolean isEmpty() {
        synchronized (this) {
            return this.original.isEmpty();
        }
    }
    
    @Override
    public boolean contains(final Object o) {
        synchronized (this) {
            return this.original.contains(o);
        }
    }
    
    @Override
    public Iterator<Object> iterator() {
        return this.original.iterator();
    }
    
    @Override
    public void forEach(final Consumer<? super Object> action) {
        synchronized (this) {
            this.original.forEach(action);
        }
    }
    
    @Override
    public Object[] toArray() {
        synchronized (this) {
            return this.original.toArray();
        }
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        synchronized (this) {
            return this.original.toArray(a);
        }
    }
    
    @Override
    public boolean add(final Object o) {
        synchronized (this) {
            this.processInsert(o);
            return this.original.add(o);
        }
    }
    
    @Override
    public void add(final int index, final Object element) {
        synchronized (this) {
            this.processInsert(element);
            this.original.add(index, element);
        }
    }
    
    @Override
    public boolean addAll(final Collection<?> c) {
        synchronized (this) {
            c.forEach(this::processInsert);
            return this.original.addAll(c);
        }
    }
    
    @Override
    public boolean addAll(final int index, final Collection<?> c) {
        synchronized (this) {
            c.forEach(this::processInsert);
            return this.original.addAll(index, c);
        }
    }
    
    @Override
    public Object set(final int index, final Object element) {
        synchronized (this) {
            this.processInsert(element);
            final Object prev = this.original.set(index, element);
            this.processRemove(prev);
            return prev;
        }
    }
    
    @Override
    public boolean remove(final Object o) {
        synchronized (this) {
            if (this.original.remove(o)) {
                this.processRemove(o);
                return true;
            }
            return false;
        }
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        synchronized (this) {
            return this.original.containsAll(c);
        }
    }
    
    @Override
    public Object remove(final int index) {
        synchronized (this) {
            final Object removed = this.original.remove(index);
            this.processRemove(removed);
            return removed;
        }
    }
    
    @Override
    public int indexOf(final Object o) {
        synchronized (this) {
            return this.original.indexOf(o);
        }
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        synchronized (this) {
            return this.original.lastIndexOf(o);
        }
    }
    
    @Override
    public ListIterator<Object> listIterator() {
        return this.original.listIterator();
    }
    
    @Override
    public ListIterator<Object> listIterator(final int index) {
        return this.original.listIterator(index);
    }
    
    @Override
    public List<Object> subList(final int fromIndex, final int toIndex) {
        synchronized (this) {
            return this.original.subList(fromIndex, toIndex);
        }
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        synchronized (this) {
            c.forEach(element -> {
                if (this.original.contains(element)) {
                    this.processRemove(element);
                }
                return;
            });
            return this.original.removeAll(c);
        }
    }
    
    @Override
    public boolean removeIf(final Predicate<? super Object> filter) {
        synchronized (this) {
            return this.original.removeIf(object -> {
                final boolean shouldRemove = filter.test(object);
                if (shouldRemove) {
                    this.processRemove(object);
                }
                return shouldRemove;
            });
        }
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        synchronized (this) {
            return this.original.retainAll(c);
        }
    }
    
    @Override
    public void replaceAll(final UnaryOperator<Object> operator) {
        synchronized (this) {
            this.original.replaceAll(value -> {
                final Object newValue = operator.apply(value);
                if (newValue != value) {
                    this.processRemove(value);
                    this.processInsert(newValue);
                }
                return newValue;
            });
        }
    }
    
    @Override
    public void sort(final Comparator<? super Object> c) {
        synchronized (this) {
            this.original.sort(c);
        }
    }
    
    @Override
    public void clear() {
        synchronized (this) {
            this.original.forEach(this::processRemove);
            this.original.clear();
        }
    }
    
    @Override
    public Object get(final int index) {
        synchronized (this) {
            return this.original.get(index);
        }
    }
    
    private void processInsert(final Object element) {
        if (element instanceof ChannelFuture) {
            final Channel channel = ((ChannelFuture)element).channel();
            channel.eventLoop().execute(() -> channel.pipeline().addFirst(new ChannelHandler[] { this.channelHandler }));
        }
    }
    
    private void processRemove(final Object element) {
        if (element instanceof ChannelFuture) {
            final Channel channel = ((ChannelFuture)element).channel();
            channel.eventLoop().execute(() -> {
                try {
                    channel.pipeline().remove(this.channelHandler);
                }
                catch (final NoSuchElementException ex) {}
            });
        }
    }
    
    public List<Object> getOriginal() {
        return this.original;
    }
    
    public void unProcessAll() {
        this.original.forEach(this::processRemove);
    }
}

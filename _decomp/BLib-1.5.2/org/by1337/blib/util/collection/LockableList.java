// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.Queue;
import java.util.List;

public class LockableList<E> implements Iterable<E>
{
    private final List<E> source;
    private final Queue<Action> actions;
    private boolean locked;
    
    public LockableList(final List<E> source) {
        this.source = source;
        this.actions = new LinkedBlockingQueue<Action>();
    }
    
    public LockableList() {
        this.source = new ArrayList<E>();
        this.actions = new LinkedBlockingQueue<Action>();
    }
    
    private LockableList(final List<E> source, final Queue<Action> actions) {
        this.source = source;
        this.actions = actions;
    }
    
    public static <E> LockableList<E> createThreadSaveList(final List<E> source) {
        return new LockableList<E>(source, new ConcurrentLinkedQueue<Action>());
    }
    
    public static <E> LockableList<E> createThreadSaveList() {
        return new LockableList<E>(new CopyOnWriteArrayList<E>(), new ConcurrentLinkedQueue<Action>());
    }
    
    public void lock() {
        this.locked = true;
    }
    
    public void unlock() {
        this.locked = false;
        Action action;
        while ((action = this.actions.poll()) != null) {
            switch (action.type.ordinal()) {
                case 0: {
                    this.source.add((E)action.object);
                    continue;
                }
                case 2: {
                    this.source.clear();
                    continue;
                }
                case 1: {
                    this.source.remove(action.object);
                    continue;
                }
            }
        }
    }
    
    public int size() {
        return this.source.size();
    }
    
    public boolean isEmpty() {
        return this.source.isEmpty();
    }
    
    public boolean contains(final Object o) {
        return this.source.contains(o);
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }
    
    @NotNull
    public Object[] toArray() {
        return this.source.toArray();
    }
    
    @NotNull
    public <T> T[] toArray(@NotNull final T[] a) {
        return this.source.toArray(a);
    }
    
    public boolean add(final E e) {
        if (this.locked) {
            return this.actions.offer(new Action(ActionType.ADD, e));
        }
        return this.source.add(e);
    }
    
    public boolean remove(final Object o) {
        if (this.locked) {
            this.actions.offer(new Action(ActionType.REMOVE, o));
            return true;
        }
        return this.source.remove(o);
    }
    
    public void clear() {
        if (this.locked) {
            this.actions.offer(new Action(ActionType.CLEAR, null));
        }
        else {
            this.source.clear();
        }
    }
    
    public E get(final int index) {
        return this.source.get(index);
    }
    
    public int indexOf(final Object o) {
        return this.source.indexOf(o);
    }
    
    public int lastIndexOf(final Object o) {
        return this.source.lastIndexOf(o);
    }
    
    private class Itr implements Iterator<E>
    {
        Iterator<E> sourceIter;
        E last;
        
        Itr() {
            this.sourceIter = LockableList.this.source.iterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.sourceIter.hasNext();
        }
        
        @Override
        public E next() {
            return this.last = this.sourceIter.next();
        }
        
        @Override
        public void remove() {
            if (LockableList.this.locked) {
                LockableList.this.actions.offer(new Action(ActionType.REMOVE, this.last));
            }
            else {
                this.sourceIter.remove();
            }
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super E> action) {
            this.sourceIter.forEachRemaining(action);
        }
    }
    
    private enum ActionType
    {
        ADD, 
        REMOVE, 
        CLEAR;
    }
    
    private static class Action
    {
        final ActionType type;
        final Object object;
        
        public Action(final ActionType type, final Object object) {
            this.type = type;
            this.object = object;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.google.common.collect.Iterables;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.ArrayDeque;
import com.google.common.collect.Lists;
import java.util.Deque;
import java.util.List;

public class OperationQueue implements Operation
{
    private final List<Operation> operations;
    private final Deque<Operation> queue;
    private Operation current;
    
    public OperationQueue() {
        this.operations = Lists.newArrayList();
        this.queue = new ArrayDeque<Operation>();
    }
    
    public OperationQueue(final Collection<Operation> operations) {
        this.operations = Lists.newArrayList();
        this.queue = new ArrayDeque<Operation>();
        Preconditions.checkNotNull((Object)operations);
        for (final Operation operation : operations) {
            this.offer(operation);
        }
        this.operations.addAll(operations);
    }
    
    public OperationQueue(final Operation... operation) {
        this.operations = Lists.newArrayList();
        this.queue = new ArrayDeque<Operation>();
        Preconditions.checkNotNull((Object)operation);
        for (final Operation o : operation) {
            this.offer(o);
        }
    }
    
    public void offer(final Operation operation) {
        Preconditions.checkNotNull((Object)operation);
        this.queue.offer(operation);
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        if (this.current == null && !this.queue.isEmpty()) {
            this.current = this.queue.poll();
        }
        if (this.current != null) {
            this.current = this.current.resume(run);
            if (this.current == null) {
                this.current = this.queue.poll();
            }
        }
        return (this.current != null) ? this : null;
    }
    
    @Override
    public void cancel() {
        for (final Operation operation : this.queue) {
            operation.cancel();
        }
        this.queue.clear();
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return Iterables.concat((Iterable)this.operations.stream().map((Function<? super Object, ?>)Operation::getStatusMessages).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
}

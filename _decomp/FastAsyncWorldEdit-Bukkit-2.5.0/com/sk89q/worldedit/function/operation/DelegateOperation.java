// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.google.common.collect.Iterables;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import com.google.common.base.Preconditions;

public class DelegateOperation implements Operation
{
    private final Operation original;
    private Operation delegate;
    
    public DelegateOperation(final Operation original, final Operation delegate) {
        Preconditions.checkNotNull((Object)original);
        Preconditions.checkNotNull((Object)delegate);
        this.original = original;
        this.delegate = delegate;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        this.delegate = this.delegate.resume(run);
        return (this.delegate != null) ? this : this.original;
    }
    
    @Override
    public void cancel() {
        this.delegate.cancel();
        this.original.cancel();
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return Iterables.concat((Iterable)this.original.getStatusMessages(), (Iterable)this.delegate.getStatusMessages());
    }
}

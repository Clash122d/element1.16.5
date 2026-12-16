// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.google.common.collect.ImmutableList;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.operation.RunContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.EntityFunction;
import com.sk89q.worldedit.entity.Entity;
import java.util.Iterator;
import com.sk89q.worldedit.function.operation.Operation;

public class EntityVisitor implements Operation
{
    private final Iterator<? extends Entity> iterator;
    private final EntityFunction function;
    private int affected;
    
    public EntityVisitor(final Iterator<? extends Entity> iterator, final EntityFunction function) {
        this.affected = 0;
        Preconditions.checkNotNull((Object)iterator);
        Preconditions.checkNotNull((Object)function);
        this.iterator = iterator;
        this.function = function;
    }
    
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        while (this.iterator.hasNext()) {
            if (this.function.apply((Entity)this.iterator.next())) {
                ++this.affected;
            }
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.affected.entity", TextComponent.of(this.getAffected())));
    }
}

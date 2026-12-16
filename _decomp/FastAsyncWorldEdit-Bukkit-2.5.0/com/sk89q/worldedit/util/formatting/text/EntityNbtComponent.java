// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;

public interface EntityNbtComponent extends NbtComponent<EntityNbtComponent, Builder>, ScopedComponent<EntityNbtComponent>
{
    default Builder builder() {
        return new EntityNbtComponentImpl.BuilderImpl();
    }
    
    default EntityNbtComponent of(final String nbtPath, final String selector) {
        return ((ComponentBuilder<EntityNbtComponent, B>)((NbtComponentBuilder<C, Builder>)builder()).nbtPath(nbtPath).selector(selector)).build();
    }
    
    default EntityNbtComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String selector();
    
    EntityNbtComponent selector(final String selector);
    
    public interface Builder extends NbtComponentBuilder<EntityNbtComponent, Builder>
    {
        Builder selector(final String selector);
    }
}

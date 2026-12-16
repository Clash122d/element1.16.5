// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

public interface EntityNBTComponent extends NBTComponent<EntityNBTComponent, Builder>, ScopedComponent<EntityNBTComponent>
{
    String selector();
    
    @Contract(pure = true)
    EntityNBTComponent selector(final String selector);
    
    public interface Builder extends NBTComponentBuilder<EntityNBTComponent, Builder>
    {
        @Contract("_ -> this")
        Builder selector(final String selector);
    }
}

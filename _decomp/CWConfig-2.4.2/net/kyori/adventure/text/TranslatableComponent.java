// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.List;
import org.jetbrains.annotations.Contract;

public interface TranslatableComponent extends BuildableComponent<TranslatableComponent, Builder>, ScopedComponent<TranslatableComponent>
{
    String key();
    
    @Contract(pure = true)
    TranslatableComponent key(final String key);
    
    List<Component> args();
    
    @Contract(pure = true)
    TranslatableComponent args(final ComponentLike... args);
    
    @Contract(pure = true)
    TranslatableComponent args(final List<? extends ComponentLike> args);
    
    public interface Builder extends ComponentBuilder<TranslatableComponent, Builder>
    {
        @Contract("_ -> this")
        Builder key(final String key);
        
        @Contract("_ -> this")
        Builder args(final ComponentBuilder<?, ?> arg);
        
        @Contract("_ -> this")
        Builder args(final ComponentBuilder<?, ?>... args);
        
        @Contract("_ -> this")
        Builder args(final Component arg);
        
        @Contract("_ -> this")
        Builder args(final ComponentLike... args);
        
        @Contract("_ -> this")
        Builder args(final List<? extends ComponentLike> args);
    }
}

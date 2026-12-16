// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

public interface ScoreComponent extends BuildableComponent<ScoreComponent, Builder>, ScopedComponent<ScoreComponent>
{
    String name();
    
    @Contract(pure = true)
    ScoreComponent name(final String name);
    
    String objective();
    
    @Contract(pure = true)
    ScoreComponent objective(final String objective);
    
    @Deprecated
    String value();
    
    @Deprecated
    @Contract(pure = true)
    ScoreComponent value(final String value);
    
    public interface Builder extends ComponentBuilder<ScoreComponent, Builder>
    {
        @Contract("_ -> this")
        Builder name(final String name);
        
        @Contract("_ -> this")
        Builder objective(final String objective);
        
        @Deprecated
        @Contract("_ -> this")
        Builder value(final String value);
    }
}

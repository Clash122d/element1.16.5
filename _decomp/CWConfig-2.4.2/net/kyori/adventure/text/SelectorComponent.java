// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

public interface SelectorComponent extends BuildableComponent<SelectorComponent, Builder>, ScopedComponent<SelectorComponent>
{
    String pattern();
    
    @Contract(pure = true)
    SelectorComponent pattern(final String pattern);
    
    public interface Builder extends ComponentBuilder<SelectorComponent, Builder>
    {
        @Contract("_ -> this")
        Builder pattern(final String pattern);
    }
}

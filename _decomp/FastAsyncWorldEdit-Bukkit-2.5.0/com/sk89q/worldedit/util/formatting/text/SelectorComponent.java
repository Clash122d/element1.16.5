// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;

public interface SelectorComponent extends BuildableComponent<SelectorComponent, Builder>, ScopedComponent<SelectorComponent>
{
    default Builder builder() {
        return new SelectorComponentImpl.BuilderImpl();
    }
    
    default Builder builder(final String pattern) {
        return builder().pattern(pattern);
    }
    
    default SelectorComponent of(final String pattern) {
        return ((ComponentBuilder<SelectorComponent, B>)builder(pattern)).build();
    }
    
    default SelectorComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default SelectorComponent make(final String pattern, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(pattern);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String pattern();
    
    SelectorComponent pattern(final String pattern);
    
    public interface Builder extends ComponentBuilder<SelectorComponent, Builder>
    {
        Builder pattern(final String pattern);
    }
}

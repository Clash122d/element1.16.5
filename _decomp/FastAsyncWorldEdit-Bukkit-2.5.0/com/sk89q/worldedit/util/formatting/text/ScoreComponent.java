// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;

public interface ScoreComponent extends BuildableComponent<ScoreComponent, Builder>, ScopedComponent<ScoreComponent>
{
    default Builder builder() {
        return new ScoreComponentImpl.BuilderImpl();
    }
    
    default Builder builder(final String name, final String objective) {
        return builder().name(name).objective(objective);
    }
    
    default ScoreComponent of(final String name, final String objective) {
        return of(name, objective, null);
    }
    
    default ScoreComponent of(final String name, final String objective, final String value) {
        return ((ComponentBuilder<ScoreComponent, B>)builder().name(name).objective(objective).value(value)).build();
    }
    
    default ScoreComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default ScoreComponent make(final String name, final String objective, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(name, objective);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String name();
    
    ScoreComponent name(final String name);
    
    String objective();
    
    ScoreComponent objective(final String objective);
    
    String value();
    
    ScoreComponent value(final String value);
    
    public interface Builder extends ComponentBuilder<ScoreComponent, Builder>
    {
        Builder name(final String name);
        
        Builder objective(final String objective);
        
        Builder value(final String value);
    }
}

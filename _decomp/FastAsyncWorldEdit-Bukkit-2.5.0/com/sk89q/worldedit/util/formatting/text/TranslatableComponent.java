// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import java.util.function.Consumer;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;

public interface TranslatableComponent extends BuildableComponent<TranslatableComponent, Builder>, ScopedComponent<TranslatableComponent>
{
    default Builder builder() {
        return new TranslatableComponentImpl.BuilderImpl();
    }
    
    default Builder builder(final String key) {
        return builder().key(key);
    }
    
    default TranslatableComponent of(final String key) {
        return ((ComponentBuilder<TranslatableComponent, B>)builder(key)).build();
    }
    
    default TranslatableComponent of(final String key, final TextColor color) {
        return ((ComponentBuilder<TranslatableComponent, B>)((ComponentBuilder<C, Builder>)builder(key)).color(color)).build();
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final TextDecoration... decorations) {
        return of(key, color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<TranslatableComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(key)).color(color)).decorations(decorations, true)).build();
    }
    
    default TranslatableComponent of(final String key, final Component... args) {
        return of(key, null, args);
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final Component... args) {
        return of(key, color, Collections.emptySet(), args);
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations, final Component... args) {
        return of(key, color, decorations, Arrays.asList(args));
    }
    
    default TranslatableComponent of(final String key, final List<? extends Component> args) {
        return of(key, null, args);
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final List<? extends Component> args) {
        return of(key, color, Collections.emptySet(), args);
    }
    
    default TranslatableComponent of(final String key, final TextColor color, final Set<TextDecoration> decorations, final List<? extends Component> args) {
        return ((ComponentBuilder<TranslatableComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(key)).color(color)).decorations(decorations, true).args(args)).build();
    }
    
    default TranslatableComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default TranslatableComponent make(final String key, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(key);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default TranslatableComponent make(final String key, final List<? extends Component> args, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(key).args(args);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String key();
    
    TranslatableComponent key(final String key);
    
    List<Component> args();
    
    TranslatableComponent args(final Component... args);
    
    TranslatableComponent args(final List<? extends Component> args);
    
    public interface Builder extends ComponentBuilder<TranslatableComponent, Builder>
    {
        Builder key(final String key);
        
        Builder args(final ComponentBuilder<?, ?> arg);
        
        Builder args(final ComponentBuilder<?, ?>... args);
        
        Builder args(final Component arg);
        
        Builder args(final Component... args);
        
        Builder args(final List<? extends Component> args);
    }
}

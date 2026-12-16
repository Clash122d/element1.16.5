// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3;

import java.util.function.Consumer;
import java.util.Set;
import me.lucko.helper.text3.util.ShadyPines;
import me.lucko.helper.text3.format.TextDecoration;
import java.util.Collections;
import me.lucko.helper.text3.format.TextColor;

public interface KeybindComponent extends BuildableComponent<KeybindComponent, Builder>, ScopedComponent<KeybindComponent>
{
    default Builder builder() {
        return new KeybindComponentImpl.BuilderImpl();
    }
    
    default Builder builder(final String keybind) {
        return builder().keybind(keybind);
    }
    
    default KeybindComponent of(final String keybind) {
        return ((ComponentBuilder<KeybindComponent, B>)builder(keybind)).build();
    }
    
    default KeybindComponent of(final String keybind, final TextColor color) {
        return of(keybind, color, Collections.emptySet());
    }
    
    default KeybindComponent of(final String content, final TextColor color, final TextDecoration... decorations) {
        return of(content, color, ShadyPines.enumSet(TextDecoration.class, decorations));
    }
    
    default KeybindComponent of(final String keybind, final TextColor color, final Set<TextDecoration> decorations) {
        return ((ComponentBuilder<KeybindComponent, B>)((ComponentBuilder<C, Builder>)((ComponentBuilder<C, Builder>)builder(keybind)).color(color)).decorations(decorations, true)).build();
    }
    
    default KeybindComponent make(final Consumer<? super Builder> consumer) {
        final Builder builder = builder();
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    default KeybindComponent make(final String keybind, final Consumer<? super Builder> consumer) {
        final Builder builder = builder(keybind);
        return AbstractComponentBuilder.configureAndBuild(builder, consumer);
    }
    
    String keybind();
    
    KeybindComponent keybind(final String keybind);
    
    public interface Builder extends ComponentBuilder<KeybindComponent, Builder>
    {
        Builder keybind(final String keybind);
    }
}

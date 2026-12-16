// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.renderer;

import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.function.BiFunction;
import java.text.MessageFormat;

@Deprecated
public abstract class FriendlyComponentRenderer<C> implements ComponentRenderer<C>
{
    private final TranslatableComponentRenderer<C> renderer;
    
    public FriendlyComponentRenderer() {
        this.renderer = new TranslatableComponentRenderer<C>() {
            @Override
            protected MessageFormat translation(final C context, final String key) {
                return FriendlyComponentRenderer.this.translation(context, key);
            }
        };
    }
    
    public static <C> FriendlyComponentRenderer<C> from(final BiFunction<C, String, MessageFormat> translations) {
        return new FriendlyComponentRenderer<C>() {
            @Override
            protected MessageFormat translation(final C context, final String key) {
                return translations.apply(context, key);
            }
        };
    }
    
    @Override
    public Component render(final Component component, final C context) {
        return this.renderer.render(component, context);
    }
    
    protected abstract MessageFormat translation(final C context, final String key);
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.config;

import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.renderer.ComponentRenderer;

public class ConfigRenderer implements ComponentRenderer<ConfigHolder>
{
    private static final ConfigRenderer INSTANCE;
    
    public static ConfigRenderer getInstance() {
        return ConfigRenderer.INSTANCE;
    }
    
    private ConfigRenderer() {
    }
    
    @Override
    public Component render(Component component, final ConfigHolder context) {
        component = this.replaceSubcomponents(component, context);
        if (component instanceof TranslatableComponent) {
            final TranslatableComponent tc = (TranslatableComponent)component;
            final Config<?> config = context.getConfigs().get(tc.key());
            if (config != null) {
                component = config.apply(tc);
            }
        }
        return component;
    }
    
    private Component replaceSubcomponents(Component component, final ConfigHolder context) {
        if (component instanceof TranslatableComponent) {
            final TranslatableComponent tc = (TranslatableComponent)component;
            final List<Component> originalArgs = tc.args();
            final List<Component> replacementArgs = this.renderList(originalArgs, context);
            if (originalArgs != replacementArgs) {
                component = tc.args(replacementArgs);
            }
        }
        final List<Component> original = component.children();
        final List<Component> replacement = this.renderList(original, context);
        return (original != replacement) ? component.children(replacement) : component;
    }
    
    private List<Component> renderList(final List<Component> input, final ConfigHolder context) {
        if (input.isEmpty()) {
            return input;
        }
        final ImmutableList.Builder<Component> copy = (ImmutableList.Builder<Component>)ImmutableList.builder();
        boolean modified = false;
        for (final Component component : input) {
            final Component replacement = this.render(component, context);
            if (replacement != component) {
                modified = true;
            }
            copy.add((Object)replacement);
        }
        return (List<Component>)(modified ? copy.build() : input);
    }
    
    static {
        INSTANCE = new ConfigRenderer();
    }
}

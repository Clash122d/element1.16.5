// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.renderer;

import com.sk89q.worldedit.util.formatting.text.StorageNbtComponent;
import com.sk89q.worldedit.util.formatting.text.EntityNbtComponent;
import com.sk89q.worldedit.util.formatting.text.BlockNbtComponent;
import com.sk89q.worldedit.util.formatting.text.NbtComponent;
import com.sk89q.worldedit.util.formatting.text.SelectorComponent;
import com.sk89q.worldedit.util.formatting.text.ScoreComponent;
import com.sk89q.worldedit.util.formatting.text.KeybindComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

public abstract class AbstractComponentRenderer<C> implements ComponentRenderer<C>
{
    @Override
    public Component render(final Component component, final C context) {
        if (component instanceof TextComponent) {
            return this.renderText((TextComponent)component, context);
        }
        if (component instanceof TranslatableComponent) {
            return this.renderTranslatable((TranslatableComponent)component, context);
        }
        if (component instanceof KeybindComponent) {
            return this.renderKeybind((KeybindComponent)component, context);
        }
        if (component instanceof ScoreComponent) {
            return this.renderScore((ScoreComponent)component, context);
        }
        if (component instanceof SelectorComponent) {
            return this.renderSelector((SelectorComponent)component, context);
        }
        if (component instanceof NbtComponent) {
            if (component instanceof BlockNbtComponent) {
                return this.renderBlockNbt((BlockNbtComponent)component, context);
            }
            if (component instanceof EntityNbtComponent) {
                return this.renderEntityNbt((EntityNbtComponent)component, context);
            }
            if (component instanceof StorageNbtComponent) {
                return this.renderStorageNbt((StorageNbtComponent)component, context);
            }
        }
        return component;
    }
    
    protected abstract Component renderBlockNbt(final BlockNbtComponent component, final C context);
    
    protected abstract Component renderEntityNbt(final EntityNbtComponent component, final C context);
    
    protected abstract Component renderStorageNbt(final StorageNbtComponent component, final C context);
    
    protected abstract Component renderKeybind(final KeybindComponent component, final C context);
    
    protected abstract Component renderScore(final ScoreComponent component, final C context);
    
    protected abstract Component renderSelector(final SelectorComponent component, final C context);
    
    protected abstract Component renderText(final TextComponent component, final C context);
    
    protected abstract Component renderTranslatable(final TranslatableComponent component, final C context);
}

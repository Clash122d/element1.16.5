// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.renderer;

import me.lucko.helper.text3.StorageNbtComponent;
import me.lucko.helper.text3.EntityNbtComponent;
import me.lucko.helper.text3.BlockNbtComponent;
import me.lucko.helper.text3.NbtComponent;
import me.lucko.helper.text3.SelectorComponent;
import me.lucko.helper.text3.ScoreComponent;
import me.lucko.helper.text3.KeybindComponent;
import me.lucko.helper.text3.TranslatableComponent;
import me.lucko.helper.text3.TextComponent;
import me.lucko.helper.text3.Component;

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

// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.renderer;

import net.kyori.adventure.text.StorageNBTComponent;
import net.kyori.adventure.text.EntityNBTComponent;
import net.kyori.adventure.text.BlockNBTComponent;
import net.kyori.adventure.text.NBTComponent;
import net.kyori.adventure.text.SelectorComponent;
import net.kyori.adventure.text.ScoreComponent;
import net.kyori.adventure.text.KeybindComponent;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;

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
        if (component instanceof NBTComponent) {
            if (component instanceof BlockNBTComponent) {
                return this.renderBlockNbt((BlockNBTComponent)component, context);
            }
            if (component instanceof EntityNBTComponent) {
                return this.renderEntityNbt((EntityNBTComponent)component, context);
            }
            if (component instanceof StorageNBTComponent) {
                return this.renderStorageNbt((StorageNBTComponent)component, context);
            }
        }
        return component;
    }
    
    protected abstract Component renderBlockNbt(final BlockNBTComponent component, final C context);
    
    protected abstract Component renderEntityNbt(final EntityNBTComponent component, final C context);
    
    protected abstract Component renderStorageNbt(final StorageNBTComponent component, final C context);
    
    protected abstract Component renderKeybind(final KeybindComponent component, final C context);
    
    protected abstract Component renderScore(final ScoreComponent component, final C context);
    
    protected abstract Component renderSelector(final SelectorComponent component, final C context);
    
    protected abstract Component renderText(final TextComponent component, final C context);
    
    protected abstract Component renderTranslatable(final TranslatableComponent component, final C context);
}

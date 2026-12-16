// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.renderer;

import me.lucko.spark.lib.adventure.text.StorageNBTComponent;
import me.lucko.spark.lib.adventure.text.EntityNBTComponent;
import me.lucko.spark.lib.adventure.text.BlockNBTComponent;
import me.lucko.spark.lib.adventure.text.NBTComponent;
import me.lucko.spark.lib.adventure.text.SelectorComponent;
import me.lucko.spark.lib.adventure.text.ScoreComponent;
import me.lucko.spark.lib.adventure.text.KeybindComponent;
import me.lucko.spark.lib.adventure.text.TranslatableComponent;
import me.lucko.spark.lib.adventure.text.TextComponent;
import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.text.Component;

public abstract class AbstractComponentRenderer<C> implements ComponentRenderer<C>
{
    @NotNull
    @Override
    public Component render(@NotNull final Component component, @NotNull final C context) {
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
    
    @NotNull
    protected abstract Component renderBlockNbt(@NotNull final BlockNBTComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderEntityNbt(@NotNull final EntityNBTComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderStorageNbt(@NotNull final StorageNBTComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderKeybind(@NotNull final KeybindComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderScore(@NotNull final ScoreComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderSelector(@NotNull final SelectorComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderText(@NotNull final TextComponent component, @NotNull final C context);
    
    @NotNull
    protected abstract Component renderTranslatable(@NotNull final TranslatableComponent component, @NotNull final C context);
}

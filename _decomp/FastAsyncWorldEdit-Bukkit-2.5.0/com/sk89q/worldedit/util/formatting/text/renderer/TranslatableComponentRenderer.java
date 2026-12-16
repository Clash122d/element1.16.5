// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.renderer;

import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.BuildableComponent;
import java.util.List;
import java.text.AttributedCharacterIterator;
import java.text.FieldPosition;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.SelectorComponent;
import com.sk89q.worldedit.util.formatting.text.ScoreComponent;
import com.sk89q.worldedit.util.formatting.text.KeybindComponent;
import com.sk89q.worldedit.util.formatting.text.NbtComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.NbtComponent;
import com.sk89q.worldedit.util.formatting.text.StorageNbtComponent;
import com.sk89q.worldedit.util.formatting.text.EntityNbtComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.BlockNbtComponent;
import java.text.MessageFormat;
import java.util.function.BiFunction;

public abstract class TranslatableComponentRenderer<C> extends AbstractComponentRenderer<C>
{
    public static <C> TranslatableComponentRenderer<C> from(final BiFunction<C, String, MessageFormat> translations) {
        return new TranslatableComponentRenderer<C>() {
            @Override
            protected MessageFormat translation(final C context, final String key) {
                return translations.apply(context, key);
            }
        };
    }
    
    @Override
    protected Component renderBlockNbt(final BlockNbtComponent component, final C context) {
        final BlockNbtComponent.Builder builder = nbt(BlockNbtComponent.builder(), component).pos(component.pos());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderEntityNbt(final EntityNbtComponent component, final C context) {
        final EntityNbtComponent.Builder builder = nbt(EntityNbtComponent.builder(), component).selector(component.selector());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderStorageNbt(final StorageNbtComponent component, final C context) {
        final StorageNbtComponent.Builder builder = nbt(StorageNbtComponent.builder(), component).storage(component.storage());
        return this.deepRender(component, builder, context);
    }
    
    private static <C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> B nbt(final B builder, final C oldComponent) {
        return ((NbtComponentBuilder<C, NbtComponentBuilder<NbtComponent, B>>)builder).nbtPath(oldComponent.nbtPath()).interpret(oldComponent.interpret());
    }
    
    @Override
    protected Component renderKeybind(final KeybindComponent component, final C context) {
        final KeybindComponent.Builder builder = KeybindComponent.builder(component.keybind());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderScore(final ScoreComponent component, final C context) {
        final ScoreComponent.Builder builder = ScoreComponent.builder().name(component.name()).objective(component.objective()).value(component.value());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderSelector(final SelectorComponent component, final C context) {
        final SelectorComponent.Builder builder = SelectorComponent.builder(component.pattern());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderText(final TextComponent component, final C context) {
        final TextComponent.Builder builder = TextComponent.builder(component.content());
        return this.deepRender(component, builder, context);
    }
    
    @Override
    protected Component renderTranslatable(final TranslatableComponent component, final C context) {
        final MessageFormat format = this.translation(context, component.key());
        if (format == null) {
            return component;
        }
        final List<Component> args = component.args();
        final TextComponent.Builder builder = TextComponent.builder();
        this.mergeStyle(component, builder, context);
        if (args.isEmpty()) {
            return ((ComponentBuilder<Component, B>)builder.content(format.format(null, new StringBuffer(), null).toString())).build();
        }
        final Object[] nulls = new Object[args.size()];
        final StringBuffer sb = format.format(nulls, new StringBuffer(), null);
        final AttributedCharacterIterator it = format.formatToCharacterIterator(nulls);
        while (it.getIndex() < it.getEndIndex()) {
            final int end = it.getRunLimit();
            final Integer index = (Integer)it.getAttribute(MessageFormat.Field.ARGUMENT);
            if (index != null) {
                builder.append(this.render(args.get(index), context));
            }
            else {
                builder.append(TextComponent.of(sb.substring(it.getIndex(), end)));
            }
            it.setIndex(end);
        }
        return this.deepRender(component, builder, context);
    }
    
    private <O extends BuildableComponent<O, B>, B extends ComponentBuilder<O, B>> O deepRender(final Component component, final B builder, final C context) {
        this.mergeStyle(component, builder, context);
        component.children().forEach(child -> builder.append(this.render(child, (C)context)));
        return ((ComponentBuilder<O, B>)builder).build();
    }
    
    private <B extends ComponentBuilder<?, ?>> void mergeStyle(final Component component, final B builder, final C context) {
        builder.mergeStyle(component, Style.Merge.colorAndDecorations());
        builder.clickEvent(component.clickEvent());
        final HoverEvent hoverEvent = component.hoverEvent();
        if (hoverEvent != null) {
            builder.hoverEvent(HoverEvent.of(hoverEvent.action(), this.render(hoverEvent.value(), context)));
        }
    }
    
    protected abstract MessageFormat translation(final C context, final String key);
}

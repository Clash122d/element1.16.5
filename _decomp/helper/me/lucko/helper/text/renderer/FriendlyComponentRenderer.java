// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.renderer;

import java.util.List;
import java.text.AttributedCharacterIterator;
import java.text.FieldPosition;
import me.lucko.helper.text.event.HoverEvent;
import java.util.Optional;
import me.lucko.helper.text.BuildableComponent;
import me.lucko.helper.text.SelectorComponent;
import me.lucko.helper.text.ScoreComponent;
import me.lucko.helper.text.TextComponent;
import me.lucko.helper.text.TranslatableComponent;
import me.lucko.helper.text.Component;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.function.BiFunction;

public abstract class FriendlyComponentRenderer<C extends Context> implements ComponentRenderer<C>
{
    public static <C extends Context> FriendlyComponentRenderer<C> from(final BiFunction<Locale, String, MessageFormat> translations) {
        return new FriendlyComponentRenderer<C>() {
            @Override
            protected MessageFormat translation(final Locale locale, final String key) {
                return translations.apply(locale, key);
            }
        };
    }
    
    @Override
    public Component render(final Component component, final C context) {
        if (component instanceof TranslatableComponent) {
            return this.render((TranslatableComponent)component, context);
        }
        if (component instanceof TextComponent) {
            final TextComponent.Builder builder = TextComponent.builder(((TextComponent)component).content());
            return this.deepRender(component, builder, context).build();
        }
        if (component instanceof ScoreComponent) {
            final ScoreComponent sc = (ScoreComponent)component;
            final ScoreComponent.Builder builder2 = ScoreComponent.builder().name(sc.name()).objective(sc.objective()).value(sc.value());
            return this.deepRender(component, builder2, context).build();
        }
        if (component instanceof SelectorComponent) {
            final SelectorComponent.Builder builder3 = SelectorComponent.builder(((SelectorComponent)component).pattern());
            return this.deepRender(component, builder3, context).build();
        }
        return component;
    }
    
    private <B extends BuildableComponent.Builder<?, ?>> B deepRender(final Component component, final B builder, final C context) {
        this.mergeStyle(component, builder, context);
        component.children().forEach(child -> builder.append(this.render(child, context)));
        return builder;
    }
    
    private <B extends BuildableComponent.Builder<?, ?>> void mergeStyle(final Component component, final B builder, final C context) {
        builder.mergeColor(component);
        builder.mergeDecorations(component);
        builder.clickEvent(component.clickEvent());
        Optional.ofNullable(component.hoverEvent()).ifPresent(hoverEvent -> builder.hoverEvent(new HoverEvent(hoverEvent.action(), this.render(hoverEvent.value(), context))));
    }
    
    private Component render(final TranslatableComponent component, final C context) {
        final MessageFormat format = this.translation(context.locale(), component.key());
        if (format == null) {
            return component;
        }
        final List<Component> args = component.args();
        final TextComponent.Builder builder = TextComponent.builder();
        this.mergeStyle(component, builder, context);
        if (args.isEmpty()) {
            return builder.content(format.format(null, new StringBuffer(), null).toString()).build();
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
                builder.append((Component)TextComponent.of(sb.substring(it.getIndex(), end)));
            }
            it.setIndex(end);
        }
        return builder.content("").build();
    }
    
    protected abstract MessageFormat translation(final Locale locale, final String key);
}

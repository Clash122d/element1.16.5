// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.function.UnaryOperator;
import net.kyori.adventure.util.IntFunction2;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.kyori.adventure.text.event.ClickEvent;
import java.util.Map;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.key.Key;
import java.util.Set;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.Style;
import java.util.Collections;
import net.kyori.adventure.util.Buildable;
import java.util.function.Consumer;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.Iterator;
import org.jetbrains.annotations.Contract;
import java.util.Arrays;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface Component extends ComponentBuilderApplicable, ComponentLike, Examinable, HoverEventSource<Component>
{
    default TextComponent empty() {
        return TextComponentImpl.EMPTY;
    }
    
    default TextComponent newline() {
        return TextComponentImpl.NEWLINE;
    }
    
    default TextComponent space() {
        return TextComponentImpl.SPACE;
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent join(final ComponentLike separator, final ComponentLike... components) {
        return join(separator, Arrays.asList(components));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent join(final ComponentLike separator, final Iterable<? extends ComponentLike> components) {
        final Iterator<? extends ComponentLike> it = components.iterator();
        if (!it.hasNext()) {
            return empty();
        }
        final TextComponent.Builder builder = text();
        while (it.hasNext()) {
            builder.append((ComponentLike)it.next());
            if (it.hasNext()) {
                builder.append(separator);
            }
        }
        return ((ComponentBuilder<TextComponent, B>)builder).build();
    }
    
    default Collector<Component, ? extends ComponentBuilder<?, ?>, Component> toComponent() {
        return toComponent(empty());
    }
    
    default Collector<Component, ? extends ComponentBuilder<?, ?>, Component> toComponent(final Component separator) {
        return (Collector<Component, ? extends ComponentBuilder<?, ?>, Component>)Collector.of((Supplier<? extends ComponentBuilder<?, ?>>)Component::text, (builder, add) -> {
            if (separator != empty() && !builder.children().isEmpty()) {
                builder.append(separator);
            }
            builder.append(add);
        }, (a, b) -> {
            final List<Component> aChildren = a.children();
            final TextComponent.Builder ret = text().append(aChildren);
            if (!aChildren.isEmpty()) {
                ret.append(separator);
            }
            ret.append(b.children());
            return ret;
        }, ComponentBuilder::build, new Collector.Characteristics[0]);
    }
    
    @Contract(pure = true)
    default BlockNBTComponent.Builder blockNBT() {
        return new BlockNBTComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default BlockNBTComponent blockNBT(final Consumer<? super BlockNBTComponent.Builder> consumer) {
        return Buildable.configureAndBuild(blockNBT(), consumer);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default BlockNBTComponent blockNBT(final String nbtPath, final BlockNBTComponent.Pos pos) {
        return blockNBT(nbtPath, false, pos);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default BlockNBTComponent blockNBT(final String nbtPath, final boolean interpret, final BlockNBTComponent.Pos pos) {
        return new BlockNBTComponentImpl(Collections.emptyList(), Style.empty(), nbtPath, interpret, pos);
    }
    
    @Contract(pure = true)
    default EntityNBTComponent.Builder entityNBT() {
        return new EntityNBTComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default EntityNBTComponent entityNBT(final Consumer<? super EntityNBTComponent.Builder> consumer) {
        return Buildable.configureAndBuild(entityNBT(), consumer);
    }
    
    @Contract("_, _ -> new")
    default EntityNBTComponent entityNBT(final String nbtPath, final String selector) {
        return ((ComponentBuilder<EntityNBTComponent, B>)((NBTComponentBuilder<C, EntityNBTComponent.Builder>)entityNBT()).nbtPath(nbtPath).selector(selector)).build();
    }
    
    @Contract(pure = true)
    default KeybindComponent.Builder keybind() {
        return new KeybindComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default KeybindComponent keybind(final Consumer<? super KeybindComponent.Builder> consumer) {
        return Buildable.configureAndBuild(keybind(), consumer);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default KeybindComponent keybind(final String keybind) {
        return keybind(keybind, Style.empty());
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default KeybindComponent keybind(final String keybind, final Style style) {
        return new KeybindComponentImpl(Collections.emptyList(), style, keybind);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default KeybindComponent keybind(final String keybind, final TextColor color) {
        return keybind(keybind, Style.style(color));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default KeybindComponent keybind(final String keybind, final TextColor color, final TextDecoration... decorations) {
        return keybind(keybind, Style.style(color, decorations));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default KeybindComponent keybind(final String keybind, final TextColor color, final Set<TextDecoration> decorations) {
        return keybind(keybind, Style.style(color, decorations));
    }
    
    @Contract(pure = true)
    default ScoreComponent.Builder score() {
        return new ScoreComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default ScoreComponent score(final Consumer<? super ScoreComponent.Builder> consumer) {
        return Buildable.configureAndBuild(score(), consumer);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default ScoreComponent score(final String name, final String objective) {
        return score(name, objective, null);
    }
    
    @Deprecated
    @Contract(value = "_, _, _ -> new", pure = true)
    default ScoreComponent score(final String name, final String objective, final String value) {
        return new ScoreComponentImpl(Collections.emptyList(), Style.empty(), name, objective, value);
    }
    
    @Contract(pure = true)
    default SelectorComponent.Builder selector() {
        return new SelectorComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default SelectorComponent selector(final Consumer<? super SelectorComponent.Builder> consumer) {
        return Buildable.configureAndBuild(selector(), consumer);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default SelectorComponent selector(final String pattern) {
        return new SelectorComponentImpl(Collections.emptyList(), Style.empty(), pattern);
    }
    
    @Contract(pure = true)
    default StorageNBTComponent.Builder storageNBT() {
        return new StorageNBTComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default StorageNBTComponent storageNBT(final Consumer<? super StorageNBTComponent.Builder> consumer) {
        return Buildable.configureAndBuild(storageNBT(), consumer);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default StorageNBTComponent storageNBT(final String nbtPath, final Key storage) {
        return storageNBT(nbtPath, false, storage);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default StorageNBTComponent storageNBT(final String nbtPath, final boolean interpret, final Key storage) {
        return new StorageNBTComponentImpl(Collections.emptyList(), Style.empty(), nbtPath, interpret, storage);
    }
    
    @Contract(pure = true)
    default TextComponent.Builder text() {
        return new TextComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default TextComponent text(final Consumer<? super TextComponent.Builder> consumer) {
        return Buildable.configureAndBuild(text(), consumer);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final String content) {
        if (content.isEmpty()) {
            return empty();
        }
        return new TextComponentImpl(Collections.emptyList(), Style.empty(), content);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final String content, final Style style) {
        return new TextComponentImpl(Collections.emptyList(), style, content);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final String content, final TextColor color) {
        return new TextComponentImpl(Collections.emptyList(), Style.style(color), content);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final String content, final TextColor color, final TextDecoration... decorations) {
        return new TextComponentImpl(Collections.emptyList(), Style.style(color, decorations), content);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final String content, final TextColor color, final Set<TextDecoration> decorations) {
        return new TextComponentImpl(Collections.emptyList(), Style.style(color, decorations), content);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final boolean value) {
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final boolean value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final boolean value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final boolean value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final boolean value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(pure = true)
    default TextComponent text(final char value) {
        if (value == '\n') {
            return newline();
        }
        if (value == ' ') {
            return space();
        }
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final char value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final char value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final char value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final char value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final double value) {
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final double value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final double value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final double value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final double value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final float value) {
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final float value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final float value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final float value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final float value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final int value) {
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final int value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final int value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final int value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final int value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TextComponent text(final long value) {
        return text(String.valueOf(value));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final long value, final Style style) {
        return text(String.valueOf(value), style);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TextComponent text(final long value, final TextColor color) {
        return text(String.valueOf(value), color);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final long value, final TextColor color, final TextDecoration... decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TextComponent text(final long value, final TextColor color, final Set<TextDecoration> decorations) {
        return text(String.valueOf(value), color, decorations);
    }
    
    @Contract(pure = true)
    default TranslatableComponent.Builder translatable() {
        return new TranslatableComponentImpl.BuilderImpl();
    }
    
    @Contract("_ -> new")
    default TranslatableComponent translatable(final Consumer<? super TranslatableComponent.Builder> consumer) {
        return Buildable.configureAndBuild(translatable(), consumer);
    }
    
    @Contract(value = "_ -> new", pure = true)
    default TranslatableComponent translatable(final String key) {
        return translatable(key, Style.empty());
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final Style style) {
        return new TranslatableComponentImpl(Collections.emptyList(), style, key, Collections.emptyList());
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color) {
        return translatable(key, Style.style(color));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final TextDecoration... decorations) {
        return translatable(key, Style.style(color, decorations));
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final Set<TextDecoration> decorations) {
        return translatable(key, Style.style(color, decorations));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final ComponentLike... args) {
        return translatable(key, Style.empty(), args);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final Style style, final ComponentLike... args) {
        return new TranslatableComponentImpl(Collections.emptyList(), style, key, args);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final ComponentLike... args) {
        return translatable(key, Style.style(color), args);
    }
    
    @Contract(value = "_, _, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final Set<TextDecoration> decorations, final ComponentLike... args) {
        return translatable(key, Style.style(color, decorations), args);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final List<? extends ComponentLike> args) {
        return new TranslatableComponentImpl(Collections.emptyList(), Style.empty(), key, args);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final Style style, final List<? extends ComponentLike> args) {
        return new TranslatableComponentImpl(Collections.emptyList(), style, key, args);
    }
    
    @Contract(value = "_, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final List<? extends ComponentLike> args) {
        return translatable(key, Style.style(color), args);
    }
    
    @Contract(value = "_, _, _, _ -> new", pure = true)
    default TranslatableComponent translatable(final String key, final TextColor color, final Set<TextDecoration> decorations, final List<? extends ComponentLike> args) {
        return translatable(key, Style.style(color, decorations), args);
    }
    
    List<Component> children();
    
    @Contract(pure = true)
    Component children(final List<? extends ComponentLike> children);
    
    default boolean contains(final Component that) {
        if (this == that) {
            return true;
        }
        for (final Component child : this.children()) {
            if (child.contains(that)) {
                return true;
            }
        }
        final HoverEvent<?> hoverEvent = this.hoverEvent();
        if (hoverEvent != null && hoverEvent.action().type().isAssignableFrom(Component.class)) {
            final Component hover = (Component)hoverEvent.value();
            if (that == hover) {
                return true;
            }
            for (final Component child2 : hover.children()) {
                if (child2.contains(that)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Deprecated
    default void detectCycle(final Component that) {
        if (that.contains(this)) {
            throw new IllegalStateException("Component cycle detected between " + this + " and " + that);
        }
    }
    
    @Contract(pure = true)
    Component append(final Component component);
    
    default Component append(final ComponentLike component) {
        return this.append(component.asComponent());
    }
    
    @Contract(pure = true)
    default Component append(final ComponentBuilder<?, ?> builder) {
        return this.append((Component)builder.build());
    }
    
    Style style();
    
    @Contract(pure = true)
    Component style(final Style style);
    
    @Contract(pure = true)
    default Component style(final Consumer<Style.Builder> consumer) {
        return this.style(this.style().edit(consumer));
    }
    
    @Contract(pure = true)
    default Component style(final Consumer<Style.Builder> consumer, final Style.Merge.Strategy strategy) {
        return this.style(this.style().edit(consumer, strategy));
    }
    
    @Contract(pure = true)
    default Component style(final Style.Builder style) {
        return this.style(style.build());
    }
    
    @Contract(pure = true)
    default Component mergeStyle(final Component that) {
        return this.mergeStyle(that, Style.Merge.all());
    }
    
    @Contract(pure = true)
    default Component mergeStyle(final Component that, final Style.Merge... merges) {
        return this.mergeStyle(that, Style.Merge.of(merges));
    }
    
    @Contract(pure = true)
    default Component mergeStyle(final Component that, final Set<Style.Merge> merges) {
        return this.style(this.style().merge(that.style(), merges));
    }
    
    default TextColor color() {
        return this.style().color();
    }
    
    @Contract(pure = true)
    default Component color(final TextColor color) {
        return this.style(this.style().color(color));
    }
    
    @Contract(pure = true)
    default Component colorIfAbsent(final TextColor color) {
        if (this.color() == null) {
            return this.color(color);
        }
        return this;
    }
    
    default boolean hasDecoration(final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    @Contract(pure = true)
    default Component decorate(final TextDecoration decoration) {
        return this.decoration(decoration, TextDecoration.State.TRUE);
    }
    
    default TextDecoration.State decoration(final TextDecoration decoration) {
        return this.style().decoration(decoration);
    }
    
    @Contract(pure = true)
    default Component decoration(final TextDecoration decoration, final boolean flag) {
        return this.decoration(decoration, TextDecoration.State.byBoolean(flag));
    }
    
    @Contract(pure = true)
    default Component decoration(final TextDecoration decoration, final TextDecoration.State state) {
        return this.style(this.style().decoration(decoration, state));
    }
    
    default Map<TextDecoration, TextDecoration.State> decorations() {
        return this.style().decorations();
    }
    
    @Contract(pure = true)
    default Component decorations(final Map<TextDecoration, TextDecoration.State> decorations) {
        return this.style(this.style().decorations(decorations));
    }
    
    default ClickEvent clickEvent() {
        return this.style().clickEvent();
    }
    
    @Contract(pure = true)
    default Component clickEvent(final ClickEvent event) {
        return this.style(this.style().clickEvent(event));
    }
    
    default HoverEvent<?> hoverEvent() {
        return this.style().hoverEvent();
    }
    
    @Contract(pure = true)
    default Component hoverEvent(final HoverEventSource<?> source) {
        return this.style(this.style().hoverEvent(source));
    }
    
    default String insertion() {
        return this.style().insertion();
    }
    
    @Contract(pure = true)
    default Component insertion(final String insertion) {
        return this.style(this.style().insertion(insertion));
    }
    
    default boolean hasStyling() {
        return !this.style().isEmpty();
    }
    
    @Contract(pure = true)
    Component replaceText(final Consumer<TextReplacementConfig.Builder> configurer);
    
    @Contract(pure = true)
    Component replaceText(final TextReplacementConfig config);
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final String search, final ComponentLike replacement) {
        return this.replaceText(b -> b.matchLiteral(search).replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final Pattern pattern, final Function<TextComponent.Builder, ComponentLike> replacement) {
        return this.replaceText(b -> b.match(pattern).replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceFirstText(final String search, final ComponentLike replacement) {
        return this.replaceText(b -> b.matchLiteral(search).once().replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceFirstText(final Pattern pattern, final Function<TextComponent.Builder, ComponentLike> replacement) {
        return this.replaceText(b -> b.match(pattern).once().replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final String search, final ComponentLike replacement, final int numberOfReplacements) {
        return this.replaceText(b -> b.matchLiteral(search).times(numberOfReplacements).replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final Pattern pattern, final Function<TextComponent.Builder, ComponentLike> replacement, final int numberOfReplacements) {
        return this.replaceText(b -> b.match(pattern).times(numberOfReplacements).replacement(replacement));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final String search, final ComponentLike replacement, final IntFunction2<PatternReplacementResult> fn) {
        return this.replaceText(b -> b.matchLiteral(search).replacement(replacement).condition(fn));
    }
    
    @Deprecated
    @Contract(pure = true)
    default Component replaceText(final Pattern pattern, final Function<TextComponent.Builder, ComponentLike> replacement, final IntFunction2<PatternReplacementResult> fn) {
        return this.replaceText(b -> b.match(pattern).replacement(replacement).condition(fn));
    }
    
    default void componentBuilderApply(final ComponentBuilder<?, ?> component) {
        component.append(this);
    }
    
    default Component asComponent() {
        return this;
    }
    
    default HoverEvent<Component> asHoverEvent(final UnaryOperator<Component> op) {
        return HoverEvent.showText(op.apply(this));
    }
}

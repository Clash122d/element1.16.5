// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEvent;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class StyleSerializer implements TypeSerializer<Style>
{
    static final StyleSerializer INSTANCE;
    private static final TextDecoration[] DECORATIONS;
    static final String FONT = "font";
    static final String COLOR = "color";
    static final String INSERTION = "insertion";
    static final String CLICK_EVENT = "clickEvent";
    static final String CLICK_EVENT_ACTION = "action";
    static final String CLICK_EVENT_VALUE = "value";
    static final String HOVER_EVENT = "hoverEvent";
    static final String HOVER_EVENT_ACTION = "action";
    static final TypeToken<HoverEvent.Action<?>> HOVER_EVENT_ACTION_TYPE;
    static final String HOVER_EVENT_CONTENTS = "contents";
    @Deprecated
    static final String HOVER_EVENT_VALUE = "value";
    
    private StyleSerializer() {
    }
    
    @NotNull
    @Override
    public Style deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        if (value.virtual()) {
            return Style.empty();
        }
        final Style.Builder builder = Style.style();
        final Key font = value.node("font").get(Key.class);
        if (font != null) {
            builder.font(font);
        }
        final TextColor color = value.node("color").get(TextColor.class);
        if (color != null) {
            builder.color(color);
        }
        for (final TextDecoration decoration : StyleSerializer.DECORATIONS) {
            final TextDecoration.State state = value.node(nonNull(TextDecoration.NAMES.key(decoration), "decoration")).get(TextDecoration.State.class);
            if (state != null) {
                builder.decoration(decoration, state);
            }
        }
        final String insertion = value.node("insertion").getString();
        if (insertion != null) {
            builder.insertion(insertion);
        }
        final ConfigurationNode clickEvent = value.node("clickEvent");
        if (!clickEvent.virtual()) {
            final ClickEvent.Action action = nonNull((ClickEvent.Action)clickEvent.node("action").get((Class<T>)ClickEvent.Action.class), "click event action");
            builder.clickEvent(ClickEvent.clickEvent(action, nonNull(clickEvent.node("value").getString(), "click event value")));
        }
        final ConfigurationNode hoverEvent = value.node("hoverEvent");
        if (!hoverEvent.virtual()) {
            final HoverEvent.Action<?> action2 = hoverEvent.node("action").get(StyleSerializer.HOVER_EVENT_ACTION_TYPE);
            final ConfigurationNode contents = hoverEvent.node("contents");
            if (contents.virtual()) {
                final Component legacyValue = hoverEvent.node("value").get(Component.class);
                if (legacyValue == null) {
                    throw new SerializationException("No modern contents or legacy value present for hover event");
                }
                if (action2 != HoverEvent.Action.SHOW_TEXT) {
                    throw new SerializationException("Unable to deserialize legacy hover event of type " + action2);
                }
                builder.hoverEvent((HoverEventSource<?>)HoverEvent.showText(legacyValue));
            }
            else if (action2 == HoverEvent.Action.SHOW_TEXT) {
                builder.hoverEvent((HoverEventSource<?>)HoverEvent.showText(nonNull((Component)contents.get((Class<T>)Component.class), "hover event text contents")));
            }
            else if (action2 == HoverEvent.Action.SHOW_ENTITY) {
                builder.hoverEvent((HoverEventSource<?>)HoverEvent.showEntity(nonNull((HoverEvent.ShowEntity)contents.get((Class<T>)HoverEvent.ShowEntity.class), "hover event show entity contents")));
            }
            else {
                if (action2 != HoverEvent.Action.SHOW_ITEM) {
                    throw new SerializationException("Unsupported hover event action " + action2);
                }
                builder.hoverEvent((HoverEventSource<?>)HoverEvent.showItem(nonNull((HoverEvent.ShowItem)contents.get((Class<T>)HoverEvent.ShowItem.class), "hover event show item contents")));
            }
        }
        return builder.build();
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable Style obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            obj = Style.empty();
        }
        value.node("font").set(Key.class, obj.font());
        value.node("color").set(TextColor.class, obj.color());
        for (final TextDecoration decoration : StyleSerializer.DECORATIONS) {
            final ConfigurationNode decorationNode = value.node(nonNull(TextDecoration.NAMES.key(decoration), "decoration"));
            final TextDecoration.State state = obj.decoration(decoration);
            if (state == TextDecoration.State.NOT_SET) {
                decorationNode.set(null);
            }
            else {
                decorationNode.set(state == TextDecoration.State.TRUE);
            }
        }
        value.node("insertion").set(obj.insertion());
        final ConfigurationNode clickNode = value.node("clickEvent");
        final ClickEvent clickEvent = obj.clickEvent();
        if (clickEvent == null) {
            clickNode.set(null);
        }
        else {
            clickNode.node("action").set(ClickEvent.Action.class, clickEvent.action());
            clickNode.node("value").set(clickEvent.value());
        }
        final ConfigurationNode hoverNode = value.node("hoverEvent");
        if (obj.hoverEvent() == null) {
            hoverNode.set(null);
        }
        else {
            final HoverEvent<?> event = obj.hoverEvent();
            hoverNode.node("action").set(StyleSerializer.HOVER_EVENT_ACTION_TYPE, event.action());
            final ConfigurationNode contentsNode = hoverNode.node("contents");
            if (event.action() == HoverEvent.Action.SHOW_TEXT) {
                contentsNode.set(Component.class, event.value());
            }
            else if (event.action() == HoverEvent.Action.SHOW_ENTITY) {
                contentsNode.set(HoverEvent.ShowEntity.class, event.value());
            }
            else if (event.action() == HoverEvent.Action.SHOW_ITEM) {
                contentsNode.set(HoverEvent.ShowItem.class, event.value());
            }
        }
    }
    
    @NotNull
    private static <T> T nonNull(@Nullable final T value, @NotNull final String type) throws SerializationException {
        if (value == null) {
            throw new SerializationException(type + " was null in an unexpected location");
        }
        return value;
    }
    
    @Override
    public Style emptyValue(final Type specificType, final ConfigurationOptions options) {
        return Style.empty();
    }
    
    static {
        INSTANCE = new StyleSerializer();
        DECORATIONS = TextDecoration.values();
        HOVER_EVENT_ACTION_TYPE = new TypeToken<HoverEvent.Action<?>>() {};
    }
}

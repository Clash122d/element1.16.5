// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.plain;

import java.util.Objects;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.KeybindComponent;
import java.util.function.Function;
import net.kyori.adventure.text.flattener.ComponentFlattener;
import net.kyori.adventure.util.Buildable;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;

public class PlainComponentSerializer implements ComponentSerializer<Component, TextComponent, String>, Buildable<PlainComponentSerializer, Builder>
{
    private static final PlainComponentSerializer INSTANCE;
    private final ComponentFlattener flattener;
    
    public static PlainComponentSerializer plain() {
        return PlainComponentSerializer.INSTANCE;
    }
    
    public static Builder builder() {
        return new PlainComponentSerializerImpl.BuilderImpl();
    }
    
    @Deprecated
    public PlainComponentSerializer() {
        this(ComponentFlattener.basic());
    }
    
    @Deprecated
    public PlainComponentSerializer(final Function<KeybindComponent, String> keybind, final Function<TranslatableComponent, String> translatable) {
        final ComponentFlattener.Builder builder = ((Buildable<R, ComponentFlattener.Builder>)ComponentFlattener.basic()).toBuilder();
        if (keybind != null) {
            builder.mapper(KeybindComponent.class, keybind);
        }
        if (translatable != null) {
            builder.mapper(TranslatableComponent.class, translatable);
        }
        this.flattener = builder.build();
    }
    
    PlainComponentSerializer(final ComponentFlattener flattener) {
        this.flattener = flattener;
    }
    
    @Override
    public TextComponent deserialize(final String input) {
        return Component.text(input);
    }
    
    @Override
    public String serialize(final Component component) {
        final StringBuilder sb = new StringBuilder();
        this.serialize(sb, component);
        return sb.toString();
    }
    
    public void serialize(final StringBuilder sb, final Component component) {
        final ComponentFlattener flattener = this.flattener;
        final Component input = Objects.requireNonNull(component, "component");
        Objects.requireNonNull(sb);
        flattener.flatten(input, sb::append);
    }
    
    @Override
    public Builder toBuilder() {
        return new PlainComponentSerializerImpl.BuilderImpl(this.flattener);
    }
    
    static {
        INSTANCE = builder().build();
    }
    
    public interface Builder extends Buildable.Builder<PlainComponentSerializer>
    {
        Builder flattener(final ComponentFlattener flattener);
    }
}

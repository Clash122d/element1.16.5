// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslationArgument;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class TranslationArgumentTypeSerializer implements TypeSerializer<TranslationArgument>
{
    static final TranslationArgumentTypeSerializer INSTANCE;
    
    private TranslationArgumentTypeSerializer() {
    }
    
    @Override
    public TranslationArgument deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        final Object raw = node.rawScalar();
        if (raw instanceof Boolean) {
            return TranslationArgument.bool((boolean)raw);
        }
        if (raw instanceof Number) {
            return TranslationArgument.numeric((Number)raw);
        }
        return TranslationArgument.component(node.require(Component.class));
    }
    
    @Override
    public void serialize(final Type type, final TranslationArgument obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null) {
            node.set(null);
            return;
        }
        final Object value = obj.value();
        if (value instanceof Boolean || value instanceof Number) {
            node.set(value);
        }
        else {
            if (!(value instanceof Component)) {
                throw new SerializationException(node, type, "Unknown translation arg value of type " + value.getClass() + ": " + value);
            }
            node.set(Component.class, value);
        }
    }
    
    static {
        INSTANCE = new TranslationArgumentTypeSerializer();
    }
}

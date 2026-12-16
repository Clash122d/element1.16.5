// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.util.UUID;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEvent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class HoverEventShowEntitySerializer implements TypeSerializer<HoverEvent.ShowEntity>
{
    static final HoverEventShowEntitySerializer INSTANCE;
    static final String ENTITY_TYPE = "type";
    static final String ID = "id";
    static final String NAME = "name";
    
    private HoverEventShowEntitySerializer() {
    }
    
    @Override
    public HoverEvent.ShowEntity deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        final Key typeId = value.node("type").get(Key.class);
        final UUID id = value.node("id").get(UUID.class);
        if (typeId == null || id == null) {
            throw new SerializationException("A show entity hover event needs type and id fields to be deserialized");
        }
        final Component name = value.node("name").get(Component.class);
        return HoverEvent.ShowEntity.showEntity(typeId, id, name);
    }
    
    @Override
    public void serialize(@NotNull final Type type, final HoverEvent.ShowEntity obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            value.set(null);
            return;
        }
        value.node("type").set(Key.class, obj.type());
        value.node("id").set(UUID.class, obj.id());
        value.node("name").set(Component.class, obj.name());
    }
    
    static {
        INSTANCE = new HoverEventShowEntitySerializer();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.nbt.api.BinaryTagHolder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Keyed;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.DataComponentValue;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEvent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class HoverEventShowItemSerializer implements TypeSerializer<HoverEvent.ShowItem>
{
    static final HoverEventShowItemSerializer INSTANCE;
    private static final TypeToken<Map<Key, ConfigurateDataComponentValue>> COMPONENT_MAP_TYPE;
    static final String ID = "id";
    static final String COUNT = "count";
    static final String TAG = "tag";
    static final String COMPONENTS = "components";
    
    private HoverEventShowItemSerializer() {
    }
    
    @Override
    public HoverEvent.ShowItem deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        final Key id = value.node("id").get(Key.class);
        if (id == null) {
            throw new SerializationException("An id is required to deserialize the show_item hover event");
        }
        final int count = value.node("count").getInt(1);
        final ConfigurationNode components = value.node("components");
        if (!components.virtual()) {
            final Map<Key, ConfigurateDataComponentValue> componentsMap = components.require(HoverEventShowItemSerializer.COMPONENT_MAP_TYPE);
            return HoverEvent.ShowItem.showItem(id, count, new HashMap<Key, DataComponentValue>(componentsMap));
        }
        final String tag = value.node("tag").getString();
        return HoverEvent.ShowItem.showItem(id, count, (tag == null) ? null : BinaryTagHolder.binaryTagHolder(tag));
    }
    
    @Override
    public void serialize(@NotNull final Type type, final HoverEvent.ShowItem obj, @NotNull final ConfigurationNode value) throws SerializationException {
        if (obj == null) {
            value.set(null);
            return;
        }
        value.node("id").set(Key.class, obj.item());
        value.node("count").set(obj.count());
        if (!obj.dataComponents().isEmpty()) {
            value.node("tag").set(null);
            value.node("components").set(HoverEventShowItemSerializer.COMPONENT_MAP_TYPE, obj.dataComponentsAs(ConfigurateDataComponentValue.class));
        }
        else if (obj.nbt() != null) {
            value.node("components").set(null);
            value.node("tag").set(obj.nbt().string());
        }
        else {
            value.node("components").set(null);
        }
    }
    
    static {
        INSTANCE = new HoverEventShowItemSerializer();
        COMPONENT_MAP_TYPE = new TypeToken<Map<Key, ConfigurateDataComponentValue>>() {};
    }
}

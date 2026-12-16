// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.gson;

import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import net.kyori.adventure.text.Component;
import java.util.UUID;
import java.lang.reflect.Type;
import net.kyori.adventure.key.Key;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import net.kyori.adventure.text.event.HoverEvent;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapter;

final class ShowEntitySerializer extends TypeAdapter<HoverEvent.ShowEntity>
{
    private final Gson gson;
    
    static TypeAdapter<HoverEvent.ShowEntity> create(final Gson gson) {
        return new ShowEntitySerializer(gson).nullSafe();
    }
    
    private ShowEntitySerializer(final Gson gson) {
        this.gson = gson;
    }
    
    @Override
    public HoverEvent.ShowEntity read(final JsonReader in) throws IOException {
        in.beginObject();
        Key type = null;
        UUID id = null;
        Component name = null;
        while (in.hasNext()) {
            final String fieldName = in.nextName();
            if (fieldName.equals("type")) {
                type = this.gson.fromJson(in, SerializerFactory.KEY_TYPE);
            }
            else if (fieldName.equals("id")) {
                id = this.gson.fromJson(in, SerializerFactory.UUID_TYPE);
            }
            else if (fieldName.equals("name")) {
                name = this.gson.fromJson(in, SerializerFactory.COMPONENT_TYPE);
            }
            else {
                in.skipValue();
            }
        }
        if (type == null || id == null) {
            throw new JsonParseException("A show entity hover event needs type and id fields to be deserialized");
        }
        in.endObject();
        return HoverEvent.ShowEntity.showEntity(type, id, name);
    }
    
    @Override
    public void write(final JsonWriter out, final HoverEvent.ShowEntity value) throws IOException {
        out.beginObject();
        out.name("type");
        this.gson.toJson(value.type(), SerializerFactory.KEY_TYPE, out);
        out.name("id");
        this.gson.toJson(value.id(), SerializerFactory.UUID_TYPE, out);
        final Component name = value.name();
        if (name != null) {
            out.name("name");
            this.gson.toJson(name, SerializerFactory.COMPONENT_TYPE, out);
        }
        out.endObject();
    }
}

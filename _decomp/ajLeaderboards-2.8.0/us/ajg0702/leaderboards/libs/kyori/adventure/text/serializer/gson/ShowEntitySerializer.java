// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import com.google.gson.JsonParseException;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.Component;
import java.util.UUID;
import java.lang.reflect.Type;
import us.ajg0702.leaderboards.libs.kyori.adventure.key.Key;
import com.google.gson.stream.JsonReader;
import com.google.gson.Gson;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.event.HoverEvent;
import com.google.gson.TypeAdapter;

final class ShowEntitySerializer extends TypeAdapter<HoverEvent.ShowEntity>
{
    static final String TYPE = "type";
    static final String ID = "id";
    static final String NAME = "name";
    private final Gson gson;
    
    static TypeAdapter<HoverEvent.ShowEntity> create(final Gson gson) {
        return (TypeAdapter<HoverEvent.ShowEntity>)new ShowEntitySerializer(gson).nullSafe();
    }
    
    private ShowEntitySerializer(final Gson gson) {
        this.gson = gson;
    }
    
    public HoverEvent.ShowEntity read(final JsonReader in) throws IOException {
        in.beginObject();
        Key type = null;
        UUID id = null;
        Component name = null;
        while (in.hasNext()) {
            final String fieldName = in.nextName();
            if (fieldName.equals("type")) {
                type = (Key)this.gson.fromJson(in, (Type)SerializerFactory.KEY_TYPE);
            }
            else if (fieldName.equals("id")) {
                id = UUID.fromString(in.nextString());
            }
            else if (fieldName.equals("name")) {
                name = (Component)this.gson.fromJson(in, (Type)SerializerFactory.COMPONENT_TYPE);
            }
            else {
                in.skipValue();
            }
        }
        if (type == null || id == null) {
            throw new JsonParseException("A show entity hover event needs type and id fields to be deserialized");
        }
        in.endObject();
        return HoverEvent.ShowEntity.of(type, id, name);
    }
    
    public void write(final JsonWriter out, final HoverEvent.ShowEntity value) throws IOException {
        out.beginObject();
        out.name("type");
        this.gson.toJson((Object)value.type(), (Type)SerializerFactory.KEY_TYPE, out);
        out.name("id");
        out.value(value.id().toString());
        final Component name = value.name();
        if (name != null) {
            out.name("name");
            this.gson.toJson((Object)name, (Type)SerializerFactory.COMPONENT_TYPE, out);
        }
        out.endObject();
    }
}

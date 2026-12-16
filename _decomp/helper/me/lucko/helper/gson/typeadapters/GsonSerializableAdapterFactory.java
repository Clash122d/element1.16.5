// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.typeadapters;

import java.io.IOException;
import me.lucko.helper.gson.GsonProvider;
import com.google.gson.stream.JsonReader;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Method;
import me.lucko.helper.gson.GsonSerializable;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;

public final class GsonSerializableAdapterFactory implements TypeAdapterFactory
{
    public static final GsonSerializableAdapterFactory INSTANCE;
    
    private GsonSerializableAdapterFactory() {
    }
    
    public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> type) {
        final Class<? super T> clazz = type.getRawType();
        final Method deserializeMethod = GsonSerializable.getDeserializeMethod(clazz);
        if (deserializeMethod == null) {
            return null;
        }
        final TypeAdapter<? extends GsonSerializable> typeAdapter = new TypeAdapter<GsonSerializable>() {
            public void write(final JsonWriter out, final GsonSerializable value) {
                if (value == null) {
                    gson.toJson((JsonElement)null, out);
                    return;
                }
                gson.toJson(value.serialize(), out);
            }
            
            public GsonSerializable read(final JsonReader in) throws IOException {
                final JsonElement element = GsonProvider.parser().parse(in);
                if (element.isJsonNull()) {
                    return null;
                }
                try {
                    return (GsonSerializable)deserializeMethod.invoke(null, element);
                }
                catch (final Exception e) {
                    throw new IOException(e);
                }
            }
        };
        return (TypeAdapter<T>)typeAdapter;
    }
    
    static {
        INSTANCE = new GsonSerializableAdapterFactory();
    }
}

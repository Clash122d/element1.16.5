// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.bungeecord;

import net.william278.husksync.libraries.gson.stream.JsonReader;
import net.william278.husksync.libraries.gson.TypeAdapter;
import net.william278.husksync.libraries.gson.reflect.TypeToken;
import net.william278.husksync.libraries.gson.Gson;
import net.william278.husksync.libraries.gson.TypeAdapterFactory;
import java.io.IOException;
import net.william278.husksync.libraries.gson.stream.JsonWriter;

interface SelfSerializable
{
    void write(final JsonWriter out) throws IOException;
    
    public static class AdapterFactory implements TypeAdapterFactory
    {
        @Override
        public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> type) {
            if (!SelfSerializable.class.isAssignableFrom(type.getRawType())) {
                return null;
            }
            return new SelfSerializableTypeAdapter<T>(type);
        }
        
        static {
            SelfSerializableTypeAdapter.class.getName();
        }
        
        static class SelfSerializableTypeAdapter<T> extends TypeAdapter<T>
        {
            private final TypeToken<T> type;
            
            SelfSerializableTypeAdapter(final TypeToken<T> type) {
                this.type = type;
            }
            
            @Override
            public void write(final JsonWriter out, final T value) throws IOException {
                ((SelfSerializable)value).write(out);
            }
            
            @Override
            public T read(final JsonReader in) {
                throw new UnsupportedOperationException("Cannot load values of type " + this.type.getType().getTypeName());
            }
        }
    }
}

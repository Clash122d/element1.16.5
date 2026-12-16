// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.placeholder;

import java.util.Set;
import org.by1337.bauction.network.ByteBuffer;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.Map;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.chat.placeholder.Placeholder;

public class SerializableTextPlaceholder extends Placeholder
{
    public static SerializableTextPlaceholder of(final Placeholderable... placeholderables) {
        final SerializableTextPlaceholder placeholder = new SerializableTextPlaceholder();
        for (final Placeholderable placeholderable : placeholderables) {
            if (placeholderable instanceof final Placeholder map) {
                for (final Map.Entry<String, Supplier<Object>> entry : map.entrySet()) {
                    placeholder.registerPlaceholder((String)entry.getKey(), (Supplier)entry.getValue());
                }
            }
        }
        return placeholder;
    }
    
    public void write(final ByteBuffer buffer) {
        final Set<Map.Entry<String, Supplier<Object>>> set = this.entrySet();
        buffer.writeVarInt(set.size());
        for (final Map.Entry<String, Supplier<Object>> entry : set) {
            buffer.writeUtf(entry.getKey());
            buffer.writeUtf(String.valueOf(entry.getValue().get()));
        }
    }
    
    public void read(final ByteBuffer buffer) {
        for (int size = buffer.readVarInt(), i = 0; i < size; ++i) {
            final String key = buffer.readUtf();
            final String value = buffer.readUtf();
            this.registerPlaceholder(key, () -> value);
        }
    }
}

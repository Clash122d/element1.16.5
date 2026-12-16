// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson;

import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import net.skinsrestorer.shadow.google.gson.stream.JsonReader;
import java.io.IOException;
import java.lang.reflect.Type;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.google.gson.stream.JsonWriter;
import net.skinsrestorer.shadow.google.gson.Gson;
import net.skinsrestorer.shadow.kyori.adventure.text.TranslationArgument;
import net.skinsrestorer.shadow.google.gson.TypeAdapter;

final class TranslationArgumentSerializer extends TypeAdapter<TranslationArgument>
{
    private final Gson gson;
    
    static TypeAdapter<TranslationArgument> create(final Gson gson) {
        return new TranslationArgumentSerializer(gson).nullSafe();
    }
    
    private TranslationArgumentSerializer(final Gson gson) {
        this.gson = gson;
    }
    
    @Override
    public void write(final JsonWriter out, final TranslationArgument value) throws IOException {
        final Object raw = value.value();
        if (raw instanceof Boolean) {
            out.value((Boolean)raw);
        }
        else if (raw instanceof Number) {
            out.value((Number)raw);
        }
        else {
            if (!(raw instanceof Component)) {
                throw new IllegalStateException("Unable to serialize translatable argument of type " + raw.getClass() + ": " + raw);
            }
            this.gson.toJson(raw, SerializerFactory.COMPONENT_TYPE, out);
        }
    }
    
    @Override
    public TranslationArgument read(final JsonReader in) throws IOException {
        switch (in.peek()) {
            case BOOLEAN: {
                return TranslationArgument.bool(in.nextBoolean());
            }
            case NUMBER: {
                return TranslationArgument.numeric(this.gson.fromJson(in, Number.class));
            }
            default: {
                return TranslationArgument.component(this.gson.fromJson(in, SerializerFactory.COMPONENT_TYPE));
            }
        }
    }
}

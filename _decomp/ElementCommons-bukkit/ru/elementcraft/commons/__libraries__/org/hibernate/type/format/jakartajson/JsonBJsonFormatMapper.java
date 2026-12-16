// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jakartajson;

import jakarta.json.bind.JsonbException;
import java.lang.reflect.Type;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.Jsonb;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.AbstractJsonFormatMapper;

public final class JsonBJsonFormatMapper extends AbstractJsonFormatMapper
{
    public static final String SHORT_NAME = "jsonb";
    private final Jsonb jsonb;
    
    public JsonBJsonFormatMapper() {
        this(JsonbBuilder.create());
    }
    
    public JsonBJsonFormatMapper(final Jsonb jsonb) {
        this.jsonb = jsonb;
    }
    
    public <T> T fromString(final CharSequence charSequence, final Type type) {
        try {
            return (T)this.jsonb.fromJson(charSequence.toString(), type);
        }
        catch (final JsonbException e) {
            throw new IllegalArgumentException("Could not deserialize string to java type: " + type, (Throwable)e);
        }
    }
    
    public <T> String toString(final T value, final Type type) {
        try {
            return this.jsonb.toJson((Object)value, type);
        }
        catch (final JsonbException e) {
            throw new IllegalArgumentException("Could not serialize object of java type: " + type, (Throwable)e);
        }
    }
}

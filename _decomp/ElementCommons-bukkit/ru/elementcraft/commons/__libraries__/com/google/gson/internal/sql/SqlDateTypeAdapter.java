// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.gson.internal.sql;

import ru.elementcraft.commons.__libraries__.com.google.gson.reflect.TypeToken;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.ParseException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSyntaxException;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonToken;
import ru.elementcraft.commons.__libraries__.com.google.gson.stream.JsonReader;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapterFactory;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapter;

final class SqlDateTypeAdapter extends TypeAdapter<Date>
{
    static final TypeAdapterFactory FACTORY;
    private final DateFormat format;
    
    private SqlDateTypeAdapter() {
        this.format = new SimpleDateFormat("MMM d, yyyy");
    }
    
    @Override
    public Date read(final JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        final String s = in.nextString();
        try {
            final java.util.Date utilDate;
            synchronized (this) {
                utilDate = this.format.parse(s);
            }
            return new Date(utilDate.getTime());
        }
        catch (final ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + s + "' as SQL Date; at path " + in.getPreviousPath(), e);
        }
    }
    
    @Override
    public void write(final JsonWriter out, final Date value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        final String dateString;
        synchronized (this) {
            dateString = this.format.format(value);
        }
        out.value(dateString);
    }
    
    static {
        FACTORY = new TypeAdapterFactory() {
            @Override
            public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> typeToken) {
                return (TypeAdapter<T>)((typeToken.getRawType() == Date.class) ? new SqlDateTypeAdapter(null) : null);
            }
        };
    }
}

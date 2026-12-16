// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson.internal.sql;

import de.Keyle.MyPet.util.gson.reflect.TypeToken;
import de.Keyle.MyPet.util.gson.Gson;
import de.Keyle.MyPet.util.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.ParseException;
import de.Keyle.MyPet.util.gson.JsonSyntaxException;
import de.Keyle.MyPet.util.gson.stream.JsonToken;
import de.Keyle.MyPet.util.gson.stream.JsonReader;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import de.Keyle.MyPet.util.gson.TypeAdapterFactory;
import java.sql.Date;
import de.Keyle.MyPet.util.gson.TypeAdapter;

final class SqlDateTypeAdapter extends TypeAdapter<Date>
{
    static final TypeAdapterFactory FACTORY;
    private final DateFormat format;
    
    private SqlDateTypeAdapter() {
        this.format = new SimpleDateFormat("MMM d, yyyy");
    }
    
    @Override
    public synchronized Date read(final JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        try {
            final long utilDate = this.format.parse(in.nextString()).getTime();
            return new Date(utilDate);
        }
        catch (final ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }
    
    @Override
    public synchronized void write(final JsonWriter out, final Date value) throws IOException {
        out.value((value == null) ? null : this.format.format(value));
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

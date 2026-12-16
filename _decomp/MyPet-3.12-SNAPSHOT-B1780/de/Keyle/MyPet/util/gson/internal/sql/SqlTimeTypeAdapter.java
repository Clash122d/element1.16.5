// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson.internal.sql;

import de.Keyle.MyPet.util.gson.reflect.TypeToken;
import de.Keyle.MyPet.util.gson.Gson;
import de.Keyle.MyPet.util.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Date;
import java.text.ParseException;
import de.Keyle.MyPet.util.gson.JsonSyntaxException;
import de.Keyle.MyPet.util.gson.stream.JsonToken;
import de.Keyle.MyPet.util.gson.stream.JsonReader;
import java.text.SimpleDateFormat;
import java.text.DateFormat;
import de.Keyle.MyPet.util.gson.TypeAdapterFactory;
import java.sql.Time;
import de.Keyle.MyPet.util.gson.TypeAdapter;

final class SqlTimeTypeAdapter extends TypeAdapter<Time>
{
    static final TypeAdapterFactory FACTORY;
    private final DateFormat format;
    
    private SqlTimeTypeAdapter() {
        this.format = new SimpleDateFormat("hh:mm:ss a");
    }
    
    @Override
    public synchronized Time read(final JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        try {
            final Date date = this.format.parse(in.nextString());
            return new Time(date.getTime());
        }
        catch (final ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }
    
    @Override
    public synchronized void write(final JsonWriter out, final Time value) throws IOException {
        out.value((value == null) ? null : this.format.format(value));
    }
    
    static {
        FACTORY = new TypeAdapterFactory() {
            @Override
            public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> typeToken) {
                return (TypeAdapter<T>)((typeToken.getRawType() == Time.class) ? new SqlTimeTypeAdapter(null) : null);
            }
        };
    }
}

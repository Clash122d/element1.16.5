// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs.gson.internal.bind;

import me.clip.placeholderapi.libs.gson.reflect.TypeToken;
import me.clip.placeholderapi.libs.gson.Gson;
import me.clip.placeholderapi.libs.gson.stream.JsonWriter;
import java.util.Iterator;
import me.clip.placeholderapi.libs.gson.JsonSyntaxException;
import me.clip.placeholderapi.libs.gson.internal.bind.util.ISO8601Utils;
import java.text.ParsePosition;
import java.text.ParseException;
import java.io.IOException;
import me.clip.placeholderapi.libs.gson.stream.JsonToken;
import me.clip.placeholderapi.libs.gson.stream.JsonReader;
import me.clip.placeholderapi.libs.gson.internal.PreJava9DateFormatProvider;
import me.clip.placeholderapi.libs.gson.internal.JavaVersion;
import java.util.Locale;
import java.util.ArrayList;
import java.text.DateFormat;
import java.util.List;
import me.clip.placeholderapi.libs.gson.TypeAdapterFactory;
import java.util.Date;
import me.clip.placeholderapi.libs.gson.TypeAdapter;

public final class DateTypeAdapter extends TypeAdapter<Date>
{
    public static final TypeAdapterFactory FACTORY;
    private final List<DateFormat> dateFormats;
    
    public DateTypeAdapter() {
        (this.dateFormats = new ArrayList<DateFormat>()).add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.dateFormats.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (JavaVersion.isJava9OrLater()) {
            this.dateFormats.add(PreJava9DateFormatProvider.getUSDateTimeFormat(2, 2));
        }
    }
    
    @Override
    public Date read(final JsonReader in) throws IOException {
        if (in.peek() == JsonToken.NULL) {
            in.nextNull();
            return null;
        }
        return this.deserializeToDate(in.nextString());
    }
    
    private synchronized Date deserializeToDate(final String json) {
        for (final DateFormat dateFormat : this.dateFormats) {
            try {
                return dateFormat.parse(json);
            }
            catch (final ParseException ex) {
                continue;
            }
            break;
        }
        try {
            return ISO8601Utils.parse(json, new ParsePosition(0));
        }
        catch (final ParseException e) {
            throw new JsonSyntaxException(json, e);
        }
    }
    
    @Override
    public synchronized void write(final JsonWriter out, final Date value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        final String dateFormatAsString = this.dateFormats.get(0).format(value);
        out.value(dateFormatAsString);
    }
    
    static {
        FACTORY = new TypeAdapterFactory() {
            @Override
            public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> typeToken) {
                return (TypeAdapter<T>)((typeToken.getRawType() == Date.class) ? new DateTypeAdapter() : null);
            }
        };
    }
}

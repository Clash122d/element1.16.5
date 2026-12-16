// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.time.temporal.TemporalField;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;
import java.time.format.DateTimeFormatterBuilder;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.YearMonth;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import java.time.format.DateTimeFormatter;

public class YearMonthKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final YearMonthKeyDeserializer INSTANCE;
    private static final DateTimeFormatter FORMATTER;
    
    protected YearMonthKeyDeserializer() {
    }
    
    @Override
    protected YearMonth deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return YearMonth.parse(key, YearMonthKeyDeserializer.FORMATTER);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, YearMonth.class, e, key);
        }
    }
    
    static {
        INSTANCE = new YearMonthKeyDeserializer();
        FORMATTER = new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
    }
}

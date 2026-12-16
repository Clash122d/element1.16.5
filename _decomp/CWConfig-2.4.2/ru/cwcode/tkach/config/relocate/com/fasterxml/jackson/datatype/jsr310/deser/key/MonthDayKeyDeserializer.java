// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.format.DateTimeFormatterBuilder;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.MonthDay;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import java.time.format.DateTimeFormatter;

public class MonthDayKeyDeserializer extends Jsr310KeyDeserializer
{
    public static final MonthDayKeyDeserializer INSTANCE;
    private static final DateTimeFormatter PARSER;
    
    private MonthDayKeyDeserializer() {
    }
    
    @Override
    protected MonthDay deserialize(final String key, final DeserializationContext ctxt) throws IOException {
        try {
            return MonthDay.parse(key, MonthDayKeyDeserializer.PARSER);
        }
        catch (final DateTimeException e) {
            return this._handleDateTimeException(ctxt, MonthDay.class, e, key);
        }
    }
    
    static {
        INSTANCE = new MonthDayKeyDeserializer();
        PARSER = new DateTimeFormatterBuilder().appendLiteral("--").appendValue(ChronoField.MONTH_OF_YEAR, 2).appendLiteral('-').appendValue(ChronoField.DAY_OF_MONTH, 2).toFormatter();
    }
}

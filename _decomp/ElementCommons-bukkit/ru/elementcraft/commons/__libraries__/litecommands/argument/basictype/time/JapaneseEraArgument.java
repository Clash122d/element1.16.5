// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.time.chrono.Chronology;
import java.time.chrono.JapaneseChronology;
import java.util.Locale;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.format.DateTimeFormatterBuilder;
import java.time.chrono.JapaneseDate;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.time.temporal.TemporalQuery;
import java.time.format.DateTimeFormatter;
import java.time.chrono.JapaneseEra;

public class JapaneseEraArgument extends TemporalAccessorArgument<JapaneseEra>
{
    private static final char ERA_YEAR_SEPARATOR = ' ';
    private static final DateTimeFormatter JAPANESE_DATE_FORMATTER;
    private static final TemporalQuery<JapaneseEra> JAPANESE_DATE_QUERY;
    private static final Supplier<List<JapaneseEra>> JAPANESE_ERAS_SUPPLIER;
    
    public JapaneseEraArgument() {
        super(JapaneseEraArgument.JAPANESE_DATE_FORMATTER, JapaneseEraArgument.JAPANESE_DATE_QUERY, JapaneseEraArgument.JAPANESE_ERAS_SUPPLIER);
    }
    
    static {
        JAPANESE_DATE_FORMATTER = new DateTimeFormatterBuilder().appendText(ChronoField.ERA).appendLiteral(' ').toFormatter(Locale.JAPAN).withChronology(JapaneseChronology.INSTANCE);
        JAPANESE_DATE_QUERY = (temporal -> temporal.query(JapaneseDate::from).getEra());
        JAPANESE_ERAS_SUPPLIER = (() -> Arrays.asList(JapaneseEra.values()));
    }
}

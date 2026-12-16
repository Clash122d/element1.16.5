// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import java.util.Arrays;
import java.time.chrono.JapaneseEra;
import java.time.chrono.Chronology;
import java.time.chrono.JapaneseChronology;
import java.util.Locale;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.format.DateTimeFormatterBuilder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Supplier;
import java.util.List;
import java.time.temporal.TemporalQuery;
import java.time.format.DateTimeFormatter;
import java.time.chrono.JapaneseDate;

public class JapaneseDateArgument extends TemporalAccessorArgument<JapaneseDate>
{
    private static final char ERA_YEAR_SEPARATOR = ' ';
    private static final char JAPANESE_YEAR_SYMBOL = '\u5e74';
    private static final char JAPANESE_MONTH_SYMBOL = '\u6708';
    private static final char JAPANESE_DAY_SYMBOL = '\u65e5';
    private static final DateTimeFormatter NATIVE_JAPANESE_DATE_FORMATTER;
    private static final DateTimeFormatter ISO_JAPANESE_DATE_FORMATTER;
    private static final TemporalQuery<JapaneseDate> JAPANESE_DATE_QUERY;
    private static final int SUPPORTED_MEIJI_ERA_YEAR = 6;
    private static final List<JapaneseDate> FIRST_DAY_OF_EACH_ERA;
    private static final Supplier<List<JapaneseDate>> JAPANESE_DATE_SUPPLIER;
    
    public JapaneseDateArgument() {
        super(JapaneseDateArgument.NATIVE_JAPANESE_DATE_FORMATTER, JapaneseDateArgument.JAPANESE_DATE_QUERY, JapaneseDateArgument.JAPANESE_DATE_SUPPLIER);
    }
    
    protected JapaneseDateArgument(final DateTimeFormatter dateTimeFormatter) {
        super(dateTimeFormatter, JapaneseDateArgument.JAPANESE_DATE_QUERY, JapaneseDateArgument.JAPANESE_DATE_SUPPLIER);
    }
    
    protected JapaneseDateArgument(final DateTimeFormatter dateTimeFormatter, final Supplier<List<JapaneseDate>> suggestionsSupplier) {
        super(dateTimeFormatter, JapaneseDateArgument.JAPANESE_DATE_QUERY, suggestionsSupplier);
    }
    
    public static JapaneseDateArgument nativeFormat() {
        return new JapaneseDateArgument(JapaneseDateArgument.NATIVE_JAPANESE_DATE_FORMATTER);
    }
    
    public static JapaneseDateArgument isoFormat() {
        return new JapaneseDateArgument(JapaneseDateArgument.ISO_JAPANESE_DATE_FORMATTER);
    }
    
    static {
        NATIVE_JAPANESE_DATE_FORMATTER = new DateTimeFormatterBuilder().appendText(ChronoField.ERA).appendLiteral(' ').appendValue(ChronoField.YEAR_OF_ERA).appendLiteral('\u5e74').appendValue(ChronoField.MONTH_OF_YEAR).appendLiteral('\u6708').appendValue(ChronoField.DAY_OF_MONTH).appendLiteral('\u65e5').toFormatter(Locale.JAPAN).withChronology(JapaneseChronology.INSTANCE);
        ISO_JAPANESE_DATE_FORMATTER = DateTimeFormatter.ofPattern("GGGG yyyy-MM-dd", Locale.JAPAN).withChronology(JapaneseChronology.INSTANCE);
        JAPANESE_DATE_QUERY = JapaneseDate::from;
        FIRST_DAY_OF_EACH_ERA = Arrays.asList(JapaneseDate.of(JapaneseEra.MEIJI, 6, 1, 1), JapaneseDate.of(JapaneseEra.TAISHO, 1, 7, 30), JapaneseDate.of(JapaneseEra.SHOWA, 1, 12, 25), JapaneseDate.of(JapaneseEra.HEISEI, 1, 1, 8));
        JAPANESE_DATE_SUPPLIER = (() -> Stream.concat(JapaneseDateArgument.FIRST_DAY_OF_EACH_ERA.stream(), (Stream<?>)Stream.of(JapaneseDate.now())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
}

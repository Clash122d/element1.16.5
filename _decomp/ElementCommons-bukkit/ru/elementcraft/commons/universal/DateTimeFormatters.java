// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal;

import kotlin.jvm.internal.Intrinsics;
import java.time.ZoneId;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.time.format.DateTimeFormatter;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/universal/DateTimeFormatters;", "", "<init>", "()V", "Companion", "universal" })
public final class DateTimeFormatters
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final DateTimeFormatter yearMouthDayHourMinuteSecond;
    @NotNull
    private static final DateTimeFormatter hourMinuteSecond;
    @NotNull
    private static final DateTimeFormatter dayMouthYear;
    @NotNull
    private static final DateTimeFormatter dayMouthYearDashes;
    
    private DateTimeFormatters() {
    }
    
    public static final /* synthetic */ DateTimeFormatter access$getYearMouthDayHourMinuteSecond$cp() {
        return DateTimeFormatters.yearMouthDayHourMinuteSecond;
    }
    
    public static final /* synthetic */ DateTimeFormatter access$getHourMinuteSecond$cp() {
        return DateTimeFormatters.hourMinuteSecond;
    }
    
    public static final /* synthetic */ DateTimeFormatter access$getDayMouthYear$cp() {
        return DateTimeFormatters.dayMouthYear;
    }
    
    public static final /* synthetic */ DateTimeFormatter access$getDayMouthYearDashes$cp() {
        return DateTimeFormatters.dayMouthYearDashes;
    }
    
    static {
        Companion = new Companion(null);
        final DateTimeFormatter withZone = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withLocale(new Locale("ru", "RU")).withZone(ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(withZone, "withZone(...)");
        yearMouthDayHourMinuteSecond = withZone;
        final DateTimeFormatter withZone2 = DateTimeFormatter.ofPattern("HH:mm:ss").withLocale(new Locale("ru", "RU")).withZone(ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(withZone2, "withZone(...)");
        hourMinuteSecond = withZone2;
        final DateTimeFormatter withZone3 = DateTimeFormatter.ofPattern("dd.MM.yyyy").withLocale(new Locale("ru", "RU")).withZone(ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(withZone3, "withZone(...)");
        dayMouthYear = withZone3;
        final DateTimeFormatter withZone4 = DateTimeFormatter.ofPattern("dd-MM-yyyy").withLocale(new Locale("ru", "RU")).withZone(ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(withZone4, "withZone(...)");
        dayMouthYearDashes = withZone4;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0014
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b	\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010\u0007R\u0011\u0010
                                                       \u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0007¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/commons/universal/DateTimeFormatters$Companion;", "", "<init>", "()V", "yearMouthDayHourMinuteSecond", "Ljava/time/format/DateTimeFormatter;", "getYearMouthDayHourMinuteSecond", "()Ljava/time/format/DateTimeFormatter;", "hourMinuteSecond", "getHourMinuteSecond", "dayMouthYear", "getDayMouthYear", "dayMouthYearDashes", "getDayMouthYearDashes", "universal" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final DateTimeFormatter getYearMouthDayHourMinuteSecond() {
            return DateTimeFormatters.access$getYearMouthDayHourMinuteSecond$cp();
        }
        
        @NotNull
        public final DateTimeFormatter getHourMinuteSecond() {
            return DateTimeFormatters.access$getHourMinuteSecond$cp();
        }
        
        @NotNull
        public final DateTimeFormatter getDayMouthYear() {
            return DateTimeFormatters.access$getDayMouthYear$cp();
        }
        
        @NotNull
        public final DateTimeFormatter getDayMouthYearDashes() {
            return DateTimeFormatters.access$getDayMouthYearDashes$cp();
        }
    }
}

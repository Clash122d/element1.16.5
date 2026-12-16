// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.text.ParsePosition;
import kotlin.jvm.internal.Intrinsics;
import java.util.Date;
import java.text.DateFormat;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000+\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\n\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u0005H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0005*\u00020\rH\u0000\"\u0018\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f" }, d2 = { "BROWSER_COMPATIBLE_DATE_FORMATS", "", "Ljava/text/DateFormat;", "[Ljava/text/DateFormat;", "BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS", "", "[Ljava/lang/String;", "MAX_DATE", "", "STANDARD_DATE_FORMAT", "ru/elementcraft/commons/__libraries__/okhttp3/internal/http/DatesKt$STANDARD_DATE_FORMAT$1", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/DatesKt$STANDARD_DATE_FORMAT$1;", "toHttpDateOrNull", "Ljava/util/Date;", "toHttpDateString", "okhttp" })
public final class DatesKt
{
    public static final long MAX_DATE = 253402300799999L;
    @NotNull
    private static final DatesKt$STANDARD_DATE_FORMAT.DatesKt$STANDARD_DATE_FORMAT$1 STANDARD_DATE_FORMAT;
    @NotNull
    private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
    @NotNull
    private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS;
    
    @Nullable
    public static final Date toHttpDateOrNull(@NotNull final String $this$toHttpDateOrNull) {
        Intrinsics.checkNotNullParameter($this$toHttpDateOrNull, "<this>");
        if ($this$toHttpDateOrNull.length() == 0) {
            return null;
        }
        final ParsePosition position = new ParsePosition(0);
        Object result = null;
        result = ((DateFormat)DatesKt.STANDARD_DATE_FORMAT.get()).parse($this$toHttpDateOrNull, position);
        if (position.getIndex() == $this$toHttpDateOrNull.length()) {
            return (Date)result;
        }
        synchronized (DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS) {
            final int n = 0;
            for (int i = 0; i < DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS.length; ++i) {
                DateFormat format = DatesKt.BROWSER_COMPATIBLE_DATE_FORMATS[i];
                if (format == null) {
                    final SimpleDateFormat $this$toHttpDateOrNull_u24lambda_u241_u24lambda_u240 = new SimpleDateFormat(DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[i], Locale.US);
                    final int n2 = 0;
                    $this$toHttpDateOrNull_u24lambda_u241_u24lambda_u240.setTimeZone(Util.UTC);
                    format = $this$toHttpDateOrNull_u24lambda_u241_u24lambda_u240;
                    DatesKt.BROWSER_COMPATIBLE_DATE_FORMATS[i] = format;
                }
                position.setIndex(0);
                result = format.parse($this$toHttpDateOrNull, position);
                if (position.getIndex() != 0) {
                    return (Date)result;
                }
            }
            final Unit instance = Unit.INSTANCE;
        }
        return null;
    }
    
    @NotNull
    public static final String toHttpDateString(@NotNull final Date $this$toHttpDateString) {
        Intrinsics.checkNotNullParameter($this$toHttpDateString, "<this>");
        final String format = ((DateFormat)DatesKt.STANDARD_DATE_FORMAT.get()).format($this$toHttpDateString);
        Intrinsics.checkNotNullExpressionValue(format, "STANDARD_DATE_FORMAT.get().format(this)");
        return format;
    }
    
    static {
        STANDARD_DATE_FORMAT = new DatesKt$STANDARD_DATE_FORMAT.DatesKt$STANDARD_DATE_FORMAT$1();
        BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = new String[] { "EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z" };
        BROWSER_COMPATIBLE_DATE_FORMATS = new DateFormat[DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS.length];
    }
}

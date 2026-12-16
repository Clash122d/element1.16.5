// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.time;

import kotlin.jvm.functions.Function1;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import java.util.Collection;
import kotlin.ranges.IntRange;
import kotlin.internal.InlineOnly;
import kotlin.WasExperimental;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0015\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\t\u001a\u001c\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0087\n¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\n\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0001H\u0087\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a)\u0010\u0017\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u001aH\u0082\b\u001a)\u0010\u001c\u001a\u00020\u0002*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u001aH\u0082\b\u001a\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0002\u001a\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002\u001a\u0015\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010'\u001a\u0015\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010'\u001a\u001d\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0002H\u0002¢\u0006\u0002\u0010-\u001a\u0015\u0010.\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010'\u001a\u0015\u0010/\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010'\"\u000e\u0010\u001d\u001a\u00020\u0002X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u00060" }, d2 = { "toDuration", "Lkotlin/time/Duration;", "", "unit", "Lkotlin/time/DurationUnit;", "(ILkotlin/time/DurationUnit;)J", "", "(JLkotlin/time/DurationUnit;)J", "", "(DLkotlin/time/DurationUnit;)J", "times", "duration", "times-mvk6XK0", "(IJ)J", "times-kIfJnKk", "(DJ)J", "parseDuration", "value", "", "strictIso", "", "(Ljava/lang/String;Z)J", "parseOverLongIsoComponent", "substringWhile", "startIndex", "predicate", "Lkotlin/Function1;", "", "skipWhile", "NANOS_IN_MILLIS", "MAX_NANOS", "MAX_MILLIS", "MAX_NANOS_IN_MILLIS", "nanosToMillis", "nanos", "millisToNanos", "millis", "durationOfNanos", "normalNanos", "(J)J", "durationOfMillis", "normalMillis", "durationOf", "normalValue", "unitDiscriminator", "(JI)J", "durationOfNanosNormalized", "durationOfMillisNormalized", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1059:1\n1012#1,6:1061\n1015#1,3:1067\n1012#1,6:1070\n1012#1,6:1076\n1015#1,3:1085\n1#2:1060\n1734#3,3:1082\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n936#1:1061,6\n970#1:1067,3\n973#1:1070,6\n976#1:1076,6\n1012#1:1085,3\n1001#1:1082,3\n*E\n" })
public final class DurationKt
{
    public static final int NANOS_IN_MILLIS = 1000000;
    public static final long MAX_NANOS = 4611686018426999999L;
    public static final long MAX_MILLIS = 4611686018427387903L;
    private static final long MAX_NANOS_IN_MILLIS = 4611686018426L;
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long toDuration(final int $this$toDuration, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (unit.compareTo((DurationUnit)DurationUnit.SECONDS) <= 0) ? durationOfNanos(DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow($this$toDuration, unit, DurationUnit.NANOSECONDS)) : toDuration((long)$this$toDuration, unit);
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long toDuration(final long $this$toDuration, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        final long maxNsInUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow(4611686018426999999L, DurationUnit.NANOSECONDS, unit);
        if (-maxNsInUnit <= $this$toDuration && $this$toDuration <= maxNsInUnit) {
            return durationOfNanos(DurationUnitKt__DurationUnitJvmKt.convertDurationUnitOverflow($this$toDuration, unit, DurationUnit.NANOSECONDS));
        }
        final long millis = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit($this$toDuration, unit, DurationUnit.MILLISECONDS);
        return durationOfMillis(RangesKt___RangesKt.coerceIn(millis, -4611686018427387903L, 4611686018427387903L));
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    public static final long toDuration(final double $this$toDuration, @NotNull final DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        final double valueInNs = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit($this$toDuration, unit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(valueInNs)) {
            final int n = 0;
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        final long nanos = MathKt__MathJVMKt.roundToLong(valueInNs);
        long n2;
        if (-4611686018426999999L <= nanos && nanos < 4611686018427000000L) {
            n2 = durationOfNanos(nanos);
        }
        else {
            final long millis = MathKt__MathJVMKt.roundToLong(DurationUnitKt__DurationUnitJvmKt.convertDurationUnit($this$toDuration, unit, DurationUnit.MILLISECONDS));
            n2 = durationOfMillisNormalized(millis);
        }
        return n2;
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @InlineOnly
    private static final long times-mvk6XK0(final int $this$times_u2dmvk6XK0, final long duration) {
        return Duration.times-UwyO8pc(duration, $this$times_u2dmvk6XK0);
    }
    
    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = { ExperimentalTime.class })
    @InlineOnly
    private static final long times-kIfJnKk(final double $this$times_u2dkIfJnKk, final long duration) {
        return Duration.times-UwyO8pc(duration, $this$times_u2dkIfJnKk);
    }
    
    private static final long parseDuration(final String value, final boolean strictIso) {
        int length = value.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int index = 0;
        long result = Duration.Companion.getZERO-UwyO8pc();
        final String infinityString = "Infinity";
        switch (value.charAt(index)) {
            case '+':
            case '-': {
                ++index;
                break;
            }
        }
        final boolean hasSign = index > 0;
        final boolean isNegative = hasSign && StringsKt__StringsKt.startsWith$default(value, '-', false, 2, null);
        if (length <= index) {
            throw new IllegalArgumentException("No components");
        }
        if (value.charAt(index) == 'P') {
            if (++index == length) {
                throw new IllegalArgumentException();
            }
            final String nonDigitSymbols = "+-.";
            boolean isTimeComponent = false;
            DurationUnit prevUnit = null;
            while (index < length) {
                if (value.charAt(index) == 'T') {
                    if (isTimeComponent || ++index == length) {
                        throw new IllegalArgumentException();
                    }
                    isTimeComponent = true;
                }
                else {
                    final String $this$substringWhile$iv = value;
                    final int $i$f$substringWhile = 0;
                    final String object = $this$substringWhile$iv;
                    final String $this$skipWhile$iv$iv = $this$substringWhile$iv;
                    final int $i$f$skipWhile = 0;
                    int i$iv$iv;
                    for (i$iv$iv = index; i$iv$iv < $this$skipWhile$iv$iv.length(); ++i$iv$iv) {
                        final char it = $this$skipWhile$iv$iv.charAt(i$iv$iv);
                        final int n = 0;
                        if (('0' > it || it >= ':') && !StringsKt__StringsKt.contains$default(nonDigitSymbols, it, false, 2, null)) {
                            break;
                        }
                    }
                    final int endIndex = i$iv$iv;
                    Intrinsics.checkNotNull(object, "null cannot be cast to non-null type java.lang.String");
                    final String substring = object.substring(index, endIndex);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    final String component = substring;
                    if (component.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    index += component.length();
                    final CharSequence charSequence = value;
                    if (0 > index || index >= charSequence.length()) {
                        final int it2 = index;
                        final int n2 = 0;
                        throw new IllegalArgumentException("Missing unit for value " + component);
                    }
                    final char unitChar = charSequence.charAt(index);
                    ++index;
                    final DurationUnit unit = DurationUnitKt__DurationUnitKt.durationUnitByIsoChar(unitChar, isTimeComponent);
                    if (prevUnit != null && prevUnit.compareTo((DurationUnit)unit) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    prevUnit = unit;
                    final int dotIndex = StringsKt__StringsKt.indexOf$default(component, '.', 0, false, 6, null);
                    if (unit == DurationUnit.SECONDS && dotIndex > 0) {
                        final String object2 = component;
                        final int beginIndex = 0;
                        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type java.lang.String");
                        final String substring2 = object2.substring(beginIndex, dotIndex);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        final String whole = substring2;
                        final long plus-LRDsOJo;
                        result = (plus-LRDsOJo = Duration.plus-LRDsOJo(result, toDuration(parseOverLongIsoComponent(whole), unit)));
                        final String object3 = component;
                        Intrinsics.checkNotNull(object3, "null cannot be cast to non-null type java.lang.String");
                        final String substring3 = object3.substring(dotIndex);
                        Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                        result = Duration.plus-LRDsOJo(plus-LRDsOJo, toDuration(Double.parseDouble(substring3), unit));
                    }
                    else {
                        result = Duration.plus-LRDsOJo(result, toDuration(parseOverLongIsoComponent(component), unit));
                    }
                }
            }
        }
        else {
            if (strictIso) {
                throw new IllegalArgumentException();
            }
            if (StringsKt__StringsJVMKt.regionMatches(value, index, infinityString, 0, Math.max(length - index, infinityString.length()), true)) {
                result = Duration.Companion.getINFINITE-UwyO8pc();
            }
            else {
                DurationUnit prevUnit2 = null;
                boolean afterFirst = false;
                boolean allowSpaces = !hasSign;
                if (hasSign && value.charAt(index) == '(' && StringsKt___StringsKt.last(value) == ')') {
                    allowSpaces = true;
                    if (++index == --length) {
                        throw new IllegalArgumentException("No components");
                    }
                }
                while (index < length) {
                    if (afterFirst && allowSpaces) {
                        final String $this$skipWhile$iv = value;
                        final int $i$f$skipWhile2 = 0;
                        int i$iv;
                        for (i$iv = index; i$iv < $this$skipWhile$iv.length(); ++i$iv) {
                            final char it3 = $this$skipWhile$iv.charAt(i$iv);
                            final int n3 = 0;
                            if (it3 != ' ') {
                                break;
                            }
                        }
                        index = i$iv;
                    }
                    afterFirst = true;
                    final String $this$substringWhile$iv = value;
                    final int $i$f$substringWhile = 0;
                    final String object4 = $this$substringWhile$iv;
                    final String $this$skipWhile$iv$iv = $this$substringWhile$iv;
                    final int $i$f$skipWhile = 0;
                    int i$iv$iv;
                    for (i$iv$iv = index; i$iv$iv < $this$skipWhile$iv$iv.length(); ++i$iv$iv) {
                        final char it = $this$skipWhile$iv$iv.charAt(i$iv$iv);
                        final int n4 = 0;
                        if (('0' > it || it >= ':') && it != '.') {
                            break;
                        }
                    }
                    final int endIndex2 = i$iv$iv;
                    Intrinsics.checkNotNull(object4, "null cannot be cast to non-null type java.lang.String");
                    final String substring4 = object4.substring(index, endIndex2);
                    Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
                    final String component = substring4;
                    if (component.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    index += component.length();
                    final String $this$substringWhile$iv2 = value;
                    final int $i$f$substringWhile2 = 0;
                    final String object5 = $this$substringWhile$iv2;
                    final String $this$skipWhile$iv$iv2 = $this$substringWhile$iv2;
                    final int $i$f$skipWhile3 = 0;
                    int i$iv$iv2;
                    for (i$iv$iv2 = index; i$iv$iv2 < $this$skipWhile$iv$iv2.length(); ++i$iv$iv2) {
                        final char it4 = $this$skipWhile$iv$iv2.charAt(i$iv$iv2);
                        final int n5 = 0;
                        if ('a' > it4 || it4 >= '{') {
                            break;
                        }
                    }
                    final int endIndex3 = i$iv$iv2;
                    Intrinsics.checkNotNull(object5, "null cannot be cast to non-null type java.lang.String");
                    final String substring5 = object5.substring(index, endIndex3);
                    Intrinsics.checkNotNullExpressionValue(substring5, "substring(...)");
                    final String unitName = substring5;
                    index += unitName.length();
                    final DurationUnit unit = DurationUnitKt__DurationUnitKt.durationUnitByShortName(unitName);
                    if (prevUnit2 != null && prevUnit2.compareTo((DurationUnit)unit) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    prevUnit2 = unit;
                    final int dotIndex = StringsKt__StringsKt.indexOf$default(component, '.', 0, false, 6, null);
                    if (dotIndex > 0) {
                        final String object6 = component;
                        final int beginIndex2 = 0;
                        Intrinsics.checkNotNull(object6, "null cannot be cast to non-null type java.lang.String");
                        final String substring6 = object6.substring(beginIndex2, dotIndex);
                        Intrinsics.checkNotNullExpressionValue(substring6, "substring(...)");
                        final String whole = substring6;
                        final long plus-LRDsOJo2;
                        result = (plus-LRDsOJo2 = Duration.plus-LRDsOJo(result, toDuration(Long.parseLong(whole), unit)));
                        final String object7 = component;
                        Intrinsics.checkNotNull(object7, "null cannot be cast to non-null type java.lang.String");
                        final String substring7 = object7.substring(dotIndex);
                        Intrinsics.checkNotNullExpressionValue(substring7, "substring(...)");
                        result = Duration.plus-LRDsOJo(plus-LRDsOJo2, toDuration(Double.parseDouble(substring7), unit));
                        if (index < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                        continue;
                    }
                    else {
                        result = Duration.plus-LRDsOJo(result, toDuration(Long.parseLong(component), unit));
                    }
                }
            }
        }
        return isNegative ? Duration.unaryMinus-UwyO8pc(result) : result;
    }
    
    private static final long parseOverLongIsoComponent(final String value) {
        final int length = value.length();
        int startIndex = 0;
        if (length > 0 && StringsKt__StringsKt.contains$default("+-", value.charAt(0), false, 2, null)) {
            ++startIndex;
        }
        if (length - startIndex > 16) {
            final Iterable $this$all$iv = new IntRange(startIndex, StringsKt__StringsKt.getLastIndex(value));
            final int $i$f$all = 0;
            boolean b = false;
            Label_0161: {
                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                    b = true;
                }
                else {
                    final Iterator iterator = $this$all$iv.iterator();
                    while (iterator.hasNext()) {
                        final int it;
                        final int element$iv = it = ((IntIterator)iterator).nextInt();
                        final int n = 0;
                        final char char1 = value.charAt(it);
                        if ('0' > char1 || char1 >= ':') {
                            b = false;
                            break Label_0161;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                return (value.charAt(0) == '-') ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
        }
        return StringsKt__StringsJVMKt.startsWith$default(value, "+", false, 2, null) ? Long.parseLong(StringsKt___StringsKt.drop(value, 1)) : Long.parseLong(value);
    }
    
    private static final String substringWhile(final String $this$substringWhile, final int startIndex, final Function1<? super Character, Boolean> predicate) {
        final int $i$f$substringWhile = 0;
        final String $this$skipWhile$iv = $this$substringWhile;
        final int $i$f$skipWhile = 0;
        int i$iv;
        for (i$iv = startIndex; i$iv < $this$skipWhile$iv.length() && predicate.invoke($this$skipWhile$iv.charAt(i$iv)); ++i$iv) {}
        final int endIndex = i$iv;
        Intrinsics.checkNotNull($this$substringWhile, "null cannot be cast to non-null type java.lang.String");
        final String substring = $this$substringWhile.substring(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
    
    private static final int skipWhile(final String $this$skipWhile, final int startIndex, final Function1<? super Character, Boolean> predicate) {
        final int $i$f$skipWhile = 0;
        int i;
        for (i = startIndex; i < $this$skipWhile.length() && predicate.invoke($this$skipWhile.charAt(i)); ++i) {}
        return i;
    }
    
    private static final long nanosToMillis(final long nanos) {
        return nanos / 1000000;
    }
    
    private static final long millisToNanos(final long millis) {
        return millis * 1000000;
    }
    
    private static final long durationOfNanos(final long normalNanos) {
        return Duration.constructor-impl(normalNanos << 1);
    }
    
    private static final long durationOfMillis(final long normalMillis) {
        return Duration.constructor-impl((normalMillis << 1) + 1L);
    }
    
    private static final long durationOf(final long normalValue, final int unitDiscriminator) {
        return Duration.constructor-impl((normalValue << 1) + unitDiscriminator);
    }
    
    private static final long durationOfNanosNormalized(final long nanos) {
        return (-4611686018426999999L <= nanos && nanos < 4611686018427000000L) ? durationOfNanos(nanos) : durationOfMillis(nanosToMillis(nanos));
    }
    
    private static final long durationOfMillisNormalized(final long millis) {
        return (-4611686018426L <= millis && millis < 4611686018427L) ? durationOfNanos(millisToNanos(millis)) : durationOfMillis(RangesKt___RangesKt.coerceIn(millis, -4611686018427387903L, 4611686018427387903L));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Locale;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ncapitalizeDecapitalize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 capitalizeDecapitalize.kt\norg/jetbrains/kotlin/util/capitalizeDecapitalize/CapitalizeDecapitalizeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,147:1\n1#2:148\n295#3,2:149\n295#3,2:151\n774#3:153\n865#3,2:154\n1872#3,3:156\n*S KotlinDebug\n*F\n+ 1 capitalizeDecapitalize.kt\norg/jetbrains/kotlin/util/capitalizeDecapitalize/CapitalizeDecapitalizeKt\n*L\n34#1:149,2\n57#1:151,2\n72#1:153\n72#1:154,2\n78#1:156,3\n*E\n" })
public final class CapitalizeDecapitalizeKt
{
    @NotNull
    public static final String decapitalizeSmartForCompiler(@NotNull final String $this$decapitalizeSmartForCompiler, final boolean asciiOnly) {
        Intrinsics.checkNotNullParameter($this$decapitalizeSmartForCompiler, "<this>");
        if ($this$decapitalizeSmartForCompiler.length() == 0 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 0, asciiOnly)) {
            return $this$decapitalizeSmartForCompiler;
        }
        if ($this$decapitalizeSmartForCompiler.length() == 1 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 1, asciiOnly)) {
            String s;
            if (asciiOnly) {
                s = decapitalizeAsciiOnly($this$decapitalizeSmartForCompiler);
            }
            else if ($this$decapitalizeSmartForCompiler.length() > 0) {
                final char p0 = $this$decapitalizeSmartForCompiler.charAt(0);
                final int n = 0;
                final char lowerCase = Character.toLowerCase(p0);
                final String substring = $this$decapitalizeSmartForCompiler.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                s = lowerCase + substring;
            }
            else {
                s = $this$decapitalizeSmartForCompiler;
            }
            return s;
        }
        final Iterable $this$firstOrNull$iv = StringsKt__StringsKt.getIndices($this$decapitalizeSmartForCompiler);
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final int it = ((Number)element$iv).intValue();
                final int n2 = 0;
                if (!isUpperCaseCharAt($this$decapitalizeSmartForCompiler, it, asciiOnly)) {
                    final Object o = element$iv;
                    final Integer n3 = (Integer)o;
                    if (n3 != null) {
                        final int secondWordStart = n3 - 1;
                        final StringBuilder sb = new StringBuilder();
                        final String substring2 = $this$decapitalizeSmartForCompiler.substring(0, secondWordStart);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        final StringBuilder append = sb.append(toLowerCase(substring2, asciiOnly));
                        final String substring3 = $this$decapitalizeSmartForCompiler.substring(secondWordStart);
                        Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                        return append.append(substring3).toString();
                    }
                    return toLowerCase($this$decapitalizeSmartForCompiler, asciiOnly);
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    private static final boolean isUpperCaseCharAt(final String $this$isUpperCaseCharAt, final int index, final boolean asciiOnly) {
        final char c = $this$isUpperCaseCharAt.charAt(index);
        return asciiOnly ? ('A' <= c && c < '[') : Character.isUpperCase(c);
    }
    
    private static final String toLowerCase(final String string, final boolean asciiOnly) {
        String s;
        if (asciiOnly) {
            s = toLowerCaseAsciiOnly(string);
        }
        else {
            Intrinsics.checkNotNullExpressionValue(s = string.toLowerCase(Locale.ROOT), "toLowerCase(...)");
        }
        return s;
    }
    
    @NotNull
    public static final String capitalizeAsciiOnly(@NotNull final String $this$capitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$capitalizeAsciiOnly, "<this>");
        if ($this$capitalizeAsciiOnly.length() == 0) {
            return $this$capitalizeAsciiOnly;
        }
        final char c = $this$capitalizeAsciiOnly.charAt(0);
        String string;
        if ('a' <= c && c < '{') {
            final StringBuilder $this$capitalizeAsciiOnly_u24lambda_u244;
            final StringBuilder sb = $this$capitalizeAsciiOnly_u24lambda_u244 = new StringBuilder($this$capitalizeAsciiOnly.length());
            final int n = 0;
            $this$capitalizeAsciiOnly_u24lambda_u244.append(Character.toUpperCase(c));
            $this$capitalizeAsciiOnly_u24lambda_u244.append($this$capitalizeAsciiOnly, 1, $this$capitalizeAsciiOnly.length());
            Intrinsics.checkNotNullExpressionValue(string = sb.toString(), "toString(...)");
        }
        else {
            string = $this$capitalizeAsciiOnly;
        }
        return string;
    }
    
    @NotNull
    public static final String decapitalizeAsciiOnly(@NotNull final String $this$decapitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$decapitalizeAsciiOnly, "<this>");
        if ($this$decapitalizeAsciiOnly.length() == 0) {
            return $this$decapitalizeAsciiOnly;
        }
        final char c = $this$decapitalizeAsciiOnly.charAt(0);
        String string;
        if ('A' <= c && c < '[') {
            final char lowerCase = Character.toLowerCase(c);
            final String substring = $this$decapitalizeAsciiOnly.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            string = lowerCase + substring;
        }
        else {
            string = $this$decapitalizeAsciiOnly;
        }
        return string;
    }
    
    @NotNull
    public static final String toLowerCaseAsciiOnly(@NotNull final String $this$toLowerCaseAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$toLowerCaseAsciiOnly, "<this>");
        final StringBuilder builder = new StringBuilder($this$toLowerCaseAsciiOnly.length());
        for (int i = 0; i < $this$toLowerCaseAsciiOnly.length(); ++i) {
            final char c = $this$toLowerCaseAsciiOnly.charAt(i);
            builder.append(('A' <= c && c < '[') ? Character.toLowerCase(c) : c);
        }
        final String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

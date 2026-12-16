// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.text;

import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0005H\u0087\b\u001a\u001f\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\tH\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0087\b\u001a\u001d\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0005H\u0087\b\u001a%\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u000e\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002H\u0087\b\u001a-\u0010\f\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0087\b\u001a-\u0010\f\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0087\b\u001a\u0014\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013*\u00060\u0012j\u0002`\u0013H\u0007\u001a\u001d\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0003\u001a\u00020\u0014H\u0087\b\u001a\u001f\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013*\u00060\u0012j\u0002`\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010H\u0087\b\u001a\u0014\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u0002H\u0007\u001a\u001f\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0087\b\u001a\u001f\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0015H\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0016H\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0014H\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\rH\u0087\b\u001a\u001f\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010H\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\tH\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0087\b\u001a\u001d\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0005H\u0087\b\u001a\u001f\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0017H\u0087\b\u001a%\u0010\u0011\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u000e\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002H\u0087\b\u001a\u0014\u0010\u0018\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u0002H\u0007\u001a\u001d\u0010\u0019\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\nH\u0087\b\u001a%\u0010\u001b\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0087\b\u001a%\u0010\u001c\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a%\u0010\u001c\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0005H\u0087\b\u001a5\u0010\u001d\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0087\b\u001a5\u0010\u001d\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0087\b\u001a!\u0010\u001e\u001a\u00020\u001f*\u00060\u0001j\u0002`\u00022\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0014H\u0087\n\u001a-\u0010 \u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0017H\u0087\b\u001a7\u0010!\u001a\u00020\u001f*\u00060\u0001j\u0002`\u00022\u0006\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\nH\u0087\b¨\u0006$" }, d2 = { "append", "Ljava/lang/StringBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "value", "", "", "appendLine", "Ljava/lang/StringBuffer;", "", "", "", "", "appendRange", "", "startIndex", "endIndex", "", "appendln", "Ljava/lang/Appendable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/Appendable;", "", "", "", "", "clear", "deleteAt", "index", "deleteRange", "insert", "insertRange", "set", "", "setRange", "toCharArray", "destination", "destinationOffset", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt")
@SourceDebugExtension({ "SMAP\nStringBuilderJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringBuilderJVM.kt\nkotlin/text/StringsKt__StringBuilderJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,421:1\n1#2:422\n*E\n" })
class StringsKt__StringBuilderJVMKt extends StringsKt__RegexExtensionsKt
{
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder append(final StringBuilder $this$append, final byte value) {
        Intrinsics.checkNotNullParameter($this$append, "<this>");
        final StringBuilder append = $this$append.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder append(final StringBuilder $this$append, final short value) {
        Intrinsics.checkNotNullParameter($this$append, "<this>");
        final StringBuilder append = $this$append.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder insert(final StringBuilder $this$insert, final int index, final byte value) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        final StringBuilder insert = $this$insert.insert(index, value);
        Intrinsics.checkNotNullExpressionValue(insert, "insert(...)");
        return insert;
    }
    
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder insert(final StringBuilder $this$insert, final int index, final short value) {
        Intrinsics.checkNotNullParameter($this$insert, "<this>");
        final StringBuilder insert = $this$insert.insert(index, value);
        Intrinsics.checkNotNullExpressionValue(insert, "insert(...)");
        return insert;
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final StringBuilder clear(@NotNull final StringBuilder $this$clear) {
        Intrinsics.checkNotNullParameter($this$clear, "<this>");
        final StringBuilder $this$clear_u24lambda_u240 = $this$clear;
        final int n = 0;
        $this$clear_u24lambda_u240.setLength();
        return $this$clear;
    }
    
    @InlineOnly
    private static final void set(final StringBuilder $this$set, final int index, final char value) {
        Intrinsics.checkNotNullParameter($this$set, "<this>");
        $this$set.setCharAt();
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder setRange(final StringBuilder $this$setRange, final int startIndex, final int endIndex, final String value) {
        Intrinsics.checkNotNullParameter($this$setRange, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder replace = $this$setRange.replace(startIndex, endIndex, value);
        Intrinsics.checkNotNullExpressionValue(replace, "replace(...)");
        return replace;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder deleteAt(final StringBuilder $this$deleteAt, final int index) {
        Intrinsics.checkNotNullParameter($this$deleteAt, "<this>");
        final StringBuilder deleteChar = $this$deleteAt.deleteCharAt(index);
        Intrinsics.checkNotNullExpressionValue(deleteChar, "deleteCharAt(...)");
        return deleteChar;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder deleteRange(final StringBuilder $this$deleteRange, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$deleteRange, "<this>");
        final StringBuilder delete = $this$deleteRange.delete(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(delete, "delete(...)");
        return delete;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final void toCharArray(final StringBuilder $this$toCharArray, final char[] destination, final int destinationOffset, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$toCharArray, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        $this$toCharArray.getChars();
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendRange(final StringBuilder $this$appendRange, final char[] value, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$appendRange, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder append = $this$appendRange.append(value, startIndex, endIndex - startIndex);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendRange(final StringBuilder $this$appendRange, final CharSequence value, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$appendRange, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder append = $this$appendRange.append(value, startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder insertRange(final StringBuilder $this$insertRange, final int index, final char[] value, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$insertRange, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder insert = $this$insertRange.insert(index, value, startIndex, endIndex - startIndex);
        Intrinsics.checkNotNullExpressionValue(insert, "insert(...)");
        return insert;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder insertRange(final StringBuilder $this$insertRange, final int index, final CharSequence value, final int startIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$insertRange, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder insert = $this$insertRange.insert(index, value, startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(insert, "insert(...)");
        return insert;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final StringBuffer value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final StringBuilder value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append((CharSequence)value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final int value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final short value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final byte value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final long value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final float value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder appendLine(final StringBuilder $this$appendLine, final double value) {
        Intrinsics.checkNotNullParameter($this$appendLine, "<this>");
        final StringBuilder append = $this$appendLine.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine()", imports = {}), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final Appendable appendln(@NotNull final Appendable $this$appendln) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final Appendable append = $this$appendln.append(SystemProperties.LINE_SEPARATOR);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final Appendable appendln(final Appendable $this$appendln, final CharSequence value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final Appendable append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final Appendable appendln(final Appendable $this$appendln, final char value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final Appendable append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine()", imports = {}), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final StringBuilder appendln(@NotNull final StringBuilder $this$appendln) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(SystemProperties.LINE_SEPARATOR);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return append;
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final StringBuffer value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final CharSequence value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final String value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final Object value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final StringBuilder value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append((CharSequence)value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final char[] value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final char value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final boolean value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final int value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final short value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final byte value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final long value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final float value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}), level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final StringBuilder appendln(final StringBuilder $this$appendln, final double value) {
        Intrinsics.checkNotNullParameter($this$appendln, "<this>");
        final StringBuilder append = $this$appendln.append(value);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        return appendln(append);
    }
    
    public StringsKt__StringBuilderJVMKt() {
    }
}

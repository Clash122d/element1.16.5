// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nRenderingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,78:1\n1088#2,2:79\n*S KotlinDebug\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n*L\n30#1:79,2\n*E\n" })
public final class RenderingUtilsKt
{
    @NotNull
    public static final String render(@NotNull final Name $this$render) {
        Intrinsics.checkNotNullParameter($this$render, "<this>");
        String s;
        if (shouldBeEscaped($this$render)) {
            final StringBuilder sb = new StringBuilder();
            final char c = '`';
            final String string = $this$render.asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            s = sb.append(c + string).append('`').toString();
        }
        else {
            Intrinsics.checkNotNullExpressionValue(s = $this$render.asString(), "asString(...)");
        }
        return s;
    }
    
    private static final boolean shouldBeEscaped(final Name $this$shouldBeEscaped) {
        final String string2 = $this$shouldBeEscaped.asString();
        Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
        final String string = string2;
        if (!KeywordStringsGenerated.KEYWORDS.contains(string)) {
            final CharSequence $this$any$iv = string;
            final int $i$f$any = 0;
            int i = 0;
            while (true) {
                while (i < $this$any$iv.length()) {
                    final char it;
                    final char element$iv = it = $this$any$iv.charAt(i);
                    final int n = 0;
                    if (!Character.isLetterOrDigit(it) && it != '_') {
                        final boolean b = true;
                        if (b || string.length() == 0 || !Character.isJavaIdentifierStart(string.codePointAt(0))) {
                            return true;
                        }
                        return false;
                    }
                    else {
                        ++i;
                    }
                }
                final boolean b = false;
                continue;
            }
        }
        return true;
    }
    
    @NotNull
    public static final String render(@NotNull final FqNameUnsafe $this$render) {
        Intrinsics.checkNotNullParameter($this$render, "<this>");
        final List<Name> pathSegments = $this$render.pathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "pathSegments(...)");
        return renderFqName(pathSegments);
    }
    
    @NotNull
    public static final String renderFqName(@NotNull final List<Name> pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        final StringBuilder $this$renderFqName_u24lambda_u241;
        final StringBuilder sb = $this$renderFqName_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        for (final Name element : pathSegments) {
            if ($this$renderFqName_u24lambda_u241.length() > 0) {
                $this$renderFqName_u24lambda_u241.append(".");
            }
            $this$renderFqName_u24lambda_u241.append(render(element));
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @Nullable
    public static final String replacePrefixesInTypeRepresentations(@NotNull final String lowerRendered, @NotNull final String lowerPrefix, @NotNull final String upperRendered, @NotNull final String upperPrefix, @NotNull final String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (StringsKt__StringsJVMKt.startsWith$default(lowerRendered, lowerPrefix, false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(upperRendered, upperPrefix, false, 2, null)) {
            final String substring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            final String lowerWithoutPrefix = substring;
            final String substring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            final String upperWithoutPrefix = substring2;
            final String flexibleCollectionName = foldedPrefix + lowerWithoutPrefix;
            if (Intrinsics.areEqual(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName;
            }
            if (typeStringsDifferOnlyInNullability(lowerWithoutPrefix, upperWithoutPrefix)) {
                return flexibleCollectionName + '!';
            }
        }
        return null;
    }
    
    public static final boolean typeStringsDifferOnlyInNullability(@NotNull final String lower, @NotNull final String upper) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        return Intrinsics.areEqual(lower, StringsKt__StringsJVMKt.replace$default(upper, "?", "", false, 4, null)) || (StringsKt__StringsJVMKt.endsWith$default(upper, "?", false, 2, null) && Intrinsics.areEqual(lower + '?', upper)) || Intrinsics.areEqual('(' + lower + ")?", upper);
    }
}

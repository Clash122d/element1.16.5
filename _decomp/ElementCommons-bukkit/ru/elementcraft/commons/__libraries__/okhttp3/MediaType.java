// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import java.util.regex.Matcher;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.Nullable;
import java.nio.charset.Charset;
import kotlin.jvm.JvmName;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0015J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "", "mediaType", "", "type", "subtype", "parameterNamesAndValues", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "[Ljava/lang/String;", "()Ljava/lang/String;", "charset", "Ljava/nio/charset/Charset;", "defaultValue", "equals", "", "other", "hashCode", "", "parameter", "name", "-deprecated_subtype", "toString", "-deprecated_type", "Companion", "okhttp" })
public final class MediaType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String mediaType;
    @NotNull
    private final String type;
    @NotNull
    private final String subtype;
    @NotNull
    private final String[] parameterNamesAndValues;
    @NotNull
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";
    @NotNull
    private static final String QUOTED = "\"([^\"]*)\"";
    private static final Pattern TYPE_SUBTYPE;
    private static final Pattern PARAMETER;
    
    private MediaType(final String mediaType, final String type, final String subtype, final String[] parameterNamesAndValues) {
        this.mediaType = mediaType;
        this.type = type;
        this.subtype = subtype;
        this.parameterNamesAndValues = parameterNamesAndValues;
    }
    
    @JvmName(name = "type")
    @NotNull
    public final String type() {
        return this.type;
    }
    
    @JvmName(name = "subtype")
    @NotNull
    public final String subtype() {
        return this.subtype;
    }
    
    @JvmOverloads
    @Nullable
    public final Charset charset(@Nullable final Charset defaultValue) {
        final String parameter = this.parameter("charset");
        if (parameter == null) {
            return defaultValue;
        }
        final String charset = parameter;
        Charset forName;
        try {
            forName = Charset.forName(charset);
        }
        catch (final IllegalArgumentException _) {
            forName = defaultValue;
        }
        return forName;
    }
    
    public static /* synthetic */ Charset charset$default(final MediaType mediaType, Charset defaultValue, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            defaultValue = null;
        }
        return mediaType.charset(defaultValue);
    }
    
    @Nullable
    public final String parameter(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final int end = this.parameterNamesAndValues.length - 1;
        int i = 0;
        final int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, end, 2);
        if (i <= progressionLastElement) {
            while (!StringsKt__StringsJVMKt.equals(this.parameterNamesAndValues[i], name, true)) {
                if (i == progressionLastElement) {
                    return null;
                }
                i += 2;
            }
            return this.parameterNamesAndValues[i + 1];
        }
        return null;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "type", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_type")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_type() {
        return this.type;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "subtype", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_subtype")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_subtype() {
        return this.subtype;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.mediaType;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof MediaType && Intrinsics.areEqual(((MediaType)other).mediaType, this.mediaType);
    }
    
    @Override
    public int hashCode() {
        return this.mediaType.hashCode();
    }
    
    @JvmOverloads
    @Nullable
    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    public static final MediaType get(@NotNull final String $this$get) {
        return MediaType.Companion.get($this$get);
    }
    
    @JvmStatic
    @JvmName(name = "parse")
    @Nullable
    public static final MediaType parse(@NotNull final String $this$parse) {
        return MediaType.Companion.parse($this$parse);
    }
    
    public static final /* synthetic */ Pattern access$getTYPE_SUBTYPE$cp() {
        return MediaType.TYPE_SUBTYPE;
    }
    
    public static final /* synthetic */ Pattern access$getPARAMETER$cp() {
        return MediaType.PARAMETER;
    }
    
    static {
        Companion = new Companion(null);
        TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
        PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u000fJ\u0011\u0010\u0010\u001a\u00020\u000b*\u00020\u0007H\u0007¢\u0006\u0002\b\nJ\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u0007H\u0007¢\u0006\u0002\b\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType$Companion;", "", "()V", "PARAMETER", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "QUOTED", "", "TOKEN", "TYPE_SUBTYPE", "get", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "mediaType", "-deprecated_get", "parse", "-deprecated_parse", "toMediaType", "toMediaTypeOrNull", "okhttp" })
    @SourceDebugExtension({ "SMAP\nMediaType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaType.kt\nokhttp3/MediaType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,181:1\n1#2:182\n37#3,2:183\n*S KotlinDebug\n*F\n+ 1 MediaType.kt\nokhttp3/MediaType$Companion\n*L\n148#1:183,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        public final MediaType get(@NotNull final String $this$toMediaType) {
            Intrinsics.checkNotNullParameter($this$toMediaType, "<this>");
            final Matcher typeSubtype = MediaType.access$getTYPE_SUBTYPE$cp().matcher($this$toMediaType);
            if (!typeSubtype.lookingAt()) {
                final int n = 0;
                throw new IllegalArgumentException(("No subtype found for: \"" + $this$toMediaType + '\"').toString());
            }
            final String group = typeSubtype.group(1);
            Intrinsics.checkNotNullExpressionValue(group, "typeSubtype.group(1)");
            final String s2 = group;
            final Locale us = Locale.US;
            Intrinsics.checkNotNullExpressionValue(us, "US");
            final String lowerCase = s2.toLowerCase(us);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            final String type = lowerCase;
            final String group2 = typeSubtype.group(2);
            Intrinsics.checkNotNullExpressionValue(group2, "typeSubtype.group(2)");
            final String s3 = group2;
            final Locale us2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(us2, "US");
            final String lowerCase2 = s3.toLowerCase(us2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            final String subtype = lowerCase2;
            final List parameterNamesAndValues = new ArrayList();
            Matcher parameter;
            int s;
            int n2;
            StringBuilder append;
            String substring;
            String name;
            String token;
            String s4;
            String value;
            for (parameter = MediaType.access$getPARAMETER$cp().matcher($this$toMediaType), s = 0, s = typeSubtype.end(); s < $this$toMediaType.length(); s = parameter.end()) {
                parameter.region(s, $this$toMediaType.length());
                if (!parameter.lookingAt()) {
                    n2 = 0;
                    append = new StringBuilder().append("Parameter is not formatted correctly: \"");
                    substring = $this$toMediaType.substring(s);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                    throw new IllegalArgumentException(append.append(substring).append("\" for: \"").append($this$toMediaType).append('\"').toString().toString());
                }
                name = parameter.group(1);
                if (name != null) {
                    token = parameter.group(2);
                    if (token == null) {
                        s4 = parameter.group(3);
                    }
                    else if (StringsKt__StringsJVMKt.startsWith$default(token, "'", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(token, "'", false, 2, null) && token.length() > 2) {
                        Intrinsics.checkNotNullExpressionValue(s4 = token.substring(1, token.length() - 1), "this as java.lang.String\u2026ing(startIndex, endIndex)");
                    }
                    else {
                        s4 = token;
                    }
                    value = s4;
                    parameterNamesAndValues.add(name);
                    parameterNamesAndValues.add(value);
                }
            }
            final String type2 = type;
            final String subtype2 = subtype;
            final Collection $this$toTypedArray$iv = parameterNamesAndValues;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            return new MediaType($this$toMediaType, type2, subtype2, thisCollection$iv.toArray(new String[0]), null);
        }
        
        @JvmStatic
        @JvmName(name = "parse")
        @Nullable
        public final MediaType parse(@NotNull final String $this$toMediaTypeOrNull) {
            Intrinsics.checkNotNullParameter($this$toMediaTypeOrNull, "<this>");
            MediaType value;
            try {
                value = this.get($this$toMediaTypeOrNull);
            }
            catch (final IllegalArgumentException _) {
                value = null;
            }
            return value;
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "mediaType.toMediaType()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.MediaType.Companion.toMediaType" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_get")
        @NotNull
        @java.lang.Deprecated
        public final MediaType -deprecated_get(@NotNull final String mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            return this.get(mediaType);
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "mediaType.toMediaTypeOrNull()", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.MediaType.Companion.toMediaTypeOrNull" }), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_parse")
        @Nullable
        @java.lang.Deprecated
        public final MediaType -deprecated_parse(@NotNull final String mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            return this.parse(mediaType);
        }
    }
}

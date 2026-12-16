// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001Bµ\u0001\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u00107\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010 \u001a\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010 \u001a\u0004\b,\u0010\u001aR\u001c\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010 \u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010 \u001a\u0004\b0\u0010\u001aR,\u0010\u0015\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00168\u0006@GX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b2\u0010 \u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068" }, d2 = { "Lkotlinx/serialization/json/JsonConfiguration;", "", "encodeDefaults", "", "ignoreUnknownKeys", "isLenient", "allowStructuredMapKeys", "prettyPrint", "explicitNulls", "prettyPrintIndent", "", "coerceInputValues", "useArrayPolymorphism", "classDiscriminator", "allowSpecialFloatingPointValues", "useAlternativeNames", "namingStrategy", "Lkotlinx/serialization/json/JsonNamingStrategy;", "decodeEnumsCaseInsensitive", "allowTrailingComma", "allowComments", "classDiscriminatorMode", "Lkotlinx/serialization/json/ClassDiscriminatorMode;", "<init>", "(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZLkotlinx/serialization/json/JsonNamingStrategy;ZZZLkotlinx/serialization/json/ClassDiscriminatorMode;)V", "getEncodeDefaults", "()Z", "getIgnoreUnknownKeys", "getAllowStructuredMapKeys", "getPrettyPrint", "getExplicitNulls", "getPrettyPrintIndent$annotations", "()V", "getPrettyPrintIndent", "()Ljava/lang/String;", "getCoerceInputValues", "getUseArrayPolymorphism", "getClassDiscriminator", "getAllowSpecialFloatingPointValues", "getUseAlternativeNames", "getNamingStrategy$annotations", "getNamingStrategy", "()Lkotlinx/serialization/json/JsonNamingStrategy;", "getDecodeEnumsCaseInsensitive$annotations", "getDecodeEnumsCaseInsensitive", "getAllowTrailingComma$annotations", "getAllowTrailingComma", "getAllowComments$annotations", "getAllowComments", "value", "getClassDiscriminatorMode$annotations", "getClassDiscriminatorMode", "()Lkotlinx/serialization/json/ClassDiscriminatorMode;", "setClassDiscriminatorMode", "(Lkotlinx/serialization/json/ClassDiscriminatorMode;)V", "toString", "kotlinx-serialization-json" })
public final class JsonConfiguration
{
    private final boolean encodeDefaults;
    private final boolean ignoreUnknownKeys;
    private final boolean isLenient;
    private final boolean allowStructuredMapKeys;
    private final boolean prettyPrint;
    private final boolean explicitNulls;
    @NotNull
    private final String prettyPrintIndent;
    private final boolean coerceInputValues;
    private final boolean useArrayPolymorphism;
    @NotNull
    private final String classDiscriminator;
    private final boolean allowSpecialFloatingPointValues;
    private final boolean useAlternativeNames;
    @Nullable
    private final JsonNamingStrategy namingStrategy;
    private final boolean decodeEnumsCaseInsensitive;
    private final boolean allowTrailingComma;
    private final boolean allowComments;
    @NotNull
    private ClassDiscriminatorMode classDiscriminatorMode;
    
    public JsonConfiguration(final boolean encodeDefaults, final boolean ignoreUnknownKeys, final boolean isLenient, final boolean allowStructuredMapKeys, final boolean prettyPrint, final boolean explicitNulls, @NotNull final String prettyPrintIndent, final boolean coerceInputValues, final boolean useArrayPolymorphism, @NotNull final String classDiscriminator, final boolean allowSpecialFloatingPointValues, final boolean useAlternativeNames, @Nullable final JsonNamingStrategy namingStrategy, final boolean decodeEnumsCaseInsensitive, final boolean allowTrailingComma, final boolean allowComments, @NotNull final ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.encodeDefaults = encodeDefaults;
        this.ignoreUnknownKeys = ignoreUnknownKeys;
        this.isLenient = isLenient;
        this.allowStructuredMapKeys = allowStructuredMapKeys;
        this.prettyPrint = prettyPrint;
        this.explicitNulls = explicitNulls;
        this.prettyPrintIndent = prettyPrintIndent;
        this.coerceInputValues = coerceInputValues;
        this.useArrayPolymorphism = useArrayPolymorphism;
        this.classDiscriminator = classDiscriminator;
        this.allowSpecialFloatingPointValues = allowSpecialFloatingPointValues;
        this.useAlternativeNames = useAlternativeNames;
        this.namingStrategy = namingStrategy;
        this.decodeEnumsCaseInsensitive = decodeEnumsCaseInsensitive;
        this.allowTrailingComma = allowTrailingComma;
        this.allowComments = allowComments;
        this.classDiscriminatorMode = classDiscriminatorMode;
    }
    
    public final boolean getEncodeDefaults() {
        return this.encodeDefaults;
    }
    
    public final boolean getIgnoreUnknownKeys() {
        return this.ignoreUnknownKeys;
    }
    
    public final boolean isLenient() {
        return this.isLenient;
    }
    
    public final boolean getAllowStructuredMapKeys() {
        return this.allowStructuredMapKeys;
    }
    
    public final boolean getPrettyPrint() {
        return this.prettyPrint;
    }
    
    public final boolean getExplicitNulls() {
        return this.explicitNulls;
    }
    
    @NotNull
    public final String getPrettyPrintIndent() {
        return this.prettyPrintIndent;
    }
    
    public final boolean getCoerceInputValues() {
        return this.coerceInputValues;
    }
    
    public final boolean getUseArrayPolymorphism() {
        return this.useArrayPolymorphism;
    }
    
    @NotNull
    public final String getClassDiscriminator() {
        return this.classDiscriminator;
    }
    
    public final boolean getAllowSpecialFloatingPointValues() {
        return this.allowSpecialFloatingPointValues;
    }
    
    public final boolean getUseAlternativeNames() {
        return this.useAlternativeNames;
    }
    
    @Nullable
    public final JsonNamingStrategy getNamingStrategy() {
        return this.namingStrategy;
    }
    
    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.decodeEnumsCaseInsensitive;
    }
    
    public final boolean getAllowTrailingComma() {
        return this.allowTrailingComma;
    }
    
    public final boolean getAllowComments() {
        return this.allowComments;
    }
    
    @NotNull
    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.classDiscriminatorMode;
    }
    
    @Deprecated(message = "JsonConfiguration is not meant to be mutable, and will be made read-only in a future release. The `Json(from = ...) {}` copy builder should be used instead.", level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public final void setClassDiscriminatorMode(@NotNull final ClassDiscriminatorMode <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.classDiscriminatorMode = <set-?>;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("JsonConfiguration(encodeDefaults=").append(this.encodeDefaults).append(", ignoreUnknownKeys=").append(this.ignoreUnknownKeys).append(", isLenient=").append(this.isLenient).append(", allowStructuredMapKeys=").append(this.allowStructuredMapKeys).append(", prettyPrint=").append(this.prettyPrint).append(", explicitNulls=").append(this.explicitNulls).append(", prettyPrintIndent='").append(this.prettyPrintIndent).append("', coerceInputValues=").append(this.coerceInputValues).append(", useArrayPolymorphism=").append(this.useArrayPolymorphism).append(", classDiscriminator='").append(this.classDiscriminator).append("', allowSpecialFloatingPointValues=").append(this.allowSpecialFloatingPointValues).append(", useAlternativeNames=");
        sb.append(this.useAlternativeNames).append(", namingStrategy=").append(this.namingStrategy).append(", decodeEnumsCaseInsensitive=").append(this.decodeEnumsCaseInsensitive).append(", allowTrailingComma=").append(this.allowTrailingComma).append(", allowComments=").append(this.allowComments).append(", classDiscriminatorMode=").append(this.classDiscriminatorMode).append(')');
        return sb.toString();
    }
    
    public JsonConfiguration() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null);
    }
}

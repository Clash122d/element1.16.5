// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlinx.serialization.json.internal.SuppressAnimalSniffer;
import kotlinx.serialization.json.internal.StringOpsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016" }, d2 = { "Lkotlinx/serialization/json/JsonLiteral;", "Lkotlinx/serialization/json/JsonPrimitive;", "body", "", "isString", "", "coerceToInlineType", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "<init>", "(Ljava/lang/Object;ZLkotlinx/serialization/descriptors/SerialDescriptor;)V", "()Z", "getCoerceToInlineType$kotlinx_serialization_json", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "content", "", "getContent", "()Ljava/lang/String;", "toString", "equals", "other", "hashCode", "", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJsonElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonLiteral\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n" })
public final class JsonLiteral extends JsonPrimitive
{
    private final boolean isString;
    @Nullable
    private final SerialDescriptor coerceToInlineType;
    @NotNull
    private final String content;
    
    public JsonLiteral(@NotNull final Object body, final boolean isString, @Nullable final SerialDescriptor coerceToInlineType) {
        Intrinsics.checkNotNullParameter(body, "body");
        super(null);
        this.isString = isString;
        this.coerceToInlineType = coerceToInlineType;
        this.content = body.toString();
        if (this.coerceToInlineType != null && !this.coerceToInlineType.isInline()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
    
    @Override
    public boolean isString() {
        return this.isString;
    }
    
    @Nullable
    public final SerialDescriptor getCoerceToInlineType$kotlinx_serialization_json() {
        return this.coerceToInlineType;
    }
    
    @NotNull
    @Override
    public String getContent() {
        return this.content;
    }
    
    @NotNull
    @Override
    public String toString() {
        String s;
        if (this.isString()) {
            final StringBuilder $this$toString_u24lambda_u240 = new StringBuilder();
            final int n = 0;
            StringOpsKt.printQuoted($this$toString_u24lambda_u240, this.getContent());
            Intrinsics.checkNotNullExpressionValue(s = $this$toString_u24lambda_u240.toString(), "toString(...)");
        }
        else {
            s = this.getContent();
        }
        return s;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final JsonLiteral jsonLiteral = (JsonLiteral)other;
        return this.isString() == ((JsonLiteral)other).isString() && Intrinsics.areEqual(this.getContent(), ((JsonLiteral)other).getContent());
    }
    
    @SuppressAnimalSniffer
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.isString());
        result = 31 * result + this.getContent().hashCode();
        return result;
    }
}

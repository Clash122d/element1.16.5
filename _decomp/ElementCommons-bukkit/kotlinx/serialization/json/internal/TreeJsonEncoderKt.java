// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a;\u0010\u0010\u001a\u0002H\u0002\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0014\"\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015" }, d2 = { "writeJson", "Lkotlinx/serialization/json/JsonElement;", "T", "json", "Lkotlinx/serialization/json/Json;", "value", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/json/Json;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)Lkotlinx/serialization/json/JsonElement;", "requiresTopLevelTag", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getRequiresTopLevelTag", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "PRIMITIVE_TAG", "", "cast", "serialName", "path", "Lkotlin/Function0;", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/json/JsonElement;", "kotlinx-serialization-json" })
public final class TreeJsonEncoderKt
{
    @NotNull
    public static final String PRIMITIVE_TAG = "primitive";
    
    @JsonFriendModuleApi
    @NotNull
    public static final <T> JsonElement writeJson(@NotNull final Json json, final T value, @NotNull final SerializationStrategy<? super T> serializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        final Ref.ObjectRef result = new Ref.ObjectRef();
        final JsonTreeEncoder encoder = new JsonTreeEncoder(json, TreeJsonEncoderKt::writeJson$lambda$0);
        encoder.encodeSerializableValue(serializer, value);
        JsonElement jsonElement;
        if (result.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
            jsonElement = null;
        }
        else {
            jsonElement = (JsonElement)result.element;
        }
        return jsonElement;
    }
    
    private static final boolean getRequiresTopLevelTag(final SerialDescriptor $this$requiresTopLevelTag) {
        return $this$requiresTopLevelTag.getKind() instanceof PrimitiveKind || $this$requiresTopLevelTag.getKind() == SerialKind.ENUM.INSTANCE;
    }
    
    private static final Unit writeJson$lambda$0(final Ref.ObjectRef $result, final JsonElement it) {
        Intrinsics.checkNotNullParameter($result, "$result");
        Intrinsics.checkNotNullParameter(it, "it");
        $result.element = (T)it;
        return Unit.INSTANCE;
    }
}

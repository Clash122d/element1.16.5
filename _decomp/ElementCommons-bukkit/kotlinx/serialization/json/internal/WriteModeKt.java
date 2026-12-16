// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001aS\u0010\u0005\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u0007*\u0002H\u0006\"\b\b\u0002\u0010\b*\u0002H\u0006*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011" }, d2 = { "switchMode", "Lkotlinx/serialization/json/internal/WriteMode;", "Lkotlinx/serialization/json/Json;", "desc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "selectMapMode", "T", "R1", "R2", "mapDescriptor", "ifMap", "Lkotlin/Function0;", "ifList", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "carrierDescriptor", "module", "Lkotlinx/serialization/modules/SerializersModule;", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nWriteMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n1#1,53:1\n36#1,9:54\n*S KotlinDebug\n*F\n+ 1 WriteMode.kt\nkotlinx/serialization/json/internal/WriteModeKt\n*L\n26#1:54,9\n*E\n" })
public final class WriteModeKt
{
    @NotNull
    public static final WriteMode switchMode(@NotNull final Json $this$switchMode, @NotNull final SerialDescriptor desc) {
        Intrinsics.checkNotNullParameter($this$switchMode, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        final SerialKind kind = desc.getKind();
        WriteMode writeMode;
        if (kind instanceof PolymorphicKind) {
            writeMode = WriteMode.POLY_OBJ;
        }
        else if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE)) {
            writeMode = WriteMode.LIST;
        }
        else if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            final Json $this$selectMapMode$iv = $this$switchMode;
            final int $i$f$selectMapMode = 0;
            final SerialDescriptor keyDescriptor$iv = carrierDescriptor(desc.getElementDescriptor(0), $this$selectMapMode$iv.getSerializersModule());
            final SerialKind keyKind$iv = keyDescriptor$iv.getKind();
            if (keyKind$iv instanceof PrimitiveKind || Intrinsics.areEqual(keyKind$iv, SerialKind.ENUM.INSTANCE)) {
                final int n = 0;
                writeMode = WriteMode.MAP;
            }
            else {
                if (!$this$selectMapMode$iv.getConfiguration().getAllowStructuredMapKeys()) {
                    throw JsonExceptionsKt.InvalidKeyKindException(keyDescriptor$iv);
                }
                final int n2 = 0;
                writeMode = WriteMode.LIST;
            }
        }
        else {
            writeMode = WriteMode.OBJ;
        }
        return writeMode;
    }
    
    public static final <T, R1 extends T, R2 extends T> T selectMapMode(@NotNull final Json $this$selectMapMode, @NotNull final SerialDescriptor mapDescriptor, @NotNull final Function0<? extends R1> ifMap, @NotNull final Function0<? extends R2> ifList) {
        Intrinsics.checkNotNullParameter($this$selectMapMode, "<this>");
        Intrinsics.checkNotNullParameter(mapDescriptor, "mapDescriptor");
        Intrinsics.checkNotNullParameter(ifMap, "ifMap");
        Intrinsics.checkNotNullParameter(ifList, "ifList");
        final int $i$f$selectMapMode = 0;
        final SerialDescriptor keyDescriptor = carrierDescriptor(mapDescriptor.getElementDescriptor(0), $this$selectMapMode.getSerializersModule());
        final SerialKind keyKind = keyDescriptor.getKind();
        T t;
        if (keyKind instanceof PrimitiveKind || Intrinsics.areEqual(keyKind, SerialKind.ENUM.INSTANCE)) {
            t = (T)ifMap.invoke();
        }
        else {
            if (!$this$selectMapMode.getConfiguration().getAllowStructuredMapKeys()) {
                throw JsonExceptionsKt.InvalidKeyKindException(keyDescriptor);
            }
            t = (T)ifList.invoke();
        }
        return t;
    }
    
    @NotNull
    public static final SerialDescriptor carrierDescriptor(@NotNull final SerialDescriptor $this$carrierDescriptor, @NotNull final SerializersModule module) {
        Intrinsics.checkNotNullParameter($this$carrierDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        SerialDescriptor carrierDescriptor;
        if (Intrinsics.areEqual($this$carrierDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE)) {
            final SerialDescriptor contextualDescriptor = ContextAwareKt.getContextualDescriptor(module, $this$carrierDescriptor);
            if (contextualDescriptor == null || (carrierDescriptor = carrierDescriptor(contextualDescriptor, module)) == null) {
                carrierDescriptor = $this$carrierDescriptor;
            }
        }
        else {
            carrierDescriptor = ($this$carrierDescriptor.isInline() ? carrierDescriptor($this$carrierDescriptor.getElementDescriptor(0), module) : $this$carrierDescriptor);
        }
        return carrierDescriptor;
    }
}

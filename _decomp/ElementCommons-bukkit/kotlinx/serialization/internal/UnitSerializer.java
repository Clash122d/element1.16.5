// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0001J\u0019\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0001R\t\u0010\f\u001a\u00020\rX\u0096\u0005¨\u0006\u000e" }, d2 = { "Lkotlinx/serialization/internal/UnitSerializer;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-serialization-core" })
@PublishedApi
public final class UnitSerializer implements KSerializer<Unit>
{
    @NotNull
    public static final UnitSerializer INSTANCE;
    private final /* synthetic */ ObjectSerializer<Unit> $$delegate_0;
    
    private UnitSerializer() {
        this.$$delegate_0 = new ObjectSerializer<Unit>("kotlin.Unit", Unit.INSTANCE);
    }
    
    @Override
    public void serialize(@NotNull final Encoder encoder, @NotNull final Unit value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.$$delegate_0.serialize(encoder, value);
    }
    
    public void deserialize(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.$$delegate_0.deserialize(decoder);
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.$$delegate_0.getDescriptor();
    }
    
    static {
        INSTANCE = new UnitSerializer();
    }
}

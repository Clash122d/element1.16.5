// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.encoding;

import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;

@ExperimentalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u00020\u00032!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00030\u0005H'¨\u0006\n" }, d2 = { "Lkotlinx/serialization/encoding/ChunkedDecoder;", "", "decodeStringChunked", "", "consumeChunk", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "chunk", "kotlinx-serialization-core" })
public interface ChunkedDecoder
{
    @ExperimentalSerializationApi
    void decodeStringChunked(@NotNull final Function1<? super String, Unit> p0);
}

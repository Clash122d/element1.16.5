// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlin.sequences.Sequence;
import kotlinx.serialization.json.internal.InternalJsonReader;
import kotlinx.serialization.json.internal.JavaStreamSerialReader;
import java.io.InputStream;
import kotlinx.serialization.DeserializationStrategy;
import kotlin.reflect.KType;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.SerializersKt;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.json.internal.JsonStreamsKt;
import kotlinx.serialization.json.internal.InternalJsonWriter;
import kotlinx.serialization.json.internal.JsonToJavaStreamWriter;
import kotlin.jvm.internal.Intrinsics;
import java.io.OutputStream;
import kotlinx.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a*\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0006\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0087\b¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\"\u0010\u000b\u001a\u0002H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0002\u0010\u0010\u001a8\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007\u001a-\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0012\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0087\b¨\u0006\u0015" }, d2 = { "encodeToStream", "", "T", "Lkotlinx/serialization/json/Json;", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "value", "stream", "Ljava/io/OutputStream;", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;Ljava/io/OutputStream;)V", "(Lkotlinx/serialization/json/Json;Ljava/lang/Object;Ljava/io/OutputStream;)V", "decodeFromStream", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "Ljava/io/InputStream;", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/DeserializationStrategy;Ljava/io/InputStream;)Ljava/lang/Object;", "(Lkotlinx/serialization/json/Json;Ljava/io/InputStream;)Ljava/lang/Object;", "decodeToSequence", "Lkotlin/sequences/Sequence;", "format", "Lkotlinx/serialization/json/DecodeSequenceMode;", "kotlinx-serialization-json" })
public final class JvmStreamsKt
{
    @ExperimentalSerializationApi
    public static final <T> void encodeToStream(@NotNull final Json $this$encodeToStream, @NotNull final SerializationStrategy<? super T> serializer, final T value, @NotNull final OutputStream stream) {
        Intrinsics.checkNotNullParameter($this$encodeToStream, "<this>");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(stream, "stream");
        final JsonToJavaStreamWriter writer = new JsonToJavaStreamWriter(stream);
        try {
            JsonStreamsKt.encodeByWriter($this$encodeToStream, writer, serializer, value);
        }
        finally {
            writer.release();
        }
    }
    
    @ExperimentalSerializationApi
    public static final <T> T decodeFromStream(@NotNull final Json $this$decodeFromStream, @NotNull final DeserializationStrategy<? extends T> deserializer, @NotNull final InputStream stream) {
        Intrinsics.checkNotNullParameter($this$decodeFromStream, "<this>");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(stream, "stream");
        final JavaStreamSerialReader reader = new JavaStreamSerialReader(stream);
        try {
            return JsonStreamsKt.decodeByReader($this$decodeFromStream, deserializer, (InternalJsonReader)reader);
        }
        finally {
            reader.release();
        }
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final <T> Sequence<T> decodeToSequence(@NotNull final Json $this$decodeToSequence, @NotNull final InputStream stream, @NotNull final DeserializationStrategy<? extends T> deserializer, @NotNull final DecodeSequenceMode format) {
        Intrinsics.checkNotNullParameter($this$decodeToSequence, "<this>");
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(format, "format");
        return JsonStreamsKt.decodeToSequenceByReader($this$decodeToSequence, (InternalJsonReader)new JavaStreamSerialReader(stream), deserializer, format);
    }
}

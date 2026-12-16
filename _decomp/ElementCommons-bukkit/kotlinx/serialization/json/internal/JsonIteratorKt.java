// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import java.util.Iterator;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00000\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a:\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH\u0000\u001a\u0014\u0010\u000b\u001a\u00020\u0004*\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0002\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\fH\u0002¨\u0006\u0010" }, d2 = { "JsonIterator", "", "T", "mode", "Lkotlinx/serialization/json/DecodeSequenceMode;", "json", "Lkotlinx/serialization/json/Json;", "lexer", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "determineFormat", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "suggested", "tryConsumeStartArray", "", "kotlinx-serialization-json" })
public final class JsonIteratorKt
{
    @NotNull
    public static final <T> Iterator<T> JsonIterator(@NotNull final DecodeSequenceMode mode, @NotNull final Json json, @NotNull final ReaderJsonLexer lexer, @NotNull final DeserializationStrategy<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return switch (WhenMappings.$EnumSwitchMapping$0[determineFormat(lexer, mode).ordinal()]) {
            case 1 -> new JsonIteratorWsSeparated<T>(json, lexer, deserializer);
            case 2 -> new JsonIteratorArrayWrapped<T>(json, lexer, deserializer);
            case 3 -> throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.".toString());
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private static final DecodeSequenceMode determineFormat(final AbstractJsonLexer $this$determineFormat, final DecodeSequenceMode suggested) {
        return switch (WhenMappings.$EnumSwitchMapping$0[suggested.ordinal()]) {
            case 1 -> DecodeSequenceMode.WHITESPACE_SEPARATED;
            case 2 -> {
                if (tryConsumeStartArray($this$determineFormat)) {
                    yield DecodeSequenceMode.ARRAY_WRAPPED;
                }
                AbstractJsonLexer.fail$kotlinx_serialization_json$default($this$determineFormat, (byte)8, false, 2, null);
                throw new KotlinNothingValueException();
            }
            case 3 -> tryConsumeStartArray($this$determineFormat) ? DecodeSequenceMode.ARRAY_WRAPPED : DecodeSequenceMode.WHITESPACE_SEPARATED;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private static final boolean tryConsumeStartArray(final AbstractJsonLexer $this$tryConsumeStartArray) {
        if ($this$tryConsumeStartArray.peekNextToken() == 8) {
            $this$tryConsumeStartArray.consumeNextToken((byte)8);
            return true;
        }
        return false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J3\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00100\u0017H\u0016J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d" }, d2 = { "Lkotlinx/serialization/json/internal/StringJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "source", "", "<init>", "(Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "prefetchOrEof", "", "position", "consumeNextToken", "", "canConsumeValue", "", "skipWhitespaces", "", "expected", "", "consumeKeyString", "consumeStringChunked", "isLenient", "consumeChunk", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "stringChunk", "peekLeadingMatchingValue", "keyToMatch", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nStringJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringJsonLexer.kt\nkotlinx/serialization/json/internal/StringJsonLexer\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n158#2:130\n158#2:131\n158#2:132\n158#2:133\n1863#3,2:134\n*S KotlinDebug\n*F\n+ 1 StringJsonLexer.kt\nkotlinx/serialization/json/internal/StringJsonLexer\n*L\n23#1:130\n38#1:131\n57#1:132\n73#1:133\n109#1:134,2\n*E\n" })
public class StringJsonLexer extends AbstractJsonLexer
{
    @NotNull
    private final String source;
    
    public StringJsonLexer(@NotNull final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }
    
    @NotNull
    @Override
    protected String getSource() {
        return this.source;
    }
    
    @Override
    public int prefetchOrEof(final int position) {
        return (position < this.getSource().length()) ? position : -1;
    }
    
    @Override
    public byte consumeNextToken() {
        final String source = this.getSource();
        int cpos = this.currentPosition;
        while (cpos != -1 && cpos < source.length()) {
            final char c = source.charAt(cpos++);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                this.currentPosition = cpos;
                return AbstractJsonLexerKt.charToTokenClass(c);
            }
        }
        this.currentPosition = source.length();
        return 10;
    }
    
    @Override
    public boolean canConsumeValue() {
        int current = this.currentPosition;
        if (current == -1) {
            return false;
        }
        for (String source = this.getSource(); current < source.length(); ++current) {
            final char c = source.charAt(current);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                this.currentPosition = current;
                return this.isValidValueStart(c);
            }
        }
        this.currentPosition = current;
        return false;
    }
    
    @Override
    public int skipWhitespaces() {
        int current = this.currentPosition;
        if (current == -1) {
            return current;
        }
        for (String source = this.getSource(); current < source.length(); ++current) {
            final char c = source.charAt(current);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                break;
            }
        }
        return this.currentPosition = current;
    }
    
    @Override
    public void consumeNextToken(final char expected) {
        if (this.currentPosition == -1) {
            this.unexpectedToken(expected);
        }
        final String source = this.getSource();
        int cpos = this.currentPosition;
        while (cpos < source.length()) {
            final char c = source.charAt(cpos++);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                this.currentPosition = cpos;
                if (c == expected) {
                    return;
                }
                this.unexpectedToken(expected);
            }
        }
        this.currentPosition = -1;
        this.unexpectedToken(expected);
    }
    
    @NotNull
    @Override
    public String consumeKeyString() {
        this.consumeNextToken('\"');
        final int current = this.currentPosition;
        final int closingQuote = StringsKt__StringsKt.indexOf$default(this.getSource(), '\"', current, false, 4, null);
        if (closingQuote == -1) {
            this.consumeStringLenient();
            this.fail$kotlinx_serialization_json((byte)1, false);
            throw new KotlinNothingValueException();
        }
        for (int i = current; i < closingQuote; ++i) {
            if (this.getSource().charAt(i) == '\\') {
                return this.consumeString(this.getSource(), this.currentPosition, i);
            }
        }
        this.currentPosition = closingQuote + 1;
        final String substring = this.getSource().substring(current, closingQuote);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
    
    @Override
    public void consumeStringChunked(final boolean isLenient, @NotNull final Function1<? super String, Unit> consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        final Iterable $this$forEach$iv = StringsKt___StringsKt.chunked(isLenient ? this.consumeStringLenient() : this.consumeString(), 16384);
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            consumeChunk.invoke((Object)element$iv);
        }
    }
    
    @Nullable
    @Override
    public String peekLeadingMatchingValue(@NotNull final String keyToMatch, final boolean isLenient) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        final int positionSnapshot = this.currentPosition;
        try {
            if (this.consumeNextToken() != 6) {
                return null;
            }
            final String firstKey = this.peekString(isLenient);
            if (!Intrinsics.areEqual(firstKey, keyToMatch)) {
                return null;
            }
            this.discardPeeked();
            if (this.consumeNextToken() != 5) {
                return null;
            }
            return this.peekString(isLenient);
        }
        finally {
            this.currentPosition = positionSnapshot;
            this.discardPeeked();
        }
    }
}

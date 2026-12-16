// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.Nullable;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0010\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\rH\u0016J\u0018\u0010$\u001a\u00020 2\u0006\u0010#\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0016J\u0018\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\rH\u0014J\u001a\u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0013H\u0016J\u0006\u0010,\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\r8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006-" }, d2 = { "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "reader", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "buffer", "", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonReader;[C)V", "getReader", "()Lkotlinx/serialization/json/internal/InternalJsonReader;", "getBuffer", "()[C", "threshold", "", "source", "Lkotlinx/serialization/json/internal/ArrayAsSequence;", "getSource", "()Lkotlinx/serialization/json/internal/ArrayAsSequence;", "canConsumeValue", "", "preload", "", "unprocessedCount", "prefetchOrEof", "position", "consumeNextToken", "", "expected", "", "skipWhitespaces", "ensureHaveChars", "consumeKeyString", "", "indexOf", "char", "startPos", "substring", "endPos", "appendRange", "fromIndex", "toIndex", "peekLeadingMatchingValue", "keyToMatch", "isLenient", "release", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nReaderJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReaderJsonLexer.kt\nkotlinx/serialization/json/internal/ReaderJsonLexer\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,221:1\n158#2:222\n158#2:223\n158#2:224\n*S KotlinDebug\n*F\n+ 1 ReaderJsonLexer.kt\nkotlinx/serialization/json/internal/ReaderJsonLexer\n*L\n66#1:222\n133#1:223\n150#1:224\n*E\n" })
public class ReaderJsonLexer extends AbstractJsonLexer
{
    @NotNull
    private final InternalJsonReader reader;
    @NotNull
    private final char[] buffer;
    @JvmField
    protected int threshold;
    @NotNull
    private final ArrayAsSequence source;
    
    public ReaderJsonLexer(@NotNull final InternalJsonReader reader, @NotNull final char[] buffer) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.reader = reader;
        this.buffer = buffer;
        this.threshold = 128;
        this.source = new ArrayAsSequence(this.buffer);
        this.preload(0);
    }
    
    @NotNull
    public final InternalJsonReader getReader() {
        return this.reader;
    }
    
    @NotNull
    public final char[] getBuffer() {
        return this.buffer;
    }
    
    @NotNull
    @Override
    protected ArrayAsSequence getSource() {
        return this.source;
    }
    
    @Override
    public boolean canConsumeValue() {
        this.ensureHaveChars();
        int current = this.currentPosition;
        while (true) {
            current = this.prefetchOrEof(current);
            if (current == -1) {
                this.currentPosition = current;
                return false;
            }
            final char c = this.getSource().charAt(current);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                this.currentPosition = current;
                return this.isValidValueStart(c);
            }
            ++current;
        }
    }
    
    private final void preload(final int unprocessedCount) {
        final char[] buffer = this.getSource().getBuffer$kotlinx_serialization_json();
        if (unprocessedCount != 0) {
            ArraysKt___ArraysJvmKt.copyInto(buffer, buffer, 0, this.currentPosition, this.currentPosition + unprocessedCount);
        }
        int actual;
        for (int filledCount = unprocessedCount, sizeTotal = this.getSource().length(); filledCount != sizeTotal; filledCount += actual) {
            actual = this.reader.read(buffer, filledCount, sizeTotal - filledCount);
            if (actual == -1) {
                this.getSource().trim(filledCount);
                this.threshold = -1;
                break;
            }
        }
        this.currentPosition = 0;
    }
    
    @Override
    public int prefetchOrEof(final int position) {
        if (position < this.getSource().length()) {
            return position;
        }
        this.currentPosition = position;
        this.ensureHaveChars();
        if (this.currentPosition != 0 || this.getSource().length() == 0) {
            return -1;
        }
        return 0;
    }
    
    @Override
    public byte consumeNextToken() {
        this.ensureHaveChars();
        final ArrayAsSequence source = this.getSource();
        int cpos = this.currentPosition;
        byte tc;
        do {
            cpos = this.prefetchOrEof(cpos);
            if (cpos == -1) {
                this.currentPosition = cpos;
                return 10;
            }
            final char ch = source.charAt(cpos++);
            tc = AbstractJsonLexerKt.charToTokenClass(ch);
        } while (tc == 3);
        this.currentPosition = cpos;
        return tc;
    }
    
    @Override
    public void consumeNextToken(final char expected) {
        this.ensureHaveChars();
        final ArrayAsSequence source = this.getSource();
        int cpos = this.currentPosition;
        while (true) {
            cpos = this.prefetchOrEof(cpos);
            if (cpos == -1) {
                this.currentPosition = cpos;
                this.unexpectedToken(expected);
                return;
            }
            final char c = source.charAt(cpos++);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv == ' ' || $this$isWs$iv == '\n' || $this$isWs$iv == '\r' || $this$isWs$iv == '\t') {
                continue;
            }
            this.currentPosition = cpos;
            if (c == expected) {
                return;
            }
            this.unexpectedToken(expected);
        }
    }
    
    @Override
    public int skipWhitespaces() {
        int current = this.currentPosition;
        while (true) {
            current = this.prefetchOrEof(current);
            if (current == -1) {
                break;
            }
            final char c = this.getSource().charAt(current);
            final AbstractJsonLexer abstractJsonLexer = this;
            final char $this$isWs$iv = c;
            final int $i$f$isWs = 0;
            if ($this$isWs$iv != ' ' && $this$isWs$iv != '\n' && $this$isWs$iv != '\r' && $this$isWs$iv != '\t') {
                break;
            }
            ++current;
        }
        return this.currentPosition = current;
    }
    
    @Override
    public void ensureHaveChars() {
        final int cur = this.currentPosition;
        final int oldSize = this.getSource().length();
        final int spaceLeft = oldSize - cur;
        if (spaceLeft > this.threshold) {
            return;
        }
        this.preload(spaceLeft);
    }
    
    @NotNull
    @Override
    public String consumeKeyString() {
        this.consumeNextToken('\"');
        int current = this.currentPosition;
        final int closingQuote = this.indexOf('\"', current);
        if (closingQuote != -1) {
            for (int i = current; i < closingQuote; ++i) {
                if (this.getSource().charAt(i) == '\\') {
                    return this.consumeString(this.getSource(), this.currentPosition, i);
                }
            }
            this.currentPosition = closingQuote + 1;
            return this.substring(current, closingQuote);
        }
        current = this.prefetchOrEof(current);
        if (current == -1) {
            AbstractJsonLexer.fail$kotlinx_serialization_json$default(this, (byte)1, false, 2, null);
            throw new KotlinNothingValueException();
        }
        return this.consumeString(this.getSource(), this.currentPosition, current);
    }
    
    @Override
    public int indexOf(final char char, final int startPos) {
        final ArrayAsSequence src = this.getSource();
        for (int i = startPos; i < src.length(); ++i) {
            if (src.charAt(i) == char) {
                return i;
            }
        }
        return -1;
    }
    
    @NotNull
    @Override
    public String substring(final int startPos, final int endPos) {
        return this.getSource().substring(startPos, endPos);
    }
    
    @Override
    protected void appendRange(final int fromIndex, final int toIndex) {
        Intrinsics.checkNotNullExpressionValue(this.getEscapedString().append(this.getSource().getBuffer$kotlinx_serialization_json(), fromIndex, toIndex - fromIndex), "append(...)");
    }
    
    @Nullable
    @Override
    public String peekLeadingMatchingValue(@NotNull final String keyToMatch, final boolean isLenient) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        return null;
    }
    
    public final void release() {
        CharArrayPoolBatchSize.INSTANCE.release(this.buffer);
    }
}

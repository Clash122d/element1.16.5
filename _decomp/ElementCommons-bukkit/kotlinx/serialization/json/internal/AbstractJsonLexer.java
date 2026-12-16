// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.InlineMarker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.KotlinNothingValueException;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\f\u001a\u00020\r*\u00020\u000eH\u0084\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\rJ\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\rH&J\b\u0010\u0015\u001a\u00020\u0016H&J\u0006\u0010\u0017\u001a\u00020\rJ\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000eH\u0004J\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eH&J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eH\u0004J\u001f\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00162\b\b\u0002\u0010(\u001a\u00020\rH\u0000¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\u0016H\u0016J\u0010\u0010+\u001a\u00020\r2\b\b\u0002\u0010,\u001a\u00020\rJ\b\u0010-\u001a\u00020\tH&J\u001a\u0010.\u001a\u0004\u0018\u00010\u001c2\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\rH&J\u0010\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u00100\u001a\u00020\rJ\u0006\u00102\u001a\u00020\u0010J\u0018\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\tH\u0016J\u0018\u00106\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0016J\b\u00108\u001a\u00020\u001cH&J\u0018\u00109\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00104\u001a\u00020\u000eH\u0002J3\u0010:\u001a\u00020\u00102\u0006\u00100\u001a\u00020\r2!\u0010;\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u00100<H\u0016JC\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\r2!\u0010;\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u00100<H\u0002J\u0006\u0010D\u001a\u00020\u001cJ \u0010D\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0005J\u0018\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0002J\u0018\u0010I\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010J\u001a\u00020\u001cH\u0002J\u0006\u0010K\u001a\u00020\u001cJ\b\u0010L\u001a\u00020\rH\u0002J\u0006\u0010M\u001a\u00020\u001cJ\u0018\u0010N\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\tH\u0014J\u0010\u0010O\u001a\u00020\t2\u0006\u0010E\u001a\u00020\tH\u0002J\u0018\u0010P\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00105\u001a\u00020\tH\u0002J1\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\t2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001c0TH\u0080\b\u00f8\u0001\u0000¢\u0006\u0002\bUJ\u0018\u0010V\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010W\u001a\u00020\u00102\u0006\u0010X\u001a\u00020\rJ\b\u0010Y\u001a\u00020\u001cH\u0016J\u000e\u0010Z\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u001cJ\"\u0010%\u001a\u00020&2\u0006\u0010S\u001a\u00020\u001c2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\\\u001a\u00020\u001cJ\u0006\u0010]\u001a\u00020^J\u0006\u0010_\u001a\u00020\rJ\u0006\u0010`\u001a\u00020\rJ\u0010\u0010_\u001a\u00020\r2\u0006\u0010a\u001a\u00020\tH\u0003J\u0018\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\tH\u0002J\"\u0010d\u001a\u0002He\"\u0004\b\u0000\u0010e2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002He0TH\u0082\b¢\u0006\u0002\u0010gR\u0012\u0010\u0004\u001a\u00020\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006h" }, d2 = { "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "", "<init>", "()V", "source", "", "getSource", "()Ljava/lang/CharSequence;", "currentPosition", "", "path", "Lkotlinx/serialization/json/internal/JsonPath;", "isWs", "", "", "ensureHaveChars", "", "isNotEof", "prefetchOrEof", "position", "canConsumeValue", "consumeNextToken", "", "tryConsumeComma", "isValidValueStart", "c", "expectEof", "peekedString", "", "escapedString", "Ljava/lang/StringBuilder;", "getEscapedString", "()Ljava/lang/StringBuilder;", "setEscapedString", "(Ljava/lang/StringBuilder;)V", "expected", "unexpectedToken", "fail", "", "expectedToken", "wasConsumed", "fail$kotlinx_serialization_json", "peekNextToken", "tryConsumeNull", "doConsume", "skipWhitespaces", "peekLeadingMatchingValue", "keyToMatch", "isLenient", "peekString", "discardPeeked", "indexOf", "char", "startPos", "substring", "endPos", "consumeKeyString", "insideString", "consumeStringChunked", "consumeChunk", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "stringChunk", "writeRange", "fromIndex", "toIndex", "currentChunkHasEscape", "consumeString", "startPosition", "current", "appendEscape", "lastPosition", "decodedString", "takePeeked", "consumeStringLenientNotNull", "wasUnquotedString", "consumeStringLenient", "appendRange", "appendEsc", "appendHex", "require", "condition", "message", "Lkotlin/Function0;", "require$kotlinx_serialization_json", "fromHexChar", "skipElement", "allowLenientStrings", "toString", "failOnUnknownKey", "key", "hint", "consumeNumericLiteral", "", "consumeBoolean", "consumeBooleanLenient", "start", "consumeBooleanLiteral", "literalSuffix", "withPositionRollback", "T", "action", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nAbstractJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n739#1,5:748\n1#2:753\n*S KotlinDebug\n*F\n+ 1 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n216#1:748,5\n*E\n" })
public abstract class AbstractJsonLexer
{
    @JvmField
    public int currentPosition;
    @JvmField
    @NotNull
    public final JsonPath path;
    @Nullable
    private String peekedString;
    @NotNull
    private StringBuilder escapedString;
    
    public AbstractJsonLexer() {
        this.path = new JsonPath();
        this.escapedString = new StringBuilder();
    }
    
    @NotNull
    protected abstract CharSequence getSource();
    
    protected final boolean isWs(final char $this$isWs) {
        final int $i$f$isWs = 0;
        return $this$isWs == ' ' || $this$isWs == '\n' || $this$isWs == '\r' || $this$isWs == '\t';
    }
    
    public void ensureHaveChars() {
    }
    
    public final boolean isNotEof() {
        return this.peekNextToken() != 10;
    }
    
    public abstract int prefetchOrEof(final int p0);
    
    public abstract boolean canConsumeValue();
    
    public abstract byte consumeNextToken();
    
    public final boolean tryConsumeComma() {
        final int current = this.skipWhitespaces();
        final CharSequence source = this.getSource();
        if (current >= source.length() || current == -1) {
            return false;
        }
        if (source.charAt(current) == ',') {
            ++this.currentPosition;
            final int currentPosition = this.currentPosition;
            return true;
        }
        return false;
    }
    
    protected final boolean isValidValueStart(final char c) {
        return c != '}' && c != ']' && c != ':' && c != ',';
    }
    
    public final void expectEof() {
        final byte nextToken = this.consumeNextToken();
        if (nextToken != 10) {
            fail$default(this, "Expected EOF after parsing, but had " + this.getSource().charAt(this.currentPosition - 1) + " instead", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
    
    @NotNull
    protected final StringBuilder getEscapedString() {
        return this.escapedString;
    }
    
    protected final void setEscapedString(@NotNull final StringBuilder <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.escapedString = <set-?>;
    }
    
    public final byte consumeNextToken(final byte expected) {
        final byte token = this.consumeNextToken();
        if (token != expected) {
            fail$kotlinx_serialization_json$default(this, expected, false, 2, null);
            throw new KotlinNothingValueException();
        }
        return token;
    }
    
    public abstract void consumeNextToken(final char p0);
    
    protected final void unexpectedToken(final char expected) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //     4: ifle            103
        //     7: iload_1         /* expected */
        //     8: bipush          34
        //    10: if_icmpne       103
        //    13: aload_0         /* this */
        //    14: astore_3        /* this_$iv */
        //    15: iconst_0       
        //    16: istore          $i$f$withPositionRollback
        //    18: aload_3         /* this_$iv */
        //    19: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    22: istore          snapshot$iv
        //    24: nop            
        //    25: iconst_0       
        //    26: istore          $i$a$-withPositionRollback-AbstractJsonLexer$unexpectedToken$inputLiteral$1
        //    28: aload_0         /* this */
        //    29: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    32: istore          7
        //    34: aload_0         /* this */
        //    35: iload           7
        //    37: iconst_m1      
        //    38: iadd           
        //    39: putfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    42: aload_0         /* this */
        //    43: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    46: astore          null
        //    48: aload_3         /* this_$iv */
        //    49: iload           snapshot$iv
        //    51: putfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    54: aload           6
        //    56: goto            70
        //    59: astore          7
        //    61: aload_3         /* this_$iv */
        //    62: iload           snapshot$iv
        //    64: putfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    67: aload           7
        //    69: athrow         
        //    70: astore_2        /* inputLiteral */
        //    71: aload_2         /* inputLiteral */
        //    72: ldc             "null"
        //    74: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    77: ifeq            103
        //    80: aload_0         /* this */
        //    81: ldc             "Expected string literal but 'null' literal was found"
        //    83: aload_0         /* this */
        //    84: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //    87: iconst_1       
        //    88: isub           
        //    89: ldc             "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value."
        //    91: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.fail:(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/Void;
        //    94: pop            
        //    95: new             Lkotlin/KotlinNothingValueException;
        //    98: dup            
        //    99: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   102: athrow         
        //   103: aload_0         /* this */
        //   104: iload_1         /* expected */
        //   105: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexerKt.charToTokenClass:(C)B
        //   108: iconst_0       
        //   109: iconst_2       
        //   110: aconst_null    
        //   111: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$kotlinx_serialization_json$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;BZILjava/lang/Object;)Ljava/lang/Void;
        //   114: pop            
        //   115: new             Lkotlin/KotlinNothingValueException;
        //   118: dup            
        //   119: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   122: athrow         
        //    StackMapTable: 00 03 FF 00 3B 00 06 07 00 02 01 00 07 00 02 01 01 00 01 07 00 CB FF 00 0A 00 08 07 00 02 01 00 07 00 02 01 01 07 00 CD 01 00 01 07 00 CD FF 00 20 00 02 07 00 02 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  24     48     59     70     Any
        //  59     61     59     70     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Void fail$kotlinx_serialization_json(final byte expectedToken, final boolean wasConsumed) {
        final String expected = AbstractJsonLexerKt.tokenDescription(expectedToken);
        final int position = wasConsumed ? (this.currentPosition - 1) : this.currentPosition;
        final String s = (this.currentPosition == this.getSource().length() || position < 0) ? "EOF" : String.valueOf(this.getSource().charAt(position));
        fail$default(this, "Expected " + expected + ", but had '" + s + "' instead", position, null, 4, null);
        throw new KotlinNothingValueException();
    }
    
    public static /* synthetic */ Void fail$kotlinx_serialization_json$default(final AbstractJsonLexer abstractJsonLexer, final byte expectedToken, boolean wasConsumed, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((n & 0x2) != 0x0) {
            wasConsumed = true;
        }
        return abstractJsonLexer.fail$kotlinx_serialization_json(expectedToken, wasConsumed);
    }
    
    public byte peekNextToken() {
        final CharSequence source = this.getSource();
        int cpos = this.currentPosition;
        while (true) {
            cpos = this.prefetchOrEof(cpos);
            if (cpos == -1) {
                this.currentPosition = cpos;
                return 10;
            }
            final char ch = source.charAt(cpos);
            if (ch != ' ' && ch != '\n' && ch != '\r' && ch != '\t') {
                this.currentPosition = cpos;
                return AbstractJsonLexerKt.charToTokenClass(ch);
            }
            ++cpos;
        }
    }
    
    public final boolean tryConsumeNull(final boolean doConsume) {
        int current = this.skipWhitespaces();
        current = this.prefetchOrEof(current);
        final int len = this.getSource().length() - current;
        if (len < 4 || current == -1) {
            return false;
        }
        for (int i = 0; i < 4; ++i) {
            if ("null".charAt(i) != this.getSource().charAt(current + i)) {
                return false;
            }
        }
        if (len > 4 && AbstractJsonLexerKt.charToTokenClass(this.getSource().charAt(current + 4)) == 0) {
            return false;
        }
        if (doConsume) {
            this.currentPosition = current + 4;
        }
        return true;
    }
    
    public abstract int skipWhitespaces();
    
    @Nullable
    public abstract String peekLeadingMatchingValue(@NotNull final String p0, final boolean p1);
    
    @Nullable
    public final String peekString(final boolean isLenient) {
        final byte token = this.peekNextToken();
        String s;
        if (isLenient) {
            if (token != 1 && token != 0) {
                return null;
            }
            s = this.consumeStringLenient();
        }
        else {
            if (token != 1) {
                return null;
            }
            s = this.consumeString();
        }
        final String string = s;
        return this.peekedString = string;
    }
    
    public final void discardPeeked() {
        this.peekedString = null;
    }
    
    public int indexOf(final char char, final int startPos) {
        return StringsKt__StringsKt.indexOf$default(this.getSource(), char, startPos, false, 4, null);
    }
    
    @NotNull
    public String substring(final int startPos, final int endPos) {
        return this.getSource().subSequence(startPos, endPos).toString();
    }
    
    @NotNull
    public abstract String consumeKeyString();
    
    private final boolean insideString(final boolean isLenient, final char char) {
        return isLenient ? (AbstractJsonLexerKt.charToTokenClass(char) == 0) : (char != '\"');
    }
    
    public void consumeStringChunked(final boolean isLenient, @NotNull final Function1<? super String, Unit> consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        final byte nextToken = this.peekNextToken();
        if (isLenient && nextToken != 0) {
            return;
        }
        if (!isLenient) {
            this.consumeNextToken('\"');
        }
        int lastPosition;
        int currentPosition = lastPosition = this.currentPosition;
        char char1 = this.getSource().charAt(currentPosition);
        boolean usedAppend = false;
        while (this.insideString(isLenient, char1)) {
            if (!isLenient && char1 == '\\') {
                usedAppend = true;
                currentPosition = (lastPosition = this.prefetchOrEof(this.appendEscape(lastPosition, currentPosition)));
            }
            else {
                ++currentPosition;
            }
            if (currentPosition >= this.getSource().length()) {
                this.writeRange(lastPosition, currentPosition, usedAppend, consumeChunk);
                usedAppend = false;
                currentPosition = this.prefetchOrEof(currentPosition);
                if (currentPosition == -1) {
                    fail$default(this, "EOF", currentPosition, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                lastPosition = currentPosition;
            }
            char1 = this.getSource().charAt(currentPosition);
        }
        this.writeRange(lastPosition, currentPosition, usedAppend, consumeChunk);
        this.currentPosition = currentPosition;
        if (!isLenient) {
            this.consumeNextToken('\"');
        }
    }
    
    private final void writeRange(final int fromIndex, final int toIndex, final boolean currentChunkHasEscape, final Function1<? super String, Unit> consumeChunk) {
        if (currentChunkHasEscape) {
            consumeChunk.invoke(this.decodedString(fromIndex, toIndex));
        }
        else {
            consumeChunk.invoke(this.substring(fromIndex, toIndex));
        }
    }
    
    @NotNull
    public final String consumeString() {
        if (this.peekedString != null) {
            return this.takePeeked();
        }
        return this.consumeKeyString();
    }
    
    @NotNull
    protected final String consumeString(@NotNull final CharSequence source, final int startPosition, final int current) {
        Intrinsics.checkNotNullParameter(source, "source");
        int currentPosition = current;
        int lastPosition = startPosition;
        char char1 = source.charAt(currentPosition);
        boolean usedAppend = false;
        while (char1 != '\"') {
            if (char1 == '\\') {
                usedAppend = true;
                currentPosition = this.prefetchOrEof(this.appendEscape(lastPosition, currentPosition));
                if (currentPosition == -1) {
                    fail$default(this, "Unexpected EOF", currentPosition, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                lastPosition = currentPosition;
            }
            else if (++currentPosition >= source.length()) {
                usedAppend = true;
                this.appendRange(lastPosition, currentPosition);
                currentPosition = this.prefetchOrEof(currentPosition);
                if (currentPosition == -1) {
                    fail$default(this, "Unexpected EOF", currentPosition, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                lastPosition = currentPosition;
            }
            char1 = source.charAt(currentPosition);
        }
        final String string = usedAppend ? this.decodedString(lastPosition, currentPosition) : this.substring(lastPosition, currentPosition);
        this.currentPosition = currentPosition + 1;
        return string;
    }
    
    private final int appendEscape(final int lastPosition, final int current) {
        this.appendRange(lastPosition, current);
        return this.appendEsc(current + 1);
    }
    
    private final String decodedString(final int lastPosition, final int currentPosition) {
        this.appendRange(lastPosition, currentPosition);
        final String string = this.escapedString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String result = string;
        this.escapedString.setLength();
        return result;
    }
    
    private final String takePeeked() {
        final String peekedString = this.peekedString;
        Intrinsics.checkNotNull(peekedString);
        final String it = peekedString;
        final int n = 0;
        this.peekedString = null;
        return it;
    }
    
    @NotNull
    public final String consumeStringLenientNotNull() {
        final String result = this.consumeStringLenient();
        if (Intrinsics.areEqual(result, "null") && this.wasUnquotedString()) {
            fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return result;
    }
    
    private final boolean wasUnquotedString() {
        return this.getSource().charAt(this.currentPosition - 1) != '\"';
    }
    
    @NotNull
    public final String consumeStringLenient() {
        if (this.peekedString != null) {
            return this.takePeeked();
        }
        int current = this.skipWhitespaces();
        if (current >= this.getSource().length() || current == -1) {
            fail$default(this, "EOF", current, null, 4, null);
            throw new KotlinNothingValueException();
        }
        final byte token = AbstractJsonLexerKt.charToTokenClass(this.getSource().charAt(current));
        if (token == 1) {
            return this.consumeString();
        }
        if (token != 0) {
            fail$default(this, "Expected beginning of the string, but got " + this.getSource().charAt(current), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean usedAppend = false;
        while (AbstractJsonLexerKt.charToTokenClass(this.getSource().charAt(current)) == 0) {
            if (++current >= this.getSource().length()) {
                usedAppend = true;
                this.appendRange(this.currentPosition, current);
                final int eof = this.prefetchOrEof(current);
                if (eof == -1) {
                    this.currentPosition = current;
                    return this.decodedString(0, 0);
                }
                current = eof;
            }
        }
        final String result = usedAppend ? this.decodedString(this.currentPosition, current) : this.substring(this.currentPosition, current);
        this.currentPosition = current;
        return result;
    }
    
    protected void appendRange(final int fromIndex, final int toIndex) {
        this.escapedString.append(this.getSource(), fromIndex, toIndex);
    }
    
    private final int appendEsc(final int startPosition) {
        int currentPosition = startPosition;
        currentPosition = this.prefetchOrEof(currentPosition);
        if (currentPosition == -1) {
            fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        final char currentChar = this.getSource().charAt(currentPosition++);
        if (currentChar == 'u') {
            return this.appendHex(this.getSource(), currentPosition);
        }
        final char c = AbstractJsonLexerKt.escapeToChar(currentChar);
        if (c == '\0') {
            fail$default(this, "Invalid escaped char '" + currentChar + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        this.escapedString.append(c);
        return currentPosition;
    }
    
    private final int appendHex(final CharSequence source, final int startPos) {
        if (startPos + 4 < source.length()) {
            this.escapedString.append((char)((this.fromHexChar(source, startPos) << 12) + (this.fromHexChar(source, startPos + 1) << 8) + (this.fromHexChar(source, startPos + 2) << 4) + this.fromHexChar(source, startPos + 3)));
            return startPos + 4;
        }
        this.currentPosition = startPos;
        this.ensureHaveChars();
        if (this.currentPosition + 4 >= source.length()) {
            fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return this.appendHex(source, this.currentPosition);
    }
    
    public final void require$kotlinx_serialization_json(final boolean condition, final int position, @NotNull final Function0<String> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        final int $i$f$require$kotlinx_serialization_json = 0;
        if (!condition) {
            fail$default(this, message.invoke(), position, null, 4, null);
            throw new KotlinNothingValueException();
        }
    }
    
    private final int fromHexChar(final CharSequence source, final int currentPosition) {
        final char character = source.charAt(currentPosition);
        int n;
        if ('0' <= character && character < ':') {
            n = character - '0';
        }
        else if ('a' <= character && character < 'g') {
            n = character - 'a' + 10;
        }
        else {
            if ('A' > character || character >= 'G') {
                fail$default(this, "Invalid toHexChar char '" + character + "' in unicode escape", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            n = character - 'A' + 10;
        }
        return n;
    }
    
    public final void skipElement(final boolean allowLenientStrings) {
        final List tokenStack = new ArrayList();
        byte lastToken = this.peekNextToken();
        if (lastToken != 8 && lastToken != 6) {
            this.consumeStringLenient();
            return;
        }
        while (true) {
            lastToken = this.peekNextToken();
            if (lastToken == 1) {
                if (allowLenientStrings) {
                    this.consumeStringLenient();
                }
                else {
                    this.consumeKeyString();
                }
            }
            else {
                final byte b = lastToken;
                if (b == 8 || b == 6) {
                    tokenStack.add(lastToken);
                }
                else if (b == 9) {
                    if (CollectionsKt___CollectionsKt.last((List<? extends Number>)tokenStack).byteValue() != 8) {
                        throw JsonExceptionsKt.JsonDecodingException(this.currentPosition, "found ] instead of } at path: " + this.path, this.getSource());
                    }
                    CollectionsKt__MutableCollectionsKt.removeLast((List<Object>)tokenStack);
                }
                else if (b == 7) {
                    if (CollectionsKt___CollectionsKt.last((List<? extends Number>)tokenStack).byteValue() != 6) {
                        throw JsonExceptionsKt.JsonDecodingException(this.currentPosition, "found } instead of ] at path: " + this.path, this.getSource());
                    }
                    CollectionsKt__MutableCollectionsKt.removeLast((List<Object>)tokenStack);
                }
                else if (b == 10) {
                    fail$default(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                this.consumeNextToken();
                if (tokenStack.size() == 0) {
                    return;
                }
                continue;
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JsonReader(source='" + (Object)this.getSource() + "', currentPosition=" + this.currentPosition + ')';
    }
    
    public final void failOnUnknownKey(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final String processed = this.substring(0, this.currentPosition);
        final int lastIndexOf = StringsKt__StringsKt.lastIndexOf$default(processed, key, 0, false, 6, null);
        this.fail("Encountered an unknown key '" + key + '\'', lastIndexOf, "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    public final Void fail(@NotNull final String message, final int position, @NotNull final String hint) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        final String hintMessage = (hint.length() == 0) ? "" : ('\n' + hint);
        throw JsonExceptionsKt.JsonDecodingException(position, message + " at path: " + this.path.getPath() + hintMessage, this.getSource());
    }
    
    public static /* synthetic */ Void fail$default(final AbstractJsonLexer abstractJsonLexer, final String message, int currentPosition, String hint, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((n & 0x2) != 0x0) {
            currentPosition = abstractJsonLexer.currentPosition;
        }
        if ((n & 0x4) != 0x0) {
            hint = "";
        }
        return abstractJsonLexer.fail(message, currentPosition, hint);
    }
    
    public final long consumeNumericLiteral() {
        int current = this.skipWhitespaces();
        current = this.prefetchOrEof(current);
        if (current >= this.getSource().length() || current == -1) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean b;
        if (this.getSource().charAt(current) == '\"') {
            if (++current == this.getSource().length()) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            b = true;
        }
        else {
            b = false;
        }
        final boolean hasQuotation = b;
        long accumulator = 0L;
        long exponentAccumulator = 0L;
        boolean isNegative = false;
        boolean isExponentPositive = false;
        boolean hasExponent = false;
        final int start = current;
        while (current != this.getSource().length()) {
            final char ch = this.getSource().charAt(current);
            if ((ch == 'e' || ch == 'E') && !hasExponent) {
                if (current == start) {
                    fail$default(this, "Unexpected symbol " + ch + " in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                isExponentPositive = true;
                hasExponent = true;
                ++current;
            }
            else if (ch == '-' && hasExponent) {
                if (current == start) {
                    fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                isExponentPositive = false;
                ++current;
            }
            else if (ch == '+' && hasExponent) {
                if (current == start) {
                    fail$default(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                isExponentPositive = true;
                ++current;
            }
            else if (ch == '-') {
                if (current != start) {
                    fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                isNegative = true;
                ++current;
            }
            else {
                final byte token = AbstractJsonLexerKt.charToTokenClass(ch);
                if (token != 0) {
                    break;
                }
                ++current;
                final int digit = ch - '0';
                if (0 > digit || digit >= 10) {
                    fail$default(this, "Unexpected symbol '" + ch + "' in numeric literal", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                if (hasExponent) {
                    exponentAccumulator = exponentAccumulator * 10 + digit;
                }
                else {
                    accumulator = accumulator * 10 - digit;
                    if (accumulator > 0L) {
                        fail$default(this, "Numeric value overflow", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    continue;
                }
            }
        }
        final boolean hasChars = current != start;
        if (start == current || (isNegative && start == current - 1)) {
            fail$default(this, "Expected numeric literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (hasQuotation) {
            if (!hasChars) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (this.getSource().charAt(current) != '\"') {
                fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            ++current;
        }
        this.currentPosition = current;
        if (hasExponent) {
            final double doubleAccumulator = accumulator * consumeNumericLiteral$calculateExponent(exponentAccumulator, isExponentPositive);
            if (doubleAccumulator > 9.223372036854776E18 || doubleAccumulator < -9.223372036854776E18) {
                fail$default(this, "Numeric value overflow", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (Math.floor(doubleAccumulator) != doubleAccumulator) {
                fail$default(this, "Can't convert " + doubleAccumulator + " to Long", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            accumulator = (long)doubleAccumulator;
        }
        long n;
        if (isNegative) {
            n = accumulator;
        }
        else {
            if (accumulator == Long.MIN_VALUE) {
                fail$default(this, "Numeric value overflow", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            n = -accumulator;
        }
        return n;
    }
    
    public final boolean consumeBoolean() {
        return this.consumeBoolean(this.skipWhitespaces());
    }
    
    public final boolean consumeBooleanLenient() {
        int current = this.skipWhitespaces();
        if (current == this.getSource().length()) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean b;
        if (this.getSource().charAt(current) == '\"') {
            ++current;
            b = true;
        }
        else {
            b = false;
        }
        final boolean hasQuotation = b;
        final boolean result = this.consumeBoolean(current);
        if (hasQuotation) {
            if (this.currentPosition == this.getSource().length()) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            if (this.getSource().charAt(this.currentPosition) != '\"') {
                fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            ++this.currentPosition;
            final int currentPosition = this.currentPosition;
        }
        return result;
    }
    
    private final boolean consumeBoolean(final int start) {
        int current = this.prefetchOrEof(start);
        if (current >= this.getSource().length() || current == -1) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        return switch (this.getSource().charAt(current++) | ' ') {
            case 116 -> {
                this.consumeBooleanLiteral("rue", current);
                yield true;
            }
            case 102 -> {
                this.consumeBooleanLiteral("alse", current);
                yield false;
            }
            default -> {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + this.consumeStringLenient() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        };
    }
    
    private final void consumeBooleanLiteral(final String literalSuffix, final int current) {
        if (this.getSource().length() - current < literalSuffix.length()) {
            fail$default(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        for (int i = 0; i < literalSuffix.length(); ++i) {
            final char expected = literalSuffix.charAt(i);
            final char actual = this.getSource().charAt(current + i);
            if (expected != (actual | ' ')) {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + this.consumeStringLenient() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.currentPosition = current + literalSuffix.length();
    }
    
    private final <T> T withPositionRollback(final Function0<? extends T> action) {
        final int $i$f$withPositionRollback = 0;
        final int snapshot = this.currentPosition;
        try {
            return (T)action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            this.currentPosition = snapshot;
            InlineMarker.finallyEnd(1);
        }
    }
    
    private static final double consumeNumericLiteral$calculateExponent(final long exponentAccumulator, final boolean isExponentPositive) {
        double n;
        if (!isExponentPositive) {
            n = Math.pow(10.0, -(double)exponentAccumulator);
        }
        else {
            if (!isExponentPositive) {
                throw new NoWhenBranchMatchedException();
            }
            n = Math.pow(10.0, (double)exponentAccumulator);
        }
        return n;
    }
}

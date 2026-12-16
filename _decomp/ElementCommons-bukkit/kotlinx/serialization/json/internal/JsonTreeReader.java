// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.DeepRecursiveKt;
import kotlin.DeepRecursiveFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonPrimitive;
import kotlin.jvm.functions.Function0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.Unit;
import kotlin.DeepRecursiveScope;
import kotlinx.serialization.json.JsonObject;
import java.util.Map;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonConfiguration;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0002J\u001e\u0010\r\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u000fH\u0082@¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0082\bJ\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0006\u0010\u001a\u001a\u00020\u000eJ\b\u0010\u001b\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lkotlinx/serialization/json/internal/JsonTreeReader;", "", "configuration", "Lkotlinx/serialization/json/JsonConfiguration;", "lexer", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "<init>", "(Lkotlinx/serialization/json/JsonConfiguration;Lkotlinx/serialization/json/internal/AbstractJsonLexer;)V", "isLenient", "", "trailingCommaAllowed", "stackDepth", "", "readObject", "Lkotlinx/serialization/json/JsonElement;", "Lkotlin/DeepRecursiveScope;", "", "(Lkotlin/DeepRecursiveScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readObjectImpl", "Lkotlinx/serialization/json/JsonObject;", "reader", "Lkotlin/Function0;", "readArray", "readValue", "Lkotlinx/serialization/json/JsonPrimitive;", "isString", "read", "readDeepRecursive", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJsonTreeReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonTreeReader.kt\nkotlinx/serialization/json/internal/JsonTreeReader\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,121:1\n27#1,25:122\n27#1,25:147\n513#2,3:172\n*S KotlinDebug\n*F\n+ 1 JsonTreeReader.kt\nkotlinx/serialization/json/internal/JsonTreeReader\n*L\n19#1:122,25\n24#1:147,25\n64#1:172,3\n*E\n" })
public final class JsonTreeReader
{
    @NotNull
    private final AbstractJsonLexer lexer;
    private final boolean isLenient;
    private final boolean trailingCommaAllowed;
    private int stackDepth;
    
    public JsonTreeReader(@NotNull final JsonConfiguration configuration, @NotNull final AbstractJsonLexer lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.isLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }
    
    private final JsonElement readObject() {
        final JsonTreeReader this_$iv = this;
        final int $i$f$readObjectImpl = 0;
        byte lastToken$iv = this_$iv.lexer.consumeNextToken((byte)6);
        if (this_$iv.lexer.peekNextToken() == 4) {
            AbstractJsonLexer.fail$default(this_$iv.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        final LinkedHashMap result$iv = new LinkedHashMap();
        while (this_$iv.lexer.canConsumeValue()) {
            final String key$iv = this_$iv.isLenient ? this_$iv.lexer.consumeStringLenient() : this_$iv.lexer.consumeString();
            this_$iv.lexer.consumeNextToken((byte)5);
            final int n = 0;
            final JsonElement element$iv = this.read();
            result$iv.put(key$iv, element$iv);
            final byte consumeNextToken;
            lastToken$iv = (consumeNextToken = this_$iv.lexer.consumeNextToken());
            if (consumeNextToken != 4) {
                if (consumeNextToken != 7) {
                    AbstractJsonLexer.fail$default(this_$iv.lexer, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                break;
            }
        }
        if (lastToken$iv == 6) {
            this_$iv.lexer.consumeNextToken((byte)7);
        }
        else if (lastToken$iv == 4) {
            if (!this_$iv.trailingCommaAllowed) {
                JsonExceptionsKt.invalidTrailingComma$default(this_$iv.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this_$iv.lexer.consumeNextToken((byte)7);
        }
        return new JsonObject(result$iv);
    }
    
    private final Object readObject(final DeepRecursiveScope<Unit, JsonElement> $this$readObject, final Continuation<? super JsonElement> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof JsonTreeReader$readObject.JsonTreeReader$readObject$2) {
                final JsonTreeReader$readObject.JsonTreeReader$readObject$2 jsonTreeReader$readObject$2 = (JsonTreeReader$readObject.JsonTreeReader$readObject$2)$completion;
                if ((jsonTreeReader$readObject$2.label & Integer.MIN_VALUE) != 0x0) {
                    final JsonTreeReader$readObject.JsonTreeReader$readObject$2 jsonTreeReader$readObject$3 = jsonTreeReader$readObject$2;
                    jsonTreeReader$readObject$3.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new JsonTreeReader$readObject.JsonTreeReader$readObject$2(this, (Continuation)$completion);
        }
        final Object $result = ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        JsonTreeReader jsonTreeReader = null;
        LinkedHashMap result$iv = null;
        final JsonTreeReader this_$iv;
        byte lastToken$iv = 0;
        Label_0370: {
            byte consumeNextToken;
            while (true) {
                String key$iv = null;
                Object callRecursive = null;
                Label_0301: {
                    switch (((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).label) {
                        case 0: {
                            ResultKt.throwOnFailure($result);
                            jsonTreeReader = this;
                            final int $i$f$readObjectImpl = 0;
                            jsonTreeReader.lexer.consumeNextToken((byte)6);
                            if (jsonTreeReader.lexer.peekNextToken() == 4) {
                                AbstractJsonLexer.fail$default(jsonTreeReader.lexer, "Unexpected leading comma", 0, null, 6, null);
                                throw new KotlinNothingValueException();
                            }
                            result$iv = new LinkedHashMap();
                            break;
                        }
                        case 1: {
                            final int $i$f$readObjectImpl = 0;
                            final int n = 0;
                            key$iv = (String)((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$3;
                            final LinkedHashMap linkedHashMap = (LinkedHashMap)((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$2;
                            jsonTreeReader = (JsonTreeReader)((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$1;
                            final DeepRecursiveScope deepRecursiveScope = (DeepRecursiveScope)((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$0;
                            ResultKt.throwOnFailure($result);
                            callRecursive = $result;
                            break Label_0301;
                        }
                        default: {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    if (!this_$iv.lexer.canConsumeValue()) {
                        break Label_0370;
                    }
                    key$iv = (this_$iv.isLenient ? this_$iv.lexer.consumeStringLenient() : this_$iv.lexer.consumeString());
                    this_$iv.lexer.consumeNextToken((byte)5);
                    final int n = 0;
                    final Unit instance = Unit.INSTANCE;
                    final Continuation continuation = $continuation;
                    ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$0 = $this$readObject;
                    ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$1 = this_$iv;
                    ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$2 = result$iv;
                    ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).L$3 = key$iv;
                    ((JsonTreeReader$readObject.JsonTreeReader$readObject$2)$continuation).label = 1;
                    if ((callRecursive = $this$readObject.callRecursive(instance, continuation)) == coroutine_SUSPENDED) {
                        return coroutine_SUSPENDED;
                    }
                }
                final JsonElement element$iv = (JsonElement)callRecursive;
                result$iv.put(key$iv, element$iv);
                lastToken$iv = (consumeNextToken = jsonTreeReader.lexer.consumeNextToken());
                if (consumeNextToken == 4) {
                    continue;
                }
                break;
            }
            if (consumeNextToken != 7) {
                AbstractJsonLexer.fail$default(jsonTreeReader.lexer, "Expected end of the object or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        if (lastToken$iv == 6) {
            jsonTreeReader.lexer.consumeNextToken((byte)7);
        }
        else if (lastToken$iv == 4) {
            if (!jsonTreeReader.trailingCommaAllowed) {
                JsonExceptionsKt.invalidTrailingComma$default(jsonTreeReader.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this_$iv.lexer.consumeNextToken((byte)7);
        }
        return new JsonObject(result$iv);
    }
    
    private final JsonObject readObjectImpl(final Function0<? extends JsonElement> reader) {
        final int $i$f$readObjectImpl = 0;
        byte lastToken = this.lexer.consumeNextToken((byte)6);
        if (this.lexer.peekNextToken() == 4) {
            AbstractJsonLexer.fail$default(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        final LinkedHashMap result = new LinkedHashMap();
        while (this.lexer.canConsumeValue()) {
            final String key = this.isLenient ? this.lexer.consumeStringLenient() : this.lexer.consumeString();
            this.lexer.consumeNextToken((byte)5);
            final JsonElement element = (JsonElement)reader.invoke();
            result.put(key, element);
            final byte consumeNextToken;
            lastToken = (consumeNextToken = this.lexer.consumeNextToken());
            if (consumeNextToken != 4) {
                if (consumeNextToken != 7) {
                    AbstractJsonLexer.fail$default(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                break;
            }
        }
        if (lastToken == 6) {
            this.lexer.consumeNextToken((byte)7);
        }
        else if (lastToken == 4) {
            if (!this.trailingCommaAllowed) {
                JsonExceptionsKt.invalidTrailingComma$default(this.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.lexer.consumeNextToken((byte)7);
        }
        return new JsonObject(result);
    }
    
    private final JsonElement readArray() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeNextToken:()B
        //     7: istore_1        /* lastToken */
        //     8: aload_0         /* this */
        //     9: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    12: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.peekNextToken:()B
        //    15: iconst_4       
        //    16: if_icmpne       42
        //    19: aload_0         /* this */
        //    20: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    23: ldc             "Unexpected leading comma"
        //    25: iconst_0       
        //    26: aconst_null    
        //    27: bipush          6
        //    29: aconst_null    
        //    30: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    33: pop            
        //    34: new             Lkotlin/KotlinNothingValueException;
        //    37: dup            
        //    38: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    41: athrow         
        //    42: new             Ljava/util/ArrayList;
        //    45: dup            
        //    46: invokespecial   java/util/ArrayList.<init>:()V
        //    49: astore_2        /* result */
        //    50: aload_0         /* this */
        //    51: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    54: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.canConsumeValue:()Z
        //    57: ifeq            151
        //    60: aload_0         /* this */
        //    61: invokevirtual   kotlinx/serialization/json/internal/JsonTreeReader.read:()Lkotlinx/serialization/json/JsonElement;
        //    64: astore_3        /* element */
        //    65: aload_2         /* result */
        //    66: aload_3         /* element */
        //    67: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    70: pop            
        //    71: aload_0         /* this */
        //    72: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    75: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeNextToken:()B
        //    78: istore_1        /* lastToken */
        //    79: iload_1         /* lastToken */
        //    80: iconst_4       
        //    81: if_icmpeq       50
        //    84: aload_0         /* this */
        //    85: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //    88: astore          4
        //    90: iload_1         /* lastToken */
        //    91: bipush          9
        //    93: if_icmpne       100
        //    96: iconst_1       
        //    97: goto            101
        //   100: iconst_0       
        //   101: istore          condition$iv
        //   103: aload           $this$iv
        //   105: getfield        kotlinx/serialization/json/internal/AbstractJsonLexer.currentPosition:I
        //   108: istore          position$iv
        //   110: iconst_0       
        //   111: istore          $i$f$require$kotlinx_serialization_json
        //   113: iload           condition$iv
        //   115: ifne            147
        //   118: aload           $this$iv
        //   120: astore          9
        //   122: iconst_0       
        //   123: istore          $i$a$-require$kotlinx_serialization_json$default-JsonTreeReader$readArray$1
        //   125: ldc             "Expected end of the array or comma"
        //   127: aload           9
        //   129: swap           
        //   130: iload           position$iv
        //   132: aconst_null    
        //   133: iconst_4       
        //   134: aconst_null    
        //   135: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //   138: pop            
        //   139: new             Lkotlin/KotlinNothingValueException;
        //   142: dup            
        //   143: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   146: athrow         
        //   147: nop            
        //   148: goto            50
        //   151: iload_1         /* lastToken */
        //   152: bipush          8
        //   154: if_icmpne       170
        //   157: aload_0         /* this */
        //   158: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   161: bipush          9
        //   163: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeNextToken:(B)B
        //   166: pop            
        //   167: goto            210
        //   170: iload_1         /* lastToken */
        //   171: iconst_4       
        //   172: if_icmpne       210
        //   175: aload_0         /* this */
        //   176: getfield        kotlinx/serialization/json/internal/JsonTreeReader.trailingCommaAllowed:Z
        //   179: ifne            200
        //   182: aload_0         /* this */
        //   183: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   186: ldc             "array"
        //   188: invokestatic    kotlinx/serialization/json/internal/JsonExceptionsKt.invalidTrailingComma:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;)Ljava/lang/Void;
        //   191: pop            
        //   192: new             Lkotlin/KotlinNothingValueException;
        //   195: dup            
        //   196: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //   199: athrow         
        //   200: aload_0         /* this */
        //   201: getfield        kotlinx/serialization/json/internal/JsonTreeReader.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //   204: bipush          9
        //   206: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeNextToken:(B)B
        //   209: pop            
        //   210: new             Lkotlinx/serialization/json/JsonArray;
        //   213: dup            
        //   214: aload_2         /* result */
        //   215: checkcast       Ljava/util/List;
        //   218: invokespecial   kotlinx/serialization/json/JsonArray.<init>:(Ljava/util/List;)V
        //   221: checkcast       Lkotlinx/serialization/json/JsonElement;
        //   224: areturn        
        //    StackMapTable: 00 09 FC 00 2A 01 FC 00 07 07 00 E0 FD 00 31 07 00 8A 07 00 51 40 01 FE 00 2D 01 01 01 FF 00 03 00 03 07 00 02 01 07 00 E0 00 00 12 1D 09
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    private final JsonPrimitive readValue(final boolean isString) {
        final String string = (this.isLenient || !isString) ? this.lexer.consumeStringLenient() : this.lexer.consumeString();
        if (!isString && Intrinsics.areEqual(string, "null")) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(string, isString, null, 4, null);
    }
    
    @NotNull
    public final JsonElement read() {
        final byte token = this.lexer.peekNextToken();
        JsonElement array;
        if (token == 1) {
            array = this.readValue(true);
        }
        else if (token == 0) {
            array = this.readValue(false);
        }
        else if (token == 6) {
            ++this.stackDepth;
            final JsonElement result = (this.stackDepth == 200) ? this.readDeepRecursive() : this.readObject();
            --this.stackDepth;
            final int stackDepth = this.stackDepth;
            array = result;
        }
        else {
            if (token != 8) {
                AbstractJsonLexer.fail$default(this.lexer, "Cannot read Json element because of unexpected " + AbstractJsonLexerKt.tokenDescription(token), 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
            array = this.readArray();
        }
        return array;
    }
    
    private final JsonElement readDeepRecursive() {
        return DeepRecursiveKt.invoke(new DeepRecursiveFunction<Unit, JsonElement>((Function3<? super DeepRecursiveScope<Unit, JsonElement>, ? super Unit, ? super Continuation<? super JsonElement>, ?>)new JsonTreeReader$readDeepRecursive.JsonTreeReader$readDeepRecursive$1(this, (Continuation)null)), Unit.INSTANCE);
    }
}

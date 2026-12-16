// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.encoding.AbstractDecoder;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017" }, d2 = { "Lkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "lexer", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "json", "Lkotlinx/serialization/json/Json;", "<init>", "(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/json/Json;)V", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "decodeElementIndex", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "decodeInt", "decodeLong", "", "decodeByte", "", "decodeShort", "", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nStreamingJsonDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes\n+ 2 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/StreamingJsonDecoderKt\n*L\n1#1,391:1\n384#2,5:392\n384#2,5:397\n384#2,5:402\n384#2,5:407\n*S KotlinDebug\n*F\n+ 1 StreamingJsonDecoder.kt\nkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes\n*L\n377#1:392,5\n378#1:397,5\n379#1:402,5\n380#1:407,5\n*E\n" })
public final class JsonDecoderForUnsignedTypes extends AbstractDecoder
{
    @NotNull
    private final AbstractJsonLexer lexer;
    @NotNull
    private final SerializersModule serializersModule;
    
    public JsonDecoderForUnsignedTypes(@NotNull final AbstractJsonLexer lexer, @NotNull final Json json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }
    
    @Override
    public int decodeElementIndex(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }
    
    @Override
    public int decodeInt() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_1       
        //     5: ldc             "UInt"
        //     7: astore_2        /* expectedType$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$parseString */
        //    10: aload_1         /* $this$parseString$iv */
        //    11: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    14: astore          input$iv
        //    16: nop            
        //    17: aload           input$iv
        //    19: astore          $this$decodeInt_u24lambda_u240
        //    21: iconst_0       
        //    22: istore          $i$a$-parseString-JsonDecoderForUnsignedTypes$decodeInt$1
        //    24: aload           $this$decodeInt_u24lambda_u240
        //    26: invokestatic    kotlin/text/UStringsKt.toUInt:(Ljava/lang/String;)I
        //    29: nop            
        //    30: goto            87
        //    33: astore          e$iv
        //    35: aload_1         /* $this$parseString$iv */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "Failed to parse type '"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: aload_2         /* expectedType$iv */
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: ldc             "' for input '"
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: aload           input$iv
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: bipush          39
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    70: iconst_0       
        //    71: aconst_null    
        //    72: bipush          6
        //    74: aconst_null    
        //    75: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    78: pop            
        //    79: new             Lkotlin/KotlinNothingValueException;
        //    82: dup            
        //    83: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    86: athrow         
        //    87: ireturn        
        //    StackMapTable: 00 02 FF 00 21 00 05 07 00 02 07 00 53 07 00 5E 01 07 00 5E 00 01 07 00 4F FF 00 35 00 07 07 00 02 07 00 53 07 00 5E 01 07 00 5E 07 00 5E 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  16     33     33     87     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public long decodeLong() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_1       
        //     5: ldc             "ULong"
        //     7: astore_2        /* expectedType$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$parseString */
        //    10: aload_1         /* $this$parseString$iv */
        //    11: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    14: astore          input$iv
        //    16: nop            
        //    17: aload           input$iv
        //    19: astore          $this$decodeLong_u24lambda_u241
        //    21: iconst_0       
        //    22: istore          $i$a$-parseString-JsonDecoderForUnsignedTypes$decodeLong$1
        //    24: aload           $this$decodeLong_u24lambda_u241
        //    26: invokestatic    kotlin/text/UStringsKt.toULong:(Ljava/lang/String;)J
        //    29: nop            
        //    30: goto            87
        //    33: astore          e$iv
        //    35: aload_1         /* $this$parseString$iv */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "Failed to parse type '"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: aload_2         /* expectedType$iv */
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: ldc             "' for input '"
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: aload           input$iv
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: bipush          39
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    70: iconst_0       
        //    71: aconst_null    
        //    72: bipush          6
        //    74: aconst_null    
        //    75: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    78: pop            
        //    79: new             Lkotlin/KotlinNothingValueException;
        //    82: dup            
        //    83: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    86: athrow         
        //    87: lreturn        
        //    StackMapTable: 00 02 FF 00 21 00 05 07 00 02 07 00 53 07 00 5E 01 07 00 5E 00 01 07 00 4F FF 00 35 00 07 07 00 02 07 00 53 07 00 5E 01 07 00 5E 07 00 5E 01 00 01 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  16     33     33     87     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public byte decodeByte() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_1       
        //     5: ldc             "UByte"
        //     7: astore_2        /* expectedType$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$parseString */
        //    10: aload_1         /* $this$parseString$iv */
        //    11: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    14: astore          input$iv
        //    16: nop            
        //    17: aload           input$iv
        //    19: astore          $this$decodeByte_u24lambda_u242
        //    21: iconst_0       
        //    22: istore          $i$a$-parseString-JsonDecoderForUnsignedTypes$decodeByte$1
        //    24: aload           $this$decodeByte_u24lambda_u242
        //    26: invokestatic    kotlin/text/UStringsKt.toUByte:(Ljava/lang/String;)B
        //    29: nop            
        //    30: goto            87
        //    33: astore          e$iv
        //    35: aload_1         /* $this$parseString$iv */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "Failed to parse type '"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: aload_2         /* expectedType$iv */
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: ldc             "' for input '"
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: aload           input$iv
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: bipush          39
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    70: iconst_0       
        //    71: aconst_null    
        //    72: bipush          6
        //    74: aconst_null    
        //    75: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    78: pop            
        //    79: new             Lkotlin/KotlinNothingValueException;
        //    82: dup            
        //    83: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    86: athrow         
        //    87: ireturn        
        //    StackMapTable: 00 02 FF 00 21 00 05 07 00 02 07 00 53 07 00 5E 01 07 00 5E 00 01 07 00 4F FF 00 35 00 07 07 00 02 07 00 53 07 00 5E 01 07 00 5E 07 00 5E 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  16     33     33     87     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public short decodeShort() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes.lexer:Lkotlinx/serialization/json/internal/AbstractJsonLexer;
        //     4: astore_1       
        //     5: ldc             "UShort"
        //     7: astore_2        /* expectedType$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$parseString */
        //    10: aload_1         /* $this$parseString$iv */
        //    11: invokevirtual   kotlinx/serialization/json/internal/AbstractJsonLexer.consumeStringLenient:()Ljava/lang/String;
        //    14: astore          input$iv
        //    16: nop            
        //    17: aload           input$iv
        //    19: astore          $this$decodeShort_u24lambda_u243
        //    21: iconst_0       
        //    22: istore          $i$a$-parseString-JsonDecoderForUnsignedTypes$decodeShort$1
        //    24: aload           $this$decodeShort_u24lambda_u243
        //    26: invokestatic    kotlin/text/UStringsKt.toUShort:(Ljava/lang/String;)S
        //    29: nop            
        //    30: goto            87
        //    33: astore          e$iv
        //    35: aload_1         /* $this$parseString$iv */
        //    36: new             Ljava/lang/StringBuilder;
        //    39: dup            
        //    40: invokespecial   java/lang/StringBuilder.<init>:()V
        //    43: ldc             "Failed to parse type '"
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    48: aload_2         /* expectedType$iv */
        //    49: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    52: ldc             "' for input '"
        //    54: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    57: aload           input$iv
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: bipush          39
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    70: iconst_0       
        //    71: aconst_null    
        //    72: bipush          6
        //    74: aconst_null    
        //    75: invokestatic    kotlinx/serialization/json/internal/AbstractJsonLexer.fail$default:(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
        //    78: pop            
        //    79: new             Lkotlin/KotlinNothingValueException;
        //    82: dup            
        //    83: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
        //    86: athrow         
        //    87: ireturn        
        //    StackMapTable: 00 02 FF 00 21 00 05 07 00 02 07 00 53 07 00 5E 01 07 00 5E 00 01 07 00 4F FF 00 35 00 07 07 00 02 07 00 53 07 00 5E 01 07 00 5E 07 00 5E 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                
        //  -----  -----  -----  -----  ------------------------------------
        //  16     33     33     87     Ljava/lang/IllegalArgumentException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}

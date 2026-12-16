// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.Unit;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.text.Charsets;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import java.io.InputStream;
import org.jetbrains.annotations.Nullable;
import java.io.Reader;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J@\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H\u00110\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00170\u0014H\u0082\b¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\b\u0010\u001d\u001a\u00020\u0015H&J\u0006\u0010\u001e\u001a\u00020\u001fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\"" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "Ljava/io/Closeable;", "()V", "reader", "Ljava/io/Reader;", "byteStream", "Ljava/io/InputStream;", "byteString", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "bytes", "", "charStream", "charset", "Ljava/nio/charset/Charset;", "close", "", "consumeSource", "T", "", "consumer", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "sizeMapper", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "contentLength", "", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "source", "string", "", "BomAwareReader", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nResponseBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody\n*L\n1#1,321:1\n140#1,11:322\n140#1,11:333\n*S KotlinDebug\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody\n*L\n124#1:322,11\n134#1:333,11\n*E\n" })
public abstract class ResponseBody implements Closeable
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private Reader reader;
    
    @Nullable
    public abstract MediaType contentType();
    
    public abstract long contentLength();
    
    @NotNull
    public final InputStream byteStream() {
        return this.source().inputStream();
    }
    
    @NotNull
    public abstract BufferedSource source();
    
    @NotNull
    public final byte[] bytes() throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$consumeSource */
        //     4: aload_1         /* this_$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.contentLength:()J
        //     8: lstore_3        /* contentLength$iv */
        //     9: lload_3         /* contentLength$iv */
        //    10: ldc2_w          2147483647
        //    13: lcmp           
        //    14: ifle            44
        //    17: new             Ljava/io/IOException;
        //    20: dup            
        //    21: new             Ljava/lang/StringBuilder;
        //    24: dup            
        //    25: invokespecial   java/lang/StringBuilder.<init>:()V
        //    28: ldc             "Cannot buffer entire body for content length: "
        //    30: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    33: lload_3         /* contentLength$iv */
        //    34: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    37: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    40: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //    43: athrow         
        //    44: aload_1         /* this_$iv */
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.source:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    48: checkcast       Ljava/io/Closeable;
        //    51: astore          5
        //    53: aconst_null    
        //    54: astore          6
        //    56: nop            
        //    57: aload           5
        //    59: checkcast       Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    62: astore          p0
        //    64: iconst_0       
        //    65: istore          $i$a$-consumeSource-ResponseBody$bytes$1
        //    67: aload           p0
        //    69: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.readByteArray:()[B
        //    74: astore          null
        //    76: aload           5
        //    78: aload           6
        //    80: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    83: aload           7
        //    85: goto            109
        //    88: astore          7
        //    90: aload           7
        //    92: astore          6
        //    94: aload           7
        //    96: athrow         
        //    97: astore          7
        //    99: aload           5
        //   101: aload           6
        //   103: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   106: aload           7
        //   108: athrow         
        //   109: astore          bytes$iv
        //   111: aload           bytes$iv
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-consumeSource-ResponseBody$bytes$2
        //   118: aload           it
        //   120: arraylength    
        //   121: istore          size$iv
        //   123: lload_3         /* contentLength$iv */
        //   124: ldc2_w          -1
        //   127: lcmp           
        //   128: ifeq            181
        //   131: lload_3         /* contentLength$iv */
        //   132: iload           size$iv
        //   134: i2l            
        //   135: lcmp           
        //   136: ifeq            181
        //   139: new             Ljava/io/IOException;
        //   142: dup            
        //   143: new             Ljava/lang/StringBuilder;
        //   146: dup            
        //   147: invokespecial   java/lang/StringBuilder.<init>:()V
        //   150: ldc             "Content-Length ("
        //   152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   155: lload_3         /* contentLength$iv */
        //   156: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   159: ldc             ") and stream length ("
        //   161: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   164: iload           size$iv
        //   166: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   169: ldc             ") disagree"
        //   171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   174: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   177: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //   180: athrow         
        //   181: aload           bytes$iv
        //   183: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 05 FE 00 2C 07 00 02 01 04 FF 00 2B 00 06 07 00 02 07 00 02 01 04 07 00 06 05 00 01 07 00 4E FF 00 08 00 06 07 00 02 07 00 02 01 04 07 00 06 07 00 4E 00 01 07 00 4E FF 00 0B 00 08 07 00 02 07 00 02 01 04 07 00 06 05 07 00 70 01 00 01 07 00 70 FF 00 47 00 0A 07 00 02 07 00 02 01 04 01 05 07 00 70 07 00 70 07 00 70 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  56     76     88     97     Ljava/lang/Throwable;
        //  56     76     97     109    Any
        //  88     97     97     109    Any
        //  97     99     97     109    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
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
    public final ByteString byteString() throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$consumeSource */
        //     4: aload_1         /* this_$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.contentLength:()J
        //     8: lstore_3        /* contentLength$iv */
        //     9: lload_3         /* contentLength$iv */
        //    10: ldc2_w          2147483647
        //    13: lcmp           
        //    14: ifle            44
        //    17: new             Ljava/io/IOException;
        //    20: dup            
        //    21: new             Ljava/lang/StringBuilder;
        //    24: dup            
        //    25: invokespecial   java/lang/StringBuilder.<init>:()V
        //    28: ldc             "Cannot buffer entire body for content length: "
        //    30: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    33: lload_3         /* contentLength$iv */
        //    34: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    37: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    40: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //    43: athrow         
        //    44: aload_1         /* this_$iv */
        //    45: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.source:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    48: checkcast       Ljava/io/Closeable;
        //    51: astore          5
        //    53: aconst_null    
        //    54: astore          6
        //    56: nop            
        //    57: aload           5
        //    59: checkcast       Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    62: astore          p0
        //    64: iconst_0       
        //    65: istore          $i$a$-consumeSource-ResponseBody$byteString$1
        //    67: aload           p0
        //    69: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.readByteString:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    74: astore          null
        //    76: aload           5
        //    78: aload           6
        //    80: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    83: aload           7
        //    85: goto            109
        //    88: astore          7
        //    90: aload           7
        //    92: astore          6
        //    94: aload           7
        //    96: athrow         
        //    97: astore          7
        //    99: aload           5
        //   101: aload           6
        //   103: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   106: aload           7
        //   108: athrow         
        //   109: astore          bytes$iv
        //   111: aload           bytes$iv
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-consumeSource-ResponseBody$byteString$2
        //   118: aload           it
        //   120: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   123: istore          size$iv
        //   125: lload_3         /* contentLength$iv */
        //   126: ldc2_w          -1
        //   129: lcmp           
        //   130: ifeq            183
        //   133: lload_3         /* contentLength$iv */
        //   134: iload           size$iv
        //   136: i2l            
        //   137: lcmp           
        //   138: ifeq            183
        //   141: new             Ljava/io/IOException;
        //   144: dup            
        //   145: new             Ljava/lang/StringBuilder;
        //   148: dup            
        //   149: invokespecial   java/lang/StringBuilder.<init>:()V
        //   152: ldc             "Content-Length ("
        //   154: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   157: lload_3         /* contentLength$iv */
        //   158: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   161: ldc             ") and stream length ("
        //   163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   166: iload           size$iv
        //   168: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   171: ldc             ") disagree"
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   179: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //   182: athrow         
        //   183: aload           bytes$iv
        //   185: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 05 FE 00 2C 07 00 02 01 04 FF 00 2B 00 06 07 00 02 07 00 02 01 04 07 00 06 05 00 01 07 00 4E FF 00 08 00 06 07 00 02 07 00 02 01 04 07 00 06 07 00 4E 00 01 07 00 4E FF 00 0B 00 08 07 00 02 07 00 02 01 04 07 00 06 05 07 00 8D 01 00 01 07 00 8D FF 00 49 00 0A 07 00 02 07 00 02 01 04 01 05 07 00 8D 07 00 8D 07 00 8D 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  56     76     88     97     Ljava/lang/Throwable;
        //  56     76     97     109    Any
        //  88     97     97     109    Any
        //  97     99     97     109    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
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
    
    private final <T> T consumeSource(final Function1<? super BufferedSource, ? extends T> consumer, final Function1<? super T, Integer> sizeMapper) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$consumeSource */
        //     2: aload_0         /* this */
        //     3: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.contentLength:()J
        //     6: lstore          contentLength
        //     8: lload           contentLength
        //    10: ldc2_w          2147483647
        //    13: lcmp           
        //    14: ifle            45
        //    17: new             Ljava/io/IOException;
        //    20: dup            
        //    21: new             Ljava/lang/StringBuilder;
        //    24: dup            
        //    25: invokespecial   java/lang/StringBuilder.<init>:()V
        //    28: ldc             "Cannot buffer entire body for content length: "
        //    30: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    33: lload           contentLength
        //    35: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    38: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    41: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //    44: athrow         
        //    45: aload_0         /* this */
        //    46: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.source:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    49: checkcast       Ljava/io/Closeable;
        //    52: astore          7
        //    54: aconst_null    
        //    55: astore          8
        //    57: nop            
        //    58: aload_1         /* consumer */
        //    59: aload           7
        //    61: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    66: astore          9
        //    68: iconst_1       
        //    69: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    72: aload           7
        //    74: aload           8
        //    76: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    79: iconst_1       
        //    80: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    83: aload           9
        //    85: goto            117
        //    88: astore          9
        //    90: aload           9
        //    92: astore          8
        //    94: aload           9
        //    96: athrow         
        //    97: astore          9
        //    99: iconst_1       
        //   100: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   103: aload           7
        //   105: aload           8
        //   107: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   110: iconst_1       
        //   111: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   114: aload           9
        //   116: athrow         
        //   117: astore          bytes
        //   119: aload_2         /* sizeMapper */
        //   120: aload           bytes
        //   122: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   127: checkcast       Ljava/lang/Number;
        //   130: invokevirtual   java/lang/Number.intValue:()I
        //   133: istore          size
        //   135: lload           contentLength
        //   137: ldc2_w          -1
        //   140: lcmp           
        //   141: ifeq            196
        //   144: lload           contentLength
        //   146: iload           size
        //   148: i2l            
        //   149: lcmp           
        //   150: ifeq            196
        //   153: new             Ljava/io/IOException;
        //   156: dup            
        //   157: new             Ljava/lang/StringBuilder;
        //   160: dup            
        //   161: invokespecial   java/lang/StringBuilder.<init>:()V
        //   164: ldc             "Content-Length ("
        //   166: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   169: lload           contentLength
        //   171: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   174: ldc             ") and stream length ("
        //   176: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   179: iload           size
        //   181: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   184: ldc             ") disagree"
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   192: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //   195: athrow         
        //   196: aload           bytes
        //   198: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function1<-Lru/elementcraft/commons/__libraries__/okio/BufferedSource;+TT;>;Lkotlin/jvm/functions/Function1<-TT;Ljava/lang/Integer;>;)TT;
        //    StackMapTable: 00 05 FD 00 2D 01 04 FF 00 2A 00 08 07 00 02 07 00 96 07 00 96 01 04 00 07 00 06 05 00 01 07 00 4E FF 00 08 00 08 07 00 02 07 00 96 07 00 96 01 04 00 07 00 06 07 00 4E 00 01 07 00 4E FF 00 13 00 09 07 00 02 07 00 96 07 00 96 01 04 00 07 00 06 05 07 00 04 00 01 07 00 04 FF 00 4E 00 09 07 00 02 07 00 96 07 00 96 01 04 07 00 04 01 05 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  57     68     88     97     Ljava/lang/Throwable;
        //  57     68     97     117    Any
        //  88     97     97     117    Any
        //  97     99     97     117    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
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
    public final Reader charStream() {
        Reader reader;
        if ((reader = this.reader) == null) {
            final BomAwareReader it = new BomAwareReader(this.source(), this.charset());
            final int n = 0;
            this.reader = it;
            reader = it;
        }
        return reader;
    }
    
    @NotNull
    public final String string() throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.source:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //     4: checkcast       Ljava/io/Closeable;
        //     7: astore_1       
        //     8: aconst_null    
        //     9: astore_2       
        //    10: nop            
        //    11: aload_1        
        //    12: checkcast       Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //    15: astore_3       
        //    16: iconst_0       
        //    17: istore          $i$a$-use-ResponseBody$string$1
        //    19: aload_3        
        //    20: aload_3        
        //    21: aload_0         /* this */
        //    22: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.charset:()Ljava/nio/charset/Charset;
        //    25: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/Util.readBomAsCharset:(Lru/elementcraft/commons/__libraries__/okio/BufferedSource;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;
        //    28: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.readString:(Ljava/nio/charset/Charset;)Ljava/lang/String;
        //    33: astore_3       
        //    34: aload_1        
        //    35: aload_2        
        //    36: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    39: aload_3        
        //    40: goto            56
        //    43: astore_3       
        //    44: aload_3        
        //    45: astore_2       
        //    46: aload_3        
        //    47: athrow         
        //    48: astore_3       
        //    49: aload_1        
        //    50: aload_2        
        //    51: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    54: aload_3        
        //    55: athrow         
        //    56: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 03 FF 00 2B 00 03 07 00 02 07 00 06 05 00 01 07 00 4E FF 00 04 00 03 07 00 02 07 00 06 07 00 4E 00 01 07 00 4E FF 00 07 00 05 07 00 02 07 00 06 05 07 00 C2 01 00 01 07 00 C2
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  10     34     43     48     Ljava/lang/Throwable;
        //  10     34     48     56     Any
        //  43     48     48     56     Any
        //  48     49     48     56     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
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
    
    private final Charset charset() {
        final MediaType contentType = this.contentType();
        Charset charset;
        if (contentType == null || (charset = contentType.charset(Charsets.UTF_8)) == null) {
            charset = Charsets.UTF_8;
        }
        return charset;
    }
    
    @Override
    public void close() {
        Util.closeQuietly(this.source());
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final ResponseBody create(@NotNull final String $this$create, @Nullable final MediaType contentType) {
        return ResponseBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final ResponseBody create(@NotNull final byte[] $this$create, @Nullable final MediaType contentType) {
        return ResponseBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final ResponseBody create(@NotNull final ByteString $this$create, @Nullable final MediaType contentType) {
        return ResponseBody.Companion.create($this$create, contentType);
    }
    
    @JvmStatic
    @JvmName(name = "create")
    @NotNull
    public static final ResponseBody create(@NotNull final BufferedSource $this$create, @Nullable final MediaType contentType, final long contentLength) {
        return ResponseBody.Companion.create($this$create, contentType, contentLength);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final ResponseBody create(@Nullable final MediaType contentType, @NotNull final String content) {
        return ResponseBody.Companion.create(contentType, content);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final ResponseBody create(@Nullable final MediaType contentType, @NotNull final byte[] content) {
        return ResponseBody.Companion.create(contentType, content);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final ResponseBody create(@Nullable final MediaType contentType, @NotNull final ByteString content) {
        return ResponseBody.Companion.create(contentType, content);
    }
    
    @JvmStatic
    @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.asResponseBody" }), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final ResponseBody create(@Nullable final MediaType contentType, final long contentLength, @NotNull final BufferedSource content) {
        return ResponseBody.Companion.create(contentType, contentLength, content);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody$BomAwareReader;", "Ljava/io/Reader;", "source", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "charset", "Ljava/nio/charset/Charset;", "(Lokio/BufferedSource;Ljava/nio/charset/Charset;)V", "closed", "", "delegate", "close", "", "read", "", "cbuf", "", "off", "len", "okhttp" })
    @SourceDebugExtension({ "SMAP\nResponseBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody$BomAwareReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n" })
    public static final class BomAwareReader extends Reader
    {
        @NotNull
        private final BufferedSource source;
        @NotNull
        private final Charset charset;
        private boolean closed;
        @Nullable
        private Reader delegate;
        
        public BomAwareReader(@NotNull final BufferedSource source, @NotNull final Charset charset) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.source = source;
            this.charset = charset;
        }
        
        @Override
        public int read(@NotNull final char[] cbuf, final int off, final int len) throws IOException {
            Intrinsics.checkNotNullParameter(cbuf, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader delegate;
            if ((delegate = this.delegate) == null) {
                final InputStreamReader it = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
                final int n = 0;
                this.delegate = it;
                delegate = it;
            }
            final Reader finalDelegate = delegate;
            return finalDelegate.read(cbuf, off, len);
        }
        
        @Override
        public void close() throws IOException {
            this.closed = true;
            final Reader delegate = this.delegate;
            Unit instance;
            if (delegate != null) {
                delegate.close();
                instance = Unit.INSTANCE;
            }
            else {
                instance = null;
            }
            if (instance == null) {
                final BomAwareReader $this$close_u24lambda_u241 = this;
                final int n = 0;
                $this$close_u24lambda_u241.source.close();
            }
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\rH\u0007J'\u0010\u000e\u001a\u00020\u0004*\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\r2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0010" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody$Companion;", "", "()V", "create", "Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;", "contentType", "Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;", "content", "", "contentLength", "", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "asResponseBody", "toResponseBody", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final ResponseBody create(@NotNull final String $this$toResponseBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toResponseBody, "<this>");
            Charset charset = Charsets.UTF_8;
            MediaType finalContentType = contentType;
            if (contentType != null) {
                final Charset resolvedCharset = MediaType.charset$default(contentType, null, 1, null);
                if (resolvedCharset == null) {
                    charset = Charsets.UTF_8;
                    finalContentType = MediaType.Companion.parse(contentType + "; charset=utf-8");
                }
                else {
                    charset = resolvedCharset;
                }
            }
            final Buffer buffer = new Buffer().writeString($this$toResponseBody, charset);
            return this.create(buffer, finalContentType, buffer.size());
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final ResponseBody create(@NotNull final byte[] $this$toResponseBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toResponseBody, "<this>");
            return this.create(new Buffer().write($this$toResponseBody), contentType, $this$toResponseBody.length);
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final ResponseBody create(@NotNull final ByteString $this$toResponseBody, @Nullable final MediaType contentType) {
            Intrinsics.checkNotNullParameter($this$toResponseBody, "<this>");
            return this.create(new Buffer().write($this$toResponseBody), contentType, $this$toResponseBody.size());
        }
        
        @JvmStatic
        @JvmName(name = "create")
        @NotNull
        public final ResponseBody create(@NotNull final BufferedSource $this$asResponseBody, @Nullable final MediaType contentType, final long contentLength) {
            Intrinsics.checkNotNullParameter($this$asResponseBody, "<this>");
            return (ResponseBody)new ResponseBody$Companion$asResponseBody.ResponseBody$Companion$asResponseBody$1(contentType, contentLength, $this$asResponseBody);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final ResponseBody create(@Nullable final MediaType contentType, @NotNull final String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final ResponseBody create(@Nullable final MediaType contentType, @NotNull final byte[] content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.toResponseBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final ResponseBody create(@Nullable final MediaType contentType, @NotNull final ByteString content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType);
        }
        
        @JvmStatic
        @Deprecated(message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = { "ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody.Companion.asResponseBody" }), level = DeprecationLevel.WARNING)
        @NotNull
        @java.lang.Deprecated
        public final ResponseBody create(@Nullable final MediaType contentType, final long contentLength, @NotNull final BufferedSource content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return this.create(content, contentType, contentLength);
        }
    }
}

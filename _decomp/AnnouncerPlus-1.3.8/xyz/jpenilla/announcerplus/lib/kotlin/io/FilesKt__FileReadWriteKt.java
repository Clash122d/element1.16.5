// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.CoderResult;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.CharBuffer;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import java.io.PrintWriter;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.BufferedReader;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Charsets;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import java.io.FileInputStream;
import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.io.File;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u001c\u0010\u000b\u001a\u00020\u0007*\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a!\u0010\u0010\u001a\u00020\u0011*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0003H\u0087\b\u001a!\u0010\u0013\u001a\u00020\u0014*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0003H\u0087\b\u001aB\u0010\u0015\u001a\u00020\u0007*\u00020\b26\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u0017\u001aJ\u0010\u0015\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000326\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u0017\u001a7\u0010\u001d\u001a\u00020\u0007*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00070\u001e\u001a\r\u0010 \u001a\u00020!*\u00020\bH\u0087\b\u001a\u0014\u0010\"\u001a\n #*\u0004\u0018\u00010\u00050\u0005*\u00020\u000fH\u0000\u001a\r\u0010$\u001a\u00020%*\u00020\bH\u0087\b\u001a\u0017\u0010&\u001a\u00020'*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0087\b\u001a\n\u0010(\u001a\u00020\n*\u00020\b\u001a\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0**\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a\u0014\u0010+\u001a\u00020\r*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a\u0017\u0010,\u001a\u00020-*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0087\b\u001aL\u0010.\u001a\u0002H/\"\u0004\b\u0000\u0010/*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0018\u00100\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r01\u0012\u0004\u0012\u0002H/0\u001eH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\u00102\u001a\u0012\u00103\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u001c\u00104\u001a\u00020\u0007*\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u001a\u001c\u00105\u001a\u00020\u0007*\u0002062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0017\u00107\u001a\u000208*\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0087\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00069" }, d2 = { "byteBufferForEncoding", "Ljava/nio/ByteBuffer;", "chunkSize", "", "encoder", "Ljava/nio/charset/CharsetEncoder;", "appendBytes", "", "Ljava/io/File;", "array", "", "appendText", "text", "", "charset", "Ljava/nio/charset/Charset;", "bufferedReader", "Ljava/io/BufferedReader;", "bufferSize", "bufferedWriter", "Ljava/io/BufferedWriter;", "forEachBlock", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "buffer", "bytesRead", "blockSize", "forEachLine", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "line", "inputStream", "Ljava/io/FileInputStream;", "newReplaceEncoder", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "outputStream", "Ljava/io/FileOutputStream;", "printWriter", "Ljava/io/PrintWriter;", "readBytes", "readLines", "", "readText", "reader", "Ljava/io/InputStreamReader;", "useLines", "T", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writeBytes", "writeText", "writeTextImpl", "Ljava/io/OutputStream;", "writer", "Ljava/io/OutputStreamWriter;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/FilesKt")
@SourceDebugExtension({ "SMAP\nFileReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n" })
class FilesKt__FileReadWriteKt extends FilesKt__FilePathComponentsKt
{
    @InlineOnly
    private static final InputStreamReader reader(final File $this$reader, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$reader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new InputStreamReader(new FileInputStream($this$reader), charset);
    }
    
    @InlineOnly
    private static final BufferedReader bufferedReader(final File $this$bufferedReader, final Charset charset, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$bufferedReader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Reader in = new InputStreamReader(new FileInputStream($this$bufferedReader), charset);
        return (BufferedReader)((in instanceof BufferedReader) ? in : new BufferedReader(in, bufferSize));
    }
    
    @InlineOnly
    private static final OutputStreamWriter writer(final File $this$writer, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$writer, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream($this$writer), charset);
    }
    
    @InlineOnly
    private static final BufferedWriter bufferedWriter(final File $this$bufferedWriter, final Charset charset, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$bufferedWriter, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Writer out = new OutputStreamWriter(new FileOutputStream($this$bufferedWriter), charset);
        return (BufferedWriter)((out instanceof BufferedWriter) ? out : new BufferedWriter(out, bufferSize));
    }
    
    @InlineOnly
    private static final PrintWriter printWriter(final File $this$printWriter, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$printWriter, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final int sz = 8192;
        final Writer out = new OutputStreamWriter(new FileOutputStream($this$printWriter), charset);
        return new PrintWriter((out instanceof BufferedWriter) ? out : new BufferedWriter(out, sz));
    }
    
    @NotNull
    public static final byte[] readBytes(@NotNull final File $this$readBytes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/io/FileInputStream;
        //     9: dup            
        //    10: aload_0         /* $this$readBytes */
        //    11: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    14: checkcast       Ljava/io/Closeable;
        //    17: astore_1       
        //    18: aconst_null    
        //    19: astore_2       
        //    20: nop            
        //    21: aload_1        
        //    22: checkcast       Ljava/io/FileInputStream;
        //    25: astore_3        /* input */
        //    26: iconst_0       
        //    27: istore          $i$a$-use-FilesKt__FileReadWriteKt$readBytes$1
        //    29: iconst_0       
        //    30: istore          offset
        //    32: aload_0         /* $this$readBytes */
        //    33: invokevirtual   java/io/File.length:()J
        //    36: lstore          6
        //    38: lload           6
        //    40: lstore          length
        //    42: iconst_0       
        //    43: istore          $i$a$-also-FilesKt__FileReadWriteKt$readBytes$1$remaining$1
        //    45: lload           length
        //    47: ldc2_w          2147483647
        //    50: lcmp           
        //    51: ifle            96
        //    54: new             Ljava/lang/OutOfMemoryError;
        //    57: dup            
        //    58: new             Ljava/lang/StringBuilder;
        //    61: dup            
        //    62: invokespecial   java/lang/StringBuilder.<init>:()V
        //    65: ldc             "File "
        //    67: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    70: aload_0         /* $this$readBytes */
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    74: ldc             " is too big ("
        //    76: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    79: lload           length
        //    81: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    84: ldc             " bytes) to fit in memory."
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    92: invokespecial   java/lang/OutOfMemoryError.<init>:(Ljava/lang/String;)V
        //    95: athrow         
        //    96: nop            
        //    97: lload           6
        //    99: l2i            
        //   100: istore          remaining
        //   102: iload           remaining
        //   104: newarray        B
        //   106: astore          result
        //   108: iload           remaining
        //   110: ifle            147
        //   113: aload_3         /* input */
        //   114: aload           result
        //   116: iload           offset
        //   118: iload           remaining
        //   120: invokevirtual   java/io/FileInputStream.read:([BII)I
        //   123: istore          read
        //   125: iload           read
        //   127: iflt            147
        //   130: iload           remaining
        //   132: iload           read
        //   134: isub           
        //   135: istore          remaining
        //   137: iload           offset
        //   139: iload           read
        //   141: iadd           
        //   142: istore          offset
        //   144: goto            108
        //   147: iload           remaining
        //   149: ifle            168
        //   152: aload           result
        //   154: iload           offset
        //   156: invokestatic    java/util/Arrays.copyOf:([BI)[B
        //   159: dup            
        //   160: ldc             "copyOf(...)"
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   165: goto            298
        //   168: aload_3         /* input */
        //   169: invokevirtual   java/io/FileInputStream.read:()I
        //   172: istore          extraByte
        //   174: iload           extraByte
        //   176: iconst_m1      
        //   177: if_icmpne       185
        //   180: aload           result
        //   182: goto            298
        //   185: new             Lxyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream;
        //   188: dup            
        //   189: sipush          8193
        //   192: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream.<init>:(I)V
        //   195: astore          extra
        //   197: aload           extra
        //   199: iload           extraByte
        //   201: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream.write:(I)V
        //   204: aload_3         /* input */
        //   205: checkcast       Ljava/io/InputStream;
        //   208: aload           extra
        //   210: checkcast       Ljava/io/OutputStream;
        //   213: iconst_0       
        //   214: iconst_2       
        //   215: aconst_null    
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/ByteStreamsKt.copyTo$default:(Ljava/io/InputStream;Ljava/io/OutputStream;IILjava/lang/Object;)J
        //   219: pop2           
        //   220: aload           result
        //   222: arraylength    
        //   223: aload           extra
        //   225: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream.size:()I
        //   228: iadd           
        //   229: istore          resultingSize
        //   231: iload           resultingSize
        //   233: ifge            268
        //   236: new             Ljava/lang/OutOfMemoryError;
        //   239: dup            
        //   240: new             Ljava/lang/StringBuilder;
        //   243: dup            
        //   244: invokespecial   java/lang/StringBuilder.<init>:()V
        //   247: ldc             "File "
        //   249: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   252: aload_0         /* $this$readBytes */
        //   253: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   256: ldc             " is too big to fit in memory."
        //   258: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   261: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   264: invokespecial   java/lang/OutOfMemoryError.<init>:(Ljava/lang/String;)V
        //   267: athrow         
        //   268: aload           extra
        //   270: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream.getBuffer:()[B
        //   273: aload           result
        //   275: iload           resultingSize
        //   277: invokestatic    java/util/Arrays.copyOf:([BI)[B
        //   280: dup            
        //   281: ldc             "copyOf(...)"
        //   283: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   286: aload           result
        //   288: arraylength    
        //   289: iconst_0       
        //   290: aload           extra
        //   292: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/io/ExposingBufferByteArrayOutputStream.size:()I
        //   295: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.copyInto:([B[BIII)[B
        //   298: astore_3        /* input */
        //   299: aload_1        
        //   300: aload_2        
        //   301: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   304: aload_3        
        //   305: goto            321
        //   308: astore_3       
        //   309: aload_3        
        //   310: astore_2       
        //   311: aload_3        
        //   312: athrow         
        //   313: astore_3       
        //   314: aload_1        
        //   315: aload_2        
        //   316: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   319: aload_3        
        //   320: athrow         
        //   321: areturn        
        //    StackMapTable: 00 0A FF 00 60 00 09 07 00 7D 07 00 AD 05 07 00 5D 01 01 04 04 01 00 00 FF 00 0B 00 0B 07 00 7D 07 00 AD 05 07 00 5D 01 01 07 00 D3 00 04 01 01 00 00 26 14 FC 00 10 01 FC 00 52 07 00 E7 FF 00 1D 00 0B 07 00 7D 07 00 AD 05 07 00 5D 01 01 07 00 D3 00 04 01 01 00 01 07 00 D3 FF 00 09 00 03 07 00 7D 07 00 AD 05 00 01 07 00 AB FF 00 04 00 03 07 00 7D 07 00 AD 07 00 AB 00 01 07 00 AB FF 00 07 00 0B 07 00 7D 07 00 AD 05 07 00 D3 01 01 07 00 D3 00 04 01 01 00 01 07 00 D3
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  20     299    308    313    Ljava/lang/Throwable;
        //  20     299    313    321    Any
        //  308    313    313    321    Any
        //  313    314    313    321    Any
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
    
    public static final void writeBytes(@NotNull final File $this$writeBytes, @NotNull final byte[] array) {
        Intrinsics.checkNotNullParameter($this$writeBytes, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        final Closeable $this$closeFinally = new FileOutputStream($this$writeBytes);
        Throwable cause = null;
        try {
            final FileOutputStream it = (FileOutputStream)$this$closeFinally;
            final int n = 0;
            it.write(array);
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    public static final void appendBytes(@NotNull final File $this$appendBytes, @NotNull final byte[] array) {
        Intrinsics.checkNotNullParameter($this$appendBytes, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        final Closeable $this$closeFinally = new FileOutputStream($this$appendBytes, true);
        Throwable cause = null;
        try {
            final FileOutputStream it = (FileOutputStream)$this$closeFinally;
            final int n = 0;
            it.write(array);
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    @NotNull
    public static final String readText(@NotNull final File $this$readText, @NotNull final Charset charset) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* charset */
        //     7: ldc             "charset"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$readText */
        //    13: astore_2       
        //    14: new             Ljava/io/InputStreamReader;
        //    17: dup            
        //    18: new             Ljava/io/FileInputStream;
        //    21: dup            
        //    22: aload_2        
        //    23: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    26: checkcast       Ljava/io/InputStream;
        //    29: aload_1         /* charset */
        //    30: invokespecial   java/io/InputStreamReader.<init>:(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
        //    33: checkcast       Ljava/io/Closeable;
        //    36: astore_2       
        //    37: aconst_null    
        //    38: astore_3       
        //    39: nop            
        //    40: aload_2        
        //    41: checkcast       Ljava/io/InputStreamReader;
        //    44: astore          it
        //    46: iconst_0       
        //    47: istore          $i$a$-use-FilesKt__FileReadWriteKt$readText$1
        //    49: aload           it
        //    51: checkcast       Ljava/io/Reader;
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/TextStreamsKt.readText:(Ljava/io/Reader;)Ljava/lang/String;
        //    57: astore          null
        //    59: aload_2        
        //    60: aload_3        
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    64: aload           4
        //    66: goto            87
        //    69: astore          4
        //    71: aload           4
        //    73: astore_3       
        //    74: aload           4
        //    76: athrow         
        //    77: astore          4
        //    79: aload_2        
        //    80: aload_3        
        //    81: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    84: aload           4
        //    86: athrow         
        //    87: areturn        
        //    StackMapTable: 00 03 FF 00 45 00 04 07 00 7D 07 00 7F 07 00 AD 05 00 01 07 00 AB FF 00 07 00 04 07 00 7D 07 00 7F 07 00 AD 07 00 AB 00 01 07 00 AB FF 00 09 00 06 07 00 7D 07 00 7F 07 00 AD 05 07 01 2F 01 00 01 07 01 2F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  39     59     69     77     Ljava/lang/Throwable;
        //  39     59     77     87     Any
        //  69     77     77     87     Any
        //  77     79     77     87     Any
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
    
    public static final void writeText(@NotNull final File $this$writeText, @NotNull final String text, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter($this$writeText, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Closeable $this$closeFinally = new FileOutputStream($this$writeText);
        Throwable cause = null;
        try {
            final FileOutputStream it = (FileOutputStream)$this$closeFinally;
            final int n = 0;
            writeTextImpl(it, text, charset);
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    public static final void appendText(@NotNull final File $this$appendText, @NotNull final String text, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter($this$appendText, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Closeable $this$closeFinally = new FileOutputStream($this$appendText, true);
        Throwable cause = null;
        try {
            final FileOutputStream it = (FileOutputStream)$this$closeFinally;
            final int n = 0;
            writeTextImpl(it, text, charset);
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    public static final void writeTextImpl(@NotNull final OutputStream $this$writeTextImpl, @NotNull final String text, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter($this$writeTextImpl, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final int chunkSize = 8192;
        if (text.length() < 2 * chunkSize) {
            final byte[] bytes = text.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            $this$writeTextImpl.write(bytes);
            return;
        }
        final CharsetEncoder encoder = newReplaceEncoder(charset);
        final CharBuffer charBuffer = CharBuffer.allocate(chunkSize);
        final int chunkSize2 = chunkSize;
        Intrinsics.checkNotNull(encoder);
        final ByteBuffer byteBuffer = byteBufferForEncoding(chunkSize2, encoder);
        int startIndex = 0;
        int leftover = 0;
        while (startIndex < text.length()) {
            final int copyLength = Math.min(chunkSize - leftover, text.length() - startIndex);
            final int endIndex = startIndex + copyLength;
            final char[] array = charBuffer.array();
            Intrinsics.checkNotNullExpressionValue(array, "array(...)");
            text.getChars(startIndex, endIndex, array, leftover);
            charBuffer.limit();
            final CoderResult it = encoder.encode(charBuffer, byteBuffer, endIndex == text.length());
            final int n = 0;
            if (!it.isUnderflow()) {
                throw new IllegalStateException("Check failed.".toString());
            }
            $this$writeTextImpl.write(byteBuffer.array(), 0, byteBuffer.position());
            if (charBuffer.position() != charBuffer.limit()) {
                charBuffer.put(0, charBuffer.get());
                leftover = 1;
            }
            else {
                leftover = 0;
            }
            charBuffer.clear();
            byteBuffer.clear();
            startIndex = endIndex;
        }
    }
    
    public static final CharsetEncoder newReplaceEncoder(@NotNull final Charset $this$newReplaceEncoder) {
        Intrinsics.checkNotNullParameter($this$newReplaceEncoder, "<this>");
        return $this$newReplaceEncoder.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
    }
    
    @NotNull
    public static final ByteBuffer byteBufferForEncoding(final int chunkSize, @NotNull final CharsetEncoder encoder) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        final int maxBytesPerChar = (int)(float)Math.ceil(encoder.maxBytesPerChar());
        final ByteBuffer allocate = ByteBuffer.allocate(chunkSize * maxBytesPerChar);
        Intrinsics.checkNotNullExpressionValue(allocate, "allocate(...)");
        return allocate;
    }
    
    public static final void forEachBlock(@NotNull final File $this$forEachBlock, @NotNull final Function2<? super byte[], ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter($this$forEachBlock, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        forEachBlock($this$forEachBlock, 4096, action);
    }
    
    public static final void forEachBlock(@NotNull final File $this$forEachBlock, final int blockSize, @NotNull final Function2<? super byte[], ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter($this$forEachBlock, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        final byte[] arr = new byte[RangesKt___RangesKt.coerceAtLeast(blockSize, 512)];
        final Closeable $this$closeFinally = new FileInputStream($this$forEachBlock);
        Throwable cause = null;
        try {
            final FileInputStream input = (FileInputStream)$this$closeFinally;
            final int n = 0;
            while (true) {
                final int size = input.read(arr);
                if (size <= 0) {
                    break;
                }
                action.invoke(arr, size);
            }
            final Unit instance = Unit.INSTANCE;
        }
        catch (final Throwable t) {
            cause = t;
            throw t;
        }
        finally {
            CloseableKt.closeFinally($this$closeFinally, cause);
        }
    }
    
    public static final void forEachLine(@NotNull final File $this$forEachLine, @NotNull final Charset charset, @NotNull final Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter($this$forEachLine, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(action, "action");
        TextStreamsKt.forEachLine(new BufferedReader(new InputStreamReader(new FileInputStream($this$forEachLine), charset)), action);
    }
    
    @InlineOnly
    private static final FileInputStream inputStream(final File $this$inputStream) {
        Intrinsics.checkNotNullParameter($this$inputStream, "<this>");
        return new FileInputStream($this$inputStream);
    }
    
    @InlineOnly
    private static final FileOutputStream outputStream(final File $this$outputStream) {
        Intrinsics.checkNotNullParameter($this$outputStream, "<this>");
        return new FileOutputStream($this$outputStream);
    }
    
    @NotNull
    public static final List<String> readLines(@NotNull final File $this$readLines, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter($this$readLines, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final ArrayList result = new ArrayList();
        forEachLine($this$readLines, charset, (Function1<? super String, Unit>)new FilesKt__FileReadWriteKt$readLines.FilesKt__FileReadWriteKt$readLines$1(result));
        return result;
    }
    
    public static final <T> T useLines(@NotNull final File $this$useLines, @NotNull final Charset charset, @NotNull final Function1<? super Sequence<String>, ? extends T> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* charset */
        //     7: ldc             "charset"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* block */
        //    13: ldc_w           "block"
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: iconst_0       
        //    20: istore_3        /* $i$f$useLines */
        //    21: nop            
        //    22: aload_0         /* $this$useLines */
        //    23: astore          4
        //    25: sipush          8192
        //    28: istore          5
        //    30: aload           4
        //    32: astore          6
        //    34: new             Ljava/io/InputStreamReader;
        //    37: dup            
        //    38: new             Ljava/io/FileInputStream;
        //    41: dup            
        //    42: aload           6
        //    44: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    47: checkcast       Ljava/io/InputStream;
        //    50: aload_1         /* charset */
        //    51: invokespecial   java/io/InputStreamReader.<init>:(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
        //    54: checkcast       Ljava/io/Reader;
        //    57: astore          6
        //    59: aload           6
        //    61: instanceof      Ljava/io/BufferedReader;
        //    64: ifeq            75
        //    67: aload           6
        //    69: checkcast       Ljava/io/BufferedReader;
        //    72: goto            86
        //    75: new             Ljava/io/BufferedReader;
        //    78: dup            
        //    79: aload           6
        //    81: iload           5
        //    83: invokespecial   java/io/BufferedReader.<init>:(Ljava/io/Reader;I)V
        //    86: checkcast       Ljava/io/Closeable;
        //    89: astore          4
        //    91: aconst_null    
        //    92: astore          5
        //    94: nop            
        //    95: aload           4
        //    97: checkcast       Ljava/io/BufferedReader;
        //   100: astore          it
        //   102: iconst_0       
        //   103: istore          $i$a$-use-FilesKt__FileReadWriteKt$useLines$2
        //   105: aload_2         /* block */
        //   106: aload           it
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/TextStreamsKt.lineSequence:(Ljava/io/BufferedReader;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   111: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   116: astore          null
        //   118: iconst_1       
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   122: iconst_1       
        //   123: iconst_1       
        //   124: iconst_0       
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //   128: ifeq            141
        //   131: aload           4
        //   133: aload           5
        //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   138: goto            148
        //   141: aload           4
        //   143: invokeinterface java/io/Closeable.close:()V
        //   148: iconst_1       
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   152: aload           6
        //   154: goto            226
        //   157: astore          6
        //   159: aload           6
        //   161: astore          5
        //   163: aload           6
        //   165: athrow         
        //   166: astore          6
        //   168: iconst_1       
        //   169: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   172: iconst_1       
        //   173: iconst_1       
        //   174: iconst_0       
        //   175: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //   178: ifeq            191
        //   181: aload           4
        //   183: aload           5
        //   185: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   188: goto            219
        //   191: aload           5
        //   193: ifnonnull       206
        //   196: aload           4
        //   198: invokeinterface java/io/Closeable.close:()V
        //   203: goto            219
        //   206: nop            
        //   207: aload           4
        //   209: invokeinterface java/io/Closeable.close:()V
        //   214: goto            219
        //   217: astore          7
        //   219: iconst_1       
        //   220: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   223: aload           6
        //   225: athrow         
        //   226: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/io/File;Ljava/nio/charset/Charset;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence<Ljava/lang/String;>;+TT;>;)TT;
        //    StackMapTable: 00 0B FF 00 4B 00 07 07 00 7D 07 00 7F 07 02 06 01 07 00 7D 01 07 00 72 00 00 4A 07 00 74 FF 00 36 00 08 07 00 7D 07 00 7F 07 02 06 01 07 00 AD 05 07 00 81 01 00 00 06 FF 00 08 00 07 07 00 7D 07 00 7F 07 02 06 01 07 00 AD 05 07 00 81 00 01 07 00 AB FF 00 08 00 07 07 00 7D 07 00 7F 07 02 06 01 07 00 AD 07 00 AB 07 00 81 00 01 07 00 AB FF 00 18 00 07 07 00 7D 07 00 7F 07 02 06 01 07 00 AD 07 00 AB 07 00 AB 00 00 0E 4A 07 00 AB 01 FF 00 06 00 08 07 00 7D 07 00 7F 07 02 06 01 07 00 AD 05 07 00 81 01 00 01 07 00 81
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  94     118    157    166    Ljava/lang/Throwable;
        //  94     118    166    226    Any
        //  157    166    166    226    Any
        //  166    168    166    226    Any
        //  206    214    217    219    Ljava/lang/Throwable;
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
    
    public FilesKt__FileReadWriteKt() {
    }
}

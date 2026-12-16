// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.path;

import java.util.List;
import java.io.InputStream;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.PlatformImplementationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.io.TextStreamsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.nio.charset.CoderResult;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetEncoder;
import xyz.jpenilla.announcerplus.lib.kotlin.io.CloseableKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.nio.CharBuffer;
import java.io.OutputStream;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import java.nio.file.StandardOpenOption;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.BufferedReader;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Charsets;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.WasExperimental;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.io.InputStreamReader;
import java.nio.file.OpenOption;
import java.nio.charset.Charset;
import java.nio.file.Path;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a%\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a%\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u001e\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001a:\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010\u0015\u001a:\u0010\u0016\u001a\u00020\u0017*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010\u0018\u001a=\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00010\u001bH\u0087\b\u00f8\u0001\u0000\u001a&\u0010 \u001a\u00020!*\u00020\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010\"\u001a&\u0010#\u001a\u00020$*\u00020\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020\u0004*\u00020\u0002H\u0087\b\u001a\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0(*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\nH\u0087\b\u001a\u0016\u0010)\u001a\u00020\u001c*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001a0\u0010*\u001a\u00020+*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010,\u001aL\u0010-\u001a\u0002H.\"\u0004\b\u0000\u0010.*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\u0018\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000b\u0012\u0004\u0012\u0002H.0\u001bH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\u00100\u001a.\u00101\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u00102\u001a>\u00103\u001a\u00020\u0002*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u00104\u001a>\u00103\u001a\u00020\u0002*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u00105\u001a7\u00106\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0007¢\u0006\u0002\u00107\u001a0\u00108\u001a\u000209*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0087\b¢\u0006\u0002\u0010:\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006;" }, d2 = { "appendBytes", "", "Ljava/nio/file/Path;", "array", "", "appendLines", "lines", "", "", "charset", "Ljava/nio/charset/Charset;", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "appendText", "text", "bufferedReader", "Ljava/io/BufferedReader;", "bufferSize", "", "options", "", "Ljava/nio/file/OpenOption;", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;I[Ljava/nio/file/OpenOption;)Ljava/io/BufferedReader;", "bufferedWriter", "Ljava/io/BufferedWriter;", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;I[Ljava/nio/file/OpenOption;)Ljava/io/BufferedWriter;", "forEachLine", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "line", "inputStream", "Ljava/io/InputStream;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;", "outputStream", "Ljava/io/OutputStream;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStream;", "readBytes", "readLines", "", "readText", "reader", "Ljava/io/InputStreamReader;", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/io/InputStreamReader;", "useLines", "T", "block", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "writeBytes", "(Ljava/nio/file/Path;[B[Ljava/nio/file/OpenOption;)V", "writeLines", "(Ljava/nio/file/Path;Ljava/lang/Iterable;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;", "(Ljava/nio/file/Path;Lkotlin/sequences/Sequence;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;", "writeText", "(Ljava/nio/file/Path;Ljava/lang/CharSequence;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)V", "writer", "Ljava/io/OutputStreamWriter;", "(Ljava/nio/file/Path;Ljava/nio/charset/Charset;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStreamWriter;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk7" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/path/PathsKt")
@SourceDebugExtension({ "SMAP\nPathReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,346:1\n1#2:347\n1#2:352\n54#3,4:348\n1317#4,2:353\n*S KotlinDebug\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n*L\n219#1:352\n219#1:348,4\n219#1:353,2\n*E\n" })
class PathsKt__PathReadWriteKt
{
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final InputStreamReader reader(final Path $this$reader, final Charset charset, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$reader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        return new InputStreamReader(Files.newInputStream($this$reader, (OpenOption[])Arrays.copyOf(options, options.length)), charset);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final BufferedReader bufferedReader(final Path $this$bufferedReader, final Charset charset, final int bufferSize, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$bufferedReader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream($this$bufferedReader, (OpenOption[])Arrays.copyOf(options, options.length)), charset), bufferSize);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final OutputStreamWriter writer(final Path $this$writer, final Charset charset, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$writer, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        return new OutputStreamWriter(Files.newOutputStream($this$writer, (OpenOption[])Arrays.copyOf(options, options.length)), charset);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final BufferedWriter bufferedWriter(final Path $this$bufferedWriter, final Charset charset, final int bufferSize, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$bufferedWriter, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream($this$bufferedWriter, (OpenOption[])Arrays.copyOf(options, options.length)), charset), bufferSize);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final byte[] readBytes(final Path $this$readBytes) throws IOException {
        Intrinsics.checkNotNullParameter($this$readBytes, "<this>");
        final byte[] allBytes = Files.readAllBytes($this$readBytes);
        Intrinsics.checkNotNullExpressionValue(allBytes, "readAllBytes(...)");
        return allBytes;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final void writeBytes(final Path $this$writeBytes, final byte[] array, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeBytes, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        Intrinsics.checkNotNullParameter(options, "options");
        Files.write($this$writeBytes, array, (OpenOption[])Arrays.copyOf(options, options.length));
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final void appendBytes(final Path $this$appendBytes, final byte[] array) throws IOException {
        Intrinsics.checkNotNullParameter($this$appendBytes, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        Files.write($this$appendBytes, array, StandardOpenOption.APPEND);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @NotNull
    public static final String readText(@NotNull final Path $this$readText, @NotNull final Charset charset) throws IOException {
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
        //    14: iconst_0       
        //    15: anewarray       Ljava/nio/file/OpenOption;
        //    18: astore_3       
        //    19: new             Ljava/io/InputStreamReader;
        //    22: dup            
        //    23: aload_2        
        //    24: aload_3        
        //    25: aload_3        
        //    26: arraylength    
        //    27: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    30: checkcast       [Ljava/nio/file/OpenOption;
        //    33: invokestatic    java/nio/file/Files.newInputStream:(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;
        //    36: aload_1         /* charset */
        //    37: invokespecial   java/io/InputStreamReader.<init>:(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
        //    40: checkcast       Ljava/io/Closeable;
        //    43: astore_2       
        //    44: aconst_null    
        //    45: astore_3       
        //    46: nop            
        //    47: aload_2        
        //    48: checkcast       Ljava/io/InputStreamReader;
        //    51: astore          it
        //    53: iconst_0       
        //    54: istore          $i$a$-use-PathsKt__PathReadWriteKt$readText$1
        //    56: aload           it
        //    58: checkcast       Ljava/io/Reader;
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/TextStreamsKt.readText:(Ljava/io/Reader;)Ljava/lang/String;
        //    64: astore          null
        //    66: aload_2        
        //    67: aload_3        
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    71: aload           4
        //    73: goto            94
        //    76: astore          4
        //    78: aload           4
        //    80: astore_3       
        //    81: aload           4
        //    83: athrow         
        //    84: astore          4
        //    86: aload_2        
        //    87: aload_3        
        //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    91: aload           4
        //    93: athrow         
        //    94: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 03 FF 00 4C 00 04 07 00 CB 07 00 CD 07 00 BE 05 00 01 07 00 BC FF 00 07 00 04 07 00 CB 07 00 CD 07 00 BE 07 00 BC 00 01 07 00 BC FF 00 09 00 06 07 00 CB 07 00 CD 07 00 BE 05 07 00 CF 01 00 01 07 00 CF
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  46     66     76     84     Ljava/lang/Throwable;
        //  46     66     84     94     Any
        //  76     84     84     94     Any
        //  84     86     84     94     Any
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
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    public static final void writeText(@NotNull final Path $this$writeText, @NotNull final CharSequence text, @NotNull final Charset charset, @NotNull final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeText, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        final Closeable $this$closeFinally = Files.newOutputStream($this$writeText, (OpenOption[])Arrays.copyOf(options, options.length));
        Throwable cause = null;
        try {
            final OutputStream out = (OutputStream)$this$closeFinally;
            final int n = 0;
            if (text instanceof String) {
                Intrinsics.checkNotNull(out);
                FilesKt__FileReadWriteKt.writeTextImpl(out, (String)text, charset);
            }
            else {
                final CharsetEncoder encoder = FilesKt__FileReadWriteKt.newReplaceEncoder(charset);
                final CharBuffer charBuffer = (text instanceof CharBuffer) ? ((CharBuffer)text).asReadOnlyBuffer() : CharBuffer.wrap(text);
                final int min = Math.min(text.length(), 8192);
                Intrinsics.checkNotNull(encoder);
                final ByteBuffer byteBuffer = FilesKt__FileReadWriteKt.byteBufferForEncoding(min, encoder);
                while (charBuffer.hasRemaining()) {
                    final CoderResult it = encoder.encode(charBuffer, byteBuffer, true);
                    final int n2 = 0;
                    if (it.isError()) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    out.write(byteBuffer.array(), 0, byteBuffer.position());
                    byteBuffer.clear();
                }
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
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    public static final void appendText(@NotNull final Path $this$appendText, @NotNull final CharSequence text, @NotNull final Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter($this$appendText, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        writeText($this$appendText, text, charset, StandardOpenOption.APPEND);
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final void forEachLine(final Path $this$forEachLine, final Charset charset, final Function1<? super String, Unit> action) throws IOException {
        Intrinsics.checkNotNullParameter($this$forEachLine, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(action, "action");
        final BufferedReader bufferedReader = Files.newBufferedReader($this$forEachLine, charset);
        Intrinsics.checkNotNullExpressionValue(bufferedReader, "newBufferedReader(...)");
        final Reader $this$useLines$iv = bufferedReader;
        final int $i$f$useLines = 0;
        final Closeable closeable = $this$useLines$iv;
        Throwable t = null;
        try {
            final BufferedReader it$iv = (BufferedReader)closeable;
            final int n = 0;
            final Sequence it = TextStreamsKt.lineSequence(it$iv);
            final int n2 = 0;
            final Sequence $this$forEach$iv = it;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                action.invoke((Object)element$iv);
            }
            final Unit instance = Unit.INSTANCE;
            InlineMarker.finallyStart(1);
            if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 1, 0)) {
                CloseableKt.closeFinally(closeable, t);
            }
            else {
                closeable.close();
            }
            InlineMarker.finallyEnd(1);
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            InlineMarker.finallyStart(1);
            if (PlatformImplementationsKt.apiVersionIsAtLeast(1, 1, 0)) {
                CloseableKt.closeFinally(closeable, t);
            }
            else if (t == null) {
                closeable.close();
            }
            else {
                try {
                    closeable.close();
                }
                catch (final Throwable t3) {}
            }
            InlineMarker.finallyEnd(1);
        }
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final InputStream inputStream(final Path $this$inputStream, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$inputStream, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        final InputStream inputStream = Files.newInputStream($this$inputStream, (OpenOption[])Arrays.copyOf(options, options.length));
        Intrinsics.checkNotNullExpressionValue(inputStream, "newInputStream(...)");
        return inputStream;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final OutputStream outputStream(final Path $this$outputStream, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$outputStream, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        final OutputStream outputStream = Files.newOutputStream($this$outputStream, (OpenOption[])Arrays.copyOf(options, options.length));
        Intrinsics.checkNotNullExpressionValue(outputStream, "newOutputStream(...)");
        return outputStream;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final List<String> readLines(final Path $this$readLines, final Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter($this$readLines, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final List<String> allLines = Files.readAllLines($this$readLines, charset);
        Intrinsics.checkNotNullExpressionValue(allLines, "readAllLines(...)");
        return allLines;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final <T> T useLines(final Path $this$useLines, final Charset charset, final Function1<? super Sequence<String>, ? extends T> block) throws IOException {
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
        //    19: nop            
        //    20: aload_0         /* $this$useLines */
        //    21: aload_1         /* charset */
        //    22: invokestatic    java/nio/file/Files.newBufferedReader:(Ljava/nio/file/Path;Ljava/nio/charset/Charset;)Ljava/io/BufferedReader;
        //    25: checkcast       Ljava/io/Closeable;
        //    28: astore_3       
        //    29: aconst_null    
        //    30: astore          4
        //    32: nop            
        //    33: aload_3        
        //    34: checkcast       Ljava/io/BufferedReader;
        //    37: astore          it
        //    39: iconst_0       
        //    40: istore          $i$a$-use-PathsKt__PathReadWriteKt$useLines$2
        //    42: aload_2         /* block */
        //    43: aload           it
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    48: aload           it
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/TextStreamsKt.lineSequence:(Ljava/io/BufferedReader;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    53: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    58: astore          null
        //    60: iconst_1       
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    64: iconst_1       
        //    65: iconst_1       
        //    66: iconst_0       
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //    70: ifeq            82
        //    73: aload_3        
        //    74: aload           4
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    79: goto            92
        //    82: aload_3        
        //    83: ifnull          92
        //    86: aload_3        
        //    87: invokeinterface java/io/Closeable.close:()V
        //    92: iconst_1       
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    96: aload           5
        //    98: goto            171
        //   101: astore          5
        //   103: aload           5
        //   105: astore          4
        //   107: aload           5
        //   109: athrow         
        //   110: astore          5
        //   112: iconst_1       
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   116: iconst_1       
        //   117: iconst_1       
        //   118: iconst_0       
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //   122: ifeq            134
        //   125: aload_3        
        //   126: aload           4
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   131: goto            164
        //   134: aload_3        
        //   135: ifnull          164
        //   138: aload           4
        //   140: ifnonnull       152
        //   143: aload_3        
        //   144: invokeinterface java/io/Closeable.close:()V
        //   149: goto            164
        //   152: nop            
        //   153: aload_3        
        //   154: invokeinterface java/io/Closeable.close:()V
        //   159: goto            164
        //   162: astore          6
        //   164: iconst_1       
        //   165: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   168: aload           5
        //   170: athrow         
        //   171: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/nio/file/Path;Ljava/nio/charset/Charset;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence<Ljava/lang/String;>;+TT;>;)TT;
        //    StackMapTable: 00 09 FF 00 52 00 07 07 00 CB 07 00 CD 07 01 5C 07 00 BE 05 07 00 04 01 00 00 09 FF 00 08 00 05 07 00 CB 07 00 CD 07 01 5C 07 00 BE 05 00 01 07 00 BC FF 00 08 00 05 07 00 CB 07 00 CD 07 01 5C 07 00 BE 07 00 BC 00 01 07 00 BC FC 00 17 07 00 BC 11 49 07 00 BC 01 FF 00 06 00 07 07 00 CB 07 00 CD 07 01 5C 07 00 BE 05 07 00 04 01 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  32     60     101    110    Ljava/lang/Throwable;
        //  32     60     110    171    Any
        //  101    110    110    171    Any
        //  110    112    110    171    Any
        //  152    159    162    164    Ljava/lang/Throwable;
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
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final Path writeLines(final Path $this$writeLines, final Iterable<? extends CharSequence> lines, final Charset charset, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeLines, "<this>");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        final Path write = Files.write($this$writeLines, lines, charset, (OpenOption[])Arrays.copyOf(options, options.length));
        Intrinsics.checkNotNullExpressionValue(write, "write(...)");
        return write;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final Path writeLines(final Path $this$writeLines, final Sequence<? extends CharSequence> lines, final Charset charset, final OpenOption... options) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeLines, "<this>");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(options, "options");
        final Path write = Files.write($this$writeLines, SequencesKt___SequencesKt.asIterable(lines), charset, (OpenOption[])Arrays.copyOf(options, options.length));
        Intrinsics.checkNotNullExpressionValue(write, "write(...)");
        return write;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final Path appendLines(final Path $this$appendLines, final Iterable<? extends CharSequence> lines, final Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter($this$appendLines, "<this>");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Path write = Files.write($this$appendLines, lines, charset, StandardOpenOption.APPEND);
        Intrinsics.checkNotNullExpressionValue(write, "write(...)");
        return write;
    }
    
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = { ExperimentalPathApi.class })
    @InlineOnly
    private static final Path appendLines(final Path $this$appendLines, final Sequence<? extends CharSequence> lines, final Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter($this$appendLines, "<this>");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Path write = Files.write($this$appendLines, SequencesKt___SequencesKt.asIterable(lines), charset, StandardOpenOption.APPEND);
        Intrinsics.checkNotNullExpressionValue(write, "write(...)");
        return write;
    }
    
    public PathsKt__PathReadWriteKt() {
    }
}

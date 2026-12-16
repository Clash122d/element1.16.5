// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io;

import xyz.jpenilla.announcerplus.lib.kotlin.text.Charsets;
import java.nio.charset.Charset;
import java.net.URL;
import java.io.StringWriter;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.io.Closeable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import java.io.BufferedWriter;
import java.io.Writer;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.io.BufferedReader;
import java.io.Reader;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0017\u0010\u0000\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001c\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r\u001a\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010*\u00020\u0001\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0013\u001a\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015*\u00020\u0002\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\u0002\u001a\u0017\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0087\b\u001a\r\u0010\u0019\u001a\u00020\u001a*\u00020\u000eH\u0087\b\u001aB\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c*\u00020\u00022\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0004\u0012\u0002H\u001c0\rH\u0086\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f" }, d2 = { "buffered", "Ljava/io/BufferedReader;", "Ljava/io/Reader;", "bufferSize", "", "Ljava/io/BufferedWriter;", "Ljava/io/Writer;", "copyTo", "", "out", "forEachLine", "", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "lineSequence", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "readBytes", "", "Ljava/net/URL;", "readLines", "", "readText", "charset", "Ljava/nio/charset/Charset;", "reader", "Ljava/io/StringReader;", "useLines", "T", "block", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@JvmName(name = "TextStreamsKt")
@SourceDebugExtension({ "SMAP\nReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,157:1\n54#1,4:158\n1#2:162\n1#2:165\n1317#3,2:163\n*S KotlinDebug\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n*L\n35#1:158,4\n35#1:162\n35#1:163,2\n*E\n" })
public final class TextStreamsKt
{
    @InlineOnly
    private static final BufferedReader buffered(final Reader $this$buffered, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$buffered, "<this>");
        return (BufferedReader)(($this$buffered instanceof BufferedReader) ? $this$buffered : new BufferedReader($this$buffered, bufferSize));
    }
    
    @InlineOnly
    private static final BufferedWriter buffered(final Writer $this$buffered, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$buffered, "<this>");
        return (BufferedWriter)(($this$buffered instanceof BufferedWriter) ? $this$buffered : new BufferedWriter($this$buffered, bufferSize));
    }
    
    public static final void forEachLine(@NotNull final Reader $this$forEachLine, @NotNull final Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter($this$forEachLine, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        final Reader $this$useLines$iv = $this$forEachLine;
        final int $i$f$useLines = 0;
        final Reader in = $this$useLines$iv;
        final int sz = 8192;
        final Closeable $this$closeFinally = (in instanceof BufferedReader) ? in : new BufferedReader(in, sz);
        Throwable cause = null;
        try {
            final BufferedReader it$iv = (BufferedReader)$this$closeFinally;
            final int n = 0;
            final Sequence it = lineSequence(it$iv);
            final int n2 = 0;
            final Sequence $this$forEach$iv = it;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                action.invoke((Object)element$iv);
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
    
    @NotNull
    public static final List<String> readLines(@NotNull final Reader $this$readLines) {
        Intrinsics.checkNotNullParameter($this$readLines, "<this>");
        final ArrayList result = new ArrayList();
        forEachLine($this$readLines, (Function1<? super String, Unit>)new TextStreamsKt$readLines.TextStreamsKt$readLines$1(result));
        return result;
    }
    
    public static final <T> T useLines(@NotNull final Reader $this$useLines, @NotNull final Function1<? super Sequence<String>, ? extends T> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* block */
        //     7: ldc             "block"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_2        /* $i$f$useLines */
        //    14: nop            
        //    15: aload_0         /* $this$useLines */
        //    16: astore_3       
        //    17: sipush          8192
        //    20: istore          4
        //    22: aload_3        
        //    23: instanceof      Ljava/io/BufferedReader;
        //    26: ifeq            36
        //    29: aload_3        
        //    30: checkcast       Ljava/io/BufferedReader;
        //    33: goto            46
        //    36: new             Ljava/io/BufferedReader;
        //    39: dup            
        //    40: aload_3        
        //    41: iload           4
        //    43: invokespecial   java/io/BufferedReader.<init>:(Ljava/io/Reader;I)V
        //    46: checkcast       Ljava/io/Closeable;
        //    49: astore_3       
        //    50: aconst_null    
        //    51: astore          4
        //    53: nop            
        //    54: aload_3        
        //    55: checkcast       Ljava/io/BufferedReader;
        //    58: astore          it
        //    60: iconst_0       
        //    61: istore          $i$a$-use-TextStreamsKt$useLines$2
        //    63: aload_1         /* block */
        //    64: aload           it
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/TextStreamsKt.lineSequence:(Ljava/io/BufferedReader;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    69: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    74: astore          null
        //    76: iconst_1       
        //    77: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    80: iconst_1       
        //    81: iconst_1       
        //    82: iconst_0       
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //    86: ifeq            98
        //    89: aload_3        
        //    90: aload           4
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    95: goto            104
        //    98: aload_3        
        //    99: invokeinterface java/io/Closeable.close:()V
        //   104: iconst_1       
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   108: aload           5
        //   110: goto            179
        //   113: astore          5
        //   115: aload           5
        //   117: astore          4
        //   119: aload           5
        //   121: athrow         
        //   122: astore          5
        //   124: iconst_1       
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   128: iconst_1       
        //   129: iconst_1       
        //   130: iconst_0       
        //   131: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementationsKt.apiVersionIsAtLeast:(III)Z
        //   134: ifeq            146
        //   137: aload_3        
        //   138: aload           4
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   143: goto            172
        //   146: aload           4
        //   148: ifnonnull       160
        //   151: aload_3        
        //   152: invokeinterface java/io/Closeable.close:()V
        //   157: goto            172
        //   160: nop            
        //   161: aload_3        
        //   162: invokeinterface java/io/Closeable.close:()V
        //   167: goto            172
        //   170: astore          6
        //   172: iconst_1       
        //   173: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   176: aload           5
        //   178: athrow         
        //   179: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/io/Reader;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence<Ljava/lang/String;>;+TT;>;)TT;
        //    StackMapTable: 00 0B FE 00 24 01 07 00 58 01 49 07 00 40 FF 00 33 00 07 07 00 58 07 00 5A 01 07 00 5C 05 07 00 04 01 00 00 05 FF 00 08 00 05 07 00 58 07 00 5A 01 07 00 5C 05 00 01 07 00 55 FF 00 08 00 05 07 00 58 07 00 5A 01 07 00 5C 07 00 55 00 01 07 00 55 FC 00 17 07 00 55 0D 49 07 00 55 01 FF 00 06 00 07 07 00 58 07 00 5A 01 07 00 5C 05 07 00 04 01 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  53     76     113    122    Ljava/lang/Throwable;
        //  53     76     122    179    Any
        //  113    122    122    179    Any
        //  122    124    122    179    Any
        //  160    167    170    172    Ljava/lang/Throwable;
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
    
    @InlineOnly
    private static final StringReader reader(final String $this$reader) {
        Intrinsics.checkNotNullParameter($this$reader, "<this>");
        return new StringReader($this$reader);
    }
    
    @NotNull
    public static final Sequence<String> lineSequence(@NotNull final BufferedReader $this$lineSequence) {
        Intrinsics.checkNotNullParameter($this$lineSequence, "<this>");
        return SequencesKt__SequencesKt.constrainOnce((Sequence<? extends String>)new LinesSequence($this$lineSequence));
    }
    
    @NotNull
    public static final String readText(@NotNull final Reader $this$readText) {
        Intrinsics.checkNotNullParameter($this$readText, "<this>");
        final StringWriter buffer = new StringWriter();
        copyTo$default($this$readText, buffer, 0, 2, null);
        final String string = buffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    public static final long copyTo(@NotNull final Reader $this$copyTo, @NotNull final Writer out, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$copyTo, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        long charsCopied = 0L;
        final char[] buffer = new char[bufferSize];
        for (int chars = $this$copyTo.read(buffer); chars >= 0; chars = $this$copyTo.read(buffer)) {
            out.write(buffer, 0, chars);
            charsCopied += chars;
        }
        return charsCopied;
    }
    
    public static /* synthetic */ long copyTo$default(final Reader $this$copyTo, final Writer out, int bufferSize, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            bufferSize = 8192;
        }
        return copyTo($this$copyTo, out, bufferSize);
    }
    
    @InlineOnly
    private static final String readText(final URL $this$readText, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$readText, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(readBytes($this$readText), charset);
    }
    
    @NotNull
    public static final byte[] readBytes(@NotNull final URL $this$readBytes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$readBytes */
        //     7: invokevirtual   java/net/URL.openStream:()Ljava/io/InputStream;
        //    10: checkcast       Ljava/io/Closeable;
        //    13: astore_1       
        //    14: aconst_null    
        //    15: astore_2       
        //    16: nop            
        //    17: aload_1        
        //    18: checkcast       Ljava/io/InputStream;
        //    21: astore_3       
        //    22: iconst_0       
        //    23: istore          $i$a$-use-TextStreamsKt$readBytes$1
        //    25: aload_3        
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    29: aload_3        
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/ByteStreamsKt.readBytes:(Ljava/io/InputStream;)[B
        //    33: astore_3       
        //    34: aload_1        
        //    35: aload_2        
        //    36: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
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
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    54: aload_3        
        //    55: athrow         
        //    56: areturn        
        //    StackMapTable: 00 03 FF 00 2B 00 03 07 01 04 07 00 5C 05 00 01 07 00 55 FF 00 04 00 03 07 01 04 07 00 5C 07 00 55 00 01 07 00 55 FF 00 07 00 05 07 01 04 07 00 5C 05 07 01 15 01 00 01 07 01 15
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  16     34     43     48     Ljava/lang/Throwable;
        //  16     34     48     56     Any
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
}

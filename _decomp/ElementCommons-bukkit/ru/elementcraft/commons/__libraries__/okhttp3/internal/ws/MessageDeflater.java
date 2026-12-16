// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.ws;

import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import ru.elementcraft.commons.__libraries__.okio.DeflaterSink;
import java.util.zip.Deflater;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.Metadata;
import java.io.Closeable;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006J\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater;", "Ljava/io/Closeable;", "noContextTakeover", "", "(Z)V", "deflatedBytes", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "deflater", "Ljava/util/zip/Deflater;", "deflaterSink", "Lru/elementcraft/commons/__libraries__/okio/DeflaterSink;", "close", "", "deflate", "buffer", "endsWith", "suffix", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "okhttp" })
public final class MessageDeflater implements Closeable
{
    private final boolean noContextTakeover;
    @NotNull
    private final Buffer deflatedBytes;
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final DeflaterSink deflaterSink;
    
    public MessageDeflater(final boolean noContextTakeover) {
        this.noContextTakeover = noContextTakeover;
        this.deflatedBytes = new Buffer();
        this.deflater = new Deflater(-1, true);
        this.deflaterSink = new DeflaterSink((Sink)this.deflatedBytes, this.deflater);
    }
    
    public final void deflate(@NotNull final Buffer buffer) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "buffer"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    10: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    13: lconst_0       
        //    14: lcmp           
        //    15: ifne            22
        //    18: iconst_1       
        //    19: goto            23
        //    22: iconst_0       
        //    23: ifne            41
        //    26: ldc             "Failed requirement."
        //    28: astore_3       
        //    29: new             Ljava/lang/IllegalArgumentException;
        //    32: dup            
        //    33: aload_3        
        //    34: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    37: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    40: athrow         
        //    41: aload_0         /* this */
        //    42: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.noContextTakeover:Z
        //    45: ifeq            55
        //    48: aload_0         /* this */
        //    49: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflater:Ljava/util/zip/Deflater;
        //    52: invokevirtual   java/util/zip/Deflater.reset:()V
        //    55: aload_0         /* this */
        //    56: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflaterSink:Lru/elementcraft/commons/__libraries__/okio/DeflaterSink;
        //    59: aload_1         /* buffer */
        //    60: aload_1         /* buffer */
        //    61: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    64: invokevirtual   ru/elementcraft/commons/__libraries__/okio/DeflaterSink.write:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)V
        //    67: aload_0         /* this */
        //    68: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflaterSink:Lru/elementcraft/commons/__libraries__/okio/DeflaterSink;
        //    71: invokevirtual   ru/elementcraft/commons/__libraries__/okio/DeflaterSink.flush:()V
        //    74: aload_0         /* this */
        //    75: aload_0         /* this */
        //    76: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    79: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflaterKt.access$getEMPTY_DEFLATE_BLOCK$p:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //    82: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.endsWith:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Lru/elementcraft/commons/__libraries__/okio/ByteString;)Z
        //    85: ifeq            173
        //    88: aload_0         /* this */
        //    89: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    92: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    95: iconst_4       
        //    96: i2l            
        //    97: lsub           
        //    98: lstore_2        /* newSize */
        //    99: aload_0         /* this */
        //   100: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   103: aconst_null    
        //   104: iconst_1       
        //   105: aconst_null    
        //   106: invokestatic    ru/elementcraft/commons/__libraries__/okio/Buffer.readAndWriteUnsafe$default:(Lru/elementcraft/commons/__libraries__/okio/Buffer;Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;ILjava/lang/Object;)Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;
        //   109: checkcast       Ljava/io/Closeable;
        //   112: astore          4
        //   114: aconst_null    
        //   115: astore          5
        //   117: nop            
        //   118: aload           4
        //   120: checkcast       Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;
        //   123: astore          cursor
        //   125: iconst_0       
        //   126: istore          $i$a$-use-MessageDeflater$deflate$1
        //   128: aload           cursor
        //   130: lload_2         /* newSize */
        //   131: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor.resizeBuffer:(J)J
        //   134: lstore          null
        //   136: aload           4
        //   138: aload           5
        //   140: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   143: lload           6
        //   145: goto            169
        //   148: astore          6
        //   150: aload           6
        //   152: astore          5
        //   154: aload           6
        //   156: athrow         
        //   157: astore          6
        //   159: aload           4
        //   161: aload           5
        //   163: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   166: aload           6
        //   168: athrow         
        //   169: pop2           
        //   170: goto            182
        //   173: aload_0         /* this */
        //   174: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   177: iconst_0       
        //   178: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeByte:(I)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   181: pop            
        //   182: aload_1         /* buffer */
        //   183: aload_0         /* this */
        //   184: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   187: aload_0         /* this */
        //   188: getfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/ws/MessageDeflater.deflatedBytes:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   191: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   194: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.write:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)V
        //   197: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 09 16 40 01 11 0D FF 00 5C 00 05 07 00 02 07 00 28 04 07 00 06 05 00 01 07 00 4A FF 00 08 00 05 07 00 02 07 00 28 04 07 00 06 07 00 4A 00 01 07 00 4A FF 00 0B 00 07 07 00 02 07 00 28 04 07 00 06 05 04 01 00 01 04 FF 00 03 00 02 07 00 02 07 00 28 00 00 08
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  117    136    148    157    Ljava/lang/Throwable;
        //  117    136    157    169    Any
        //  148    157    157    169    Any
        //  157    159    157    169    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:552)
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
    
    @Override
    public void close() throws IOException {
        this.deflaterSink.close();
    }
    
    private final boolean endsWith(final Buffer $this$endsWith, final ByteString suffix) {
        return $this$endsWith.rangeEquals($this$endsWith.size() - suffix.size(), suffix);
    }
}

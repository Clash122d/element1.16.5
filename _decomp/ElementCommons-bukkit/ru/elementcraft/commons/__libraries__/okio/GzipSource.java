// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.util.Arrays;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/GzipSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "source", "(Lokio/Source;)V", "crc", "Ljava/util/zip/CRC32;", "inflater", "Ljava/util/zip/Inflater;", "inflaterSource", "Lru/elementcraft/commons/__libraries__/okio/InflaterSource;", "section", "", "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;", "checkEqual", "", "name", "", "expected", "", "actual", "close", "consumeHeader", "consumeTrailer", "read", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "byteCount", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "updateCrc", "buffer", "offset", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,220:1\n1#2:221\n62#3:222\n62#3:224\n62#3:226\n62#3:227\n62#3:228\n62#3:230\n62#3:232\n202#4:223\n202#4:225\n202#4:229\n202#4:231\n89#5:233\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n105#1:222\n107#1:224\n119#1:226\n120#1:227\n122#1:228\n133#1:230\n144#1:232\n106#1:223\n117#1:225\n130#1:229\n141#1:231\n187#1:233\n*E\n" })
public final class GzipSource implements Source
{
    private byte section;
    @NotNull
    private final RealBufferedSource source;
    @NotNull
    private final Inflater inflater;
    @NotNull
    private final InflaterSource inflaterSource;
    @NotNull
    private final CRC32 crc;
    
    public GzipSource(@NotNull final Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = new RealBufferedSource(source);
        this.inflater = new Inflater(true);
        this.inflaterSource = new InflaterSource(this.source, this.inflater);
        this.crc = new CRC32();
    }
    
    @Override
    public long read(@NotNull final Buffer sink, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0L) {
            return 0L;
        }
        if (this.section == 0) {
            this.consumeHeader();
            this.section = 1;
        }
        if (this.section == 1) {
            final long offset = sink.size();
            final long result = this.inflaterSource.read(sink, byteCount);
            if (result != -1L) {
                this.updateCrc(sink, offset, result);
                return result;
            }
            this.section = 2;
        }
        if (this.section == 2) {
            this.consumeTrailer();
            this.section = 3;
            if (!this.source.exhausted()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
    
    private final void consumeHeader() throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //     4: ldc2_w          10
        //     7: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.require:(J)V
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //    14: astore_2        /* this_$iv */
        //    15: iconst_0       
        //    16: istore_3        /* $i$f$getBuffer */
        //    17: aload_2         /* this_$iv */
        //    18: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    21: ldc2_w          3
        //    24: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //    27: istore_1        /* flags */
        //    28: iload_1         /* flags */
        //    29: istore_3       
        //    30: iconst_1       
        //    31: istore          bit$iv
        //    33: iconst_0       
        //    34: istore          $i$f$getBit
        //    36: iload_3         /* $this$getBit$iv */
        //    37: iload           bit$iv
        //    39: ishr           
        //    40: iconst_1       
        //    41: iand           
        //    42: iconst_1       
        //    43: if_icmpne       50
        //    46: iconst_1       
        //    47: goto            51
        //    50: iconst_0       
        //    51: istore_2        /* fhcrc */
        //    52: iload_2         /* fhcrc */
        //    53: ifeq            76
        //    56: aload_0         /* this */
        //    57: aload_0         /* this */
        //    58: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //    61: astore_3        /* this_$iv */
        //    62: iconst_0       
        //    63: istore          $i$f$getBuffer
        //    65: aload_3         /* this_$iv */
        //    66: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //    69: lconst_0       
        //    70: ldc2_w          10
        //    73: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.updateCrc:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)V
        //    76: aload_0         /* this */
        //    77: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //    80: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.readShort:()S
        //    83: istore_3        /* id1id2 */
        //    84: aload_0         /* this */
        //    85: ldc             "ID1ID2"
        //    87: sipush          8075
        //    90: iload_3         /* id1id2 */
        //    91: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.checkEqual:(Ljava/lang/String;II)V
        //    94: aload_0         /* this */
        //    95: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //    98: ldc2_w          8
        //   101: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.skip:(J)V
        //   104: iload_1         /* flags */
        //   105: istore          4
        //   107: iconst_2       
        //   108: istore          bit$iv
        //   110: iconst_0       
        //   111: istore          $i$f$getBit
        //   113: iload           $this$getBit$iv
        //   115: iload           bit$iv
        //   117: ishr           
        //   118: iconst_1       
        //   119: iand           
        //   120: iconst_1       
        //   121: if_icmpne       128
        //   124: iconst_1       
        //   125: goto            129
        //   128: iconst_0       
        //   129: ifeq            234
        //   132: aload_0         /* this */
        //   133: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   136: ldc2_w          2
        //   139: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.require:(J)V
        //   142: iload_2         /* fhcrc */
        //   143: ifeq            168
        //   146: aload_0         /* this */
        //   147: aload_0         /* this */
        //   148: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   151: astore          this_$iv
        //   153: iconst_0       
        //   154: istore          $i$f$getBuffer
        //   156: aload           this_$iv
        //   158: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   161: lconst_0       
        //   162: ldc2_w          2
        //   165: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.updateCrc:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)V
        //   168: aload_0         /* this */
        //   169: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   172: astore          this_$iv
        //   174: iconst_0       
        //   175: istore          $i$f$getBuffer
        //   177: aload           this_$iv
        //   179: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   182: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readShortLe:()S
        //   185: ldc             65535
        //   187: iand           
        //   188: i2l            
        //   189: lstore          xlen
        //   191: aload_0         /* this */
        //   192: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   195: lload           xlen
        //   197: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.require:(J)V
        //   200: iload_2         /* fhcrc */
        //   201: ifeq            225
        //   204: aload_0         /* this */
        //   205: aload_0         /* this */
        //   206: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   209: astore          this_$iv
        //   211: iconst_0       
        //   212: istore          $i$f$getBuffer
        //   214: aload           this_$iv
        //   216: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   219: lconst_0       
        //   220: lload           xlen
        //   222: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.updateCrc:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)V
        //   225: aload_0         /* this */
        //   226: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   229: lload           xlen
        //   231: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.skip:(J)V
        //   234: iload_1         /* flags */
        //   235: istore          4
        //   237: iconst_3       
        //   238: istore          bit$iv
        //   240: iconst_0       
        //   241: istore          $i$f$getBit
        //   243: iload           $this$getBit$iv
        //   245: iload           bit$iv
        //   247: ishr           
        //   248: iconst_1       
        //   249: iand           
        //   250: iconst_1       
        //   251: if_icmpne       258
        //   254: iconst_1       
        //   255: goto            259
        //   258: iconst_0       
        //   259: ifeq            327
        //   262: aload_0         /* this */
        //   263: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   266: iconst_0       
        //   267: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.indexOf:(B)J
        //   270: lstore          index
        //   272: lload           index
        //   274: ldc2_w          -1
        //   277: lcmp           
        //   278: ifne            289
        //   281: new             Ljava/io/EOFException;
        //   284: dup            
        //   285: invokespecial   java/io/EOFException.<init>:()V
        //   288: athrow         
        //   289: iload_2         /* fhcrc */
        //   290: ifeq            316
        //   293: aload_0         /* this */
        //   294: aload_0         /* this */
        //   295: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   298: astore          this_$iv
        //   300: iconst_0       
        //   301: istore          $i$f$getBuffer
        //   303: aload           this_$iv
        //   305: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   308: lconst_0       
        //   309: lload           index
        //   311: lconst_1       
        //   312: ladd           
        //   313: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.updateCrc:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)V
        //   316: aload_0         /* this */
        //   317: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   320: lload           index
        //   322: lconst_1       
        //   323: ladd           
        //   324: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.skip:(J)V
        //   327: iload_1         /* flags */
        //   328: istore          4
        //   330: iconst_4       
        //   331: istore          bit$iv
        //   333: iconst_0       
        //   334: istore          $i$f$getBit
        //   336: iload           $this$getBit$iv
        //   338: iload           bit$iv
        //   340: ishr           
        //   341: iconst_1       
        //   342: iand           
        //   343: iconst_1       
        //   344: if_icmpne       351
        //   347: iconst_1       
        //   348: goto            352
        //   351: iconst_0       
        //   352: ifeq            420
        //   355: aload_0         /* this */
        //   356: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   359: iconst_0       
        //   360: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.indexOf:(B)J
        //   363: lstore          index
        //   365: lload           index
        //   367: ldc2_w          -1
        //   370: lcmp           
        //   371: ifne            382
        //   374: new             Ljava/io/EOFException;
        //   377: dup            
        //   378: invokespecial   java/io/EOFException.<init>:()V
        //   381: athrow         
        //   382: iload_2         /* fhcrc */
        //   383: ifeq            409
        //   386: aload_0         /* this */
        //   387: aload_0         /* this */
        //   388: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   391: astore          this_$iv
        //   393: iconst_0       
        //   394: istore          $i$f$getBuffer
        //   396: aload           this_$iv
        //   398: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   401: lconst_0       
        //   402: lload           index
        //   404: lconst_1       
        //   405: ladd           
        //   406: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.updateCrc:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)V
        //   409: aload_0         /* this */
        //   410: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   413: lload           index
        //   415: lconst_1       
        //   416: ladd           
        //   417: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.skip:(J)V
        //   420: iload_2         /* fhcrc */
        //   421: ifeq            453
        //   424: aload_0         /* this */
        //   425: ldc             "FHCRC"
        //   427: aload_0         /* this */
        //   428: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.source:Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;
        //   431: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.readShortLe:()S
        //   434: aload_0         /* this */
        //   435: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.crc:Ljava/util/zip/CRC32;
        //   438: invokevirtual   java/util/zip/CRC32.getValue:()J
        //   441: l2i            
        //   442: i2s            
        //   443: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.checkEqual:(Ljava/lang/String;II)V
        //   446: aload_0         /* this */
        //   447: getfield        ru/elementcraft/commons/__libraries__/okio/GzipSource.crc:Ljava/util/zip/CRC32;
        //   450: invokevirtual   java/util/zip/CRC32.reset:()V
        //   453: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 13 FF 00 32 00 06 07 00 02 01 07 00 43 01 01 01 00 00 40 01 FF 00 18 00 06 07 00 02 01 01 00 01 01 00 00 FF 00 33 00 07 07 00 02 01 01 01 01 01 01 00 00 40 01 FF 00 26 00 07 07 00 02 01 01 01 00 01 01 00 00 FF 00 38 00 07 07 00 02 01 01 01 04 07 00 43 01 00 00 F8 00 08 FE 00 17 01 01 01 40 01 FF 00 1D 00 06 07 00 02 01 01 01 04 01 00 00 FA 00 1A FA 00 0A FE 00 17 01 01 01 40 01 FF 00 1D 00 06 07 00 02 01 01 01 04 01 00 00 FA 00 1A FA 00 0A 20
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void consumeTrailer() throws IOException {
        this.checkEqual("CRC", this.source.readIntLe(), (int)this.crc.getValue());
        this.checkEqual("ISIZE", this.source.readIntLe(), (int)this.inflater.getBytesWritten());
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return this.source.timeout();
    }
    
    @Override
    public void close() throws IOException {
        this.inflaterSource.close();
    }
    
    private final void updateCrc(final Buffer buffer, final long offset, final long byteCount) {
        long offset2 = offset;
        long byteCount2 = byteCount;
        final Segment head = buffer.head;
        Intrinsics.checkNotNull(head);
        Segment s;
        Segment next;
        for (s = head; offset2 >= s.limit - s.pos; s = next) {
            offset2 -= s.limit - s.pos;
            next = s.next;
            Intrinsics.checkNotNull(next);
        }
        while (byteCount2 > 0L) {
            final int pos = (int)(s.pos + offset2);
            final int a$iv = s.limit - pos;
            final int $i$f$minOf = 0;
            final int toUpdate = (int)Math.min(a$iv, byteCount2);
            this.crc.update(s.data, pos, toUpdate);
            byteCount2 -= toUpdate;
            offset2 = 0L;
            final Segment next2 = s.next;
            Intrinsics.checkNotNull(next2);
            s = next2;
        }
    }
    
    private final void checkEqual(final String name, final int expected, final int actual) {
        if (actual != expected) {
            final String format = "%s: actual 0x%08x != expected 0x%08x";
            final Object[] original = { name, actual, expected };
            final String format2 = String.format(format, Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue(format2, "format(this, *args)");
            throw new IOException(format2);
        }
    }
}

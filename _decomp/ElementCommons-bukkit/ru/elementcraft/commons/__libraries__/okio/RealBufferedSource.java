// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.InputStream;
import org.jetbrains.annotations.Nullable;
import java.nio.charset.Charset;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.okio.internal.-Buffer;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u0001H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J(\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'H\u0016J \u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'2\u0006\u0010 \u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010%\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u0014H\u0016J\b\u0010+\u001a\u00020'H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020'H\u0016J\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010/\u001a\u00020\u0012H\u0016J\b\u00100\u001a\u00020\"H\u0016J\b\u00101\u001a\u00020\"H\u0016J\b\u00102\u001a\u00020\u0012H\u0016J\b\u00103\u001a\u00020\u0012H\u0016J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u00107\u001a\u0002082\u0006\u0010#\u001a\u00020\u00122\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000208H\u0016J\u0010\u0010;\u001a\u0002082\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010<\u001a\u00020\"H\u0016J\n\u0010=\u001a\u0004\u0018\u000108H\u0016J\b\u0010>\u001a\u000208H\u0016J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020\u0012H\u0016J\u0010\u0010@\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u000208H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068\u00d6\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006I" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/RealBufferedSource;", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "(Lokio/Source;)V", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "getBuffer$annotations", "()V", "getBuffer", "()Lokio/Buffer;", "bufferField", "closed", "", "close", "", "exhausted", "indexOf", "", "b", "", "fromIndex", "toIndex", "bytes", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "peek", "rangeEquals", "offset", "bytesOffset", "", "byteCount", "read", "sink", "Ljava/nio/ByteBuffer;", "", "readAll", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "", "charset", "Ljava/nio/charset/Charset;", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lru/elementcraft/commons/__libraries__/okio/Options;", "skip", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "toString", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 2 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,185:1\n62#1:191\n62#1:201\n62#1:208\n62#1:214\n62#1:216\n62#1:220\n62#1:225\n62#1:240\n62#1:244\n62#1:251\n62#1:264\n62#1:272\n62#1:273\n62#1:274\n62#1:280\n62#1:288\n62#1:301\n62#1:305\n62#1:306\n62#1:307\n62#1:308\n62#1:313\n62#1:325\n62#1:341\n62#1:351\n62#1:354\n62#1:357\n62#1:360\n62#1:363\n62#1:366\n62#1:372\n62#1:389\n62#1:409\n62#1:424\n62#1:441\n62#1:454\n62#1:475\n62#1:482\n38#2:186\n39#2,3:188\n42#2,6:192\n51#2:198\n52#2:200\n56#2,2:202\n60#2:204\n61#2,2:206\n63#2,3:209\n69#2,2:212\n74#2:215\n75#2:217\n79#2,2:218\n84#2:221\n86#2,2:223\n88#2,13:226\n107#2:239\n108#2:241\n112#2,2:242\n117#2,6:245\n123#2,9:252\n134#2,3:261\n137#2,5:265\n142#2:271\n146#2,5:275\n151#2,5:281\n158#2,2:286\n160#2,11:289\n174#2:300\n175#2:302\n179#2,2:303\n184#2,4:309\n188#2,6:314\n198#2:320\n199#2,3:322\n202#2,8:326\n210#2,3:335\n217#2,3:338\n220#2,7:342\n230#2,2:349\n235#2,2:352\n240#2,2:355\n245#2,2:358\n250#2,2:361\n255#2,2:364\n260#2,5:367\n265#2,11:373\n279#2,5:384\n284#2,14:390\n301#2,2:404\n303#2,2:407\n305#2,7:410\n314#2,2:417\n316#2,4:420\n320#2,11:425\n334#2,2:436\n337#2,2:439\n339#2,7:442\n350#2,2:449\n353#2,2:452\n355#2,7:455\n371#2:462\n373#2,11:464\n385#2:476\n389#2:477\n393#2,4:478\n397#2:483\n399#2:484\n401#2:485\n1#3:187\n1#3:199\n1#3:205\n1#3:222\n1#3:321\n1#3:406\n1#3:419\n1#3:438\n1#3:451\n1#3:463\n89#4:270\n89#4:334\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n*L\n66#1:191\n67#1:201\n69#1:208\n70#1:214\n71#1:216\n72#1:220\n73#1:225\n74#1:240\n75#1:244\n77#1:251\n79#1:264\n82#1:272\n83#1:273\n87#1:274\n90#1:280\n91#1:288\n92#1:301\n93#1:305\n96#1:306\n97#1:307\n102#1:308\n105#1:313\n107#1:325\n108#1:341\n109#1:351\n110#1:354\n111#1:357\n112#1:360\n113#1:363\n114#1:366\n115#1:372\n116#1:389\n117#1:409\n121#1:424\n124#1:441\n127#1:454\n141#1:475\n181#1:482\n66#1:186\n66#1:188,3\n66#1:192,6\n67#1:198\n67#1:200\n68#1:202,2\n69#1:204\n69#1:206,2\n69#1:209,3\n70#1:212,2\n71#1:215\n71#1:217\n72#1:218,2\n73#1:221\n73#1:223,2\n73#1:226,13\n74#1:239\n74#1:241\n75#1:242,2\n77#1:245,6\n77#1:252,9\n79#1:261,3\n79#1:265,5\n79#1:271\n90#1:275,5\n90#1:281,5\n91#1:286,2\n91#1:289,11\n92#1:300\n92#1:302\n93#1:303,2\n105#1:309,4\n105#1:314,6\n107#1:320\n107#1:322,3\n107#1:326,8\n107#1:335,3\n108#1:338,3\n108#1:342,7\n109#1:349,2\n110#1:352,2\n111#1:355,2\n112#1:358,2\n113#1:361,2\n114#1:364,2\n115#1:367,5\n115#1:373,11\n116#1:384,5\n116#1:390,14\n117#1:404,2\n117#1:407,2\n117#1:410,7\n121#1:417,2\n121#1:420,4\n121#1:425,11\n124#1:436,2\n124#1:439,2\n124#1:442,7\n127#1:449,2\n127#1:452,2\n127#1:455,7\n141#1:462\n141#1:464,11\n141#1:476\n143#1:477\n181#1:478,4\n181#1:483\n182#1:484\n183#1:485\n66#1:187\n67#1:199\n69#1:205\n73#1:222\n107#1:321\n117#1:406\n121#1:419\n124#1:438\n127#1:451\n141#1:463\n79#1:270\n107#1:334\n*E\n" })
public final class RealBufferedSource implements BufferedSource
{
    @JvmField
    @NotNull
    public final Source source;
    @JvmField
    @NotNull
    public final Buffer bufferField;
    @JvmField
    public boolean closed;
    
    public RealBufferedSource(@NotNull final Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.bufferField = new Buffer();
    }
    
    @NotNull
    @Override
    public Buffer getBuffer() {
        final int $i$f$getBuffer = 0;
        return this.bufferField;
    }
    
    @NotNull
    @Override
    public Buffer buffer() {
        return this.bufferField;
    }
    
    @Override
    public long read(@NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final RealBufferedSource $this$commonRead$iv = this;
        final int $i$f$commonRead = 0;
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if ($this$commonRead$iv.closed) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        final RealBufferedSource this_$iv$iv = $this$commonRead$iv;
        final int $i$f$getBuffer = 0;
        if (this_$iv$iv.bufferField.size() == 0L) {
            final Source source = $this$commonRead$iv.source;
            final RealBufferedSource this_$iv$iv2 = $this$commonRead$iv;
            final int $i$f$getBuffer2 = 0;
            final long read$iv = source.read(this_$iv$iv2.bufferField, 8192L);
            if (read$iv == -1L) {
                return -1L;
            }
        }
        RealBufferedSource this_$iv$iv2 = $this$commonRead$iv;
        int $i$f$getBuffer2 = 0;
        final long toRead$iv = Math.min(byteCount, this_$iv$iv2.bufferField.size());
        this_$iv$iv2 = $this$commonRead$iv;
        $i$f$getBuffer2 = 0;
        return this_$iv$iv2.bufferField.read(sink, toRead$iv);
    }
    
    @Override
    public boolean exhausted() {
        final RealBufferedSource $this$commonExhausted$iv = this;
        final int $i$f$commonExhausted = 0;
        if ($this$commonExhausted$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        RealBufferedSource this_$iv$iv = $this$commonExhausted$iv;
        int $i$f$getBuffer = 0;
        if (this_$iv$iv.bufferField.exhausted()) {
            final Source source = $this$commonExhausted$iv.source;
            this_$iv$iv = $this$commonExhausted$iv;
            $i$f$getBuffer = 0;
            if (source.read(this_$iv$iv.bufferField, 8192L) == -1L) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void require(final long byteCount) {
        final RealBufferedSource $this$commonRequire$iv = this;
        final int $i$f$commonRequire = 0;
        if (!$this$commonRequire$iv.request(byteCount)) {
            throw new EOFException();
        }
    }
    
    @Override
    public boolean request(final long byteCount) {
        final RealBufferedSource $this$commonRequest$iv = this;
        final int $i$f$commonRequest = 0;
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if ($this$commonRequest$iv.closed) {
            final int n2 = 0;
            throw new IllegalStateException("closed".toString());
        }
        Source source;
        RealBufferedSource this_$iv$iv;
        do {
            this_$iv$iv = $this$commonRequest$iv;
            int $i$f$getBuffer = 0;
            if (this_$iv$iv.bufferField.size() >= byteCount) {
                return true;
            }
            source = $this$commonRequest$iv.source;
            this_$iv$iv = $this$commonRequest$iv;
            $i$f$getBuffer = 0;
        } while (source.read(this_$iv$iv.bufferField, 8192L) != -1L);
        return false;
    }
    
    @Override
    public byte readByte() {
        final RealBufferedSource $this$commonReadByte$iv = this;
        final int $i$f$commonReadByte = 0;
        $this$commonReadByte$iv.require(1L);
        final RealBufferedSource this_$iv$iv = $this$commonReadByte$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readByte();
    }
    
    @NotNull
    @Override
    public ByteString readByteString() {
        final RealBufferedSource $this$commonReadByteString$iv = this;
        final int $i$f$commonReadByteString = 0;
        RealBufferedSource this_$iv$iv = $this$commonReadByteString$iv;
        int $i$f$getBuffer = 0;
        this_$iv$iv.bufferField.writeAll($this$commonReadByteString$iv.source);
        this_$iv$iv = $this$commonReadByteString$iv;
        $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readByteString();
    }
    
    @NotNull
    @Override
    public ByteString readByteString(final long byteCount) {
        final RealBufferedSource $this$commonReadByteString$iv = this;
        final int $i$f$commonReadByteString = 0;
        $this$commonReadByteString$iv.require(byteCount);
        final RealBufferedSource this_$iv$iv = $this$commonReadByteString$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readByteString(byteCount);
    }
    
    @Override
    public int select(@NotNull final Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        final RealBufferedSource $this$commonSelect$iv = this;
        final int $i$f$commonSelect = 0;
        if ($this$commonSelect$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        Source source;
        RealBufferedSource this_$iv$iv;
        do {
            final RealBufferedSource this_$iv$iv2 = $this$commonSelect$iv;
            final int $i$f$getBuffer = 0;
            final int index$iv = -Buffer.selectPrefix(this_$iv$iv2.bufferField, options, true);
            int n2 = 0;
            switch (index$iv) {
                case -1: {
                    n2 = -1;
                    break;
                }
                case -2: {
                    source = $this$commonSelect$iv.source;
                    this_$iv$iv = $this$commonSelect$iv;
                    final int $i$f$getBuffer2 = 0;
                    continue;
                }
                default: {
                    final int selectedSize$iv = options.getByteStrings$okio()[index$iv].size();
                    final RealBufferedSource this_$iv$iv3 = $this$commonSelect$iv;
                    final int $i$f$getBuffer3 = 0;
                    this_$iv$iv3.bufferField.skip(selectedSize$iv);
                    n2 = index$iv;
                    break;
                }
            }
            return n2;
        } while (source.read(this_$iv$iv.bufferField, 8192L) != -1L);
        return -1;
    }
    
    @NotNull
    @Override
    public byte[] readByteArray() {
        final RealBufferedSource $this$commonReadByteArray$iv = this;
        final int $i$f$commonReadByteArray = 0;
        RealBufferedSource this_$iv$iv = $this$commonReadByteArray$iv;
        int $i$f$getBuffer = 0;
        this_$iv$iv.bufferField.writeAll($this$commonReadByteArray$iv.source);
        this_$iv$iv = $this$commonReadByteArray$iv;
        $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readByteArray();
    }
    
    @NotNull
    @Override
    public byte[] readByteArray(final long byteCount) {
        final RealBufferedSource $this$commonReadByteArray$iv = this;
        final int $i$f$commonReadByteArray = 0;
        $this$commonReadByteArray$iv.require(byteCount);
        final RealBufferedSource this_$iv$iv = $this$commonReadByteArray$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readByteArray(byteCount);
    }
    
    @Override
    public int read(@NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.read(sink, 0, sink.length);
    }
    
    @Override
    public void readFully(@NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final RealBufferedSource $this$commonReadFully$iv = this;
        final int $i$f$commonReadFully = 0;
        try {
            $this$commonReadFully$iv.require(sink.length);
        }
        catch (final EOFException e$iv) {
            int offset$iv = 0;
            while (true) {
                final RealBufferedSource this_$iv$iv = $this$commonReadFully$iv;
                final int $i$f$getBuffer = 0;
                if (this_$iv$iv.bufferField.size() <= 0L) {
                    throw e$iv;
                }
                RealBufferedSource this_$iv$iv2 = $this$commonReadFully$iv;
                int $i$f$getBuffer2 = 0;
                final Buffer bufferField = this_$iv$iv2.bufferField;
                final int offset = offset$iv;
                this_$iv$iv2 = $this$commonReadFully$iv;
                $i$f$getBuffer2 = 0;
                final int read$iv = bufferField.read(sink, offset, (int)this_$iv$iv2.bufferField.size());
                if (read$iv == -1) {
                    throw new AssertionError();
                }
                offset$iv += read$iv;
            }
        }
        final RealBufferedSource this_$iv$iv3 = $this$commonReadFully$iv;
        final int $i$f$getBuffer3 = 0;
        this_$iv$iv3.bufferField.readFully(sink);
    }
    
    @Override
    public int read(@NotNull final byte[] sink, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final RealBufferedSource $this$commonRead$iv = this;
        final int $i$f$commonRead = 0;
        -SegmentedByteString.checkOffsetAndCount(sink.length, offset, byteCount);
        final RealBufferedSource this_$iv$iv = $this$commonRead$iv;
        final int $i$f$getBuffer = 0;
        if (this_$iv$iv.bufferField.size() == 0L) {
            final Source source = $this$commonRead$iv.source;
            final RealBufferedSource this_$iv$iv2 = $this$commonRead$iv;
            final int $i$f$getBuffer2 = 0;
            final long read$iv = source.read(this_$iv$iv2.bufferField, 8192L);
            if (read$iv == -1L) {
                return -1;
            }
        }
        RealBufferedSource this_$iv$iv3 = $this$commonRead$iv;
        int $i$f$getBuffer3 = 0;
        final long b$iv$iv = this_$iv$iv3.bufferField.size();
        final int $i$f$minOf = 0;
        final int toRead$iv = (int)Math.min(byteCount, b$iv$iv);
        this_$iv$iv3 = $this$commonRead$iv;
        $i$f$getBuffer3 = 0;
        return this_$iv$iv3.bufferField.read(sink, offset, toRead$iv);
    }
    
    @Override
    public int read(@NotNull final ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        RealBufferedSource this_$iv = this;
        int $i$f$getBuffer = 0;
        if (this_$iv.bufferField.size() == 0L) {
            final Source source = this.source;
            final RealBufferedSource this_$iv2 = this;
            final int $i$f$getBuffer2 = 0;
            final long read = source.read(this_$iv2.bufferField, 8192L);
            if (read == -1L) {
                return -1;
            }
        }
        this_$iv = this;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.read(sink);
    }
    
    @Override
    public void readFully(@NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final RealBufferedSource $this$commonReadFully$iv = this;
        final int $i$f$commonReadFully = 0;
        try {
            $this$commonReadFully$iv.require(byteCount);
        }
        catch (final EOFException e$iv) {
            final RealBufferedSource this_$iv$iv = $this$commonReadFully$iv;
            final int $i$f$getBuffer = 0;
            sink.writeAll(this_$iv$iv.bufferField);
            throw e$iv;
        }
        final RealBufferedSource this_$iv$iv2 = $this$commonReadFully$iv;
        final int $i$f$getBuffer2 = 0;
        this_$iv$iv2.bufferField.readFully(sink, byteCount);
    }
    
    @Override
    public long readAll(@NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final RealBufferedSource $this$commonReadAll$iv = this;
        final int $i$f$commonReadAll = 0;
        long totalBytesWritten$iv = 0L;
        while (true) {
            final Source source = $this$commonReadAll$iv.source;
            final RealBufferedSource this_$iv$iv = $this$commonReadAll$iv;
            final int $i$f$getBuffer = 0;
            if (source.read(this_$iv$iv.bufferField, 8192L) == -1L) {
                break;
            }
            RealBufferedSource this_$iv$iv2 = $this$commonReadAll$iv;
            int $i$f$getBuffer2 = 0;
            final long emitByteCount$iv = this_$iv$iv2.bufferField.completeSegmentByteCount();
            if (emitByteCount$iv <= 0L) {
                continue;
            }
            totalBytesWritten$iv += emitByteCount$iv;
            this_$iv$iv2 = $this$commonReadAll$iv;
            $i$f$getBuffer2 = 0;
            sink.write(this_$iv$iv2.bufferField, emitByteCount$iv);
        }
        RealBufferedSource this_$iv$iv = $this$commonReadAll$iv;
        int $i$f$getBuffer = 0;
        if (this_$iv$iv.bufferField.size() > 0L) {
            final long n = totalBytesWritten$iv;
            this_$iv$iv = $this$commonReadAll$iv;
            $i$f$getBuffer = 0;
            totalBytesWritten$iv = n + this_$iv$iv.bufferField.size();
            this_$iv$iv = $this$commonReadAll$iv;
            $i$f$getBuffer = 0;
            final Buffer bufferField = this_$iv$iv.bufferField;
            this_$iv$iv = $this$commonReadAll$iv;
            $i$f$getBuffer = 0;
            sink.write(bufferField, this_$iv$iv.bufferField.size());
        }
        return totalBytesWritten$iv;
    }
    
    @NotNull
    @Override
    public String readUtf8() {
        final RealBufferedSource $this$commonReadUtf8$iv = this;
        final int $i$f$commonReadUtf8 = 0;
        RealBufferedSource this_$iv$iv = $this$commonReadUtf8$iv;
        int $i$f$getBuffer = 0;
        this_$iv$iv.bufferField.writeAll($this$commonReadUtf8$iv.source);
        this_$iv$iv = $this$commonReadUtf8$iv;
        $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readUtf8();
    }
    
    @NotNull
    @Override
    public String readUtf8(final long byteCount) {
        final RealBufferedSource $this$commonReadUtf8$iv = this;
        final int $i$f$commonReadUtf8 = 0;
        $this$commonReadUtf8$iv.require(byteCount);
        final RealBufferedSource this_$iv$iv = $this$commonReadUtf8$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readUtf8(byteCount);
    }
    
    @NotNull
    @Override
    public String readString(@NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        RealBufferedSource this_$iv = this;
        int $i$f$getBuffer = 0;
        this_$iv.bufferField.writeAll(this.source);
        this_$iv = this;
        $i$f$getBuffer = 0;
        return this_$iv.bufferField.readString(charset);
    }
    
    @NotNull
    @Override
    public String readString(final long byteCount, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.require(byteCount);
        final RealBufferedSource this_$iv = this;
        final int $i$f$getBuffer = 0;
        return this_$iv.bufferField.readString(byteCount, charset);
    }
    
    @Nullable
    @Override
    public String readUtf8Line() {
        final RealBufferedSource $this$commonReadUtf8Line$iv = this;
        final int $i$f$commonReadUtf8Line = 0;
        final long newline$iv = $this$commonReadUtf8Line$iv.indexOf((byte)10);
        String s;
        if (newline$iv == -1L) {
            RealBufferedSource this_$iv$iv = $this$commonReadUtf8Line$iv;
            int $i$f$getBuffer = 0;
            if (this_$iv$iv.bufferField.size() != 0L) {
                final RealBufferedSource realBufferedSource = $this$commonReadUtf8Line$iv;
                this_$iv$iv = $this$commonReadUtf8Line$iv;
                $i$f$getBuffer = 0;
                s = realBufferedSource.readUtf8(this_$iv$iv.bufferField.size());
            }
            else {
                s = null;
            }
        }
        else {
            final RealBufferedSource this_$iv$iv = $this$commonReadUtf8Line$iv;
            final int $i$f$getBuffer = 0;
            s = -Buffer.readUtf8Line(this_$iv$iv.bufferField, newline$iv);
        }
        return s;
    }
    
    @NotNull
    @Override
    public String readUtf8LineStrict() {
        return this.readUtf8LineStrict(Long.MAX_VALUE);
    }
    
    @NotNull
    @Override
    public String readUtf8LineStrict(final long limit) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$commonReadUtf8LineStrict$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$commonReadUtf8LineStrict
        //     5: lload_1         /* limit */
        //     6: lconst_0       
        //     7: lcmp           
        //     8: iflt            15
        //    11: iconst_1       
        //    12: goto            16
        //    15: iconst_0       
        //    16: ifne            57
        //    19: iconst_0       
        //    20: istore          $i$a$-require--RealBufferedSource$commonReadUtf8LineStrict$1$iv
        //    22: new             Ljava/lang/StringBuilder;
        //    25: dup            
        //    26: invokespecial   java/lang/StringBuilder.<init>:()V
        //    29: ldc_w           "limit < 0: "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: lload_1         /* limit */
        //    36: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    39: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    42: astore          null
        //    44: new             Ljava/lang/IllegalArgumentException;
        //    47: dup            
        //    48: aload           5
        //    50: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    53: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    56: athrow         
        //    57: lload_1         /* limit */
        //    58: ldc2_w          9223372036854775807
        //    61: lcmp           
        //    62: ifne            71
        //    65: ldc2_w          9223372036854775807
        //    68: goto            74
        //    71: lload_1         /* limit */
        //    72: lconst_1       
        //    73: ladd           
        //    74: lstore          scanLength$iv
        //    76: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //    77: bipush          10
        //    79: lconst_0       
        //    80: lload           scanLength$iv
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.indexOf:(BJJ)J
        //    85: lstore          newline$iv
        //    87: lload           newline$iv
        //    89: ldc2_w          -1
        //    92: lcmp           
        //    93: ifeq            115
        //    96: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //    97: astore          this_$iv$iv
        //    99: iconst_0       
        //   100: istore          $i$f$getBuffer
        //   102: aload           this_$iv$iv
        //   104: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   107: lload           newline$iv
        //   109: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   112: goto            334
        //   115: lload           scanLength$iv
        //   117: ldc2_w          9223372036854775807
        //   120: lcmp           
        //   121: ifge            207
        //   124: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   125: lload           scanLength$iv
        //   127: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.request:(J)Z
        //   130: ifeq            207
        //   133: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   134: astore          this_$iv$iv
        //   136: iconst_0       
        //   137: istore          $i$f$getBuffer
        //   139: aload           this_$iv$iv
        //   141: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   144: lload           scanLength$iv
        //   146: lconst_1       
        //   147: lsub           
        //   148: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   151: bipush          13
        //   153: if_icmpne       207
        //   156: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   157: lload           scanLength$iv
        //   159: lconst_1       
        //   160: ladd           
        //   161: invokevirtual   ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.request:(J)Z
        //   164: ifeq            207
        //   167: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   168: astore          this_$iv$iv
        //   170: iconst_0       
        //   171: istore          $i$f$getBuffer
        //   173: aload           this_$iv$iv
        //   175: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   178: lload           scanLength$iv
        //   180: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   183: bipush          10
        //   185: if_icmpne       207
        //   188: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   189: astore          this_$iv$iv
        //   191: iconst_0       
        //   192: istore          $i$f$getBuffer
        //   194: aload           this_$iv$iv
        //   196: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   199: lload           scanLength$iv
        //   201: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   204: goto            334
        //   207: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   210: dup            
        //   211: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //   214: astore          data$iv
        //   216: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   217: astore          this_$iv$iv
        //   219: iconst_0       
        //   220: istore          $i$f$getBuffer
        //   222: aload           this_$iv$iv
        //   224: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   227: aload           data$iv
        //   229: lconst_0       
        //   230: bipush          32
        //   232: istore          11
        //   234: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   235: astore          this_$iv$iv
        //   237: iconst_0       
        //   238: istore          $i$f$getBuffer
        //   240: aload           this_$iv$iv
        //   242: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   245: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   248: lstore          b$iv$iv
        //   250: iconst_0       
        //   251: istore          $i$f$minOf
        //   253: iload           a$iv$iv
        //   255: i2l            
        //   256: lload           b$iv$iv
        //   258: invokestatic    java/lang/Math.min:(JJ)J
        //   261: nop            
        //   262: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   265: pop            
        //   266: new             Ljava/io/EOFException;
        //   269: dup            
        //   270: new             Ljava/lang/StringBuilder;
        //   273: dup            
        //   274: invokespecial   java/lang/StringBuilder.<init>:()V
        //   277: ldc_w           "\\n not found: limit="
        //   280: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   283: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   284: astore          this_$iv$iv
        //   286: iconst_0       
        //   287: istore          $i$f$getBuffer
        //   289: aload           this_$iv$iv
        //   291: getfield        ru/elementcraft/commons/__libraries__/okio/RealBufferedSource.bufferField:Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   294: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   297: lload_1         /* limit */
        //   298: invokestatic    java/lang/Math.min:(JJ)J
        //   301: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   304: ldc_w           " content="
        //   307: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   310: aload           data$iv
        //   312: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByteString:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   315: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   318: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   321: sipush          8230
        //   324: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   327: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   330: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   333: athrow         
        //   334: areturn        
        //    StackMapTable: 00 08 FD 00 0F 07 00 02 01 40 01 28 0D 42 04 FE 00 28 00 04 04 FB 00 5B FF 00 7E 00 09 07 00 02 04 07 00 02 01 00 04 04 07 00 02 01 00 01 07 01 39
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public int readUtf8CodePoint() {
        final RealBufferedSource $this$commonReadUtf8CodePoint$iv = this;
        final int $i$f$commonReadUtf8CodePoint = 0;
        $this$commonReadUtf8CodePoint$iv.require(1L);
        RealBufferedSource this_$iv$iv = $this$commonReadUtf8CodePoint$iv;
        int $i$f$getBuffer = 0;
        final int b0$iv = this_$iv$iv.bufferField.getByte(0L);
        if ((b0$iv & 0xE0) == 0xC0) {
            $this$commonReadUtf8CodePoint$iv.require(2L);
        }
        else if ((b0$iv & 0xF0) == 0xE0) {
            $this$commonReadUtf8CodePoint$iv.require(3L);
        }
        else if ((b0$iv & 0xF8) == 0xF0) {
            $this$commonReadUtf8CodePoint$iv.require(4L);
        }
        this_$iv$iv = $this$commonReadUtf8CodePoint$iv;
        $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readUtf8CodePoint();
    }
    
    @Override
    public short readShort() {
        final RealBufferedSource $this$commonReadShort$iv = this;
        final int $i$f$commonReadShort = 0;
        $this$commonReadShort$iv.require(2L);
        final RealBufferedSource this_$iv$iv = $this$commonReadShort$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readShort();
    }
    
    @Override
    public short readShortLe() {
        final RealBufferedSource $this$commonReadShortLe$iv = this;
        final int $i$f$commonReadShortLe = 0;
        $this$commonReadShortLe$iv.require(2L);
        final RealBufferedSource this_$iv$iv = $this$commonReadShortLe$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readShortLe();
    }
    
    @Override
    public int readInt() {
        final RealBufferedSource $this$commonReadInt$iv = this;
        final int $i$f$commonReadInt = 0;
        $this$commonReadInt$iv.require(4L);
        final RealBufferedSource this_$iv$iv = $this$commonReadInt$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readInt();
    }
    
    @Override
    public int readIntLe() {
        final RealBufferedSource $this$commonReadIntLe$iv = this;
        final int $i$f$commonReadIntLe = 0;
        $this$commonReadIntLe$iv.require(4L);
        final RealBufferedSource this_$iv$iv = $this$commonReadIntLe$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readIntLe();
    }
    
    @Override
    public long readLong() {
        final RealBufferedSource $this$commonReadLong$iv = this;
        final int $i$f$commonReadLong = 0;
        $this$commonReadLong$iv.require(8L);
        final RealBufferedSource this_$iv$iv = $this$commonReadLong$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readLong();
    }
    
    @Override
    public long readLongLe() {
        final RealBufferedSource $this$commonReadLongLe$iv = this;
        final int $i$f$commonReadLongLe = 0;
        $this$commonReadLongLe$iv.require(8L);
        final RealBufferedSource this_$iv$iv = $this$commonReadLongLe$iv;
        final int $i$f$getBuffer = 0;
        return this_$iv$iv.bufferField.readLongLe();
    }
    
    @Override
    public long readDecimalLong() {
        final RealBufferedSource $this$commonReadDecimalLong$iv = this;
        final int $i$f$commonReadDecimalLong = 0;
        $this$commonReadDecimalLong$iv.require(1L);
        long pos$iv = 0L;
        while ($this$commonReadDecimalLong$iv.request(pos$iv + 1L)) {
            final RealBufferedSource this_$iv$iv = $this$commonReadDecimalLong$iv;
            final int $i$f$getBuffer = 0;
            final byte b$iv = this_$iv$iv.bufferField.getByte(pos$iv);
            if ((b$iv < 48 || b$iv > 57) && (pos$iv != 0L || b$iv != 45)) {
                if (pos$iv == 0L) {
                    final StringBuilder append = new StringBuilder().append("Expected a digit or '-' but was 0x");
                    final String string = Integer.toString(b$iv, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16)));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                    throw new NumberFormatException(append.append(string).toString());
                }
                break;
            }
            else {
                ++pos$iv;
            }
        }
        final RealBufferedSource this_$iv$iv2 = $this$commonReadDecimalLong$iv;
        final int $i$f$getBuffer2 = 0;
        return this_$iv$iv2.bufferField.readDecimalLong();
    }
    
    @Override
    public long readHexadecimalUnsignedLong() {
        final RealBufferedSource $this$commonReadHexadecimalUnsignedLong$iv = this;
        final int $i$f$commonReadHexadecimalUnsignedLong = 0;
        $this$commonReadHexadecimalUnsignedLong$iv.require(1L);
        int pos$iv = 0;
        while ($this$commonReadHexadecimalUnsignedLong$iv.request(pos$iv + 1)) {
            final RealBufferedSource this_$iv$iv = $this$commonReadHexadecimalUnsignedLong$iv;
            final int $i$f$getBuffer = 0;
            final byte b$iv = this_$iv$iv.bufferField.getByte(pos$iv);
            if ((b$iv < 48 || b$iv > 57) && (b$iv < 97 || b$iv > 102) && (b$iv < 65 || b$iv > 70)) {
                if (pos$iv == 0) {
                    final StringBuilder append = new StringBuilder().append("Expected leading [0-9a-fA-F] character but was 0x");
                    final String string = Integer.toString(b$iv, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16)));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
                    throw new NumberFormatException(append.append(string).toString());
                }
                break;
            }
            else {
                ++pos$iv;
            }
        }
        final RealBufferedSource this_$iv$iv2 = $this$commonReadHexadecimalUnsignedLong$iv;
        final int $i$f$getBuffer2 = 0;
        return this_$iv$iv2.bufferField.readHexadecimalUnsignedLong();
    }
    
    @Override
    public void skip(final long byteCount) {
        final RealBufferedSource $this$commonSkip$iv = this;
        final int $i$f$commonSkip = 0;
        long byteCount$iv = byteCount;
        if ($this$commonSkip$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        while (byteCount$iv > 0L) {
            RealBufferedSource this_$iv$iv = $this$commonSkip$iv;
            int $i$f$getBuffer = 0;
            if (this_$iv$iv.bufferField.size() == 0L) {
                final Source source = $this$commonSkip$iv.source;
                this_$iv$iv = $this$commonSkip$iv;
                $i$f$getBuffer = 0;
                if (source.read(this_$iv$iv.bufferField, 8192L) == -1L) {
                    throw new EOFException();
                }
            }
            RealBufferedSource this_$iv$iv2 = $this$commonSkip$iv;
            int $i$f$getBuffer2 = 0;
            final long toSkip$iv = Math.min(byteCount$iv, this_$iv$iv2.bufferField.size());
            this_$iv$iv2 = $this$commonSkip$iv;
            $i$f$getBuffer2 = 0;
            this_$iv$iv2.bufferField.skip(toSkip$iv);
            byteCount$iv -= toSkip$iv;
        }
    }
    
    @Override
    public long indexOf(final byte b) {
        return this.indexOf(b, 0L, Long.MAX_VALUE);
    }
    
    @Override
    public long indexOf(final byte b, final long fromIndex) {
        return this.indexOf(b, fromIndex, Long.MAX_VALUE);
    }
    
    @Override
    public long indexOf(final byte b, final long fromIndex, final long toIndex) {
        final RealBufferedSource $this$commonIndexOf$iv = this;
        final int $i$f$commonIndexOf = 0;
        long fromIndex$iv = 0L;
        fromIndex$iv = fromIndex;
        if ($this$commonIndexOf$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        if (0L > fromIndex$iv || fromIndex$iv > toIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("fromIndex=" + fromIndex$iv + " toIndex=" + toIndex).toString());
        }
        while (fromIndex$iv < toIndex) {
            final RealBufferedSource this_$iv$iv = $this$commonIndexOf$iv;
            final int $i$f$getBuffer = 0;
            final long result$iv = this_$iv$iv.bufferField.indexOf(b, fromIndex$iv, toIndex);
            long n3;
            if (result$iv != -1L) {
                n3 = result$iv;
            }
            else {
                RealBufferedSource this_$iv$iv2 = $this$commonIndexOf$iv;
                int $i$f$getBuffer2 = 0;
                final long lastBufferSize$iv = this_$iv$iv2.bufferField.size();
                if (lastBufferSize$iv < toIndex) {
                    final Source source = $this$commonIndexOf$iv.source;
                    this_$iv$iv2 = $this$commonIndexOf$iv;
                    $i$f$getBuffer2 = 0;
                    if (source.read(this_$iv$iv2.bufferField, 8192L) != -1L) {
                        fromIndex$iv = Math.max(fromIndex$iv, lastBufferSize$iv);
                        continue;
                    }
                }
                n3 = -1L;
            }
            return n3;
        }
        return -1L;
    }
    
    @Override
    public long indexOf(@NotNull final ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.indexOf(bytes, 0L);
    }
    
    @Override
    public long indexOf(@NotNull final ByteString bytes, final long fromIndex) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final RealBufferedSource $this$commonIndexOf$iv = this;
        final int $i$f$commonIndexOf = 0;
        long fromIndex$iv = fromIndex;
        if ($this$commonIndexOf$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        long n2;
        while (true) {
            final RealBufferedSource this_$iv$iv = $this$commonIndexOf$iv;
            final int $i$f$getBuffer = 0;
            final long result$iv = this_$iv$iv.bufferField.indexOf(bytes, fromIndex$iv);
            if (result$iv != -1L) {
                n2 = result$iv;
                break;
            }
            RealBufferedSource this_$iv$iv2 = $this$commonIndexOf$iv;
            int $i$f$getBuffer2 = 0;
            final long lastBufferSize$iv = this_$iv$iv2.bufferField.size();
            final Source source = $this$commonIndexOf$iv.source;
            this_$iv$iv2 = $this$commonIndexOf$iv;
            $i$f$getBuffer2 = 0;
            if (source.read(this_$iv$iv2.bufferField, 8192L) == -1L) {
                n2 = -1L;
                break;
            }
            fromIndex$iv = Math.max(fromIndex$iv, lastBufferSize$iv - bytes.size() + 1L);
        }
        return n2;
    }
    
    @Override
    public long indexOfElement(@NotNull final ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return this.indexOfElement(targetBytes, 0L);
    }
    
    @Override
    public long indexOfElement(@NotNull final ByteString targetBytes, final long fromIndex) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        final RealBufferedSource $this$commonIndexOfElement$iv = this;
        final int $i$f$commonIndexOfElement = 0;
        long fromIndex$iv = fromIndex;
        if ($this$commonIndexOfElement$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        long n2;
        while (true) {
            final RealBufferedSource this_$iv$iv = $this$commonIndexOfElement$iv;
            final int $i$f$getBuffer = 0;
            final long result$iv = this_$iv$iv.bufferField.indexOfElement(targetBytes, fromIndex$iv);
            if (result$iv != -1L) {
                n2 = result$iv;
                break;
            }
            RealBufferedSource this_$iv$iv2 = $this$commonIndexOfElement$iv;
            int $i$f$getBuffer2 = 0;
            final long lastBufferSize$iv = this_$iv$iv2.bufferField.size();
            final Source source = $this$commonIndexOfElement$iv.source;
            this_$iv$iv2 = $this$commonIndexOfElement$iv;
            $i$f$getBuffer2 = 0;
            if (source.read(this_$iv$iv2.bufferField, 8192L) == -1L) {
                n2 = -1L;
                break;
            }
            fromIndex$iv = Math.max(fromIndex$iv, lastBufferSize$iv);
        }
        return n2;
    }
    
    @Override
    public boolean rangeEquals(final long offset, @NotNull final ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.rangeEquals(offset, bytes, 0, bytes.size());
    }
    
    @Override
    public boolean rangeEquals(final long offset, @NotNull final ByteString bytes, final int bytesOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final RealBufferedSource $this$commonRangeEquals$iv = this;
        final int $i$f$commonRangeEquals = 0;
        if ($this$commonRangeEquals$iv.closed) {
            final int n = 0;
            throw new IllegalStateException("closed".toString());
        }
        boolean b;
        if (offset < 0L || bytesOffset < 0 || byteCount < 0 || bytes.size() - bytesOffset < byteCount) {
            b = false;
        }
        else {
            for (int i$iv = 0; i$iv < byteCount; ++i$iv) {
                final long bufferOffset$iv = offset + i$iv;
                if (!$this$commonRangeEquals$iv.request(bufferOffset$iv + 1L)) {
                    b = false;
                    return b;
                }
                final RealBufferedSource this_$iv$iv = $this$commonRangeEquals$iv;
                final int $i$f$getBuffer = 0;
                if (this_$iv$iv.bufferField.getByte(bufferOffset$iv) != bytes.getByte(bytesOffset + i$iv)) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @NotNull
    @Override
    public BufferedSource peek() {
        final RealBufferedSource $this$commonPeek$iv = this;
        final int $i$f$commonPeek = 0;
        return Okio.buffer(new PeekSource($this$commonPeek$iv));
    }
    
    @NotNull
    @Override
    public InputStream inputStream() {
        return (InputStream)new RealBufferedSource$inputStream.RealBufferedSource$inputStream$1(this);
    }
    
    @Override
    public boolean isOpen() {
        return !this.closed;
    }
    
    @Override
    public void close() {
        final RealBufferedSource $this$commonClose$iv = this;
        final int $i$f$commonClose = 0;
        if (!$this$commonClose$iv.closed) {
            $this$commonClose$iv.closed = true;
            $this$commonClose$iv.source.close();
            final RealBufferedSource this_$iv$iv = $this$commonClose$iv;
            final int $i$f$getBuffer = 0;
            this_$iv$iv.bufferField.clear();
        }
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        final RealBufferedSource $this$commonTimeout$iv = this;
        final int $i$f$commonTimeout = 0;
        return $this$commonTimeout$iv.source.timeout();
    }
    
    @NotNull
    @Override
    public String toString() {
        final RealBufferedSource $this$commonToString$iv = this;
        final int $i$f$commonToString = 0;
        return "buffer(" + $this$commonToString$iv.source + ')';
    }
}

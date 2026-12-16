// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.Closeable;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.security.InvalidKeyException;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import javax.crypto.Mac;
import java.security.MessageDigest;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import ru.elementcraft.commons.__libraries__.okio.internal.-Buffer;
import kotlin.jvm.JvmOverloads;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import java.io.InputStream;
import java.io.EOFException;
import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.nio.channels.ByteChannel;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0090\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0000H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0000H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u0000J$\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\fJ \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0000H\u0016J\b\u0010!\u001a\u00020\u0000H\u0016J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0087\u0002¢\u0006\u0002\b+J\u0015\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\fH\u0007¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001dH\u0002J\u000e\u00102\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00103\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00104\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\fH\u0016J \u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001dH\u0016J\u0018\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020#H\u0016J\u0006\u0010?\u001a\u00020\u001dJ\b\u0010@\u001a\u00020\u0019H\u0016J\b\u0010A\u001a\u00020\u0001H\u0016J\u0018\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J(\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020GH\u0016J \u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010H\u001a\u00020\f2\u0006\u0010E\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010M\u001a\u00020)H\u0016J\b\u0010N\u001a\u00020GH\u0016J\u0010\u0010N\u001a\u00020G2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010O\u001a\u00020\u001dH\u0016J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010P\u001a\u00020\fH\u0016J\u000e\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=J\u0016\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\fJ \u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010S\u001a\u00020#H\u0002J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020GH\u0016J\u0018\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010U\u001a\u00020\fH\u0016J\b\u0010V\u001a\u00020/H\u0016J\b\u0010W\u001a\u00020/H\u0016J\b\u0010X\u001a\u00020\fH\u0016J\b\u0010Y\u001a\u00020\fH\u0016J\b\u0010Z\u001a\u00020[H\u0016J\b\u0010\\\u001a\u00020[H\u0016J\u0010\u0010]\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J\u0018\u0010]\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010^\u001a\u00020_H\u0016J\u0012\u0010`\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010a\u001a\u00020\u001fH\u0016J\u0010\u0010a\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010b\u001a\u00020/H\u0016J\n\u0010c\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010d\u001a\u00020\u001fH\u0016J\u0010\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020\fH\u0016J\u0010\u0010f\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010g\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010h\u001a\u00020/2\u0006\u0010i\u001a\u00020jH\u0016J\u0006\u0010k\u001a\u00020\u001dJ\u0006\u0010l\u001a\u00020\u001dJ\u0006\u0010m\u001a\u00020\u001dJ\r\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\bnJ\u0010\u0010o\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u000e\u0010p\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020/J\b\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020\u001fH\u0016J\u0015\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020/H\u0000¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020/2\u0006\u0010x\u001a\u00020FH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020GH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001dH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020z2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010{\u001a\u00020\f2\u0006\u0010x\u001a\u00020zH\u0016J\u0010\u0010|\u001a\u00020\u00002\u0006\u00106\u001a\u00020/H\u0016J\u0010\u0010}\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0010\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0082\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0011\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u001a\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J,\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/2\u0006\u0010^\u001a\u00020_H\u0016J\u001b\u0010\u008c\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0012\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001fH\u0016J$\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/H\u0016J\u0012\u0010\u008e\u0001\u001a\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020/H\u0016R\u0014\u0010\u0006\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0091\u0001" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "Lru/elementcraft/commons/__libraries__/okio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "()V", "buffer", "getBuffer", "()Lokio/Buffer;", "head", "Lru/elementcraft/commons/__libraries__/okio/Segment;", "<set-?>", "", "size", "()J", "setSize$okio", "(J)V", "clear", "", "clone", "close", "completeSegmentByteCount", "copy", "copyTo", "out", "Ljava/io/OutputStream;", "offset", "byteCount", "digest", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "algorithm", "", "emit", "emitCompleteSegments", "equals", "", "other", "", "exhausted", "flush", "get", "", "pos", "getByte", "index", "-deprecated_getByte", "hashCode", "", "hmac", "key", "hmacSha1", "hmacSha256", "hmacSha512", "indexOf", "b", "fromIndex", "toIndex", "bytes", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "md5", "outputStream", "peek", "rangeEquals", "bytesOffset", "read", "sink", "Ljava/nio/ByteBuffer;", "", "readAll", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "readAndWriteUnsafe", "Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;", "unsafeCursor", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFrom", "input", "forever", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "charset", "Ljava/nio/charset/Charset;", "readUnsafe", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lru/elementcraft/commons/__libraries__/okio/Options;", "sha1", "sha256", "sha512", "-deprecated_size", "skip", "snapshot", "timeout", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "toString", "writableSegment", "minimumCapacity", "writableSegment$okio", "write", "source", "byteString", "Lru/elementcraft/commons/__libraries__/okio/Source;", "writeAll", "writeByte", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "beginIndex", "endIndex", "writeTo", "writeUtf8", "writeUtf8CodePoint", "codePoint", "UnsafeCursor", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n89#2:642\n86#2:675\n86#2:677\n74#2:737\n74#2:763\n83#2:802\n77#2:813\n89#2:1003\n74#2:1018\n86#2:1122\n89#2:1615\n244#3,32:643\n279#3,10:678\n292#3,18:688\n414#3,2:706\n112#3:708\n416#3:709\n114#3,18:710\n313#3,9:728\n322#3,15:738\n340#3,10:753\n350#3,3:764\n348#3,25:767\n376#3,10:792\n386#3:803\n384#3,9:804\n393#3,7:814\n391#3,20:821\n682#3,60:841\n745#3,56:901\n803#3:957\n806#3:958\n807#3,6:960\n817#3,7:966\n827#3,6:973\n835#3,5:979\n867#3,6:984\n877#3:990\n878#3,11:992\n889#3,5:1004\n898#3,9:1009\n908#3,61:1019\n633#3:1080\n636#3:1081\n637#3,5:1083\n644#3:1088\n647#3,7:1089\n656#3,20:1096\n420#3:1116\n423#3,5:1117\n428#3,10:1123\n439#3,7:1133\n444#3,2:1140\n973#3:1142\n974#3,87:1144\n1064#3,48:1231\n603#3:1279\n610#3,21:1280\n1115#3,7:1301\n1125#3,7:1308\n1135#3,4:1315\n1142#3,8:1319\n1153#3,10:1327\n1166#3,14:1337\n449#3,91:1351\n543#3,40:1442\n586#3:1482\n588#3,13:1484\n1183#3:1497\n1234#3:1498\n1235#3,39:1500\n1276#3,2:1539\n1278#3,4:1542\n1285#3,3:1546\n1289#3,4:1550\n112#3:1554\n1293#3,22:1555\n114#3,18:1577\n1319#3,2:1595\n1321#3,3:1598\n112#3:1601\n1324#3,13:1602\n1337#3,13:1616\n114#3,18:1629\n1354#3,2:1647\n1357#3:1650\n112#3:1651\n1358#3,50:1652\n114#3,18:1702\n1417#3,14:1720\n1434#3,32:1734\n1469#3,12:1766\n1484#3,18:1778\n1506#3:1796\n1507#3:1798\n1512#3,34:1799\n1#4:676\n1#4:959\n1#4:991\n1#4:1082\n1#4:1143\n1#4:1483\n1#4:1499\n1#4:1541\n1#4:1549\n1#4:1597\n1#4:1649\n1#4:1797\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:642\n197#1:675\n235#1:677\n261#1:737\n264#1:763\n267#1:802\n267#1:813\n335#1:1003\n338#1:1018\n374#1:1122\n483#1:1615\n181#1:643,32\n252#1:678,10\n255#1:688,18\n258#1:706,2\n258#1:708\n258#1:709\n258#1:710,18\n261#1:728,9\n261#1:738,15\n264#1:753,10\n264#1:764,3\n264#1:767,25\n267#1:792,10\n267#1:803\n267#1:804,9\n267#1:814,7\n267#1:821,20\n279#1:841,60\n282#1:901,56\n284#1:957\n287#1:958\n287#1:960,6\n289#1:966,7\n292#1:973,6\n295#1:979,5\n329#1:984,6\n335#1:990\n335#1:992,11\n335#1:1004,5\n338#1:1009,9\n338#1:1019,61\n340#1:1080\n343#1:1081\n343#1:1083,5\n345#1:1088\n348#1:1089,7\n351#1:1096,20\n371#1:1116\n374#1:1117,5\n374#1:1123,10\n376#1:1133,7\n379#1:1140,2\n384#1:1142\n384#1:1144,87\n387#1:1231,48\n410#1:1279\n416#1:1280,21\n437#1:1301,7\n441#1:1308,7\n443#1:1315,4\n445#1:1319,8\n449#1:1327,10\n453#1:1337,14\n457#1:1351,91\n460#1:1442,40\n463#1:1482\n463#1:1484,13\n465#1:1497\n465#1:1498\n465#1:1500,39\n467#1:1539,2\n467#1:1542,4\n477#1:1546,3\n477#1:1550,4\n477#1:1554\n477#1:1555,22\n477#1:1577,18\n483#1:1595,2\n483#1:1598,3\n483#1:1601\n483#1:1602,13\n483#1:1616,13\n483#1:1629,18\n488#1:1647,2\n488#1:1650\n488#1:1651\n488#1:1652,50\n488#1:1702,18\n498#1:1720,14\n568#1:1734,32\n570#1:1766,12\n578#1:1778,18\n586#1:1796\n586#1:1798\n588#1:1799,34\n287#1:959\n335#1:991\n343#1:1082\n384#1:1143\n463#1:1483\n465#1:1499\n467#1:1541\n477#1:1549\n483#1:1597\n488#1:1649\n586#1:1797\n*E\n" })
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel
{
    @JvmField
    @Nullable
    public Segment head;
    private long size;
    
    @JvmName(name = "size")
    public final long size() {
        return this.size;
    }
    
    public final void setSize$okio(final long <set-?>) {
        this.size = <set-?>;
    }
    
    @NotNull
    @Override
    public Buffer buffer() {
        return this;
    }
    
    @NotNull
    @Override
    public Buffer getBuffer() {
        return this;
    }
    
    @NotNull
    @Override
    public OutputStream outputStream() {
        return (OutputStream)new Buffer$outputStream.Buffer$outputStream$1(this);
    }
    
    @NotNull
    @Override
    public Buffer emitCompleteSegments() {
        return this;
    }
    
    @NotNull
    @Override
    public Buffer emit() {
        return this;
    }
    
    @Override
    public boolean exhausted() {
        return this.size == 0L;
    }
    
    @Override
    public void require(final long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }
    
    @Override
    public boolean request(final long byteCount) {
        return this.size >= byteCount;
    }
    
    @NotNull
    @Override
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }
    
    @NotNull
    @Override
    public InputStream inputStream() {
        return (InputStream)new Buffer$inputStream.Buffer$inputStream$1(this);
    }
    
    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull final OutputStream out, final long offset, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        long offset2 = offset;
        long byteCount2 = byteCount;
        -SegmentedByteString.checkOffsetAndCount(this.size, offset2, byteCount2);
        if (byteCount2 == 0L) {
            return this;
        }
        Segment s = this.head;
        while (true) {
            final long n = offset2;
            final Segment object = s;
            Intrinsics.checkNotNull(object);
            if (n < object.limit - s.pos) {
                break;
            }
            offset2 -= s.limit - s.pos;
            s = s.next;
        }
        while (byteCount2 > 0L) {
            final Segment object2 = s;
            Intrinsics.checkNotNull(object2);
            final int pos = (int)(object2.pos + offset2);
            final int a$iv = s.limit - pos;
            final int $i$f$minOf = 0;
            final int toCopy = (int)Math.min(a$iv, byteCount2);
            out.write(s.data, pos, toCopy);
            byteCount2 -= toCopy;
            offset2 = 0L;
            s = s.next;
        }
        return this;
    }
    
    public static /* synthetic */ Buffer copyTo$default(final Buffer buffer, final OutputStream out, long offset, long byteCount, final int n, final Object o) throws IOException {
        if ((n & 0x2) != 0x0) {
            offset = 0L;
        }
        if ((n & 0x4) != 0x0) {
            byteCount = buffer.size - offset;
        }
        return buffer.copyTo(out, offset, byteCount);
    }
    
    @NotNull
    public final Buffer copyTo(@NotNull final Buffer out, final long offset, final long byteCount) {
        Intrinsics.checkNotNullParameter(out, "out");
        final Buffer $this$commonCopyTo$iv = this;
        final int $i$f$commonCopyTo = 0;
        long offset$iv = offset;
        long byteCount$iv = byteCount;
        -SegmentedByteString.checkOffsetAndCount($this$commonCopyTo$iv.size(), offset$iv, byteCount$iv);
        Buffer buffer;
        if (byteCount$iv == 0L) {
            buffer = $this$commonCopyTo$iv;
        }
        else {
            out.setSize$okio(out.size() + byteCount$iv);
            Segment s$iv = $this$commonCopyTo$iv.head;
            while (true) {
                final long n = offset$iv;
                final Segment object = s$iv;
                Intrinsics.checkNotNull(object);
                if (n < object.limit - s$iv.pos) {
                    break;
                }
                offset$iv -= s$iv.limit - s$iv.pos;
                s$iv = s$iv.next;
            }
            while (byteCount$iv > 0L) {
                final Segment object2 = s$iv;
                Intrinsics.checkNotNull(object2);
                final Segment copy$iv = object2.sharedCopy();
                copy$iv.pos += (int)offset$iv;
                copy$iv.limit = Math.min(copy$iv.pos + (int)byteCount$iv, copy$iv.limit);
                if (out.head == null) {
                    copy$iv.prev = copy$iv;
                    copy$iv.next = copy$iv.prev;
                    out.head = copy$iv.next;
                }
                else {
                    final Segment head = out.head;
                    Intrinsics.checkNotNull(head);
                    final Segment prev = head.prev;
                    Intrinsics.checkNotNull(prev);
                    prev.push(copy$iv);
                }
                byteCount$iv -= copy$iv.limit - copy$iv.pos;
                offset$iv = 0L;
                s$iv = s$iv.next;
            }
            buffer = $this$commonCopyTo$iv;
        }
        return buffer;
    }
    
    @NotNull
    public final Buffer copyTo(@NotNull final Buffer out, final long offset) {
        Intrinsics.checkNotNullParameter(out, "out");
        return this.copyTo(out, offset, this.size - offset);
    }
    
    @JvmOverloads
    @NotNull
    public final Buffer writeTo(@NotNull final OutputStream out, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        long byteCount2 = byteCount;
        -SegmentedByteString.checkOffsetAndCount(this.size, 0L, byteCount2);
        Segment s = this.head;
        while (byteCount2 > 0L) {
            final Segment object = s;
            Intrinsics.checkNotNull(object);
            final int b$iv = object.limit - s.pos;
            final int $i$f$minOf = 0;
            final int toCopy = (int)Math.min(byteCount2, b$iv);
            out.write(s.data, s.pos, toCopy);
            final Segment segment = s;
            segment.pos += toCopy;
            this.size -= toCopy;
            byteCount2 -= toCopy;
            if (s.pos == s.limit) {
                final Segment toRecycle = s;
                s = toRecycle.pop();
                this.head = s;
                SegmentPool.recycle(toRecycle);
            }
        }
        return this;
    }
    
    public static /* synthetic */ Buffer writeTo$default(final Buffer buffer, final OutputStream out, long size, final int n, final Object o) throws IOException {
        if ((n & 0x2) != 0x0) {
            size = buffer.size;
        }
        return buffer.writeTo(out, size);
    }
    
    @NotNull
    public final Buffer readFrom(@NotNull final InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        this.readFrom(input, Long.MAX_VALUE, true);
        return this;
    }
    
    @NotNull
    public final Buffer readFrom(@NotNull final InputStream input, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (byteCount < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        this.readFrom(input, byteCount, false);
        return this;
    }
    
    private final void readFrom(final InputStream input, final long byteCount, final boolean forever) throws IOException {
        long byteCount2 = byteCount;
        while (byteCount2 > 0L || forever) {
            final Segment tail = this.writableSegment$okio(1);
            final int b$iv = 8192 - tail.limit;
            final int $i$f$minOf = 0;
            final int maxToCopy = (int)Math.min(byteCount2, b$iv);
            final int bytesRead = input.read(tail.data, tail.limit, maxToCopy);
            if (bytesRead == -1) {
                if (tail.pos == tail.limit) {
                    this.head = tail.pop();
                    SegmentPool.recycle(tail);
                }
                if (forever) {
                    return;
                }
                throw new EOFException();
            }
            else {
                tail.limit += bytesRead;
                this.size += bytesRead;
                byteCount2 -= bytesRead;
            }
        }
    }
    
    public final long completeSegmentByteCount() {
        final Buffer $this$commonCompleteSegmentByteCount$iv = this;
        final int $i$f$commonCompleteSegmentByteCount = 0;
        long result$iv = $this$commonCompleteSegmentByteCount$iv.size();
        long n;
        if (result$iv == 0L) {
            n = 0L;
        }
        else {
            final Segment head = $this$commonCompleteSegmentByteCount$iv.head;
            Intrinsics.checkNotNull(head);
            final Segment prev = head.prev;
            Intrinsics.checkNotNull(prev);
            final Segment tail$iv = prev;
            if (tail$iv.limit < 8192 && tail$iv.owner) {
                result$iv -= tail$iv.limit - tail$iv.pos;
            }
            n = result$iv;
        }
        return n;
    }
    
    @Override
    public byte readByte() throws EOFException {
        final Buffer $this$commonReadByte$iv = this;
        final int $i$f$commonReadByte = 0;
        if ($this$commonReadByte$iv.size() == 0L) {
            throw new EOFException();
        }
        final Segment head = $this$commonReadByte$iv.head;
        Intrinsics.checkNotNull(head);
        final Segment segment$iv = head;
        int pos$iv = segment$iv.pos;
        final int limit$iv = segment$iv.limit;
        final byte[] data$iv = segment$iv.data;
        final byte b$iv = data$iv[pos$iv++];
        $this$commonReadByte$iv.setSize$okio($this$commonReadByte$iv.size() - 1L);
        if (pos$iv == limit$iv) {
            $this$commonReadByte$iv.head = segment$iv.pop();
            SegmentPool.recycle(segment$iv);
        }
        else {
            segment$iv.pos = pos$iv;
        }
        return b$iv;
    }
    
    @JvmName(name = "getByte")
    public final byte getByte(final long pos) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$commonGet$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$commonGet
        //     5: aload_3         /* $this$commonGet$iv */
        //     6: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     9: lload_1         /* pos */
        //    10: lconst_1       
        //    11: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.checkOffsetAndCount:(JJJ)V
        //    14: aload_3         /* $this$commonGet$iv */
        //    15: astore          $this$seek$iv$iv
        //    17: iconst_0       
        //    18: istore          $i$f$seek
        //    20: aload           $this$seek$iv$iv
        //    22: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    25: dup            
        //    26: ifnonnull       66
        //    29: pop            
        //    30: aconst_null    
        //    31: ldc2_w          -1
        //    34: lstore          7
        //    36: astore          s$iv
        //    38: iconst_0       
        //    39: istore          $i$a$-seek--Buffer$commonGet$1$iv
        //    41: aload           s$iv
        //    43: dup            
        //    44: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    47: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //    50: aload           s$iv
        //    52: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    55: i2l            
        //    56: lload_1         /* pos */
        //    57: ladd           
        //    58: lload           offset$iv
        //    60: lsub           
        //    61: l2i            
        //    62: baload         
        //    63: goto            240
        //    66: astore          s$iv$iv
        //    68: aload           $this$seek$iv$iv
        //    70: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    73: lload_1         /* pos */
        //    74: lsub           
        //    75: lload_1         /* pos */
        //    76: lcmp           
        //    77: ifge            161
        //    80: aload           $this$seek$iv$iv
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    85: lstore          offset$iv$iv
        //    87: lload           offset$iv$iv
        //    89: lload_1         /* pos */
        //    90: lcmp           
        //    91: ifle            125
        //    94: aload           s$iv$iv
        //    96: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    99: dup            
        //   100: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   103: astore          s$iv$iv
        //   105: lload           offset$iv$iv
        //   107: aload           s$iv$iv
        //   109: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   112: aload           s$iv$iv
        //   114: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   117: isub           
        //   118: i2l            
        //   119: lsub           
        //   120: lstore          offset$iv$iv
        //   122: goto            87
        //   125: aload           s$iv$iv
        //   127: lload           offset$iv$iv
        //   129: lstore          14
        //   131: astore          s$iv
        //   133: iconst_0       
        //   134: istore          $i$a$-seek--Buffer$commonGet$1$iv
        //   136: aload           s$iv
        //   138: dup            
        //   139: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   142: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   145: aload           s$iv
        //   147: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   150: i2l            
        //   151: lload_1         /* pos */
        //   152: ladd           
        //   153: lload           offset$iv
        //   155: lsub           
        //   156: l2i            
        //   157: baload         
        //   158: goto            240
        //   161: lconst_0       
        //   162: lstore          offset$iv$iv
        //   164: nop            
        //   165: lload           offset$iv$iv
        //   167: aload           s$iv$iv
        //   169: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   172: aload           s$iv$iv
        //   174: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   177: isub           
        //   178: i2l            
        //   179: ladd           
        //   180: lstore          nextOffset$iv$iv
        //   182: lload           nextOffset$iv$iv
        //   184: lload_1         /* pos */
        //   185: lcmp           
        //   186: ifgt            207
        //   189: aload           s$iv$iv
        //   191: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   194: dup            
        //   195: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   198: astore          s$iv$iv
        //   200: lload           nextOffset$iv$iv
        //   202: lstore          offset$iv$iv
        //   204: goto            164
        //   207: aload           s$iv$iv
        //   209: lload           offset$iv$iv
        //   211: lstore          18
        //   213: astore          s$iv
        //   215: iconst_0       
        //   216: istore          $i$a$-seek--Buffer$commonGet$1$iv
        //   218: aload           s$iv
        //   220: dup            
        //   221: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   224: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   227: aload           s$iv
        //   229: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   232: i2l            
        //   233: lload_1         /* pos */
        //   234: ladd           
        //   235: lload           offset$iv
        //   237: lsub           
        //   238: l2i            
        //   239: baload         
        //   240: ireturn        
        //    StackMapTable: 00 07 FF 00 42 00 06 07 00 02 04 07 00 02 01 07 00 02 01 00 01 07 00 E8 FF 00 14 00 0C 07 00 02 04 07 00 02 01 07 00 02 01 00 00 00 00 07 00 E8 04 00 00 25 FA 00 23 FC 00 02 04 FF 00 2A 00 0B 07 00 02 04 07 00 02 01 07 00 02 01 04 00 00 07 00 E8 04 00 00 FF 00 20 00 06 07 00 02 04 07 00 02 01 07 00 02 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public short readShort() throws EOFException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonReadShort$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonReadShort */
        //     4: aload_1         /* $this$commonReadShort$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     8: ldc2_w          2
        //    11: lcmp           
        //    12: ifge            23
        //    15: new             Ljava/io/EOFException;
        //    18: dup            
        //    19: invokespecial   java/io/EOFException.<init>:()V
        //    22: athrow         
        //    23: aload_1         /* $this$commonReadShort$iv */
        //    24: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    27: dup            
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    31: astore_3        /* segment$iv */
        //    32: aload_3         /* segment$iv */
        //    33: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    36: istore          pos$iv
        //    38: aload_3         /* segment$iv */
        //    39: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    42: istore          limit$iv
        //    44: iload           limit$iv
        //    46: iload           pos$iv
        //    48: isub           
        //    49: iconst_2       
        //    50: if_icmpge       103
        //    53: aload_1         /* $this$commonReadShort$iv */
        //    54: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    57: istore          6
        //    59: sipush          255
        //    62: istore          other$iv$iv
        //    64: iconst_0       
        //    65: istore          $i$f$and
        //    67: iload           $this$and$iv$iv
        //    69: iload           other$iv$iv
        //    71: iand           
        //    72: bipush          8
        //    74: ishl           
        //    75: aload_1         /* $this$commonReadShort$iv */
        //    76: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    79: istore          6
        //    81: sipush          255
        //    84: istore          other$iv$iv
        //    86: iconst_0       
        //    87: istore          $i$f$and
        //    89: iload           $this$and$iv$iv
        //    91: iload           other$iv$iv
        //    93: iand           
        //    94: ior            
        //    95: istore          s$iv
        //    97: iload           s$iv
        //    99: i2s            
        //   100: goto            204
        //   103: aload_3         /* segment$iv */
        //   104: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   107: astore          data$iv
        //   109: aload           data$iv
        //   111: iload           pos$iv
        //   113: iinc            pos$iv, 1
        //   116: baload         
        //   117: istore          7
        //   119: sipush          255
        //   122: istore          other$iv$iv
        //   124: iconst_0       
        //   125: istore          $i$f$and
        //   127: iload           $this$and$iv$iv
        //   129: iload           other$iv$iv
        //   131: iand           
        //   132: bipush          8
        //   134: ishl           
        //   135: aload           data$iv
        //   137: iload           pos$iv
        //   139: iinc            pos$iv, 1
        //   142: baload         
        //   143: istore          7
        //   145: sipush          255
        //   148: istore          other$iv$iv
        //   150: iconst_0       
        //   151: istore          $i$f$and
        //   153: iload           $this$and$iv$iv
        //   155: iload           other$iv$iv
        //   157: iand           
        //   158: ior            
        //   159: istore          s$iv
        //   161: aload_1         /* $this$commonReadShort$iv */
        //   162: aload_1         /* $this$commonReadShort$iv */
        //   163: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   166: ldc2_w          2
        //   169: lsub           
        //   170: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   173: iload           pos$iv
        //   175: iload           limit$iv
        //   177: if_icmpne       195
        //   180: aload_1         /* $this$commonReadShort$iv */
        //   181: aload_3         /* segment$iv */
        //   182: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   185: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   188: aload_3         /* segment$iv */
        //   189: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   192: goto            201
        //   195: aload_3         /* segment$iv */
        //   196: iload           pos$iv
        //   198: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   201: iload           s$iv
        //   203: i2s            
        //   204: ireturn        
        //    Exceptions:
        //  throws java.io.EOFException
        //    StackMapTable: 00 05 FD 00 17 07 00 02 01 FE 00 4F 07 00 E8 01 01 FF 00 5B 00 0B 07 00 02 07 00 02 01 07 00 E8 01 01 01 01 01 07 01 69 01 00 00 05 FF 00 02 00 09 07 00 02 07 00 02 01 07 00 E8 01 01 01 01 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public int readInt() throws EOFException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonReadInt$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonReadInt */
        //     4: aload_1         /* $this$commonReadInt$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     8: ldc2_w          4
        //    11: lcmp           
        //    12: ifge            23
        //    15: new             Ljava/io/EOFException;
        //    18: dup            
        //    19: invokespecial   java/io/EOFException.<init>:()V
        //    22: athrow         
        //    23: aload_1         /* $this$commonReadInt$iv */
        //    24: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    27: dup            
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    31: astore_3        /* segment$iv */
        //    32: aload_3         /* segment$iv */
        //    33: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    36: istore          pos$iv
        //    38: aload_3         /* segment$iv */
        //    39: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    42: istore          limit$iv
        //    44: iload           limit$iv
        //    46: iload           pos$iv
        //    48: isub           
        //    49: i2l            
        //    50: ldc2_w          4
        //    53: lcmp           
        //    54: ifge            148
        //    57: aload_1         /* $this$commonReadInt$iv */
        //    58: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    61: istore          6
        //    63: sipush          255
        //    66: istore          other$iv$iv
        //    68: iconst_0       
        //    69: istore          $i$f$and
        //    71: iload           $this$and$iv$iv
        //    73: iload           other$iv$iv
        //    75: iand           
        //    76: bipush          24
        //    78: ishl           
        //    79: aload_1         /* $this$commonReadInt$iv */
        //    80: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //    83: istore          6
        //    85: sipush          255
        //    88: istore          other$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$and
        //    93: iload           $this$and$iv$iv
        //    95: iload           other$iv$iv
        //    97: iand           
        //    98: bipush          16
        //   100: ishl           
        //   101: ior            
        //   102: aload_1         /* $this$commonReadInt$iv */
        //   103: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //   106: istore          6
        //   108: sipush          255
        //   111: istore          other$iv$iv
        //   113: iconst_0       
        //   114: istore          $i$f$and
        //   116: iload           $this$and$iv$iv
        //   118: iload           other$iv$iv
        //   120: iand           
        //   121: bipush          8
        //   123: ishl           
        //   124: ior            
        //   125: aload_1         /* $this$commonReadInt$iv */
        //   126: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByte:()B
        //   129: istore          6
        //   131: sipush          255
        //   134: istore          other$iv$iv
        //   136: iconst_0       
        //   137: istore          $i$f$and
        //   139: iload           $this$and$iv$iv
        //   141: iload           other$iv$iv
        //   143: iand           
        //   144: ior            
        //   145: goto            302
        //   148: aload_3         /* segment$iv */
        //   149: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   152: astore          data$iv
        //   154: aload           data$iv
        //   156: iload           pos$iv
        //   158: iinc            pos$iv, 1
        //   161: baload         
        //   162: istore          8
        //   164: sipush          255
        //   167: istore          other$iv$iv
        //   169: iconst_0       
        //   170: istore          $i$f$and
        //   172: iload           $this$and$iv$iv
        //   174: iload           other$iv$iv
        //   176: iand           
        //   177: bipush          24
        //   179: ishl           
        //   180: aload           data$iv
        //   182: iload           pos$iv
        //   184: iinc            pos$iv, 1
        //   187: baload         
        //   188: istore          8
        //   190: sipush          255
        //   193: istore          other$iv$iv
        //   195: iconst_0       
        //   196: istore          $i$f$and
        //   198: iload           $this$and$iv$iv
        //   200: iload           other$iv$iv
        //   202: iand           
        //   203: bipush          16
        //   205: ishl           
        //   206: ior            
        //   207: aload           data$iv
        //   209: iload           pos$iv
        //   211: iinc            pos$iv, 1
        //   214: baload         
        //   215: istore          8
        //   217: sipush          255
        //   220: istore          other$iv$iv
        //   222: iconst_0       
        //   223: istore          $i$f$and
        //   225: iload           $this$and$iv$iv
        //   227: iload           other$iv$iv
        //   229: iand           
        //   230: bipush          8
        //   232: ishl           
        //   233: ior            
        //   234: aload           data$iv
        //   236: iload           pos$iv
        //   238: iinc            pos$iv, 1
        //   241: baload         
        //   242: istore          8
        //   244: sipush          255
        //   247: istore          other$iv$iv
        //   249: iconst_0       
        //   250: istore          $i$f$and
        //   252: iload           $this$and$iv$iv
        //   254: iload           other$iv$iv
        //   256: iand           
        //   257: ior            
        //   258: istore          i$iv
        //   260: aload_1         /* $this$commonReadInt$iv */
        //   261: aload_1         /* $this$commonReadInt$iv */
        //   262: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   265: ldc2_w          4
        //   268: lsub           
        //   269: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   272: iload           pos$iv
        //   274: iload           limit$iv
        //   276: if_icmpne       294
        //   279: aload_1         /* $this$commonReadInt$iv */
        //   280: aload_3         /* segment$iv */
        //   281: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   284: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   287: aload_3         /* segment$iv */
        //   288: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   291: goto            300
        //   294: aload_3         /* segment$iv */
        //   295: iload           pos$iv
        //   297: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   300: iload           i$iv
        //   302: ireturn        
        //    Exceptions:
        //  throws java.io.EOFException
        //    StackMapTable: 00 05 FD 00 17 07 00 02 01 FE 00 7C 07 00 E8 01 01 FF 00 91 00 0B 07 00 02 07 00 02 01 07 00 E8 01 01 07 01 69 01 01 01 01 00 00 05 FF 00 01 00 09 07 00 02 07 00 02 01 07 00 E8 01 01 00 01 01 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public long readLong() throws EOFException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonReadLong$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonReadLong */
        //     4: aload_1         /* $this$commonReadLong$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     8: ldc2_w          8
        //    11: lcmp           
        //    12: ifge            23
        //    15: new             Ljava/io/EOFException;
        //    18: dup            
        //    19: invokespecial   java/io/EOFException.<init>:()V
        //    22: athrow         
        //    23: aload_1         /* $this$commonReadLong$iv */
        //    24: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    27: dup            
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    31: astore_3        /* segment$iv */
        //    32: aload_3         /* segment$iv */
        //    33: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //    36: istore          pos$iv
        //    38: aload_3         /* segment$iv */
        //    39: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //    42: istore          limit$iv
        //    44: iload           limit$iv
        //    46: iload           pos$iv
        //    48: isub           
        //    49: i2l            
        //    50: ldc2_w          8
        //    53: lcmp           
        //    54: ifge            104
        //    57: aload_1         /* $this$commonReadLong$iv */
        //    58: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readInt:()I
        //    61: istore          6
        //    63: ldc2_w          4294967295
        //    66: lstore          other$iv$iv
        //    68: iconst_0       
        //    69: istore          $i$f$and
        //    71: iload           $this$and$iv$iv
        //    73: i2l            
        //    74: lload           other$iv$iv
        //    76: land           
        //    77: bipush          32
        //    79: lshl           
        //    80: aload_1         /* $this$commonReadLong$iv */
        //    81: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readInt:()I
        //    84: istore          6
        //    86: ldc2_w          4294967295
        //    89: lstore          other$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$f$and
        //    94: iload           $this$and$iv$iv
        //    96: i2l            
        //    97: lload           other$iv$iv
        //    99: land           
        //   100: lor            
        //   101: goto            374
        //   104: aload_3         /* segment$iv */
        //   105: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   108: astore          data$iv
        //   110: aload           data$iv
        //   112: iload           pos$iv
        //   114: iinc            pos$iv, 1
        //   117: baload         
        //   118: istore          9
        //   120: ldc2_w          255
        //   123: lstore          other$iv$iv
        //   125: iconst_0       
        //   126: istore          $i$f$and
        //   128: iload           $this$and$iv$iv
        //   130: i2l            
        //   131: lload           other$iv$iv
        //   133: land           
        //   134: bipush          56
        //   136: lshl           
        //   137: aload           data$iv
        //   139: iload           pos$iv
        //   141: iinc            pos$iv, 1
        //   144: baload         
        //   145: istore          9
        //   147: ldc2_w          255
        //   150: lstore          other$iv$iv
        //   152: iconst_0       
        //   153: istore          $i$f$and
        //   155: iload           $this$and$iv$iv
        //   157: i2l            
        //   158: lload           other$iv$iv
        //   160: land           
        //   161: bipush          48
        //   163: lshl           
        //   164: lor            
        //   165: aload           data$iv
        //   167: iload           pos$iv
        //   169: iinc            pos$iv, 1
        //   172: baload         
        //   173: istore          9
        //   175: ldc2_w          255
        //   178: lstore          other$iv$iv
        //   180: iconst_0       
        //   181: istore          $i$f$and
        //   183: iload           $this$and$iv$iv
        //   185: i2l            
        //   186: lload           other$iv$iv
        //   188: land           
        //   189: bipush          40
        //   191: lshl           
        //   192: lor            
        //   193: aload           data$iv
        //   195: iload           pos$iv
        //   197: iinc            pos$iv, 1
        //   200: baload         
        //   201: istore          9
        //   203: ldc2_w          255
        //   206: lstore          other$iv$iv
        //   208: iconst_0       
        //   209: istore          $i$f$and
        //   211: iload           $this$and$iv$iv
        //   213: i2l            
        //   214: lload           other$iv$iv
        //   216: land           
        //   217: bipush          32
        //   219: lshl           
        //   220: lor            
        //   221: aload           data$iv
        //   223: iload           pos$iv
        //   225: iinc            pos$iv, 1
        //   228: baload         
        //   229: istore          9
        //   231: ldc2_w          255
        //   234: lstore          other$iv$iv
        //   236: iconst_0       
        //   237: istore          $i$f$and
        //   239: iload           $this$and$iv$iv
        //   241: i2l            
        //   242: lload           other$iv$iv
        //   244: land           
        //   245: bipush          24
        //   247: lshl           
        //   248: lor            
        //   249: aload           data$iv
        //   251: iload           pos$iv
        //   253: iinc            pos$iv, 1
        //   256: baload         
        //   257: istore          9
        //   259: ldc2_w          255
        //   262: lstore          other$iv$iv
        //   264: iconst_0       
        //   265: istore          $i$f$and
        //   267: iload           $this$and$iv$iv
        //   269: i2l            
        //   270: lload           other$iv$iv
        //   272: land           
        //   273: bipush          16
        //   275: lshl           
        //   276: lor            
        //   277: aload           data$iv
        //   279: iload           pos$iv
        //   281: iinc            pos$iv, 1
        //   284: baload         
        //   285: istore          9
        //   287: ldc2_w          255
        //   290: lstore          other$iv$iv
        //   292: iconst_0       
        //   293: istore          $i$f$and
        //   295: iload           $this$and$iv$iv
        //   297: i2l            
        //   298: lload           other$iv$iv
        //   300: land           
        //   301: bipush          8
        //   303: lshl           
        //   304: lor            
        //   305: aload           data$iv
        //   307: iload           pos$iv
        //   309: iinc            pos$iv, 1
        //   312: baload         
        //   313: istore          9
        //   315: ldc2_w          255
        //   318: lstore          other$iv$iv
        //   320: iconst_0       
        //   321: istore          $i$f$and
        //   323: iload           $this$and$iv$iv
        //   325: i2l            
        //   326: lload           other$iv$iv
        //   328: land           
        //   329: lor            
        //   330: lstore          v$iv
        //   332: aload_1         /* $this$commonReadLong$iv */
        //   333: aload_1         /* $this$commonReadLong$iv */
        //   334: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   337: ldc2_w          8
        //   340: lsub           
        //   341: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.setSize$okio:(J)V
        //   344: iload           pos$iv
        //   346: iload           limit$iv
        //   348: if_icmpne       366
        //   351: aload_1         /* $this$commonReadLong$iv */
        //   352: aload_3         /* segment$iv */
        //   353: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Segment.pop:()Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   356: putfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   359: aload_3         /* segment$iv */
        //   360: invokestatic    ru/elementcraft/commons/__libraries__/okio/SegmentPool.recycle:(Lru/elementcraft/commons/__libraries__/okio/Segment;)V
        //   363: goto            372
        //   366: aload_3         /* segment$iv */
        //   367: iload           pos$iv
        //   369: putfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   372: lload           v$iv
        //   374: lreturn        
        //    Exceptions:
        //  throws java.io.EOFException
        //    StackMapTable: 00 05 FD 00 17 07 00 02 01 FE 00 50 07 00 E8 01 01 FF 01 05 00 0B 07 00 02 07 00 02 01 07 00 E8 01 01 07 01 69 04 01 04 01 00 00 05 FF 00 01 00 09 07 00 02 07 00 02 01 07 00 E8 01 01 00 04 01 00 01 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public short readShortLe() throws EOFException {
        return -SegmentedByteString.reverseBytes(this.readShort());
    }
    
    @Override
    public int readIntLe() throws EOFException {
        return -SegmentedByteString.reverseBytes(this.readInt());
    }
    
    @Override
    public long readLongLe() throws EOFException {
        return -SegmentedByteString.reverseBytes(this.readLong());
    }
    
    @Override
    public long readDecimalLong() throws EOFException {
        final Buffer $this$commonReadDecimalLong$iv = this;
        final int $i$f$commonReadDecimalLong = 0;
        if ($this$commonReadDecimalLong$iv.size() == 0L) {
            throw new EOFException();
        }
        long value$iv = 0L;
        int seen$iv = 0;
        boolean negative$iv = false;
        boolean done$iv = false;
        long overflowDigit$iv = -7L;
        do {
            final Segment head = $this$commonReadDecimalLong$iv.head;
            Intrinsics.checkNotNull(head);
            final Segment segment$iv = head;
            final byte[] data$iv = segment$iv.data;
            int pos$iv;
            int limit$iv;
            for (pos$iv = segment$iv.pos, limit$iv = segment$iv.limit; pos$iv < limit$iv; ++pos$iv, ++seen$iv) {
                final byte b$iv = data$iv[pos$iv];
                if (b$iv >= 48 && b$iv <= 57) {
                    final int digit$iv = 48 - b$iv;
                    if (value$iv < -922337203685477580L || (value$iv == -922337203685477580L && digit$iv < overflowDigit$iv)) {
                        final Buffer buffer$iv = new Buffer().writeDecimalLong(value$iv).writeByte((int)b$iv);
                        if (!negative$iv) {
                            buffer$iv.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + buffer$iv.readUtf8());
                    }
                    value$iv *= 10L;
                    value$iv += digit$iv;
                }
                else {
                    if (b$iv != 45 || seen$iv != 0) {
                        done$iv = true;
                        break;
                    }
                    negative$iv = true;
                    --overflowDigit$iv;
                }
            }
            if (pos$iv == limit$iv) {
                $this$commonReadDecimalLong$iv.head = segment$iv.pop();
                SegmentPool.recycle(segment$iv);
            }
            else {
                segment$iv.pos = pos$iv;
            }
        } while (!done$iv && $this$commonReadDecimalLong$iv.head != null);
        $this$commonReadDecimalLong$iv.setSize$okio($this$commonReadDecimalLong$iv.size() - seen$iv);
        final int minimumSeen$iv = negative$iv ? 2 : 1;
        if (seen$iv >= minimumSeen$iv) {
            return negative$iv ? value$iv : (-value$iv);
        }
        if ($this$commonReadDecimalLong$iv.size() == 0L) {
            throw new EOFException();
        }
        final String expected$iv = negative$iv ? "Expected a digit" : "Expected a digit or '-'";
        throw new NumberFormatException(expected$iv + " but was 0x" + -SegmentedByteString.toHexString($this$commonReadDecimalLong$iv.getByte(0L)));
    }
    
    @Override
    public long readHexadecimalUnsignedLong() throws EOFException {
        final Buffer $this$commonReadHexadecimalUnsignedLong$iv = this;
        final int $i$f$commonReadHexadecimalUnsignedLong = 0;
        if ($this$commonReadHexadecimalUnsignedLong$iv.size() == 0L) {
            throw new EOFException();
        }
        long value$iv = 0L;
        int seen$iv = 0;
        boolean done$iv = false;
        do {
            final Segment head = $this$commonReadHexadecimalUnsignedLong$iv.head;
            Intrinsics.checkNotNull(head);
            final Segment segment$iv = head;
            final byte[] data$iv = segment$iv.data;
            int pos$iv;
            int limit$iv;
            for (pos$iv = segment$iv.pos, limit$iv = segment$iv.limit; pos$iv < limit$iv; ++pos$iv, ++seen$iv) {
                int digit$iv = 0;
                final byte b$iv = data$iv[pos$iv];
                if (b$iv >= 48 && b$iv <= 57) {
                    digit$iv = b$iv - 48;
                }
                else if (b$iv >= 97 && b$iv <= 102) {
                    digit$iv = b$iv - 97 + 10;
                }
                else if (b$iv >= 65 && b$iv <= 70) {
                    digit$iv = b$iv - 65 + 10;
                }
                else {
                    if (seen$iv == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + -SegmentedByteString.toHexString(b$iv));
                    }
                    done$iv = true;
                    break;
                }
                if ((value$iv & 0xF000000000000000L) != 0x0L) {
                    final Buffer buffer$iv = new Buffer().writeHexadecimalUnsignedLong(value$iv).writeByte((int)b$iv);
                    throw new NumberFormatException("Number too large: " + buffer$iv.readUtf8());
                }
                value$iv <<= 4;
                value$iv |= digit$iv;
            }
            if (pos$iv == limit$iv) {
                $this$commonReadHexadecimalUnsignedLong$iv.head = segment$iv.pop();
                SegmentPool.recycle(segment$iv);
            }
            else {
                segment$iv.pos = pos$iv;
            }
        } while (!done$iv && $this$commonReadHexadecimalUnsignedLong$iv.head != null);
        $this$commonReadHexadecimalUnsignedLong$iv.setSize$okio($this$commonReadHexadecimalUnsignedLong$iv.size() - seen$iv);
        return value$iv;
    }
    
    @NotNull
    @Override
    public ByteString readByteString() {
        final Buffer $this$commonReadByteString$iv = this;
        final int $i$f$commonReadByteString = 0;
        return $this$commonReadByteString$iv.readByteString($this$commonReadByteString$iv.size());
    }
    
    @NotNull
    @Override
    public ByteString readByteString(final long byteCount) throws EOFException {
        final Buffer $this$commonReadByteString$iv = this;
        final int $i$f$commonReadByteString = 0;
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteString$iv.size() < byteCount) {
            throw new EOFException();
        }
        ByteString byteString;
        if (byteCount >= 4096L) {
            final ByteString it$iv = $this$commonReadByteString$iv.snapshot((int)byteCount);
            final int n2 = 0;
            $this$commonReadByteString$iv.skip(byteCount);
            byteString = it$iv;
        }
        else {
            byteString = new ByteString($this$commonReadByteString$iv.readByteArray(byteCount));
        }
        return byteString;
    }
    
    @Override
    public int select(@NotNull final Options options) {
        Intrinsics.checkNotNullParameter(options, "options");
        final Buffer $this$commonSelect$iv = this;
        final int $i$f$commonSelect = 0;
        final int index$iv = -Buffer.selectPrefix$default($this$commonSelect$iv, options, false, 2, null);
        int n;
        if (index$iv == -1) {
            n = -1;
        }
        else {
            final int selectedSize$iv = options.getByteStrings$okio()[index$iv].size();
            $this$commonSelect$iv.skip(selectedSize$iv);
            n = index$iv;
        }
        return n;
    }
    
    @Override
    public void readFully(@NotNull final Buffer sink, final long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonReadFully$iv = this;
        final int $i$f$commonReadFully = 0;
        if ($this$commonReadFully$iv.size() < byteCount) {
            sink.write($this$commonReadFully$iv, $this$commonReadFully$iv.size());
            throw new EOFException();
        }
        sink.write($this$commonReadFully$iv, byteCount);
    }
    
    @Override
    public long readAll(@NotNull final Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonReadAll$iv = this;
        final int $i$f$commonReadAll = 0;
        final long byteCount$iv = $this$commonReadAll$iv.size();
        if (byteCount$iv > 0L) {
            sink.write($this$commonReadAll$iv, byteCount$iv);
        }
        return byteCount$iv;
    }
    
    @NotNull
    @Override
    public String readUtf8() {
        return this.readString(this.size, Charsets.UTF_8);
    }
    
    @NotNull
    @Override
    public String readUtf8(final long byteCount) throws EOFException {
        return this.readString(byteCount, Charsets.UTF_8);
    }
    
    @NotNull
    @Override
    public String readString(@NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return this.readString(this.size, charset);
    }
    
    @NotNull
    @Override
    public String readString(final long byteCount, @NotNull final Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0L) {
            return "";
        }
        final Segment head = this.head;
        Intrinsics.checkNotNull(head);
        final Segment s = head;
        if (s.pos + byteCount > s.limit) {
            return new String(this.readByteArray(byteCount), charset);
        }
        final String result = new String(s.data, s.pos, (int)byteCount, charset);
        s.pos += (int)byteCount;
        this.size -= byteCount;
        if (s.pos == s.limit) {
            this.head = s.pop();
            SegmentPool.recycle(s);
        }
        return result;
    }
    
    @Nullable
    @Override
    public String readUtf8Line() throws EOFException {
        final Buffer $this$commonReadUtf8Line$iv = this;
        final int $i$f$commonReadUtf8Line = 0;
        final long newline$iv = $this$commonReadUtf8Line$iv.indexOf((byte)10);
        return (newline$iv != -1L) ? -Buffer.readUtf8Line($this$commonReadUtf8Line$iv, newline$iv) : (($this$commonReadUtf8Line$iv.size() != 0L) ? $this$commonReadUtf8Line$iv.readUtf8($this$commonReadUtf8Line$iv.size()) : null);
    }
    
    @NotNull
    @Override
    public String readUtf8LineStrict() throws EOFException {
        return this.readUtf8LineStrict(Long.MAX_VALUE);
    }
    
    @NotNull
    @Override
    public String readUtf8LineStrict(final long limit) throws EOFException {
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
        //    20: istore          $i$a$-require--Buffer$commonReadUtf8LineStrict$1$iv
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
        //    82: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.indexOf:(BJJ)J
        //    85: lstore          newline$iv
        //    87: lload           newline$iv
        //    89: ldc2_w          -1
        //    92: lcmp           
        //    93: ifeq            105
        //    96: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //    97: lload           newline$iv
        //    99: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   102: goto            246
        //   105: lload           scanLength$iv
        //   107: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   108: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   111: lcmp           
        //   112: ifge            148
        //   115: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   116: lload           scanLength$iv
        //   118: lconst_1       
        //   119: lsub           
        //   120: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   123: bipush          13
        //   125: if_icmpne       148
        //   128: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   129: lload           scanLength$iv
        //   131: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   134: bipush          10
        //   136: if_icmpne       148
        //   139: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   140: lload           scanLength$iv
        //   142: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.readUtf8Line:(Lru/elementcraft/commons/__libraries__/okio/Buffer;J)Ljava/lang/String;
        //   145: goto            246
        //   148: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   151: dup            
        //   152: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //   155: astore          data$iv
        //   157: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   158: aload           data$iv
        //   160: lconst_0       
        //   161: bipush          32
        //   163: istore          11
        //   165: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   166: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   169: lstore          b$iv$iv
        //   171: iconst_0       
        //   172: istore          $i$f$minOf
        //   174: iload           a$iv$iv
        //   176: i2l            
        //   177: lload           b$iv$iv
        //   179: invokestatic    java/lang/Math.min:(JJ)J
        //   182: nop            
        //   183: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.copyTo:(Lru/elementcraft/commons/__libraries__/okio/Buffer;JJ)Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   186: pop            
        //   187: new             Ljava/io/EOFException;
        //   190: dup            
        //   191: new             Ljava/lang/StringBuilder;
        //   194: dup            
        //   195: invokespecial   java/lang/StringBuilder.<init>:()V
        //   198: ldc_w           "\\n not found: limit="
        //   201: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   204: nop            
        //   205: aload_3         /* $this$commonReadUtf8LineStrict$iv */
        //   206: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   209: lload_1         /* limit */
        //   210: invokestatic    java/lang/Math.min:(JJ)J
        //   213: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   216: ldc_w           " content="
        //   219: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   222: aload           data$iv
        //   224: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readByteString:()Lru/elementcraft/commons/__libraries__/okio/ByteString;
        //   227: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.hex:()Ljava/lang/String;
        //   230: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   233: sipush          8230
        //   236: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   239: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   242: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   245: athrow         
        //   246: areturn        
        //    Exceptions:
        //  throws java.io.EOFException
        //    StackMapTable: 00 08 FD 00 0F 07 00 02 01 40 01 28 0D 42 04 FE 00 1E 00 04 04 2A F7 00 61 07 01 BE
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public int readUtf8CodePoint() throws EOFException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$commonReadUtf8CodePoint$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$commonReadUtf8CodePoint */
        //     4: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //     5: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //     8: lconst_0       
        //     9: lcmp           
        //    10: ifne            21
        //    13: new             Ljava/io/EOFException;
        //    16: dup            
        //    17: invokespecial   java/io/EOFException.<init>:()V
        //    20: athrow         
        //    21: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //    22: lconst_0       
        //    23: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //    26: istore_3        /* b0$iv */
        //    27: iconst_0       
        //    28: istore          codePoint$iv
        //    30: iconst_0       
        //    31: istore          byteCount$iv
        //    33: iconst_0       
        //    34: istore          min$iv
        //    36: nop            
        //    37: iload_3         /* b0$iv */
        //    38: istore          7
        //    40: sipush          128
        //    43: istore          other$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$and
        //    48: iload           $this$and$iv$iv
        //    50: iload           other$iv$iv
        //    52: iand           
        //    53: ifne            82
        //    56: iload_3         /* b0$iv */
        //    57: istore          7
        //    59: bipush          127
        //    61: istore          other$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$and
        //    66: iload           $this$and$iv$iv
        //    68: iload           other$iv$iv
        //    70: iand           
        //    71: istore          codePoint$iv
        //    73: iconst_1       
        //    74: istore          byteCount$iv
        //    76: iconst_0       
        //    77: istore          min$iv
        //    79: goto            243
        //    82: iload_3         /* b0$iv */
        //    83: istore          7
        //    85: sipush          224
        //    88: istore          other$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$and
        //    93: iload           $this$and$iv$iv
        //    95: iload           other$iv$iv
        //    97: iand           
        //    98: sipush          192
        //   101: if_icmpne       132
        //   104: iload_3         /* b0$iv */
        //   105: istore          7
        //   107: bipush          31
        //   109: istore          other$iv$iv
        //   111: iconst_0       
        //   112: istore          $i$f$and
        //   114: iload           $this$and$iv$iv
        //   116: iload           other$iv$iv
        //   118: iand           
        //   119: istore          codePoint$iv
        //   121: iconst_2       
        //   122: istore          byteCount$iv
        //   124: sipush          128
        //   127: istore          min$iv
        //   129: goto            243
        //   132: iload_3         /* b0$iv */
        //   133: istore          7
        //   135: sipush          240
        //   138: istore          other$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$and
        //   143: iload           $this$and$iv$iv
        //   145: iload           other$iv$iv
        //   147: iand           
        //   148: sipush          224
        //   151: if_icmpne       182
        //   154: iload_3         /* b0$iv */
        //   155: istore          7
        //   157: bipush          15
        //   159: istore          other$iv$iv
        //   161: iconst_0       
        //   162: istore          $i$f$and
        //   164: iload           $this$and$iv$iv
        //   166: iload           other$iv$iv
        //   168: iand           
        //   169: istore          codePoint$iv
        //   171: iconst_3       
        //   172: istore          byteCount$iv
        //   174: sipush          2048
        //   177: istore          min$iv
        //   179: goto            243
        //   182: iload_3         /* b0$iv */
        //   183: istore          7
        //   185: sipush          248
        //   188: istore          other$iv$iv
        //   190: iconst_0       
        //   191: istore          $i$f$and
        //   193: iload           $this$and$iv$iv
        //   195: iload           other$iv$iv
        //   197: iand           
        //   198: sipush          240
        //   201: if_icmpne       232
        //   204: iload_3         /* b0$iv */
        //   205: istore          7
        //   207: bipush          7
        //   209: istore          other$iv$iv
        //   211: iconst_0       
        //   212: istore          $i$f$and
        //   214: iload           $this$and$iv$iv
        //   216: iload           other$iv$iv
        //   218: iand           
        //   219: istore          codePoint$iv
        //   221: iconst_4       
        //   222: istore          byteCount$iv
        //   224: ldc_w           65536
        //   227: istore          min$iv
        //   229: goto            243
        //   232: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   233: lconst_1       
        //   234: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   237: ldc_w           65533
        //   240: goto            478
        //   243: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   244: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   247: iload           byteCount$iv
        //   249: i2l            
        //   250: lcmp           
        //   251: ifge            314
        //   254: new             Ljava/io/EOFException;
        //   257: dup            
        //   258: new             Ljava/lang/StringBuilder;
        //   261: dup            
        //   262: invokespecial   java/lang/StringBuilder.<init>:()V
        //   265: ldc_w           "size < "
        //   268: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   271: iload           byteCount$iv
        //   273: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   276: ldc_w           ": "
        //   279: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   282: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   283: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   286: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   289: ldc_w           " (to read code point prefixed 0x"
        //   292: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   295: iload_3         /* b0$iv */
        //   296: invokestatic    ru/elementcraft/commons/__libraries__/okio/-SegmentedByteString.toHexString:(B)Ljava/lang/String;
        //   299: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   302: bipush          41
        //   304: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   307: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   310: invokespecial   java/io/EOFException.<init>:(Ljava/lang/String;)V
        //   313: athrow         
        //   314: iconst_1       
        //   315: istore          i$iv
        //   317: iload           i$iv
        //   319: iload           byteCount$iv
        //   321: if_icmpge       406
        //   324: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   325: iload           i$iv
        //   327: i2l            
        //   328: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.getByte:(J)B
        //   331: istore          b$iv
        //   333: iload           b$iv
        //   335: istore          9
        //   337: sipush          192
        //   340: istore          other$iv$iv
        //   342: iconst_0       
        //   343: istore          $i$f$and
        //   345: iload           $this$and$iv$iv
        //   347: iload           other$iv$iv
        //   349: iand           
        //   350: sipush          128
        //   353: if_icmpne       387
        //   356: iload           codePoint$iv
        //   358: bipush          6
        //   360: ishl           
        //   361: istore          codePoint$iv
        //   363: iload           codePoint$iv
        //   365: iload           b$iv
        //   367: istore          9
        //   369: bipush          63
        //   371: istore          other$iv$iv
        //   373: iconst_0       
        //   374: istore          $i$f$and
        //   376: iload           $this$and$iv$iv
        //   378: iload           other$iv$iv
        //   380: iand           
        //   381: ior            
        //   382: istore          codePoint$iv
        //   384: goto            400
        //   387: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   388: iload           i$iv
        //   390: i2l            
        //   391: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   394: ldc_w           65533
        //   397: goto            478
        //   400: iinc            i$iv, 1
        //   403: goto            317
        //   406: aload_1         /* $this$commonReadUtf8CodePoint$iv */
        //   407: iload           byteCount$iv
        //   409: i2l            
        //   410: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.skip:(J)V
        //   413: nop            
        //   414: iload           codePoint$iv
        //   416: ldc_w           1114111
        //   419: if_icmple       428
        //   422: ldc_w           65533
        //   425: goto            477
        //   428: ldc_w           55296
        //   431: iload           codePoint$iv
        //   433: if_icmpgt       452
        //   436: iload           codePoint$iv
        //   438: ldc_w           57344
        //   441: if_icmpge       448
        //   444: iconst_1       
        //   445: goto            453
        //   448: iconst_0       
        //   449: goto            453
        //   452: iconst_0       
        //   453: ifeq            462
        //   456: ldc_w           65533
        //   459: goto            477
        //   462: iload           codePoint$iv
        //   464: iload           min$iv
        //   466: if_icmpge       475
        //   469: ldc_w           65533
        //   472: goto            477
        //   475: iload           codePoint$iv
        //   477: nop            
        //   478: ireturn        
        //    Exceptions:
        //  throws java.io.EOFException
        //    StackMapTable: 00 13 FD 00 15 07 00 02 01 FF 00 3C 00 0A 07 00 02 07 00 02 01 01 01 01 01 01 01 01 00 00 31 31 31 0A FB 00 46 02 FD 00 45 01 01 0C F9 00 05 15 13 03 40 01 08 0C 41 01 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public byte[] readByteArray() {
        final Buffer $this$commonReadByteArray$iv = this;
        final int $i$f$commonReadByteArray = 0;
        return $this$commonReadByteArray$iv.readByteArray($this$commonReadByteArray$iv.size());
    }
    
    @NotNull
    @Override
    public byte[] readByteArray(final long byteCount) throws EOFException {
        final Buffer $this$commonReadByteArray$iv = this;
        final int $i$f$commonReadByteArray = 0;
        if (byteCount < 0L || byteCount > 2147483647L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if ($this$commonReadByteArray$iv.size() < byteCount) {
            throw new EOFException();
        }
        final byte[] result$iv = new byte[(int)byteCount];
        $this$commonReadByteArray$iv.readFully(result$iv);
        return result$iv;
    }
    
    @Override
    public int read(@NotNull final byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonRead$iv = this;
        final int $i$f$commonRead = 0;
        return $this$commonRead$iv.read(sink, 0, sink.length);
    }
    
    @Override
    public void readFully(@NotNull final byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonReadFully$iv = this;
        final int $i$f$commonReadFully = 0;
        int read$iv;
        for (int offset$iv = 0; offset$iv < sink.length; offset$iv += read$iv) {
            read$iv = $this$commonReadFully$iv.read(sink, offset$iv, sink.length - offset$iv);
            if (read$iv == -1) {
                throw new EOFException();
            }
        }
    }
    
    @Override
    public int read(@NotNull final byte[] sink, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonRead$iv = this;
        final int $i$f$commonRead = 0;
        -SegmentedByteString.checkOffsetAndCount(sink.length, offset, byteCount);
        final Segment head = $this$commonRead$iv.head;
        int n;
        if (head == null) {
            n = -1;
        }
        else {
            final Segment s$iv = head;
            final int toCopy$iv = Math.min(byteCount, s$iv.limit - s$iv.pos);
            ArraysKt___ArraysJvmKt.copyInto(s$iv.data, sink, offset, s$iv.pos, s$iv.pos + toCopy$iv);
            s$iv.pos += toCopy$iv;
            $this$commonRead$iv.setSize$okio($this$commonRead$iv.size() - toCopy$iv);
            if (s$iv.pos == s$iv.limit) {
                $this$commonRead$iv.head = s$iv.pop();
                SegmentPool.recycle(s$iv);
            }
            n = toCopy$iv;
        }
        return n;
    }
    
    @Override
    public int read(@NotNull final ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Segment head = this.head;
        if (head == null) {
            return -1;
        }
        final Segment s = head;
        final int toCopy = Math.min(sink.remaining(), s.limit - s.pos);
        sink.put(s.data, s.pos, toCopy);
        s.pos += toCopy;
        this.size -= toCopy;
        if (s.pos == s.limit) {
            this.head = s.pop();
            SegmentPool.recycle(s);
        }
        return toCopy;
    }
    
    public final void clear() {
        final Buffer $this$commonClear$iv = this;
        final int $i$f$commonClear = 0;
        $this$commonClear$iv.skip($this$commonClear$iv.size());
    }
    
    @Override
    public void skip(final long byteCount) throws EOFException {
        final Buffer $this$commonSkip$iv = this;
        final int $i$f$commonSkip = 0;
        long byteCount$iv = byteCount;
        while (byteCount$iv > 0L) {
            final Segment head = $this$commonSkip$iv.head;
            if (head == null) {
                throw new EOFException();
            }
            final Segment head$iv = head;
            final int b$iv$iv = head$iv.limit - head$iv.pos;
            final int $i$f$minOf = 0;
            final int toSkip$iv = (int)Math.min(byteCount$iv, b$iv$iv);
            $this$commonSkip$iv.setSize$okio($this$commonSkip$iv.size() - toSkip$iv);
            byteCount$iv -= toSkip$iv;
            head$iv.pos += toSkip$iv;
            if (head$iv.pos != head$iv.limit) {
                continue;
            }
            $this$commonSkip$iv.head = head$iv.pop();
            SegmentPool.recycle(head$iv);
        }
    }
    
    @NotNull
    @Override
    public Buffer write(@NotNull final ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        final Buffer $this$commonWrite_u24default$iv = this;
        final int offset$iv = 0;
        final int byteCount$iv = byteString.size();
        final int $i$f$commonWrite = 0;
        byteString.write$okio($this$commonWrite_u24default$iv, offset$iv, byteCount$iv);
        return $this$commonWrite_u24default$iv;
    }
    
    @NotNull
    @Override
    public Buffer write(@NotNull final ByteString byteString, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        final Buffer $this$commonWrite$iv = this;
        final int $i$f$commonWrite = 0;
        byteString.write$okio($this$commonWrite$iv, offset, byteCount);
        return $this$commonWrite$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeUtf8(@NotNull final String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return this.writeUtf8(string, 0, string.length());
    }
    
    @NotNull
    @Override
    public Buffer writeUtf8(@NotNull final String string, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter(string, "string");
        final Buffer $this$commonWriteUtf8$iv = this;
        final int $i$f$commonWriteUtf8 = 0;
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        int i$iv = beginIndex;
        while (i$iv < endIndex) {
            int c$iv = string.charAt(i$iv);
            if (c$iv < 128) {
                final Segment tail$iv = $this$commonWriteUtf8$iv.writableSegment$okio(1);
                final byte[] data$iv = tail$iv.data;
                final int segmentOffset$iv = tail$iv.limit - i$iv;
                final int runLimit$iv = Math.min(endIndex, 8192 - segmentOffset$iv);
                data$iv[segmentOffset$iv + i$iv++] = (byte)c$iv;
                while (i$iv < runLimit$iv) {
                    c$iv = string.charAt(i$iv);
                    if (c$iv >= 128) {
                        break;
                    }
                    data$iv[segmentOffset$iv + i$iv++] = (byte)c$iv;
                }
                final int runSize$iv = i$iv + segmentOffset$iv - tail$iv.limit;
                tail$iv.limit += runSize$iv;
                $this$commonWriteUtf8$iv.setSize$okio($this$commonWriteUtf8$iv.size() + runSize$iv);
            }
            else if (c$iv < 2048) {
                final Segment tail$iv = $this$commonWriteUtf8$iv.writableSegment$okio(2);
                tail$iv.data[tail$iv.limit] = (byte)(c$iv >> 6 | 0xC0);
                tail$iv.data[tail$iv.limit + 1] = (byte)((c$iv & 0x3F) | 0x80);
                tail$iv.limit += 2;
                $this$commonWriteUtf8$iv.setSize$okio($this$commonWriteUtf8$iv.size() + 2L);
                ++i$iv;
            }
            else if (c$iv < 55296 || c$iv > 57343) {
                final Segment tail$iv = $this$commonWriteUtf8$iv.writableSegment$okio(3);
                tail$iv.data[tail$iv.limit] = (byte)(c$iv >> 12 | 0xE0);
                tail$iv.data[tail$iv.limit + 1] = (byte)((c$iv >> 6 & 0x3F) | 0x80);
                tail$iv.data[tail$iv.limit + 2] = (byte)((c$iv & 0x3F) | 0x80);
                tail$iv.limit += 3;
                $this$commonWriteUtf8$iv.setSize$okio($this$commonWriteUtf8$iv.size() + 3L);
                ++i$iv;
            }
            else {
                final int low$iv = (i$iv + 1 < endIndex) ? string.charAt(i$iv + 1) : '\0';
                if (c$iv > 56319 || 56320 > low$iv || low$iv >= 57344) {
                    $this$commonWriteUtf8$iv.writeByte(63);
                    ++i$iv;
                }
                else {
                    final int codePoint$iv = 65536 + ((c$iv & 0x3FF) << 10 | (low$iv & 0x3FF));
                    final Segment tail$iv2 = $this$commonWriteUtf8$iv.writableSegment$okio(4);
                    tail$iv2.data[tail$iv2.limit] = (byte)(codePoint$iv >> 18 | 0xF0);
                    tail$iv2.data[tail$iv2.limit + 1] = (byte)((codePoint$iv >> 12 & 0x3F) | 0x80);
                    tail$iv2.data[tail$iv2.limit + 2] = (byte)((codePoint$iv >> 6 & 0x3F) | 0x80);
                    tail$iv2.data[tail$iv2.limit + 3] = (byte)((codePoint$iv & 0x3F) | 0x80);
                    tail$iv2.limit += 4;
                    $this$commonWriteUtf8$iv.setSize$okio($this$commonWriteUtf8$iv.size() + 4L);
                    i$iv += 2;
                }
            }
        }
        return $this$commonWriteUtf8$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeUtf8CodePoint(final int codePoint) {
        final Buffer $this$commonWriteUtf8CodePoint$iv = this;
        final int $i$f$commonWriteUtf8CodePoint = 0;
        if (codePoint < 128) {
            $this$commonWriteUtf8CodePoint$iv.writeByte(codePoint);
        }
        else if (codePoint < 2048) {
            final Segment tail$iv = $this$commonWriteUtf8CodePoint$iv.writableSegment$okio(2);
            tail$iv.data[tail$iv.limit] = (byte)(codePoint >> 6 | 0xC0);
            tail$iv.data[tail$iv.limit + 1] = (byte)((codePoint & 0x3F) | 0x80);
            tail$iv.limit += 2;
            $this$commonWriteUtf8CodePoint$iv.setSize$okio($this$commonWriteUtf8CodePoint$iv.size() + 2L);
        }
        else if (55296 <= codePoint && codePoint < 57344) {
            $this$commonWriteUtf8CodePoint$iv.writeByte(63);
        }
        else if (codePoint < 65536) {
            final Segment tail$iv = $this$commonWriteUtf8CodePoint$iv.writableSegment$okio(3);
            tail$iv.data[tail$iv.limit] = (byte)(codePoint >> 12 | 0xE0);
            tail$iv.data[tail$iv.limit + 1] = (byte)((codePoint >> 6 & 0x3F) | 0x80);
            tail$iv.data[tail$iv.limit + 2] = (byte)((codePoint & 0x3F) | 0x80);
            tail$iv.limit += 3;
            $this$commonWriteUtf8CodePoint$iv.setSize$okio($this$commonWriteUtf8CodePoint$iv.size() + 3L);
        }
        else {
            if (codePoint > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + -SegmentedByteString.toHexString(codePoint));
            }
            final Segment tail$iv = $this$commonWriteUtf8CodePoint$iv.writableSegment$okio(4);
            tail$iv.data[tail$iv.limit] = (byte)(codePoint >> 18 | 0xF0);
            tail$iv.data[tail$iv.limit + 1] = (byte)((codePoint >> 12 & 0x3F) | 0x80);
            tail$iv.data[tail$iv.limit + 2] = (byte)((codePoint >> 6 & 0x3F) | 0x80);
            tail$iv.data[tail$iv.limit + 3] = (byte)((codePoint & 0x3F) | 0x80);
            tail$iv.limit += 4;
            $this$commonWriteUtf8CodePoint$iv.setSize$okio($this$commonWriteUtf8CodePoint$iv.size() + 4L);
        }
        return $this$commonWriteUtf8CodePoint$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeString(@NotNull final String string, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return this.writeString(string, 0, string.length(), charset);
    }
    
    @NotNull
    @Override
    public Buffer writeString(@NotNull final String string, final int beginIndex, final int endIndex, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (beginIndex < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            final int n2 = 0;
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            final int n3 = 0;
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return this.writeUtf8(string, beginIndex, endIndex);
        }
        final String substring = string.substring(beginIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        final byte[] bytes = substring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        final byte[] data = bytes;
        return this.write(data, 0, data.length);
    }
    
    @NotNull
    @Override
    public Buffer write(@NotNull final byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        final Buffer $this$commonWrite$iv = this;
        final int $i$f$commonWrite = 0;
        return $this$commonWrite$iv.write(source, 0, source.length);
    }
    
    @NotNull
    @Override
    public Buffer write(@NotNull final byte[] source, final int offset, final int byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        final Buffer $this$commonWrite$iv = this;
        final int $i$f$commonWrite = 0;
        int offset$iv = offset;
        -SegmentedByteString.checkOffsetAndCount(source.length, offset$iv, byteCount);
        Segment tail$iv;
        int toCopy$iv;
        for (int limit$iv = offset$iv + byteCount; offset$iv < limit$iv; offset$iv += toCopy$iv, tail$iv.limit += toCopy$iv) {
            tail$iv = $this$commonWrite$iv.writableSegment$okio(1);
            toCopy$iv = Math.min(limit$iv - offset$iv, 8192 - tail$iv.limit);
            ArraysKt___ArraysJvmKt.copyInto(source, tail$iv.data, tail$iv.limit, offset$iv, offset$iv + toCopy$iv);
        }
        $this$commonWrite$iv.setSize$okio($this$commonWrite$iv.size() + byteCount);
        return $this$commonWrite$iv;
    }
    
    @Override
    public int write(@NotNull final ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int remaining;
        int byteCount;
        Segment tail;
        int toCopy;
        for (byteCount = (remaining = source.remaining()); remaining > 0; remaining -= toCopy, tail.limit += toCopy) {
            tail = this.writableSegment$okio(1);
            toCopy = Math.min(remaining, 8192 - tail.limit);
            source.get(tail.data, tail.limit, toCopy);
        }
        this.size += byteCount;
        return byteCount;
    }
    
    @Override
    public long writeAll(@NotNull final Source source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        final Buffer $this$commonWriteAll$iv = this;
        final int $i$f$commonWriteAll = 0;
        long totalBytesRead$iv = 0L;
        while (true) {
            final long readCount$iv = source.read($this$commonWriteAll$iv, 8192L);
            if (readCount$iv == -1L) {
                break;
            }
            totalBytesRead$iv += readCount$iv;
        }
        return totalBytesRead$iv;
    }
    
    @NotNull
    @Override
    public Buffer write(@NotNull final Source source, final long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        final Buffer $this$commonWrite$iv = this;
        final int $i$f$commonWrite = 0;
        long read$iv;
        for (long byteCount$iv = byteCount; byteCount$iv > 0L; byteCount$iv -= read$iv) {
            read$iv = source.read($this$commonWrite$iv, byteCount$iv);
            if (read$iv == -1L) {
                throw new EOFException();
            }
        }
        return $this$commonWrite$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeByte(final int b) {
        final Buffer $this$commonWriteByte$iv = this;
        final int $i$f$commonWriteByte = 0;
        final Segment tail$iv = $this$commonWriteByte$iv.writableSegment$okio(1);
        tail$iv.data[tail$iv.limit++] = (byte)b;
        $this$commonWriteByte$iv.setSize$okio($this$commonWriteByte$iv.size() + 1L);
        return $this$commonWriteByte$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeShort(final int s) {
        final Buffer $this$commonWriteShort$iv = this;
        final int $i$f$commonWriteShort = 0;
        final Segment tail$iv = $this$commonWriteShort$iv.writableSegment$okio(2);
        final byte[] data$iv = tail$iv.data;
        int limit$iv = tail$iv.limit;
        data$iv[limit$iv++] = (byte)(s >>> 8 & 0xFF);
        data$iv[limit$iv++] = (byte)(s & 0xFF);
        tail$iv.limit = limit$iv;
        $this$commonWriteShort$iv.setSize$okio($this$commonWriteShort$iv.size() + 2L);
        return $this$commonWriteShort$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeShortLe(final int s) {
        return this.writeShort((int)-SegmentedByteString.reverseBytes((short)s));
    }
    
    @NotNull
    @Override
    public Buffer writeInt(final int i) {
        final Buffer $this$commonWriteInt$iv = this;
        final int $i$f$commonWriteInt = 0;
        final Segment tail$iv = $this$commonWriteInt$iv.writableSegment$okio(4);
        final byte[] data$iv = tail$iv.data;
        int limit$iv = tail$iv.limit;
        data$iv[limit$iv++] = (byte)(i >>> 24 & 0xFF);
        data$iv[limit$iv++] = (byte)(i >>> 16 & 0xFF);
        data$iv[limit$iv++] = (byte)(i >>> 8 & 0xFF);
        data$iv[limit$iv++] = (byte)(i & 0xFF);
        tail$iv.limit = limit$iv;
        $this$commonWriteInt$iv.setSize$okio($this$commonWriteInt$iv.size() + 4L);
        return $this$commonWriteInt$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeIntLe(final int i) {
        return this.writeInt(-SegmentedByteString.reverseBytes(i));
    }
    
    @NotNull
    @Override
    public Buffer writeLong(final long v) {
        final Buffer $this$commonWriteLong$iv = this;
        final int $i$f$commonWriteLong = 0;
        final Segment tail$iv = $this$commonWriteLong$iv.writableSegment$okio(8);
        final byte[] data$iv = tail$iv.data;
        int limit$iv = tail$iv.limit;
        data$iv[limit$iv++] = (byte)(v >>> 56 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 48 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 40 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 32 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 24 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 16 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v >>> 8 & 0xFFL);
        data$iv[limit$iv++] = (byte)(v & 0xFFL);
        tail$iv.limit = limit$iv;
        $this$commonWriteLong$iv.setSize$okio($this$commonWriteLong$iv.size() + 8L);
        return $this$commonWriteLong$iv;
    }
    
    @NotNull
    @Override
    public Buffer writeLongLe(final long v) {
        return this.writeLong(-SegmentedByteString.reverseBytes(v));
    }
    
    @NotNull
    @Override
    public Buffer writeDecimalLong(final long v) {
        final Buffer $this$commonWriteDecimalLong$iv = this;
        final int $i$f$commonWriteDecimalLong = 0;
        long v$iv = v;
        Buffer buffer;
        if (v$iv == 0L) {
            buffer = $this$commonWriteDecimalLong$iv.writeByte(48);
        }
        else {
            boolean negative$iv = false;
            if (v$iv < 0L) {
                v$iv = -v$iv;
                if (v$iv < 0L) {
                    buffer = $this$commonWriteDecimalLong$iv.writeUtf8("-9223372036854775808");
                    return buffer;
                }
                negative$iv = true;
            }
            int width$iv = (v$iv < 100000000L) ? ((v$iv < 10000L) ? ((v$iv < 100L) ? ((v$iv < 10L) ? 1 : 2) : ((v$iv < 1000L) ? 3 : 4)) : ((v$iv < 1000000L) ? ((v$iv < 100000L) ? 5 : 6) : ((v$iv < 10000000L) ? 7 : 8))) : ((v$iv < 1000000000000L) ? ((v$iv < 10000000000L) ? ((v$iv < 1000000000L) ? 9 : 10) : ((v$iv < 100000000000L) ? 11 : 12)) : ((v$iv < 1000000000000000L) ? ((v$iv < 10000000000000L) ? 13 : ((v$iv < 100000000000000L) ? 14 : 15)) : ((v$iv < 100000000000000000L) ? ((v$iv < 10000000000000000L) ? 16 : 17) : ((v$iv < 1000000000000000000L) ? 18 : 19))));
            if (negative$iv) {
                ++width$iv;
            }
            final Segment tail$iv = $this$commonWriteDecimalLong$iv.writableSegment$okio(width$iv);
            final byte[] data$iv = tail$iv.data;
            int pos$iv = tail$iv.limit + width$iv;
            while (v$iv != 0L) {
                final int digit$iv = (int)(v$iv % 10);
                data$iv[--pos$iv] = -Buffer.getHEX_DIGIT_BYTES()[digit$iv];
                v$iv /= 10;
            }
            if (negative$iv) {
                data$iv[--pos$iv] = 45;
            }
            tail$iv.limit += width$iv;
            $this$commonWriteDecimalLong$iv.setSize$okio($this$commonWriteDecimalLong$iv.size() + width$iv);
            buffer = $this$commonWriteDecimalLong$iv;
        }
        return buffer;
    }
    
    @NotNull
    @Override
    public Buffer writeHexadecimalUnsignedLong(final long v) {
        final Buffer $this$commonWriteHexadecimalUnsignedLong$iv = this;
        final int $i$f$commonWriteHexadecimalUnsignedLong = 0;
        long v$iv = v;
        Buffer writeByte;
        if (v$iv == 0L) {
            writeByte = $this$commonWriteHexadecimalUnsignedLong$iv.writeByte(48);
        }
        else {
            long x$iv = v$iv;
            x$iv |= x$iv >>> 1;
            x$iv |= x$iv >>> 2;
            x$iv |= x$iv >>> 4;
            x$iv |= x$iv >>> 8;
            x$iv |= x$iv >>> 16;
            x$iv |= x$iv >>> 32;
            x$iv -= (x$iv >>> 1 & 0x5555555555555555L);
            x$iv = (x$iv >>> 2 & 0x3333333333333333L) + (x$iv & 0x3333333333333333L);
            x$iv = ((x$iv >>> 4) + x$iv & 0xF0F0F0F0F0F0F0FL);
            x$iv += x$iv >>> 8;
            x$iv += x$iv >>> 16;
            x$iv = (x$iv & 0x3FL) + (x$iv >>> 32 & 0x3FL);
            final int width$iv = (int)((x$iv + 3) / 4);
            final Segment tail$iv = $this$commonWriteHexadecimalUnsignedLong$iv.writableSegment$okio(width$iv);
            final byte[] data$iv = tail$iv.data;
            for (int pos$iv = tail$iv.limit + width$iv - 1, start$iv = tail$iv.limit; pos$iv >= start$iv; --pos$iv) {
                data$iv[pos$iv] = -Buffer.getHEX_DIGIT_BYTES()[(int)(v$iv & 0xFL)];
                v$iv >>>= 4;
            }
            tail$iv.limit += width$iv;
            $this$commonWriteHexadecimalUnsignedLong$iv.setSize$okio($this$commonWriteHexadecimalUnsignedLong$iv.size() + width$iv);
            writeByte = $this$commonWriteHexadecimalUnsignedLong$iv;
        }
        return writeByte;
    }
    
    @NotNull
    public final Segment writableSegment$okio(final int minimumCapacity) {
        final Buffer $this$commonWritableSegment$iv = this;
        final int $i$f$commonWritableSegment = 0;
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            final int n = 0;
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment;
        if ($this$commonWritableSegment$iv.head == null) {
            final Segment result$iv = SegmentPool.take();
            $this$commonWritableSegment$iv.head = result$iv;
            result$iv.prev = result$iv;
            result$iv.next = result$iv;
            segment = result$iv;
        }
        else {
            final Segment head = $this$commonWritableSegment$iv.head;
            Intrinsics.checkNotNull(head);
            final Segment prev;
            Segment tail$iv = prev = head.prev;
            Intrinsics.checkNotNull(prev);
            if (prev.limit + minimumCapacity > 8192 || !tail$iv.owner) {
                tail$iv = tail$iv.push(SegmentPool.take());
            }
            segment = tail$iv;
        }
        return segment;
    }
    
    @Override
    public void write(@NotNull final Buffer source, final long byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        final Buffer $this$commonWrite$iv = this;
        final int $i$f$commonWrite = 0;
        long byteCount$iv = byteCount;
        if (source == $this$commonWrite$iv) {
            final int n = 0;
            throw new IllegalArgumentException("source == this".toString());
        }
        -SegmentedByteString.checkOffsetAndCount(source.size(), 0L, byteCount$iv);
        while (byteCount$iv > 0L) {
            final long n2 = byteCount$iv;
            final Segment head = source.head;
            Intrinsics.checkNotNull(head);
            final int limit = head.limit;
            final Segment head2 = source.head;
            Intrinsics.checkNotNull(head2);
            if (n2 < limit - head2.pos) {
                Segment prev;
                if ($this$commonWrite$iv.head != null) {
                    final Segment head3 = $this$commonWrite$iv.head;
                    Intrinsics.checkNotNull(head3);
                    prev = head3.prev;
                }
                else {
                    prev = null;
                }
                final Segment tail$iv = prev;
                if (tail$iv != null && tail$iv.owner && byteCount$iv + tail$iv.limit - (tail$iv.shared ? 0 : tail$iv.pos) <= 8192L) {
                    final Segment head4 = source.head;
                    Intrinsics.checkNotNull(head4);
                    head4.writeTo(tail$iv, (int)byteCount$iv);
                    source.setSize$okio(source.size() - byteCount$iv);
                    $this$commonWrite$iv.setSize$okio($this$commonWrite$iv.size() + byteCount$iv);
                    return;
                }
                final Segment head5 = source.head;
                Intrinsics.checkNotNull(head5);
                source.head = head5.split((int)byteCount$iv);
            }
            final Segment head6;
            final Segment segmentToMove$iv = head6 = source.head;
            Intrinsics.checkNotNull(head6);
            final long movedByteCount$iv = head6.limit - segmentToMove$iv.pos;
            source.head = segmentToMove$iv.pop();
            if ($this$commonWrite$iv.head == null) {
                $this$commonWrite$iv.head = segmentToMove$iv;
                segmentToMove$iv.prev = segmentToMove$iv;
                segmentToMove$iv.next = segmentToMove$iv.prev;
            }
            else {
                final Segment head7 = $this$commonWrite$iv.head;
                Intrinsics.checkNotNull(head7);
                final Segment prev2;
                Segment tail$iv2 = prev2 = head7.prev;
                Intrinsics.checkNotNull(prev2);
                tail$iv2 = prev2.push(segmentToMove$iv);
                tail$iv2.compact();
            }
            source.setSize$okio(source.size() - movedByteCount$iv);
            $this$commonWrite$iv.setSize$okio($this$commonWrite$iv.size() + movedByteCount$iv);
            byteCount$iv -= movedByteCount$iv;
        }
    }
    
    @Override
    public long read(@NotNull final Buffer sink, final long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        final Buffer $this$commonRead$iv = this;
        final int $i$f$commonRead = 0;
        long byteCount$iv = 0L;
        byteCount$iv = byteCount;
        if (byteCount$iv < 0L) {
            final int n = 0;
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount$iv).toString());
        }
        long n2;
        if ($this$commonRead$iv.size() == 0L) {
            n2 = -1L;
        }
        else {
            if (byteCount$iv > $this$commonRead$iv.size()) {
                byteCount$iv = $this$commonRead$iv.size();
            }
            sink.write($this$commonRead$iv, byteCount$iv);
            n2 = byteCount$iv;
        }
        return n2;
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
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore          $this$commonIndexOf$iv
        //     3: iconst_0       
        //     4: istore          $i$f$commonIndexOf
        //     6: lconst_0       
        //     7: lstore          fromIndex$iv
        //     9: lload_2         /* fromIndex */
        //    10: lstore          fromIndex$iv
        //    12: lconst_0       
        //    13: lstore          toIndex$iv
        //    15: lload           toIndex
        //    17: lstore          toIndex$iv
        //    19: lconst_0       
        //    20: lload           fromIndex$iv
        //    22: lcmp           
        //    23: ifgt            42
        //    26: lload           fromIndex$iv
        //    28: lload           toIndex$iv
        //    30: lcmp           
        //    31: ifgt            38
        //    34: iconst_1       
        //    35: goto            43
        //    38: iconst_0       
        //    39: goto            43
        //    42: iconst_0       
        //    43: ifne            110
        //    46: iconst_0       
        //    47: istore          $i$a$-require--Buffer$commonIndexOf$1$iv
        //    49: new             Ljava/lang/StringBuilder;
        //    52: dup            
        //    53: invokespecial   java/lang/StringBuilder.<init>:()V
        //    56: ldc_w           "size="
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    62: aload           $this$commonIndexOf$iv
        //    64: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //    67: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    70: ldc_w           " fromIndex="
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: lload           fromIndex$iv
        //    78: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    81: ldc_w           " toIndex="
        //    84: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    87: lload           toIndex$iv
        //    89: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    92: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    95: astore          null
        //    97: new             Ljava/lang/IllegalArgumentException;
        //   100: dup            
        //   101: aload           8
        //   103: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   106: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   109: athrow         
        //   110: lload           toIndex$iv
        //   112: aload           $this$commonIndexOf$iv
        //   114: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   117: lcmp           
        //   118: ifle            128
        //   121: aload           $this$commonIndexOf$iv
        //   123: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   126: lstore          toIndex$iv
        //   128: lload           fromIndex$iv
        //   130: lload           toIndex$iv
        //   132: lcmp           
        //   133: ifne            142
        //   136: ldc2_w          -1
        //   139: goto            610
        //   142: aload           $this$commonIndexOf$iv
        //   144: astore          9
        //   146: lload           fromIndex$iv
        //   148: lstore          fromIndex$iv$iv
        //   150: iconst_0       
        //   151: istore          $i$f$seek
        //   153: aload           $this$seek$iv$iv
        //   155: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   158: dup            
        //   159: ifnonnull       180
        //   162: pop            
        //   163: aconst_null    
        //   164: ldc2_w          -1
        //   167: lstore          13
        //   169: astore          s$iv
        //   171: iconst_0       
        //   172: istore          $i$a$-seek--Buffer$commonIndexOf$2$iv
        //   174: ldc2_w          -1
        //   177: goto            610
        //   180: astore          s$iv$iv
        //   182: aload           $this$seek$iv$iv
        //   184: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   187: lload           fromIndex$iv$iv
        //   189: lsub           
        //   190: lload           fromIndex$iv$iv
        //   192: lcmp           
        //   193: ifge            404
        //   196: aload           $this$seek$iv$iv
        //   198: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   201: lstore          offset$iv$iv
        //   203: lload           offset$iv$iv
        //   205: lload           fromIndex$iv$iv
        //   207: lcmp           
        //   208: ifle            242
        //   211: aload           s$iv$iv
        //   213: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   216: dup            
        //   217: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   220: astore          s$iv$iv
        //   222: lload           offset$iv$iv
        //   224: aload           s$iv$iv
        //   226: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   229: aload           s$iv$iv
        //   231: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   234: isub           
        //   235: i2l            
        //   236: lsub           
        //   237: lstore          offset$iv$iv
        //   239: goto            203
        //   242: aload           s$iv$iv
        //   244: lload           offset$iv$iv
        //   246: lstore          13
        //   248: astore          s$iv
        //   250: iconst_0       
        //   251: istore          $i$a$-seek--Buffer$commonIndexOf$2$iv
        //   253: aload           s$iv
        //   255: dup            
        //   256: ifnonnull       266
        //   259: pop            
        //   260: ldc2_w          -1
        //   263: goto            610
        //   266: astore          s$iv
        //   268: lload           offset$iv
        //   270: lstore          offset$iv
        //   272: lload           offset$iv
        //   274: lload           toIndex$iv
        //   276: lcmp           
        //   277: ifge            398
        //   280: aload           s$iv
        //   282: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   285: astore          data$iv
        //   287: aload           s$iv
        //   289: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   292: i2l            
        //   293: aload           s$iv
        //   295: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   298: i2l            
        //   299: lload           toIndex$iv
        //   301: ladd           
        //   302: lload           offset$iv
        //   304: lsub           
        //   305: invokestatic    java/lang/Math.min:(JJ)J
        //   308: l2i            
        //   309: istore          limit$iv
        //   311: aload           s$iv
        //   313: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   316: i2l            
        //   317: lload           fromIndex$iv
        //   319: ladd           
        //   320: lload           offset$iv
        //   322: lsub           
        //   323: l2i            
        //   324: istore          pos$iv
        //   326: iload           pos$iv
        //   328: iload           limit$iv
        //   330: if_icmpge       363
        //   333: aload           data$iv
        //   335: iload           pos$iv
        //   337: baload         
        //   338: iload_1         /* b */
        //   339: if_icmpne       357
        //   342: iload           pos$iv
        //   344: aload           s$iv
        //   346: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   349: isub           
        //   350: i2l            
        //   351: lload           offset$iv
        //   353: ladd           
        //   354: goto            610
        //   357: iinc            pos$iv, 1
        //   360: goto            326
        //   363: lload           offset$iv
        //   365: aload           s$iv
        //   367: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   370: aload           s$iv
        //   372: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   375: isub           
        //   376: i2l            
        //   377: ladd           
        //   378: lstore          offset$iv
        //   380: lload           offset$iv
        //   382: lstore          fromIndex$iv
        //   384: aload           s$iv
        //   386: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   389: dup            
        //   390: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   393: astore          s$iv
        //   395: goto            272
        //   398: ldc2_w          -1
        //   401: goto            610
        //   404: lconst_0       
        //   405: lstore          offset$iv$iv
        //   407: nop            
        //   408: lload           offset$iv$iv
        //   410: aload           s$iv$iv
        //   412: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   415: aload           s$iv$iv
        //   417: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   420: isub           
        //   421: i2l            
        //   422: ladd           
        //   423: lstore          nextOffset$iv$iv
        //   425: lload           nextOffset$iv$iv
        //   427: lload           fromIndex$iv$iv
        //   429: lcmp           
        //   430: ifgt            451
        //   433: aload           s$iv$iv
        //   435: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   438: dup            
        //   439: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   442: astore          s$iv$iv
        //   444: lload           nextOffset$iv$iv
        //   446: lstore          offset$iv$iv
        //   448: goto            407
        //   451: aload           s$iv$iv
        //   453: lload           offset$iv$iv
        //   455: lstore          28
        //   457: astore          s$iv
        //   459: iconst_0       
        //   460: istore          $i$a$-seek--Buffer$commonIndexOf$2$iv
        //   462: aload           s$iv
        //   464: dup            
        //   465: ifnonnull       475
        //   468: pop            
        //   469: ldc2_w          -1
        //   472: goto            610
        //   475: astore          s$iv
        //   477: lload           offset$iv
        //   479: lstore          offset$iv
        //   481: lload           offset$iv
        //   483: lload           toIndex$iv
        //   485: lcmp           
        //   486: ifge            607
        //   489: aload           s$iv
        //   491: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   494: astore          data$iv
        //   496: aload           s$iv
        //   498: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   501: i2l            
        //   502: aload           s$iv
        //   504: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   507: i2l            
        //   508: lload           toIndex$iv
        //   510: ladd           
        //   511: lload           offset$iv
        //   513: lsub           
        //   514: invokestatic    java/lang/Math.min:(JJ)J
        //   517: l2i            
        //   518: istore          limit$iv
        //   520: aload           s$iv
        //   522: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   525: i2l            
        //   526: lload           fromIndex$iv
        //   528: ladd           
        //   529: lload           offset$iv
        //   531: lsub           
        //   532: l2i            
        //   533: istore          pos$iv
        //   535: iload           pos$iv
        //   537: iload           limit$iv
        //   539: if_icmpge       572
        //   542: aload           data$iv
        //   544: iload           pos$iv
        //   546: baload         
        //   547: iload_1         /* b */
        //   548: if_icmpne       566
        //   551: iload           pos$iv
        //   553: aload           s$iv
        //   555: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   558: isub           
        //   559: i2l            
        //   560: lload           offset$iv
        //   562: ladd           
        //   563: goto            610
        //   566: iinc            pos$iv, 1
        //   569: goto            535
        //   572: lload           offset$iv
        //   574: aload           s$iv
        //   576: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   579: aload           s$iv
        //   581: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   584: isub           
        //   585: i2l            
        //   586: ladd           
        //   587: lstore          offset$iv
        //   589: lload           offset$iv
        //   591: lstore          fromIndex$iv
        //   593: aload           s$iv
        //   595: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   598: dup            
        //   599: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   602: astore          s$iv
        //   604: goto            481
        //   607: ldc2_w          -1
        //   610: lreturn        
        //    StackMapTable: 00 19 FF 00 26 00 25 07 00 02 01 04 04 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 03 40 01 FB 00 42 11 0D FF 00 25 00 24 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 01 07 00 E8 FF 00 16 00 23 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 26 FF 00 17 00 22 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 01 07 00 E8 FF 00 05 00 21 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 35 00 21 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 01 01 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 1E 05 FF 00 22 00 21 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 05 00 24 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 02 00 23 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 2B 00 22 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 00 00 00 00 00 00 00 00 00 04 04 00 00 FF 00 17 00 21 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 00 00 00 00 00 04 04 00 01 07 00 E8 FF 00 05 00 20 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 04 00 00 FF 00 35 00 20 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 01 04 04 00 00 1E 05 FF 00 22 00 20 07 00 02 01 04 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 04 00 00 FF 00 02 00 25 07 00 02 01 04 04 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 04 00 01 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public long indexOf(@NotNull final ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.indexOf(bytes, 0L);
    }
    
    @Override
    public long indexOf(@NotNull final ByteString bytes, final long fromIndex) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "bytes"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonIndexOf$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonIndexOf
        //    13: lconst_0       
        //    14: lstore          fromIndex$iv
        //    16: lload_2         /* fromIndex */
        //    17: lstore          fromIndex$iv
        //    19: aload_1         /* bytes */
        //    20: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //    23: ifle            30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: ifne            55
        //    34: iconst_0       
        //    35: istore          $i$a$-require--Buffer$commonIndexOf$3$iv
        //    37: ldc_w           "bytes is empty"
        //    40: astore          null
        //    42: new             Ljava/lang/IllegalArgumentException;
        //    45: dup            
        //    46: aload           6
        //    48: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    51: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    54: athrow         
        //    55: lload           fromIndex$iv
        //    57: lconst_0       
        //    58: lcmp           
        //    59: iflt            66
        //    62: iconst_1       
        //    63: goto            67
        //    66: iconst_0       
        //    67: ifne            109
        //    70: iconst_0       
        //    71: istore          $i$a$-require--Buffer$commonIndexOf$4$iv
        //    73: new             Ljava/lang/StringBuilder;
        //    76: dup            
        //    77: invokespecial   java/lang/StringBuilder.<init>:()V
        //    80: ldc_w           "fromIndex < 0: "
        //    83: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    86: lload           fromIndex$iv
        //    88: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    91: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    94: astore          null
        //    96: new             Ljava/lang/IllegalArgumentException;
        //    99: dup            
        //   100: aload           6
        //   102: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   105: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   108: athrow         
        //   109: aload           $this$commonIndexOf$iv
        //   111: astore          7
        //   113: lload           fromIndex$iv
        //   115: lstore          fromIndex$iv$iv
        //   117: iconst_0       
        //   118: istore          $i$f$seek
        //   120: aload           $this$seek$iv$iv
        //   122: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   125: dup            
        //   126: ifnonnull       147
        //   129: pop            
        //   130: aconst_null    
        //   131: ldc2_w          -1
        //   134: lstore          11
        //   136: astore          s$iv
        //   138: iconst_0       
        //   139: istore          $i$a$-seek--Buffer$commonIndexOf$5$iv
        //   141: ldc2_w          -1
        //   144: goto            699
        //   147: astore          s$iv$iv
        //   149: aload           $this$seek$iv$iv
        //   151: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   154: lload           fromIndex$iv$iv
        //   156: lsub           
        //   157: lload           fromIndex$iv$iv
        //   159: lcmp           
        //   160: ifge            432
        //   163: aload           $this$seek$iv$iv
        //   165: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   168: lstore          offset$iv$iv
        //   170: lload           offset$iv$iv
        //   172: lload           fromIndex$iv$iv
        //   174: lcmp           
        //   175: ifle            209
        //   178: aload           s$iv$iv
        //   180: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   183: dup            
        //   184: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   187: astore          s$iv$iv
        //   189: lload           offset$iv$iv
        //   191: aload           s$iv$iv
        //   193: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   196: aload           s$iv$iv
        //   198: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   201: isub           
        //   202: i2l            
        //   203: lsub           
        //   204: lstore          offset$iv$iv
        //   206: goto            170
        //   209: aload           s$iv$iv
        //   211: lload           offset$iv$iv
        //   213: lstore          11
        //   215: astore          s$iv
        //   217: iconst_0       
        //   218: istore          $i$a$-seek--Buffer$commonIndexOf$5$iv
        //   220: aload           s$iv
        //   222: dup            
        //   223: ifnonnull       233
        //   226: pop            
        //   227: ldc2_w          -1
        //   230: goto            699
        //   233: astore          s$iv
        //   235: lload           offset$iv
        //   237: lstore          offset$iv
        //   239: aload_1         /* bytes */
        //   240: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   243: astore          targetByteArray$iv
        //   245: aload           targetByteArray$iv
        //   247: iconst_0       
        //   248: baload         
        //   249: istore          b0$iv
        //   251: aload_1         /* bytes */
        //   252: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   255: istore          bytesSize$iv
        //   257: aload           $this$commonIndexOf$iv
        //   259: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   262: iload           bytesSize$iv
        //   264: i2l            
        //   265: lsub           
        //   266: lconst_1       
        //   267: ladd           
        //   268: lstore          resultLimit$iv
        //   270: lload           offset$iv
        //   272: lload           resultLimit$iv
        //   274: lcmp           
        //   275: ifge            426
        //   278: aload           s$iv
        //   280: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   283: astore          data$iv
        //   285: aload           s$iv
        //   287: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   290: istore          24
        //   292: aload           s$iv
        //   294: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   297: i2l            
        //   298: lload           resultLimit$iv
        //   300: ladd           
        //   301: lload           offset$iv
        //   303: lsub           
        //   304: lstore          b$iv$iv
        //   306: iconst_0       
        //   307: istore          $i$f$minOf
        //   309: iload           a$iv$iv
        //   311: i2l            
        //   312: lload           b$iv$iv
        //   314: invokestatic    java/lang/Math.min:(JJ)J
        //   317: nop            
        //   318: l2i            
        //   319: istore          segmentLimit$iv
        //   321: aload           s$iv
        //   323: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   326: i2l            
        //   327: lload           fromIndex$iv
        //   329: ladd           
        //   330: lload           offset$iv
        //   332: lsub           
        //   333: l2i            
        //   334: istore          pos$iv
        //   336: iload           pos$iv
        //   338: iload           segmentLimit$iv
        //   340: if_icmpge       391
        //   343: aload           data$iv
        //   345: iload           pos$iv
        //   347: baload         
        //   348: iload           b0$iv
        //   350: if_icmpne       385
        //   353: aload           s$iv
        //   355: iload           pos$iv
        //   357: iconst_1       
        //   358: iadd           
        //   359: aload           targetByteArray$iv
        //   361: iconst_1       
        //   362: iload           bytesSize$iv
        //   364: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.rangeEquals:(Lru/elementcraft/commons/__libraries__/okio/Segment;I[BII)Z
        //   367: ifeq            385
        //   370: iload           pos$iv
        //   372: aload           s$iv
        //   374: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   377: isub           
        //   378: i2l            
        //   379: lload           offset$iv
        //   381: ladd           
        //   382: goto            699
        //   385: iinc            pos$iv, 1
        //   388: goto            336
        //   391: lload           offset$iv
        //   393: aload           s$iv
        //   395: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   398: aload           s$iv
        //   400: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   403: isub           
        //   404: i2l            
        //   405: ladd           
        //   406: lstore          offset$iv
        //   408: lload           offset$iv
        //   410: lstore          fromIndex$iv
        //   412: aload           s$iv
        //   414: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   417: dup            
        //   418: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   421: astore          s$iv
        //   423: goto            270
        //   426: ldc2_w          -1
        //   429: goto            699
        //   432: lconst_0       
        //   433: lstore          offset$iv$iv
        //   435: nop            
        //   436: lload           offset$iv$iv
        //   438: aload           s$iv$iv
        //   440: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   443: aload           s$iv$iv
        //   445: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   448: isub           
        //   449: i2l            
        //   450: ladd           
        //   451: lstore          nextOffset$iv$iv
        //   453: lload           nextOffset$iv$iv
        //   455: lload           fromIndex$iv$iv
        //   457: lcmp           
        //   458: ifgt            479
        //   461: aload           s$iv$iv
        //   463: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   466: dup            
        //   467: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   470: astore          s$iv$iv
        //   472: lload           nextOffset$iv$iv
        //   474: lstore          offset$iv$iv
        //   476: goto            435
        //   479: aload           s$iv$iv
        //   481: lload           offset$iv$iv
        //   483: lstore          34
        //   485: astore          s$iv
        //   487: iconst_0       
        //   488: istore          $i$a$-seek--Buffer$commonIndexOf$5$iv
        //   490: aload           s$iv
        //   492: dup            
        //   493: ifnonnull       503
        //   496: pop            
        //   497: ldc2_w          -1
        //   500: goto            699
        //   503: astore          s$iv
        //   505: lload           offset$iv
        //   507: lstore          offset$iv
        //   509: aload_1         /* bytes */
        //   510: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   513: astore          targetByteArray$iv
        //   515: aload           targetByteArray$iv
        //   517: iconst_0       
        //   518: baload         
        //   519: istore          b0$iv
        //   521: aload_1         /* bytes */
        //   522: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   525: istore          bytesSize$iv
        //   527: aload           $this$commonIndexOf$iv
        //   529: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   532: iload           bytesSize$iv
        //   534: i2l            
        //   535: lsub           
        //   536: lconst_1       
        //   537: ladd           
        //   538: lstore          resultLimit$iv
        //   540: lload           offset$iv
        //   542: lload           resultLimit$iv
        //   544: lcmp           
        //   545: ifge            696
        //   548: aload           s$iv
        //   550: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   553: astore          data$iv
        //   555: aload           s$iv
        //   557: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   560: istore          46
        //   562: aload           s$iv
        //   564: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   567: i2l            
        //   568: lload           resultLimit$iv
        //   570: ladd           
        //   571: lload           offset$iv
        //   573: lsub           
        //   574: lstore          b$iv$iv
        //   576: iconst_0       
        //   577: istore          $i$f$minOf
        //   579: iload           a$iv$iv
        //   581: i2l            
        //   582: lload           b$iv$iv
        //   584: invokestatic    java/lang/Math.min:(JJ)J
        //   587: nop            
        //   588: l2i            
        //   589: istore          segmentLimit$iv
        //   591: aload           s$iv
        //   593: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   596: i2l            
        //   597: lload           fromIndex$iv
        //   599: ladd           
        //   600: lload           offset$iv
        //   602: lsub           
        //   603: l2i            
        //   604: istore          pos$iv
        //   606: iload           pos$iv
        //   608: iload           segmentLimit$iv
        //   610: if_icmpge       661
        //   613: aload           data$iv
        //   615: iload           pos$iv
        //   617: baload         
        //   618: iload           b0$iv
        //   620: if_icmpne       655
        //   623: aload           s$iv
        //   625: iload           pos$iv
        //   627: iconst_1       
        //   628: iadd           
        //   629: aload           targetByteArray$iv
        //   631: iconst_1       
        //   632: iload           bytesSize$iv
        //   634: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/-Buffer.rangeEquals:(Lru/elementcraft/commons/__libraries__/okio/Segment;I[BII)Z
        //   637: ifeq            655
        //   640: iload           pos$iv
        //   642: aload           s$iv
        //   644: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   647: isub           
        //   648: i2l            
        //   649: lload           offset$iv
        //   651: ladd           
        //   652: goto            699
        //   655: iinc            pos$iv, 1
        //   658: goto            606
        //   661: lload           offset$iv
        //   663: aload           s$iv
        //   665: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   668: aload           s$iv
        //   670: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   673: isub           
        //   674: i2l            
        //   675: ladd           
        //   676: lstore          offset$iv
        //   678: lload           offset$iv
        //   680: lstore          fromIndex$iv
        //   682: aload           s$iv
        //   684: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   687: dup            
        //   688: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   691: astore          s$iv
        //   693: goto            540
        //   696: ldc2_w          -1
        //   699: lreturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 19 FF 00 1E 00 33 07 00 02 07 01 ED 04 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 40 01 17 0A 40 01 29 FF 00 25 00 32 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 E8 FF 00 16 00 31 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 26 FF 00 17 00 30 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 E8 FF 00 24 00 2E 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 01 01 04 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 41 00 2D 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 01 01 04 07 01 69 01 04 01 01 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 30 05 FF 00 22 00 2E 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 01 01 04 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 32 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 02 00 31 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 2B 00 30 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 17 00 2F 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 E8 FF 00 24 00 2D 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 01 04 00 00 00 00 00 00 04 00 00 FF 00 41 00 2C 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 01 04 07 01 69 01 04 01 01 04 00 00 30 05 FF 00 22 00 2D 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 01 04 00 00 00 00 00 00 04 00 00 FF 00 02 00 32 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public long indexOfElement(@NotNull final ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return this.indexOfElement(targetBytes, 0L);
    }
    
    @Override
    public long indexOfElement(@NotNull final ByteString targetBytes, final long fromIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "targetBytes"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: astore          $this$commonIndexOfElement$iv
        //    10: iconst_0       
        //    11: istore          $i$f$commonIndexOfElement
        //    13: lconst_0       
        //    14: lstore          fromIndex$iv
        //    16: lload_2         /* fromIndex */
        //    17: lstore          fromIndex$iv
        //    19: lload           fromIndex$iv
        //    21: lconst_0       
        //    22: lcmp           
        //    23: iflt            30
        //    26: iconst_1       
        //    27: goto            31
        //    30: iconst_0       
        //    31: ifne            73
        //    34: iconst_0       
        //    35: istore          $i$a$-require--Buffer$commonIndexOfElement$1$iv
        //    37: new             Ljava/lang/StringBuilder;
        //    40: dup            
        //    41: invokespecial   java/lang/StringBuilder.<init>:()V
        //    44: ldc_w           "fromIndex < 0: "
        //    47: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    50: lload           fromIndex$iv
        //    52: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //    55: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    58: astore          null
        //    60: new             Ljava/lang/IllegalArgumentException;
        //    63: dup            
        //    64: aload           6
        //    66: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    69: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    72: athrow         
        //    73: aload           $this$commonIndexOfElement$iv
        //    75: astore          7
        //    77: lload           fromIndex$iv
        //    79: lstore          fromIndex$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$seek
        //    84: aload           $this$seek$iv$iv
        //    86: getfield        ru/elementcraft/commons/__libraries__/okio/Buffer.head:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //    89: dup            
        //    90: ifnonnull       111
        //    93: pop            
        //    94: aconst_null    
        //    95: ldc2_w          -1
        //    98: lstore          11
        //   100: astore          s$iv
        //   102: iconst_0       
        //   103: istore          $i$a$-seek--Buffer$commonIndexOfElement$2$iv
        //   105: ldc2_w          -1
        //   108: goto            883
        //   111: astore          s$iv$iv
        //   113: aload           $this$seek$iv$iv
        //   115: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   118: lload           fromIndex$iv$iv
        //   120: lsub           
        //   121: lload           fromIndex$iv$iv
        //   123: lcmp           
        //   124: ifge            506
        //   127: aload           $this$seek$iv$iv
        //   129: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   132: lstore          offset$iv$iv
        //   134: lload           offset$iv$iv
        //   136: lload           fromIndex$iv$iv
        //   138: lcmp           
        //   139: ifle            173
        //   142: aload           s$iv$iv
        //   144: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.prev:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   147: dup            
        //   148: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   151: astore          s$iv$iv
        //   153: lload           offset$iv$iv
        //   155: aload           s$iv$iv
        //   157: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   160: aload           s$iv$iv
        //   162: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   165: isub           
        //   166: i2l            
        //   167: lsub           
        //   168: lstore          offset$iv$iv
        //   170: goto            134
        //   173: aload           s$iv$iv
        //   175: lload           offset$iv$iv
        //   177: lstore          11
        //   179: astore          s$iv
        //   181: iconst_0       
        //   182: istore          $i$a$-seek--Buffer$commonIndexOfElement$2$iv
        //   184: aload           s$iv
        //   186: dup            
        //   187: ifnonnull       197
        //   190: pop            
        //   191: ldc2_w          -1
        //   194: goto            883
        //   197: astore          s$iv
        //   199: lload           offset$iv
        //   201: lstore          offset$iv
        //   203: aload_1         /* targetBytes */
        //   204: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   207: iconst_2       
        //   208: if_icmpne       349
        //   211: aload_1         /* targetBytes */
        //   212: iconst_0       
        //   213: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   216: istore          b0$iv
        //   218: aload_1         /* targetBytes */
        //   219: iconst_1       
        //   220: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   223: istore          b1$iv
        //   225: lload           offset$iv
        //   227: aload           $this$commonIndexOfElement$iv
        //   229: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   232: lcmp           
        //   233: ifge            500
        //   236: aload           s$iv
        //   238: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   241: astore          data$iv
        //   243: aload           s$iv
        //   245: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   248: i2l            
        //   249: lload           fromIndex$iv
        //   251: ladd           
        //   252: lload           offset$iv
        //   254: lsub           
        //   255: l2i            
        //   256: istore          pos$iv
        //   258: aload           s$iv
        //   260: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   263: istore          limit$iv
        //   265: iload           pos$iv
        //   267: iload           limit$iv
        //   269: if_icmpge       314
        //   272: aload           data$iv
        //   274: iload           pos$iv
        //   276: baload         
        //   277: istore          b$iv
        //   279: iload           b$iv
        //   281: iload           b0$iv
        //   283: if_icmpeq       293
        //   286: iload           b$iv
        //   288: iload           b1$iv
        //   290: if_icmpne       308
        //   293: iload           pos$iv
        //   295: aload           s$iv
        //   297: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   300: isub           
        //   301: i2l            
        //   302: lload           offset$iv
        //   304: ladd           
        //   305: goto            883
        //   308: iinc            pos$iv, 1
        //   311: goto            265
        //   314: lload           offset$iv
        //   316: aload           s$iv
        //   318: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   321: aload           s$iv
        //   323: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   326: isub           
        //   327: i2l            
        //   328: ladd           
        //   329: lstore          offset$iv
        //   331: lload           offset$iv
        //   333: lstore          fromIndex$iv
        //   335: aload           s$iv
        //   337: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   340: dup            
        //   341: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   344: astore          s$iv
        //   346: goto            225
        //   349: aload_1         /* targetBytes */
        //   350: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   353: astore          targetByteArray$iv
        //   355: lload           offset$iv
        //   357: aload           $this$commonIndexOfElement$iv
        //   359: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   362: lcmp           
        //   363: ifge            500
        //   366: aload           s$iv
        //   368: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   371: astore          data$iv
        //   373: aload           s$iv
        //   375: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   378: i2l            
        //   379: lload           fromIndex$iv
        //   381: ladd           
        //   382: lload           offset$iv
        //   384: lsub           
        //   385: l2i            
        //   386: istore          pos$iv
        //   388: aload           s$iv
        //   390: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   393: istore          limit$iv
        //   395: iload           pos$iv
        //   397: iload           limit$iv
        //   399: if_icmpge       465
        //   402: aload           data$iv
        //   404: iload           pos$iv
        //   406: baload         
        //   407: istore          b$iv
        //   409: iconst_0       
        //   410: istore          23
        //   412: aload           targetByteArray$iv
        //   414: arraylength    
        //   415: istore          24
        //   417: iload           23
        //   419: iload           24
        //   421: if_icmpge       459
        //   424: aload           targetByteArray$iv
        //   426: iload           23
        //   428: baload         
        //   429: istore          t$iv
        //   431: iload           b$iv
        //   433: iload           t$iv
        //   435: if_icmpne       453
        //   438: iload           pos$iv
        //   440: aload           s$iv
        //   442: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   445: isub           
        //   446: i2l            
        //   447: lload           offset$iv
        //   449: ladd           
        //   450: goto            883
        //   453: iinc            23, 1
        //   456: goto            417
        //   459: iinc            pos$iv, 1
        //   462: goto            395
        //   465: lload           offset$iv
        //   467: aload           s$iv
        //   469: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   472: aload           s$iv
        //   474: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   477: isub           
        //   478: i2l            
        //   479: ladd           
        //   480: lstore          offset$iv
        //   482: lload           offset$iv
        //   484: lstore          fromIndex$iv
        //   486: aload           s$iv
        //   488: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   491: dup            
        //   492: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   495: astore          s$iv
        //   497: goto            355
        //   500: ldc2_w          -1
        //   503: goto            883
        //   506: lconst_0       
        //   507: lstore          offset$iv$iv
        //   509: nop            
        //   510: lload           offset$iv$iv
        //   512: aload           s$iv$iv
        //   514: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   517: aload           s$iv$iv
        //   519: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   522: isub           
        //   523: i2l            
        //   524: ladd           
        //   525: lstore          nextOffset$iv$iv
        //   527: lload           nextOffset$iv$iv
        //   529: lload           fromIndex$iv$iv
        //   531: lcmp           
        //   532: ifgt            553
        //   535: aload           s$iv$iv
        //   537: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   540: dup            
        //   541: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   544: astore          s$iv$iv
        //   546: lload           nextOffset$iv$iv
        //   548: lstore          offset$iv$iv
        //   550: goto            509
        //   553: aload           s$iv$iv
        //   555: lload           offset$iv$iv
        //   557: lstore          31
        //   559: astore          s$iv
        //   561: iconst_0       
        //   562: istore          $i$a$-seek--Buffer$commonIndexOfElement$2$iv
        //   564: aload           s$iv
        //   566: dup            
        //   567: ifnonnull       577
        //   570: pop            
        //   571: ldc2_w          -1
        //   574: goto            883
        //   577: astore          s$iv
        //   579: lload           offset$iv
        //   581: lstore          offset$iv
        //   583: aload_1         /* targetBytes */
        //   584: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.size:()I
        //   587: iconst_2       
        //   588: if_icmpne       729
        //   591: aload_1         /* targetBytes */
        //   592: iconst_0       
        //   593: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   596: istore          b0$iv
        //   598: aload_1         /* targetBytes */
        //   599: iconst_1       
        //   600: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.getByte:(I)B
        //   603: istore          b1$iv
        //   605: lload           offset$iv
        //   607: aload           $this$commonIndexOfElement$iv
        //   609: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   612: lcmp           
        //   613: ifge            880
        //   616: aload           s$iv
        //   618: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   621: astore          data$iv
        //   623: aload           s$iv
        //   625: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   628: i2l            
        //   629: lload           fromIndex$iv
        //   631: ladd           
        //   632: lload           offset$iv
        //   634: lsub           
        //   635: l2i            
        //   636: istore          pos$iv
        //   638: aload           s$iv
        //   640: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   643: istore          limit$iv
        //   645: iload           pos$iv
        //   647: iload           limit$iv
        //   649: if_icmpge       694
        //   652: aload           data$iv
        //   654: iload           pos$iv
        //   656: baload         
        //   657: istore          b$iv
        //   659: iload           b$iv
        //   661: iload           b0$iv
        //   663: if_icmpeq       673
        //   666: iload           b$iv
        //   668: iload           b1$iv
        //   670: if_icmpne       688
        //   673: iload           pos$iv
        //   675: aload           s$iv
        //   677: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   680: isub           
        //   681: i2l            
        //   682: lload           offset$iv
        //   684: ladd           
        //   685: goto            883
        //   688: iinc            pos$iv, 1
        //   691: goto            645
        //   694: lload           offset$iv
        //   696: aload           s$iv
        //   698: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   701: aload           s$iv
        //   703: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   706: isub           
        //   707: i2l            
        //   708: ladd           
        //   709: lstore          offset$iv
        //   711: lload           offset$iv
        //   713: lstore          fromIndex$iv
        //   715: aload           s$iv
        //   717: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   720: dup            
        //   721: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   724: astore          s$iv
        //   726: goto            605
        //   729: aload_1         /* targetBytes */
        //   730: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ByteString.internalArray$okio:()[B
        //   733: astore          targetByteArray$iv
        //   735: lload           offset$iv
        //   737: aload           $this$commonIndexOfElement$iv
        //   739: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //   742: lcmp           
        //   743: ifge            880
        //   746: aload           s$iv
        //   748: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.data:[B
        //   751: astore          data$iv
        //   753: aload           s$iv
        //   755: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   758: i2l            
        //   759: lload           fromIndex$iv
        //   761: ladd           
        //   762: lload           offset$iv
        //   764: lsub           
        //   765: l2i            
        //   766: istore          pos$iv
        //   768: aload           s$iv
        //   770: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   773: istore          limit$iv
        //   775: iload           pos$iv
        //   777: iload           limit$iv
        //   779: if_icmpge       845
        //   782: aload           data$iv
        //   784: iload           pos$iv
        //   786: baload         
        //   787: istore          b$iv
        //   789: iconst_0       
        //   790: istore          25
        //   792: aload           targetByteArray$iv
        //   794: arraylength    
        //   795: istore          38
        //   797: iload           25
        //   799: iload           38
        //   801: if_icmpge       839
        //   804: aload           targetByteArray$iv
        //   806: iload           25
        //   808: baload         
        //   809: istore          t$iv
        //   811: iload           b$iv
        //   813: iload           t$iv
        //   815: if_icmpne       833
        //   818: iload           pos$iv
        //   820: aload           s$iv
        //   822: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   825: isub           
        //   826: i2l            
        //   827: lload           offset$iv
        //   829: ladd           
        //   830: goto            883
        //   833: iinc            25, 1
        //   836: goto            797
        //   839: iinc            pos$iv, 1
        //   842: goto            775
        //   845: lload           offset$iv
        //   847: aload           s$iv
        //   849: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.limit:I
        //   852: aload           s$iv
        //   854: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.pos:I
        //   857: isub           
        //   858: i2l            
        //   859: ladd           
        //   860: lstore          offset$iv
        //   862: lload           offset$iv
        //   864: lstore          fromIndex$iv
        //   866: aload           s$iv
        //   868: getfield        ru/elementcraft/commons/__libraries__/okio/Segment.next:Lru/elementcraft/commons/__libraries__/okio/Segment;
        //   871: dup            
        //   872: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   875: astore          s$iv
        //   877: goto            735
        //   880: ldc2_w          -1
        //   883: lreturn        
        //    StackMapTable: 00 26 FF 00 1E 00 28 07 00 02 07 01 ED 04 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 40 01 29 FF 00 25 00 27 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 E8 FF 00 16 00 26 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 26 FF 00 17 00 25 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 01 07 00 E8 FF 00 1B 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 01 01 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 27 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 01 01 07 01 69 01 01 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 1B 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 01 01 07 01 69 01 01 01 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 0E FF 00 05 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 01 01 07 01 69 01 01 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 22 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 27 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 07 01 69 01 01 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 15 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 07 01 69 01 01 01 01 01 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 23 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 07 01 69 01 01 01 01 01 01 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 07 01 69 01 01 01 01 01 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 07 01 69 07 01 69 01 01 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 22 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 04 07 00 E8 01 07 00 E8 04 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 05 00 27 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 02 00 26 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 00 00 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 2B 00 25 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 00 00 00 00 00 00 00 00 00 04 00 00 FF 00 17 00 24 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 00 00 00 00 00 04 00 01 07 00 E8 FF 00 1B 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 01 01 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 27 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 01 01 07 01 69 01 01 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 1B 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 01 01 07 01 69 01 01 01 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 0E FF 00 05 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 01 01 07 01 69 01 01 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 22 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 05 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 27 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 01 69 01 01 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 15 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 01 69 01 01 01 01 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 00 04 00 00 FF 00 23 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 01 69 01 01 01 01 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 01 04 00 00 FF 00 05 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 01 69 01 01 01 01 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 01 00 04 00 00 FF 00 05 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 07 01 69 07 01 69 01 01 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 22 00 23 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 E8 04 04 04 07 00 E8 01 07 00 E8 04 00 00 04 00 00 FF 00 02 00 27 07 00 02 07 01 ED 04 07 00 02 01 00 07 00 02 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 04 00 01 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean rangeEquals(final long offset, @NotNull final ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.rangeEquals(offset, bytes, 0, bytes.size());
    }
    
    @Override
    public boolean rangeEquals(final long offset, @NotNull final ByteString bytes, final int bytesOffset, final int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final Buffer $this$commonRangeEquals$iv = this;
        final int $i$f$commonRangeEquals = 0;
        boolean b;
        if (offset < 0L || bytesOffset < 0 || byteCount < 0 || $this$commonRangeEquals$iv.size() - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            b = false;
        }
        else {
            for (int i$iv = 0; i$iv < byteCount; ++i$iv) {
                if ($this$commonRangeEquals$iv.getByte(offset + i$iv) != bytes.getByte(bytesOffset + i$iv)) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Override
    public void flush() {
    }
    
    @Override
    public boolean isOpen() {
        return true;
    }
    
    @Override
    public void close() {
    }
    
    @NotNull
    @Override
    public Timeout timeout() {
        return Timeout.NONE;
    }
    
    @NotNull
    public final ByteString md5() {
        return this.digest("MD5");
    }
    
    @NotNull
    public final ByteString sha1() {
        return this.digest("SHA-1");
    }
    
    @NotNull
    public final ByteString sha256() {
        return this.digest("SHA-256");
    }
    
    @NotNull
    public final ByteString sha512() {
        return this.digest("SHA-512");
    }
    
    private final ByteString digest(final String algorithm) {
        final MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        final Segment head2 = this.head;
        if (head2 != null) {
            final Segment head = head2;
            final int n = 0;
            messageDigest.update(head.data, head.pos, head.limit - head.pos);
            final Segment next = head.next;
            Intrinsics.checkNotNull(next);
            Segment next2;
            for (Segment s = next; s != head; s = next2) {
                messageDigest.update(s.data, s.pos, s.limit - s.pos);
                next2 = s.next;
                Intrinsics.checkNotNull(next2);
            }
        }
        final byte[] digest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        return new ByteString(digest);
    }
    
    @NotNull
    public final ByteString hmacSha1(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac("HmacSHA1", key);
    }
    
    @NotNull
    public final ByteString hmacSha256(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac("HmacSHA256", key);
    }
    
    @NotNull
    public final ByteString hmacSha512(@NotNull final ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.hmac("HmacSHA512", key);
    }
    
    private final ByteString hmac(final String algorithm, final ByteString key) {
        try {
            final Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.internalArray$okio(), algorithm));
            final Segment head2 = this.head;
            if (head2 != null) {
                final Segment head = head2;
                final int n = 0;
                mac.update(head.data, head.pos, head.limit - head.pos);
                final Segment next = head.next;
                Intrinsics.checkNotNull(next);
                Segment next2;
                for (Segment s = next; s != head; s = next2) {
                    mac.update(s.data, s.pos, s.limit - s.pos);
                    next2 = s.next;
                    Intrinsics.checkNotNull(next2);
                }
            }
            final byte[] doFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            return new ByteString(doFinal);
        }
        catch (final InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final Buffer $this$commonEquals$iv = this;
        final int $i$f$commonEquals = 0;
        boolean b;
        if ($this$commonEquals$iv == other) {
            b = true;
        }
        else if (!(other instanceof Buffer)) {
            b = false;
        }
        else if ($this$commonEquals$iv.size() != ((Buffer)other).size()) {
            b = false;
        }
        else if ($this$commonEquals$iv.size() == 0L) {
            b = true;
        }
        else {
            final Segment head = $this$commonEquals$iv.head;
            Intrinsics.checkNotNull(head);
            Segment sa$iv = head;
            final Segment head2 = ((Buffer)other).head;
            Intrinsics.checkNotNull(head2);
            Segment sb$iv = head2;
            int posA$iv = sa$iv.pos;
            int posB$iv = sb$iv.pos;
            for (long pos$iv = 0L, count$iv = 0L; pos$iv < $this$commonEquals$iv.size(); pos$iv += count$iv) {
                for (long count$iv = Math.min(sa$iv.limit - posA$iv, sb$iv.limit - posB$iv), i$iv = 0L; i$iv < count$iv; ++i$iv) {
                    if (sa$iv.data[posA$iv++] != sb$iv.data[posB$iv++]) {
                        b = false;
                        return b;
                    }
                }
                if (posA$iv == sa$iv.limit) {
                    final Segment next = sa$iv.next;
                    Intrinsics.checkNotNull(next);
                    sa$iv = next;
                    posA$iv = sa$iv.pos;
                }
                if (posB$iv == sb$iv.limit) {
                    final Segment next2 = sb$iv.next;
                    Intrinsics.checkNotNull(next2);
                    sb$iv = next2;
                    posB$iv = sb$iv.pos;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Override
    public int hashCode() {
        final Buffer $this$commonHashCode$iv = this;
        final int $i$f$commonHashCode = 0;
        final Segment head = $this$commonHashCode$iv.head;
        int n;
        if (head == null) {
            n = 0;
        }
        else {
            Segment s$iv = head;
            int result$iv = 1;
            do {
                for (int pos$iv = s$iv.pos, limit$iv = s$iv.limit; pos$iv < limit$iv; ++pos$iv) {
                    result$iv = 31 * result$iv + s$iv.data[pos$iv];
                }
                final Segment next = s$iv.next;
                Intrinsics.checkNotNull(next);
                s$iv = next;
            } while (s$iv != $this$commonHashCode$iv.head);
            n = result$iv;
        }
        return n;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.snapshot().toString();
    }
    
    @NotNull
    public final Buffer copy() {
        final Buffer $this$commonCopy$iv = this;
        final int $i$f$commonCopy = 0;
        final Buffer result$iv = new Buffer();
        Buffer buffer;
        if ($this$commonCopy$iv.size() == 0L) {
            buffer = result$iv;
        }
        else {
            final Segment head = $this$commonCopy$iv.head;
            Intrinsics.checkNotNull(head);
            final Segment head$iv = head;
            final Segment headCopy$iv = head$iv.sharedCopy();
            result$iv.head = headCopy$iv;
            headCopy$iv.prev = result$iv.head;
            headCopy$iv.next = headCopy$iv.prev;
            for (Segment s$iv = head$iv.next; s$iv != head$iv; s$iv = s$iv.next) {
                final Segment prev = headCopy$iv.prev;
                Intrinsics.checkNotNull(prev);
                final Segment object = s$iv;
                Intrinsics.checkNotNull(object);
                prev.push(object.sharedCopy());
            }
            result$iv.setSize$okio($this$commonCopy$iv.size());
            buffer = result$iv;
        }
        return buffer;
    }
    
    @NotNull
    public Buffer clone() {
        return this.copy();
    }
    
    @NotNull
    public final ByteString snapshot() {
        final Buffer $this$commonSnapshot$iv = this;
        final int $i$f$commonSnapshot = 0;
        if ($this$commonSnapshot$iv.size() > 2147483647L) {
            final int n = 0;
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + $this$commonSnapshot$iv.size()).toString());
        }
        return $this$commonSnapshot$iv.snapshot((int)$this$commonSnapshot$iv.size());
    }
    
    @NotNull
    public final ByteString snapshot(final int byteCount) {
        final Buffer $this$commonSnapshot$iv = this;
        final int $i$f$commonSnapshot = 0;
        ByteString empty;
        if (byteCount == 0) {
            empty = ByteString.EMPTY;
        }
        else {
            -SegmentedByteString.checkOffsetAndCount($this$commonSnapshot$iv.size(), 0L, byteCount);
            int offset$iv = 0;
            int segmentCount$iv = 0;
            for (Segment s$iv = $this$commonSnapshot$iv.head; offset$iv < byteCount; offset$iv += s$iv.limit - s$iv.pos, ++segmentCount$iv, s$iv = s$iv.next) {
                final Segment object = s$iv;
                Intrinsics.checkNotNull(object);
                if (object.limit == s$iv.pos) {
                    throw new AssertionError((Object)"s.limit == s.pos");
                }
            }
            final byte[][] segments$iv = new byte[segmentCount$iv][];
            final int[] directory$iv = new int[segmentCount$iv * 2];
            offset$iv = 0;
            segmentCount$iv = 0;
            for (Segment s$iv = $this$commonSnapshot$iv.head; offset$iv < byteCount; offset$iv += s$iv.limit - s$iv.pos, directory$iv[segmentCount$iv] = Math.min(offset$iv, byteCount), directory$iv[segmentCount$iv + ((Object[])segments$iv).length] = s$iv.pos, s$iv.shared = true, ++segmentCount$iv, s$iv = s$iv.next) {
                final byte[][] array = segments$iv;
                final int n = segmentCount$iv;
                final Segment object2 = s$iv;
                Intrinsics.checkNotNull(object2);
                array[n] = object2.data;
            }
            empty = new SegmentedByteString(segments$iv, directory$iv);
        }
        return empty;
    }
    
    @JvmOverloads
    @NotNull
    public final UnsafeCursor readUnsafe(@NotNull final UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return -Buffer.commonReadUnsafe(this, unsafeCursor);
    }
    
    public static /* synthetic */ UnsafeCursor readUnsafe$default(final Buffer buffer, UnsafeCursor default__new_UnsafeCursor, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            default__new_UnsafeCursor = -SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readUnsafe(default__new_UnsafeCursor);
    }
    
    @JvmOverloads
    @NotNull
    public final UnsafeCursor readAndWriteUnsafe(@NotNull final UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return -Buffer.commonReadAndWriteUnsafe(this, unsafeCursor);
    }
    
    public static /* synthetic */ UnsafeCursor readAndWriteUnsafe$default(final Buffer buffer, UnsafeCursor default__new_UnsafeCursor, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            default__new_UnsafeCursor = -SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readAndWriteUnsafe(default__new_UnsafeCursor);
    }
    
    @Deprecated(message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_getByte")
    @java.lang.Deprecated
    public final byte -deprecated_getByte(final long index) {
        return this.getByte(index);
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_size")
    @java.lang.Deprecated
    public final long -deprecated_size() {
        return this.size;
    }
    
    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull final OutputStream out, final long offset) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, offset, 0L, 4, null);
    }
    
    @JvmOverloads
    @NotNull
    public final Buffer copyTo(@NotNull final OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, 0L, 0L, 6, null);
    }
    
    @JvmOverloads
    @NotNull
    public final Buffer writeTo(@NotNull final OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return writeTo$default(this, out, 0L, 2, null);
    }
    
    @JvmOverloads
    @NotNull
    public final UnsafeCursor readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }
    
    @JvmOverloads
    @NotNull
    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "()V", "buffer", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "data", "", "end", "", "offset", "", "readWrite", "", "segment", "Lru/elementcraft/commons/__libraries__/okio/Segment;", "getSegment$okio", "()Lokio/Segment;", "setSegment$okio", "(Lokio/Segment;)V", "start", "close", "", "expandBuffer", "minByteCount", "next", "resizeBuffer", "newSize", "seek", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,641:1\n1567#2:642\n1568#2:644\n1572#2:645\n1573#2,68:647\n1644#2:715\n1645#2,32:717\n1677#2,18:750\n1698#2:768\n1699#2,18:770\n1721#2:788\n1723#2,7:790\n1#3:643\n1#3:646\n1#3:716\n1#3:769\n1#3:789\n86#4:749\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n628#1:642\n628#1:644\n630#1:645\n630#1:647,68\n632#1:715\n632#1:717,32\n632#1:750,18\n634#1:768\n634#1:770,18\n637#1:788\n637#1:790,7\n628#1:643\n630#1:646\n632#1:716\n634#1:769\n637#1:789\n632#1:749\n*E\n" })
    public static final class UnsafeCursor implements Closeable
    {
        @JvmField
        @Nullable
        public Buffer buffer;
        @JvmField
        public boolean readWrite;
        @Nullable
        private Segment segment;
        @JvmField
        public long offset;
        @JvmField
        @Nullable
        public byte[] data;
        @JvmField
        public int start;
        @JvmField
        public int end;
        
        public UnsafeCursor() {
            this.offset = -1L;
            this.start = -1;
            this.end = -1;
        }
        
        @Nullable
        public final Segment getSegment$okio() {
            return this.segment;
        }
        
        public final void setSegment$okio(@Nullable final Segment <set-?>) {
            this.segment = <set-?>;
        }
        
        public final int next() {
            final UnsafeCursor $this$commonNext$iv = this;
            final int $i$f$commonNext = 0;
            final long offset = $this$commonNext$iv.offset;
            final Buffer buffer = $this$commonNext$iv.buffer;
            Intrinsics.checkNotNull(buffer);
            if (offset == buffer.size()) {
                final int n = 0;
                throw new IllegalStateException("no more bytes".toString());
            }
            return ($this$commonNext$iv.offset == -1L) ? $this$commonNext$iv.seek(0L) : $this$commonNext$iv.seek($this$commonNext$iv.offset + ($this$commonNext$iv.end - $this$commonNext$iv.start));
        }
        
        public final int seek(final long offset) {
            final UnsafeCursor $this$commonSeek$iv = this;
            final int $i$f$commonSeek = 0;
            final Buffer buffer = $this$commonSeek$iv.buffer;
            if (buffer == null) {
                final int n = 0;
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            final Buffer buffer$iv = buffer;
            if (offset < -1L || offset > buffer$iv.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + buffer$iv.size());
            }
            int n2;
            if (offset == -1L || offset == buffer$iv.size()) {
                $this$commonSeek$iv.setSegment$okio(null);
                $this$commonSeek$iv.offset = offset;
                $this$commonSeek$iv.data = null;
                $this$commonSeek$iv.start = -1;
                $this$commonSeek$iv.end = -1;
                n2 = -1;
            }
            else {
                long min$iv = 0L;
                long max$iv = buffer$iv.size();
                Segment head$iv = buffer$iv.head;
                Segment tail$iv = buffer$iv.head;
                if ($this$commonSeek$iv.getSegment$okio() != null) {
                    final long offset2 = $this$commonSeek$iv.offset;
                    final int start = $this$commonSeek$iv.start;
                    final Segment segment$okio = $this$commonSeek$iv.getSegment$okio();
                    Intrinsics.checkNotNull(segment$okio);
                    final long segmentOffset$iv = offset2 - (start - segment$okio.pos);
                    if (segmentOffset$iv > offset) {
                        max$iv = segmentOffset$iv;
                        tail$iv = $this$commonSeek$iv.getSegment$okio();
                    }
                    else {
                        min$iv = segmentOffset$iv;
                        head$iv = $this$commonSeek$iv.getSegment$okio();
                    }
                }
                Segment next$iv = null;
                long nextOffset$iv = 0L;
                if (max$iv - offset > offset - min$iv) {
                    next$iv = head$iv;
                    nextOffset$iv = min$iv;
                    while (true) {
                        final long n3 = nextOffset$iv;
                        final Segment object = next$iv;
                        Intrinsics.checkNotNull(object);
                        if (offset < n3 + (object.limit - next$iv.pos)) {
                            break;
                        }
                        nextOffset$iv += next$iv.limit - next$iv.pos;
                        next$iv = next$iv.next;
                    }
                }
                else {
                    Segment object2;
                    long n4;
                    Segment object3;
                    for (next$iv = tail$iv, nextOffset$iv = max$iv; nextOffset$iv > offset; nextOffset$iv = n4 - (object3.limit - next$iv.pos)) {
                        object2 = next$iv;
                        Intrinsics.checkNotNull(object2);
                        next$iv = object2.prev;
                        n4 = nextOffset$iv;
                        object3 = next$iv;
                        Intrinsics.checkNotNull(object3);
                    }
                }
                if ($this$commonSeek$iv.readWrite) {
                    final Segment object4 = next$iv;
                    Intrinsics.checkNotNull(object4);
                    if (object4.shared) {
                        final Segment unsharedNext$iv = next$iv.unsharedCopy();
                        if (buffer$iv.head == next$iv) {
                            buffer$iv.head = unsharedNext$iv;
                        }
                        next$iv = next$iv.push(unsharedNext$iv);
                        final Segment prev = next$iv.prev;
                        Intrinsics.checkNotNull(prev);
                        prev.pop();
                    }
                }
                $this$commonSeek$iv.setSegment$okio(next$iv);
                $this$commonSeek$iv.offset = offset;
                final UnsafeCursor unsafeCursor = $this$commonSeek$iv;
                final Segment object5 = next$iv;
                Intrinsics.checkNotNull(object5);
                unsafeCursor.data = object5.data;
                $this$commonSeek$iv.start = next$iv.pos + (int)(offset - nextOffset$iv);
                $this$commonSeek$iv.end = next$iv.limit;
                n2 = $this$commonSeek$iv.end - $this$commonSeek$iv.start;
            }
            return n2;
        }
        
        public final long resizeBuffer(final long newSize) {
            final UnsafeCursor $this$commonResizeBuffer$iv = this;
            final int $i$f$commonResizeBuffer = 0;
            final Buffer buffer = $this$commonResizeBuffer$iv.buffer;
            if (buffer == null) {
                final int n = 0;
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            final Buffer buffer$iv = buffer;
            if (!$this$commonResizeBuffer$iv.readWrite) {
                final int n2 = 0;
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            final long oldSize$iv = buffer$iv.size();
            if (newSize <= oldSize$iv) {
                if (newSize < 0L) {
                    final int n3 = 0;
                    throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
                }
                int tailSize$iv;
                for (long bytesToSubtract$iv = oldSize$iv - newSize; bytesToSubtract$iv > 0L; bytesToSubtract$iv -= tailSize$iv) {
                    final Segment head = buffer$iv.head;
                    Intrinsics.checkNotNull(head);
                    final Segment prev;
                    final Segment tail$iv = prev = head.prev;
                    Intrinsics.checkNotNull(prev);
                    tailSize$iv = prev.limit - tail$iv.pos;
                    if (tailSize$iv > bytesToSubtract$iv) {
                        tail$iv.limit -= (int)bytesToSubtract$iv;
                        break;
                    }
                    buffer$iv.head = tail$iv.pop();
                    SegmentPool.recycle(tail$iv);
                }
                $this$commonResizeBuffer$iv.setSegment$okio(null);
                $this$commonResizeBuffer$iv.offset = newSize;
                $this$commonResizeBuffer$iv.data = null;
                $this$commonResizeBuffer$iv.start = -1;
                $this$commonResizeBuffer$iv.end = -1;
            }
            else if (newSize > oldSize$iv) {
                boolean needsToSeek$iv = true;
                long bytesToAdd$iv = newSize - oldSize$iv;
                while (bytesToAdd$iv > 0L) {
                    final Segment tail$iv2 = buffer$iv.writableSegment$okio(1);
                    final int b$iv$iv = 8192 - tail$iv2.limit;
                    final int $i$f$minOf = 0;
                    final int segmentBytesToAdd$iv = (int)Math.min(bytesToAdd$iv, b$iv$iv);
                    tail$iv2.limit += segmentBytesToAdd$iv;
                    bytesToAdd$iv -= segmentBytesToAdd$iv;
                    if (needsToSeek$iv) {
                        $this$commonResizeBuffer$iv.setSegment$okio(tail$iv2);
                        $this$commonResizeBuffer$iv.offset = oldSize$iv;
                        $this$commonResizeBuffer$iv.data = tail$iv2.data;
                        $this$commonResizeBuffer$iv.start = tail$iv2.limit - segmentBytesToAdd$iv;
                        $this$commonResizeBuffer$iv.end = tail$iv2.limit;
                        needsToSeek$iv = false;
                    }
                }
            }
            buffer$iv.setSize$okio(newSize);
            return oldSize$iv;
        }
        
        public final long expandBuffer(final int minByteCount) {
            final UnsafeCursor $this$commonExpandBuffer$iv = this;
            final int $i$f$commonExpandBuffer = 0;
            if (minByteCount <= 0) {
                final int n = 0;
                throw new IllegalArgumentException(("minByteCount <= 0: " + minByteCount).toString());
            }
            if (minByteCount > 8192) {
                final int n2 = 0;
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + minByteCount).toString());
            }
            final Buffer buffer = $this$commonExpandBuffer$iv.buffer;
            if (buffer == null) {
                final int n3 = 0;
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            final Buffer buffer$iv = buffer;
            if (!$this$commonExpandBuffer$iv.readWrite) {
                final int n4 = 0;
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
            }
            final long oldSize$iv = buffer$iv.size();
            final Segment tail$iv = buffer$iv.writableSegment$okio(minByteCount);
            final int result$iv = 8192 - tail$iv.limit;
            tail$iv.limit = 8192;
            buffer$iv.setSize$okio(oldSize$iv + result$iv);
            $this$commonExpandBuffer$iv.setSegment$okio(tail$iv);
            $this$commonExpandBuffer$iv.offset = oldSize$iv;
            $this$commonExpandBuffer$iv.data = tail$iv.data;
            $this$commonExpandBuffer$iv.start = 8192 - result$iv;
            $this$commonExpandBuffer$iv.end = 8192;
            return result$iv;
        }
        
        @Override
        public void close() {
            final UnsafeCursor $this$commonClose$iv = this;
            final int $i$f$commonClose = 0;
            if ($this$commonClose$iv.buffer == null) {
                final int n = 0;
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            $this$commonClose$iv.buffer = null;
            $this$commonClose$iv.setSegment$okio(null);
            $this$commonClose$iv.offset = -1L;
            $this$commonClose$iv.data = null;
            $this$commonClose$iv.start = -1;
            $this$commonClose$iv.end = -1;
        }
    }
}

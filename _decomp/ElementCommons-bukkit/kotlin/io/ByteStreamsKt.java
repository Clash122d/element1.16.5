// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io;

import kotlin.SinceKotlin;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.io.ByteArrayOutputStream;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import kotlin.text.Charsets;
import kotlin.internal.InlineOnly;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.collections.ByteIterator;
import org.jetbrains.annotations.NotNull;
import java.io.BufferedInputStream;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0087\b\u001a\r\u0010\b\u001a\u00020\u0004*\u00020\tH\u0087\b\u001a\u001d\u0010\b\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0087\b\u001a\u0017\u0010\r\u001a\u00020\u0002*\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0087\b\u001a\u0017\u0010\u0010\u001a\u00020\u0011*\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0087\b\u001a\u0017\u0010\u0012\u001a\u00020\u0013*\u00020\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0087\b\u001a\u0017\u0010\r\u001a\u00020\u0014*\u00020\u00152\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0087\b\u001a\u0017\u0010\u0016\u001a\u00020\u0017*\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0087\b\u001a\u0017\u0010\u0018\u001a\u00020\u0019*\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0087\b\u001a\u001c\u0010\u001a\u001a\u00020\u001b*\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u001a\u0016\u0010\u001d\u001a\u00020\t*\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u000bH\u0007\u001a\f\u0010\u001d\u001a\u00020\t*\u00020\u000eH\u0007¨\u0006\u001f" }, d2 = { "iterator", "Lkotlin/collections/ByteIterator;", "Ljava/io/BufferedInputStream;", "byteInputStream", "Ljava/io/ByteArrayInputStream;", "", "charset", "Ljava/nio/charset/Charset;", "inputStream", "", "offset", "", "length", "buffered", "Ljava/io/InputStream;", "bufferSize", "reader", "Ljava/io/InputStreamReader;", "bufferedReader", "Ljava/io/BufferedReader;", "Ljava/io/BufferedOutputStream;", "Ljava/io/OutputStream;", "writer", "Ljava/io/OutputStreamWriter;", "bufferedWriter", "Ljava/io/BufferedWriter;", "copyTo", "", "out", "readBytes", "estimatedSize", "kotlin-stdlib" })
@JvmName(name = "ByteStreamsKt")
public final class ByteStreamsKt
{
    @NotNull
    public static final ByteIterator iterator(@NotNull final BufferedInputStream $this$iterator) {
        Intrinsics.checkNotNullParameter($this$iterator, "<this>");
        return (ByteIterator)new ByteStreamsKt$iterator.ByteStreamsKt$iterator$1($this$iterator);
    }
    
    @InlineOnly
    private static final ByteArrayInputStream byteInputStream(final String $this$byteInputStream, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$byteInputStream, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final byte[] bytes = $this$byteInputStream.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }
    
    @InlineOnly
    private static final ByteArrayInputStream inputStream(final byte[] $this$inputStream) {
        Intrinsics.checkNotNullParameter($this$inputStream, "<this>");
        return new ByteArrayInputStream($this$inputStream);
    }
    
    @InlineOnly
    private static final ByteArrayInputStream inputStream(final byte[] $this$inputStream, final int offset, final int length) {
        Intrinsics.checkNotNullParameter($this$inputStream, "<this>");
        return new ByteArrayInputStream($this$inputStream, offset, length);
    }
    
    @InlineOnly
    private static final BufferedInputStream buffered(final InputStream $this$buffered, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$buffered, "<this>");
        return (BufferedInputStream)(($this$buffered instanceof BufferedInputStream) ? $this$buffered : new BufferedInputStream($this$buffered, bufferSize));
    }
    
    @InlineOnly
    private static final InputStreamReader reader(final InputStream $this$reader, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$reader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new InputStreamReader($this$reader, charset);
    }
    
    @InlineOnly
    private static final BufferedReader bufferedReader(final InputStream $this$bufferedReader, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$bufferedReader, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Reader in = new InputStreamReader($this$bufferedReader, charset);
        final int sz = 8192;
        return (BufferedReader)((in instanceof BufferedReader) ? in : new BufferedReader(in, sz));
    }
    
    @InlineOnly
    private static final BufferedOutputStream buffered(final OutputStream $this$buffered, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$buffered, "<this>");
        return (BufferedOutputStream)(($this$buffered instanceof BufferedOutputStream) ? $this$buffered : new BufferedOutputStream($this$buffered, bufferSize));
    }
    
    @InlineOnly
    private static final OutputStreamWriter writer(final OutputStream $this$writer, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$writer, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new OutputStreamWriter($this$writer, charset);
    }
    
    @InlineOnly
    private static final BufferedWriter bufferedWriter(final OutputStream $this$bufferedWriter, final Charset charset) {
        Intrinsics.checkNotNullParameter($this$bufferedWriter, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final Writer out = new OutputStreamWriter($this$bufferedWriter, charset);
        final int sz = 8192;
        return (BufferedWriter)((out instanceof BufferedWriter) ? out : new BufferedWriter(out, sz));
    }
    
    public static final long copyTo(@NotNull final InputStream $this$copyTo, @NotNull final OutputStream out, final int bufferSize) {
        Intrinsics.checkNotNullParameter($this$copyTo, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        long bytesCopied = 0L;
        final byte[] buffer = new byte[bufferSize];
        for (int bytes = $this$copyTo.read(buffer); bytes >= 0; bytes = $this$copyTo.read(buffer)) {
            out.write(buffer, 0, bytes);
            bytesCopied += bytes;
        }
        return bytesCopied;
    }
    
    public static /* synthetic */ long copyTo$default(final InputStream $this$copyTo, final OutputStream out, int bufferSize, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            bufferSize = 8192;
        }
        return copyTo($this$copyTo, out, bufferSize);
    }
    
    @Deprecated(message = "Use readBytes() overload without estimatedSize parameter", replaceWith = @ReplaceWith(expression = "readBytes()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.3", errorSince = "1.5")
    @NotNull
    @java.lang.Deprecated
    public static final byte[] readBytes(@NotNull final InputStream $this$readBytes, final int estimatedSize) {
        Intrinsics.checkNotNullParameter($this$readBytes, "<this>");
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream(Math.max(estimatedSize, $this$readBytes.available()));
        copyTo$default($this$readBytes, buffer, 0, 2, null);
        final byte[] byteArray = buffer.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
    
    @SinceKotlin(version = "1.3")
    @NotNull
    public static final byte[] readBytes(@NotNull final InputStream $this$readBytes) {
        Intrinsics.checkNotNullParameter($this$readBytes, "<this>");
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream(Math.max(8192, $this$readBytes.available()));
        copyTo$default($this$readBytes, buffer, 0, 2, null);
        final byte[] byteArray = buffer.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}

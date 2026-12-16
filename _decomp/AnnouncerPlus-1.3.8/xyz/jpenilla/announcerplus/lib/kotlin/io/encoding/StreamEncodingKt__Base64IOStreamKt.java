// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.encoding;

import java.io.OutputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0006" }, d2 = { "decodingWith", "Ljava/io/InputStream;", "base64", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/encoding/Base64;", "encodingWith", "Ljava/io/OutputStream;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/encoding/StreamEncodingKt")
class StreamEncodingKt__Base64IOStreamKt
{
    @SinceKotlin(version = "1.8")
    @ExperimentalEncodingApi
    @NotNull
    public static final InputStream decodingWith(@NotNull final InputStream $this$decodingWith, @NotNull final Base64 base64) {
        Intrinsics.checkNotNullParameter($this$decodingWith, "<this>");
        Intrinsics.checkNotNullParameter(base64, "base64");
        return new DecodeInputStream($this$decodingWith, base64);
    }
    
    @SinceKotlin(version = "1.8")
    @ExperimentalEncodingApi
    @NotNull
    public static final OutputStream encodingWith(@NotNull final OutputStream $this$encodingWith, @NotNull final Base64 base64) {
        Intrinsics.checkNotNullParameter($this$encodingWith, "<this>");
        Intrinsics.checkNotNullParameter(base64, "base64");
        return new EncodeOutputStream($this$encodingWith, base64);
    }
    
    public StreamEncodingKt__Base64IOStreamKt() {
    }
}

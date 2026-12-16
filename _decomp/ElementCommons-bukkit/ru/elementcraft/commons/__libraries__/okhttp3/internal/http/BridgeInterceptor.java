// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import ru.elementcraft.commons.__libraries__.okhttp3.MediaType;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;
import ru.elementcraft.commons.__libraries__.okio.GzipSource;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okhttp3.Cookie;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okhttp3.CookieJar;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http/BridgeInterceptor;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "cookieJar", "Lru/elementcraft/commons/__libraries__/okhttp3/CookieJar;", "(Lokhttp3/CookieJar;)V", "cookieHeader", "", "cookies", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Cookie;", "intercept", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "okhttp" })
@SourceDebugExtension({ "SMAP\nBridgeInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1864#2,3:118\n*S KotlinDebug\n*F\n+ 1 BridgeInterceptor.kt\nokhttp3/internal/http/BridgeInterceptor\n*L\n111#1:118,3\n*E\n" })
public final class BridgeInterceptor implements Interceptor
{
    @NotNull
    private final CookieJar cookieJar;
    
    public BridgeInterceptor(@NotNull final CookieJar cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }
    
    @NotNull
    @Override
    public Response intercept(@NotNull final Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        final Request userRequest = chain.request();
        final Request.Builder requestBuilder = userRequest.newBuilder();
        final RequestBody body = userRequest.body();
        if (body != null) {
            final MediaType contentType = body.contentType();
            if (contentType != null) {
                requestBuilder.header("Content-Type", contentType.toString());
            }
            final long contentLength = body.contentLength();
            if (contentLength != -1L) {
                requestBuilder.header("Content-Length", String.valueOf(contentLength));
                requestBuilder.removeHeader("Transfer-Encoding");
            }
            else {
                requestBuilder.header("Transfer-Encoding", "chunked");
                requestBuilder.removeHeader("Content-Length");
            }
        }
        if (userRequest.header("Host") == null) {
            requestBuilder.header("Host", Util.toHostHeader$default(userRequest.url(), false, 1, null));
        }
        if (userRequest.header("Connection") == null) {
            requestBuilder.header("Connection", "Keep-Alive");
        }
        boolean transparentGzip = false;
        if (userRequest.header("Accept-Encoding") == null && userRequest.header("Range") == null) {
            transparentGzip = true;
            requestBuilder.header("Accept-Encoding", "gzip");
        }
        final List cookies = this.cookieJar.loadForRequest(userRequest.url());
        if (!cookies.isEmpty()) {
            requestBuilder.header("Cookie", this.cookieHeader(cookies));
        }
        if (userRequest.header("User-Agent") == null) {
            requestBuilder.header("User-Agent", "okhttp/4.12.0");
        }
        final Response networkResponse = chain.proceed(requestBuilder.build());
        HttpHeaders.receiveHeaders(this.cookieJar, userRequest.url(), networkResponse.headers());
        final Response.Builder responseBuilder = networkResponse.newBuilder().request(userRequest);
        if (transparentGzip && StringsKt__StringsJVMKt.equals("gzip", Response.header$default(networkResponse, "Content-Encoding", null, 2, null), true) && HttpHeaders.promisesBody(networkResponse)) {
            final ResponseBody responseBody = networkResponse.body();
            if (responseBody != null) {
                final GzipSource gzipSource = new GzipSource(responseBody.source());
                final Headers strippedHeaders = networkResponse.headers().newBuilder().removeAll("Content-Encoding").removeAll("Content-Length").build();
                responseBuilder.headers(strippedHeaders);
                final String contentType2 = Response.header$default(networkResponse, "Content-Type", null, 2, null);
                responseBuilder.body(new RealResponseBody(contentType2, -1L, Okio.buffer(gzipSource)));
            }
        }
        return responseBuilder.build();
    }
    
    private final String cookieHeader(final List<Cookie> cookies) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: astore_2       
        //     8: aload_2        
        //     9: astore_3        /* $this$cookieHeader_u24lambda_u241 */
        //    10: iconst_0       
        //    11: istore          $i$a$-buildString-BridgeInterceptor$cookieHeader$1
        //    13: aload_1         /* cookies */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore          $this$forEachIndexed$iv
        //    19: iconst_0       
        //    20: istore          $i$f$forEachIndexed
        //    22: iconst_0       
        //    23: istore          index$iv
        //    25: aload           $this$forEachIndexed$iv
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          8
        //    34: aload           8
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            123
        //    44: aload           8
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          item$iv
        //    53: iload           index$iv
        //    55: iinc            index$iv, 1
        //    58: istore          10
        //    60: iload           10
        //    62: ifge            68
        //    65: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //    68: iload           10
        //    70: aload           item$iv
        //    72: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Cookie;
        //    75: astore          11
        //    77: istore          index
        //    79: iconst_0       
        //    80: istore          $i$a$-forEachIndexed-BridgeInterceptor$cookieHeader$1$1
        //    82: iload           index
        //    84: ifle            95
        //    87: aload_3         /* $this$cookieHeader_u24lambda_u241 */
        //    88: ldc_w           "; "
        //    91: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    94: pop            
        //    95: aload_3         /* $this$cookieHeader_u24lambda_u241 */
        //    96: aload           cookie
        //    98: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Cookie.name:()Ljava/lang/String;
        //   101: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   104: bipush          61
        //   106: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   109: aload           cookie
        //   111: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Cookie.value:()Ljava/lang/String;
        //   114: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   117: pop            
        //   118: nop            
        //   119: nop            
        //   120: goto            34
        //   123: nop            
        //   124: nop            
        //   125: aload_2        
        //   126: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   129: dup            
        //   130: ldc_w           "StringBuilder().apply(builderAction).toString()"
        //   133: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   136: areturn        
        //    Signature:
        //  (Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/Cookie;>;)Ljava/lang/String;
        //    StackMapTable: 00 04 FF 00 22 00 09 07 00 02 07 00 A2 07 01 16 07 01 16 01 07 01 19 01 01 07 01 1F 00 00 FD 00 21 07 00 04 01 FE 00 1A 07 01 2D 01 01 FF 00 1B 00 09 07 00 02 07 00 A2 07 01 16 07 01 16 01 07 01 19 01 01 07 01 1F 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}

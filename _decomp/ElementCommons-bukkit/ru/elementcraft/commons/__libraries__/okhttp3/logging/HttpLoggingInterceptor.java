// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.logging;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import kotlin.jvm.JvmField;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.Collection;
import java.util.Comparator;
import java.util.TreeSet;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\r\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\n\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "logger", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "headersToRedact", "", "", "<set-?>", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;", "level", "getLevel", "()Lokhttp3/logging/HttpLoggingInterceptor$Level;", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)V", "bodyHasUnknownEncoding", "", "headers", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "-deprecated_level", "intercept", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "logHeader", "", "i", "", "redactHeader", "name", "setLevel", "Level", "Logger", "okhttp-logging-interceptor" })
public final class HttpLoggingInterceptor implements Interceptor
{
    @NotNull
    private final Logger logger;
    @NotNull
    private volatile Set<String> headersToRedact;
    @NotNull
    private volatile Level level;
    
    @JvmOverloads
    public HttpLoggingInterceptor(@NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        this.headersToRedact = SetsKt__SetsKt.emptySet();
        this.level = Level.NONE;
    }
    
    @NotNull
    public final Level getLevel() {
        return this.level;
    }
    
    @JvmName(name = "level")
    public final void level(@NotNull final Level <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.level = <set-?>;
    }
    
    public final void redactHeader(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final TreeSet newHeadersToRedact = new TreeSet((Comparator<? super E>)StringsKt__StringsJVMKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)newHeadersToRedact, (Iterable<?>)this.headersToRedact);
        newHeadersToRedact.add(name);
        this.headersToRedact = newHeadersToRedact;
    }
    
    @NotNull
    public final HttpLoggingInterceptor setLevel(@NotNull final Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        final HttpLoggingInterceptor $this$setLevel_u24lambda_u240 = this;
        final int n = 0;
        $this$setLevel_u24lambda_u240.level = level;
        return this;
    }
    
    @Deprecated(message = "moved to var", replaceWith = @ReplaceWith(expression = "level", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_level")
    @NotNull
    @java.lang.Deprecated
    public final Level -deprecated_level() {
        return this.level;
    }
    
    @NotNull
    @Override
    public Response intercept(@NotNull final Chain chain) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "chain"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.level:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;
        //    10: astore_2        /* level */
        //    11: aload_1         /* chain */
        //    12: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain.request:()Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //    17: astore_3        /* request */
        //    18: aload_2         /* level */
        //    19: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level.NONE:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;
        //    22: if_acmpne       33
        //    25: aload_1         /* chain */
        //    26: aload_3         /* request */
        //    27: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain.proceed:(Lru/elementcraft/commons/__libraries__/okhttp3/Request;)Lru/elementcraft/commons/__libraries__/okhttp3/Response;
        //    32: areturn        
        //    33: aload_2         /* level */
        //    34: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level.BODY:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;
        //    37: if_acmpne       44
        //    40: iconst_1       
        //    41: goto            45
        //    44: iconst_0       
        //    45: istore          logBody
        //    47: iload           logBody
        //    49: ifne            59
        //    52: aload_2         /* level */
        //    53: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level.HEADERS:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;
        //    56: if_acmpne       63
        //    59: iconst_1       
        //    60: goto            64
        //    63: iconst_0       
        //    64: istore          logHeaders
        //    66: aload_3         /* request */
        //    67: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.body:()Lru/elementcraft/commons/__libraries__/okhttp3/RequestBody;
        //    70: astore          requestBody
        //    72: aload_1         /* chain */
        //    73: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain.connection:()Lru/elementcraft/commons/__libraries__/okhttp3/Connection;
        //    78: astore          connection
        //    80: new             Ljava/lang/StringBuilder;
        //    83: dup            
        //    84: invokespecial   java/lang/StringBuilder.<init>:()V
        //    87: ldc             "--> "
        //    89: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    92: aload_3         /* request */
        //    93: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //    96: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    99: bipush          32
        //   101: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   104: aload_3         /* request */
        //   105: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.url:()Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;
        //   108: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   111: aload           connection
        //   113: ifnull          144
        //   116: new             Ljava/lang/StringBuilder;
        //   119: dup            
        //   120: invokespecial   java/lang/StringBuilder.<init>:()V
        //   123: bipush          32
        //   125: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   128: aload           connection
        //   130: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Connection.protocol:()Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;
        //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   138: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   141: goto            146
        //   144: ldc             ""
        //   146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   149: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   152: astore          requestStartMessage
        //   154: iload           logHeaders
        //   156: ifne            199
        //   159: aload           requestBody
        //   161: ifnull          199
        //   164: new             Ljava/lang/StringBuilder;
        //   167: dup            
        //   168: invokespecial   java/lang/StringBuilder.<init>:()V
        //   171: aload           requestStartMessage
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: ldc             " ("
        //   178: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   181: aload           requestBody
        //   183: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentLength:()J
        //   186: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   189: ldc             "-byte body)"
        //   191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   194: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   197: astore          requestStartMessage
        //   199: aload_0         /* this */
        //   200: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   203: aload           requestStartMessage
        //   205: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   210: iload           logHeaders
        //   212: ifeq            762
        //   215: aload_3         /* request */
        //   216: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.headers:()Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
        //   219: astore          headers
        //   221: aload           requestBody
        //   223: ifnull          341
        //   226: aload           requestBody
        //   228: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentType:()Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;
        //   231: dup            
        //   232: ifnull          283
        //   235: astore          it
        //   237: iconst_0       
        //   238: istore          $i$a$-let-HttpLoggingInterceptor$intercept$1
        //   240: aload           headers
        //   242: ldc             "Content-Type"
        //   244: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.get:(Ljava/lang/String;)Ljava/lang/String;
        //   247: ifnonnull       279
        //   250: aload_0         /* this */
        //   251: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   254: new             Ljava/lang/StringBuilder;
        //   257: dup            
        //   258: invokespecial   java/lang/StringBuilder.<init>:()V
        //   261: ldc             "Content-Type: "
        //   263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   266: aload           it
        //   268: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   271: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   274: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   279: nop            
        //   280: goto            285
        //   283: pop            
        //   284: nop            
        //   285: aload           requestBody
        //   287: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentLength:()J
        //   290: ldc2_w          -1
        //   293: lcmp           
        //   294: ifeq            341
        //   297: aload           headers
        //   299: ldc_w           "Content-Length"
        //   302: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.get:(Ljava/lang/String;)Ljava/lang/String;
        //   305: ifnonnull       341
        //   308: aload_0         /* this */
        //   309: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   312: new             Ljava/lang/StringBuilder;
        //   315: dup            
        //   316: invokespecial   java/lang/StringBuilder.<init>:()V
        //   319: ldc_w           "Content-Length: "
        //   322: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   325: aload           requestBody
        //   327: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentLength:()J
        //   330: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   333: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   336: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   341: iconst_0       
        //   342: istore          i
        //   344: aload           headers
        //   346: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.size:()I
        //   349: istore          11
        //   351: iload           i
        //   353: iload           11
        //   355: if_icmpge       372
        //   358: aload_0         /* this */
        //   359: aload           headers
        //   361: iload           i
        //   363: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logHeader:(Lru/elementcraft/commons/__libraries__/okhttp3/Headers;I)V
        //   366: iinc            i, 1
        //   369: goto            351
        //   372: iload           logBody
        //   374: ifeq            382
        //   377: aload           requestBody
        //   379: ifnonnull       417
        //   382: aload_0         /* this */
        //   383: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   386: new             Ljava/lang/StringBuilder;
        //   389: dup            
        //   390: invokespecial   java/lang/StringBuilder.<init>:()V
        //   393: ldc_w           "--> END "
        //   396: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   399: aload_3         /* request */
        //   400: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   403: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   406: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   409: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   414: goto            762
        //   417: aload_0         /* this */
        //   418: aload_3         /* request */
        //   419: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.headers:()Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
        //   422: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.bodyHasUnknownEncoding:(Lru/elementcraft/commons/__libraries__/okhttp3/Headers;)Z
        //   425: ifeq            469
        //   428: aload_0         /* this */
        //   429: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   432: new             Ljava/lang/StringBuilder;
        //   435: dup            
        //   436: invokespecial   java/lang/StringBuilder.<init>:()V
        //   439: ldc_w           "--> END "
        //   442: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   445: aload_3         /* request */
        //   446: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   449: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   452: ldc_w           " (encoded body omitted)"
        //   455: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   458: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   461: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   466: goto            762
        //   469: aload           requestBody
        //   471: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.isDuplex:()Z
        //   474: ifeq            518
        //   477: aload_0         /* this */
        //   478: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   481: new             Ljava/lang/StringBuilder;
        //   484: dup            
        //   485: invokespecial   java/lang/StringBuilder.<init>:()V
        //   488: ldc_w           "--> END "
        //   491: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   494: aload_3         /* request */
        //   495: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   498: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   501: ldc_w           " (duplex request body omitted)"
        //   504: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   507: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   510: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   515: goto            762
        //   518: aload           requestBody
        //   520: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.isOneShot:()Z
        //   523: ifeq            567
        //   526: aload_0         /* this */
        //   527: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   530: new             Ljava/lang/StringBuilder;
        //   533: dup            
        //   534: invokespecial   java/lang/StringBuilder.<init>:()V
        //   537: ldc_w           "--> END "
        //   540: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   543: aload_3         /* request */
        //   544: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   547: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   550: ldc_w           " (one-shot body omitted)"
        //   553: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   556: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   559: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   564: goto            762
        //   567: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //   570: dup            
        //   571: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //   574: astore          buffer
        //   576: aload           requestBody
        //   578: aload           buffer
        //   580: checkcast       Lru/elementcraft/commons/__libraries__/okio/BufferedSink;
        //   583: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.writeTo:(Lru/elementcraft/commons/__libraries__/okio/BufferedSink;)V
        //   586: aload           requestBody
        //   588: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentType:()Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;
        //   591: astore          contentType
        //   593: aload           contentType
        //   595: dup            
        //   596: ifnull          609
        //   599: getstatic       java/nio/charset/StandardCharsets.UTF_8:Ljava/nio/charset/Charset;
        //   602: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/MediaType.charset:(Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;
        //   605: dup            
        //   606: ifnonnull       620
        //   609: pop            
        //   610: getstatic       java/nio/charset/StandardCharsets.UTF_8:Ljava/nio/charset/Charset;
        //   613: dup            
        //   614: ldc_w           "UTF_8"
        //   617: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   620: astore          charset
        //   622: aload_0         /* this */
        //   623: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   626: ldc             ""
        //   628: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   633: aload           buffer
        //   635: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/logging/Utf8Kt.isProbablyUtf8:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)Z
        //   638: ifeq            710
        //   641: aload_0         /* this */
        //   642: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   645: aload           buffer
        //   647: aload           charset
        //   649: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readString:(Ljava/nio/charset/Charset;)Ljava/lang/String;
        //   652: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   657: aload_0         /* this */
        //   658: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   661: new             Ljava/lang/StringBuilder;
        //   664: dup            
        //   665: invokespecial   java/lang/StringBuilder.<init>:()V
        //   668: ldc_w           "--> END "
        //   671: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   674: aload_3         /* request */
        //   675: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   678: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   681: ldc             " ("
        //   683: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   686: aload           requestBody
        //   688: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentLength:()J
        //   691: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   694: ldc             "-byte body)"
        //   696: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   699: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   702: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   707: goto            762
        //   710: aload_0         /* this */
        //   711: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   714: new             Ljava/lang/StringBuilder;
        //   717: dup            
        //   718: invokespecial   java/lang/StringBuilder.<init>:()V
        //   721: ldc_w           "--> END "
        //   724: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   727: aload_3         /* request */
        //   728: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.method:()Ljava/lang/String;
        //   731: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   734: ldc_w           " (binary "
        //   737: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   740: aload           requestBody
        //   742: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/RequestBody.contentLength:()J
        //   745: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   748: ldc_w           "-byte body omitted)"
        //   751: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   754: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   757: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   762: invokestatic    java/lang/System.nanoTime:()J
        //   765: lstore          startNs
        //   767: aconst_null    
        //   768: astore          response
        //   770: nop            
        //   771: aload_1         /* chain */
        //   772: aload_3         /* request */
        //   773: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain.proceed:(Lru/elementcraft/commons/__libraries__/okhttp3/Request;)Lru/elementcraft/commons/__libraries__/okhttp3/Response;
        //   778: astore          response
        //   780: goto            818
        //   783: astore          e
        //   785: aload_0         /* this */
        //   786: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   789: new             Ljava/lang/StringBuilder;
        //   792: dup            
        //   793: invokespecial   java/lang/StringBuilder.<init>:()V
        //   796: ldc_w           "<-- HTTP FAILED: "
        //   799: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   802: aload           e
        //   804: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   807: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   810: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //   815: aload           e
        //   817: athrow         
        //   818: getstatic       java/util/concurrent/TimeUnit.NANOSECONDS:Ljava/util/concurrent/TimeUnit;
        //   821: invokestatic    java/lang/System.nanoTime:()J
        //   824: lload           startNs
        //   826: lsub           
        //   827: invokevirtual   java/util/concurrent/TimeUnit.toMillis:(J)J
        //   830: lstore          tookMs
        //   832: aload           response
        //   834: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.body:()Lru/elementcraft/commons/__libraries__/okhttp3/ResponseBody;
        //   837: dup            
        //   838: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   841: astore          responseBody
        //   843: aload           responseBody
        //   845: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.contentLength:()J
        //   848: lstore          contentLength
        //   850: lload           contentLength
        //   852: ldc2_w          -1
        //   855: lcmp           
        //   856: ifeq            883
        //   859: new             Ljava/lang/StringBuilder;
        //   862: dup            
        //   863: invokespecial   java/lang/StringBuilder.<init>:()V
        //   866: lload           contentLength
        //   868: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //   871: ldc_w           "-byte"
        //   874: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   877: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   880: goto            886
        //   883: ldc_w           "unknown-length"
        //   886: astore          bodySize
        //   888: aload_0         /* this */
        //   889: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //   892: new             Ljava/lang/StringBuilder;
        //   895: dup            
        //   896: invokespecial   java/lang/StringBuilder.<init>:()V
        //   899: ldc_w           "<-- "
        //   902: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   905: aload           response
        //   907: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.code:()I
        //   910: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   913: aload           response
        //   915: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.message:()Ljava/lang/String;
        //   918: checkcast       Ljava/lang/CharSequence;
        //   921: invokeinterface java/lang/CharSequence.length:()I
        //   926: ifne            933
        //   929: iconst_1       
        //   930: goto            934
        //   933: iconst_0       
        //   934: ifeq            942
        //   937: ldc             ""
        //   939: goto            973
        //   942: bipush          32
        //   944: istore          18
        //   946: aload           response
        //   948: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.message:()Ljava/lang/String;
        //   951: astore          19
        //   953: new             Ljava/lang/StringBuilder;
        //   956: dup            
        //   957: invokespecial   java/lang/StringBuilder.<init>:()V
        //   960: iload           18
        //   962: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   965: aload           19
        //   967: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   970: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   973: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   976: bipush          32
        //   978: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   981: aload           response
        //   983: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.request:()Lru/elementcraft/commons/__libraries__/okhttp3/Request;
        //   986: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Request.url:()Lru/elementcraft/commons/__libraries__/okhttp3/HttpUrl;
        //   989: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   992: ldc             " ("
        //   994: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   997: lload           tookMs
        //   999: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1002: ldc_w           "ms"
        //  1005: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1008: iload           logHeaders
        //  1010: ifne            1043
        //  1013: new             Ljava/lang/StringBuilder;
        //  1016: dup            
        //  1017: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1020: ldc_w           ", "
        //  1023: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1026: aload           bodySize
        //  1028: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1031: ldc_w           " body"
        //  1034: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1037: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1040: goto            1045
        //  1043: ldc             ""
        //  1045: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1048: bipush          41
        //  1050: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  1053: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1056: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1061: iload           logHeaders
        //  1063: ifeq            1539
        //  1066: aload           response
        //  1068: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.headers:()Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
        //  1071: astore          headers
        //  1073: iconst_0       
        //  1074: istore          i
        //  1076: aload           headers
        //  1078: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.size:()I
        //  1081: istore          20
        //  1083: iload           i
        //  1085: iload           20
        //  1087: if_icmpge       1104
        //  1090: aload_0         /* this */
        //  1091: aload           headers
        //  1093: iload           i
        //  1095: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logHeader:(Lru/elementcraft/commons/__libraries__/okhttp3/Headers;I)V
        //  1098: iinc            i, 1
        //  1101: goto            1083
        //  1104: iload           logBody
        //  1106: ifeq            1117
        //  1109: aload           response
        //  1111: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/http/HttpHeaders.promisesBody:(Lru/elementcraft/commons/__libraries__/okhttp3/Response;)Z
        //  1114: ifne            1132
        //  1117: aload_0         /* this */
        //  1118: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1121: ldc_w           "<-- END HTTP"
        //  1124: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1129: goto            1539
        //  1132: aload_0         /* this */
        //  1133: aload           response
        //  1135: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Response.headers:()Lru/elementcraft/commons/__libraries__/okhttp3/Headers;
        //  1138: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.bodyHasUnknownEncoding:(Lru/elementcraft/commons/__libraries__/okhttp3/Headers;)Z
        //  1141: ifeq            1159
        //  1144: aload_0         /* this */
        //  1145: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1148: ldc_w           "<-- END HTTP (encoded body omitted)"
        //  1151: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1156: goto            1539
        //  1159: aload           responseBody
        //  1161: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.source:()Lru/elementcraft/commons/__libraries__/okio/BufferedSource;
        //  1164: astore          source
        //  1166: aload           source
        //  1168: ldc2_w          9223372036854775807
        //  1171: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.request:(J)Z
        //  1176: pop            
        //  1177: aconst_null    
        //  1178: astore          buffer
        //  1180: aload           source
        //  1182: invokeinterface ru/elementcraft/commons/__libraries__/okio/BufferedSource.getBuffer:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //  1187: astore          buffer
        //  1189: aconst_null    
        //  1190: astore          gzippedLength
        //  1192: ldc_w           "gzip"
        //  1195: aload           headers
        //  1197: ldc_w           "Content-Encoding"
        //  1200: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Headers.get:(Ljava/lang/String;)Ljava/lang/String;
        //  1203: iconst_1       
        //  1204: invokestatic    kotlin/text/StringsKt.equals:(Ljava/lang/String;Ljava/lang/String;Z)Z
        //  1207: ifeq            1309
        //  1210: aload           buffer
        //  1212: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //  1215: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1218: astore          gzippedLength
        //  1220: new             Lru/elementcraft/commons/__libraries__/okio/GzipSource;
        //  1223: dup            
        //  1224: aload           buffer
        //  1226: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.clone:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //  1229: checkcast       Lru/elementcraft/commons/__libraries__/okio/Source;
        //  1232: invokespecial   ru/elementcraft/commons/__libraries__/okio/GzipSource.<init>:(Lru/elementcraft/commons/__libraries__/okio/Source;)V
        //  1235: checkcast       Ljava/io/Closeable;
        //  1238: astore          22
        //  1240: aconst_null    
        //  1241: astore          23
        //  1243: nop            
        //  1244: aload           22
        //  1246: checkcast       Lru/elementcraft/commons/__libraries__/okio/GzipSource;
        //  1249: astore          gzippedResponseBody
        //  1251: iconst_0       
        //  1252: istore          $i$a$-use-HttpLoggingInterceptor$intercept$2
        //  1254: new             Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //  1257: dup            
        //  1258: invokespecial   ru/elementcraft/commons/__libraries__/okio/Buffer.<init>:()V
        //  1261: astore          buffer
        //  1263: aload           buffer
        //  1265: aload           gzippedResponseBody
        //  1267: checkcast       Lru/elementcraft/commons/__libraries__/okio/Source;
        //  1270: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.writeAll:(Lru/elementcraft/commons/__libraries__/okio/Source;)J
        //  1273: lstore          null
        //  1275: aload           22
        //  1277: aload           23
        //  1279: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //  1282: lload           24
        //  1284: goto            1308
        //  1287: astore          24
        //  1289: aload           24
        //  1291: astore          23
        //  1293: aload           24
        //  1295: athrow         
        //  1296: astore          24
        //  1298: aload           22
        //  1300: aload           23
        //  1302: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //  1305: aload           24
        //  1307: athrow         
        //  1308: pop2           
        //  1309: aload           responseBody
        //  1311: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ResponseBody.contentType:()Lru/elementcraft/commons/__libraries__/okhttp3/MediaType;
        //  1314: astore          contentType
        //  1316: aload           contentType
        //  1318: dup            
        //  1319: ifnull          1332
        //  1322: getstatic       java/nio/charset/StandardCharsets.UTF_8:Ljava/nio/charset/Charset;
        //  1325: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/MediaType.charset:(Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;
        //  1328: dup            
        //  1329: ifnonnull       1343
        //  1332: pop            
        //  1333: getstatic       java/nio/charset/StandardCharsets.UTF_8:Ljava/nio/charset/Charset;
        //  1336: dup            
        //  1337: ldc_w           "UTF_8"
        //  1340: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1343: astore          charset
        //  1345: aload           buffer
        //  1347: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/logging/Utf8Kt.isProbablyUtf8:(Lru/elementcraft/commons/__libraries__/okio/Buffer;)Z
        //  1350: ifne            1406
        //  1353: aload_0         /* this */
        //  1354: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1357: ldc             ""
        //  1359: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1364: aload_0         /* this */
        //  1365: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1368: new             Ljava/lang/StringBuilder;
        //  1371: dup            
        //  1372: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1375: ldc_w           "<-- END HTTP (binary "
        //  1378: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1381: aload           buffer
        //  1383: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //  1386: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1389: ldc_w           "-byte body omitted)"
        //  1392: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1395: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1398: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1403: aload           response
        //  1405: areturn        
        //  1406: lload           contentLength
        //  1408: lconst_0       
        //  1409: lcmp           
        //  1410: ifeq            1443
        //  1413: aload_0         /* this */
        //  1414: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1417: ldc             ""
        //  1419: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1424: aload_0         /* this */
        //  1425: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1428: aload           buffer
        //  1430: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.clone:()Lru/elementcraft/commons/__libraries__/okio/Buffer;
        //  1433: aload           charset
        //  1435: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.readString:(Ljava/nio/charset/Charset;)Ljava/lang/String;
        //  1438: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1443: aload           gzippedLength
        //  1445: ifnull          1501
        //  1448: aload_0         /* this */
        //  1449: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1452: new             Ljava/lang/StringBuilder;
        //  1455: dup            
        //  1456: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1459: ldc_w           "<-- END HTTP ("
        //  1462: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1465: aload           buffer
        //  1467: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //  1470: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1473: ldc_w           "-byte, "
        //  1476: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1479: aload           gzippedLength
        //  1481: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1484: ldc_w           "-gzipped-byte body)"
        //  1487: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1490: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1493: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1498: goto            1539
        //  1501: aload_0         /* this */
        //  1502: getfield        ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor.logger:Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;
        //  1505: new             Ljava/lang/StringBuilder;
        //  1508: dup            
        //  1509: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1512: ldc_w           "<-- END HTTP ("
        //  1515: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1518: aload           buffer
        //  1520: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Buffer.size:()J
        //  1523: invokevirtual   java/lang/StringBuilder.append:(J)Ljava/lang/StringBuilder;
        //  1526: ldc             "-byte body)"
        //  1528: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1531: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1534: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger.log:(Ljava/lang/String;)V
        //  1539: aload           response
        //  1541: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    StackMapTable: 00 31 FD 00 21 07 00 39 07 00 AB 0A 40 01 FC 00 0D 01 03 40 01 FF 00 4F 00 08 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 00 01 07 00 BB FF 00 01 00 08 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 00 02 07 00 BB 07 00 DE FC 00 34 07 00 DE FF 00 4F 00 0E 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 07 00 F7 00 00 07 00 FF 01 00 00 FF 00 03 00 0A 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 07 00 F7 00 01 07 00 FF 01 37 FD 00 09 01 01 14 09 22 33 30 30 FF 00 29 00 0C 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 07 00 F7 07 01 20 07 00 FF 00 01 07 00 04 4A 07 01 37 FC 00 59 07 01 37 FF 00 33 00 09 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 00 00 FF 00 14 00 0B 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 00 01 07 00 9E 22 FE 00 40 04 07 01 61 04 42 07 00 DE FF 00 2E 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 02 07 00 3B 07 00 BB FF 00 00 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 03 07 00 3B 07 00 BB 01 FF 00 07 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 02 07 00 3B 07 00 BB FF 00 1E 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 03 07 00 3B 07 00 BB 07 00 DE FF 00 45 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 02 07 00 3B 07 00 BB FF 00 01 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 03 07 00 3B 07 00 BB 07 00 DE FE 00 25 07 00 F7 01 01 14 0C 0E 1A FF 00 7F 00 15 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 07 00 F7 07 01 8F 07 01 20 07 01 A2 07 01 B2 05 00 01 07 00 A0 FF 00 08 00 15 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 07 00 F7 07 01 8F 07 01 20 07 01 A2 07 01 B2 07 00 A0 00 01 07 00 A0 FF 00 0B 00 17 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 07 00 F7 07 01 8F 07 01 20 07 01 A2 07 01 B2 05 04 01 00 01 04 FF 00 00 00 13 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 07 00 F7 07 01 8F 07 01 20 07 01 A2 00 00 FF 00 16 00 14 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 07 00 F7 07 01 8F 07 01 20 07 01 A2 07 00 FF 00 01 07 00 04 4A 07 01 37 FC 00 3E 07 01 37 24 39 FF 00 25 00 0F 07 00 02 07 00 36 07 00 39 07 00 AB 01 01 07 00 DB 07 00 D2 07 00 DE 04 07 01 4C 04 07 01 61 04 07 00 DE 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  770    780    783    818    Ljava/lang/Exception;
        //  1243   1275   1287   1296   Ljava/lang/Throwable;
        //  1243   1275   1296   1308   Any
        //  1287   1296   1296   1308   Any
        //  1296   1298   1296   1308   Any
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
    
    private final void logHeader(final Headers headers, final int i) {
        final String value = this.headersToRedact.contains(headers.name(i)) ? "\u2588\u2588" : headers.value(i);
        this.logger.log(headers.name(i) + ": " + value);
    }
    
    private final boolean bodyHasUnknownEncoding(final Headers headers) {
        final String value = headers.get("Content-Encoding");
        if (value == null) {
            return false;
        }
        final String contentEncoding = value;
        return !StringsKt__StringsJVMKt.equals(contentEncoding, "identity", true) && !StringsKt__StringsJVMKt.equals(contentEncoding, "gzip", true);
    }
    
    @JvmOverloads
    public HttpLoggingInterceptor() {
        this(null, 1, null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Level;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor" })
    public enum Level
    {
        NONE, 
        BASIC, 
        HEADERS, 
        BODY;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00e6\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "", "log", "", "message", "", "Companion", "okhttp-logging-interceptor" })
    public interface Logger
    {
        @NotNull
        public static final Companion Companion = Logger.Companion.$$INSTANCE;
        @JvmField
        @NotNull
        public static final Logger DEFAULT = new Companion.DefaultLogger();
        
        void log(@NotNull final String p0);
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger$Companion;", "", "()V", "DEFAULT", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "DefaultLogger", "okhttp-logging-interceptor" })
        public static final class Companion
        {
            static final /* synthetic */ Companion $$INSTANCE;
            
            private Companion() {
            }
            
            static {
                $$INSTANCE = new Companion();
            }
            
            @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger$Companion$DefaultLogger;", "Lru/elementcraft/commons/__libraries__/okhttp3/logging/HttpLoggingInterceptor$Logger;", "()V", "log", "", "message", "", "okhttp-logging-interceptor" })
            private static final class DefaultLogger implements Logger
            {
                public DefaultLogger() {
                }
                
                @Override
                public void log(@NotNull final String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    Platform.log$default(Platform.Companion.get(), message, 0, null, 6, null);
                }
            }
        }
    }
}

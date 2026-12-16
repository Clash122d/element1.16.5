// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

import java.util.concurrent.Executors;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.concurrent.TimeUnit;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.concurrent.ScheduledExecutorService;

public class Metrics$MetricsBase
{
    public static final String METRICS_VERSION = "2.2.1";
    private static final ScheduledExecutorService scheduler;
    private static final String REPORT_URL = "https://bStats.org/api/v2/data/%s";
    private final String platform;
    private final String serverUuid;
    private final int serviceId;
    private final Consumer appendPlatformDataConsumer;
    private final Consumer appendServiceDataConsumer;
    private final Consumer submitTaskConsumer;
    private final Supplier checkServiceEnabledSupplier;
    private final BiConsumer errorLogger;
    private final Consumer infoLogger;
    private final boolean logErrors;
    private final boolean logSentData;
    private final boolean logResponseStatusText;
    private final Set customCharts;
    private final boolean enabled;
    private static final long a;
    
    public Metrics$MetricsBase(final String platform, final String serverUuid, final int serviceId, final boolean enabled, final Consumer appendPlatformDataConsumer, final Consumer appendServiceDataConsumer, final Consumer submitTaskConsumer, final Supplier checkServiceEnabledSupplier, final BiConsumer errorLogger, final Consumer infoLogger, final boolean logErrors, final boolean logSentData, final boolean logResponseStatusText) {
        final long n = Metrics$MetricsBase.a ^ 0x51933F9F6C6FL ^ 0x372B49B33127L;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        this.customCharts = new HashSet();
        final int[] array = vulcan_N;
        Label_0165: {
            Metrics$MetricsBase metrics$MetricsBase = null;
            Label_0150: {
                try {
                    this.platform = platform;
                    this.serverUuid = serverUuid;
                    this.serviceId = serviceId;
                    this.enabled = enabled;
                    this.appendPlatformDataConsumer = appendPlatformDataConsumer;
                    this.appendServiceDataConsumer = appendServiceDataConsumer;
                    this.submitTaskConsumer = submitTaskConsumer;
                    this.checkServiceEnabledSupplier = checkServiceEnabledSupplier;
                    this.errorLogger = errorLogger;
                    this.infoLogger = infoLogger;
                    this.logErrors = logErrors;
                    this.logSentData = logSentData;
                    this.logResponseStatusText = logResponseStatusText;
                    metrics$MetricsBase = this;
                    if (array != null) {
                        break Label_0150;
                    }
                    final long n2 = n;
                    final int n3 = 1;
                    final Object[] array2 = new Object[n3];
                    final Long n4 = n2;
                    final int n5 = 0;
                    array2[n5] = n4;
                    this.Vulcan_V(array2);
                    final boolean b = enabled;
                    if (b) {
                        break Label_0150;
                    }
                    break Label_0165;
                }
                catch (final IllegalStateException ex) {
                    throw a(ex);
                }
                try {
                    final long n2 = n;
                    final int n3 = 1;
                    final Object[] array2 = new Object[n3];
                    final Long n4 = n2;
                    final int n5 = 0;
                    array2[n5] = n4;
                    this.Vulcan_V(array2);
                    final boolean b = enabled;
                    if (!b) {
                        break Label_0165;
                    }
                    metrics$MetricsBase = this;
                }
                catch (final IllegalStateException ex2) {
                    throw a(ex2);
                }
            }
            metrics$MetricsBase.Vulcan_Y(new Object[0]);
        }
        if (array != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    private static byte[] Vulcan_M(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_3       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_1       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:J
        //    22: lload_1        
        //    23: lxor           
        //    24: lstore_1       
        //    25: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    28: astore          4
        //    30: aload_3        
        //    31: ifnonnull       40
        //    34: aconst_null    
        //    35: areturn        
        //    36: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    39: athrow         
        //    40: new             Ljava/io/ByteArrayOutputStream;
        //    43: dup            
        //    44: invokespecial   java/io/ByteArrayOutputStream.<init>:()V
        //    47: astore          5
        //    49: new             Ljava/util/zip/GZIPOutputStream;
        //    52: dup            
        //    53: aload           5
        //    55: invokespecial   java/util/zip/GZIPOutputStream.<init>:(Ljava/io/OutputStream;)V
        //    58: astore          6
        //    60: aconst_null    
        //    61: astore          7
        //    63: aload           6
        //    65: aload_3        
        //    66: getstatic       java/nio/charset/StandardCharsets.UTF_8:Ljava/nio/charset/Charset;
        //    69: invokevirtual   java/lang/String.getBytes:(Ljava/nio/charset/Charset;)[B
        //    72: invokevirtual   java/util/zip/GZIPOutputStream.write:([B)V
        //    75: aload           6
        //    77: ifnull          196
        //    80: aload           7
        //    82: ifnull          113
        //    85: aload           6
        //    87: invokevirtual   java/util/zip/GZIPOutputStream.close:()V
        //    90: goto            196
        //    93: astore          8
        //    95: aload           7
        //    97: aload           8
        //    99: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   102: lload_1        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: ifle            118
        //   108: aload           4
        //   110: ifnull          196
        //   113: aload           6
        //   115: invokevirtual   java/util/zip/GZIPOutputStream.close:()V
        //   118: goto            196
        //   121: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   124: athrow         
        //   125: astore          8
        //   127: aload           8
        //   129: astore          7
        //   131: aload           8
        //   133: athrow         
        //   134: astore          9
        //   136: aload           6
        //   138: ifnull          193
        //   141: aload           7
        //   143: ifnull          181
        //   146: goto            153
        //   149: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   152: athrow         
        //   153: aload           6
        //   155: invokevirtual   java/util/zip/GZIPOutputStream.close:()V
        //   158: goto            193
        //   161: astore          10
        //   163: aload           7
        //   165: lload_1        
        //   166: lconst_0       
        //   167: lcmp           
        //   168: iflt            195
        //   171: aload           10
        //   173: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   176: aload           4
        //   178: ifnull          193
        //   181: aload           6
        //   183: invokevirtual   java/util/zip/GZIPOutputStream.close:()V
        //   186: goto            193
        //   189: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   192: athrow         
        //   193: aload           9
        //   195: athrow         
        //   196: aload           5
        //   198: invokevirtual   java/io/ByteArrayOutputStream.toByteArray:()[B
        //   201: areturn        
        //    StackMapTable: 00 10 FF 00 24 00 04 07 00 84 04 07 00 62 07 00 6A 00 01 07 00 7E 03 FF 00 34 00 07 07 00 84 04 07 00 62 07 00 6A 07 00 86 07 00 89 05 00 01 07 00 7E 13 04 42 07 00 7E 43 07 00 7E FF 00 08 00 07 07 00 84 04 07 00 62 07 00 6A 07 00 86 07 00 89 07 00 7E 00 01 07 00 7E FF 00 0E 00 09 07 00 84 04 07 00 62 07 00 6A 07 00 86 07 00 89 07 00 7E 00 07 00 7E 00 01 07 00 7E 03 47 07 00 7E 13 47 07 00 7E 03 41 07 00 7E FF 00 00 00 07 07 00 84 04 07 00 62 07 00 6A 07 00 86 07 00 89 05 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  30     36     36     40     Ljava/lang/Throwable;
        //  85     90     93     113    Ljava/lang/Throwable;
        //  63     75     125    134    Ljava/lang/Throwable;
        //  63     75     134    196    Any
        //  95     121    121    125    Ljava/lang/Throwable;
        //  153    158    161    181    Ljava/lang/Throwable;
        //  125    136    134    196    Any
        //  136    146    149    153    Ljava/lang/Throwable;
        //  163    186    189    193    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0195 (coming from #0168).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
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
    
    public void Vulcan_g(final Object[] array) {
        this.customCharts.add(array[0]);
    }
    
    private void Vulcan_Y(final Object[] array) {
        final Runnable runnable = this::lambda$startSubmitting$1;
        final long n = (long)(60000.0 * (3.0 + Math.random() * 3.0));
        final long n2 = (long)(60000.0 * (Math.random() * 30.0));
        Metrics$MetricsBase.scheduler.schedule(runnable, n, TimeUnit.MILLISECONDS);
        Metrics$MetricsBase.scheduler.scheduleAtFixedRate(runnable, n + n2, 1800000L, TimeUnit.MILLISECONDS);
    }
    
    private void Vulcan_t() {
        final long n = Metrics$MetricsBase.a ^ 0x4BF001F5E56BL;
        final long n2 = n ^ 0x2A2D15DF693L;
        final long n3 = n ^ 0x460E77572E8DL;
        final long l = n ^ 0x2C386B8595D3L;
        final long i = n ^ 0x4B68EEB1E5CFL;
        final long j = n ^ 0x7793689510FL;
        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder = new Metrics$JsonObjectBuilder();
        this.appendPlatformDataConsumer.accept(metrics$JsonObjectBuilder);
        final Metrics$JsonObjectBuilder metrics$JsonObjectBuilder2 = new Metrics$JsonObjectBuilder();
        this.appendServiceDataConsumer.accept(metrics$JsonObjectBuilder2);
        final Metrics$JsonObjectBuilder$JsonObject[] array = (Metrics$JsonObjectBuilder$JsonObject[])this.customCharts.stream().map(this::lambda$submitData$2).filter(Objects::nonNull).toArray(Metrics$MetricsBase::lambda$submitData$3);
        metrics$JsonObjectBuilder2.Vulcan_N(new Object[] { "id", this.serviceId, l });
        metrics$JsonObjectBuilder2.Vulcan_u(new Object[] { "customCharts", array, j });
        metrics$JsonObjectBuilder.Vulcan_w(new Object[] { "service", metrics$JsonObjectBuilder2.Vulcan_j(new Object[] { n3 }), i });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "serverUUID", this.serverUuid, n2 });
        metrics$JsonObjectBuilder.Vulcan_K(new Object[] { "metricsVersion", "2.2.1", n2 });
        Metrics$MetricsBase.scheduler.execute(this::lambda$submitData$4);
    }
    
    private void Vulcan_K(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lio/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          120075757743144
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       66
        //    45: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.logSentData:Z
        //    48: ifeq            97
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    57: athrow         
        //    58: aload_0        
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    65: athrow         
        //    66: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.infoLogger:Ljava/util/function/Consumer;
        //    69: new             Ljava/lang/StringBuilder;
        //    72: dup            
        //    73: invokespecial   java/lang/StringBuilder.<init>:()V
        //    76: ldc_w           "Sent bStats metrics data: "
        //    79: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    82: aload_2        
        //    83: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject.toString:()Ljava/lang/String;
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    92: invokeinterface java/util/function/Consumer.accept:(Ljava/lang/Object;)V
        //    97: ldc             "https://bStats.org/api/v2/data/%s"
        //    99: iconst_1       
        //   100: anewarray       Ljava/lang/Object;
        //   103: dup            
        //   104: iconst_0       
        //   105: aload_0        
        //   106: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.platform:Ljava/lang/String;
        //   109: aastore        
        //   110: invokestatic    java/lang/String.format:(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
        //   113: astore          8
        //   115: new             Ljava/net/URL;
        //   118: dup            
        //   119: aload           8
        //   121: invokespecial   java/net/URL.<init>:(Ljava/lang/String;)V
        //   124: invokevirtual   java/net/URL.openConnection:()Ljava/net/URLConnection;
        //   127: checkcast       Ljavax/net/ssl/HttpsURLConnection;
        //   130: astore          9
        //   132: aload_2        
        //   133: invokevirtual   io/github/repooper/packetevents/bstats/Metrics$JsonObjectBuilder$JsonObject.toString:()Ljava/lang/String;
        //   136: lload           5
        //   138: iconst_2       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x2         
        //   143: dup_x2         
        //   144: pop            
        //   145: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   148: iconst_1       
        //   149: swap           
        //   150: aastore        
        //   151: dup_x1         
        //   152: swap           
        //   153: iconst_0       
        //   154: swap           
        //   155: aastore        
        //   156: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.Vulcan_M:([Ljava/lang/Object;)[B
        //   159: astore          10
        //   161: aload           9
        //   163: ldc_w           "POST"
        //   166: invokevirtual   javax/net/ssl/HttpsURLConnection.setRequestMethod:(Ljava/lang/String;)V
        //   169: aload           9
        //   171: ldc_w           "Accept"
        //   174: ldc_w           "application/json"
        //   177: invokevirtual   javax/net/ssl/HttpsURLConnection.addRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   180: aload           9
        //   182: ldc_w           "Connection"
        //   185: ldc_w           "close"
        //   188: invokevirtual   javax/net/ssl/HttpsURLConnection.addRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   191: aload           9
        //   193: ldc_w           "Content-Encoding"
        //   196: ldc_w           "gzip"
        //   199: invokevirtual   javax/net/ssl/HttpsURLConnection.addRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   202: aload           9
        //   204: ldc_w           "Content-Length"
        //   207: aload           10
        //   209: arraylength    
        //   210: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   213: invokevirtual   javax/net/ssl/HttpsURLConnection.addRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   216: aload           9
        //   218: ldc_w           "Content-Type"
        //   221: ldc_w           "application/json"
        //   224: invokevirtual   javax/net/ssl/HttpsURLConnection.setRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   227: aload           9
        //   229: ldc_w           "User-Agent"
        //   232: ldc_w           "Metrics-Service/1"
        //   235: invokevirtual   javax/net/ssl/HttpsURLConnection.setRequestProperty:(Ljava/lang/String;Ljava/lang/String;)V
        //   238: aload           9
        //   240: iconst_1       
        //   241: invokevirtual   javax/net/ssl/HttpsURLConnection.setDoOutput:(Z)V
        //   244: new             Ljava/io/DataOutputStream;
        //   247: dup            
        //   248: aload           9
        //   250: invokevirtual   javax/net/ssl/HttpsURLConnection.getOutputStream:()Ljava/io/OutputStream;
        //   253: invokespecial   java/io/DataOutputStream.<init>:(Ljava/io/OutputStream;)V
        //   256: astore          11
        //   258: aconst_null    
        //   259: astore          12
        //   261: aload           11
        //   263: aload           10
        //   265: invokevirtual   java/io/DataOutputStream.write:([B)V
        //   268: aload           11
        //   270: ifnull          389
        //   273: aload           12
        //   275: ifnull          306
        //   278: aload           11
        //   280: invokevirtual   java/io/DataOutputStream.close:()V
        //   283: goto            389
        //   286: astore          13
        //   288: aload           12
        //   290: aload           13
        //   292: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   295: lload_3        
        //   296: lconst_0       
        //   297: lcmp           
        //   298: iflt            311
        //   301: aload           7
        //   303: ifnull          389
        //   306: aload           11
        //   308: invokevirtual   java/io/DataOutputStream.close:()V
        //   311: goto            389
        //   314: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   317: athrow         
        //   318: astore          13
        //   320: aload           13
        //   322: astore          12
        //   324: aload           13
        //   326: athrow         
        //   327: astore          14
        //   329: aload           11
        //   331: ifnull          386
        //   334: aload           12
        //   336: ifnull          374
        //   339: goto            346
        //   342: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   345: athrow         
        //   346: aload           11
        //   348: invokevirtual   java/io/DataOutputStream.close:()V
        //   351: goto            386
        //   354: astore          15
        //   356: aload           12
        //   358: lload_3        
        //   359: lconst_0       
        //   360: lcmp           
        //   361: ifle            388
        //   364: aload           15
        //   366: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   369: aload           7
        //   371: ifnull          386
        //   374: aload           11
        //   376: invokevirtual   java/io/DataOutputStream.close:()V
        //   379: goto            386
        //   382: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   385: athrow         
        //   386: aload           14
        //   388: athrow         
        //   389: new             Ljava/lang/StringBuilder;
        //   392: dup            
        //   393: invokespecial   java/lang/StringBuilder.<init>:()V
        //   396: astore          11
        //   398: new             Ljava/io/BufferedReader;
        //   401: dup            
        //   402: new             Ljava/io/InputStreamReader;
        //   405: dup            
        //   406: aload           9
        //   408: invokevirtual   javax/net/ssl/HttpsURLConnection.getInputStream:()Ljava/io/InputStream;
        //   411: invokespecial   java/io/InputStreamReader.<init>:(Ljava/io/InputStream;)V
        //   414: invokespecial   java/io/BufferedReader.<init>:(Ljava/io/Reader;)V
        //   417: astore          12
        //   419: aconst_null    
        //   420: astore          13
        //   422: aload           12
        //   424: invokevirtual   java/io/BufferedReader.readLine:()Ljava/lang/String;
        //   427: dup            
        //   428: astore          14
        //   430: ifnull          470
        //   433: aload           11
        //   435: aload           14
        //   437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   440: pop            
        //   441: lload_3        
        //   442: lconst_0       
        //   443: lcmp           
        //   444: ifle            586
        //   447: aload           7
        //   449: ifnonnull       586
        //   452: aload           7
        //   454: ifnull          422
        //   457: lload_3        
        //   458: lconst_0       
        //   459: lcmp           
        //   460: ifle            441
        //   463: goto            470
        //   466: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   469: athrow         
        //   470: aload           12
        //   472: ifnull          586
        //   475: aload           13
        //   477: ifnull          507
        //   480: goto            487
        //   483: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   486: athrow         
        //   487: aload           12
        //   489: invokevirtual   java/io/BufferedReader.close:()V
        //   492: goto            586
        //   495: astore          14
        //   497: aload           13
        //   499: aload           14
        //   501: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   504: goto            586
        //   507: aload           12
        //   509: invokevirtual   java/io/BufferedReader.close:()V
        //   512: goto            586
        //   515: astore          14
        //   517: aload           14
        //   519: astore          13
        //   521: aload           14
        //   523: athrow         
        //   524: astore          16
        //   526: aload           12
        //   528: ifnull          583
        //   531: aload           13
        //   533: ifnull          571
        //   536: goto            543
        //   539: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   542: athrow         
        //   543: aload           12
        //   545: invokevirtual   java/io/BufferedReader.close:()V
        //   548: goto            583
        //   551: astore          17
        //   553: aload           13
        //   555: lload_3        
        //   556: lconst_0       
        //   557: lcmp           
        //   558: iflt            585
        //   561: aload           17
        //   563: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   566: aload           7
        //   568: ifnull          583
        //   571: aload           12
        //   573: invokevirtual   java/io/BufferedReader.close:()V
        //   576: goto            583
        //   579: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   582: athrow         
        //   583: aload           16
        //   585: athrow         
        //   586: aload_0        
        //   587: aload           7
        //   589: ifnonnull       613
        //   592: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.logResponseStatusText:Z
        //   595: ifeq            642
        //   598: goto            605
        //   601: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   604: athrow         
        //   605: aload_0        
        //   606: goto            613
        //   609: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   612: athrow         
        //   613: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.infoLogger:Ljava/util/function/Consumer;
        //   616: new             Ljava/lang/StringBuilder;
        //   619: dup            
        //   620: invokespecial   java/lang/StringBuilder.<init>:()V
        //   623: ldc_w           "Sent data to bStats and received response: "
        //   626: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   629: aload           11
        //   631: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   634: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   637: invokeinterface java/util/function/Consumer.accept:(Ljava/lang/Object;)V
        //   642: return         
        //    StackMapTable: 00 2A FF 00 36 00 06 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 00 01 07 00 7E 03 43 07 00 7E 43 07 00 02 1E FF 00 BC 00 0B 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 9D 05 00 01 07 00 7E 13 04 42 07 00 7E 43 07 00 7E FF 00 08 00 0B 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 9D 07 00 7E 00 01 07 00 7E FF 00 0E 00 0D 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 9D 07 00 7E 00 07 00 7E 00 01 07 00 7E 03 47 07 00 7E 13 47 07 00 7E 03 41 07 00 7E FF 00 00 00 0B 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 9D 05 00 00 FF 00 20 00 0C 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 58 07 01 A8 05 00 00 FC 00 12 07 00 62 58 07 00 7E 03 4C 07 00 7E 03 47 07 00 7E 0B FF 00 07 00 0C 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 58 07 01 A8 05 00 01 07 00 7E FF 00 08 00 0C 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 58 07 01 A8 07 00 7E 00 01 07 00 7E FF 00 0E 00 0F 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 58 07 01 A8 07 00 7E 00 00 07 00 7E 00 01 07 00 7E 03 47 07 00 7E 13 47 07 00 7E 03 41 07 00 7E FF 00 00 00 0D 07 00 02 07 00 84 07 01 54 04 04 07 00 6A 07 00 62 07 01 73 07 01 A6 07 01 58 07 01 A8 05 07 01 BA 00 00 4E 07 00 7E 03 43 07 00 7E 43 07 00 02 1C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  45     59     62     66     Ljava/lang/Throwable;
        //  39     51     54     58     Ljava/lang/Throwable;
        //  278    283    286    306    Ljava/lang/Throwable;
        //  261    268    318    327    Ljava/lang/Throwable;
        //  261    268    327    389    Any
        //  288    314    314    318    Ljava/lang/Throwable;
        //  346    351    354    374    Ljava/lang/Throwable;
        //  318    329    327    389    Any
        //  433    457    466    470    Ljava/lang/Throwable;
        //  356    379    382    386    Ljava/lang/Throwable;
        //  329    339    342    346    Ljava/lang/Throwable;
        //  487    492    495    507    Ljava/lang/Throwable;
        //  422    470    515    524    Ljava/lang/Throwable;
        //  422    470    524    586    Any
        //  470    480    483    487    Ljava/lang/Throwable;
        //  543    548    551    571    Ljava/lang/Throwable;
        //  515    526    524    586    Any
        //  526    536    539    543    Ljava/lang/Throwable;
        //  553    576    579    583    Ljava/lang/Throwable;
        //  586    598    601    605    Ljava/lang/Throwable;
        //  592    606    609    613    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0388 (coming from #0361).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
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
    
    private void Vulcan_V(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    21: astore          4
        //    23: ldc_w           "bstats.relocatecheck"
        //    26: invokestatic    java/lang/System.getProperty:(Ljava/lang/String;)Ljava/lang/String;
        //    29: aload           4
        //    31: ifnonnull       150
        //    34: ifnull          78
        //    37: goto            44
        //    40: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    43: athrow         
        //    44: ldc_w           "bstats.relocatecheck"
        //    47: invokestatic    java/lang/System.getProperty:(Ljava/lang/String;)Ljava/lang/String;
        //    50: aload           4
        //    52: ifnonnull       150
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    61: athrow         
        //    62: ldc_w           "false"
        //    65: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    68: ifne            303
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    77: athrow         
        //    78: new             Ljava/lang/String;
        //    81: dup            
        //    82: bipush          10
        //    84: newarray        B
        //    86: dup            
        //    87: iconst_0       
        //    88: bipush          111
        //    90: bastore        
        //    91: dup            
        //    92: iconst_1       
        //    93: bipush          114
        //    95: bastore        
        //    96: dup            
        //    97: iconst_2       
        //    98: bipush          103
        //   100: bastore        
        //   101: dup            
        //   102: iconst_3       
        //   103: bipush          46
        //   105: bastore        
        //   106: dup            
        //   107: iconst_4       
        //   108: bipush          98
        //   110: bastore        
        //   111: dup            
        //   112: iconst_5       
        //   113: bipush          115
        //   115: bastore        
        //   116: dup            
        //   117: bipush          6
        //   119: bipush          116
        //   121: bastore        
        //   122: dup            
        //   123: bipush          7
        //   125: bipush          97
        //   127: bastore        
        //   128: dup            
        //   129: bipush          8
        //   131: bipush          116
        //   133: bastore        
        //   134: dup            
        //   135: bipush          9
        //   137: bipush          115
        //   139: bastore        
        //   140: invokespecial   java/lang/String.<init>:([B)V
        //   143: goto            150
        //   146: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   149: athrow         
        //   150: astore          5
        //   152: new             Ljava/lang/String;
        //   155: dup            
        //   156: bipush          12
        //   158: newarray        B
        //   160: dup            
        //   161: iconst_0       
        //   162: bipush          121
        //   164: bastore        
        //   165: dup            
        //   166: iconst_1       
        //   167: bipush          111
        //   169: bastore        
        //   170: dup            
        //   171: iconst_2       
        //   172: bipush          117
        //   174: bastore        
        //   175: dup            
        //   176: iconst_3       
        //   177: bipush          114
        //   179: bastore        
        //   180: dup            
        //   181: iconst_4       
        //   182: bipush          46
        //   184: bastore        
        //   185: dup            
        //   186: iconst_5       
        //   187: bipush          112
        //   189: bastore        
        //   190: dup            
        //   191: bipush          6
        //   193: bipush          97
        //   195: bastore        
        //   196: dup            
        //   197: bipush          7
        //   199: bipush          99
        //   201: bastore        
        //   202: dup            
        //   203: bipush          8
        //   205: bipush          107
        //   207: bastore        
        //   208: dup            
        //   209: bipush          9
        //   211: bipush          97
        //   213: bastore        
        //   214: dup            
        //   215: bipush          10
        //   217: bipush          103
        //   219: bastore        
        //   220: dup            
        //   221: bipush          11
        //   223: bipush          101
        //   225: bastore        
        //   226: invokespecial   java/lang/String.<init>:([B)V
        //   229: astore          6
        //   231: ldc             Lio/github/repooper/packetevents/bstats/Metrics$MetricsBase;.class
        //   233: invokevirtual   java/lang/Class.getPackage:()Ljava/lang/Package;
        //   236: invokevirtual   java/lang/Package.getName:()Ljava/lang/String;
        //   239: aload           5
        //   241: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   244: lload_2        
        //   245: lconst_0       
        //   246: lcmp           
        //   247: iflt            285
        //   250: aload           4
        //   252: ifnonnull       285
        //   255: ifne            288
        //   258: goto            265
        //   261: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   264: athrow         
        //   265: ldc             Lio/github/repooper/packetevents/bstats/Metrics$MetricsBase;.class
        //   267: invokevirtual   java/lang/Class.getPackage:()Ljava/lang/Package;
        //   270: invokevirtual   java/lang/Package.getName:()Ljava/lang/String;
        //   273: aload           6
        //   275: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   278: goto            285
        //   281: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   284: athrow         
        //   285: ifeq            303
        //   288: new             Ljava/lang/IllegalStateException;
        //   291: dup            
        //   292: ldc_w           "bStats Metrics class has not been relocated correctly!"
        //   295: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   298: athrow         
        //   299: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   302: athrow         
        //   303: return         
        //    StackMapTable: 00 0F FF 00 28 00 04 07 00 02 07 00 84 04 07 00 6A 00 01 07 00 28 03 4D 07 00 28 43 07 00 62 4B 07 00 28 03 F7 00 43 07 00 28 43 07 00 62 FF 00 6E 00 06 07 00 02 07 00 84 04 07 00 6A 07 00 62 07 00 62 00 01 07 00 28 03 4F 07 00 28 43 01 02 4A 07 00 28 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  23     37     40     44     Ljava/lang/IllegalStateException;
        //  34     55     58     62     Ljava/lang/IllegalStateException;
        //  44     71     74     78     Ljava/lang/IllegalStateException;
        //  62     143    146    150    Ljava/lang/IllegalStateException;
        //  231    258    261    265    Ljava/lang/IllegalStateException;
        //  255    278    281    285    Ljava/lang/IllegalStateException;
        //  285    299    299    303    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0044:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    private void lambda$submitData$4(final Metrics$JsonObjectBuilder$JsonObject metrics$JsonObjectBuilder$JsonObject) {
        final long l = Metrics$MetricsBase.a ^ 0x466FEBB257AEL ^ 0x23E5F6F4972DL;
        final int[] vulcan_N = Metrics$CustomChart.Vulcan_N();
        try {
            this.Vulcan_K(new Object[] { l, metrics$JsonObjectBuilder$JsonObject });
        }
        catch (final Exception ex) {
            Metrics$MetricsBase metrics$MetricsBase = null;
            Label_0071: {
                try {
                    metrics$MetricsBase = this;
                    if (vulcan_N != null) {
                        break Label_0071;
                    }
                    final boolean b = this.logErrors;
                    if (b) {
                        break Label_0071;
                    }
                    return;
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
                try {
                    final boolean b = this.logErrors;
                    if (!b) {
                        return;
                    }
                    metrics$MetricsBase = this;
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            metrics$MetricsBase.errorLogger.accept("Could not submit bStats metrics data", ex);
        }
    }
    
    private static Metrics$JsonObjectBuilder$JsonObject[] lambda$submitData$3(final int n) {
        return new Metrics$JsonObjectBuilder$JsonObject[n];
    }
    
    private Metrics$JsonObjectBuilder$JsonObject lambda$submitData$2(final Metrics$CustomChart metrics$CustomChart) {
        return metrics$CustomChart.Vulcan_j(new Object[] { this.errorLogger, this.logErrors, Metrics$MetricsBase.a ^ 0x632AA4AC4B78L ^ 0x2745F7601ABAL });
    }
    
    private void lambda$startSubmitting$1() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          137176121463595
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/bstats/Metrics$CustomChart.Vulcan_N:()[I
        //    11: astore_3       
        //    12: aload_3        
        //    13: ifnonnull       81
        //    16: aload_0        
        //    17: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.enabled:Z
        //    20: ifeq            66
        //    23: goto            30
        //    26: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    29: athrow         
        //    30: aload_0        
        //    31: aload_3        
        //    32: ifnonnull       83
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    41: athrow         
        //    42: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.checkServiceEnabledSupplier:Ljava/util/function/Supplier;
        //    45: invokeinterface java/util/function/Supplier.get:()Ljava/lang/Object;
        //    50: checkcast       Ljava/lang/Boolean;
        //    53: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    56: ifne            82
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    65: athrow         
        //    66: getstatic       io/github/repooper/packetevents/bstats/Metrics$MetricsBase.scheduler:Ljava/util/concurrent/ScheduledExecutorService;
        //    69: invokeinterface java/util/concurrent/ScheduledExecutorService.shutdown:()V
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    80: athrow         
        //    81: return         
        //    82: aload_0        
        //    83: aload_3        
        //    84: ifnonnull       134
        //    87: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.submitTaskConsumer:Ljava/util/function/Consumer;
        //    90: ifnull          126
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    99: athrow         
        //   100: aload_0        
        //   101: getfield        io/github/repooper/packetevents/bstats/Metrics$MetricsBase.submitTaskConsumer:Ljava/util/function/Consumer;
        //   104: aload_0        
        //   105: invokedynamic   BootstrapMethod #5, run:(Lio/github/repooper/packetevents/bstats/Metrics$MetricsBase;)Ljava/lang/Runnable;
        //   110: invokeinterface java/util/function/Consumer.accept:(Ljava/lang/Object;)V
        //   115: aload_3        
        //   116: ifnull          137
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   125: athrow         
        //   126: aload_0        
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/bstats/Metrics$MetricsBase.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   133: athrow         
        //   134: invokespecial   io/github/repooper/packetevents/bstats/Metrics$MetricsBase.Vulcan_t:()V
        //   137: return         
        //    StackMapTable: 00 11 FF 00 1A 00 03 07 00 02 04 07 00 6A 00 01 07 00 28 03 47 07 00 28 43 07 00 02 53 07 00 28 03 4A 07 00 28 03 00 40 07 00 02 4C 07 00 28 03 55 07 00 28 03 43 07 00 28 43 07 00 02 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  12     23     26     30     Ljava/lang/IllegalStateException;
        //  16     35     38     42     Ljava/lang/IllegalStateException;
        //  30     59     62     66     Ljava/lang/IllegalStateException;
        //  42     74     77     81     Ljava/lang/IllegalStateException;
        //  83     93     96     100    Ljava/lang/IllegalStateException;
        //  87     119    122    126    Ljava/lang/IllegalStateException;
        //  100    127    130    134    Ljava/lang/IllegalStateException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0030:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    private static Thread lambda$static$0(final Runnable task) {
        return new Thread(task, "bStats-Metrics");
    }
    
    static {
        a = Vulcan_a.a(-6736835432245657778L, -8556155395476898029L, MethodHandles.lookup().lookupClass()).a(17301036173695L);
        scheduler = Executors.newScheduledThreadPool(1, Metrics$MetricsBase::lambda$static$0);
    }
    
    private static Throwable a(final Throwable t) {
        return t;
    }
}

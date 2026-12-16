// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.AndroidLog;
import java.security.Security;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.BasicTrustRootIndex;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.TrustRootIndex;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.BasicCertificateChainCleaner;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.CertificateChainCleaner;
import java.util.logging.Level;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import java.util.Arrays;
import java.security.KeyStore;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLContext;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J-\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0011\u0010\u0010\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u00130\u0011H\u0016J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u000fJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J&\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\u001a2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010,\u001a\u00020\nH\u0016J\b\u0010-\u001a\u00020\u000fH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010.\u001a\u00020+H\u0016¨\u00060" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "", "()V", "afterHandshake", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "buildCertificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "buildTrustRootIndex", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/TrustRootIndex;", "configureTlsExtensions", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "connectSocket", "socket", "Ljava/net/Socket;", "address", "Ljava/net/InetSocketAddress;", "connectTimeout", "", "getPrefix", "getSelectedProtocol", "getStackTraceForCloseable", "closer", "isCleartextTrafficPermitted", "", "log", "message", "level", "t", "", "logCloseableLeak", "stackTrace", "newSSLContext", "Ljavax/net/ssl/SSLContext;", "newSslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "platformTrustManager", "toString", "sslSocketFactory", "Companion", "okhttp" })
public class Platform
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static volatile Platform platform;
    public static final int INFO = 4;
    public static final int WARN = 5;
    private static final Logger logger;
    
    @NotNull
    public final String getPrefix() {
        return "OkHttp";
    }
    
    @NotNull
    public SSLContext newSSLContext() {
        final SSLContext instance = SSLContext.getInstance("TLS");
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(\"TLS\")");
        return instance;
    }
    
    @NotNull
    public X509TrustManager platformTrustManager() {
        final TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        factory.init((KeyStore)null);
        final TrustManager[] trustManagers2 = factory.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers2);
        final TrustManager[] trustManagers = trustManagers2;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            final int n = 0;
            final StringBuilder append = new StringBuilder().append("Unexpected default trust managers: ");
            final String string = Arrays.toString(trustManagers);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            throw new IllegalStateException(append.append(string).toString().toString());
        }
        final TrustManager object = trustManagers[0];
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (X509TrustManager)object;
    }
    
    @Nullable
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        X509TrustManager x509TrustManager;
        try {
            final Class sslContextClass = Class.forName("sun.security.ssl.SSLContextImpl");
            Intrinsics.checkNotNullExpressionValue(sslContextClass, "sslContextClass");
            final Object fieldOrNull = Util.readFieldOrNull(sslSocketFactory, (Class<Object>)sslContextClass, "context");
            if (fieldOrNull == null) {
                return null;
            }
            final Object context = fieldOrNull;
            x509TrustManager = Util.readFieldOrNull(context, X509TrustManager.class, "trustManager");
        }
        catch (final ClassNotFoundException e) {
            x509TrustManager = null;
        }
        catch (final RuntimeException e2) {
            if (!Intrinsics.areEqual(e2.getClass().getName(), "java.lang.reflect.InaccessibleObjectException")) {
                throw e2;
            }
            x509TrustManager = null;
        }
        return x509TrustManager;
    }
    
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
    }
    
    public void afterHandshake(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
    }
    
    @Nullable
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return null;
    }
    
    public void connectSocket(@NotNull final Socket socket, @NotNull final InetSocketAddress address, final int connectTimeout) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        socket.connect(address, connectTimeout);
    }
    
    public void log(@NotNull final String message, final int level, @Nullable final Throwable t) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Level logLevel = (level == 5) ? Level.WARNING : Level.INFO;
        Platform.logger.log(logLevel, message, t);
    }
    
    public boolean isCleartextTrafficPermitted(@NotNull final String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return true;
    }
    
    @Nullable
    public Object getStackTraceForCloseable(@NotNull final String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        return Platform.logger.isLoggable(Level.FINE) ? new Throwable(closer) : null;
    }
    
    public void logCloseableLeak(@NotNull final String message, @Nullable final Object stackTrace) {
        Intrinsics.checkNotNullParameter(message, "message");
        String logMessage = message;
        if (stackTrace == null) {
            logMessage += " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        this.log(logMessage, 5, (Throwable)stackTrace);
    }
    
    @NotNull
    public CertificateChainCleaner buildCertificateChainCleaner(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        return new BasicCertificateChainCleaner(this.buildTrustRootIndex(trustManager));
    }
    
    @NotNull
    public TrustRootIndex buildTrustRootIndex(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        final X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "trustManager.acceptedIssuers");
        final X509Certificate[] original = acceptedIssuers;
        return new BasicTrustRootIndex((X509Certificate[])Arrays.copyOf(original, original.length));
    }
    
    @NotNull
    public SSLSocketFactory newSslSocketFactory(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            final SSLContext $this$newSslSocketFactory_u24lambda_u241 = this.newSSLContext();
            final int n = 0;
            $this$newSslSocketFactory_u24lambda_u241.init(null, new TrustManager[] { trustManager }, null);
            final SSLSocketFactory socketFactory = $this$newSslSocketFactory_u24lambda_u241.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n\u2026ll)\n      }.socketFactory");
            return socketFactory;
        }
        catch (final GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        final String simpleName = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        return simpleName;
    }
    
    @JvmStatic
    @NotNull
    public static final Platform get() {
        return Platform.Companion.get();
    }
    
    public static final /* synthetic */ Platform access$getPlatform$cp() {
        return Platform.platform;
    }
    
    public static final /* synthetic */ void access$setPlatform$cp(final Platform <set-?>) {
        Platform.platform = <set-?>;
    }
    
    static {
        Companion = new Companion(null);
        Platform.platform = Platform.Companion.findPlatform();
        logger = Logger.getLogger(OkHttpClient.class.getName());
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform$Companion;", "", "()V", "INFO", "", "WARN", "isAndroid", "", "()Z", "isBouncyCastlePreferred", "isConscryptPreferred", "isOpenJSSEPreferred", "logger", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "platform", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "alpnProtocolNames", "", "", "protocols", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "concatLengthPrefixed", "", "findAndroidPlatform", "findJvmPlatform", "findPlatform", "get", "resetForTests", "", "okhttp" })
    @SourceDebugExtension({ "SMAP\nPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.kt\nokhttp3/internal/platform/Platform$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n766#2:287\n857#2,2:288\n1549#2:290\n1620#2,3:291\n*S KotlinDebug\n*F\n+ 1 Platform.kt\nokhttp3/internal/platform/Platform$Companion\n*L\n193#1:287\n193#1:288,2\n193#1:290\n193#1:291,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final Platform get() {
            return Platform.access$getPlatform$cp();
        }
        
        public final void resetForTests(@NotNull final Platform platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Platform.access$setPlatform$cp(platform);
        }
        
        @NotNull
        public final List<String> alpnProtocolNames(@NotNull final List<? extends Protocol> protocols) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "protocols"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_1         /* protocols */
            //     7: checkcast       Ljava/lang/Iterable;
            //    10: astore_2        /* $this$filter$iv */
            //    11: iconst_0       
            //    12: istore_3        /* $i$f$filter */
            //    13: aload_2         /* $this$filter$iv */
            //    14: astore          4
            //    16: new             Ljava/util/ArrayList;
            //    19: dup            
            //    20: invokespecial   java/util/ArrayList.<init>:()V
            //    23: checkcast       Ljava/util/Collection;
            //    26: astore          destination$iv$iv
            //    28: iconst_0       
            //    29: istore          $i$f$filterTo
            //    31: aload           $this$filterTo$iv$iv
            //    33: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    38: astore          7
            //    40: aload           7
            //    42: invokeinterface java/util/Iterator.hasNext:()Z
            //    47: ifeq            98
            //    50: aload           7
            //    52: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    57: astore          element$iv$iv
            //    59: aload           element$iv$iv
            //    61: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;
            //    64: astore          it
            //    66: iconst_0       
            //    67: istore          $i$a$-filter-Platform$Companion$alpnProtocolNames$1
            //    69: aload           it
            //    71: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/Protocol.HTTP_1_0:Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;
            //    74: if_acmpeq       81
            //    77: iconst_1       
            //    78: goto            82
            //    81: iconst_0       
            //    82: ifeq            40
            //    85: aload           destination$iv$iv
            //    87: aload           element$iv$iv
            //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    94: pop            
            //    95: goto            40
            //    98: aload           destination$iv$iv
            //   100: checkcast       Ljava/util/List;
            //   103: nop            
            //   104: checkcast       Ljava/lang/Iterable;
            //   107: astore_2       
            //   108: nop            
            //   109: iconst_0       
            //   110: istore_3        /* $i$f$map */
            //   111: aload_2         /* $this$map$iv */
            //   112: astore          4
            //   114: new             Ljava/util/ArrayList;
            //   117: dup            
            //   118: aload_2         /* $this$map$iv */
            //   119: bipush          10
            //   121: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   124: invokespecial   java/util/ArrayList.<init>:(I)V
            //   127: checkcast       Ljava/util/Collection;
            //   130: astore          destination$iv$iv
            //   132: iconst_0       
            //   133: istore          $i$f$mapTo
            //   135: aload           $this$mapTo$iv$iv
            //   137: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   142: astore          7
            //   144: aload           7
            //   146: invokeinterface java/util/Iterator.hasNext:()Z
            //   151: ifeq            194
            //   154: aload           7
            //   156: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   161: astore          item$iv$iv
            //   163: aload           destination$iv$iv
            //   165: aload           item$iv$iv
            //   167: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;
            //   170: astore          9
            //   172: astore          11
            //   174: iconst_0       
            //   175: istore          $i$a$-map-Platform$Companion$alpnProtocolNames$2
            //   177: aload           it
            //   179: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Protocol.toString:()Ljava/lang/String;
            //   182: aload           11
            //   184: swap           
            //   185: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   190: pop            
            //   191: goto            144
            //   194: aload           destination$iv$iv
            //   196: checkcast       Ljava/util/List;
            //   199: nop            
            //   200: areturn        
            //    Signature:
            //  (Ljava/util/List<+Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;>;)Ljava/util/List<Ljava/lang/String;>;
            //    StackMapTable: 00 06 FF 00 28 00 08 07 00 02 07 00 76 07 00 6B 01 07 00 6B 07 00 70 01 07 00 78 00 00 FE 00 28 07 00 04 07 00 81 01 40 01 F8 00 0F 2D 31
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public final boolean isAndroid() {
            return Intrinsics.areEqual("Dalvik", System.getProperty("java.vm.name"));
        }
        
        private final boolean isConscryptPreferred() {
            final String preferredProvider = Security.getProviders()[0].getName();
            return Intrinsics.areEqual("Conscrypt", preferredProvider);
        }
        
        private final boolean isOpenJSSEPreferred() {
            final String preferredProvider = Security.getProviders()[0].getName();
            return Intrinsics.areEqual("OpenJSSE", preferredProvider);
        }
        
        private final boolean isBouncyCastlePreferred() {
            final String preferredProvider = Security.getProviders()[0].getName();
            return Intrinsics.areEqual("BC", preferredProvider);
        }
        
        private final Platform findPlatform() {
            return this.isAndroid() ? this.findAndroidPlatform() : this.findJvmPlatform();
        }
        
        private final Platform findAndroidPlatform() {
            AndroidLog.INSTANCE.enable();
            Platform platform;
            if ((platform = Android10Platform.Companion.buildIfSupported()) == null) {
                Intrinsics.checkNotNull(platform = AndroidPlatform.Companion.buildIfSupported());
            }
            return platform;
        }
        
        private final Platform findJvmPlatform() {
            if (this.isConscryptPreferred()) {
                final ConscryptPlatform conscrypt = ConscryptPlatform.Companion.buildIfSupported();
                if (conscrypt != null) {
                    return conscrypt;
                }
            }
            if (this.isBouncyCastlePreferred()) {
                final BouncyCastlePlatform bc = BouncyCastlePlatform.Companion.buildIfSupported();
                if (bc != null) {
                    return bc;
                }
            }
            if (this.isOpenJSSEPreferred()) {
                final OpenJSSEPlatform openJSSE = OpenJSSEPlatform.Companion.buildIfSupported();
                if (openJSSE != null) {
                    return openJSSE;
                }
            }
            final Jdk9Platform jdk9 = Jdk9Platform.Companion.buildIfSupported();
            if (jdk9 != null) {
                return jdk9;
            }
            final Platform jdkWithJettyBoot = Jdk8WithJettyBootPlatform.Companion.buildIfSupported();
            if (jdkWithJettyBoot != null) {
                return jdkWithJettyBoot;
            }
            return new Platform();
        }
        
        @NotNull
        public final byte[] concatLengthPrefixed(@NotNull final List<? extends Protocol> protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            final Buffer result = new Buffer();
            for (final String protocol : this.alpnProtocolNames(protocols)) {
                result.writeByte(protocol.length());
                result.writeUtf8(protocol);
            }
            return result.readByteArray();
        }
    }
}

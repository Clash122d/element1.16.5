// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import java.lang.reflect.InvocationTargetException;
import java.security.cert.TrustAnchor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.TrustRootIndex;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.CertificateChainCleaner;
import android.security.NetworkSecurityPolicy;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import java.io.IOException;
import android.os.Build;
import java.net.SocketAddress;
import kotlin.jvm.internal.Intrinsics;
import java.net.InetSocketAddress;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.CloseGuard;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.SocketAdapter;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.SuppressSignatureCheck;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J-\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0011\u0010\u0014\u001a\r\u0012\t\u0012\u00070\u0015¢\u0006\u0002\b\u00160\u0006H\u0016J \u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0013H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/AndroidPlatform;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "()V", "closeGuard", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard;", "socketAdapters", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "buildCertificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "buildTrustRootIndex", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/TrustRootIndex;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "connectSocket", "socket", "Ljava/net/Socket;", "address", "Ljava/net/InetSocketAddress;", "connectTimeout", "", "getSelectedProtocol", "getStackTraceForCloseable", "", "closer", "isCleartextTrafficPermitted", "", "logCloseableLeak", "message", "stackTrace", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "CustomTrustRootIndex", "okhttp" })
@SuppressSignatureCheck
@SourceDebugExtension({ "SMAP\nAndroidPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatform.kt\nokhttp3/internal/platform/AndroidPlatform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n766#2:164\n857#2,2:165\n1#3:167\n*S KotlinDebug\n*F\n+ 1 AndroidPlatform.kt\nokhttp3/internal/platform/AndroidPlatform\n*L\n52#1:164\n52#1:165,2\n*E\n" })
public final class AndroidPlatform extends Platform
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<SocketAdapter> socketAdapters;
    @NotNull
    private final CloseGuard closeGuard;
    private static final boolean isSupported;
    
    public AndroidPlatform() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform.<init>:()V
        //     4: aload_0         /* this */
        //     5: iconst_4       
        //     6: anewarray       Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;
        //     9: astore_1       
        //    10: aload_1        
        //    11: iconst_0       
        //    12: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter$Companion;
        //    15: aconst_null    
        //    16: iconst_1       
        //    17: aconst_null    
        //    18: invokestatic    ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter$Companion.buildIfSupported$default:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter$Companion;Ljava/lang/String;ILjava/lang/Object;)Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;
        //    21: aastore        
        //    22: aload_1        
        //    23: iconst_1       
        //    24: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    27: dup            
        //    28: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter$Companion;
        //    31: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter$Companion.getPlayProviderFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    34: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    37: aastore        
        //    38: aload_1        
        //    39: iconst_2       
        //    40: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    43: dup            
        //    44: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter$Companion;
        //    47: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter$Companion.getFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    50: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    53: aastore        
        //    54: aload_1        
        //    55: iconst_3       
        //    56: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    59: dup            
        //    60: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter$Companion;
        //    63: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter$Companion.getFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    66: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    69: aastore        
        //    70: aload_1        
        //    71: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:([Ljava/lang/Object;)Ljava/util/List;
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: astore_1       
        //    78: astore          10
        //    80: iconst_0       
        //    81: istore_2        /* $i$f$filter */
        //    82: aload_1         /* $this$filter$iv */
        //    83: astore_3       
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: invokespecial   java/util/ArrayList.<init>:()V
        //    91: checkcast       Ljava/util/Collection;
        //    94: astore          destination$iv$iv
        //    96: iconst_0       
        //    97: istore          $i$f$filterTo
        //    99: aload_3         /* $this$filterTo$iv$iv */
        //   100: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   105: astore          6
        //   107: aload           6
        //   109: invokeinterface java/util/Iterator.hasNext:()Z
        //   114: ifeq            159
        //   117: aload           6
        //   119: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   124: astore          element$iv$iv
        //   126: aload           element$iv$iv
        //   128: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;
        //   131: astore          it
        //   133: iconst_0       
        //   134: istore          $i$a$-filter-AndroidPlatform$socketAdapters$1
        //   136: aload           it
        //   138: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter.isSupported:()Z
        //   143: ifeq            107
        //   146: aload           destination$iv$iv
        //   148: aload           element$iv$iv
        //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   155: pop            
        //   156: goto            107
        //   159: aload           destination$iv$iv
        //   161: checkcast       Ljava/util/List;
        //   164: nop            
        //   165: aload           10
        //   167: swap           
        //   168: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/AndroidPlatform.socketAdapters:Ljava/util/List;
        //   171: aload_0         /* this */
        //   172: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard$Companion;
        //   175: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard$Companion.get:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard;
        //   178: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/AndroidPlatform.closeGuard:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard;
        //   181: return         
        //    StackMapTable: 00 02 FF 00 6B 00 0B 07 00 02 07 00 91 01 07 00 91 07 00 96 01 07 00 9C 00 00 00 07 00 02 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void connectSocket(@NotNull final Socket socket, @NotNull final InetSocketAddress address, final int connectTimeout) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        try {
            socket.connect(address, connectTimeout);
        }
        catch (final ClassCastException e) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e);
            }
            throw e;
        }
    }
    
    @Nullable
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        while (true) {
            for (final Object next : this.socketAdapters) {
                final SocketAdapter it = (SocketAdapter)next;
                final int n = 0;
                if (it.matchesSocketFactory(sslSocketFactory)) {
                    final SocketAdapter socketAdapter = (SocketAdapter)next;
                    final SocketAdapter socketAdapter2 = socketAdapter;
                    return (socketAdapter2 != null) ? socketAdapter2.trustManager(sslSocketFactory) : null;
                }
            }
            final SocketAdapter socketAdapter = null;
            continue;
        }
    }
    
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        while (true) {
            for (final Object next : this.socketAdapters) {
                final SocketAdapter it = (SocketAdapter)next;
                final int n = 0;
                if (it.matchesSocket(sslSocket)) {
                    final SocketAdapter socketAdapter = (SocketAdapter)next;
                    final SocketAdapter socketAdapter2 = socketAdapter;
                    if (socketAdapter2 != null) {
                        socketAdapter2.configureTlsExtensions(sslSocket, hostname, protocols);
                    }
                    return;
                }
            }
            final SocketAdapter socketAdapter = null;
            continue;
        }
    }
    
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        while (true) {
            for (final Object next : this.socketAdapters) {
                final SocketAdapter it = (SocketAdapter)next;
                final int n = 0;
                if (it.matchesSocket(sslSocket)) {
                    final SocketAdapter socketAdapter = (SocketAdapter)next;
                    final SocketAdapter socketAdapter2 = socketAdapter;
                    return (socketAdapter2 != null) ? socketAdapter2.getSelectedProtocol(sslSocket) : null;
                }
            }
            final SocketAdapter socketAdapter = null;
            continue;
        }
    }
    
    @Nullable
    @Override
    public Object getStackTraceForCloseable(@NotNull final String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        return this.closeGuard.createAndOpen(closer);
    }
    
    @Override
    public void logCloseableLeak(@NotNull final String message, @Nullable final Object stackTrace) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean reported = this.closeGuard.warnIfOpen(stackTrace);
        if (!reported) {
            Platform.log$default(this, message, 5, null, 4, null);
        }
    }
    
    @Override
    public boolean isCleartextTrafficPermitted(@NotNull final String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return (Build.VERSION.SDK_INT >= 24) ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname) : (Build.VERSION.SDK_INT < 23 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted());
    }
    
    @NotNull
    @Override
    public CertificateChainCleaner buildCertificateChainCleaner(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        final AndroidCertificateChainCleaner buildIfSupported = AndroidCertificateChainCleaner.Companion.buildIfSupported(trustManager);
        return (buildIfSupported != null) ? buildIfSupported : super.buildCertificateChainCleaner(trustManager);
    }
    
    @NotNull
    @Override
    public TrustRootIndex buildTrustRootIndex(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        TrustRootIndex buildTrustRootIndex;
        try {
            final Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method.setAccessible(true);
            Intrinsics.checkNotNullExpressionValue(method, "method");
            buildTrustRootIndex = new CustomTrustRootIndex(trustManager, method);
        }
        catch (final NoSuchMethodException e) {
            buildTrustRootIndex = super.buildTrustRootIndex(trustManager);
        }
        return buildTrustRootIndex;
    }
    
    public static final /* synthetic */ boolean access$isSupported$cp() {
        return AndroidPlatform.isSupported;
    }
    
    static {
        Companion = new Companion(null);
        boolean isSupported2;
        if (!Platform.Companion.isAndroid()) {
            isSupported2 = false;
        }
        else if (Build.VERSION.SDK_INT >= 30) {
            isSupported2 = false;
        }
        else {
            if (Build.VERSION.SDK_INT < 21) {
                final int n = 0;
                throw new IllegalStateException(("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT).toString());
            }
            isSupported2 = true;
        }
        isSupported = isSupported2;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003H\u00c2\u0003J\t\u0010\b\u001a\u00020\u0005H\u00c2\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/AndroidPlatform$CustomTrustRootIndex;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/TrustRootIndex;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "findByIssuerAndSignatureMethod", "Ljava/lang/reflect/Method;", "(Ljavax/net/ssl/X509TrustManager;Ljava/lang/reflect/Method;)V", "component1", "component2", "copy", "equals", "", "other", "", "findByIssuerAndSignature", "Ljava/security/cert/X509Certificate;", "cert", "hashCode", "", "toString", "", "okhttp" })
    public static final class CustomTrustRootIndex implements TrustRootIndex
    {
        @NotNull
        private final X509TrustManager trustManager;
        @NotNull
        private final Method findByIssuerAndSignatureMethod;
        
        public CustomTrustRootIndex(@NotNull final X509TrustManager trustManager, @NotNull final Method findByIssuerAndSignatureMethod) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            Intrinsics.checkNotNullParameter(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.trustManager = trustManager;
            this.findByIssuerAndSignatureMethod = findByIssuerAndSignatureMethod;
        }
        
        @Nullable
        @Override
        public X509Certificate findByIssuerAndSignature(@NotNull final X509Certificate cert) {
            Intrinsics.checkNotNullParameter(cert, "cert");
            X509Certificate trustedCert;
            try {
                final Object invoke = this.findByIssuerAndSignatureMethod.invoke(this.trustManager, cert);
                Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                final TrustAnchor trustAnchor = (TrustAnchor)invoke;
                trustedCert = trustAnchor.getTrustedCert();
            }
            catch (final IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            }
            catch (final InvocationTargetException _) {
                trustedCert = null;
            }
            return trustedCert;
        }
        
        private final X509TrustManager component1() {
            return this.trustManager;
        }
        
        private final Method component2() {
            return this.findByIssuerAndSignatureMethod;
        }
        
        @NotNull
        public final CustomTrustRootIndex copy(@NotNull final X509TrustManager trustManager, @NotNull final Method findByIssuerAndSignatureMethod) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            Intrinsics.checkNotNullParameter(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            return new CustomTrustRootIndex(trustManager, findByIssuerAndSignatureMethod);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.trustManager + ", findByIssuerAndSignatureMethod=" + this.findByIssuerAndSignatureMethod + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.trustManager.hashCode();
            result = result * 31 + this.findByIssuerAndSignatureMethod.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomTrustRootIndex)) {
                return false;
            }
            final CustomTrustRootIndex customTrustRootIndex = (CustomTrustRootIndex)other;
            return Intrinsics.areEqual(this.trustManager, customTrustRootIndex.trustManager) && Intrinsics.areEqual(this.findByIssuerAndSignatureMethod, customTrustRootIndex.findByIssuerAndSignatureMethod);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/AndroidPlatform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean isSupported() {
            return AndroidPlatform.access$isSupported$cp();
        }
        
        @Nullable
        public final Platform buildIfSupported() {
            return this.isSupported() ? ((Platform)new AndroidPlatform()) : null;
        }
    }
}

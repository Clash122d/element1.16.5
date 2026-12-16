// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.CertificateChainCleaner;
import android.annotation.SuppressLint;
import android.security.NetworkSecurityPolicy;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android.SocketAdapter;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.SuppressSignatureCheck;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Android10Platform;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "()V", "socketAdapters", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "buildCertificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getSelectedProtocol", "isCleartextTrafficPermitted", "", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp" })
@SuppressSignatureCheck
@SourceDebugExtension({ "SMAP\nAndroid10Platform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Android10Platform.kt\nokhttp3/internal/platform/Android10Platform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n766#2:73\n857#2,2:74\n1#3:76\n*S KotlinDebug\n*F\n+ 1 Android10Platform.kt\nokhttp3/internal/platform/Android10Platform\n*L\n43#1:73\n43#1:74,2\n*E\n" })
public final class Android10Platform extends Platform
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<SocketAdapter> socketAdapters;
    private static final boolean isSupported;
    
    public Android10Platform() {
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
        //    12: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/Android10SocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/Android10SocketAdapter$Companion;
        //    15: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/Android10SocketAdapter$Companion.buildIfSupported:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;
        //    18: aastore        
        //    19: aload_1        
        //    20: iconst_1       
        //    21: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    24: dup            
        //    25: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter$Companion;
        //    28: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter$Companion.getPlayProviderFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    31: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    34: aastore        
        //    35: aload_1        
        //    36: iconst_2       
        //    37: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    40: dup            
        //    41: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter$Companion;
        //    44: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/ConscryptSocketAdapter$Companion.getFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    47: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    50: aastore        
        //    51: aload_1        
        //    52: iconst_3       
        //    53: new             Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;
        //    56: dup            
        //    57: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter$Companion;
        //    60: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter$Companion.getFactory:()Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;
        //    63: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter.<init>:(Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V
        //    66: aastore        
        //    67: aload_1        
        //    68: invokestatic    kotlin/collections/CollectionsKt.listOfNotNull:([Ljava/lang/Object;)Ljava/util/List;
        //    71: checkcast       Ljava/lang/Iterable;
        //    74: astore_1       
        //    75: astore          10
        //    77: iconst_0       
        //    78: istore_2        /* $i$f$filter */
        //    79: aload_1         /* $this$filter$iv */
        //    80: astore_3       
        //    81: new             Ljava/util/ArrayList;
        //    84: dup            
        //    85: invokespecial   java/util/ArrayList.<init>:()V
        //    88: checkcast       Ljava/util/Collection;
        //    91: astore          destination$iv$iv
        //    93: iconst_0       
        //    94: istore          $i$f$filterTo
        //    96: aload_3         /* $this$filterTo$iv$iv */
        //    97: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   102: astore          6
        //   104: aload           6
        //   106: invokeinterface java/util/Iterator.hasNext:()Z
        //   111: ifeq            156
        //   114: aload           6
        //   116: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   121: astore          element$iv$iv
        //   123: aload           element$iv$iv
        //   125: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;
        //   128: astore          it
        //   130: iconst_0       
        //   131: istore          $i$a$-filter-Android10Platform$socketAdapters$1
        //   133: aload           it
        //   135: invokeinterface ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter.isSupported:()Z
        //   140: ifeq            104
        //   143: aload           destination$iv$iv
        //   145: aload           element$iv$iv
        //   147: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   152: pop            
        //   153: goto            104
        //   156: aload           destination$iv$iv
        //   158: checkcast       Ljava/util/List;
        //   161: nop            
        //   162: aload           10
        //   164: swap           
        //   165: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Android10Platform.socketAdapters:Ljava/util/List;
        //   168: return         
        //    StackMapTable: 00 02 FF 00 68 00 0B 07 00 02 07 00 7A 01 07 00 7A 07 00 7F 01 07 00 85 00 00 00 07 00 02 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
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
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<? extends Protocol> protocols) {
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
    
    @SuppressLint({ "NewApi" })
    @Override
    public boolean isCleartextTrafficPermitted(@NotNull final String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
    
    @NotNull
    @Override
    public CertificateChainCleaner buildCertificateChainCleaner(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        final AndroidCertificateChainCleaner buildIfSupported = AndroidCertificateChainCleaner.Companion.buildIfSupported(trustManager);
        return (buildIfSupported != null) ? buildIfSupported : super.buildCertificateChainCleaner(trustManager);
    }
    
    public static final /* synthetic */ boolean access$isSupported$cp() {
        return Android10Platform.isSupported;
    }
    
    static {
        Companion = new Companion(null);
        isSupported = (Platform.Companion.isAndroid() && Build.VERSION.SDK_INT >= 29);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Android10Platform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean isSupported() {
            return Android10Platform.access$isSupported$cp();
        }
        
        @Nullable
        public final Platform buildIfSupported() {
            return this.isSupported() ? ((Platform)new Android10Platform()) : null;
        }
    }
}

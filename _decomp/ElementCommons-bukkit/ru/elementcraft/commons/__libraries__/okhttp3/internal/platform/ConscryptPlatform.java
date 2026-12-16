// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import javax.net.ssl.SSLSocketFactory;
import org.conscrypt.ConscryptHostnameVerifier;
import javax.net.ssl.TrustManager;
import java.util.Arrays;
import java.security.KeyStore;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLContext;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.Conscrypt;
import java.security.Provider;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/ConscryptPlatform;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "()V", "provider", "Ljava/security/Provider;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "getSelectedProtocol", "newSSLContext", "Ljavax/net/ssl/SSLContext;", "newSslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "platformTrustManager", "sslSocketFactory", "Companion", "DisabledHostnameVerifier", "okhttp" })
@SourceDebugExtension({ "SMAP\nConscryptPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConscryptPlatform.kt\nokhttp3/internal/platform/ConscryptPlatform\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,141:1\n37#2,2:142\n*S KotlinDebug\n*F\n+ 1 ConscryptPlatform.kt\nokhttp3/internal/platform/ConscryptPlatform\n*L\n89#1:142,2\n*E\n" })
public final class ConscryptPlatform extends Platform
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Provider provider;
    private static final boolean isSupported;
    
    private ConscryptPlatform() {
        final Provider provider = Conscrypt.newProvider();
        Intrinsics.checkNotNullExpressionValue(provider, "newProvider()");
        this.provider = provider;
    }
    
    @NotNull
    @Override
    public SSLContext newSSLContext() {
        final SSLContext instance = SSLContext.getInstance("TLS", this.provider);
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(\"TLS\", provider)");
        return instance;
    }
    
    @NotNull
    @Override
    public X509TrustManager platformTrustManager() {
        final TrustManagerFactory $this$platformTrustManager_u24lambda_u240 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        final int n = 0;
        $this$platformTrustManager_u24lambda_u240.init((KeyStore)null);
        final TrustManager[] trustManagers2 = $this$platformTrustManager_u24lambda_u240.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers2);
        final TrustManager[] trustManagers = trustManagers2;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            final int n2 = 0;
            final StringBuilder append = new StringBuilder().append("Unexpected default trust managers: ");
            final String string = Arrays.toString(trustManagers);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            throw new IllegalStateException(append.append(string).toString().toString());
        }
        final TrustManager object = trustManagers[0];
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        final X509TrustManager x509TrustManager = (X509TrustManager)object;
        Conscrypt.setHostnameVerifier((TrustManager)x509TrustManager, (ConscryptHostnameVerifier)DisabledHostnameVerifier.INSTANCE);
        return x509TrustManager;
    }
    
    @Nullable
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return null;
    }
    
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (Conscrypt.isConscrypt(sslSocket)) {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            final List names = Platform.Companion.alpnProtocolNames(protocols);
            final Collection $this$toTypedArray$iv = names;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            Conscrypt.setApplicationProtocols(sslSocket, (String[])thisCollection$iv.toArray(new String[0]));
        }
        else {
            super.configureTlsExtensions(sslSocket, hostname, protocols);
        }
    }
    
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket) ? Conscrypt.getApplicationProtocol(sslSocket) : super.getSelectedProtocol(sslSocket);
    }
    
    @NotNull
    @Override
    public SSLSocketFactory newSslSocketFactory(@NotNull final X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        final SSLContext $this$newSslSocketFactory_u24lambda_u242 = this.newSSLContext();
        final int n = 0;
        $this$newSslSocketFactory_u24lambda_u242.init(null, new TrustManager[] { trustManager }, null);
        final SSLSocketFactory socketFactory = $this$newSslSocketFactory_u24lambda_u242.getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n\u2026null)\n    }.socketFactory");
        return socketFactory;
    }
    
    public static final /* synthetic */ boolean access$isSupported$cp() {
        return ConscryptPlatform.isSupported;
    }
    
    static {
        Companion = new Companion(null);
        boolean isSupported2;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, ConscryptPlatform.Companion.getClass().getClassLoader());
            isSupported2 = (Conscrypt.isAvailable() && ConscryptPlatform.Companion.atLeastVersion(2, 1, 0));
        }
        catch (final NoClassDefFoundError e) {
            isSupported2 = false;
        }
        catch (final ClassNotFoundException e2) {
            isSupported2 = false;
        }
        isSupported = isSupported2;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\u00020\u00042\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/ConscryptPlatform$DisabledHostnameVerifier;", "Lorg/conscrypt/ConscryptHostnameVerifier;", "()V", "verify", "", "certs", "", "Ljava/security/cert/X509Certificate;", "hostname", "", "session", "Ljavax/net/ssl/SSLSession;", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z", "okhttp" })
    public static final class DisabledHostnameVerifier implements ConscryptHostnameVerifier
    {
        @NotNull
        public static final DisabledHostnameVerifier INSTANCE;
        
        private DisabledHostnameVerifier() {
        }
        
        public final boolean verify(@Nullable final String hostname, @Nullable final SSLSession session) {
            return true;
        }
        
        public boolean verify(@Nullable final X509Certificate[] certs, @Nullable final String hostname, @Nullable final SSLSession session) {
            return true;
        }
        
        static {
            INSTANCE = new DisabledHostnameVerifier();
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/ConscryptPlatform$Companion;", "", "()V", "isSupported", "", "()Z", "atLeastVersion", "major", "", "minor", "patch", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/ConscryptPlatform;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean isSupported() {
            return ConscryptPlatform.access$isSupported$cp();
        }
        
        @Nullable
        public final ConscryptPlatform buildIfSupported() {
            return this.isSupported() ? new ConscryptPlatform(null) : null;
        }
        
        public final boolean atLeastVersion(final int major, final int minor, final int patch) {
            final Conscrypt.Version conscryptVersion = Conscrypt.version();
            if (conscryptVersion.major() != major) {
                return conscryptVersion.major() > major;
            }
            if (conscryptVersion.minor() != minor) {
                return conscryptVersion.minor() > minor;
            }
            return conscryptVersion.patch() >= patch;
        }
    }
}

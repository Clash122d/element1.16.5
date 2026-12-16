// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.BCSSLParameters;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.BCSSLSocket;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import java.util.Arrays;
import java.security.KeyStore;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLContext;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import java.security.Provider;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\fH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/BouncyCastlePlatform;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "()V", "provider", "Ljava/security/Provider;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "getSelectedProtocol", "newSSLContext", "Ljavax/net/ssl/SSLContext;", "platformTrustManager", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nBouncyCastlePlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BouncyCastlePlatform.kt\nokhttp3/internal/platform/BouncyCastlePlatform\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,97:1\n37#2,2:98\n*S KotlinDebug\n*F\n+ 1 BouncyCastlePlatform.kt\nokhttp3/internal/platform/BouncyCastlePlatform\n*L\n65#1:98,2\n*E\n" })
public final class BouncyCastlePlatform extends Platform
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Provider provider;
    private static final boolean isSupported;
    
    private BouncyCastlePlatform() {
        this.provider = (Provider)new BouncyCastleJsseProvider();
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
        final TrustManagerFactory factory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with BouncyCastle");
    }
    
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (sslSocket instanceof BCSSLSocket) {
            final BCSSLParameters sslParameters = ((BCSSLSocket)sslSocket).getParameters();
            final List names = Platform.Companion.alpnProtocolNames(protocols);
            final BCSSLParameters bcsslParameters = sslParameters;
            final Collection $this$toTypedArray$iv = names;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            bcsslParameters.setApplicationProtocols((String[])thisCollection$iv.toArray(new String[0]));
            ((BCSSLSocket)sslSocket).setParameters(sslParameters);
        }
        else {
            super.configureTlsExtensions(sslSocket, hostname, protocols);
        }
    }
    
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        String selectedProtocol;
        if (sslSocket instanceof BCSSLSocket) {
            final String applicationProtocol;
            final String protocol = applicationProtocol = ((BCSSLSocket)sslSocket).getApplicationProtocol();
            selectedProtocol = ((applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) ? null : protocol);
        }
        else {
            selectedProtocol = super.getSelectedProtocol(sslSocket);
        }
        return selectedProtocol;
    }
    
    public static final /* synthetic */ boolean access$isSupported$cp() {
        return BouncyCastlePlatform.isSupported;
    }
    
    static {
        Companion = new Companion(null);
        boolean isSupported2;
        try {
            Class.forName("ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, BouncyCastlePlatform.Companion.getClass().getClassLoader());
            isSupported2 = true;
        }
        catch (final ClassNotFoundException _) {
            isSupported2 = false;
        }
        isSupported = isSupported2;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/BouncyCastlePlatform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/BouncyCastlePlatform;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean isSupported() {
            return BouncyCastlePlatform.access$isSupported$cp();
        }
        
        @Nullable
        public final BouncyCastlePlatform buildIfSupported() {
            return this.isSupported() ? new BouncyCastlePlatform(null) : null;
        }
    }
}

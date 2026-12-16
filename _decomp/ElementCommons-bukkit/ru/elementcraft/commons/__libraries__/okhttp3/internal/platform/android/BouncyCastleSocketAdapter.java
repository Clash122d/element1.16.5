// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import kotlin.jvm.internal.DefaultConstructorMarker;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.BCSSLParameters;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.BouncyCastlePlatform;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jsse.BCSSLSocket;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "()V", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getSelectedProtocol", "isSupported", "", "matchesSocket", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nBouncyCastleSocketAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BouncyCastleSocketAdapter.kt\nokhttp3/internal/platform/android/BouncyCastleSocketAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,68:1\n37#2,2:69\n*S KotlinDebug\n*F\n+ 1 BouncyCastleSocketAdapter.kt\nokhttp3/internal/platform/android/BouncyCastleSocketAdapter\n*L\n53#1:69,2\n*E\n" })
public final class BouncyCastleSocketAdapter implements SocketAdapter
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final DeferredSocketAdapter.Factory factory;
    
    @Override
    public boolean matchesSocket(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return sslSocket instanceof BCSSLSocket;
    }
    
    @Override
    public boolean isSupported() {
        return BouncyCastlePlatform.Companion.isSupported();
    }
    
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        final BCSSLSocket s = (BCSSLSocket)sslSocket;
        final String applicationProtocol;
        final String protocol = applicationProtocol = s.getApplicationProtocol();
        return (applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) ? null : protocol;
    }
    
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<? extends Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (this.matchesSocket(sslSocket)) {
            final BCSSLSocket bcSocket = (BCSSLSocket)sslSocket;
            final BCSSLParameters parameters;
            final BCSSLParameters sslParameters = parameters = bcSocket.getParameters();
            final Collection $this$toTypedArray$iv = Platform.Companion.alpnProtocolNames(protocols);
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            parameters.setApplicationProtocols((String[])thisCollection$iv.toArray(new String[0]));
            bcSocket.setParameters(sslParameters);
        }
    }
    
    @Nullable
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        return DefaultImpls.trustManager(this, sslSocketFactory);
    }
    
    @Override
    public boolean matchesSocketFactory(@NotNull final SSLSocketFactory sslSocketFactory) {
        return DefaultImpls.matchesSocketFactory(this, sslSocketFactory);
    }
    
    public static final /* synthetic */ DeferredSocketAdapter.Factory access$getFactory$cp() {
        return BouncyCastleSocketAdapter.factory;
    }
    
    static {
        Companion = new Companion(null);
        factory = (DeferredSocketAdapter.Factory)new BouncyCastleSocketAdapter$Companion$factory.BouncyCastleSocketAdapter$Companion$factory$1();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/BouncyCastleSocketAdapter$Companion;", "", "()V", "factory", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "getFactory", "()Lokhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final DeferredSocketAdapter.Factory getFactory() {
            return BouncyCastleSocketAdapter.access$getFactory$cp();
        }
    }
}

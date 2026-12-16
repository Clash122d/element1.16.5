// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.SSLParameters;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import android.net.ssl.SSLSockets;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.SuppressSignatureCheck;
import android.annotation.SuppressLint;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017J\u0012\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/Android10SocketAdapter;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "()V", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getSelectedProtocol", "isSupported", "", "matchesSocket", "Companion", "okhttp" })
@SuppressLint({ "NewApi" })
@SuppressSignatureCheck
@SourceDebugExtension({ "SMAP\nAndroid10SocketAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Android10SocketAdapter.kt\nokhttp3/internal/platform/android/Android10SocketAdapter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,77:1\n37#2,2:78\n*S KotlinDebug\n*F\n+ 1 Android10SocketAdapter.kt\nokhttp3/internal/platform/android/Android10SocketAdapter\n*L\n60#1:78,2\n*E\n" })
public final class Android10SocketAdapter implements SocketAdapter
{
    @NotNull
    public static final Companion Companion;
    
    @Override
    public boolean matchesSocket(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sslSocket);
    }
    
    @Override
    public boolean isSupported() {
        return Android10SocketAdapter.Companion.isSupported();
    }
    
    @SuppressLint({ "NewApi" })
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        final String applicationProtocol;
        final String protocol = applicationProtocol = sslSocket.getApplicationProtocol();
        return (applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) ? null : protocol;
    }
    
    @SuppressLint({ "NewApi" })
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<? extends Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sslSocket, true);
            final SSLParameters sslParameters2;
            final SSLParameters sslParameters = sslParameters2 = sslSocket.getSSLParameters();
            final Collection $this$toTypedArray$iv = Platform.Companion.alpnProtocolNames(protocols);
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            sslParameters2.setApplicationProtocols(thisCollection$iv.toArray(new String[0]));
            sslSocket.setSSLParameters(sslParameters);
        }
        catch (final IllegalArgumentException iae) {
            throw new IOException("Android internal error", iae);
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
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/Android10SocketAdapter$Companion;", "", "()V", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "isSupported", "", "okhttp" })
    @SuppressSignatureCheck
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final SocketAdapter buildIfSupported() {
            return this.isSupported() ? ((SocketAdapter)new Android10SocketAdapter()) : null;
        }
        
        public final boolean isSupported() {
            return Platform.Companion.isAndroid() && Build.VERSION.SDK_INT >= 29;
        }
    }
}

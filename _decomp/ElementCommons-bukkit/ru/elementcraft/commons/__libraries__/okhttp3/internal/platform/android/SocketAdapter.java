// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.Nullable;
import javax.net.ssl.X509TrustManager;
import org.jetbrains.annotations.NotNull;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getSelectedProtocol", "isSupported", "", "matchesSocket", "matchesSocketFactory", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "okhttp" })
public interface SocketAdapter
{
    boolean isSupported();
    
    @Nullable
    X509TrustManager trustManager(@NotNull final SSLSocketFactory p0);
    
    boolean matchesSocket(@NotNull final SSLSocket p0);
    
    boolean matchesSocketFactory(@NotNull final SSLSocketFactory p0);
    
    void configureTlsExtensions(@NotNull final SSLSocket p0, @Nullable final String p1, @NotNull final List<? extends Protocol> p2);
    
    @Nullable
    String getSelectedProtocol(@NotNull final SSLSocket p0);
    
    @Metadata(mv = { 1, 8, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        @Nullable
        public static X509TrustManager trustManager(@NotNull final SocketAdapter $this, @NotNull final SSLSocketFactory sslSocketFactory) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            return null;
        }
        
        public static boolean matchesSocketFactory(@NotNull final SocketAdapter $this, @NotNull final SSLSocketFactory sslSocketFactory) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            return false;
        }
    }
}

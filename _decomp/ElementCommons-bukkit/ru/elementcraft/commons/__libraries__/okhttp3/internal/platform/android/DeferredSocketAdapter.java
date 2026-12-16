// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "socketAdapterFactory", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "(Lokhttp3/internal/platform/android/DeferredSocketAdapter$Factory;)V", "delegate", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "getDelegate", "getSelectedProtocol", "isSupported", "", "matchesSocket", "Factory", "okhttp" })
public final class DeferredSocketAdapter implements SocketAdapter
{
    @NotNull
    private final Factory socketAdapterFactory;
    @Nullable
    private SocketAdapter delegate;
    
    public DeferredSocketAdapter(@NotNull final Factory socketAdapterFactory) {
        Intrinsics.checkNotNullParameter(socketAdapterFactory, "socketAdapterFactory");
        this.socketAdapterFactory = socketAdapterFactory;
    }
    
    @Override
    public boolean isSupported() {
        return true;
    }
    
    @Override
    public boolean matchesSocket(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.socketAdapterFactory.matchesSocket(sslSocket);
    }
    
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<? extends Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        final SocketAdapter delegate = this.getDelegate(sslSocket);
        if (delegate != null) {
            delegate.configureTlsExtensions(sslSocket, hostname, protocols);
        }
    }
    
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        final SocketAdapter delegate = this.getDelegate(sslSocket);
        return (delegate != null) ? delegate.getSelectedProtocol(sslSocket) : null;
    }
    
    private final synchronized SocketAdapter getDelegate(final SSLSocket sslSocket) {
        if (this.delegate == null && this.socketAdapterFactory.matchesSocket(sslSocket)) {
            this.delegate = this.socketAdapterFactory.create(sslSocket);
        }
        return this.delegate;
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
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/DeferredSocketAdapter$Factory;", "", "create", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "matchesSocket", "", "okhttp" })
    public interface Factory
    {
        boolean matchesSocket(@NotNull final SSLSocket p0);
        
        @NotNull
        SocketAdapter create(@NotNull final SSLSocket p0);
    }
}

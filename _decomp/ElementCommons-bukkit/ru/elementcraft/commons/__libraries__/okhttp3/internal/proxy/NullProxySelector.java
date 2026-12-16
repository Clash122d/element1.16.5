// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.proxy;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.Proxy;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.net.URI;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.net.ProxySelector;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/proxy/NullProxySelector;", "Ljava/net/ProxySelector;", "()V", "connectFailed", "", "uri", "Ljava/net/URI;", "sa", "Ljava/net/SocketAddress;", "ioe", "Ljava/io/IOException;", "select", "", "Ljava/net/Proxy;", "okhttp" })
@SourceDebugExtension({ "SMAP\nNullProxySelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NullProxySelector.kt\nokhttp3/internal/proxy/NullProxySelector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n" })
public final class NullProxySelector extends ProxySelector
{
    @NotNull
    public static final NullProxySelector INSTANCE;
    
    private NullProxySelector() {
    }
    
    @NotNull
    @Override
    public List<Proxy> select(@Nullable final URI uri) {
        if (uri == null) {
            final int n = 0;
            throw new IllegalArgumentException("uri must not be null".toString());
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Proxy.NO_PROXY);
    }
    
    @Override
    public void connectFailed(@Nullable final URI uri, @Nullable final SocketAddress sa, @Nullable final IOException ioe) {
    }
    
    static {
        INSTANCE = new NullProxySelector();
    }
}

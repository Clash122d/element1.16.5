// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import javax.net.ssl.X509TrustManager;
import javax.net.ssl.SSLSocketFactory;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.SuppressSignatureCheck;
import javax.net.ssl.SSLParameters;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Protocol;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import javax.net.ssl.SSLSocket;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f0\nH\u0017J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0013" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Jdk9Platform;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Platform;", "()V", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lru/elementcraft/commons/__libraries__/okhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "getSelectedProtocol", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nJdk9Platform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Jdk9Platform.kt\nokhttp3/internal/platform/Jdk9Platform\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,89:1\n37#2,2:90\n*S KotlinDebug\n*F\n+ 1 Jdk9Platform.kt\nokhttp3/internal/platform/Jdk9Platform\n*L\n36#1:90,2\n*E\n" })
public class Jdk9Platform extends Platform
{
    @NotNull
    public static final Companion Companion;
    private static final boolean isAvailable;
    
    @SuppressSignatureCheck
    @Override
    public void configureTlsExtensions(@NotNull final SSLSocket sslSocket, @Nullable final String hostname, @NotNull final List<Protocol> protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        final SSLParameters sslParameters = sslSocket.getSSLParameters();
        final List names = Platform.Companion.alpnProtocolNames(protocols);
        final SSLParameters sslParameters2 = sslParameters;
        final Collection $this$toTypedArray$iv = names;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        sslParameters2.setApplicationProtocols(thisCollection$iv.toArray(new String[0]));
        sslSocket.setSSLParameters(sslParameters);
    }
    
    @SuppressSignatureCheck
    @Nullable
    @Override
    public String getSelectedProtocol(@NotNull final SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            final String applicationProtocol;
            final String protocol = applicationProtocol = sslSocket.getApplicationProtocol();
            return (applicationProtocol == null || Intrinsics.areEqual(applicationProtocol, "")) ? null : protocol;
        }
        catch (final UnsupportedOperationException e) {
            return null;
        }
    }
    
    @Nullable
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
    
    public static final /* synthetic */ boolean access$isAvailable$cp() {
        return Jdk9Platform.isAvailable;
    }
    
    static {
        Companion = new Companion(null);
        final String property;
        final String jdkVersion = property = System.getProperty("java.specification.version");
        final Integer majorVersion = (property != null) ? StringsKt__StringNumberConversionsKt.toIntOrNull(property) : null;
        boolean isAvailable2;
        if (majorVersion != null) {
            isAvailable2 = (majorVersion >= 9);
        }
        else {
            boolean b;
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", (Class<?>[])new Class[0]);
                b = true;
            }
            catch (final NoSuchMethodException nsme) {
                b = false;
            }
            isAvailable2 = b;
        }
        isAvailable = isAvailable2;
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Jdk9Platform$Companion;", "", "()V", "isAvailable", "", "()Z", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/Jdk9Platform;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean isAvailable() {
            return Jdk9Platform.access$isAvailable$cp();
        }
        
        @Nullable
        public final Jdk9Platform buildIfSupported() {
            return this.isAvailable() ? new Jdk9Platform() : null;
        }
    }
}

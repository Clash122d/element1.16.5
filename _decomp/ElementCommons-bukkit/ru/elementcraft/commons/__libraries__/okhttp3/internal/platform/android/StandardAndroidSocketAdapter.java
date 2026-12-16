// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00060\u0003\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u0012\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/AndroidSocketAdapter;", "sslSocketClass", "Ljava/lang/Class;", "Ljavax/net/ssl/SSLSocket;", "sslSocketFactoryClass", "Ljavax/net/ssl/SSLSocketFactory;", "paramClass", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V", "matchesSocketFactory", "", "sslSocketFactory", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "Companion", "okhttp" })
public final class StandardAndroidSocketAdapter extends AndroidSocketAdapter
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Class<? super SSLSocketFactory> sslSocketFactoryClass;
    @NotNull
    private final Class<?> paramClass;
    
    public StandardAndroidSocketAdapter(@NotNull final Class<? super SSLSocket> sslSocketClass, @NotNull final Class<? super SSLSocketFactory> sslSocketFactoryClass, @NotNull final Class<?> paramClass) {
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        Intrinsics.checkNotNullParameter(sslSocketFactoryClass, "sslSocketFactoryClass");
        Intrinsics.checkNotNullParameter(paramClass, "paramClass");
        super(sslSocketClass);
        this.sslSocketFactoryClass = sslSocketFactoryClass;
        this.paramClass = paramClass;
    }
    
    @Override
    public boolean matchesSocketFactory(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return this.sslSocketFactoryClass.isInstance(sslSocketFactory);
    }
    
    @Nullable
    @Override
    public X509TrustManager trustManager(@NotNull final SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        final Object fieldOrNull;
        final Object context = fieldOrNull = Util.readFieldOrNull(sslSocketFactory, this.paramClass, "sslParameters");
        Intrinsics.checkNotNull(fieldOrNull);
        final X509TrustManager x509TrustManager = Util.readFieldOrNull(fieldOrNull, X509TrustManager.class, "x509TrustManager");
        X509TrustManager x509TrustManager2;
        if ((x509TrustManager2 = x509TrustManager) == null) {
            x509TrustManager2 = Util.readFieldOrNull(context, X509TrustManager.class, "trustManager");
        }
        return x509TrustManager2;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/StandardAndroidSocketAdapter$Companion;", "", "()V", "buildIfSupported", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/SocketAdapter;", "packageName", "", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final SocketAdapter buildIfSupported(@NotNull final String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            SocketAdapter socketAdapter;
            try {
                final Class<?> forName = Class.forName(packageName + ".OpenSSLSocketImpl");
                Intrinsics.checkNotNull(forName, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                final Class sslSocketClass = forName;
                final Class<?> forName2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                Intrinsics.checkNotNull(forName2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                final Class sslSocketFactoryClass = forName2;
                final Class paramsClass = Class.forName(packageName + ".SSLParametersImpl");
                final Class sslSocketClass2 = sslSocketClass;
                final Class sslSocketFactoryClass2 = sslSocketFactoryClass;
                Intrinsics.checkNotNullExpressionValue(paramsClass, "paramsClass");
                socketAdapter = new StandardAndroidSocketAdapter(sslSocketClass2, sslSocketFactoryClass2, paramsClass);
            }
            catch (final Exception e) {
                Platform.Companion.get().log("unable to load android socket classes", 5, e);
                socketAdapter = null;
            }
            return socketAdapter;
        }
    }
}

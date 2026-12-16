// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0006R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "", "javaName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "-deprecated_javaName", "TLS_1_3", "TLS_1_2", "TLS_1_1", "TLS_1_0", "SSL_3_0", "Companion", "okhttp" })
public enum TlsVersion
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String javaName;
    
    TLS_1_3("TLSv1.3"), 
    TLS_1_2("TLSv1.2"), 
    TLS_1_1("TLSv1.1"), 
    TLS_1_0("TLSv1"), 
    SSL_3_0("SSLv3");
    
    private TlsVersion(final String javaName) {
        this.javaName = javaName;
    }
    
    @JvmName(name = "javaName")
    @NotNull
    public final String javaName() {
        return this.javaName;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "javaName", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_javaName")
    @NotNull
    @java.lang.Deprecated
    public final String -deprecated_javaName() {
        return this.javaName;
    }
    
    @JvmStatic
    @NotNull
    public static final TlsVersion forJavaName(@NotNull final String javaName) {
        return TlsVersion.Companion.forJavaName(javaName);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion$Companion;", "", "()V", "forJavaName", "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "javaName", "", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final TlsVersion forJavaName(@NotNull final String javaName) {
            Intrinsics.checkNotNullParameter(javaName, "javaName");
            switch (javaName) {
                case "SSLv3": {
                    return TlsVersion.SSL_3_0;
                }
                case "TLSv1": {
                    return TlsVersion.TLS_1_0;
                }
                case "TLSv1.3": {
                    return TlsVersion.TLS_1_3;
                }
                case "TLSv1.2": {
                    return TlsVersion.TLS_1_2;
                }
                case "TLSv1.1": {
                    return TlsVersion.TLS_1_1;
                }
                default:
                    break;
            }
            throw new IllegalArgumentException("Unexpected TLS version: " + javaName);
        }
    }
}

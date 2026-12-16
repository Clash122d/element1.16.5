// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.jvm.internal.Intrinsics;
import java.net.UnknownHostException;
import java.net.InetAddress;
import java.util.List;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "", "lookup", "", "Ljava/net/InetAddress;", "hostname", "", "Companion", "okhttp" })
public interface Dns
{
    @NotNull
    public static final Companion Companion = Dns.Companion.$$INSTANCE;
    @JvmField
    @NotNull
    public static final Dns SYSTEM = new Companion.DnsSystem();
    
    @NotNull
    List<InetAddress> lookup(@NotNull final String p0) throws UnknownHostException;
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Dns$Companion;", "", "()V", "SYSTEM", "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "DnsSystem", "okhttp" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Dns$Companion$DnsSystem;", "Lru/elementcraft/commons/__libraries__/okhttp3/Dns;", "()V", "lookup", "", "Ljava/net/InetAddress;", "hostname", "", "okhttp" })
        private static final class DnsSystem implements Dns
        {
            public DnsSystem() {
            }
            
            @NotNull
            @Override
            public List<InetAddress> lookup(@NotNull final String hostname) {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                try {
                    final InetAddress[] allByName = InetAddress.getAllByName(hostname);
                    Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(hostname)");
                    return ArraysKt___ArraysKt.toList(allByName);
                }
                catch (final NullPointerException e) {
                    final UnknownHostException $this$lookup_u24lambda_u240 = new UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
                    final int n = 0;
                    $this$lookup_u24lambda_u240.initCause(e);
                    throw $this$lookup_u24lambda_u240;
                }
            }
        }
    }
}

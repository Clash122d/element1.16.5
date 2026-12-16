// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.connection;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.http.RealInterceptorChain;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/connection/ConnectInterceptor;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "()V", "intercept", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "okhttp" })
public final class ConnectInterceptor implements Interceptor
{
    @NotNull
    public static final ConnectInterceptor INSTANCE;
    
    private ConnectInterceptor() {
    }
    
    @NotNull
    @Override
    public Response intercept(@NotNull final Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        final RealInterceptorChain realChain = (RealInterceptorChain)chain;
        final Exchange exchange = realChain.getCall$okhttp().initExchange$okhttp((RealInterceptorChain)chain);
        final RealInterceptorChain connectedChain = RealInterceptorChain.copy$okhttp$default(realChain, 0, exchange, null, 0, 0, 0, 61, null);
        return connectedChain.proceed(realChain.getRequest$okhttp());
    }
    
    static {
        INSTANCE = new ConnectInterceptor();
    }
}

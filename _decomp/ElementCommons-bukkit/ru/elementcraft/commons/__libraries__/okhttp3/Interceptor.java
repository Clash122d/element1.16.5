// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00e6\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0002\u0006\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "", "intercept", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "Chain", "Companion", "okhttp" })
public interface Interceptor
{
    @NotNull
    public static final Companion Companion = Interceptor.Companion.$$INSTANCE;
    
    @NotNull
    Response intercept(@NotNull final Chain p0) throws IOException;
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042#\b\u0004\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086\n\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Companion;", "", "()V", "invoke", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor;", "block", "Lkotlin/Function1;", "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "Lkotlin/ParameterName;", "name", "chain", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "okhttp" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        @NotNull
        public final Interceptor invoke(@NotNull final Function1<? super Chain, Response> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final int $i$f$invoke = 0;
            return (Interceptor)new Interceptor$Companion$invoke.Interceptor$Companion$invoke$1((Function1)block);
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0013\u001a\u00020\u0005H&¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Interceptor$Chain;", "", "call", "Lru/elementcraft/commons/__libraries__/okhttp3/Call;", "connectTimeoutMillis", "", "connection", "Lru/elementcraft/commons/__libraries__/okhttp3/Connection;", "proceed", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "request", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "readTimeoutMillis", "withConnectTimeout", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "withReadTimeout", "withWriteTimeout", "writeTimeoutMillis", "okhttp" })
    public interface Chain
    {
        @NotNull
        Request request();
        
        @NotNull
        Response proceed(@NotNull final Request p0) throws IOException;
        
        @Nullable
        Connection connection();
        
        @NotNull
        Call call();
        
        int connectTimeoutMillis();
        
        @NotNull
        Chain withConnectTimeout(final int p0, @NotNull final TimeUnit p1);
        
        int readTimeoutMillis();
        
        @NotNull
        Chain withReadTimeout(final int p0, @NotNull final TimeUnit p1);
        
        int writeTimeoutMillis();
        
        @NotNull
        Chain withWriteTimeout(final int p0, @NotNull final TimeUnit p1);
    }
}

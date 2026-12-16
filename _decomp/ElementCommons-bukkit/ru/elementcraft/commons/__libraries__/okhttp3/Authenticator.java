// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.authenticator.JavaNetAuthenticator;
import java.io.IOException;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00e6\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "", "authenticate", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "Companion", "okhttp" })
public interface Authenticator
{
    @NotNull
    public static final Companion Companion = Authenticator.Companion.$$INSTANCE;
    @JvmField
    @NotNull
    public static final Authenticator NONE = new Companion.AuthenticatorNone();
    @JvmField
    @NotNull
    public static final Authenticator JAVA_NET_AUTHENTICATOR = new JavaNetAuthenticator(null, 1, null);
    
    @Nullable
    Request authenticate(@Nullable final Route p0, @NotNull final Response p1) throws IOException;
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator$Companion;", "", "()V", "JAVA_NET_AUTHENTICATOR", "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "NONE", "AuthenticatorNone", "okhttp" })
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
        
        @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator$Companion$AuthenticatorNone;", "Lru/elementcraft/commons/__libraries__/okhttp3/Authenticator;", "()V", "authenticate", "Lru/elementcraft/commons/__libraries__/okhttp3/Request;", "route", "Lru/elementcraft/commons/__libraries__/okhttp3/Route;", "response", "Lru/elementcraft/commons/__libraries__/okhttp3/Response;", "okhttp" })
        private static final class AuthenticatorNone implements Authenticator
        {
            public AuthenticatorNone() {
            }
            
            @Nullable
            @Override
            public Request authenticate(@Nullable final Route route, @NotNull final Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return null;
            }
        }
    }
}

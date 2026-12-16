// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import java.nio.charset.StandardCharsets;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import kotlin.jvm.internal.Intrinsics;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Credentials;", "", "()V", "basic", "", "username", "password", "charset", "Ljava/nio/charset/Charset;", "okhttp" })
public final class Credentials
{
    @NotNull
    public static final Credentials INSTANCE;
    
    private Credentials() {
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String basic(@NotNull final String username, @NotNull final String password, @NotNull final Charset charset) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(charset, "charset");
        final String usernameAndPassword = username + ':' + password;
        final String encoded = ByteString.Companion.encodeString(usernameAndPassword, charset).base64();
        return "Basic " + encoded;
    }
    
    public static /* synthetic */ String basic$default(final String username, final String password, Charset charset, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            final Charset iso_8859_1 = StandardCharsets.ISO_8859_1;
            Intrinsics.checkNotNullExpressionValue(iso_8859_1, "ISO_8859_1");
            charset = iso_8859_1;
        }
        return basic(username, password, charset);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final String basic(@NotNull final String username, @NotNull final String password) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        return basic$default(username, password, null, 4, null);
    }
    
    static {
        INSTANCE = new Credentials();
    }
}

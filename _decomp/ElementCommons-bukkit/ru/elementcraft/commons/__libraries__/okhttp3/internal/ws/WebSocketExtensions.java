// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.ws;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import ru.elementcraft.commons.__libraries__.okhttp3.Headers;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003JN\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001J\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions;", "", "perMessageDeflate", "", "clientMaxWindowBits", "", "clientNoContextTakeover", "serverMaxWindowBits", "serverNoContextTakeover", "unknownValues", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V", "Ljava/lang/Integer;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)Lokhttp3/internal/ws/WebSocketExtensions;", "equals", "other", "hashCode", "noContextTakeover", "clientOriginated", "toString", "", "Companion", "okhttp" })
public final class WebSocketExtensions
{
    @NotNull
    public static final Companion Companion;
    @JvmField
    public final boolean perMessageDeflate;
    @JvmField
    @Nullable
    public final Integer clientMaxWindowBits;
    @JvmField
    public final boolean clientNoContextTakeover;
    @JvmField
    @Nullable
    public final Integer serverMaxWindowBits;
    @JvmField
    public final boolean serverNoContextTakeover;
    @JvmField
    public final boolean unknownValues;
    @NotNull
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";
    
    public WebSocketExtensions(final boolean perMessageDeflate, @Nullable final Integer clientMaxWindowBits, final boolean clientNoContextTakeover, @Nullable final Integer serverMaxWindowBits, final boolean serverNoContextTakeover, final boolean unknownValues) {
        this.perMessageDeflate = perMessageDeflate;
        this.clientMaxWindowBits = clientMaxWindowBits;
        this.clientNoContextTakeover = clientNoContextTakeover;
        this.serverMaxWindowBits = serverMaxWindowBits;
        this.serverNoContextTakeover = serverNoContextTakeover;
        this.unknownValues = unknownValues;
    }
    
    public final boolean noContextTakeover(final boolean clientOriginated) {
        return clientOriginated ? this.clientNoContextTakeover : this.serverNoContextTakeover;
    }
    
    public final boolean component1() {
        return this.perMessageDeflate;
    }
    
    @Nullable
    public final Integer component2() {
        return this.clientMaxWindowBits;
    }
    
    public final boolean component3() {
        return this.clientNoContextTakeover;
    }
    
    @Nullable
    public final Integer component4() {
        return this.serverMaxWindowBits;
    }
    
    public final boolean component5() {
        return this.serverNoContextTakeover;
    }
    
    public final boolean component6() {
        return this.unknownValues;
    }
    
    @NotNull
    public final WebSocketExtensions copy(final boolean perMessageDeflate, @Nullable final Integer clientMaxWindowBits, final boolean clientNoContextTakeover, @Nullable final Integer serverMaxWindowBits, final boolean serverNoContextTakeover, final boolean unknownValues) {
        return new WebSocketExtensions(perMessageDeflate, clientMaxWindowBits, clientNoContextTakeover, serverMaxWindowBits, serverNoContextTakeover, unknownValues);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }
    
    @Override
    public int hashCode() {
        int perMessageDeflate;
        if ((perMessageDeflate = (this.perMessageDeflate ? 1 : 0)) != 0) {
            perMessageDeflate = 1;
        }
        int result = perMessageDeflate;
        result = result * 31 + ((this.clientMaxWindowBits == null) ? 0 : this.clientMaxWindowBits.hashCode());
        final int n = result * 31;
        int clientNoContextTakeover;
        if ((clientNoContextTakeover = (this.clientNoContextTakeover ? 1 : 0)) != 0) {
            clientNoContextTakeover = 1;
        }
        result = n + clientNoContextTakeover;
        result = result * 31 + ((this.serverMaxWindowBits == null) ? 0 : this.serverMaxWindowBits.hashCode());
        final int n2 = result * 31;
        int serverNoContextTakeover;
        if ((serverNoContextTakeover = (this.serverNoContextTakeover ? 1 : 0)) != 0) {
            serverNoContextTakeover = 1;
        }
        result = n2 + serverNoContextTakeover;
        final int n3 = result * 31;
        int unknownValues;
        if ((unknownValues = (this.unknownValues ? 1 : 0)) != 0) {
            unknownValues = 1;
        }
        result = n3 + unknownValues;
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebSocketExtensions)) {
            return false;
        }
        final WebSocketExtensions webSocketExtensions = (WebSocketExtensions)other;
        return this.perMessageDeflate == webSocketExtensions.perMessageDeflate && Intrinsics.areEqual(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && Intrinsics.areEqual(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues;
    }
    
    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions$Companion;", "", "()V", "HEADER_WEB_SOCKET_EXTENSION", "", "parse", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/ws/WebSocketExtensions;", "responseHeaders", "Lru/elementcraft/commons/__libraries__/okhttp3/Headers;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final WebSocketExtensions parse(@NotNull final Headers responseHeaders) throws IOException {
            Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
            boolean compressionEnabled = false;
            Integer clientMaxWindowBits = null;
            boolean clientNoContextTakeover = false;
            Integer serverMaxWindowBits = null;
            boolean serverNoContextTakeover = false;
            boolean unexpectedValues = false;
            for (int i = 0; i < responseHeaders.size(); ++i) {
                if (StringsKt__StringsJVMKt.equals(responseHeaders.name(i), "Sec-WebSocket-Extensions", true)) {
                    final String header = responseHeaders.value(i);
                    int pos = 0;
                    while (pos < header.length()) {
                        final int extensionEnd = Util.delimiterOffset$default(header, ',', pos, 0, 4, null);
                        final int extensionTokenEnd = Util.delimiterOffset(header, ';', pos, extensionEnd);
                        final String extensionToken = Util.trimSubstring(header, pos, extensionTokenEnd);
                        pos = extensionTokenEnd + 1;
                        if (StringsKt__StringsJVMKt.equals(extensionToken, "permessage-deflate", true)) {
                            if (compressionEnabled) {
                                unexpectedValues = true;
                            }
                            compressionEnabled = true;
                            while (pos < extensionEnd) {
                                final int parameterEnd = Util.delimiterOffset(header, ';', pos, extensionEnd);
                                final int equals = Util.delimiterOffset(header, '=', pos, parameterEnd);
                                final String name = Util.trimSubstring(header, pos, equals);
                                final String value = (equals < parameterEnd) ? StringsKt__StringsKt.removeSurrounding(Util.trimSubstring(header, equals + 1, parameterEnd), "\"") : null;
                                pos = parameterEnd + 1;
                                if (StringsKt__StringsJVMKt.equals(name, "client_max_window_bits", true)) {
                                    if (clientMaxWindowBits != null) {
                                        unexpectedValues = true;
                                    }
                                    final String $this$toIntOrNull = value;
                                    clientMaxWindowBits = (($this$toIntOrNull != null) ? StringsKt__StringNumberConversionsKt.toIntOrNull($this$toIntOrNull) : null);
                                    if (clientMaxWindowBits != null) {
                                        continue;
                                    }
                                    unexpectedValues = true;
                                }
                                else if (StringsKt__StringsJVMKt.equals(name, "client_no_context_takeover", true)) {
                                    if (clientNoContextTakeover) {
                                        unexpectedValues = true;
                                    }
                                    if (value != null) {
                                        unexpectedValues = true;
                                    }
                                    clientNoContextTakeover = true;
                                }
                                else if (StringsKt__StringsJVMKt.equals(name, "server_max_window_bits", true)) {
                                    if (serverMaxWindowBits != null) {
                                        unexpectedValues = true;
                                    }
                                    final String $this$toIntOrNull2 = value;
                                    serverMaxWindowBits = (($this$toIntOrNull2 != null) ? StringsKt__StringNumberConversionsKt.toIntOrNull($this$toIntOrNull2) : null);
                                    if (serverMaxWindowBits != null) {
                                        continue;
                                    }
                                    unexpectedValues = true;
                                }
                                else if (StringsKt__StringsJVMKt.equals(name, "server_no_context_takeover", true)) {
                                    if (serverNoContextTakeover) {
                                        unexpectedValues = true;
                                    }
                                    if (value != null) {
                                        unexpectedValues = true;
                                    }
                                    serverNoContextTakeover = true;
                                }
                                else {
                                    unexpectedValues = true;
                                }
                            }
                        }
                        else {
                            unexpectedValues = true;
                        }
                    }
                }
            }
            return new WebSocketExtensions(compressionEnabled, clientMaxWindowBits, clientNoContextTakeover, serverMaxWindowBits, serverNoContextTakeover, unexpectedValues);
        }
    }
}

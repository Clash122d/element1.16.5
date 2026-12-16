// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/universal/util/UUIDUtils;", "", "<init>", "()V", "Companion", "universal" })
public final class UUIDUtils
{
    @NotNull
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0018
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/commons/universal/util/UUIDUtils$Companion;", "", "<init>", "()V", "getOfflineUUIDByPlayerName", "Ljava/util/UUID;", "userName", "", "universal" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final UUID getOfflineUUIDByPlayerName(@NotNull final String userName) {
            Intrinsics.checkNotNullParameter(userName, "userName");
            final String s = "OfflinePlayer:" + userName;
            final Charset utf_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(utf_8, "UTF_8");
            final byte[] bytes = s.getBytes(utf_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            final UUID nameUUIDFromBytes = UUID.nameUUIDFromBytes(bytes);
            Intrinsics.checkNotNullExpressionValue(nameUUIDFromBytes, "nameUUIDFromBytes(...)");
            return nameUUIDFromBytes;
        }
    }
}

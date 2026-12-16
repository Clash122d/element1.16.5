// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.util;

import java.io.IOException;
import com.mojang.util.UUIDTypeAdapter;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.io.FileNotFoundException;
import kotlin.io.CloseableKt;
import java.io.InputStreamReader;
import kotlin.text.Charsets;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParser;
import java.io.InputStream;
import java.net.URL;
import java.io.Closeable;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import kotlin.jvm.internal.SourceDebugExtension;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/util/MojangUtil;", "", "<init>", "()V", "Companion", "paper" })
public final class MojangUtil
{
    @NotNull
    public static final Companion Companion;
    private static final LoadingCache<UUID, String> textureCache;
    private static final LoadingCache<String, UUID> uuidCache;
    
    private MojangUtil() {
    }
    
    private static final String textureCache$lambda$0(final UUID it) {
        final Companion companion = MojangUtil.Companion;
        Intrinsics.checkNotNull(it);
        return companion.resolvePlayerTextureValue(it);
    }
    
    private static final String textureCache$lambda$1(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final UUID uuidCache$lambda$2(final String it) {
        final Companion companion = MojangUtil.Companion;
        Intrinsics.checkNotNull(it);
        return companion.resolvePlayerUuid(it);
    }
    
    private static final UUID uuidCache$lambda$3(final Function1 $tmp0, final Object p0) {
        return $tmp0.invoke(p0);
    }
    
    public static final /* synthetic */ LoadingCache access$getTextureCache$cp() {
        return MojangUtil.textureCache;
    }
    
    public static final /* synthetic */ LoadingCache access$getUuidCache$cp() {
        return MojangUtil.uuidCache;
    }
    
    static {
        Companion = new Companion(null);
        textureCache = Caffeine.newBuilder().expireAfterWrite(Duration.ofDays(1L)).build(MojangUtil::textureCache$lambda$1);
        uuidCache = Caffeine.newBuilder().expireAfterWrite(Duration.ofDays(1L)).build(MojangUtil::uuidCache$lambda$3);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000,
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u000b
                                                       \u0002\u0010\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010
                                                       \u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\bJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002RN\u0010\u0004\u001aB\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000RN\u0010	\u001aB\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007* \u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\b0\b\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0018""" }, d2 = { "Lru/elementcraft/commons/paper/util/MojangUtil$Companion;", "", "<init>", "()V", "textureCache", "Lru/elementcraft/commons/__libraries__/com/github/benmanes/caffeine/cache/LoadingCache;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "", "uuidCache", "fetchTextureValueFromOfflineUuid", "uuid", "fetchTextureValue", "playerNickname", "playerUUID", "fetchUuid", "resolvePlayerTextureValue", "playerUuid", "resolvePlayerUuid", "checkForError", "", "jsonObject", "Lru/elementcraft/commons/__libraries__/com/google/gson/JsonObject;", "MojangApiException", "paper" })
    @SourceDebugExtension({ """
                            SMAP
                            MojangUtil.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 MojangUtil.kt
                            ru/elementcraft/commons/paper/util/MojangUtil$Companion
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            *L
                            1#1,100:1
                            1#2:101
                            *E
                            """ })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final String fetchTextureValueFromOfflineUuid(@NotNull final UUID uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
            if (offlinePlayer != null) {
                final String name = offlinePlayer.getName();
                if (name != null) {
                    final String it = name;
                    final int n = 0;
                    return MojangUtil.Companion.fetchTextureValue(it);
                }
            }
            return null;
        }
        
        @Nullable
        public final String fetchTextureValue(@NotNull final String playerNickname) {
            Intrinsics.checkNotNullParameter(playerNickname, "playerNickname");
            final UUID fetchUuid = this.fetchUuid(playerNickname);
            String fetchTextureValue;
            if (fetchUuid != null) {
                final UUID it = fetchUuid;
                final int n = 0;
                fetchTextureValue = MojangUtil.Companion.fetchTextureValue(it);
            }
            else {
                fetchTextureValue = null;
            }
            return fetchTextureValue;
        }
        
        @Nullable
        public final String fetchTextureValue(@NotNull final UUID playerUUID) {
            Intrinsics.checkNotNullParameter(playerUUID, "playerUUID");
            return MojangUtil.access$getTextureCache$cp().get(playerUUID);
        }
        
        @Nullable
        public final UUID fetchUuid(@NotNull final String playerNickname) {
            Intrinsics.checkNotNullParameter(playerNickname, "playerNickname");
            return MojangUtil.access$getUuidCache$cp().get(playerNickname);
        }
        
        private final String resolvePlayerTextureValue(final UUID playerUuid) {
            final String url = "https://sessionserver.mojang.com/session/minecraft/profile/" + playerUuid + "?unsigned=true";
            try {
                final Closeable $this$closeFinally = new URL(url).openStream();
                Throwable cause = null;
                try {
                    final InputStream it = (InputStream)$this$closeFinally;
                    final int n = 0;
                    final JsonParser jsonParser = new JsonParser();
                    Intrinsics.checkNotNull(it);
                    final JsonObject json = jsonParser.parse(new InputStreamReader(it, Charsets.UTF_8)).getAsJsonObject();
                    final Companion companion = MojangUtil.Companion;
                    Intrinsics.checkNotNull(json);
                    companion.checkForError(json);
                    final JsonElement value = json.get("properties");
                    if (value != null) {
                        final JsonArray asJsonArray = value.getAsJsonArray();
                        if (asJsonArray != null) {
                            final JsonElement value2 = asJsonArray.get(0);
                            if (value2 != null) {
                                final JsonObject asJsonObject = value2.getAsJsonObject();
                                if (asJsonObject != null) {
                                    final JsonElement value3 = asJsonObject.get("value");
                                    if (value3 != null) {
                                        return value3.getAsString();
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
                catch (final Throwable t) {
                    cause = t;
                    throw t;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally, cause);
                }
            }
            catch (final Exception e) {
                if (e instanceof FileNotFoundException) {
                    return null;
                }
                final String message = e.getMessage();
                if (message != null && StringsKt__StringsKt.contains$default(message, "Server returned HTTP response code: 429", false, 2, null)) {
                    Thread.sleep(500L);
                    return this.resolvePlayerTextureValue(playerUuid);
                }
                throw e;
            }
        }
        
        private final UUID resolvePlayerUuid(final String playerNickname) {
            final long timestamp = System.currentTimeMillis() / 1000;
            final String url = "https://api.mojang.com/users/profiles/minecraft/" + playerNickname + "?at=" + timestamp;
            try {
                final Closeable $this$closeFinally = new URL(url).openStream();
                Throwable cause = null;
                try {
                    final InputStream stream = (InputStream)$this$closeFinally;
                    final int n = 0;
                    final JsonParser jsonParser = new JsonParser();
                    Intrinsics.checkNotNull(stream);
                    final JsonObject json = jsonParser.parse(new InputStreamReader(stream, Charsets.UTF_8)).getAsJsonObject();
                    final Companion companion = MojangUtil.Companion;
                    Intrinsics.checkNotNull(json);
                    companion.checkForError(json);
                    final JsonElement value = json.get("id");
                    if (value != null) {
                        final String asString = value.getAsString();
                        if (asString != null) {
                            final String it = asString;
                            final int n2 = 0;
                            return UUIDTypeAdapter.fromString(it);
                        }
                    }
                    return null;
                }
                catch (final Throwable t) {
                    cause = t;
                    throw t;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally, cause);
                }
            }
            catch (final Exception e) {
                if (e instanceof FileNotFoundException) {
                    return null;
                }
                final String message = e.getMessage();
                if (message != null && StringsKt__StringsKt.contains$default(message, "Server returned HTTP response code: 429", false, 2, null)) {
                    Thread.sleep(500L);
                    return this.resolvePlayerUuid(playerNickname);
                }
                throw e;
            }
        }
        
        private final void checkForError(final JsonObject jsonObject) {
            if (jsonObject.has("error")) {
                final JsonElement value = jsonObject.get("errorMessage");
                throw new MojangApiException((value != null) ? value.getAsString() : null);
            }
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                           \u0000\u0012
                                                           \u0002\u0018\u0002
                                                           \u0002\u0018\u0002
                                                           \u0000
                                                           \u0002\u0010\u000e
                                                           \u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/util/MojangUtil$Companion$MojangApiException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "paper" })
        public static final class MojangApiException extends IOException
        {
            public MojangApiException(@Nullable final String message) {
                super(message);
            }
        }
    }
}

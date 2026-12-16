// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.functions.Function1;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.KClasses;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\u0010\u000fJu\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\u0010\u001cJ'\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\b\b\u0000\u0010\u001e*\u00020\u00012\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u001e0\u000e¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R!\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006#" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "", "isRegularFile", "", "isDirectory", "symlinkTarget", "Lru/elementcraft/commons/__libraries__/okio/Path;", "size", "", "createdAtMillis", "lastModifiedAtMillis", "lastAccessedAtMillis", "extras", "", "Lkotlin/reflect/KClass;", "(ZZLokio/Path;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)V", "getCreatedAtMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExtras", "()Ljava/util/Map;", "()Z", "getLastAccessedAtMillis", "getLastModifiedAtMillis", "getSize", "getSymlinkTarget", "()Lokio/Path;", "copy", "(ZZLokio/Path;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)Lokio/FileMetadata;", "extra", "T", "type", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toString", "", "ru.elementcraft.commons.__libraries__.okio" })
public final class FileMetadata
{
    private final boolean isRegularFile;
    private final boolean isDirectory;
    @Nullable
    private final Path symlinkTarget;
    @Nullable
    private final Long size;
    @Nullable
    private final Long createdAtMillis;
    @Nullable
    private final Long lastModifiedAtMillis;
    @Nullable
    private final Long lastAccessedAtMillis;
    @NotNull
    private final Map<KClass<?>, Object> extras;
    
    public FileMetadata(final boolean isRegularFile, final boolean isDirectory, @Nullable final Path symlinkTarget, @Nullable final Long size, @Nullable final Long createdAtMillis, @Nullable final Long lastModifiedAtMillis, @Nullable final Long lastAccessedAtMillis, @NotNull final Map<KClass<?>, ?> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.isRegularFile = isRegularFile;
        this.isDirectory = isDirectory;
        this.symlinkTarget = symlinkTarget;
        this.size = size;
        this.createdAtMillis = createdAtMillis;
        this.lastModifiedAtMillis = lastModifiedAtMillis;
        this.lastAccessedAtMillis = lastAccessedAtMillis;
        this.extras = MapsKt__MapsKt.toMap((Map<? extends KClass<?>, ?>)extras);
    }
    
    public final boolean isRegularFile() {
        return this.isRegularFile;
    }
    
    public final boolean isDirectory() {
        return this.isDirectory;
    }
    
    @Nullable
    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }
    
    @Nullable
    public final Long getSize() {
        return this.size;
    }
    
    @Nullable
    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }
    
    @Nullable
    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }
    
    @Nullable
    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }
    
    @NotNull
    public final Map<KClass<?>, Object> getExtras() {
        return this.extras;
    }
    
    @Nullable
    public final <T> T extra(@NotNull final KClass<? extends T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final Object value2 = this.extras.get(type);
        if (value2 == null) {
            return null;
        }
        final Object value = value2;
        return KClasses.cast((KClass<T>)type, value);
    }
    
    @NotNull
    public final FileMetadata copy(final boolean isRegularFile, final boolean isDirectory, @Nullable final Path symlinkTarget, @Nullable final Long size, @Nullable final Long createdAtMillis, @Nullable final Long lastModifiedAtMillis, @Nullable final Long lastAccessedAtMillis, @NotNull final Map<KClass<?>, ?> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new FileMetadata(isRegularFile, isDirectory, symlinkTarget, size, createdAtMillis, lastModifiedAtMillis, lastAccessedAtMillis, extras);
    }
    
    @NotNull
    @Override
    public String toString() {
        final List fields = new ArrayList();
        if (this.isRegularFile) {
            fields.add("isRegularFile");
        }
        if (this.isDirectory) {
            fields.add("isDirectory");
        }
        if (this.size != null) {
            fields.add("byteCount=" + this.size);
        }
        if (this.createdAtMillis != null) {
            fields.add("createdAt=" + this.createdAtMillis);
        }
        if (this.lastModifiedAtMillis != null) {
            fields.add("lastModifiedAt=" + this.lastModifiedAtMillis);
        }
        if (this.lastAccessedAtMillis != null) {
            fields.add("lastAccessedAt=" + this.lastAccessedAtMillis);
        }
        if (!this.extras.isEmpty()) {
            fields.add("extras=" + this.extras);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(fields, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }
    
    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }
}

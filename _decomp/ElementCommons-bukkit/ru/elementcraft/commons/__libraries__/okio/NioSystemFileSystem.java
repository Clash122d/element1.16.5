// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/NioSystemFileSystem;", "Lru/elementcraft/commons/__libraries__/okio/JvmSystemFileSystem;", "()V", "atomicMove", "", "source", "Lru/elementcraft/commons/__libraries__/okio/Path;", "target", "createSymlink", "metadataOrNull", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "nioPath", "Ljava/nio/file/Path;", "path", "toString", "", "zeroToNull", "", "Ljava/nio/file/attribute/FileTime;", "(Ljava/nio/file/attribute/FileTime;)Ljava/lang/Long;", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nNioSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NioSystemFileSystem.kt\nokio/NioSystemFileSystem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n" })
public class NioSystemFileSystem extends JvmSystemFileSystem
{
    @Nullable
    @Override
    public FileMetadata metadataOrNull(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.metadataOrNull(path.toNioPath());
    }
    
    @Nullable
    protected final FileMetadata metadataOrNull(@NotNull final java.nio.file.Path nioPath) {
        Intrinsics.checkNotNullParameter(nioPath, "nioPath");
        BasicFileAttributes attributes2;
        try {
            attributes2 = Files.readAttributes(nioPath, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
        }
        catch (final NoSuchFileException _) {
            return null;
        }
        catch (final FileSystemException _2) {
            return null;
        }
        final BasicFileAttributes attributes = attributes2;
        final java.nio.file.Path symlinkTarget = attributes.isSymbolicLink() ? Files.readSymbolicLink(nioPath) : null;
        final boolean regularFile = attributes.isRegularFile();
        final boolean directory = attributes.isDirectory();
        final java.nio.file.Path path = symlinkTarget;
        final Path path2 = (path != null) ? Path.Companion.get$default(Path.Companion, path, false, 1, null) : null;
        final Long value = attributes.size();
        final FileTime creationTime = attributes.creationTime();
        final Long n = (creationTime != null) ? this.zeroToNull(creationTime) : null;
        final FileTime lastModifiedTime = attributes.lastModifiedTime();
        final Long n2 = (lastModifiedTime != null) ? this.zeroToNull(lastModifiedTime) : null;
        final FileTime lastAccessTime = attributes.lastAccessTime();
        return new FileMetadata(regularFile, directory, path2, value, n, n2, (lastAccessTime != null) ? this.zeroToNull(lastAccessTime) : null, null, 128, null);
    }
    
    private final Long zeroToNull(final FileTime $this$zeroToNull) {
        final Long value = $this$zeroToNull.toMillis();
        final long it = value.longValue();
        final int n = 0;
        return (it != 0L) ? value : null;
    }
    
    @Override
    public void atomicMove(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Files.move(source.toNioPath(), target.toNioPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
        catch (final UnsupportedOperationException e2) {
            throw new IOException("atomic move not supported");
        }
    }
    
    @Override
    public void createSymlink(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Files.createSymbolicLink(source.toNioPath(), target.toNioPath(), (FileAttribute<?>[])new FileAttribute[0]);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NioSystemFileSystem";
    }
}

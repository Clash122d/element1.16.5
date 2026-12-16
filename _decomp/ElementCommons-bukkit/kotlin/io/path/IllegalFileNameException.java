// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.path;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;
import kotlin.Metadata;
import java.nio.file.FileSystemException;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/io/path/IllegalFileNameException;", "Ljava/nio/file/FileSystemException;", "file", "Ljava/nio/file/Path;", "other", "message", "", "<init>", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/String;)V", "(Ljava/nio/file/Path;)V", "kotlin-stdlib-jdk7" })
public final class IllegalFileNameException extends FileSystemException
{
    public IllegalFileNameException(@NotNull final Path file, @Nullable final Path other, @Nullable final String message) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file.toString(), (other != null) ? other.toString() : null, message);
    }
    
    public IllegalFileNameException(@NotNull final Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this(file, null, null);
    }
}

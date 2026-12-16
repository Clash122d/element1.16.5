// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import kotlin.Metadata;
import java.io.IOException;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e" }, d2 = { "Lkotlin/io/FileSystemException;", "Ljava/io/IOException;", "file", "Ljava/io/File;", "other", "reason", "", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "getOther", "getReason", "()Ljava/lang/String;", "kotlin-stdlib" })
public class FileSystemException extends IOException
{
    @NotNull
    private final File file;
    @Nullable
    private final File other;
    @Nullable
    private final String reason;
    
    public FileSystemException(@NotNull final File file, @Nullable final File other, @Nullable final String reason) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(ExceptionsKt.access$constructMessage(file, other, reason));
        this.file = file;
        this.other = other;
        this.reason = reason;
    }
    
    @NotNull
    public final File getFile() {
        return this.file;
    }
    
    @Nullable
    public final File getOther() {
        return this.other;
    }
    
    @Nullable
    public final String getReason() {
        return this.reason;
    }
}

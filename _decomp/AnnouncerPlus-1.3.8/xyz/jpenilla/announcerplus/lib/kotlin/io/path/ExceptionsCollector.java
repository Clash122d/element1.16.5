// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.path;

import java.nio.file.FileSystemException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0007j\u0002`\bJ\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\fR\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/ExceptionsCollector;", "", "limit", "", "(I)V", "collectedExceptions", "", "Ljava/lang/Exception;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "getCollectedExceptions", "()Ljava/util/List;", "path", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;", "setPath", "(Ljava/nio/file/Path;)V", "<set-?>", "totalExceptions", "getTotalExceptions", "()I", "collect", "", "exception", "enterEntry", "name", "exitEntry", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk7" })
final class ExceptionsCollector
{
    private final int limit;
    private int totalExceptions;
    @NotNull
    private final List<Exception> collectedExceptions;
    @Nullable
    private Path path;
    
    public ExceptionsCollector(final int limit) {
        this.limit = limit;
        this.collectedExceptions = new ArrayList<Exception>();
    }
    
    public final int getTotalExceptions() {
        return this.totalExceptions;
    }
    
    @NotNull
    public final List<Exception> getCollectedExceptions() {
        return this.collectedExceptions;
    }
    
    @Nullable
    public final Path getPath() {
        return this.path;
    }
    
    public final void setPath(@Nullable final Path <set-?>) {
        this.path = <set-?>;
    }
    
    public final void enterEntry(@NotNull final Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final Path path = this.path;
        this.path = ((path != null) ? path.resolve(name) : null);
    }
    
    public final void exitEntry(@NotNull final Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final Path path = this.path;
        if (!Intrinsics.areEqual(name, (path != null) ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Path path2 = this.path;
        this.path = ((path2 != null) ? path2.getParent() : null);
    }
    
    public final void collect(@NotNull final Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        ++this.totalExceptions;
        final boolean shouldCollect = this.collectedExceptions.size() < this.limit;
        if (shouldCollect) {
            Exception ex;
            if (this.path != null) {
                final Throwable initCause = new FileSystemException(String.valueOf(this.path)).initCause(exception);
                Intrinsics.checkNotNull(initCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                ex = (Exception)initCause;
            }
            else {
                ex = exception;
            }
            final Exception restoredException = ex;
            this.collectedExceptions.add(restoredException);
        }
    }
    
    public ExceptionsCollector() {
        this(0, 1, null);
    }
}

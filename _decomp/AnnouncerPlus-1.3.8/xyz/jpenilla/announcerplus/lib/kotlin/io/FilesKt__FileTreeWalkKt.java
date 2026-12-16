// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007" }, d2 = { "walk", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/FileTreeWalk;", "Ljava/io/File;", "direction", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/FileWalkDirection;", "walkBottomUp", "walkTopDown", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/FilesKt")
class FilesKt__FileTreeWalkKt extends FilesKt__FileReadWriteKt
{
    @NotNull
    public static final FileTreeWalk walk(@NotNull final File $this$walk, @NotNull final FileWalkDirection direction) {
        Intrinsics.checkNotNullParameter($this$walk, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new FileTreeWalk($this$walk, direction);
    }
    
    @NotNull
    public static final FileTreeWalk walkTopDown(@NotNull final File $this$walkTopDown) {
        Intrinsics.checkNotNullParameter($this$walkTopDown, "<this>");
        return walk($this$walkTopDown, FileWalkDirection.TOP_DOWN);
    }
    
    @NotNull
    public static final FileTreeWalk walkBottomUp(@NotNull final File $this$walkBottomUp) {
        Intrinsics.checkNotNullParameter($this$walkBottomUp, "<this>");
        return walk($this$walkBottomUp, FileWalkDirection.BOTTOM_UP);
    }
    
    public FilesKt__FileTreeWalkKt() {
    }
}

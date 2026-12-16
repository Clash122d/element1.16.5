// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.path;

import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/CopyActionContext;", "", "copyToIgnoringExistingDirectory", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/CopyActionResult;", "Ljava/nio/file/Path;", "target", "followLinks", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk7" })
@ExperimentalPathApi
@SinceKotlin(version = "1.8")
public interface CopyActionContext
{
    @NotNull
    CopyActionResult copyToIgnoringExistingDirectory(@NotNull final Path p0, @NotNull final Path p1, final boolean p2);
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.path;

import java.nio.file.CopyOption;
import kotlin.Unit;
import java.nio.file.Files;
import java.util.Arrays;
import java.nio.file.LinkOption;
import kotlin.jvm.internal.Intrinsics;
import java.nio.file.Path;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u00c3\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n" }, d2 = { "Lkotlin/io/path/DefaultCopyActionContext;", "Lkotlin/io/path/CopyActionContext;", "<init>", "()V", "copyToIgnoringExistingDirectory", "Lkotlin/io/path/CopyActionResult;", "Ljava/nio/file/Path;", "target", "followLinks", "", "kotlin-stdlib-jdk7" })
@ExperimentalPathApi
final class DefaultCopyActionContext implements CopyActionContext
{
    @NotNull
    public static final DefaultCopyActionContext INSTANCE;
    
    private DefaultCopyActionContext() {
    }
    
    @NotNull
    @Override
    public CopyActionResult copyToIgnoringExistingDirectory(@NotNull final Path $this$copyToIgnoringExistingDirectory, @NotNull final Path target, final boolean followLinks) {
        Intrinsics.checkNotNullParameter($this$copyToIgnoringExistingDirectory, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        final LinkOption[] options = LinkFollowing.INSTANCE.toLinkOptions(followLinks);
        final LinkOption[] original = Arrays.copyOf(options, options.length);
        if (Files.isDirectory($this$copyToIgnoringExistingDirectory, (LinkOption[])Arrays.copyOf(original, original.length))) {
            final LinkOption[] original2 = { LinkOption.NOFOLLOW_LINKS };
            if (Files.isDirectory(target, (LinkOption[])Arrays.copyOf(original2, original2.length))) {
                final Unit instance = Unit.INSTANCE;
                return CopyActionResult.CONTINUE;
            }
        }
        final CopyOption[] original3 = Arrays.copyOf(options, options.length);
        Intrinsics.checkNotNullExpressionValue(Files.copy($this$copyToIgnoringExistingDirectory, target, (CopyOption[])Arrays.copyOf(original3, original3.length)), "copy(...)");
        return CopyActionResult.CONTINUE;
    }
    
    static {
        INSTANCE = new DefaultCopyActionContext();
    }
}

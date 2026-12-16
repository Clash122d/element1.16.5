// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.util.Set;
import java.nio.file.LinkOption;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lkotlin/io/path/LinkFollowing;", "", "<init>", "()V", "nofollowLinkOption", "", "Ljava/nio/file/LinkOption;", "[Ljava/nio/file/LinkOption;", "followLinkOption", "nofollowVisitOption", "", "Ljava/nio/file/FileVisitOption;", "followVisitOption", "toLinkOptions", "followLinks", "", "(Z)[Ljava/nio/file/LinkOption;", "toVisitOptions", "kotlin-stdlib-jdk7" })
public final class LinkFollowing
{
    @NotNull
    public static final LinkFollowing INSTANCE;
    @NotNull
    private static final LinkOption[] nofollowLinkOption;
    @NotNull
    private static final LinkOption[] followLinkOption;
    @NotNull
    private static final Set<FileVisitOption> nofollowVisitOption;
    @NotNull
    private static final Set<FileVisitOption> followVisitOption;
    
    private LinkFollowing() {
    }
    
    @NotNull
    public final LinkOption[] toLinkOptions(final boolean followLinks) {
        return followLinks ? LinkFollowing.followLinkOption : LinkFollowing.nofollowLinkOption;
    }
    
    @NotNull
    public final Set<FileVisitOption> toVisitOptions(final boolean followLinks) {
        return followLinks ? LinkFollowing.followVisitOption : LinkFollowing.nofollowVisitOption;
    }
    
    static {
        INSTANCE = new LinkFollowing();
        nofollowLinkOption = new LinkOption[] { LinkOption.NOFOLLOW_LINKS };
        followLinkOption = new LinkOption[0];
        nofollowVisitOption = SetsKt__SetsKt.emptySet();
        followVisitOption = SetsKt__SetsJVMKt.setOf(FileVisitOption.FOLLOW_LINKS);
    }
}

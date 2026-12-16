// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io.path;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.util.Arrays;
import kotlin.coroutines.Continuation;
import kotlin.Unit;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequenceScope;
import java.util.Iterator;
import java.nio.file.LinkOption;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.nio.file.Path;
import kotlin.sequences.Sequence;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0002JB\u0010\u0017\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0 \u0012\u0004\u0012\u00020\u00180\u001fH\u0082H¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0002J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\r¨\u0006$" }, d2 = { "Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/nio/file/Path;", "start", "options", "", "Lkotlin/io/path/PathWalkOption;", "<init>", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)V", "[Lkotlin/io/path/PathWalkOption;", "followLinks", "", "getFollowLinks", "()Z", "linkOptions", "Ljava/nio/file/LinkOption;", "getLinkOptions", "()[Ljava/nio/file/LinkOption;", "includeDirectories", "getIncludeDirectories", "isBFS", "iterator", "", "yieldIfNeeded", "", "Lkotlin/sequences/SequenceScope;", "node", "Lkotlin/io/path/PathNode;", "entriesReader", "Lkotlin/io/path/DirectoryEntriesReader;", "entriesAction", "Lkotlin/Function1;", "", "(Lkotlin/sequences/SequenceScope;Lkotlin/io/path/PathNode;Lkotlin/io/path/DirectoryEntriesReader;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dfsIterator", "bfsIterator", "kotlin-stdlib-jdk7" })
public final class PathTreeWalk implements Sequence<Path>
{
    @NotNull
    private final Path start;
    @NotNull
    private final PathWalkOption[] options;
    
    public PathTreeWalk(@NotNull final Path start, @NotNull final PathWalkOption[] options) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(options, "options");
        this.start = start;
        this.options = options;
    }
    
    private final boolean getFollowLinks() {
        return ArraysKt___ArraysKt.contains(this.options, PathWalkOption.FOLLOW_LINKS);
    }
    
    private final LinkOption[] getLinkOptions() {
        return LinkFollowing.INSTANCE.toLinkOptions(this.getFollowLinks());
    }
    
    private final boolean getIncludeDirectories() {
        return ArraysKt___ArraysKt.contains(this.options, PathWalkOption.INCLUDE_DIRECTORIES);
    }
    
    private final boolean isBFS() {
        return ArraysKt___ArraysKt.contains(this.options, PathWalkOption.BREADTH_FIRST);
    }
    
    @NotNull
    @Override
    public Iterator<Path> iterator() {
        return this.isBFS() ? this.bfsIterator() : this.dfsIterator();
    }
    
    private final Object yieldIfNeeded(final SequenceScope<? super Path> $this$yieldIfNeeded, final PathNode node, final DirectoryEntriesReader entriesReader, final Function1<? super List<PathNode>, Unit> entriesAction, final Continuation<? super Unit> $completion) {
        final int $i$f$yieldIfNeeded = 0;
        final Path path = node.getPath();
        if (node.getParent() != null) {
            PathsKt__PathRecursiveFunctionsKt.checkFileName(path);
        }
        final Path path2 = path;
        final LinkOption[] access$getLinkOptions = this.getLinkOptions();
        final LinkOption[] original = Arrays.copyOf(access$getLinkOptions, access$getLinkOptions.length);
        if (Files.isDirectory(path2, (LinkOption[])Arrays.copyOf(original, original.length))) {
            if (PathTreeWalkKt.access$createsCycle(node)) {
                throw new FileSystemLoopException(path.toString());
            }
            if (this.getIncludeDirectories()) {
                final Path path3 = path;
                InlineMarker.mark(0);
                $this$yieldIfNeeded.yield(path3, $completion);
                InlineMarker.mark(1);
            }
            final Path path4 = path;
            final LinkOption[] access$getLinkOptions2 = this.getLinkOptions();
            final LinkOption[] original2 = Arrays.copyOf(access$getLinkOptions2, access$getLinkOptions2.length);
            if (Files.isDirectory(path4, (LinkOption[])Arrays.copyOf(original2, original2.length))) {
                entriesAction.invoke(entriesReader.readEntries(node));
            }
        }
        else {
            final Path path5 = path;
            final LinkOption[] original3 = { LinkOption.NOFOLLOW_LINKS };
            if (Files.exists(path5, (LinkOption[])Arrays.copyOf(original3, original3.length))) {
                final Path path6 = path;
                InlineMarker.mark(0);
                $this$yieldIfNeeded.yield(path6, $completion);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
    
    private final Iterator<Path> dfsIterator() {
        return SequencesKt__SequenceBuilderKt.iterator((Function2<? super SequenceScope<? super Path>, ? super Continuation<? super Unit>, ?>)new PathTreeWalk$dfsIterator.PathTreeWalk$dfsIterator$1(this, (Continuation)null));
    }
    
    private final Iterator<Path> bfsIterator() {
        return SequencesKt__SequenceBuilderKt.iterator((Function2<? super SequenceScope<? super Path>, ? super Continuation<? super Unit>, ?>)new PathTreeWalk$bfsIterator.PathTreeWalk$bfsIterator$1(this, (Continuation)null));
    }
}

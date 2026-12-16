// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io.path;

import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.FileSystemLoopException;
import java.nio.file.attribute.BasicFileAttributeView;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.io.CloseableKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.DirectoryStream;
import java.io.Closeable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import java.nio.file.FileVisitResult;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.ArrayList;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Files;
import java.util.Arrays;
import java.nio.file.LinkOption;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import java.nio.file.Path;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0082\b¢\u0006\u0002\b\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b\n\u001a'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b\u000e\u001a&\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0005H\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\tH\u0000\u001a\u0019\u0010\u0014\u001a\u00020\u0001*\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0002\b\u0015\u001aw\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2Q\b\u0002\u0010\u0018\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0017\u0012\u00150\u001dj\u0002`\u001e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0007\u001a´\u0001\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2Q\b\u0002\u0010\u0018\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0017\u0012\u00150\u001dj\u0002`\u001e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010!\u001a\u00020\"2C\b\u0002\u0010$\u001a=\u0012\u0004\u0012\u00020%\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020&0\u0019¢\u0006\u0002\b'H\u0007\u001a\f\u0010(\u001a\u00020\u0001*\u00020\tH\u0007\u001a\u001b\u0010)\u001a\f\u0012\b\u0012\u00060\u001dj\u0002`\u001e0**\u00020\tH\u0002¢\u0006\u0002\b+\u001a'\u0010,\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b.\u001a1\u0010/\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b0\u001a5\u00101\u001a\u00020\"*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u00102\u001a\u00020\t2\u0012\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020504\"\u000205H\u0002¢\u0006\u0004\b6\u00107\u001a\u0011\u00108\u001a\u000209*\u00020&H\u0003¢\u0006\u0002\b:\u001a\u0011\u00108\u001a\u000209*\u00020 H\u0003¢\u0006\u0002\b:¨\u0006;" }, d2 = { "collectIfThrows", "", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/ExceptionsCollector;", "function", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "collectIfThrows$PathsKt__PathRecursiveFunctionsKt", "insecureEnterDirectory", "path", "Ljava/nio/file/Path;", "insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt", "insecureHandleEntry", "entry", "parent", "insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt", "tryIgnoreNoSuchFileException", "R", "tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkFileName", "checkNotSameAs", "checkNotSameAs$PathsKt__PathRecursiveFunctionsKt", "copyToRecursively", "target", "onError", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "source", "Ljava/lang/Exception;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "exception", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/OnErrorResult;", "followLinks", "", "overwrite", "copyAction", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/CopyActionContext;", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/path/CopyActionResult;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "deleteRecursively", "deleteRecursivelyImpl", "", "deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt", "enterDirectory", "Ljava/nio/file/SecureDirectoryStream;", "enterDirectory$PathsKt__PathRecursiveFunctionsKt", "handleEntry", "handleEntry$PathsKt__PathRecursiveFunctionsKt", "isDirectory", "entryName", "options", "", "Ljava/nio/file/LinkOption;", "isDirectory$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "toFileVisitResult", "Ljava/nio/file/FileVisitResult;", "toFileVisitResult$PathsKt__PathRecursiveFunctionsKt", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib-jdk7" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/path/PathsKt")
@SourceDebugExtension({ "SMAP\nPathRecursiveFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,530:1\n376#1,2:534\n384#1:536\n384#1:537\n378#1,4:538\n376#1,2:542\n384#1:544\n378#1,4:545\n384#1:549\n376#1,6:550\n376#1,2:556\n384#1:558\n378#1,4:559\n1#2:531\n1863#3,2:532\n*S KotlinDebug\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n*L\n392#1:534,2\n407#1:536\n410#1:537\n392#1:538,4\n418#1:542,2\n419#1:544\n418#1:545,4\n430#1:549\n438#1:550,6\n461#1:556,2\n462#1:558\n461#1:559,4\n314#1:532,2\n*E\n" })
class PathsKt__PathRecursiveFunctionsKt extends PathsKt__PathReadWriteKt
{
    @ExperimentalPathApi
    @SinceKotlin(version = "1.8")
    @NotNull
    public static final Path copyToRecursively(@NotNull final Path $this$copyToRecursively, @NotNull final Path target, @NotNull final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, final boolean followLinks, final boolean overwrite) {
        Intrinsics.checkNotNullParameter($this$copyToRecursively, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return overwrite ? copyToRecursively($this$copyToRecursively, target, onError, followLinks, (Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult>)new PathsKt__PathRecursiveFunctionsKt$copyToRecursively.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2(followLinks)) : copyToRecursively$default($this$copyToRecursively, target, onError, followLinks, null, 8, null);
    }
    
    @ExperimentalPathApi
    @SinceKotlin(version = "1.8")
    @NotNull
    public static final Path copyToRecursively(@NotNull final Path $this$copyToRecursively, @NotNull final Path target, @NotNull final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, final boolean followLinks, @NotNull final Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> copyAction) {
        Intrinsics.checkNotNullParameter($this$copyToRecursively, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(copyAction, "copyAction");
        final LinkOption[] linkOptions = LinkFollowing.INSTANCE.toLinkOptions(followLinks);
        final LinkOption[] original = Arrays.copyOf(linkOptions, linkOptions.length);
        if (!Files.exists($this$copyToRecursively, (LinkOption[])Arrays.copyOf(original, original.length))) {
            throw new NoSuchFileException($this$copyToRecursively.toString(), target.toString(), "The source file doesn't exist.");
        }
        final LinkOption[] original2 = new LinkOption[0];
        if (Files.exists($this$copyToRecursively, (LinkOption[])Arrays.copyOf(original2, original2.length)) && (followLinks || !Files.isSymbolicLink($this$copyToRecursively))) {
            final LinkOption[] original3 = new LinkOption[0];
            final boolean targetExistsAndNotSymlink = Files.exists(target, (LinkOption[])Arrays.copyOf(original3, original3.length)) && !Files.isSymbolicLink(target);
            if (!targetExistsAndNotSymlink || !Files.isSameFile($this$copyToRecursively, target)) {
                boolean startsWith;
                if (!Intrinsics.areEqual($this$copyToRecursively.getFileSystem(), target.getFileSystem())) {
                    startsWith = false;
                }
                else if (targetExistsAndNotSymlink) {
                    startsWith = target.toRealPath(new LinkOption[0]).startsWith($this$copyToRecursively.toRealPath(new LinkOption[0]));
                }
                else {
                    final Path parent = target.getParent();
                    if (parent != null) {
                        final Path it = parent;
                        final int n = 0;
                        final Path path = it;
                        final LinkOption[] original4 = new LinkOption[0];
                        startsWith = (Files.exists(path, (LinkOption[])Arrays.copyOf(original4, original4.length)) && it.toRealPath(new LinkOption[0]).startsWith($this$copyToRecursively.toRealPath(new LinkOption[0])));
                    }
                    else {
                        startsWith = false;
                    }
                }
                final boolean isSubdirectory = startsWith;
                if (isSubdirectory) {
                    throw new FileSystemException($this$copyToRecursively.toString(), target.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        final Path normalizedTarget = target.normalize();
        final ArrayList stack = new ArrayList();
        PathsKt__PathUtilsKt.visitFileTree$default($this$copyToRecursively, 0, followLinks, (Function1)new PathsKt__PathRecursiveFunctionsKt$copyToRecursively.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5(stack, (Function3)copyAction, $this$copyToRecursively, target, normalizedTarget, (Function3)onError), 1, null);
        return target;
    }
    
    public static /* synthetic */ Path copyToRecursively$default(final Path $this$copyToRecursively, final Path target, Function3 onError, final boolean followLinks, Function3 copyAction, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            onError = (Function3)PathsKt__PathRecursiveFunctionsKt$copyToRecursively.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3.INSTANCE;
        }
        if ((n & 0x8) != 0x0) {
            copyAction = (Function3)new PathsKt__PathRecursiveFunctionsKt$copyToRecursively.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4(followLinks);
        }
        return copyToRecursively($this$copyToRecursively, target, onError, followLinks, copyAction);
    }
    
    @ExperimentalPathApi
    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(final CopyActionResult $this$toFileVisitResult) {
        return switch (WhenMappings.$EnumSwitchMapping$0[$this$toFileVisitResult.ordinal()]) {
            case 1 -> FileVisitResult.CONTINUE;
            case 2 -> FileVisitResult.TERMINATE;
            case 3 -> FileVisitResult.SKIP_SUBTREE;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @ExperimentalPathApi
    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(final OnErrorResult $this$toFileVisitResult) {
        return switch (WhenMappings.$EnumSwitchMapping$1[$this$toFileVisitResult.ordinal()]) {
            case 1 -> FileVisitResult.TERMINATE;
            case 2 -> FileVisitResult.SKIP_SUBTREE;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @ExperimentalPathApi
    @SinceKotlin(version = "1.8")
    public static final void deleteRecursively(@NotNull final Path $this$deleteRecursively) {
        Intrinsics.checkNotNullParameter($this$deleteRecursively, "<this>");
        final List suppressedExceptions = deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt($this$deleteRecursively);
        if (!suppressedExceptions.isEmpty()) {
            final FileSystemException $this$deleteRecursively_u24lambda_u242 = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
            final int n = 0;
            final Iterable $this$forEach$iv = suppressedExceptions;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final Exception it = (Exception)element$iv;
                final int n2 = 0;
                ExceptionsKt__ExceptionsKt.addSuppressed($this$deleteRecursively_u24lambda_u242, it);
            }
            throw $this$deleteRecursively_u24lambda_u242;
        }
    }
    
    private static final List<Exception> deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(final Path $this$deleteRecursivelyImpl) {
        final ExceptionsCollector collector = new ExceptionsCollector(0, 1, null);
        boolean useInsecure = false;
        useInsecure = true;
        final Path parent2 = $this$deleteRecursivelyImpl.getParent();
        if (parent2 != null) {
            final Path parent = parent2;
            final int n = 0;
            DirectoryStream<Path> directoryStream2;
            try {
                directoryStream2 = Files.newDirectoryStream(parent);
            }
            catch (final Throwable _) {
                directoryStream2 = null;
            }
            final DirectoryStream<Path> directoryStream3;
            final DirectoryStream directoryStream = directoryStream3 = directoryStream2;
            if (directoryStream3 != null) {
                final Closeable $this$closeFinally = directoryStream3;
                Throwable cause = null;
                try {
                    final DirectoryStream stream = (DirectoryStream)$this$closeFinally;
                    final int n2 = 0;
                    if (stream instanceof SecureDirectoryStream) {
                        useInsecure = false;
                        collector.setPath(parent);
                        final SecureDirectoryStream $this$handleEntry = (SecureDirectoryStream)stream;
                        final Path fileName = $this$deleteRecursivelyImpl.getFileName();
                        Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
                        handleEntry$PathsKt__PathRecursiveFunctionsKt($this$handleEntry, fileName, null, collector);
                    }
                    final Unit instance = Unit.INSTANCE;
                }
                catch (final Throwable t) {
                    cause = t;
                    throw t;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally, cause);
                }
            }
        }
        if (useInsecure) {
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt($this$deleteRecursivelyImpl, null, collector);
        }
        return collector.getCollectedExceptions();
    }
    
    private static final void collectIfThrows$PathsKt__PathRecursiveFunctionsKt(final ExceptionsCollector collector, final Function0<Unit> function) {
        final int $i$f$collectIfThrows = 0;
        try {
            function.invoke();
        }
        catch (final Exception exception) {
            collector.collect(exception);
        }
    }
    
    private static final <R> R tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt(final Function0<? extends R> function) {
        final int $i$f$tryIgnoreNoSuchFileException = 0;
        R invoke;
        try {
            invoke = (R)function.invoke();
        }
        catch (final NoSuchFileException _) {
            invoke = null;
        }
        return invoke;
    }
    
    private static final void handleEntry$PathsKt__PathRecursiveFunctionsKt(final SecureDirectoryStream<Path> $this$handleEntry, final Path name, final Path parent, final ExceptionsCollector collector) {
        collector.enterEntry(name);
        final int $i$f$collectIfThrows = 0;
        try {
            final int n = 0;
            if (parent != null) {
                final Path path = collector.getPath();
                Intrinsics.checkNotNull(path);
                final Path entry = path;
                checkFileName(entry);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(entry, parent);
            }
            if (isDirectory$PathsKt__PathRecursiveFunctionsKt($this$handleEntry, name, LinkOption.NOFOLLOW_LINKS)) {
                final int preEnterTotalExceptions = collector.getTotalExceptions();
                enterDirectory$PathsKt__PathRecursiveFunctionsKt($this$handleEntry, name, collector);
                if (preEnterTotalExceptions == collector.getTotalExceptions()) {
                    final int $i$f$tryIgnoreNoSuchFileException = 0;
                    try {
                        final int n2 = 0;
                        $this$handleEntry.deleteDirectory(name);
                        final Unit instance = Unit.INSTANCE;
                    }
                    catch (final NoSuchFileException _$iv) {}
                }
            }
            else {
                final int $i$f$tryIgnoreNoSuchFileException2 = 0;
                try {
                    final int n3 = 0;
                    $this$handleEntry.deleteFile(name);
                    final Unit instance2 = Unit.INSTANCE;
                }
                catch (final NoSuchFileException _$iv2) {}
            }
        }
        catch (final Exception exception$iv) {
            collector.collect(exception$iv);
        }
        collector.exitEntry(name);
    }
    
    private static final void enterDirectory$PathsKt__PathRecursiveFunctionsKt(final SecureDirectoryStream<Path> $this$enterDirectory, final Path name, final ExceptionsCollector collector) {
        final int $i$f$collectIfThrows = 0;
        try {
            final int n = 0;
            final int $i$f$tryIgnoreNoSuchFileException = 0;
            SecureDirectoryStream<Path> directoryStream2;
            try {
                final int n2 = 0;
                directoryStream2 = $this$enterDirectory.newDirectoryStream(name, LinkOption.NOFOLLOW_LINKS);
            }
            catch (final NoSuchFileException _$iv) {
                directoryStream2 = null;
            }
            final SecureDirectoryStream<Path> secureDirectoryStream = directoryStream2;
            if (secureDirectoryStream != null) {
                final Closeable $this$closeFinally = secureDirectoryStream;
                Throwable cause = null;
                try {
                    final SecureDirectoryStream directoryStream = (SecureDirectoryStream)$this$closeFinally;
                    final int n3 = 0;
                    for (final Path entry : directoryStream) {
                        final SecureDirectoryStream $this$handleEntry = directoryStream;
                        final Path fileName = entry.getFileName();
                        Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
                        handleEntry$PathsKt__PathRecursiveFunctionsKt($this$handleEntry, fileName, collector.getPath(), collector);
                    }
                    final Unit instance = Unit.INSTANCE;
                }
                catch (final Throwable t) {
                    cause = t;
                    throw t;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally, cause);
                }
            }
        }
        catch (final Exception exception$iv) {
            collector.collect(exception$iv);
        }
    }
    
    private static final boolean isDirectory$PathsKt__PathRecursiveFunctionsKt(final SecureDirectoryStream<Path> $this$isDirectory, final Path entryName, final LinkOption... options) {
        final int $i$f$tryIgnoreNoSuchFileException = 0;
        Boolean value;
        try {
            final int n = 0;
            value = $this$isDirectory.getFileAttributeView(entryName, BasicFileAttributeView.class, (LinkOption[])Arrays.copyOf(options, options.length)).readAttributes().isDirectory();
        }
        catch (final NoSuchFileException _$iv) {
            value = null;
        }
        final Boolean b = value;
        return b != null && b;
    }
    
    private static final void insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(final Path entry, final Path parent, final ExceptionsCollector collector) {
        final int $i$f$collectIfThrows = 0;
        try {
            final int n = 0;
            if (parent != null) {
                checkFileName(entry);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(entry, parent);
            }
            final LinkOption[] original = { LinkOption.NOFOLLOW_LINKS };
            if (Files.isDirectory(entry, (LinkOption[])Arrays.copyOf(original, original.length))) {
                final int preEnterTotalExceptions = collector.getTotalExceptions();
                insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(entry, collector);
                if (preEnterTotalExceptions == collector.getTotalExceptions()) {
                    Files.deleteIfExists(entry);
                }
            }
            else {
                Files.deleteIfExists(entry);
            }
        }
        catch (final Exception exception$iv) {
            collector.collect(exception$iv);
        }
    }
    
    private static final void insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(final Path path, final ExceptionsCollector collector) {
        final int $i$f$collectIfThrows = 0;
        try {
            final int n = 0;
            final int $i$f$tryIgnoreNoSuchFileException = 0;
            DirectoryStream<Path> directoryStream2;
            try {
                final int n2 = 0;
                directoryStream2 = Files.newDirectoryStream(path);
            }
            catch (final NoSuchFileException _$iv) {
                directoryStream2 = null;
            }
            final DirectoryStream<Path> directoryStream3 = directoryStream2;
            if (directoryStream3 != null) {
                final Closeable $this$closeFinally = directoryStream3;
                Throwable cause = null;
                try {
                    final DirectoryStream directoryStream = (DirectoryStream)$this$closeFinally;
                    final int n3 = 0;
                    for (final Path entry : directoryStream) {
                        Intrinsics.checkNotNull(entry);
                        insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(entry, path, collector);
                    }
                    final Unit instance = Unit.INSTANCE;
                }
                catch (final Throwable t) {
                    cause = t;
                    throw t;
                }
                finally {
                    CloseableKt.closeFinally($this$closeFinally, cause);
                }
            }
        }
        catch (final Exception exception$iv) {
            collector.collect(exception$iv);
        }
    }
    
    public static final void checkFileName(@NotNull final Path $this$checkFileName) {
        Intrinsics.checkNotNullParameter($this$checkFileName, "<this>");
        final String fileName = PathsKt__PathUtilsKt.getName($this$checkFileName);
        switch (fileName.hashCode()) {
            case 1472: {
                if (!fileName.equals("..")) {
                    return;
                }
                break;
            }
            case 1473: {
                if (!fileName.equals("./")) {
                    return;
                }
                break;
            }
            case 45724: {
                if (!fileName.equals("..\\")) {
                    return;
                }
                break;
            }
            case 46: {
                if (!fileName.equals(".")) {
                    return;
                }
                break;
            }
            case 1518: {
                if (!fileName.equals(".\\")) {
                    return;
                }
                break;
            }
            case 45679: {
                if (fileName.equals("../")) {
                    break;
                }
                return;
            }
        }
        throw new IllegalFileNameException($this$checkFileName);
    }
    
    private static final void checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(final Path $this$checkNotSameAs, final Path parent) {
        if (!Files.isSymbolicLink($this$checkNotSameAs) && Files.isSameFile($this$checkNotSameAs, parent)) {
            throw new FileSystemLoopException($this$checkNotSameAs.toString());
        }
    }
    
    private static final Path copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(final Path $this_copyToRecursively, final Path $target, final Path normalizedTarget, final Path source) {
        final Path relativePath = PathsKt__PathUtilsKt.relativeTo(source, $this_copyToRecursively);
        final Path destination = $target.resolve(relativePath.toString());
        if (!destination.normalize().startsWith(normalizedTarget)) {
            throw new IllegalFileNameException(source, destination, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        Intrinsics.checkNotNull(destination);
        return destination;
    }
    
    private static final FileVisitResult copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> $onError, final Path $this_copyToRecursively, final Path $target, final Path normalizedTarget, final Path source, final Exception exception) {
        return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt((OnErrorResult)$onError.invoke(source, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt($this_copyToRecursively, $target, normalizedTarget, source), exception));
    }
    
    private static final FileVisitResult copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(final ArrayList<Path> stack, final Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> $copyAction, final Path $this_copyToRecursively, final Path $target, final Path normalizedTarget, final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> $onError, final Path source, final BasicFileAttributes attributes) {
        FileVisitResult fileVisitResult;
        try {
            if (!stack.isEmpty()) {
                checkFileName(source);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(source, CollectionsKt___CollectionsKt.last((List<? extends Path>)stack));
            }
            fileVisitResult = toFileVisitResult$PathsKt__PathRecursiveFunctionsKt((CopyActionResult)$copyAction.invoke(DefaultCopyActionContext.INSTANCE, source, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt($this_copyToRecursively, $target, normalizedTarget, source)));
        }
        catch (final Exception exception) {
            fileVisitResult = copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt($onError, $this_copyToRecursively, $target, normalizedTarget, source, exception);
        }
        return fileVisitResult;
    }
    
    public PathsKt__PathRecursiveFunctionsKt() {
    }
}

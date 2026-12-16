// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.io;

import kotlin.NoWhenBranchMatchedException;
import java.util.ArrayDeque;
import kotlin.collections.AbstractIterator;
import kotlin._Assertions;
import kotlin.jvm.internal.SourceDebugExtension;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import java.io.File;
import kotlin.sequences.Sequence;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001b\u001c\u001dB\u008b\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u00128\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0016J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0096\u0002J\u001a\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010\t\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0007J \u0010\u000b\u001a\u00020\u00002\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\fJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lkotlin/io/FileTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/io/File;", "start", "direction", "Lkotlin/io/FileWalkDirection;", "onEnter", "Lkotlin/Function1;", "", "onLeave", "", "onFail", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "f", "Ljava/io/IOException;", "e", "maxDepth", "", "<init>", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)V", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)V", "iterator", "", "function", "depth", "WalkState", "DirectoryState", "FileTreeWalkIterator", "kotlin-stdlib" })
public final class FileTreeWalk implements Sequence<File>
{
    @NotNull
    private final File start;
    @NotNull
    private final FileWalkDirection direction;
    @Nullable
    private final Function1<File, Boolean> onEnter;
    @Nullable
    private final Function1<File, Unit> onLeave;
    @Nullable
    private final Function2<File, IOException, Unit> onFail;
    private final int maxDepth;
    
    private FileTreeWalk(final File start, final FileWalkDirection direction, final Function1<? super File, Boolean> onEnter, final Function1<? super File, Unit> onLeave, final Function2<? super File, ? super IOException, Unit> onFail, final int maxDepth) {
        this.start = start;
        this.direction = direction;
        this.onEnter = (Function1<File, Boolean>)onEnter;
        this.onLeave = (Function1<File, Unit>)onLeave;
        this.onFail = (Function2<File, IOException, Unit>)onFail;
        this.maxDepth = maxDepth;
    }
    
    public FileTreeWalk(@NotNull final File start, @NotNull final FileWalkDirection direction) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this(start, direction, null, null, null, 0, 32, null);
    }
    
    @NotNull
    @Override
    public Iterator<File> iterator() {
        return new FileTreeWalkIterator();
    }
    
    @NotNull
    public final FileTreeWalk onEnter(@NotNull final Function1<? super File, Boolean> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.start, this.direction, function, this.onLeave, this.onFail, this.maxDepth);
    }
    
    @NotNull
    public final FileTreeWalk onLeave(@NotNull final Function1<? super File, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.start, this.direction, this.onEnter, function, this.onFail, this.maxDepth);
    }
    
    @NotNull
    public final FileTreeWalk onFail(@NotNull final Function2<? super File, ? super IOException, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return new FileTreeWalk(this.start, this.direction, this.onEnter, this.onLeave, function, this.maxDepth);
    }
    
    @NotNull
    public final FileTreeWalk maxDepth(final int depth) {
        if (depth <= 0) {
            throw new IllegalArgumentException("depth must be positive, but was " + depth + '.');
        }
        return new FileTreeWalk(this.start, this.direction, this.onEnter, this.onLeave, this.onFail, depth);
    }
    
    public static final /* synthetic */ File access$getStart$p(final FileTreeWalk $this) {
        return $this.start;
    }
    
    public static final /* synthetic */ FileWalkDirection access$getDirection$p(final FileTreeWalk $this) {
        return $this.direction;
    }
    
    public static final /* synthetic */ int access$getMaxDepth$p(final FileTreeWalk $this) {
        return $this.maxDepth;
    }
    
    public static final /* synthetic */ Function1 access$getOnEnter$p(final FileTreeWalk $this) {
        return $this.onEnter;
    }
    
    public static final /* synthetic */ Function2 access$getOnFail$p(final FileTreeWalk $this) {
        return $this.onFail;
    }
    
    public static final /* synthetic */ Function1 access$getOnLeave$p(final FileTreeWalk $this) {
        return $this.onLeave;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t" }, d2 = { "Lkotlin/io/FileTreeWalk$WalkState;", "", "root", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getRoot", "()Ljava/io/File;", "step", "kotlin-stdlib" })
    private abstract static class WalkState
    {
        @NotNull
        private final File root;
        
        public WalkState(@NotNull final File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.root = root;
        }
        
        @NotNull
        public final File getRoot() {
            return this.root;
        }
        
        @Nullable
        public abstract File step();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lkotlin/io/FileTreeWalk$DirectoryState;", "Lkotlin/io/FileTreeWalk$WalkState;", "rootDir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$DirectoryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n" })
    private abstract static class DirectoryState extends WalkState
    {
        public DirectoryState(@NotNull final File rootDir) {
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
            super(rootDir);
            if (_Assertions.ENABLED) {
                final boolean directory = rootDir.isDirectory();
                if (_Assertions.ENABLED && !directory) {
                    final int n = 0;
                    throw new AssertionError((Object)"rootDir must be verified to be directory beforehand.");
                }
            }
        }
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0082\u0010R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011" }, d2 = { "Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;", "Lkotlin/collections/AbstractIterator;", "Ljava/io/File;", "<init>", "(Lkotlin/io/FileTreeWalk;)V", "state", "Ljava/util/ArrayDeque;", "Lkotlin/io/FileTreeWalk$WalkState;", "computeNext", "", "directoryState", "Lkotlin/io/FileTreeWalk$DirectoryState;", "root", "gotoNext", "BottomUpDirectoryState", "TopDownDirectoryState", "SingleFileState", "kotlin-stdlib" })
    private final class FileTreeWalkIterator extends AbstractIterator<File>
    {
        @NotNull
        private final ArrayDeque<WalkState> state;
        
        public FileTreeWalkIterator() {
            this.state = new ArrayDeque<WalkState>();
            if (FileTreeWalk.access$getStart$p(FileTreeWalk.this).isDirectory()) {
                this.state.push(this.directoryState(FileTreeWalk.access$getStart$p(FileTreeWalk.this)));
            }
            else if (FileTreeWalk.access$getStart$p(FileTreeWalk.this).isFile()) {
                this.state.push(new SingleFileState(FileTreeWalk.access$getStart$p(FileTreeWalk.this)));
            }
            else {
                this.done();
            }
        }
        
        @Override
        protected void computeNext() {
            final File nextFile = this.gotoNext();
            if (nextFile != null) {
                this.setNext(nextFile);
            }
            else {
                this.done();
            }
        }
        
        private final DirectoryState directoryState(final File root) {
            return switch (WhenMappings.$EnumSwitchMapping$0[FileTreeWalk.access$getDirection$p(FileTreeWalk.this).ordinal()]) {
                case 1 -> new TopDownDirectoryState(root);
                case 2 -> new BottomUpDirectoryState(root);
                default -> throw new NoWhenBranchMatchedException();
            };
        }
        
        private final File gotoNext() {
            FileTreeWalkIterator fileTreeWalkIterator = this;
            while (true) {
                final WalkState walkState = fileTreeWalkIterator.state.peek();
                if (walkState == null) {
                    return null;
                }
                final WalkState topState = walkState;
                final File file = topState.step();
                if (file == null) {
                    fileTreeWalkIterator.state.pop();
                    fileTreeWalkIterator = fileTreeWalkIterator;
                }
                else {
                    if (Intrinsics.areEqual(file, topState.getRoot()) || !file.isDirectory() || fileTreeWalkIterator.state.size() >= FileTreeWalk.access$getMaxDepth$p(FileTreeWalk.this)) {
                        return file;
                    }
                    fileTreeWalkIterator.state.push(fileTreeWalkIterator.directoryState(file));
                    fileTreeWalkIterator = fileTreeWalkIterator;
                }
            }
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$BottomUpDirectoryState;", "Lkotlin/io/FileTreeWalk$DirectoryState;", "rootDir", "Ljava/io/File;", "<init>", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", "rootVisited", "", "fileList", "", "[Ljava/io/File;", "fileIndex", "", "failed", "step", "kotlin-stdlib" })
        private final class BottomUpDirectoryState extends DirectoryState
        {
            private boolean rootVisited;
            @Nullable
            private File[] fileList;
            private int fileIndex;
            private boolean failed;
            
            public BottomUpDirectoryState(final File rootDir) {
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                super(rootDir);
            }
            
            @Nullable
            @Override
            public File step() {
                if (!this.failed && this.fileList == null) {
                    final Function1 access$getOnEnter$p = FileTreeWalk.access$getOnEnter$p(FileTreeWalk.this);
                    if (access$getOnEnter$p != null && !(boolean)access$getOnEnter$p.invoke(this.getRoot())) {
                        return null;
                    }
                    this.fileList = this.getRoot().listFiles();
                    if (this.fileList == null) {
                        final Function2 access$getOnFail$p = FileTreeWalk.access$getOnFail$p(FileTreeWalk.this);
                        if (access$getOnFail$p != null) {
                            access$getOnFail$p.invoke(this.getRoot(), new AccessDeniedException(this.getRoot(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.failed = true;
                    }
                }
                if (this.fileList != null) {
                    final int fileIndex = this.fileIndex;
                    final File[] fileList = this.fileList;
                    Intrinsics.checkNotNull(fileList);
                    if (fileIndex < fileList.length) {
                        final File[] fileList2 = this.fileList;
                        Intrinsics.checkNotNull(fileList2);
                        return fileList2[this.fileIndex++];
                    }
                }
                if (!this.rootVisited) {
                    this.rootVisited = true;
                    return this.getRoot();
                }
                final Function1 access$getOnLeave$p = FileTreeWalk.access$getOnLeave$p(FileTreeWalk.this);
                if (access$getOnLeave$p != null) {
                    access$getOnLeave$p.invoke(this.getRoot());
                }
                return null;
            }
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$TopDownDirectoryState;", "Lkotlin/io/FileTreeWalk$DirectoryState;", "rootDir", "Ljava/io/File;", "<init>", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", "rootVisited", "", "fileList", "", "[Ljava/io/File;", "fileIndex", "", "step", "kotlin-stdlib" })
        private final class TopDownDirectoryState extends DirectoryState
        {
            private boolean rootVisited;
            @Nullable
            private File[] fileList;
            private int fileIndex;
            
            public TopDownDirectoryState(final File rootDir) {
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                super(rootDir);
            }
            
            @Nullable
            @Override
            public File step() {
                if (this.rootVisited) {
                    if (this.fileList != null) {
                        final int fileIndex = this.fileIndex;
                        final File[] fileList = this.fileList;
                        Intrinsics.checkNotNull(fileList);
                        if (fileIndex >= fileList.length) {
                            final Function1 access$getOnLeave$p = FileTreeWalk.access$getOnLeave$p(FileTreeWalk.this);
                            if (access$getOnLeave$p != null) {
                                access$getOnLeave$p.invoke(this.getRoot());
                            }
                            return null;
                        }
                    }
                    Label_0205: {
                        if (this.fileList == null) {
                            this.fileList = this.getRoot().listFiles();
                            if (this.fileList == null) {
                                final Function2 access$getOnFail$p = FileTreeWalk.access$getOnFail$p(FileTreeWalk.this);
                                if (access$getOnFail$p != null) {
                                    access$getOnFail$p.invoke(this.getRoot(), new AccessDeniedException(this.getRoot(), null, "Cannot list files in a directory", 2, null));
                                }
                            }
                            if (this.fileList != null) {
                                final File[] fileList2 = this.fileList;
                                Intrinsics.checkNotNull(fileList2);
                                if (fileList2.length != 0) {
                                    break Label_0205;
                                }
                            }
                            final Function1 access$getOnLeave$p2 = FileTreeWalk.access$getOnLeave$p(FileTreeWalk.this);
                            if (access$getOnLeave$p2 != null) {
                                access$getOnLeave$p2.invoke(this.getRoot());
                            }
                            return null;
                        }
                    }
                    final File[] fileList3 = this.fileList;
                    Intrinsics.checkNotNull(fileList3);
                    return fileList3[this.fileIndex++];
                }
                final Function1 access$getOnEnter$p = FileTreeWalk.access$getOnEnter$p(FileTreeWalk.this);
                if (access$getOnEnter$p != null && !(boolean)access$getOnEnter$p.invoke(this.getRoot())) {
                    return null;
                }
                this.rootVisited = true;
                return this.getRoot();
            }
        }
        
        @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState;", "Lkotlin/io/FileTreeWalk$WalkState;", "rootFile", "Ljava/io/File;", "<init>", "(Lkotlin/io/FileTreeWalk$FileTreeWalkIterator;Ljava/io/File;)V", "visited", "", "step", "kotlin-stdlib" })
        @SourceDebugExtension({ "SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n" })
        private final class SingleFileState extends WalkState
        {
            private boolean visited;
            
            public SingleFileState(final File rootFile) {
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                super(rootFile);
                if (_Assertions.ENABLED) {
                    final boolean file = rootFile.isFile();
                    if (_Assertions.ENABLED && !file) {
                        final int n = 0;
                        throw new AssertionError((Object)"rootFile must be verified to be file beforehand.");
                    }
                }
            }
            
            @Nullable
            @Override
            public File step() {
                if (this.visited) {
                    return null;
                }
                this.visited = true;
                return this.getRoot();
            }
        }
    }
}

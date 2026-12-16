// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.util.Map;
import java.io.IOException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\bH\u0016J \u0010\u001e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010(\u001a\u00020 H\u0016R\u0013\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0004¨\u0006)" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem;", "Lru/elementcraft/commons/__libraries__/okio/FileSystem;", "delegate", "(Lokio/FileSystem;)V", "()Lokio/FileSystem;", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "Lru/elementcraft/commons/__libraries__/okio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "listOrNull", "listRecursively", "Lkotlin/sequences/Sequence;", "followSymlinks", "metadataOrNull", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "onPathParameter", "functionName", "", "parameterName", "onPathResult", "openReadOnly", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "openReadWrite", "sink", "Lru/elementcraft/commons/__libraries__/okio/Source;", "toString", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nForwardingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1620#2,3:244\n1620#2,3:247\n*S KotlinDebug\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n*L\n166#1:244,3\n174#1:247,3\n*E\n" })
public abstract class ForwardingFileSystem extends FileSystem
{
    @NotNull
    private final FileSystem delegate;
    
    public ForwardingFileSystem(@NotNull final FileSystem delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @JvmName(name = "delegate")
    @NotNull
    public final FileSystem delegate() {
        return this.delegate;
    }
    
    @NotNull
    public Path onPathParameter(@NotNull final Path path, @NotNull final String functionName, @NotNull final String parameterName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        return path;
    }
    
    @NotNull
    public Path onPathResult(@NotNull final Path path, @NotNull final String functionName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        return path;
    }
    
    @NotNull
    @Override
    public Path canonicalize(@NotNull final Path path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        final Path path2 = this.onPathParameter(path, "canonicalize", "path");
        final Path result = this.delegate.canonicalize(path2);
        return this.onPathResult(result, "canonicalize");
    }
    
    @Nullable
    @Override
    public FileMetadata metadataOrNull(@NotNull final Path path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        final Path path2 = this.onPathParameter(path, "metadataOrNull", "path");
        final FileMetadata metadataOrNull2 = this.delegate.metadataOrNull(path2);
        if (metadataOrNull2 == null) {
            return null;
        }
        final FileMetadata metadataOrNull = metadataOrNull2;
        if (metadataOrNull.getSymlinkTarget() == null) {
            return metadataOrNull;
        }
        final Path symlinkTarget = this.onPathResult(metadataOrNull.getSymlinkTarget(), "metadataOrNull");
        return FileMetadata.copy$default(metadataOrNull, false, false, symlinkTarget, null, null, null, null, null, 251, null);
    }
    
    @NotNull
    @Override
    public List<Path> list(@NotNull final Path dir) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "dir"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* dir */
        //     8: ldc             "list"
        //    10: ldc             "dir"
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.onPathParameter:(Lru/elementcraft/commons/__libraries__/okio/Path;Ljava/lang/String;Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    15: astore_2        /* dir */
        //    16: aload_0         /* this */
        //    17: getfield        ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.delegate:Lru/elementcraft/commons/__libraries__/okio/FileSystem;
        //    20: aload_2         /* dir */
        //    21: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileSystem.list:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List;
        //    24: astore_3        /* result */
        //    25: aload_3         /* result */
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore          5
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: invokespecial   java/util/ArrayList.<init>:()V
        //    38: checkcast       Ljava/util/List;
        //    41: checkcast       Ljava/util/Collection;
        //    44: astore          6
        //    46: nop            
        //    47: iconst_0       
        //    48: istore          $i$f$mapTo
        //    50: aload           $this$mapTo$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          8
        //    59: aload           8
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            112
        //    69: aload           8
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          item$iv
        //    78: aload           destination$iv
        //    80: aload           item$iv
        //    82: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //    85: astore          10
        //    87: astore          12
        //    89: iconst_0       
        //    90: istore          $i$a$-mapTo-ForwardingFileSystem$list$paths$1
        //    92: aload_0         /* this */
        //    93: aload           it
        //    95: ldc             "list"
        //    97: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.onPathResult:(Lru/elementcraft/commons/__libraries__/okio/Path;Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   100: aload           12
        //   102: swap           
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            59
        //   112: aload           destination$iv
        //   114: checkcast       Ljava/util/List;
        //   117: astore          paths
        //   119: aload           paths
        //   121: invokestatic    kotlin/collections/CollectionsKt.sort:(Ljava/util/List;)V
        //   124: aload           paths
        //   126: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 02 FF 00 3B 00 09 07 00 02 07 00 67 07 00 67 07 00 7F 00 07 00 7A 07 00 81 01 07 00 87 00 00 34
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public List<Path> listOrNull(@NotNull final Path dir) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "dir"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* dir */
        //     8: ldc             "listOrNull"
        //    10: ldc             "dir"
        //    12: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.onPathParameter:(Lru/elementcraft/commons/__libraries__/okio/Path;Ljava/lang/String;Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    15: astore_2        /* dir */
        //    16: aload_0         /* this */
        //    17: getfield        ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.delegate:Lru/elementcraft/commons/__libraries__/okio/FileSystem;
        //    20: aload_2         /* dir */
        //    21: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileSystem.listOrNull:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List;
        //    24: dup            
        //    25: ifnonnull       31
        //    28: pop            
        //    29: aconst_null    
        //    30: areturn        
        //    31: astore_3        /* result */
        //    32: aload_3         /* result */
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore          5
        //    38: new             Ljava/util/ArrayList;
        //    41: dup            
        //    42: invokespecial   java/util/ArrayList.<init>:()V
        //    45: checkcast       Ljava/util/List;
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          6
        //    53: nop            
        //    54: iconst_0       
        //    55: istore          $i$f$mapTo
        //    57: aload           $this$mapTo$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          8
        //    66: aload           8
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            119
        //    76: aload           8
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          item$iv
        //    85: aload           destination$iv
        //    87: aload           item$iv
        //    89: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //    92: astore          10
        //    94: astore          12
        //    96: iconst_0       
        //    97: istore          $i$a$-mapTo-ForwardingFileSystem$listOrNull$paths$1
        //    99: aload_0         /* this */
        //   100: aload           it
        //   102: ldc             "listOrNull"
        //   104: invokevirtual   ru/elementcraft/commons/__libraries__/okio/ForwardingFileSystem.onPathResult:(Lru/elementcraft/commons/__libraries__/okio/Path;Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   107: aload           12
        //   109: swap           
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            66
        //   119: aload           destination$iv
        //   121: checkcast       Ljava/util/List;
        //   124: astore          paths
        //   126: aload           paths
        //   128: invokestatic    kotlin/collections/CollectionsKt.sort:(Ljava/util/List;)V
        //   131: aload           paths
        //   133: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 03 FF 00 1F 00 03 07 00 02 07 00 67 07 00 67 00 01 07 00 7F FF 00 22 00 09 07 00 02 07 00 67 07 00 67 07 00 7F 00 07 00 7A 07 00 81 01 07 00 87 00 00 34
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Sequence<Path> listRecursively(@NotNull final Path dir, final boolean followSymlinks) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        final Path dir2 = this.onPathParameter(dir, "listRecursively", "dir");
        final Sequence result = this.delegate.listRecursively(dir2, followSymlinks);
        return SequencesKt___SequencesKt.map((Sequence<?>)result, (Function1<? super Object, ? extends Path>)new ForwardingFileSystem$listRecursively.ForwardingFileSystem$listRecursively$1(this));
    }
    
    @NotNull
    @Override
    public FileHandle openReadOnly(@NotNull final Path file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        final Path file2 = this.onPathParameter(file, "openReadOnly", "file");
        return this.delegate.openReadOnly(file2);
    }
    
    @NotNull
    @Override
    public FileHandle openReadWrite(@NotNull final Path file, final boolean mustCreate, final boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        final Path file2 = this.onPathParameter(file, "openReadWrite", "file");
        return this.delegate.openReadWrite(file2, mustCreate, mustExist);
    }
    
    @NotNull
    @Override
    public Source source(@NotNull final Path file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        final Path file2 = this.onPathParameter(file, "source", "file");
        return this.delegate.source(file2);
    }
    
    @NotNull
    @Override
    public Sink sink(@NotNull final Path file, final boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        final Path file2 = this.onPathParameter(file, "sink", "file");
        return this.delegate.sink(file2, mustCreate);
    }
    
    @NotNull
    @Override
    public Sink appendingSink(@NotNull final Path file, final boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        final Path file2 = this.onPathParameter(file, "appendingSink", "file");
        return this.delegate.appendingSink(file2, mustExist);
    }
    
    @Override
    public void createDirectory(@NotNull final Path dir, final boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        final Path dir2 = this.onPathParameter(dir, "createDirectory", "dir");
        this.delegate.createDirectory(dir2, mustCreate);
    }
    
    @Override
    public void atomicMove(@NotNull final Path source, @NotNull final Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        final Path source2 = this.onPathParameter(source, "atomicMove", "source");
        final Path target2 = this.onPathParameter(target, "atomicMove", "target");
        this.delegate.atomicMove(source2, target2);
    }
    
    @Override
    public void delete(@NotNull final Path path, final boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        final Path path2 = this.onPathParameter(path, "delete", "path");
        this.delegate.delete(path2, mustExist);
    }
    
    @Override
    public void createSymlink(@NotNull final Path source, @NotNull final Path target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        final Path source2 = this.onPathParameter(source, "createSymlink", "source");
        final Path target2 = this.onPathParameter(target, "createSymlink", "target");
        this.delegate.createSymlink(source2, target2);
    }
    
    @NotNull
    @Override
    public String toString() {
        return Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName() + '(' + this.delegate + ')';
    }
}

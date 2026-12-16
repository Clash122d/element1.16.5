// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Reflection;
import java.io.InterruptedIOException;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collection;
import java.nio.channels.FileChannel;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.nio.file.NoSuchFileException;
import java.io.FileNotFoundException;
import java.nio.file.LinkOption;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.nio.file.FileSystem;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J \u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\nH\u0002J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\f\u0010#\u001a\u00020$*\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/NioFileSystemWrappingFileSystem;", "Lru/elementcraft/commons/__libraries__/okio/NioSystemFileSystem;", "nioFileSystem", "Ljava/nio/file/FileSystem;", "(Ljava/nio/file/FileSystem;)V", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "Lru/elementcraft/commons/__libraries__/okio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "throwOnFailure", "listOrNull", "metadataOrNull", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "openReadOnly", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "openReadWrite", "sink", "Lru/elementcraft/commons/__libraries__/okio/Source;", "toString", "", "resolve", "Ljava/nio/file/Path;", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nNioFileSystemWrappingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,192:1\n1620#2,3:193\n1#3:196\n37#4,2:197\n37#4,2:199\n37#4,2:201\n*S KotlinDebug\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n*L\n77#1:193,3\n104#1:197,2\n125#1:199,2\n138#1:201,2\n*E\n" })
public final class NioFileSystemWrappingFileSystem extends NioSystemFileSystem
{
    @NotNull
    private final java.nio.file.FileSystem nioFileSystem;
    
    public NioFileSystemWrappingFileSystem(@NotNull final java.nio.file.FileSystem nioFileSystem) {
        Intrinsics.checkNotNullParameter(nioFileSystem, "nioFileSystem");
        this.nioFileSystem = nioFileSystem;
    }
    
    private final java.nio.file.Path resolve(final Path $this$resolve) {
        final java.nio.file.Path path = this.nioFileSystem.getPath($this$resolve.toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
    
    @NotNull
    @Override
    public Path canonicalize(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            final Path.Companion companion = Path.Companion;
            final java.nio.file.Path realPath = this.resolve(path).toRealPath(new LinkOption[0]);
            Intrinsics.checkNotNullExpressionValue(realPath, "toRealPath(...)");
            return Path.Companion.get$default(companion, realPath, false, 1, null);
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }
    
    @Nullable
    @Override
    public FileMetadata metadataOrNull(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.metadataOrNull(this.resolve(path));
    }
    
    @NotNull
    @Override
    public List<Path> list(@NotNull final Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        final List<Path> list = this.list(dir, true);
        Intrinsics.checkNotNull(list);
        return list;
    }
    
    @Nullable
    @Override
    public List<Path> listOrNull(@NotNull final Path dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return this.list(dir, false);
    }
    
    private final List<Path> list(final Path dir, final boolean throwOnFailure) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* dir */
        //     2: invokespecial   ru/elementcraft/commons/__libraries__/okio/NioFileSystemWrappingFileSystem.resolve:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/nio/file/Path;
        //     5: astore_3        /* nioDir */
        //     6: nop            
        //     7: aload_3         /* nioDir */
        //     8: aconst_null    
        //     9: iconst_1       
        //    10: aconst_null    
        //    11: invokestatic    kotlin/io/path/PathsKt.listDirectoryEntries$default:(Ljava/nio/file/Path;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;
        //    14: astore          5
        //    16: goto            100
        //    19: astore          e
        //    21: iload_2         /* throwOnFailure */
        //    22: ifeq            98
        //    25: aload_3         /* nioDir */
        //    26: iconst_0       
        //    27: anewarray       Ljava/nio/file/LinkOption;
        //    30: dup            
        //    31: arraylength    
        //    32: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    35: checkcast       [Ljava/nio/file/LinkOption;
        //    38: invokestatic    java/nio/file/Files.exists:(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
        //    41: ifne            71
        //    44: new             Ljava/io/FileNotFoundException;
        //    47: dup            
        //    48: new             Ljava/lang/StringBuilder;
        //    51: dup            
        //    52: invokespecial   java/lang/StringBuilder.<init>:()V
        //    55: ldc             "no such file: "
        //    57: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    60: aload_1         /* dir */
        //    61: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    64: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    67: invokespecial   java/io/FileNotFoundException.<init>:(Ljava/lang/String;)V
        //    70: athrow         
        //    71: new             Ljava/io/IOException;
        //    74: dup            
        //    75: new             Ljava/lang/StringBuilder;
        //    78: dup            
        //    79: invokespecial   java/lang/StringBuilder.<init>:()V
        //    82: ldc             "failed to list "
        //    84: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    87: aload_1         /* dir */
        //    88: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    91: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    94: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //    97: athrow         
        //    98: aconst_null    
        //    99: areturn        
        //   100: aload           5
        //   102: astore          entries
        //   104: aload           entries
        //   106: checkcast       Ljava/lang/Iterable;
        //   109: astore          6
        //   111: new             Ljava/util/ArrayList;
        //   114: dup            
        //   115: invokespecial   java/util/ArrayList.<init>:()V
        //   118: checkcast       Ljava/util/List;
        //   121: checkcast       Ljava/util/Collection;
        //   124: astore          7
        //   126: nop            
        //   127: iconst_0       
        //   128: istore          $i$f$mapTo
        //   130: aload           $this$mapTo$iv
        //   132: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   137: astore          9
        //   139: aload           9
        //   141: invokeinterface java/util/Iterator.hasNext:()Z
        //   146: ifeq            195
        //   149: aload           9
        //   151: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   156: astore          item$iv
        //   158: aload           destination$iv
        //   160: aload           item$iv
        //   162: checkcast       Ljava/nio/file/Path;
        //   165: astore          11
        //   167: astore          13
        //   169: iconst_0       
        //   170: istore          $i$a$-mapTo-NioFileSystemWrappingFileSystem$list$result$1
        //   172: getstatic       ru/elementcraft/commons/__libraries__/okio/Path.Companion:Lru/elementcraft/commons/__libraries__/okio/Path$Companion;
        //   175: aload           entry
        //   177: iconst_0       
        //   178: iconst_1       
        //   179: aconst_null    
        //   180: invokestatic    ru/elementcraft/commons/__libraries__/okio/Path$Companion.get$default:(Lru/elementcraft/commons/__libraries__/okio/Path$Companion;Ljava/nio/file/Path;ZILjava/lang/Object;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   183: aload           13
        //   185: swap           
        //   186: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   191: pop            
        //   192: goto            139
        //   195: aload           destination$iv
        //   197: checkcast       Ljava/util/List;
        //   200: astore          result
        //   202: aload           result
        //   204: invokestatic    kotlin/collections/CollectionsKt.sort:(Ljava/util/List;)V
        //   207: aload           result
        //   209: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;Z)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 06 FF 00 13 00 04 07 00 02 07 00 3A 01 07 00 69 00 01 07 00 99 FE 00 33 00 00 07 00 99 1A FF 00 01 00 06 07 00 02 07 00 3A 01 07 00 69 00 07 00 B4 00 00 FF 00 26 00 0A 07 00 02 07 00 3A 01 07 00 69 07 00 B4 07 00 B4 07 00 B6 07 00 BB 01 07 00 C1 00 00 37
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  6      16     19     100    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public FileHandle openReadOnly(@NotNull final Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        FileChannel open;
        try {
            open = FileChannel.open(this.resolve(file), StandardOpenOption.READ);
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException("no such file: " + file);
        }
        final FileChannel channel = open;
        final boolean readWrite = false;
        Intrinsics.checkNotNull(channel);
        return new NioFileSystemFileHandle(readWrite, channel);
    }
    
    @NotNull
    @Override
    public FileHandle openReadWrite(@NotNull final Path file, final boolean mustCreate, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustCreate && mustExist) {
            final int n = 0;
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.".toString());
        }
        final List $this$openReadWrite_u24lambda_u242;
        final List builder = $this$openReadWrite_u24lambda_u242 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        final int n2 = 0;
        $this$openReadWrite_u24lambda_u242.add(StandardOpenOption.READ);
        $this$openReadWrite_u24lambda_u242.add(StandardOpenOption.WRITE);
        if (mustCreate) {
            $this$openReadWrite_u24lambda_u242.add(StandardOpenOption.CREATE_NEW);
        }
        else if (!mustExist) {
            $this$openReadWrite_u24lambda_u242.add(StandardOpenOption.CREATE);
        }
        final List openOptions = CollectionsKt__CollectionsJVMKt.build((List<Object>)builder);
        FileChannel open;
        try {
            final java.nio.file.Path resolve = this.resolve(file);
            final Collection $this$toTypedArray$iv = openOptions;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            final StandardOpenOption[] original = thisCollection$iv.toArray(new StandardOpenOption[0]);
            open = FileChannel.open(resolve, (OpenOption[])Arrays.copyOf(original, original.length));
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException("no such file: " + file);
        }
        final FileChannel channel = open;
        final boolean readWrite = true;
        Intrinsics.checkNotNull(channel);
        return new NioFileSystemFileHandle(readWrite, channel);
    }
    
    @NotNull
    @Override
    public Source source(@NotNull final Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            final java.nio.file.Path resolve = this.resolve(file);
            final OpenOption[] original = new OpenOption[0];
            final InputStream inputStream = Files.newInputStream(resolve, (OpenOption[])Arrays.copyOf(original, original.length));
            Intrinsics.checkNotNullExpressionValue(inputStream, "newInputStream(this, *options)");
            return Okio.source(inputStream);
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }
    
    @NotNull
    @Override
    public Sink sink(@NotNull final Path file, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(file, "file");
        final List $this$sink_u24lambda_u243;
        final List builder = $this$sink_u24lambda_u243 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        final int n = 0;
        if (mustCreate) {
            $this$sink_u24lambda_u243.add(StandardOpenOption.CREATE_NEW);
        }
        final List openOptions = CollectionsKt__CollectionsJVMKt.build((List<Object>)builder);
        try {
            final java.nio.file.Path resolve = this.resolve(file);
            final Collection $this$toTypedArray$iv = openOptions;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            final StandardOpenOption[] original = thisCollection$iv.toArray(new StandardOpenOption[0]);
            final OpenOption[] original2 = Arrays.copyOf(original, original.length);
            final OutputStream outputStream = Files.newOutputStream(resolve, (OpenOption[])Arrays.copyOf(original2, original2.length));
            Intrinsics.checkNotNullExpressionValue(outputStream, "newOutputStream(this, *options)");
            return Okio.sink(outputStream);
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }
    
    @NotNull
    @Override
    public Sink appendingSink(@NotNull final Path file, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        final List $this$appendingSink_u24lambda_u244;
        final List builder = $this$appendingSink_u24lambda_u244 = CollectionsKt__CollectionsJVMKt.createListBuilder();
        final int n = 0;
        $this$appendingSink_u24lambda_u244.add(StandardOpenOption.APPEND);
        if (!mustExist) {
            $this$appendingSink_u24lambda_u244.add(StandardOpenOption.CREATE);
        }
        final List openOptions = CollectionsKt__CollectionsJVMKt.build((List<Object>)builder);
        final java.nio.file.Path resolve = this.resolve(file);
        final Collection $this$toTypedArray$iv = openOptions;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final StandardOpenOption[] original = thisCollection$iv.toArray(new StandardOpenOption[0]);
        final OpenOption[] original2 = Arrays.copyOf(original, original.length);
        final OutputStream outputStream = Files.newOutputStream(resolve, (OpenOption[])Arrays.copyOf(original2, original2.length));
        Intrinsics.checkNotNullExpressionValue(outputStream, "newOutputStream(this, *options)");
        return Okio.sink(outputStream);
    }
    
    @Override
    public void createDirectory(@NotNull final Path dir, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        final FileMetadata metadataOrNull = this.metadataOrNull(dir);
        final boolean alreadyExist = metadataOrNull != null && metadataOrNull.isDirectory();
        if (alreadyExist && mustCreate) {
            throw new IOException(dir + " already exists.");
        }
        try {
            final java.nio.file.Path resolve = this.resolve(dir);
            final FileAttribute[] original = new FileAttribute[0];
            Intrinsics.checkNotNullExpressionValue(Files.createDirectory(resolve, (FileAttribute<?>[])Arrays.copyOf(original, original.length)), "createDirectory(this, *attributes)");
        }
        catch (final IOException e) {
            if (alreadyExist) {
                return;
            }
            throw new IOException("failed to create directory: " + dir, e);
        }
    }
    
    @Override
    public void atomicMove(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            final java.nio.file.Path resolve = this.resolve(source);
            final java.nio.file.Path resolve2 = this.resolve(target);
            final CopyOption[] original = { StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING };
            Intrinsics.checkNotNullExpressionValue(Files.move(resolve, resolve2, (CopyOption[])Arrays.copyOf(original, original.length)), "move(this, target, *options)");
        }
        catch (final NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
        catch (final UnsupportedOperationException e2) {
            throw new IOException("atomic move not supported");
        }
    }
    
    @Override
    public void delete(@NotNull final Path path, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        final java.nio.file.Path nioPath = this.resolve(path);
        try {
            Files.delete(nioPath);
        }
        catch (final NoSuchFileException e) {
            if (mustExist) {
                throw new FileNotFoundException("no such file: " + path);
            }
        }
        catch (final IOException e2) {
            final java.nio.file.Path path2 = nioPath;
            final LinkOption[] original = new LinkOption[0];
            if (Files.exists(path2, (LinkOption[])Arrays.copyOf(original, original.length))) {
                throw new IOException("failed to delete " + path);
            }
        }
    }
    
    @Override
    public void createSymlink(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        final java.nio.file.Path resolve = this.resolve(source);
        final java.nio.file.Path resolve2 = this.resolve(target);
        final FileAttribute[] original = new FileAttribute[0];
        Intrinsics.checkNotNullExpressionValue(Files.createSymbolicLink(resolve, resolve2, (FileAttribute<?>[])Arrays.copyOf(original, original.length)), "createSymbolicLink(this, target, *attributes)");
    }
    
    @NotNull
    @Override
    public String toString() {
        final String simpleName = Reflection.getOrCreateKotlinClass(this.nioFileSystem.getClass()).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }
}

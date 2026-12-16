// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import java.io.InterruptedIOException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\f\u0010!\u001a\u00020\n*\u00020\u0006H\u0002J\f\u0010\"\u001a\u00020\n*\u00020\u0006H\u0002¨\u0006#" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/JvmSystemFileSystem;", "Lru/elementcraft/commons/__libraries__/okio/FileSystem;", "()V", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "Lru/elementcraft/commons/__libraries__/okio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "throwOnFailure", "listOrNull", "metadataOrNull", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "openReadOnly", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "openReadWrite", "sink", "Lru/elementcraft/commons/__libraries__/okio/Source;", "toString", "", "requireCreate", "requireExist", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nJvmSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,158:1\n11400#2,3:159\n*S KotlinDebug\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n*L\n77#1:159,3\n*E\n" })
public class JvmSystemFileSystem extends FileSystem
{
    @NotNull
    @Override
    public Path canonicalize(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        final File canonicalFile = path.toFile().getCanonicalFile();
        if (!canonicalFile.exists()) {
            throw new FileNotFoundException("no such file");
        }
        final Path.Companion companion = Path.Companion;
        Intrinsics.checkNotNull(canonicalFile);
        return Path.Companion.get$default(companion, canonicalFile, false, 1, null);
    }
    
    @Nullable
    @Override
    public FileMetadata metadataOrNull(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        final File file = path.toFile();
        final boolean isRegularFile = file.isFile();
        final boolean isDirectory = file.isDirectory();
        final long lastModifiedAtMillis = file.lastModified();
        final long size = file.length();
        if (!isRegularFile && !isDirectory && lastModifiedAtMillis == 0L && size == 0L && !file.exists()) {
            return null;
        }
        return new FileMetadata(isRegularFile, isDirectory, null, size, null, lastModifiedAtMillis, null, null, 128, null);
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
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.toFile:()Ljava/io/File;
        //     4: astore_3        /* file */
        //     5: aload_3         /* file */
        //     6: invokevirtual   java/io/File.list:()[Ljava/lang/String;
        //     9: astore          entries
        //    11: aload           entries
        //    13: ifnonnull       83
        //    16: iload_2         /* throwOnFailure */
        //    17: ifeq            81
        //    20: aload_3         /* file */
        //    21: invokevirtual   java/io/File.exists:()Z
        //    24: ifne            54
        //    27: new             Ljava/io/FileNotFoundException;
        //    30: dup            
        //    31: new             Ljava/lang/StringBuilder;
        //    34: dup            
        //    35: invokespecial   java/lang/StringBuilder.<init>:()V
        //    38: ldc             "no such file: "
        //    40: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    43: aload_1         /* dir */
        //    44: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    47: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    50: invokespecial   java/io/FileNotFoundException.<init>:(Ljava/lang/String;)V
        //    53: athrow         
        //    54: new             Ljava/io/IOException;
        //    57: dup            
        //    58: new             Ljava/lang/StringBuilder;
        //    61: dup            
        //    62: invokespecial   java/lang/StringBuilder.<init>:()V
        //    65: ldc             "failed to list "
        //    67: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    70: aload_1         /* dir */
        //    71: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    74: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    77: invokespecial   java/io/IOException.<init>:(Ljava/lang/String;)V
        //    80: athrow         
        //    81: aconst_null    
        //    82: areturn        
        //    83: aload           entries
        //    85: astore          6
        //    87: new             Ljava/util/ArrayList;
        //    90: dup            
        //    91: invokespecial   java/util/ArrayList.<init>:()V
        //    94: checkcast       Ljava/util/List;
        //    97: checkcast       Ljava/util/Collection;
        //   100: astore          7
        //   102: nop            
        //   103: iconst_0       
        //   104: istore          $i$f$mapTo
        //   106: iconst_0       
        //   107: istore          9
        //   109: aload           $this$mapTo$iv
        //   111: arraylength    
        //   112: istore          10
        //   114: iload           9
        //   116: iload           10
        //   118: if_icmpge       165
        //   121: aload           $this$mapTo$iv
        //   123: iload           9
        //   125: aaload         
        //   126: astore          item$iv
        //   128: aload           destination$iv
        //   130: aload           item$iv
        //   132: astore          12
        //   134: astore          14
        //   136: iconst_0       
        //   137: istore          $i$a$-mapTo-JvmSystemFileSystem$list$result$1
        //   139: aload_1         /* dir */
        //   140: aload           it
        //   142: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   145: aload           it
        //   147: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.resolve:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   150: aload           14
        //   152: swap           
        //   153: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   158: pop            
        //   159: iinc            9, 1
        //   162: goto            114
        //   165: aload           destination$iv
        //   167: checkcast       Ljava/util/List;
        //   170: astore          result
        //   172: aload           result
        //   174: invokestatic    kotlin/collections/CollectionsKt.sort:(Ljava/util/List;)V
        //   177: aload           result
        //   179: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;Z)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 05 FD 00 36 07 00 4C 07 00 A1 1A 01 FF 00 1E 00 0B 07 00 02 07 00 38 01 07 00 4C 07 00 A1 00 07 00 A1 07 00 AD 01 01 01 00 00 32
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
        return new JvmFileHandle(false, new RandomAccessFile(file.toFile(), "r"));
    }
    
    @NotNull
    @Override
    public FileHandle openReadWrite(@NotNull final Path file, final boolean mustCreate, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustCreate && mustExist) {
            final int n = 0;
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.".toString());
        }
        if (mustCreate) {
            this.requireCreate(file);
        }
        if (mustExist) {
            this.requireExist(file);
        }
        return new JvmFileHandle(true, new RandomAccessFile(file.toFile(), "rw"));
    }
    
    @NotNull
    @Override
    public Source source(@NotNull final Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return Okio.source(file.toFile());
    }
    
    @NotNull
    @Override
    public Sink sink(@NotNull final Path file, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustCreate) {
            this.requireCreate(file);
        }
        return Okio.sink$default(file.toFile(), false, 1, null);
    }
    
    @NotNull
    @Override
    public Sink appendingSink(@NotNull final Path file, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (mustExist) {
            this.requireExist(file);
        }
        return Okio.sink(file.toFile(), true);
    }
    
    @Override
    public void createDirectory(@NotNull final Path dir, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        final FileMetadata metadataOrNull = this.metadataOrNull(dir);
        final boolean alreadyExist = metadataOrNull != null && metadataOrNull.isDirectory();
        if (!alreadyExist) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (mustCreate) {
            throw new IOException(dir + " already exists.");
        }
    }
    
    @Override
    public void atomicMove(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        final boolean renamed = source.toFile().renameTo(target.toFile());
        if (!renamed) {
            throw new IOException("failed to move " + source + " to " + target);
        }
    }
    
    @Override
    public void delete(@NotNull final Path path, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        final File file = path.toFile();
        final boolean deleted = file.delete();
        if (!deleted) {
            if (file.exists()) {
                throw new IOException("failed to delete " + path);
            }
            if (mustExist) {
                throw new FileNotFoundException("no such file: " + path);
            }
        }
    }
    
    @Override
    public void createSymlink(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("unsupported");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JvmSystemFileSystem";
    }
    
    private final void requireExist(final Path $this$requireExist) {
        if (!this.exists($this$requireExist)) {
            throw new IOException($this$requireExist + " doesn't exist.");
        }
    }
    
    private final void requireCreate(final Path $this$requireCreate) {
        if (this.exists($this$requireCreate)) {
            throw new IOException($this$requireCreate + " already exists.");
        }
    }
}

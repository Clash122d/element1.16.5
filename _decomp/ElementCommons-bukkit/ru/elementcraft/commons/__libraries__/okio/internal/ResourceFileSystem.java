// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio.internal;

import ru.elementcraft.commons.__libraries__.okio.ZipFileSystem;
import kotlin.jvm.functions.Function1;
import java.net.URI;
import kotlin.TuplesKt;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.okio.Sink;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import ru.elementcraft.commons.__libraries__.okio.Source;
import ru.elementcraft.commons.__libraries__.okio.FileMetadata;
import java.io.IOException;
import java.util.Iterator;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.okio.FileHandle;
import org.jetbrains.annotations.Nullable;
import kotlin.Pair;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.okio.Path;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.okio.FileSystem;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001c\u001a\u00020\u000bH\u0016J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u000bH\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J \u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u001e\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n0\t*\u00020\u0003H\u0002J\u001a\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n*\u00020+H\u0002J\u001a\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n*\u00020+H\u0002J\f\u0010-\u001a\u00020.*\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem;", "Lru/elementcraft/commons/__libraries__/okio/FileSystem;", "classLoader", "Ljava/lang/ClassLoader;", "indexEagerly", "", "systemFileSystem", "(Ljava/lang/ClassLoader;ZLokio/FileSystem;)V", "roots", "", "Lkotlin/Pair;", "Lru/elementcraft/commons/__libraries__/okio/Path;", "getRoots", "()Ljava/util/List;", "roots$delegate", "Lkotlin/Lazy;", "appendingSink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "file", "mustExist", "atomicMove", "", "source", "target", "canonicalize", "path", "canonicalizeInternal", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "listOrNull", "metadataOrNull", "Lru/elementcraft/commons/__libraries__/okio/FileMetadata;", "openReadOnly", "Lru/elementcraft/commons/__libraries__/okio/FileHandle;", "openReadWrite", "sink", "Lru/elementcraft/commons/__libraries__/okio/Source;", "toClasspathRoots", "toFileRoot", "Ljava/net/URL;", "toJarRoot", "toRelativePath", "", "Companion", "ru.elementcraft.commons.__libraries__.okio" })
@SourceDebugExtension({ "SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n766#2:211\n857#2,2:212\n1549#2:214\n1620#2,3:215\n766#2:218\n857#2,2:219\n1549#2:221\n1620#2,3:222\n1603#2,9:225\n1855#2:234\n1856#2:236\n1612#2:237\n1603#2,9:238\n1855#2:247\n1856#2:249\n1612#2:250\n1#3:235\n1#3:248\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n74#1:211\n74#1:212,2\n75#1:214\n75#1:215,3\n90#1:218\n90#1:219,2\n91#1:221\n91#1:222,3\n173#1:225,9\n173#1:234\n173#1:236\n173#1:237\n174#1:238,9\n174#1:247\n174#1:249\n174#1:250\n173#1:235\n174#1:248\n*E\n" })
public final class ResourceFileSystem extends FileSystem
{
    @NotNull
    private static final Companion Companion;
    @NotNull
    private final ClassLoader classLoader;
    @NotNull
    private final FileSystem systemFileSystem;
    @NotNull
    private final Lazy roots$delegate;
    @NotNull
    private static final Path ROOT;
    
    public ResourceFileSystem(@NotNull final ClassLoader classLoader, final boolean indexEagerly, @NotNull final FileSystem systemFileSystem) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(systemFileSystem, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = systemFileSystem;
        this.roots$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new ResourceFileSystem$roots.ResourceFileSystem$roots$2(this));
        if (indexEagerly) {
            this.getRoots().size();
        }
    }
    
    private final List<Pair<FileSystem, Path>> getRoots() {
        return this.roots$delegate.getValue();
    }
    
    @NotNull
    @Override
    public Path canonicalize(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.canonicalizeInternal(path);
    }
    
    private final Path canonicalizeInternal(final Path path) {
        return ResourceFileSystem.ROOT.resolve(path, true);
    }
    
    @NotNull
    @Override
    public List<Path> list(@NotNull final Path dir) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "dir"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* dir */
        //     8: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.toRelativePath:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/lang/String;
        //    11: astore_2        /* relativePath */
        //    12: new             Ljava/util/LinkedHashSet;
        //    15: dup            
        //    16: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    19: checkcast       Ljava/util/Set;
        //    22: astore_3        /* result */
        //    23: iconst_0       
        //    24: istore          foundAny
        //    26: aload_0         /* this */
        //    27: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.getRoots:()Ljava/util/List;
        //    30: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    35: astore          5
        //    37: aload           5
        //    39: invokeinterface java/util/Iterator.hasNext:()Z
        //    44: ifeq            322
        //    47: aload           5
        //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    54: checkcast       Lkotlin/Pair;
        //    57: astore          6
        //    59: aload           6
        //    61: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    64: checkcast       Lru/elementcraft/commons/__libraries__/okio/FileSystem;
        //    67: astore          fileSystem
        //    69: aload           6
        //    71: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    74: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //    77: astore          base
        //    79: nop            
        //    80: aload_3         /* result */
        //    81: checkcast       Ljava/util/Collection;
        //    84: astore          9
        //    86: aload           fileSystem
        //    88: aload           base
        //    90: aload_2         /* relativePath */
        //    91: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.resolve:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    94: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileSystem.list:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List;
        //    97: checkcast       Ljava/lang/Iterable;
        //   100: astore          10
        //   102: nop            
        //   103: iconst_0       
        //   104: istore          $i$f$filter
        //   106: aload           $this$filter$iv
        //   108: astore          12
        //   110: new             Ljava/util/ArrayList;
        //   113: dup            
        //   114: invokespecial   java/util/ArrayList.<init>:()V
        //   117: checkcast       Ljava/util/Collection;
        //   120: astore          destination$iv$iv
        //   122: iconst_0       
        //   123: istore          $i$f$filterTo
        //   125: aload           $this$filterTo$iv$iv
        //   127: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   132: astore          15
        //   134: aload           15
        //   136: invokeinterface java/util/Iterator.hasNext:()Z
        //   141: ifeq            187
        //   144: aload           15
        //   146: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   151: astore          element$iv$iv
        //   153: aload           element$iv$iv
        //   155: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //   158: astore          it
        //   160: iconst_0       
        //   161: istore          $i$a$-filter-ResourceFileSystem$list$1
        //   163: getstatic       ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.Companion:Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;
        //   166: aload           it
        //   168: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion.access$keepPath:(Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;Lru/elementcraft/commons/__libraries__/okio/Path;)Z
        //   171: ifeq            134
        //   174: aload           destination$iv$iv
        //   176: aload           element$iv$iv
        //   178: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   183: pop            
        //   184: goto            134
        //   187: aload           destination$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: checkcast       Ljava/lang/Iterable;
        //   196: astore          10
        //   198: nop            
        //   199: iconst_0       
        //   200: istore          $i$f$map
        //   202: aload           $this$map$iv
        //   204: astore          12
        //   206: new             Ljava/util/ArrayList;
        //   209: dup            
        //   210: aload           $this$map$iv
        //   212: bipush          10
        //   214: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   217: invokespecial   java/util/ArrayList.<init>:(I)V
        //   220: checkcast       Ljava/util/Collection;
        //   223: astore          destination$iv$iv
        //   225: iconst_0       
        //   226: istore          $i$f$mapTo
        //   228: aload           $this$mapTo$iv$iv
        //   230: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   235: astore          15
        //   237: aload           15
        //   239: invokeinterface java/util/Iterator.hasNext:()Z
        //   244: ifeq            292
        //   247: aload           15
        //   249: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   254: astore          item$iv$iv
        //   256: aload           destination$iv$iv
        //   258: aload           item$iv$iv
        //   260: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //   263: astore          17
        //   265: astore          19
        //   267: iconst_0       
        //   268: istore          $i$a$-map-ResourceFileSystem$list$2
        //   270: getstatic       ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.Companion:Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;
        //   273: aload           it
        //   275: aload           base
        //   277: invokevirtual   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion.removeBase:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   280: aload           19
        //   282: swap           
        //   283: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   288: pop            
        //   289: goto            237
        //   292: aload           destination$iv$iv
        //   294: checkcast       Ljava/util/List;
        //   297: nop            
        //   298: checkcast       Ljava/lang/Iterable;
        //   301: astore          10
        //   303: aload           9
        //   305: aload           10
        //   307: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   310: pop            
        //   311: iconst_1       
        //   312: istore          foundAny
        //   314: goto            37
        //   317: astore          9
        //   319: goto            37
        //   322: iload           foundAny
        //   324: ifne            354
        //   327: new             Ljava/io/FileNotFoundException;
        //   330: dup            
        //   331: new             Ljava/lang/StringBuilder;
        //   334: dup            
        //   335: invokespecial   java/lang/StringBuilder.<init>:()V
        //   338: ldc             "file not found: "
        //   340: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   343: aload_1         /* dir */
        //   344: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   347: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   350: invokespecial   java/io/FileNotFoundException.<init>:(Ljava/lang/String;)V
        //   353: athrow         
        //   354: aload_3         /* result */
        //   355: checkcast       Ljava/lang/Iterable;
        //   358: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   361: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 08 FF 00 25 00 06 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 00 00 FF 00 60 00 10 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 07 00 AD 07 00 04 07 00 45 07 00 B5 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 A4 00 00 34 31 36 FF 00 18 00 09 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 07 00 AD 07 00 04 07 00 45 00 01 07 00 93 F8 00 04 1F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  79     314    317    322    Ljava/io/IOException;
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
        //     8: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.toRelativePath:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/lang/String;
        //    11: astore_2        /* relativePath */
        //    12: new             Ljava/util/LinkedHashSet;
        //    15: dup            
        //    16: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    19: checkcast       Ljava/util/Set;
        //    22: astore_3        /* result */
        //    23: iconst_0       
        //    24: istore          foundAny
        //    26: aload_0         /* this */
        //    27: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.getRoots:()Ljava/util/List;
        //    30: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //    35: astore          5
        //    37: aload           5
        //    39: invokeinterface java/util/Iterator.hasNext:()Z
        //    44: ifeq            330
        //    47: aload           5
        //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    54: checkcast       Lkotlin/Pair;
        //    57: astore          6
        //    59: aload           6
        //    61: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    64: checkcast       Lru/elementcraft/commons/__libraries__/okio/FileSystem;
        //    67: astore          fileSystem
        //    69: aload           6
        //    71: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    74: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //    77: astore          base
        //    79: aload           fileSystem
        //    81: aload           base
        //    83: aload_2         /* relativePath */
        //    84: invokevirtual   ru/elementcraft/commons/__libraries__/okio/Path.resolve:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //    87: invokevirtual   ru/elementcraft/commons/__libraries__/okio/FileSystem.listOrNull:(Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List;
        //    90: astore          10
        //    92: aload           10
        //    94: ifnull          303
        //    97: aload           10
        //    99: checkcast       Ljava/lang/Iterable;
        //   102: astore          11
        //   104: nop            
        //   105: iconst_0       
        //   106: istore          $i$f$filter
        //   108: aload           $this$filter$iv
        //   110: astore          13
        //   112: new             Ljava/util/ArrayList;
        //   115: dup            
        //   116: invokespecial   java/util/ArrayList.<init>:()V
        //   119: checkcast       Ljava/util/Collection;
        //   122: astore          destination$iv$iv
        //   124: iconst_0       
        //   125: istore          $i$f$filterTo
        //   127: aload           $this$filterTo$iv$iv
        //   129: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   134: astore          16
        //   136: aload           16
        //   138: invokeinterface java/util/Iterator.hasNext:()Z
        //   143: ifeq            189
        //   146: aload           16
        //   148: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   153: astore          element$iv$iv
        //   155: aload           element$iv$iv
        //   157: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //   160: astore          it
        //   162: iconst_0       
        //   163: istore          $i$a$-filter-ResourceFileSystem$listOrNull$baseResult$1
        //   165: getstatic       ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.Companion:Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;
        //   168: aload           it
        //   170: invokestatic    ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion.access$keepPath:(Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;Lru/elementcraft/commons/__libraries__/okio/Path;)Z
        //   173: ifeq            136
        //   176: aload           destination$iv$iv
        //   178: aload           element$iv$iv
        //   180: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   185: pop            
        //   186: goto            136
        //   189: aload           destination$iv$iv
        //   191: checkcast       Ljava/util/List;
        //   194: nop            
        //   195: checkcast       Ljava/lang/Iterable;
        //   198: astore          11
        //   200: nop            
        //   201: iconst_0       
        //   202: istore          $i$f$map
        //   204: aload           $this$map$iv
        //   206: astore          13
        //   208: new             Ljava/util/ArrayList;
        //   211: dup            
        //   212: aload           $this$map$iv
        //   214: bipush          10
        //   216: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   219: invokespecial   java/util/ArrayList.<init>:(I)V
        //   222: checkcast       Ljava/util/Collection;
        //   225: astore          destination$iv$iv
        //   227: iconst_0       
        //   228: istore          $i$f$mapTo
        //   230: aload           $this$mapTo$iv$iv
        //   232: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   237: astore          16
        //   239: aload           16
        //   241: invokeinterface java/util/Iterator.hasNext:()Z
        //   246: ifeq            294
        //   249: aload           16
        //   251: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   256: astore          item$iv$iv
        //   258: aload           destination$iv$iv
        //   260: aload           item$iv$iv
        //   262: checkcast       Lru/elementcraft/commons/__libraries__/okio/Path;
        //   265: astore          18
        //   267: astore          20
        //   269: iconst_0       
        //   270: istore          $i$a$-map-ResourceFileSystem$listOrNull$baseResult$2
        //   272: getstatic       ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.Companion:Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;
        //   275: aload           it
        //   277: aload           base
        //   279: invokevirtual   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion.removeBase:(Lru/elementcraft/commons/__libraries__/okio/Path;Lru/elementcraft/commons/__libraries__/okio/Path;)Lru/elementcraft/commons/__libraries__/okio/Path;
        //   282: aload           20
        //   284: swap           
        //   285: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   290: pop            
        //   291: goto            239
        //   294: aload           destination$iv$iv
        //   296: checkcast       Ljava/util/List;
        //   299: nop            
        //   300: goto            304
        //   303: aconst_null    
        //   304: astore          baseResult
        //   306: aload           baseResult
        //   308: ifnull          37
        //   311: aload_3         /* result */
        //   312: checkcast       Ljava/util/Collection;
        //   315: aload           baseResult
        //   317: checkcast       Ljava/lang/Iterable;
        //   320: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   323: pop            
        //   324: iconst_1       
        //   325: istore          foundAny
        //   327: goto            37
        //   330: iload           foundAny
        //   332: ifeq            345
        //   335: aload_3         /* result */
        //   336: checkcast       Ljava/lang/Iterable;
        //   339: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   342: goto            346
        //   345: aconst_null    
        //   346: areturn        
        //    Signature:
        //  (Lru/elementcraft/commons/__libraries__/okio/Path;)Ljava/util/List<Lru/elementcraft/commons/__libraries__/okio/Path;>;
        //    StackMapTable: 00 0A FF 00 25 00 06 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 00 00 FF 00 62 00 11 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 07 00 AD 07 00 04 07 00 45 00 07 00 70 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 A4 00 00 34 31 36 FF 00 08 00 0B 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 07 00 AD 07 00 04 07 00 45 00 07 00 70 00 00 40 07 00 70 FF 00 19 00 06 07 00 02 07 00 45 07 00 A2 07 00 9C 01 07 00 A4 00 00 0E 40 07 00 70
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
        if (!ResourceFileSystem.Companion.keepPath(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        final String relativePath = this.toRelativePath(file);
        for (final Pair pair : this.getRoots()) {
            final FileSystem fileSystem = (FileSystem)pair.component1();
            final Path base = (Path)pair.component2();
            try {
                return fileSystem.openReadOnly(base.resolve(relativePath));
            }
            catch (final FileNotFoundException ex) {
                continue;
            }
            break;
        }
        throw new FileNotFoundException("file not found: " + file);
    }
    
    @NotNull
    @Override
    public FileHandle openReadWrite(@NotNull final Path file, final boolean mustCreate, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("resources are not writable");
    }
    
    @Nullable
    @Override
    public FileMetadata metadataOrNull(@NotNull final Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!ResourceFileSystem.Companion.keepPath(path)) {
            return null;
        }
        final String relativePath = this.toRelativePath(path);
        for (final Pair pair : this.getRoots()) {
            final FileSystem fileSystem = (FileSystem)pair.component1();
            final Path base = (Path)pair.component2();
            final FileMetadata metadataOrNull = fileSystem.metadataOrNull(base.resolve(relativePath));
            if (metadataOrNull == null) {
                continue;
            }
            return metadataOrNull;
        }
        return null;
    }
    
    @NotNull
    @Override
    public Source source(@NotNull final Path file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!ResourceFileSystem.Companion.keepPath(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        final Path relativePath = Path.resolve$default(ResourceFileSystem.ROOT, file, false, 2, null).relativeTo(ResourceFileSystem.ROOT);
        final InputStream resourceAsStream = this.classLoader.getResourceAsStream(relativePath.toString());
        if (resourceAsStream != null) {
            final Source source = Okio.source(resourceAsStream);
            if (source != null) {
                return source;
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }
    
    @NotNull
    @Override
    public Sink sink(@NotNull final Path file, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }
    
    @NotNull
    @Override
    public Sink appendingSink(@NotNull final Path file, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }
    
    @Override
    public void createDirectory(@NotNull final Path dir, final boolean mustCreate) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }
    
    @Override
    public void atomicMove(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }
    
    @Override
    public void delete(@NotNull final Path path, final boolean mustExist) {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }
    
    @Override
    public void createSymlink(@NotNull final Path source, @NotNull final Path target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }
    
    private final String toRelativePath(final Path $this$toRelativePath) {
        final Path canonicalThis = this.canonicalizeInternal($this$toRelativePath);
        return canonicalThis.relativeTo(ResourceFileSystem.ROOT).toString();
    }
    
    private final List<Pair<FileSystem, Path>> toClasspathRoots(final ClassLoader $this$toClasspathRoots) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           ""
        //     4: invokevirtual   java/lang/ClassLoader.getResources:(Ljava/lang/String;)Ljava/util/Enumeration;
        //     7: dup            
        //     8: ldc_w           "getResources(...)"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: invokestatic    java/util/Collections.list:(Ljava/util/Enumeration;)Ljava/util/ArrayList;
        //    17: dup            
        //    18: ldc_w           "list(this)"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: checkcast       Ljava/util/List;
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_2       
        //    31: nop            
        //    32: iconst_0       
        //    33: istore_3        /* $i$f$mapNotNull */
        //    34: aload_2         /* $this$mapNotNull$iv */
        //    35: astore          4
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: invokespecial   java/util/ArrayList.<init>:()V
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          destination$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$mapNotNullTo
        //    52: aload           $this$mapNotNullTo$iv$iv
        //    54: astore          $this$forEach$iv$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$forEach
        //    59: aload           $this$forEach$iv$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          9
        //    68: aload           9
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            142
        //    78: aload           9
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv$iv
        //    87: aload           element$iv$iv$iv
        //    89: astore          element$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    94: aload           element$iv$iv
        //    96: checkcast       Ljava/net/URL;
        //    99: astore          it
        //   101: iconst_0       
        //   102: istore          $i$a$-mapNotNull-ResourceFileSystem$toClasspathRoots$1
        //   104: aload_0         /* this */
        //   105: aload           it
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   110: aload           it
        //   112: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.toFileRoot:(Ljava/net/URL;)Lkotlin/Pair;
        //   115: dup            
        //   116: ifnull          137
        //   119: astore          it$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   124: aload           destination$iv$iv
        //   126: aload           it$iv$iv
        //   128: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   133: pop            
        //   134: goto            138
        //   137: pop            
        //   138: nop            
        //   139: goto            68
        //   142: nop            
        //   143: aload           destination$iv$iv
        //   145: checkcast       Ljava/util/List;
        //   148: nop            
        //   149: checkcast       Ljava/util/Collection;
        //   152: aload_1         /* $this$toClasspathRoots */
        //   153: ldc_w           "META-INF/MANIFEST.MF"
        //   156: invokevirtual   java/lang/ClassLoader.getResources:(Ljava/lang/String;)Ljava/util/Enumeration;
        //   159: dup            
        //   160: ldc_w           "getResources(...)"
        //   163: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   166: invokestatic    java/util/Collections.list:(Ljava/util/Enumeration;)Ljava/util/ArrayList;
        //   169: dup            
        //   170: ldc_w           "list(this)"
        //   173: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   176: checkcast       Ljava/util/List;
        //   179: checkcast       Ljava/lang/Iterable;
        //   182: astore_2       
        //   183: astore          17
        //   185: iconst_0       
        //   186: istore_3        /* $i$f$mapNotNull */
        //   187: aload_2         /* $this$mapNotNull$iv */
        //   188: astore          4
        //   190: new             Ljava/util/ArrayList;
        //   193: dup            
        //   194: invokespecial   java/util/ArrayList.<init>:()V
        //   197: checkcast       Ljava/util/Collection;
        //   200: astore          destination$iv$iv
        //   202: iconst_0       
        //   203: istore          $i$f$mapNotNullTo
        //   205: aload           $this$mapNotNullTo$iv$iv
        //   207: astore          $this$forEach$iv$iv$iv
        //   209: iconst_0       
        //   210: istore          $i$f$forEach
        //   212: aload           $this$forEach$iv$iv$iv
        //   214: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   219: astore          9
        //   221: aload           9
        //   223: invokeinterface java/util/Iterator.hasNext:()Z
        //   228: ifeq            295
        //   231: aload           9
        //   233: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   238: astore          element$iv$iv$iv
        //   240: aload           element$iv$iv$iv
        //   242: astore          element$iv$iv
        //   244: iconst_0       
        //   245: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   247: aload           element$iv$iv
        //   249: checkcast       Ljava/net/URL;
        //   252: astore          it
        //   254: iconst_0       
        //   255: istore          $i$a$-mapNotNull-ResourceFileSystem$toClasspathRoots$2
        //   257: aload_0         /* this */
        //   258: aload           it
        //   260: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   263: aload           it
        //   265: invokespecial   ru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem.toJarRoot:(Ljava/net/URL;)Lkotlin/Pair;
        //   268: dup            
        //   269: ifnull          290
        //   272: astore          it$iv$iv
        //   274: iconst_0       
        //   275: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   277: aload           destination$iv$iv
        //   279: aload           it$iv$iv
        //   281: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   286: pop            
        //   287: goto            291
        //   290: pop            
        //   291: nop            
        //   292: goto            221
        //   295: nop            
        //   296: aload           destination$iv$iv
        //   298: checkcast       Ljava/util/List;
        //   301: nop            
        //   302: aload           17
        //   304: swap           
        //   305: checkcast       Ljava/lang/Iterable;
        //   308: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   311: areturn        
        //    Signature:
        //  (Ljava/lang/ClassLoader;)Ljava/util/List<Lkotlin/Pair<Lru/elementcraft/commons/__libraries__/okio/FileSystem;Lru/elementcraft/commons/__libraries__/okio/Path;>;>;
        //    StackMapTable: 00 08 FF 00 44 00 0A 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 00 00 FF 00 44 00 0F 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 07 01 35 07 01 35 01 07 01 55 01 00 01 07 00 AD 00 FF 00 03 00 0A 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 00 00 FF 00 4E 00 12 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 00 00 00 00 00 00 00 07 00 B5 00 00 FF 00 44 00 12 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 07 01 35 07 01 35 01 07 01 55 01 00 00 07 00 B5 00 01 07 00 AD 00 FF 00 03 00 12 07 00 02 07 00 76 07 00 BC 01 07 00 BC 07 00 B5 01 07 00 BC 01 07 00 A4 00 00 00 00 00 00 00 07 00 B5 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Pair<FileSystem, Path> toFileRoot(final URL $this$toFileRoot) {
        if (!Intrinsics.areEqual($this$toFileRoot.getProtocol(), "file")) {
            return null;
        }
        return TuplesKt.to(this.systemFileSystem, Path.Companion.get$default(Path.Companion, new File($this$toFileRoot.toURI()), false, 1, null));
    }
    
    private final Pair<FileSystem, Path> toJarRoot(final URL $this$toJarRoot) {
        final String string = $this$toJarRoot.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String urlString = string;
        if (!StringsKt__StringsJVMKt.startsWith$default(urlString, "jar:file:", false, 2, null)) {
            return null;
        }
        final int suffixStart = StringsKt__StringsKt.lastIndexOf$default(urlString, "!", 0, false, 6, null);
        if (suffixStart == -1) {
            return null;
        }
        final Path.Companion companion = Path.Companion;
        final String substring = urlString.substring(4, suffixStart);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        final Path path = Path.Companion.get$default(companion, new File(URI.create(substring)), false, 1, null);
        final ZipFileSystem zip = ZipFilesKt.openZip(path, this.systemFileSystem, (Function1<? super ZipEntry, Boolean>)ResourceFileSystem$toJarRoot$zip.ResourceFileSystem$toJarRoot$zip$1.INSTANCE);
        return (Pair<FileSystem, Path>)TuplesKt.to(zip, ResourceFileSystem.ROOT);
    }
    
    public static final /* synthetic */ Path access$getROOT$cp() {
        return ResourceFileSystem.ROOT;
    }
    
    static {
        Companion = new Companion(null);
        ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/internal/ResourceFileSystem$Companion;", "", "()V", "ROOT", "Lru/elementcraft/commons/__libraries__/okio/Path;", "getROOT", "()Lokio/Path;", "keepPath", "", "path", "removeBase", "base", "ru.elementcraft.commons.__libraries__.okio" })
    private static final class Companion
    {
        @NotNull
        public final Path getROOT() {
            return ResourceFileSystem.access$getROOT$cp();
        }
        
        @NotNull
        public final Path removeBase(@NotNull final Path $this$removeBase, @NotNull final Path base) {
            Intrinsics.checkNotNullParameter($this$removeBase, "<this>");
            Intrinsics.checkNotNullParameter(base, "base");
            final String prefix = base.toString();
            return this.getROOT().resolve(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.removePrefix($this$removeBase.toString(), prefix), '\\', '/', false, 4, null));
        }
        
        private final boolean keepPath(final Path path) {
            return !StringsKt__StringsJVMKt.endsWith(path.name(), ".class", true);
        }
    }
}

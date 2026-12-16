// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.io;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 5, xi = 49, d1 = { "\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u000b\u001a\u00020\f*\u00020\bH\u0002¢\u0006\u0002\b\r\u001a\u001c\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0002H\u0000\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0002*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\u0007\u001a\u00020\b*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013" }, d2 = { "isRooted", "", "Ljava/io/File;", "(Ljava/io/File;)Z", "root", "getRoot", "(Ljava/io/File;)Ljava/io/File;", "rootName", "", "getRootName", "(Ljava/io/File;)Ljava/lang/String;", "getRootLength", "", "getRootLength$FilesKt__FilePathComponentsKt", "subPath", "beginIndex", "endIndex", "toComponents", "Lxyz/jpenilla/announcerplus/lib/kotlin/io/FilePathComponents;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" }, xs = "xyz/jpenilla/announcerplus/lib/kotlin/io/FilesKt")
@SourceDebugExtension({ "SMAP\nFilePathComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1557#2:149\n1628#2,3:150\n*S KotlinDebug\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n*L\n133#1:149\n133#1:150,3\n*E\n" })
class FilesKt__FilePathComponentsKt
{
    private static final int getRootLength$FilesKt__FilePathComponentsKt(final String $this$getRootLength) {
        int first = StringsKt__StringsKt.indexOf$default($this$getRootLength, File.separatorChar, 0, false, 4, null);
        if (first == 0) {
            if ($this$getRootLength.length() > 1 && $this$getRootLength.charAt(1) == File.separatorChar) {
                first = StringsKt__StringsKt.indexOf$default($this$getRootLength, File.separatorChar, 2, false, 4, null);
                if (first >= 0) {
                    first = StringsKt__StringsKt.indexOf$default($this$getRootLength, File.separatorChar, first + 1, false, 4, null);
                    if (first >= 0) {
                        return first + 1;
                    }
                    return $this$getRootLength.length();
                }
            }
            return 1;
        }
        if (first > 0 && $this$getRootLength.charAt(first - 1) == ':') {
            return ++first;
        }
        if (first == -1 && StringsKt__StringsKt.endsWith$default($this$getRootLength, ':', false, 2, null)) {
            return $this$getRootLength.length();
        }
        return 0;
    }
    
    @NotNull
    public static final String getRootName(@NotNull final File $this$rootName) {
        Intrinsics.checkNotNullParameter($this$rootName, "<this>");
        final String path = $this$rootName.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        final String s = path;
        final int beginIndex = 0;
        final String path2 = $this$rootName.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        final String substring = s.substring(beginIndex, getRootLength$FilesKt__FilePathComponentsKt(path2));
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
    
    @NotNull
    public static final File getRoot(@NotNull final File $this$root) {
        Intrinsics.checkNotNullParameter($this$root, "<this>");
        return new File(getRootName($this$root));
    }
    
    public static final boolean isRooted(@NotNull final File $this$isRooted) {
        Intrinsics.checkNotNullParameter($this$isRooted, "<this>");
        final String path = $this$isRooted.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return getRootLength$FilesKt__FilePathComponentsKt(path) > 0;
    }
    
    @NotNull
    public static final FilePathComponents toComponents(@NotNull final File $this$toComponents) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$toComponents */
        //     7: invokevirtual   java/io/File.getPath:()Ljava/lang/String;
        //    10: astore_1        /* path */
        //    11: aload_1         /* path */
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    15: aload_1         /* path */
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/FilesKt__FilePathComponentsKt.getRootLength$FilesKt__FilePathComponentsKt:(Ljava/lang/String;)I
        //    19: istore_2        /* rootLength */
        //    20: aload_1         /* path */
        //    21: astore          4
        //    23: iconst_0       
        //    24: istore          5
        //    26: aload           4
        //    28: iload           5
        //    30: iload_2         /* rootLength */
        //    31: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //    34: dup            
        //    35: ldc             "substring(...)"
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: astore_3        /* rootName */
        //    41: aload_1         /* path */
        //    42: iload_2         /* rootLength */
        //    43: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //    46: dup            
        //    47: ldc             "substring(...)"
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    52: astore          subPath
        //    54: aload           subPath
        //    56: checkcast       Ljava/lang/CharSequence;
        //    59: invokeinterface java/lang/CharSequence.length:()I
        //    64: ifne            71
        //    67: iconst_1       
        //    68: goto            72
        //    71: iconst_0       
        //    72: ifeq            81
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    78: goto            211
        //    81: aload           subPath
        //    83: checkcast       Ljava/lang/CharSequence;
        //    86: iconst_1       
        //    87: newarray        C
        //    89: astore          6
        //    91: aload           6
        //    93: iconst_0       
        //    94: getstatic       java/io/File.separatorChar:C
        //    97: castore        
        //    98: aload           6
        //   100: iconst_0       
        //   101: iconst_0       
        //   102: bipush          6
        //   104: aconst_null    
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
        //   108: checkcast       Ljava/lang/Iterable;
        //   111: astore          $this$map$iv
        //   113: iconst_0       
        //   114: istore          $i$f$map
        //   116: aload           $this$map$iv
        //   118: astore          8
        //   120: new             Ljava/util/ArrayList;
        //   123: dup            
        //   124: aload           $this$map$iv
        //   126: bipush          10
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   131: invokespecial   java/util/ArrayList.<init>:(I)V
        //   134: checkcast       Ljava/util/Collection;
        //   137: astore          destination$iv$iv
        //   139: iconst_0       
        //   140: istore          $i$f$mapTo
        //   142: aload           $this$mapTo$iv$iv
        //   144: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   149: astore          11
        //   151: aload           11
        //   153: invokeinterface java/util/Iterator.hasNext:()Z
        //   158: ifeq            205
        //   161: aload           11
        //   163: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   168: astore          item$iv$iv
        //   170: aload           destination$iv$iv
        //   172: aload           item$iv$iv
        //   174: checkcast       Ljava/lang/String;
        //   177: astore          13
        //   179: astore          15
        //   181: iconst_0       
        //   182: istore          $i$a$-map-FilesKt__FilePathComponentsKt$toComponents$list$1
        //   184: new             Ljava/io/File;
        //   187: dup            
        //   188: aload           p0
        //   190: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //   193: aload           15
        //   195: swap           
        //   196: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   201: pop            
        //   202: goto            151
        //   205: aload           destination$iv$iv
        //   207: checkcast       Ljava/util/List;
        //   210: nop            
        //   211: astore          list
        //   213: new             Lxyz/jpenilla/announcerplus/lib/kotlin/io/FilePathComponents;
        //   216: dup            
        //   217: new             Ljava/io/File;
        //   220: dup            
        //   221: aload_3         /* rootName */
        //   222: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //   225: aload           list
        //   227: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/io/FilePathComponents.<init>:(Ljava/io/File;Ljava/util/List;)V
        //   230: areturn        
        //    StackMapTable: 00 06 FF 00 47 00 06 07 00 2D 07 00 39 01 07 00 39 07 00 39 01 00 00 40 01 08 FF 00 45 00 0C 07 00 2D 07 00 39 01 07 00 39 07 00 39 01 07 00 82 01 07 00 82 07 00 8D 01 07 00 93 00 00 35 FF 00 05 00 06 07 00 2D 07 00 39 01 07 00 39 07 00 39 01 00 01 07 00 A1
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final File subPath(@NotNull final File $this$subPath, final int beginIndex, final int endIndex) {
        Intrinsics.checkNotNullParameter($this$subPath, "<this>");
        return toComponents($this$subPath).subPath(beginIndex, endIndex);
    }
    
    public FilesKt__FilePathComponentsKt() {
    }
}

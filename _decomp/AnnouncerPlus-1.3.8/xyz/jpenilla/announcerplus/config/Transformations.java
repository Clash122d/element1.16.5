// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation.TransformAction;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/config/Transformations;", "", "<init>", "()V", "upgradeSoundsString", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/TransformAction;", "getUpgradeSoundsString", "()Lorg/spongepowered/configurate/transformation/TransformAction;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nTransformations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformations.kt\nxyz/jpenilla/announcerplus/config/Transformations\n+ 2 ConfigurationNodeExtensions.kt\norg/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt\n+ 3 ObjectMapping.kt\norg/spongepowered/configurate/kotlin/ObjectMappingKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n61#2:43\n76#3:44\n1557#4:45\n1628#4,3:46\n*S KotlinDebug\n*F\n+ 1 Transformations.kt\nxyz/jpenilla/announcerplus/config/Transformations\n*L\n34#1:43\n34#1:44\n35#1:45\n35#1:46,3\n*E\n" })
public final class Transformations
{
    @NotNull
    public static final Transformations INSTANCE;
    @NotNull
    private static final TransformAction upgradeSoundsString;
    
    private Transformations() {
    }
    
    @NotNull
    public final TransformAction getUpgradeSoundsString() {
        return Transformations.upgradeSoundsString;
    }
    
    private static final Object[] upgradeSoundsString$lambda$1(final NodePath p0, final ConfigurationNode value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //     4: aload_1         /* value */
        //     5: astore          $this$get$iv
        //     7: iconst_0       
        //     8: istore          $i$f$get
        //    10: aload           $this$get$iv
        //    12: iconst_0       
        //    13: istore          $i$f$typeTokenOf
        //    15: new             Lxyz/jpenilla/announcerplus/config/Transformations$upgradeSoundsString$lambda$1$$inlined$get$1;
        //    18: dup            
        //    19: invokespecial   xyz/jpenilla/announcerplus/config/Transformations$upgradeSoundsString$lambda$1$$inlined$get$1.<init>:()V
        //    22: checkcast       Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;
        //    25: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.get:(Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;)Ljava/lang/Object;
        //    30: checkcast       Ljava/lang/String;
        //    33: dup            
        //    34: ifnull          66
        //    37: checkcast       Ljava/lang/CharSequence;
        //    40: iconst_1       
        //    41: anewarray       Ljava/lang/String;
        //    44: astore          5
        //    46: aload           5
        //    48: iconst_0       
        //    49: ldc             ","
        //    51: aastore        
        //    52: aload           5
        //    54: iconst_0       
        //    55: iconst_0       
        //    56: bipush          6
        //    58: aconst_null    
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;
        //    62: dup            
        //    63: ifnonnull       70
        //    66: pop            
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    70: astore_2        /* soundStrings */
        //    71: aload_2         /* soundStrings */
        //    72: checkcast       Ljava/lang/Iterable;
        //    75: astore          $this$map$iv
        //    77: iconst_0       
        //    78: istore          $i$f$map
        //    80: aload           $this$map$iv
        //    82: astore          6
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: aload           $this$map$iv
        //    90: bipush          10
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    95: invokespecial   java/util/ArrayList.<init>:(I)V
        //    98: checkcast       Ljava/util/Collection;
        //   101: astore          destination$iv$iv
        //   103: iconst_0       
        //   104: istore          $i$f$mapTo
        //   106: aload           $this$mapTo$iv$iv
        //   108: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   113: astore          9
        //   115: aload           9
        //   117: invokeinterface java/util/Iterator.hasNext:()Z
        //   122: ifeq            173
        //   125: aload           9
        //   127: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   132: astore          item$iv$iv
        //   134: aload           destination$iv$iv
        //   136: aload           item$iv$iv
        //   138: checkcast       Ljava/lang/String;
        //   141: astore          11
        //   143: astore          13
        //   145: iconst_0       
        //   146: istore          $i$a$-map-Transformations$upgradeSoundsString$1$sounds$1
        //   148: aload           it
        //   150: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/key/Key.key:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/key/Key;
        //   153: getstatic       xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound$Source.MASTER:Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound$Source;
        //   156: fconst_1       
        //   157: fconst_1       
        //   158: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.sound:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/key/Key;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound$Source;FF)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;
        //   161: aload           13
        //   163: swap           
        //   164: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   169: pop            
        //   170: goto            115
        //   173: aload           destination$iv$iv
        //   175: checkcast       Ljava/util/List;
        //   178: nop            
        //   179: astore_3        /* sounds */
        //   180: aload_1         /* value */
        //   181: ldc             Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;.class
        //   183: aload_3         /* sounds */
        //   184: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.setList:(Ljava/lang/Class;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   189: pop            
        //   190: aconst_null    
        //   191: areturn        
        //    StackMapTable: 00 04 FF 00 42 00 07 07 00 4A 07 00 38 00 00 07 00 38 00 01 00 01 07 00 04 43 07 00 52 FF 00 2C 00 0A 07 00 4A 07 00 38 07 00 52 00 07 00 54 01 07 00 54 07 00 5F 01 07 00 65 00 00 39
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
    
    static {
        INSTANCE = new Transformations();
        upgradeSoundsString = Transformations::upgradeSoundsString$lambda$1;
    }
}

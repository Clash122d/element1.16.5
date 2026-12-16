// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.handler;

import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import org.jetbrains.annotations.Nullable;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020	J\u0006\u0010
                                                   \u001a\u00020	R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometHologramHandler;", "", "comet", "Lru/elementcraft/comets/comet/Comet;", "<init>", "(Lru/elementcraft/comets/comet/Comet;)V", "hologram", "Leu/decentsoftware/holograms/api/holograms/Hologram;", "create", "", "remove", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometHologramHandler.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometHologramHandler.kt
                        ru/elementcraft/comets/watcher/handler/CometHologramHandler
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,29:1
                        1557#2:30
                        1628#2,3:31
                        1863#2,2:34
                        *S KotlinDebug
                        *F
                        + 1 CometHologramHandler.kt
                        ru/elementcraft/comets/watcher/handler/CometHologramHandler
                        *L
                        21#1:30
                        21#1:31,3
                        22#1:34,2
                        *E
                        """ })
public final class CometHologramHandler
{
    @NotNull
    private final Comet comet;
    @Nullable
    private Hologram hologram;
    
    @Inject
    public CometHologramHandler(@Assisted @NotNull final Comet comet) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        this.comet = comet;
    }
    
    public final void create() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: bipush          12
        //     3: invokestatic    ru/elementcraft/commons/__libraries__/org/apache/commons/lang3/RandomStringUtils.randomAlphabetic:(I)Ljava/lang/String;
        //     6: aload_0         /* this */
        //     7: getfield        ru/elementcraft/comets/watcher/handler/CometHologramHandler.comet:Lru/elementcraft/comets/comet/Comet;
        //    10: invokevirtual   ru/elementcraft/comets/comet/Comet.getCraterCenter:()Lorg/bukkit/Location;
        //    13: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //    16: ldc2_w          0.5
        //    19: ldc2_w          8.5
        //    22: ldc2_w          0.5
        //    25: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //    28: invokestatic    eu/decentsoftware/holograms/api/DHAPI.createHologram:(Ljava/lang/String;Lorg/bukkit/Location;)Leu/decentsoftware/holograms/api/holograms/Hologram;
        //    31: putfield        ru/elementcraft/comets/watcher/handler/CometHologramHandler.hologram:Leu/decentsoftware/holograms/api/holograms/Hologram;
        //    34: aload_0         /* this */
        //    35: getfield        ru/elementcraft/comets/watcher/handler/CometHologramHandler.comet:Lru/elementcraft/comets/comet/Comet;
        //    38: invokevirtual   ru/elementcraft/comets/comet/Comet.getConfig:()Lru/elementcraft/comets/configuration/CometConfiguration;
        //    41: invokevirtual   ru/elementcraft/comets/configuration/CometConfiguration.getHologramContents:()Ljava/util/List;
        //    44: checkcast       Ljava/lang/Iterable;
        //    47: astore_1       
        //    48: nop            
        //    49: iconst_0       
        //    50: istore_2        /* $i$f$map */
        //    51: aload_1         /* $this$map$iv */
        //    52: astore_3       
        //    53: new             Ljava/util/ArrayList;
        //    56: dup            
        //    57: aload_1         /* $this$map$iv */
        //    58: bipush          10
        //    60: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapTo
        //    74: aload_3         /* $this$mapTo$iv$iv */
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          6
        //    82: aload           6
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            140
        //    92: aload           6
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          item$iv$iv
        //   101: aload           destination$iv$iv
        //   103: aload           item$iv$iv
        //   105: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   108: astore          8
        //   110: astore          10
        //   112: iconst_0       
        //   113: istore          $i$a$-map-CometHologramHandler$create$1
        //   115: invokestatic    net/kyori/adventure/platform/bukkit/BukkitComponentSerializer.legacy:()Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;
        //   118: aload           it
        //   120: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper.getComponent:()Lnet/kyori/adventure/text/Component;
        //   123: invokeinterface net/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer.serialize:(Lnet/kyori/adventure/text/Component;)Ljava/lang/String;
        //   128: aload           10
        //   130: swap           
        //   131: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   136: pop            
        //   137: goto            82
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: nop            
        //   146: checkcast       Ljava/lang/Iterable;
        //   149: astore_1       
        //   150: nop            
        //   151: iconst_0       
        //   152: istore_2        /* $i$f$forEach */
        //   153: aload_1         /* $this$forEach$iv */
        //   154: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   159: astore_3       
        //   160: aload_3        
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            201
        //   169: aload_3        
        //   170: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   175: astore          element$iv
        //   177: aload           element$iv
        //   179: checkcast       Ljava/lang/String;
        //   182: astore          it
        //   184: iconst_0       
        //   185: istore          $i$a$-forEach-CometHologramHandler$create$2
        //   187: aload_0         /* this */
        //   188: getfield        ru/elementcraft/comets/watcher/handler/CometHologramHandler.hologram:Leu/decentsoftware/holograms/api/holograms/Hologram;
        //   191: aload           it
        //   193: invokestatic    eu/decentsoftware/holograms/api/DHAPI.addHologramLine:(Leu/decentsoftware/holograms/api/holograms/Hologram;Ljava/lang/String;)Leu/decentsoftware/holograms/api/holograms/HologramLine;
        //   196: pop            
        //   197: nop            
        //   198: goto            160
        //   201: nop            
        //   202: return         
        //    StackMapTable: 00 04 FF 00 52 00 07 07 00 02 07 00 5C 01 07 00 5C 07 00 69 01 07 00 6F 00 00 39 FF 00 13 00 05 07 00 02 07 00 5C 01 07 00 6F 07 00 04 00 00 28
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
    
    public final void remove() {
        final Hologram hologram = this.hologram;
        if (hologram != null) {
            hologram.delete();
        }
    }
}

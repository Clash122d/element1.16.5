// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.serializer;

import java.util.List;
import java.util.Set;
import net.kyori.adventure.bossbar.BossBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.configuration.configurate.type.BossBarConfiguration;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016J"\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BossBarConfigurationSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        BossBarConfigurationSerializer.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 BossBarConfigurationSerializer.kt
                        ru/elementcraft/commons/paper/configuration/configurate/serializer/BossBarConfigurationSerializer
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,33:1
                        1#2:34
                        *E
                        """ })
public final class BossBarConfigurationSerializer extends ConfigurateSerializer<BossBarConfiguration>
{
    @Inject
    public BossBarConfigurationSerializer() {
        super(Reflection.getOrCreateKotlinClass(BossBarConfiguration.class));
    }
    
    @NotNull
    @Override
    public BossBarConfiguration deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* node */
        //     7: ldc             "node"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* node */
        //    13: iconst_1       
        //    14: anewarray       Ljava/lang/Object;
        //    17: astore_3       
        //    18: aload_3        
        //    19: iconst_0       
        //    20: ldc             "content"
        //    22: aastore        
        //    23: aload_3        
        //    24: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;
        //    29: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.getString:()Ljava/lang/String;
        //    34: dup            
        //    35: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    38: aload_2         /* node */
        //    39: iconst_1       
        //    40: anewarray       Ljava/lang/Object;
        //    43: astore_3       
        //    44: aload_3        
        //    45: iconst_0       
        //    46: ldc             "progress"
        //    48: aastore        
        //    49: aload_3        
        //    50: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;
        //    55: ldc             NaN
        //    57: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.getFloat:(F)F
        //    62: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //    65: astore_3       
        //    66: aload_3        
        //    67: checkcast       Ljava/lang/Number;
        //    70: invokevirtual   java/lang/Number.floatValue:()F
        //    73: fstore          4
        //    75: astore          6
        //    77: iconst_0       
        //    78: istore          $i$a$-takeUnless-BossBarConfigurationSerializer$deserialize$1
        //    80: fload           it
        //    82: invokestatic    java/lang/Float.isNaN:(F)Z
        //    85: nop            
        //    86: istore          7
        //    88: aload           6
        //    90: iload           7
        //    92: ifne            99
        //    95: aload_3        
        //    96: goto            100
        //    99: aconst_null    
        //   100: aload_2         /* node */
        //   101: iconst_1       
        //   102: anewarray       Ljava/lang/Object;
        //   105: astore          4
        //   107: aload           4
        //   109: iconst_0       
        //   110: ldc             "color"
        //   112: aastore        
        //   113: aload           4
        //   115: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;
        //   120: dup            
        //   121: ldc             "node(...)"
        //   123: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   126: ldc             Lnet/kyori/adventure/bossbar/BossBar$Color;.class
        //   128: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   131: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt.get:(Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;)Ljava/lang/Object;
        //   134: dup            
        //   135: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   138: checkcast       Lnet/kyori/adventure/bossbar/BossBar$Color;
        //   141: aload_2         /* node */
        //   142: iconst_1       
        //   143: anewarray       Ljava/lang/Object;
        //   146: astore          4
        //   148: aload           4
        //   150: iconst_0       
        //   151: ldc             "overlay"
        //   153: aastore        
        //   154: aload           4
        //   156: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;
        //   161: dup            
        //   162: ldc             "node(...)"
        //   164: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   167: ldc             Lnet/kyori/adventure/bossbar/BossBar$Overlay;.class
        //   169: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   172: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt.get:(Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;)Ljava/lang/Object;
        //   175: dup            
        //   176: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   179: checkcast       Lnet/kyori/adventure/bossbar/BossBar$Overlay;
        //   182: aload_2         /* node */
        //   183: iconst_1       
        //   184: anewarray       Ljava/lang/Object;
        //   187: astore          5
        //   189: aload           5
        //   191: iconst_0       
        //   192: ldc             "flags"
        //   194: aastore        
        //   195: aload           5
        //   197: invokeinterface ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;
        //   202: dup            
        //   203: ldc             "node(...)"
        //   205: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   208: ldc             Lnet/kyori/adventure/bossbar/BossBar$Flag;.class
        //   210: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   213: invokestatic    ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt.getList:(Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;Lkotlin/reflect/KClass;)Ljava/util/List;
        //   216: dup            
        //   217: ifnull          229
        //   220: checkcast       Ljava/lang/Iterable;
        //   223: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   226: goto            231
        //   229: pop            
        //   230: aconst_null    
        //   231: astore          8
        //   233: astore          9
        //   235: astore          10
        //   237: astore          11
        //   239: astore          12
        //   241: new             Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;
        //   244: dup            
        //   245: aload           12
        //   247: aload           11
        //   249: aload           10
        //   251: aload           9
        //   253: aload           8
        //   255: invokespecial   ru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration.<init>:(Ljava/lang/String;Ljava/lang/Float;Lnet/kyori/adventure/bossbar/BossBar$Color;Lnet/kyori/adventure/bossbar/BossBar$Overlay;Ljava/util/Set;)V
        //   258: areturn        
        //    MethodParameters:
        //  Name  Flags  
        //  ----  -----
        //  type  
        //  node  
        //    StackMapTable: 00 04 FF 00 63 00 08 07 00 02 07 00 6E 07 00 4A 07 00 5E 02 01 07 00 70 01 00 01 07 00 70 FF 00 00 00 08 07 00 02 07 00 6E 07 00 4A 07 00 5E 02 01 07 00 70 01 00 02 07 00 70 07 00 5E FF 00 80 00 08 07 00 02 07 00 6E 07 00 4A 07 00 5E 07 00 8F 07 00 8F 07 00 70 01 00 05 07 00 70 07 00 5E 07 00 24 07 00 2C 07 00 91 FF 00 01 00 08 07 00 02 07 00 6E 07 00 4A 07 00 5E 07 00 8F 07 00 8F 07 00 70 01 00 05 07 00 70 07 00 5E 07 00 24 07 00 2C 07 00 93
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
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final BossBarConfiguration obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        node.node("content").set((obj != null) ? obj.getContent() : null);
        node.node("progress").set((obj != null) ? obj.getProgress() : null);
        node.node("color").set((obj != null) ? obj.getColor() : null);
        node.node("overlay").set((obj != null) ? obj.getOverlay() : null);
        final ConfigurationNode node2 = node.node("flags");
        final Class<BossBar.Flag> elementType = BossBar.Flag.class;
        List<Object> list = null;
        Label_0213: {
            if (obj != null) {
                final Set<BossBar.Flag> flags = obj.getFlags();
                if (flags != null) {
                    list = CollectionsKt___CollectionsKt.toList((Iterable<?>)flags);
                    break Label_0213;
                }
            }
            list = null;
        }
        node2.setList((Class<Object>)elementType, list);
    }
}

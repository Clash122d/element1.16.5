// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.dailytasks.service;

import kotlin.Unit;
import kotlinx.serialization.json.JsonBuilder;
import java.nio.file.Path;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.json.Json;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001c
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u0002H	"\u0006\b\u0000\u0010	\u0018\u00012\u0006\u0010
                                                   \u001a\u00020\u000bH\u0086\b¢\u0006\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006""" }, d2 = { "Lru/elementcraft/dailytasks/service/SerializationService;", "", "<init>", "()V", "processor", "Lkotlinx/serialization/json/Json;", "getProcessor", "()Lkotlinx/serialization/json/Json;", "decode", "T", "source", "Ljava/nio/file/Path;", "(Ljava/nio/file/Path;)Ljava/lang/Object;", "element-daily-tasks" })
@SourceDebugExtension({ """
                        SMAP
                        SerializationService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SerializationService.kt
                        ru/elementcraft/dailytasks/service/SerializationService
                        + 2 Json.kt
                        kotlinx/serialization/json/Json
                        + 3 SerializersModuleBuilders.kt
                        kotlinx/serialization/modules/SerializersModuleBuildersKt
                        *L
                        1#1,34:1
                        147#2:35
                        31#3,2:36
                        243#3:38
                        33#3:39
                        *S KotlinDebug
                        *F
                        + 1 SerializationService.kt
                        ru/elementcraft/dailytasks/service/SerializationService
                        *L
                        32#1:35
                        23#1:36,2
                        24#1:38
                        23#1:39
                        *E
                        """ })
public final class SerializationService
{
    @NotNull
    private final Json processor;
    
    @Inject
    public SerializationService() {
        this.processor = JsonKt.Json$default((Json)null, SerializationService::processor$lambda$1, 1, (Object)null);
    }
    
    @NotNull
    public final Json getProcessor() {
        return this.processor;
    }
    
    private static final Unit processor$lambda$1(final JsonBuilder $this$Json) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$Json"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$Json */
        //     7: iconst_1       
        //     8: invokevirtual   kotlinx/serialization/json/JsonBuilder.setPrettyPrint:(Z)V
        //    11: aload_0         /* $this$Json */
        //    12: iconst_0       
        //    13: istore_1        /* $i$f$SerializersModule */
        //    14: new             Lkotlinx/serialization/modules/SerializersModuleBuilder;
        //    17: dup            
        //    18: invokespecial   kotlinx/serialization/modules/SerializersModuleBuilder.<init>:()V
        //    21: astore_2        /* builder$iv */
        //    22: aload_2         /* builder$iv */
        //    23: astore_3       
        //    24: astore          8
        //    26: iconst_0       
        //    27: istore          $i$a$-SerializersModule-SerializationService$processor$1$1
        //    29: aload_3         /* $this$processor_u24lambda_u241_u24lambda_u240 */
        //    30: astore          5
        //    32: new             Lru/elementcraft/dailytasks/service/SerializationService$processor$1$1$1;
        //    35: dup            
        //    36: invokespecial   ru/elementcraft/dailytasks/service/SerializationService$processor$1$1$1.<init>:()V
        //    39: checkcast       Lkotlinx/serialization/KSerializer;
        //    42: astore          serializer$iv
        //    44: iconst_0       
        //    45: istore          $i$f$contextual
        //    47: aload           $this$contextual$iv
        //    49: ldc             Ljava/util/UUID;.class
        //    51: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    54: aload           serializer$iv
        //    56: invokevirtual   kotlinx/serialization/modules/SerializersModuleBuilder.contextual:(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V
        //    59: nop            
        //    60: aload           8
        //    62: nop            
        //    63: aload_2         /* builder$iv */
        //    64: invokevirtual   kotlinx/serialization/modules/SerializersModuleBuilder.build:()Lkotlinx/serialization/modules/SerializersModule;
        //    67: invokevirtual   kotlinx/serialization/json/JsonBuilder.setSerializersModule:(Lkotlinx/serialization/modules/SerializersModule;)V
        //    70: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    73: areturn        
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  $this$Json  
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
}

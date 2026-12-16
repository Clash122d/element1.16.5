// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.platform;

import java.util.function.Function;
import com.extendedclip.deluxemenus.libs.adventure.adventure.pointer.Pointered;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.renderer.ComponentRenderer;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.flattener.ComponentFlattener;
import com.extendedclip.deluxemenus.libs.adventure.adventure.key.Key;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.audience.Audience;

public interface AudienceProvider extends AutoCloseable
{
    @NotNull
    Audience all();
    
    @NotNull
    Audience console();
    
    @NotNull
    Audience players();
    
    @NotNull
    Audience player(@NotNull final UUID playerId);
    
    @NotNull
    default Audience permission(@NotNull final Key permission) {
        return this.permission(permission.namespace() + '.' + permission.value());
    }
    
    @NotNull
    Audience permission(@NotNull final String permission);
    
    @NotNull
    Audience world(@NotNull final Key world);
    
    @NotNull
    Audience server(@NotNull final String serverName);
    
    @NotNull
    ComponentFlattener flattener();
    
    void close();
    
    public interface Builder<P extends AudienceProvider, B extends Builder<P, B>>
    {
        @NotNull
        B componentRenderer(@NotNull final ComponentRenderer<Pointered> componentRenderer);
        
        @NotNull
        B partition(@NotNull final Function<Pointered, ?> partitionFunction);
        
        @NotNull
        default <T> B componentRenderer(@NotNull final Function<Pointered, T> partition, @NotNull final ComponentRenderer<T> componentRenderer) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* partition */
            //     2: invokeinterface com/extendedclip/deluxemenus/libs/adventure/adventure/platform/AudienceProvider$Builder.partition:(Ljava/util/function/Function;)Lcom/extendedclip/deluxemenus/libs/adventure/adventure/platform/AudienceProvider$Builder;
            //     7: aload_2         /* componentRenderer */
            //     8: aload_1         /* partition */
            //     9: invokeinterface com/extendedclip/deluxemenus/libs/adventure/adventure/text/renderer/ComponentRenderer.mapContext:(Ljava/util/function/Function;)Lcom/extendedclip/deluxemenus/libs/adventure/adventure/text/renderer/ComponentRenderer;
            //    14: invokeinterface com/extendedclip/deluxemenus/libs/adventure/adventure/platform/AudienceProvider$Builder.componentRenderer:(Lcom/extendedclip/deluxemenus/libs/adventure/adventure/text/renderer/ComponentRenderer;)Lcom/extendedclip/deluxemenus/libs/adventure/adventure/platform/AudienceProvider$Builder;
            //    19: areturn        
            //    Signature:
            //  <T:Ljava/lang/Object;>(Ljava/util/function/Function<Lcom/extendedclip/deluxemenus/libs/adventure/adventure/pointer/Pointered;TT;>;Lcom/extendedclip/deluxemenus/libs/adventure/adventure/text/renderer/ComponentRenderer<TT;>;)TB;
            //    RuntimeInvisibleTypeAnnotations: 00 03 14 00 00 0D 00 00 16 00 00 00 0D 00 00 16 01 00 00 0D 00 00
            //    MethodParameters:
            //  Name               Flags  
            //  -----------------  -----
            //  partition          FINAL
            //  componentRenderer  FINAL
            // 
            // The error that occurred was:
            // 
            // java.lang.UnsupportedOperationException: The requested operation is not supported.
            //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
            //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        P build();
    }
}

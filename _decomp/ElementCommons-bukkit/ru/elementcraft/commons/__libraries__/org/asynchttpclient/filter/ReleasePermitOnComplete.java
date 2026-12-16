// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.filter;

import java.lang.reflect.Method;
import java.util.Set;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.Semaphore;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public class ReleasePermitOnComplete
{
    public static <T> AsyncHandler<T> wrap(final AsyncHandler<T> handler, final Semaphore available) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //     4: astore_2        /* handlerClass */
        //     5: aload_2         /* handlerClass */
        //     6: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //     9: astore_3        /* classLoader */
        //    10: aload_2         /* handlerClass */
        //    11: invokestatic    ru/elementcraft/commons/__libraries__/org/asynchttpclient/filter/ReleasePermitOnComplete.allInterfaces:(Ljava/lang/Class;)[Ljava/lang/Class;
        //    14: astore          interfaces
        //    16: aload_3         /* classLoader */
        //    17: aload           interfaces
        //    19: aload_0         /* handler */
        //    20: aload_1         /* available */
        //    21: invokedynamic   BootstrapMethod #0, invoke:(Lru/elementcraft/commons/__libraries__/org/asynchttpclient/AsyncHandler;Ljava/util/concurrent/Semaphore;)Ljava/lang/reflect/InvocationHandler;
        //    26: invokestatic    java/lang/reflect/Proxy.newProxyInstance:(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;
        //    29: checkcast       Lru/elementcraft/commons/__libraries__/org/asynchttpclient/AsyncHandler;
        //    32: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lru/elementcraft/commons/__libraries__/org/asynchttpclient/AsyncHandler<TT;>;Ljava/util/concurrent/Semaphore;)Lru/elementcraft/commons/__libraries__/org/asynchttpclient/AsyncHandler<TT;>;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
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
    
    private static Class<?>[] allInterfaces(final Class<?> handlerClass) {
        final Set<Class<?>> allInterfaces = new HashSet<Class<?>>();
        for (Class<?> clazz = handlerClass; clazz != null; clazz = clazz.getSuperclass()) {
            Collections.addAll(allInterfaces, clazz.getInterfaces());
        }
        return allInterfaces.toArray(new Class[allInterfaces.size()]);
    }
}

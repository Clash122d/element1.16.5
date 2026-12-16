// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.List;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Member;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nReflectJavaMember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/Java8ParameterNamesLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n1#2:106\n11102#3:107\n11437#3,3:108\n*S KotlinDebug\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/Java8ParameterNamesLoader\n*L\n100#1:107\n100#1:108,3\n*E\n" })
final class Java8ParameterNamesLoader
{
    @NotNull
    public static final Java8ParameterNamesLoader INSTANCE;
    @Nullable
    private static Cache cache;
    
    private Java8ParameterNamesLoader() {
    }
    
    @NotNull
    public final Cache buildCache(@NotNull final Member member) {
        Intrinsics.checkNotNullParameter(member, "member");
        final Class methodOrConstructorClass = member.getClass();
        Method method;
        try {
            method = methodOrConstructorClass.getMethod("getParameters", (Class[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            return new Cache(null, null);
        }
        final Method getParameters = method;
        final Class parameterClass = ReflectClassUtilKt.getSafeClassLoader(methodOrConstructorClass).loadClass("java.lang.reflect.Parameter");
        return new Cache(getParameters, parameterClass.getMethod("getName", (Class[])new Class[0]));
    }
    
    @Nullable
    public final List<String> loadParameterNames(@NotNull final Member member) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "member"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache;
        //     9: dup            
        //    10: ifnonnull       82
        //    13: pop            
        //    14: aload_0         /* this */
        //    15: astore          4
        //    17: aload           4
        //    19: monitorenter   
        //    20: nop            
        //    21: iconst_0       
        //    22: istore          $i$a$-synchronized-Java8ParameterNamesLoader$loadParameterNames$cache$1
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader;
        //    27: pop            
        //    28: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache;
        //    31: dup            
        //    32: ifnonnull       63
        //    35: pop            
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader;
        //    39: aload_1         /* member */
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.buildCache:(Ljava/lang/reflect/Member;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache;
        //    43: astore          6
        //    45: aload           6
        //    47: astore          it
        //    49: iconst_0       
        //    50: istore          $i$a$-also-Java8ParameterNamesLoader$loadParameterNames$cache$1$1
        //    52: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader;
        //    55: pop            
        //    56: aload           it
        //    58: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache;
        //    61: aload           6
        //    63: nop            
        //    64: astore          null
        //    66: aload           4
        //    68: monitorexit    
        //    69: aload           5
        //    71: goto            82
        //    74: astore          5
        //    76: aload           4
        //    78: monitorexit    
        //    79: aload           5
        //    81: athrow         
        //    82: astore_2        /* cache */
        //    83: aload_2         /* cache */
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache.getGetParameters:()Ljava/lang/reflect/Method;
        //    87: dup            
        //    88: ifnonnull       94
        //    91: pop            
        //    92: aconst_null    
        //    93: areturn        
        //    94: astore_3        /* getParameters */
        //    95: aload_2         /* cache */
        //    96: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java8ParameterNamesLoader$Cache.getGetName:()Ljava/lang/reflect/Method;
        //    99: dup            
        //   100: ifnonnull       106
        //   103: pop            
        //   104: aconst_null    
        //   105: areturn        
        //   106: astore          getName
        //   108: aload_3         /* getParameters */
        //   109: aload_1         /* member */
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/Object;
        //   114: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   117: dup            
        //   118: ldc             "null cannot be cast to non-null type kotlin.Array<*>"
        //   120: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   123: checkcast       [Ljava/lang/Object;
        //   126: astore          $this$map$iv
        //   128: iconst_0       
        //   129: istore          $i$f$map
        //   131: aload           $this$map$iv
        //   133: astore          7
        //   135: new             Ljava/util/ArrayList;
        //   138: dup            
        //   139: aload           $this$map$iv
        //   141: arraylength    
        //   142: invokespecial   java/util/ArrayList.<init>:(I)V
        //   145: checkcast       Ljava/util/Collection;
        //   148: astore          destination$iv$iv
        //   150: iconst_0       
        //   151: istore          $i$f$mapTo
        //   153: iconst_0       
        //   154: istore          10
        //   156: aload           $this$mapTo$iv$iv
        //   158: arraylength    
        //   159: istore          11
        //   161: iload           10
        //   163: iload           11
        //   165: if_icmpge       221
        //   168: aload           $this$mapTo$iv$iv
        //   170: iload           10
        //   172: aaload         
        //   173: astore          item$iv$iv
        //   175: aload           destination$iv$iv
        //   177: aload           item$iv$iv
        //   179: astore          13
        //   181: astore          15
        //   183: iconst_0       
        //   184: istore          $i$a$-map-Java8ParameterNamesLoader$loadParameterNames$1
        //   186: aload           getName
        //   188: aload           param
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   197: dup            
        //   198: ldc             "null cannot be cast to non-null type kotlin.String"
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   203: checkcast       Ljava/lang/String;
        //   206: aload           15
        //   208: swap           
        //   209: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   214: pop            
        //   215: iinc            10, 1
        //   218: goto            161
        //   221: aload           destination$iv$iv
        //   223: checkcast       Ljava/util/List;
        //   226: nop            
        //   227: areturn        
        //    Signature:
        //  (Ljava/lang/reflect/Member;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 07 FF 00 3F 00 05 00 07 00 55 00 00 07 00 02 00 01 07 00 0A FF 00 0A 00 05 00 00 00 00 07 00 02 00 01 07 00 57 FF 00 07 00 02 00 07 00 55 00 01 07 00 0A FF 00 0B 00 03 00 07 00 55 07 00 0A 00 01 07 00 33 FF 00 0B 00 04 00 07 00 55 00 07 00 33 00 01 07 00 33 FF 00 36 00 0C 00 00 00 00 07 00 33 00 00 07 00 69 07 00 70 00 01 01 00 00 FF 00 3B 00 09 00 00 00 00 00 00 00 00 07 00 70 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  20     66     74     82     Any
        //  74     76     74     82     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0082 (coming from #0081).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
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
        INSTANCE = new Java8ParameterNamesLoader();
    }
    
    public static final class Cache
    {
        @Nullable
        private final Method getParameters;
        @Nullable
        private final Method getName;
        
        public Cache(@Nullable final Method getParameters, @Nullable final Method getName) {
            this.getParameters = getParameters;
            this.getName = getName;
        }
        
        @Nullable
        public final Method getGetParameters() {
            return this.getParameters;
        }
        
        @Nullable
        public final Method getGetName() {
            return this.getName;
        }
    }
}

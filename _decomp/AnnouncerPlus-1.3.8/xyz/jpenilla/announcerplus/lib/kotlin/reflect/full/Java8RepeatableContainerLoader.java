// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u00c2\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0005H\u0002J \u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader;", "", "<init>", "()V", "cache", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "getCache", "()Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "setCache", "(Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;)V", "buildCache", "loadRepeatableContainer", "Ljava/lang/Class;", "", "klass", "Cache", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKAnnotatedElements.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/Java8RepeatableContainerLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n" })
final class Java8RepeatableContainerLoader
{
    @NotNull
    public static final Java8RepeatableContainerLoader INSTANCE;
    @Nullable
    private static Cache cache;
    
    private Java8RepeatableContainerLoader() {
    }
    
    private final Cache buildCache() {
        Class<?> clazz;
        try {
            final Class<?> forName = Class.forName("java.lang.annotation.Repeatable");
            Intrinsics.checkNotNull(forName, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
            clazz = forName;
        }
        catch (final ClassNotFoundException e) {
            return new Cache(null, null);
        }
        final Class repeatableClass = clazz;
        return new Cache(repeatableClass, repeatableClass.getMethod("value", (Class[])new Class[0]));
    }
    
    @Nullable
    public final Class<? extends Annotation> loadRepeatableContainer(@NotNull final Class<? extends Annotation> klass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "klass"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;
        //     9: dup            
        //    10: ifnonnull       81
        //    13: pop            
        //    14: aload_0         /* this */
        //    15: astore          4
        //    17: aload           4
        //    19: monitorenter   
        //    20: nop            
        //    21: iconst_0       
        //    22: istore          $i$a$-synchronized-Java8RepeatableContainerLoader$loadRepeatableContainer$cache$1
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader;
        //    27: pop            
        //    28: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;
        //    31: dup            
        //    32: ifnonnull       62
        //    35: pop            
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader;
        //    39: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.buildCache:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;
        //    42: astore          6
        //    44: aload           6
        //    46: astore          it
        //    48: iconst_0       
        //    49: istore          $i$a$-also-Java8RepeatableContainerLoader$loadRepeatableContainer$cache$1$1
        //    51: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader;
        //    54: pop            
        //    55: aload           it
        //    57: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader.cache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;
        //    60: aload           6
        //    62: nop            
        //    63: astore          null
        //    65: aload           4
        //    67: monitorexit    
        //    68: aload           5
        //    70: goto            81
        //    73: astore          5
        //    75: aload           4
        //    77: monitorexit    
        //    78: aload           5
        //    80: athrow         
        //    81: astore_2        /* cache */
        //    82: aload_2         /* cache */
        //    83: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache.getRepeatableClass:()Ljava/lang/Class;
        //    86: dup            
        //    87: ifnonnull       93
        //    90: pop            
        //    91: aconst_null    
        //    92: areturn        
        //    93: astore_3        /* repeatableClass */
        //    94: aload_1         /* klass */
        //    95: aload_3         /* repeatableClass */
        //    96: invokevirtual   java/lang/Class.getAnnotation:(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
        //    99: dup            
        //   100: ifnonnull       106
        //   103: pop            
        //   104: aconst_null    
        //   105: areturn        
        //   106: astore          repeatable
        //   108: aload_2         /* cache */
        //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache.getValueMethod:()Ljava/lang/reflect/Method;
        //   112: dup            
        //   113: ifnonnull       119
        //   116: pop            
        //   117: aconst_null    
        //   118: areturn        
        //   119: astore          valueMethod
        //   121: aload           valueMethod
        //   123: aload           repeatable
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   132: dup            
        //   133: ldc             "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>"
        //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   138: checkcast       Ljava/lang/Class;
        //   141: areturn        
        //    Signature:
        //  (Ljava/lang/Class<+Ljava/lang/annotation/Annotation;>;)Ljava/lang/Class<+Ljava/lang/annotation/Annotation;>;
        //    StackMapTable: 00 06 FF 00 3E 00 05 00 07 00 32 00 00 07 00 02 00 01 07 00 25 FF 00 0A 00 05 00 00 00 00 07 00 02 00 01 07 00 57 FF 00 07 00 02 00 07 00 32 00 01 07 00 25 FF 00 0B 00 03 00 07 00 32 07 00 25 00 01 07 00 32 FF 00 0C 00 03 00 00 07 00 25 00 01 07 00 61 FF 00 0C 00 05 00 00 00 00 07 00 61 00 01 07 00 67
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  20     65     73     81     Any
        //  73     75     73     81     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0081 (coming from #0080).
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
        INSTANCE = new Java8RepeatableContainerLoader();
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "", "repeatableClass", "Ljava/lang/Class;", "", "valueMethod", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "getRepeatableClass", "()Ljava/lang/Class;", "getValueMethod", "()Ljava/lang/reflect/Method;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Cache
    {
        @Nullable
        private final Class<? extends Annotation> repeatableClass;
        @Nullable
        private final Method valueMethod;
        
        public Cache(@Nullable final Class<? extends Annotation> repeatableClass, @Nullable final Method valueMethod) {
            this.repeatableClass = repeatableClass;
            this.valueMethod = valueMethod;
        }
        
        @Nullable
        public final Class<? extends Annotation> getRepeatableClass() {
            return this.repeatableClass;
        }
        
        @Nullable
        public final Method getValueMethod() {
            return this.valueMethod;
        }
    }
}

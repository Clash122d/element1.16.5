// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.repository;

import kotlin.Unit;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import java.nio.file.Path;
import kotlin.jvm.internal.Reflection;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.MissingCacheStrategy;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.hibernate.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.warps.repository.entity.WarpData;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000H
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0006\u001a\u0002H\u0007"\u0004\b\u0000\u0010\u00072\u0018\u0010\b\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0004\u0012\u0002H\u00070	¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/warps/repository/WarpRepository;", "Lru/elementcraft/commons/universal/database/hibernate/HibernateRepository;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/plugin/Plugin;)V", "warps", "T", "block", "Lkotlin/Function1;", "Ljava/util/stream/Stream;", "Lru/elementcraft/warps/repository/entity/WarpData;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "findWarpByName", "name", "", "create", "", "warp", "delete", "", "countWarpsByOwner", "", "uuid", "Ljava/util/UUID;", "initSessionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "element-warps" })
@SourceDebugExtension({ """
                        SMAP
                        WarpRepository.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 WarpRepository.kt
                        ru/elementcraft/warps/repository/WarpRepository
                        + 2 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion
                        + 3 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        *L
                        1#1,44:1
                        156#2,3:45
                        63#3:48
                        *S KotlinDebug
                        *F
                        + 1 WarpRepository.kt
                        ru/elementcraft/warps/repository/WarpRepository
                        *L
                        36#1:45,3
                        29#1:48
                        *E
                        """ })
public final class WarpRepository extends HibernateRepository
{
    @NotNull
    private final Plugin plugin;
    
    @Inject
    public WarpRepository(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.plugin = plugin;
    }
    
    public final <T> T warps(@NotNull final Function1<? super Stream<WarpData>, ? extends T> block) {
        Intrinsics.checkNotNullParameter((Object)block, "block");
        return (T)this.openSession(WarpRepository::warps$lambda$0);
    }
    
    @Nullable
    public final WarpData findWarpByName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        return (WarpData)this.openSession(WarpRepository::findWarpByName$lambda$1);
    }
    
    @NotNull
    public final Object create(@NotNull final WarpData warp) {
        Intrinsics.checkNotNullParameter((Object)warp, "warp");
        return this.openSession(WarpRepository::create$lambda$2);
    }
    
    public final void delete(@NotNull final WarpData warp) {
        Intrinsics.checkNotNullParameter((Object)warp, "warp");
        this.openSession(WarpRepository::delete$lambda$3);
    }
    
    public final long countWarpsByOwner(@NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        final Object openSession = this.openSession(WarpRepository::countWarpsByOwner$lambda$4);
        Intrinsics.checkNotNullExpressionValue(openSession, "openSession(...)");
        return ((Number)openSession).longValue();
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        final SessionFactoryBuilder.Companion this_$iv = SessionFactoryBuilder.Companion;
        final int $i$f$build = 0;
        final SessionFactoryBuilder $this$initSessionFactory_u24lambda_u245;
        final SessionFactoryBuilder sessionFactoryBuilder = $this$initSessionFactory_u24lambda_u245 = new SessionFactoryBuilder((String)null, (String)null, (String)null, (KClass)null, (KClass)null, (Action)null, (Set)null, (Boolean)null, (KClass)null, (KClass)null, (MissingCacheStrategy)null, (Integer)null, (Boolean)null, (ClassLoader)null, (Function1)null, 32767, (DefaultConstructorMarker)null);
        final int n = 0;
        final SessionFactoryBuilder sessionFactoryBuilder2 = $this$initSessionFactory_u24lambda_u245;
        final Path path = new File(this.plugin.getDataFolder(), "data").toPath();
        Intrinsics.checkNotNullExpressionValue((Object)path, "toPath(...)");
        SessionFactoryBuilder.h2$default(sessionFactoryBuilder2, path, 0, true, 2, (Object)null);
        $this$initSessionFactory_u24lambda_u245.enableCache();
        $this$initSessionFactory_u24lambda_u245.setClassLoader(WarpData.class.getClassLoader());
        $this$initSessionFactory_u24lambda_u245.registerClasses(new KClass[] { Reflection.getOrCreateKotlinClass((Class)WarpData.class) });
        return sessionFactoryBuilder.build();
    }
    
    private static final Object warps$lambda$0(final Function1 $block, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$openSession"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* $this$openSession */
        //     7: ldc             Lru/elementcraft/warps/repository/entity/WarpData;.class
        //     9: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    12: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.all:(Lkotlin/reflect/KClass;)Ljava/util/stream/Stream;
        //    15: checkcast       Ljava/lang/AutoCloseable;
        //    18: astore_2       
        //    19: aconst_null    
        //    20: astore_3       
        //    21: nop            
        //    22: aload_0         /* $block */
        //    23: aload_2        
        //    24: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    29: astore          4
        //    31: aload_2        
        //    32: aload_3        
        //    33: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //    36: aload           4
        //    38: goto            59
        //    41: astore          5
        //    43: aload           5
        //    45: astore_3       
        //    46: aload           5
        //    48: athrow         
        //    49: astore          5
        //    51: aload_2        
        //    52: aload_3        
        //    53: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //    56: aload           5
        //    58: athrow         
        //    59: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $block             SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 03 FF 00 29 00 04 07 00 E4 07 00 DC 07 00 E2 05 00 01 07 00 D9 FF 00 07 00 04 07 00 E4 07 00 DC 07 00 E2 07 00 D9 00 01 07 00 D9 FF 00 09 00 05 07 00 E4 07 00 DC 07 00 E2 05 07 00 EE 00 01 07 00 EE
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  21     31     41     49     Ljava/lang/Throwable;
        //  21     31     49     59     Any
        //  41     49     49     59     Any
        //  49     51     49     59     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private static final WarpData findWarpByName$lambda$1(final String $name, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        return (WarpData)$this$openSession.get(Reflection.getOrCreateKotlinClass((Class)WarpData.class), (Object)$name);
    }
    
    private static final Object create$lambda$2(final WarpData $warp, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        return $this$openSession.persist((Object)$warp);
    }
    
    private static final Unit delete$lambda$3(final WarpData $warp, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        $this$openSession.remove((Object)$warp);
        return Unit.INSTANCE;
    }
    
    private static final Long countWarpsByOwner$lambda$4(final UUID $uuid, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$openSession"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* $this$openSession */
        //     7: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    10: iconst_1       
        //    11: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setDefaultReadOnly:(Z)V
        //    16: aload_1         /* $this$openSession */
        //    17: astore_2       
        //    18: ldc_w           "SELECT COUNT(entity) FROM WarpData entity WHERE entity.ownerPlayerUuid = :uuid"
        //    21: astore_3        /* hql$iv */
        //    22: iconst_0       
        //    23: istore          $i$f$createSelectionQuery
        //    25: aload_2         /* this_$iv */
        //    26: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    29: aload_3         /* hql$iv */
        //    30: ldc_w           Ljava/lang/Long;.class
        //    33: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    38: dup            
        //    39: ldc_w           "createSelectionQuery(...)"
        //    42: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    45: ldc             "uuid"
        //    47: aload_0         /* $uuid */
        //    48: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    53: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getSingleResult:()Ljava/lang/Object;
        //    58: checkcast       Ljava/lang/Long;
        //    61: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $uuid              SYNTHETIC
        //  $this$openSession  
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

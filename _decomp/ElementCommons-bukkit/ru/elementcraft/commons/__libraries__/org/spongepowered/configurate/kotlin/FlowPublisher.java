// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.kotlin;

import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.TransactionFailedException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Disposable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Subscriber;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.flow.Flow;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Publisher;

@Metadata(mv = { 1, 4, 1 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J2\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0002\"\u0004\b\u0001\u0010\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0018H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/FlowPublisher;", "V", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/reactive/Publisher;", "flow", "Lkotlinx/coroutines/flow/Flow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;)V", "executor", "Ljava/util/concurrent/Executor;", "getFlow", "()Lkotlinx/coroutines/flow/Flow;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "hasSubscribers", "", "map", "R", "mapper", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/util/CheckedFunction;", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/reactive/TransactionFailedException;", "subscribe", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/reactive/Disposable;", "subscriber", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/reactive/Subscriber;", "extra-kotlin" })
public final class FlowPublisher<V> implements Publisher<V>
{
    private final Executor executor;
    @NotNull
    private final Flow<V> flow;
    @NotNull
    private final CoroutineScope scope;
    
    @NotNull
    @Override
    public Executor executor() {
        return this.executor;
    }
    
    @NotNull
    @Override
    public Disposable subscribe(@NotNull final Subscriber<? super V> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final Job ret = FlowKt.launchIn(FlowKt.onCompletion(FlowKt.catch(FlowKt.onEach((Flow<?>)this.flow, (Function2<?, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$1((Subscriber)subscriber, (Continuation)null)), (Function3<? super FlowCollector<?>, ? super Throwable, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$2((Subscriber)subscriber, (Continuation)null)), (Function3<? super FlowCollector<?>, ? super Throwable, ? super Continuation<? super Unit>, ?>)new FlowPublisher$subscribe$ret.FlowPublisher$subscribe$ret$3((Subscriber)subscriber, (Continuation)null)), this.scope);
        return (Disposable)new FlowPublisher$subscribe.FlowPublisher$subscribe$1(ret);
    }
    
    @Override
    public boolean hasSubscribers() {
        return JobKt.isActive(this.scope.getCoroutineContext());
    }
    
    @NotNull
    @Override
    public <R> Publisher<R> map(@NotNull final CheckedFunction<? super V, ? extends R, TransactionFailedException> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        final Flow $this$map$iv = this.flow;
        final int $i$f$map = 0;
        final Flow $this$unsafeTransform$iv$iv = $this$map$iv;
        final int $i$f$unsafeTransform = 0;
        final int $i$f$unsafeFlow = 0;
        return new FlowPublisher<R>((Flow<? extends R>)new Flow<R>($this$unsafeTransform$iv$iv, mapper) {
            @Nullable
            @Override
            public Object collect(@NotNull final FlowCollector collector, @NotNull final Continuation $completion) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: aload_1         /* collector */
                //     2: aload_2         /* $completion */
                //     3: astore_3       
                //     4: astore          $receiver
                //     6: iconst_0       
                //     7: istore          $i$a$-unsafeFlow-FlowKt__EmittersKt$unsafeTransform$1
                //     9: aload_0         /* this */
                //    10: getfield        ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1.$this_unsafeTransform$inlined:Lkotlinx/coroutines/flow/Flow;
                //    13: astore          6
                //    15: aload_2         /* $completion */
                //    16: astore          7
                //    18: iconst_0       
                //    19: istore          $i$f$collect
                //    21: aload           $this$collect$iv
                //    23: new             Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1$2;
                //    26: dup            
                //    27: aload           $receiver
                //    29: aload_0         /* this */
                //    30: invokespecial   ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1$2.<init>:(Lkotlinx/coroutines/flow/FlowCollector;Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/kotlin/FlowPublisher$map$$inlined$map$1;)V
                //    33: checkcast       Lkotlinx/coroutines/flow/FlowCollector;
                //    36: aload           7
                //    38: invokeinterface kotlinx/coroutines/flow/Flow.collect:(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                //    43: dup            
                //    44: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
                //    47: if_acmpne       51
                //    50: areturn        
                //    51: pop            
                //    52: nop            
                //    53: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
                //    56: areturn        
                //    StackMapTable: 00 01 FF 00 33 00 09 07 00 02 07 00 39 07 00 43 07 00 43 07 00 39 01 07 00 07 07 00 43 01 00 01 07 00 05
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
        }, this.scope);
    }
    
    @NotNull
    public final Flow<V> getFlow() {
        return this.flow;
    }
    
    @NotNull
    public final CoroutineScope getScope() {
        return this.scope;
    }
    
    public FlowPublisher(@NotNull final Flow<? extends V> flow, @NotNull final CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.flow = (Flow<V>)flow;
        this.scope = scope;
        this.executor = (Executor)new FlowPublisher$executor.FlowPublisher$executor$1(this);
    }
}

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingCommand;
import kotlinx.coroutines.flow.SharingConfig;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.SubscribedSharedFlow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\b\f\u001aM\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u0002H\u0002H\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u0019\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u001bH\u0002\u00a2\u0006\u0002\b\u001c\u001aS\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012-\u0010\u001e\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f\u00a2\u0006\u0002\b#\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$\u001a6\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a/\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010&\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(\u001a9\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u0002H\u0002\u00a2\u0006\u0002\u0010)\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006*"}, d2={"asSharedFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "T", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "asStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "configureSharing", "Lkotlinx/coroutines/flow/SharingConfig;", "Lkotlinx/coroutines/flow/Flow;", "replay", "", "configureSharing$FlowKt__ShareKt", "launchSharing", "", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "upstream", "shared", "started", "Lkotlinx/coroutines/flow/SharingStarted;", "initialValue", "launchSharing$FlowKt__ShareKt", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlinx/coroutines/flow/SharingStarted;Ljava/lang/Object;)V", "launchSharingDeferred", "result", "Lkotlinx/coroutines/CompletableDeferred;", "launchSharingDeferred$FlowKt__ShareKt", "onSubscription", "action", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/SharedFlow;", "shareIn", "scope", "stateIn", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/SharingStarted;Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ShareKt {
    @NotNull
    public static final <T> SharedFlow<T> shareIn(@NotNull Flow<? extends T> $this$shareIn, @NotNull CoroutineScope scope, @NotNull SharingStarted started, int replay) {
        SharingConfig<? extends T> config = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt($this$shareIn, replay);
        MutableSharedFlow shared = SharedFlowKt.MutableSharedFlow(replay, config.extraBufferCapacity, config.onBufferOverflow);
        FlowKt__ShareKt.launchSharing$FlowKt__ShareKt(scope, config.context, config.upstream, shared, started, (Object)SharedFlowKt.NO_VALUE);
        return FlowKt.asSharedFlow(shared);
    }

    public static /* synthetic */ SharedFlow shareIn$default(Flow flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return FlowKt.shareIn(flow, coroutineScope, sharingStarted, n);
    }

    private static final <T> SharingConfig<T> configureSharing$FlowKt__ShareKt(Flow<? extends T> $this$configureSharing, int replay) {
        Flow upstream;
        boolean bl = false;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean bl2 = false;
            if (!(replay >= 0)) {
                throw (Throwable)((Object)new AssertionError());
            }
        }
        int defaultExtraCapacity = RangesKt.coerceAtLeast(replay, Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core()) - replay;
        if ($this$configureSharing instanceof ChannelFlow && (upstream = ((ChannelFlow)$this$configureSharing).dropChannelOperators()) != null) {
            int n;
            switch (((ChannelFlow)$this$configureSharing).capacity) {
                case -3: 
                case -2: 
                case 0: {
                    if (((ChannelFlow)$this$configureSharing).onBufferOverflow == BufferOverflow.SUSPEND) {
                        if (((ChannelFlow)$this$configureSharing).capacity == 0) {
                            n = 0;
                            break;
                        }
                        n = defaultExtraCapacity;
                        break;
                    }
                    if (replay == 0) {
                        n = 1;
                        break;
                    }
                    n = 0;
                    break;
                }
                default: {
                    n = ((ChannelFlow)$this$configureSharing).capacity;
                }
            }
            return new SharingConfig(upstream, n, ((ChannelFlow)$this$configureSharing).onBufferOverflow, ((ChannelFlow)$this$configureSharing).context);
        }
        return new SharingConfig<T>($this$configureSharing, defaultExtraCapacity, BufferOverflow.SUSPEND, EmptyCoroutineContext.INSTANCE);
    }

    private static final <T> void launchSharing$FlowKt__ShareKt(CoroutineScope $this$launchSharing, CoroutineContext context, Flow<? extends T> upstream, MutableSharedFlow<T> shared, SharingStarted started, T initialValue) {
        BuildersKt.launch$default($this$launchSharing, context, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(started, upstream, shared, initialValue, null){
            private CoroutineScope p$;
            Object L$0;
            int label;
            final /* synthetic */ SharingStarted $started;
            final /* synthetic */ Flow $upstream;
            final /* synthetic */ MutableSharedFlow $shared;
            final /* synthetic */ Object $initialValue;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                block11: {
                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure($result);
                            $this$launch = this.p$;
                            if (this.$started != SharingStarted.Companion.getEagerly()) break;
                            this.L$0 = $this$launch;
                            this.label = 1;
                            v0 = this.$upstream.collect(this.$shared, this);
                            if (v0 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl52
                        }
                        case 1: {
                            $this$launch = (CoroutineScope)this.L$0;
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
                            ** GOTO lbl52
                        }
                    }
                    if (this.$started != SharingStarted.Companion.getLazily()) break block11;
                    this.L$0 = $this$launch;
                    this.label = 2;
                    v1 = FlowKt.first((Flow)this.$shared.getSubscriptionCount(), (Function2)new Function2<Integer, Continuation<? super Boolean>, Object>(null){
                        private int p$0;
                        int label;

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure($result);
                                    int it = this.p$0;
                                    return Boxing.boxBoolean(it > 0);
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                            Function2<Integer, Continuation<? super Boolean>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                            int n = function2.p$0 = ((Number)value).intValue();
                            return function2;
                        }

                        public final Object invoke(Object object, Object object2) {
                            return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }, this);
                    if (v1 == var3_2) {
                        return var3_2;
                    }
                    ** GOTO lbl30
                    {
                        case 2: {
                            $this$launch = (CoroutineScope)this.L$0;
                            ResultKt.throwOnFailure($result);
                            v1 = $result;
lbl30:
                            // 2 sources

                            this.L$0 = $this$launch;
                            this.label = 3;
                            v2 = this.$upstream.collect(this.$shared, this);
                            if (v2 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl52
                        }
                        case 3: {
                            $this$launch = (CoroutineScope)this.L$0;
                            ResultKt.throwOnFailure($result);
                            v2 = $result;
                            ** GOTO lbl52
                        }
                    }
                }
                this.L$0 = $this$launch;
                this.label = 4;
                v3 = FlowKt.collectLatest(FlowKt.distinctUntilChanged(this.$started.command(this.$shared.getSubscriptionCount())), (Function2)new Function2<SharingCommand, Continuation<? super Unit>, Object>(this, null){
                    private SharingCommand p$0;
                    Object L$0;
                    int label;
                    final /* synthetic */ launchSharing.1 this$0;

                    /*
                     * Exception decompiling
                     */
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        /*
                         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                         * 
                         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 4[SWITCH]
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                         *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                         *     at org.benf.cfr.reader.Main.main(Main.java:54)
                         */
                        throw new IllegalStateException("Decompilation failed");
                    }
                    {
                        this.this$0 = var1_1;
                        super(2, continuation);
                    }

                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                        Function2<SharingCommand, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                        SharingCommand sharingCommand = function2.p$0 = (SharingCommand)((Object)value);
                        return function2;
                    }

                    public final Object invoke(Object object, Object object2) {
                        return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                    }
                }, this);
                if (v3 == var3_2) {
                    return var3_2;
                }
                ** GOTO lbl52
                {
                    case 4: {
                        $this$launch = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl52:
                        // 6 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$started = sharingStarted;
                this.$upstream = flow;
                this.$shared = mutableSharedFlow;
                this.$initialValue = object;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                CoroutineScope coroutineScope = function2.p$ = (CoroutineScope)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 2, null);
    }

    @NotNull
    public static final <T> StateFlow<T> stateIn(@NotNull Flow<? extends T> $this$stateIn, @NotNull CoroutineScope scope, @NotNull SharingStarted started, T initialValue) {
        SharingConfig<? extends T> config = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt($this$stateIn, 1);
        MutableStateFlow<T> state = StateFlowKt.MutableStateFlow(initialValue);
        FlowKt__ShareKt.launchSharing$FlowKt__ShareKt(scope, config.context, config.upstream, state, started, initialValue);
        return FlowKt.asStateFlow(state);
    }

    @Nullable
    public static final <T> Object stateIn(@NotNull Flow<? extends T> $this$stateIn, @NotNull CoroutineScope scope, @NotNull Continuation<? super StateFlow<? extends T>> $completion) {
        SharingConfig<? extends T> config = FlowKt__ShareKt.configureSharing$FlowKt__ShareKt($this$stateIn, 1);
        CompletableDeferred result2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        FlowKt__ShareKt.launchSharingDeferred$FlowKt__ShareKt(scope, config.context, config.upstream, result2);
        return result2.await($completion);
    }

    private static final <T> void launchSharingDeferred$FlowKt__ShareKt(CoroutineScope $this$launchSharingDeferred, CoroutineContext context, Flow<? extends T> upstream, CompletableDeferred<StateFlow<T>> result2) {
        BuildersKt.launch$default($this$launchSharingDeferred, context, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(upstream, result2, null){
            private CoroutineScope p$;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ Flow $upstream;
            final /* synthetic */ CompletableDeferred $result;

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$collect$iv;
                        void state;
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$launch = this.p$;
                        Ref.ObjectRef<T> objectRef = new Ref.ObjectRef<T>();
                        objectRef.element = null;
                        Flow flow = this.$upstream;
                        launchSharingDeferred.1 var5_10 = this;
                        boolean $i$f$collect = false;
                        this.L$0 = $this$launch;
                        this.L$1 = state;
                        this.L$2 = $this$collect$iv;
                        this.label = 1;
                        Object object2 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(this, $this$launch, (Ref.ObjectRef)state){
                            final /* synthetic */ launchSharingDeferred.1 this$0;
                            final /* synthetic */ CoroutineScope $this_launch$inlined;
                            final /* synthetic */ Ref.ObjectRef $state$inlined;
                            {
                                this.this$0 = var1_1;
                                this.$this_launch$inlined = coroutineScope;
                                this.$state$inlined = objectRef;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            @Nullable
                            public Object emit(Object object, @NotNull Continuation $completion) {
                                Unit unit;
                                void value;
                                Continuation continuation = $completion;
                                void value2 = value;
                                boolean bl = false;
                                MutableStateFlow mutableStateFlow = (MutableStateFlow)this.$state$inlined.element;
                                if (mutableStateFlow != null) {
                                    MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                                    boolean bl2 = false;
                                    boolean bl3 = false;
                                    MutableStateFlow it = mutableStateFlow2;
                                    boolean bl4 = false;
                                    it.setValue(value2);
                                    unit = Unit.INSTANCE;
                                } else {
                                    void it;
                                    CoroutineScope coroutineScope = this.$this_launch$inlined;
                                    boolean bl5 = false;
                                    boolean bl6 = false;
                                    CoroutineScope $this$run = coroutineScope;
                                    boolean bl7 = false;
                                    MutableStateFlow<void> mutableStateFlow3 = StateFlowKt.MutableStateFlow(value2);
                                    boolean bl8 = false;
                                    boolean bl9 = false;
                                    MutableStateFlow<void> mutableStateFlow4 = mutableStateFlow3;
                                    Ref.ObjectRef objectRef = this.$state$inlined;
                                    boolean bl10 = false;
                                    this.this$0.$result.complete(FlowKt.asStateFlow(it));
                                    Unit unit2 = Unit.INSTANCE;
                                    objectRef.element = mutableStateFlow3;
                                    unit = Unit.INSTANCE;
                                }
                                if (unit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return unit;
                                }
                                return Unit.INSTANCE;
                            }
                        }, var5_10);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Object object2;
                        Flow $this$collect$iv = (Flow)this.L$2;
                        Ref.ObjectRef state = (Ref.ObjectRef)this.L$1;
                        CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            object2 = $result;
                            return Unit.INSTANCE;
                        }
                        catch (Throwable e) {
                            this.$result.completeExceptionally(e);
                            throw e;
                        }
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$upstream = flow;
                this.$result = completableDeferred;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                CoroutineScope coroutineScope = function2.p$ = (CoroutineScope)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 2, null);
    }

    @NotNull
    public static final <T> SharedFlow<T> asSharedFlow(@NotNull MutableSharedFlow<T> $this$asSharedFlow) {
        return new ReadonlySharedFlow($this$asSharedFlow);
    }

    @NotNull
    public static final <T> StateFlow<T> asStateFlow(@NotNull MutableStateFlow<T> $this$asStateFlow) {
        return new ReadonlyStateFlow($this$asStateFlow);
    }

    @NotNull
    public static final <T> SharedFlow<T> onSubscription(@NotNull SharedFlow<? extends T> $this$onSubscription, @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> action) {
        return new SubscribedSharedFlow<T>($this$onSubscription, action);
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MigrationKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000x\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a\u00b8\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\n\"\u0004\b\u0004\u0010\u000b\"\u0004\b\u0005\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00070\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\t0\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\n0\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00032:\u0010\u0010\u001a6\b\u0001\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014\u001a\u009e\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\n\"\u0004\b\u0004\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00070\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\t0\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\n0\u000324\u0010\u0010\u001a0\b\u0001\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0015H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016\u001a\u0084\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\t\"\u0004\b\u0003\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00070\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\t0\u00032.\u0010\u0010\u001a*\b\u0001\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0017H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001aj\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b\"\u0004\b\u0002\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00070\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\b0\u00032(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0019H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001a\u001aI\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00040\u00032#\u0010\u001c\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00030\u001d\u00a2\u0006\u0002\b\u001eH\u0007\u001a>\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00030\u001dH\u0007\u001a+\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010\"\u001a\u0002H\u0004H\u0007\u00a2\u0006\u0002\u0010#\u001a,\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a&\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010%\u001a\u00020&H\u0007\u001a&\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010%\u001a\u00020&H\u0007\u001aV\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00040\u00032(\u0010 \u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00030\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*\u001a$\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00030\u0003H\u0007\u001aS\u0010,\u001a\u00020-\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000321\u0010.\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101\u001a$\u00102\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00030\u0003H\u0007\u001a&\u00103\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u00104\u001a\u000205H\u0007\u001a,\u00106\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a,\u00108\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a+\u00109\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u00107\u001a\u0002H\u0004H\u0007\u00a2\u0006\u0002\u0010#\u001aA\u00109\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u00107\u001a\u0002H\u00042\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0\u001dH\u0007\u00a2\u0006\u0002\u0010=\u001a\u001e\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a&\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010?\u001a\u00020@H\u0007\u001a&\u0010A\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u00104\u001a\u000205H\u0007\u001a\u001e\u0010B\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a&\u0010B\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010?\u001a\u00020@H\u0007\u001a~\u0010C\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010D\u001a\u0002H\u00062H\b\u0001\u0010E\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0006\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(F\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0019H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010G\u001an\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032F\u0010E\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(F\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0019H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010I\u001a&\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010K\u001a\u00020@H\u0007\u001a+\u0010L\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010\"\u001a\u0002H\u0004H\u0007\u00a2\u0006\u0002\u0010#\u001a,\u0010L\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001a\u0018\u0010M\u001a\u00020-\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0003H\u0007\u001aD\u0010M\u001a\u00020-\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\"\u0010N\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101\u001ah\u0010M\u001a\u00020-\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\"\u0010N\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)2\"\u0010O\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010P\u001a&\u0010Q\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u00104\u001a\u000205H\u0007\u001ae\u0010R\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00040\u000327\u0010\u0010\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(\"\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00030\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130)H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006S"}, d2={"noImpl", "", "cache", "Lkotlinx/coroutines/flow/Flow;", "T", "combineLatest", "R", "T1", "T2", "T3", "T4", "T5", "other", "other2", "other3", "other4", "transform", "Lkotlin/Function6;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function5;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function4;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function3;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "compose", "transformer", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "concatMap", "mapper", "concatWith", "value", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "delayEach", "timeMillis", "", "delayFlow", "flatMap", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "flatten", "forEach", "", "action", "Lkotlin/ParameterName;", "name", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)V", "merge", "observeOn", "context", "Lkotlin/coroutines/CoroutineContext;", "onErrorResume", "fallback", "onErrorResumeNext", "onErrorReturn", "predicate", "", "", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "publish", "bufferSize", "", "publishOn", "replay", "scanFold", "initial", "operation", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "scanReduce", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "skip", "count", "startWith", "subscribe", "onEach", "onError", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "subscribeOn", "switchMap", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__MigrationKt {
    @NotNull
    public static final Void noImpl() {
        throw (Throwable)new UnsupportedOperationException("Not implemented, should not be called");
    }

    @Deprecated(message="Collect flow in the desired context instead", level=DeprecationLevel.ERROR)
    @NotNull
    public static final <T> Flow<T> observeOn(@NotNull Flow<? extends T> $this$observeOn, @NotNull CoroutineContext context) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(message="Collect flow in the desired context instead", level=DeprecationLevel.ERROR)
    @NotNull
    public static final <T> Flow<T> publishOn(@NotNull Flow<? extends T> $this$publishOn, @NotNull CoroutineContext context) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(message="Use 'flowOn' instead", level=DeprecationLevel.ERROR)
    @NotNull
    public static final <T> Flow<T> subscribeOn(@NotNull Flow<? extends T> $this$subscribeOn, @NotNull CoroutineContext context) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith=@ReplaceWith(imports={}, expression="catch { emitAll(fallback) }"))
    @NotNull
    public static final <T> Flow<T> onErrorResume(@NotNull Flow<? extends T> $this$onErrorResume, @NotNull Flow<? extends T> fallback) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith=@ReplaceWith(imports={}, expression="catch { emitAll(fallback) }"))
    @NotNull
    public static final <T> Flow<T> onErrorResumeNext(@NotNull Flow<? extends T> $this$onErrorResumeNext, @NotNull Flow<? extends T> fallback) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(message="Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead", level=DeprecationLevel.ERROR)
    public static final <T> void subscribe(@NotNull Flow<? extends T> $this$subscribe) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(message="Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead", level=DeprecationLevel.ERROR)
    public static final <T> void subscribe(@NotNull Flow<? extends T> $this$subscribe, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> onEach) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(message="Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead", level=DeprecationLevel.ERROR)
    public static final <T> void subscribe(@NotNull Flow<? extends T> $this$subscribe, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> onEach, @NotNull Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> onError) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue is 'flatMapConcat'", replaceWith=@ReplaceWith(imports={}, expression="flatMapConcat(mapper)"))
    @NotNull
    public static final <T, R> Flow<R> flatMap(@NotNull Flow<? extends T> $this$flatMap, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> mapper) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith=@ReplaceWith(imports={}, expression="flatMapConcat(mapper)"))
    @NotNull
    public static final <T, R> Flow<R> concatMap(@NotNull Flow<? extends T> $this$concatMap, @NotNull Function1<? super T, ? extends Flow<? extends R>> mapper) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'merge' is 'flattenConcat'", replaceWith=@ReplaceWith(imports={}, expression="flattenConcat()"))
    @NotNull
    public static final <T> Flow<T> merge(@NotNull Flow<? extends Flow<? extends T>> $this$merge) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'flatten' is 'flattenConcat'", replaceWith=@ReplaceWith(imports={}, expression="flattenConcat()"))
    @NotNull
    public static final <T> Flow<T> flatten(@NotNull Flow<? extends Flow<? extends T>> $this$flatten) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'compose' is 'let'", replaceWith=@ReplaceWith(imports={}, expression="let(transformer)"))
    @NotNull
    public static final <T, R> Flow<R> compose(@NotNull Flow<? extends T> $this$compose, @NotNull Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> transformer) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'skip' is 'drop'", replaceWith=@ReplaceWith(imports={}, expression="drop(count)"))
    @NotNull
    public static final <T> Flow<T> skip(@NotNull Flow<? extends T> $this$skip, int count2) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'forEach' is 'collect'", replaceWith=@ReplaceWith(imports={}, expression="collect(block)"))
    public static final <T> void forEach(@NotNull Flow<? extends T> $this$forEach, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow has less verbose 'scan' shortcut", replaceWith=@ReplaceWith(imports={}, expression="scan(initial, operation)"))
    @NotNull
    public static final <T, R> Flow<R> scanFold(@NotNull Flow<? extends T> $this$scanFold, R initial, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith=@ReplaceWith(imports={}, expression="catch { emit(fallback) }"))
    @NotNull
    public static final <T> Flow<T> onErrorReturn(@NotNull Flow<? extends T> $this$onErrorReturn, T fallback) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith=@ReplaceWith(imports={}, expression="catch { e -> if (predicate(e)) emit(fallback) else throw e }"))
    @NotNull
    public static final <T> Flow<T> onErrorReturn(@NotNull Flow<? extends T> $this$onErrorReturn, T fallback, @NotNull Function1<? super Throwable, Boolean> predicate) {
        return FlowKt.catch($this$onErrorReturn, new Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object>(predicate, fallback, null){
            private FlowCollector p$;
            private Throwable p$0;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ Function1 $predicate;
            final /* synthetic */ Object $fallback;

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$catch = this.p$;
                        Throwable e = this.p$0;
                        if (!((Boolean)this.$predicate.invoke(e)).booleanValue()) {
                            throw e;
                        }
                        this.L$0 = $this$catch;
                        this.L$1 = e;
                        this.label = 1;
                        Object object2 = $this$catch.emit(this.$fallback, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Throwable e = (Throwable)this.L$1;
                        FlowCollector $this$catch = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$predicate = function1;
                this.$fallback = object;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super T> $this$create, @NotNull Throwable e, @NotNull Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<? super T> flowCollector = function3.p$ = $this$create;
                Throwable throwable = function3.p$0 = e;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((FlowCollector)object, (Throwable)object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ Flow onErrorReturn$default(Flow flow, Object object, Function1 function1, int n, Object object2) {
        if ((n & 2) != 0) {
            function1 = onErrorReturn.1.INSTANCE;
        }
        return FlowKt.onErrorReturn(flow, object, function1);
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith=@ReplaceWith(imports={}, expression="onStart { emit(value) }"))
    @NotNull
    public static final <T> Flow<T> startWith(@NotNull Flow<? extends T> $this$startWith, T value) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith=@ReplaceWith(imports={}, expression="onStart { emitAll(other) }"))
    @NotNull
    public static final <T> Flow<T> startWith(@NotNull Flow<? extends T> $this$startWith, @NotNull Flow<? extends T> other) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith=@ReplaceWith(imports={}, expression="onCompletion { emit(value) }"))
    @NotNull
    public static final <T> Flow<T> concatWith(@NotNull Flow<? extends T> $this$concatWith, T value) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emitAll(other) }'", replaceWith=@ReplaceWith(imports={}, expression="onCompletion { emitAll(other) }"))
    @NotNull
    public static final <T> Flow<T> concatWith(@NotNull Flow<? extends T> $this$concatWith, @NotNull Flow<? extends T> other) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'combineLatest' is 'combine'", replaceWith=@ReplaceWith(imports={}, expression="this.combine(other, transform)"))
    @NotNull
    public static final <T1, T2, R> Flow<R> combineLatest(@NotNull Flow<? extends T1> $this$combineLatest, @NotNull Flow<? extends T2> other, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.combine($this$combineLatest, other, transform2);
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'combineLatest' is 'combine'", replaceWith=@ReplaceWith(imports={}, expression="combine(this, other, other2, transform)"))
    @NotNull
    public static final <T1, T2, T3, R> Flow<R> combineLatest(@NotNull Flow<? extends T1> $this$combineLatest, @NotNull Flow<? extends T2> other, @NotNull Flow<? extends T3> other2, @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.combine($this$combineLatest, other, other2, transform2);
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'combineLatest' is 'combine'", replaceWith=@ReplaceWith(imports={}, expression="combine(this, other, other2, other3, transform)"))
    @NotNull
    public static final <T1, T2, T3, T4, R> Flow<R> combineLatest(@NotNull Flow<? extends T1> $this$combineLatest, @NotNull Flow<? extends T2> other, @NotNull Flow<? extends T3> other2, @NotNull Flow<? extends T4> other3, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.combine($this$combineLatest, other, other2, other3, transform2);
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'combineLatest' is 'combine'", replaceWith=@ReplaceWith(imports={}, expression="combine(this, other, other2, other3, transform)"))
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combineLatest(@NotNull Flow<? extends T1> $this$combineLatest, @NotNull Flow<? extends T2> other, @NotNull Flow<? extends T3> other2, @NotNull Flow<? extends T4> other3, @NotNull Flow<? extends T5> other4, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.combine($this$combineLatest, other, other2, other3, other4, transform2);
    }

    @Deprecated(level=DeprecationLevel.WARNING, message="Use 'onStart { delay(timeMillis) }'", replaceWith=@ReplaceWith(imports={}, expression="onStart { delay(timeMillis) }"))
    @NotNull
    public static final <T> Flow<T> delayFlow(@NotNull Flow<? extends T> $this$delayFlow, long timeMillis) {
        return FlowKt.onStart($this$delayFlow, new Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object>(timeMillis, null){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ long $timeMillis;

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$onStart = this.p$;
                        this.L$0 = $this$onStart;
                        this.label = 1;
                        Object object2 = DelayKt.delay(this.$timeMillis, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$onStart = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$timeMillis = l;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector flowCollector = function2.p$ = (FlowCollector)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @Deprecated(level=DeprecationLevel.WARNING, message="Use 'onEach { delay(timeMillis) }'", replaceWith=@ReplaceWith(imports={}, expression="onEach { delay(timeMillis) }"))
    @NotNull
    public static final <T> Flow<T> delayEach(@NotNull Flow<? extends T> $this$delayEach, long timeMillis) {
        return FlowKt.onEach($this$delayEach, new Function2<T, Continuation<? super Unit>, Object>(timeMillis, null){
            private Object p$0;
            Object L$0;
            int label;
            final /* synthetic */ long $timeMillis;

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Object it;
                        ResultKt.throwOnFailure($result);
                        this.L$0 = it = this.p$0;
                        this.label = 1;
                        Object object2 = DelayKt.delay(this.$timeMillis, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Object it = this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$timeMillis = l;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<T, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                Object object = function2.p$0 = value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith=@ReplaceWith(imports={}, expression="this.flatMapLatest(transform)"))
    @NotNull
    public static final <T, R> Flow<R> switchMap(@NotNull Flow<? extends T> $this$switchMap, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> transform2) {
        Flow<? extends T> $this$flatMapLatest$iv = $this$switchMap;
        boolean $i$f$flatMapLatest = false;
        return FlowKt.transformLatest($this$flatMapLatest$iv, new Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>(transform2, null){
            private FlowCollector p$;
            private Object p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ Function2 $transform;
            {
                this.$transform = function2;
                super(3, continuation);
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$transformLatest = this.p$;
                        it = this.p$0;
                        var5_7 = $this$transformLatest;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.L$2 = var5_7;
                        this.label = 1;
                        v0 = this.$transform.invoke(it, this);
                        if (v0 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        var5_7 = (FlowCollector)this.L$2;
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl22:
                        // 2 sources

                        var6_9 = (Flow)v0;
                        var7_11 = this;
                        $i$f$emitAll = false;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.L$2 = $this$emitAll$iv;
                        this.L$3 = flow$iv;
                        this.label = 2;
                        v1 = flow$iv.collect($this$emitAll$iv, var7_11);
                        if (v1 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        flow$iv = (Flow)this.L$3;
                        $this$emitAll$iv = (FlowCollector)this.L$2;
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl41:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, T it, @NotNull Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                function3.p$ = $this$create;
                function3.p$0 = it;
                Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> function32 = function3;
                return function32;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((FlowCollector)object, object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @Deprecated(level=DeprecationLevel.WARNING, message="'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith=@ReplaceWith(imports={}, expression="runningReduce(operation)"))
    @NotNull
    public static final <T> Flow<T> scanReduce(@NotNull Flow<? extends T> $this$scanReduce, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> operation) {
        return FlowKt.runningReduce($this$scanReduce, operation);
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith=@ReplaceWith(imports={}, expression="this.shareIn(scope, 0)"))
    @NotNull
    public static final <T> Flow<T> publish(@NotNull Flow<? extends T> $this$publish) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith=@ReplaceWith(imports={}, expression="this.buffer(bufferSize).shareIn(scope, 0)"))
    @NotNull
    public static final <T> Flow<T> publish(@NotNull Flow<? extends T> $this$publish, int bufferSize) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith=@ReplaceWith(imports={}, expression="this.shareIn(scope, Int.MAX_VALUE)"))
    @NotNull
    public static final <T> Flow<T> replay(@NotNull Flow<? extends T> $this$replay) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith=@ReplaceWith(imports={}, expression="this.shareIn(scope, bufferSize)"))
    @NotNull
    public static final <T> Flow<T> replay(@NotNull Flow<? extends T> $this$replay, int bufferSize) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStared.Lazily' argument'", replaceWith=@ReplaceWith(imports={}, expression="this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)"))
    @NotNull
    public static final <T> Flow<T> cache(@NotNull Flow<? extends T> $this$cache) {
        Void void_ = FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
}


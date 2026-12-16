// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.util.Comparator;
import java.io.PrintStream;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobSupport;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlin.concurrent.ThreadsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.AgentPremain;
import java.lang.reflect.Constructor;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.text.SimpleDateFormat;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u00d2\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u00c0\u0002\u0018\u00002\u00020\u0013:\u0002\u008f\u0001B\t\b\u0002¢\u0006\u0004\b\u0001\u0010\u0002J3\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0014*\u00020\u00132\u001c\u0010\u0018\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0015H\u0082\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f¢\u0006\u0004\b\u001d\u0010\u0012J)\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010\u001e\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f¢\u0006\u0004\b!\u0010\"J5\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000fH\u0002¢\u0006\u0004\b'\u0010(J?\u0010/\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020.0-2\u0006\u0010*\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001f0+2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000fH\u0002¢\u0006\u0004\b/\u00100J3\u00102\u001a\u00020)2\u0006\u00101\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001f0+2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000fH\u0002¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f\u0018\u000104H\u0002¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020#2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\f¢\u0006\u0004\b;\u0010\u0002J%\u0010=\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000fH\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010@\u001a\u00020\f2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b@\u0010AJ)\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\bE\u0010FJ\u001b\u0010I\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\bH\u0010FJ'\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f\"\b\b\u0000\u0010\u0003*\u00020J2\u0006\u0010K\u001a\u00028\u0000H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\fH\u0002¢\u0006\u0004\bN\u0010\u0002J\u000f\u0010O\u001a\u00020\fH\u0002¢\u0006\u0004\bO\u0010\u0002J\r\u0010P\u001a\u00020\f¢\u0006\u0004\bP\u0010\u0002J\u001f\u0010R\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020Q2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bR\u0010SJ#\u0010T\u001a\u00020\f2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bT\u0010UJ/\u0010T\u001a\u00020\f2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030\u00162\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bT\u0010VJ;\u0010^\u001a\u00020\f*\u0002072\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020X0W2\n\u0010\\\u001a\u00060Zj\u0002`[2\u0006\u0010]\u001a\u00020#H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020.*\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b`\u0010aJ\u001d\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016*\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b?\u0010bJ\u001a\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016*\u00020QH\u0082\u0010¢\u0006\u0004\b?\u0010cJ\u0016\u0010d\u001a\u0004\u0018\u00010Q*\u00020QH\u0082\u0010¢\u0006\u0004\bd\u0010eJ\u001b\u0010f\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u001f0\u000fH\u0002¢\u0006\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020#8\u0002@\u0002X\u0082T¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010k\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X0j8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR \u0010p\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160m8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR&\u0010q\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\u0004\u0012\u00020.0j8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010lR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR$\u0010x\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f\u0018\u0001048\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\"\u0010z\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0019\u0010\u0080\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0083\u0001\u001a\u00020.8@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010}R&\u0010\u0084\u0001\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010{\u001a\u0005\b\u0085\u0001\u0010}\"\u0005\b\u0086\u0001\u0010\u007fR\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R$\u0010\u008c\u0001\u001a\u00020#*\u0002078B@\u0002X\u0082\u0004¢\u0006\u000f\u0012\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0005\b\u0089\u0001\u0010:R\u001d\u0010\u008d\u0001\u001a\u00020.*\u00020\u001f8B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0090\u0001" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;", "<init>", "()V", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame;", "frame", "createOwner", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/StackTraceFrame;)Lkotlin/coroutines/Continuation;", "Ljava/io/PrintStream;", "out", "", "dumpCoroutines", "(Ljava/io/PrintStream;)V", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfo;", "dumpCoroutinesInfo", "()Ljava/util/List;", "", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "create", "dumpCoroutinesInfoImpl", "(Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "dumpCoroutinesSynchronized", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebuggerInfo;", "dumpDebuggerInfo", "info", "Ljava/lang/StackTraceElement;", "coroutineTrace", "enhanceStackTraceWithThreadDump", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;Ljava/util/List;)Ljava/util/List;", "", "state", "Ljava/lang/Thread;", "thread", "enhanceStackTraceWithThreadDumpImpl", "(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;", "", "indexOfResumeWith", "", "actualTrace", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "", "findContinuationStartIndex", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lkotlin/Pair;", "frameIndex", "findIndexOfFrame", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "getDynamicAttach", "()Lkotlin/jvm/functions/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "hierarchyToString", "(Lkotlinx/coroutines/Job;)Ljava/lang/String;", "install", "frames", "printStackTrace", "(Ljava/io/PrintStream;Ljava/util/List;)V", "owner", "probeCoroutineCompleted", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)V", "probeCoroutineCreated$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "probeCoroutineCreated", "probeCoroutineResumed$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)V", "probeCoroutineResumed", "probeCoroutineSuspended$kotlinx_coroutines_core", "probeCoroutineSuspended", "", "throwable", "sanitizeStackTrace", "(Ljava/lang/Throwable;)Ljava/util/List;", "startWeakRefCleanerThread", "stopWeakRefCleanerThread", "uninstall", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "updateRunningState", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/String;)V", "updateState", "(Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "map", "Ljava/lang/StringBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "builder", "indent", "build", "(Lkotlinx/coroutines/Job;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V", "isFinished", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "realCaller", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "toStackTraceFrame", "(Ljava/util/List;)Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "ARTIFICIAL_FRAME_MESSAGE", "Ljava/lang/String;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "callerInfoCache", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/ConcurrentWeakMap;", "", "getCapturedCoroutines", "()Ljava/util/Set;", "capturedCoroutines", "capturedCoroutinesMap", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "coroutineStateLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "dynamicAttach", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;", "enableCreationStackTraces", "Z", "getEnableCreationStackTraces", "()Z", "setEnableCreationStackTraces", "(Z)V", "installations", "I", "isInstalled$kotlinx_coroutines_core", "isInstalled", "sanitizeStackTraces", "getSanitizeStackTraces", "setSanitizeStackTraces", "weakRefCleanerThread", "Ljava/lang/Thread;", "getDebugString", "getDebugString$annotations", "(Lkotlinx/coroutines/Job;)V", "debugString", "isInternalMethod", "(Ljava/lang/StackTraceElement;)Z", "CoroutineOwner", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DebugProbesImpl
{
    private static final String ARTIFICIAL_FRAME_MESSAGE = "Coroutine creation stacktrace";
    private static final SimpleDateFormat dateFormat;
    private static Thread weakRefCleanerThread;
    private static final ConcurrentWeakMap<CoroutineOwner<?>, Boolean> capturedCoroutinesMap;
    private static volatile int installations;
    static final /* synthetic */ DebugProbesImplSequenceNumberRefVolatile debugProbesImplSequenceNumberRefVolatile;
    static final /* synthetic */ AtomicLongFieldUpdater sequenceNumber$FU;
    private static final ReentrantReadWriteLock coroutineStateLock;
    private static boolean sanitizeStackTraces;
    private static boolean enableCreationStackTraces;
    private static final Function1<Boolean, Unit> dynamicAttach;
    private static final ConcurrentWeakMap<CoroutineStackFrame, DebugCoroutineInfoImpl> callerInfoCache;
    public static final DebugProbesImpl INSTANCE;
    
    private final Set<CoroutineOwner<?>> getCapturedCoroutines() {
        return DebugProbesImpl.capturedCoroutinesMap.keySet();
    }
    
    public final boolean isInstalled$kotlinx_coroutines_core() {
        return DebugProbesImpl.installations > 0;
    }
    
    public final boolean getSanitizeStackTraces() {
        return DebugProbesImpl.sanitizeStackTraces;
    }
    
    public final void setSanitizeStackTraces(final boolean <set-?>) {
        DebugProbesImpl.sanitizeStackTraces = <set-?>;
    }
    
    public final boolean getEnableCreationStackTraces() {
        return DebugProbesImpl.enableCreationStackTraces;
    }
    
    public final void setEnableCreationStackTraces(final boolean <set-?>) {
        DebugProbesImpl.enableCreationStackTraces = <set-?>;
    }
    
    private final Function1<Boolean, Unit> getDynamicAttach() {
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final DebugProbesImpl $this$runCatching = this;
            final int n = 0;
            final Class clz = Class.forName("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach");
            final Constructor ctor = clz.getConstructors()[0];
            final Object instance = ctor.newInstance(new Object[0]);
            if (instance == null) {
                throw new NullPointerException("null cannot be cast to non-null type (kotlin.Boolean) -> kotlin.Unit");
            }
            o = Result.constructor-impl(TypeIntrinsics.beforeCheckcastToFunctionOfArity(instance, 1));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object arg0 = o;
        return (Function1<Boolean, Unit>)(Result.isFailure-impl(arg0) ? null : arg0);
    }
    
    public final void install() {
        final ReentrantReadWriteLock coroutineStateLock = DebugProbesImpl.coroutineStateLock;
        final ReentrantReadWriteLock.ReadLock lock = coroutineStateLock.readLock();
        final int n = (coroutineStateLock.getWriteHoldCount() == 0) ? coroutineStateLock.getReadHoldCount() : 0;
        for (int i = 0; i < n; ++i) {
            lock.unlock();
        }
        final ReentrantReadWriteLock.WriteLock writeLock = coroutineStateLock.writeLock();
        writeLock.lock();
        try {
            final int n2 = 0;
            ++DebugProbesImpl.installations;
            if (DebugProbesImpl.installations > 1) {
                return;
            }
            DebugProbesImpl.INSTANCE.startWeakRefCleanerThread();
            if (AgentPremain.INSTANCE.isInstalledStatically()) {
                return;
            }
            final Function1<Boolean, Unit> dynamicAttach = DebugProbesImpl.dynamicAttach;
            if (dynamicAttach != null) {
                final Unit unit = dynamicAttach.invoke(true);
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                lock.lock();
            }
            writeLock.unlock();
        }
    }
    
    public final void uninstall() {
        final ReentrantReadWriteLock coroutineStateLock = DebugProbesImpl.coroutineStateLock;
        final ReentrantReadWriteLock.ReadLock lock = coroutineStateLock.readLock();
        final int n = (coroutineStateLock.getWriteHoldCount() == 0) ? coroutineStateLock.getReadHoldCount() : 0;
        for (int i = 0; i < n; ++i) {
            lock.unlock();
        }
        final ReentrantReadWriteLock.WriteLock writeLock = coroutineStateLock.writeLock();
        writeLock.lock();
        try {
            final int n2 = 0;
            if (!DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_core()) {
                final int n3 = 0;
                throw new IllegalStateException("Agent was not installed".toString());
            }
            --DebugProbesImpl.installations;
            if (DebugProbesImpl.installations != 0) {
                return;
            }
            DebugProbesImpl.INSTANCE.stopWeakRefCleanerThread();
            DebugProbesImpl.capturedCoroutinesMap.clear();
            DebugProbesImpl.callerInfoCache.clear();
            if (AgentPremain.INSTANCE.isInstalledStatically()) {
                return;
            }
            final Function1<Boolean, Unit> dynamicAttach = DebugProbesImpl.dynamicAttach;
            if (dynamicAttach != null) {
                final Unit unit = dynamicAttach.invoke(false);
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                lock.lock();
            }
            writeLock.unlock();
        }
    }
    
    private final void startWeakRefCleanerThread() {
        DebugProbesImpl.weakRefCleanerThread = ThreadsKt.thread$default(false, true, null, "Coroutines Debugger Cleaner", 0, (Function0)DebugProbesImpl$startWeakRefCleanerThread.DebugProbesImpl$startWeakRefCleanerThread$1.INSTANCE, 21, null);
    }
    
    private final void stopWeakRefCleanerThread() {
        final Thread weakRefCleanerThread = DebugProbesImpl.weakRefCleanerThread;
        if (weakRefCleanerThread != null) {
            weakRefCleanerThread.interrupt();
        }
        DebugProbesImpl.weakRefCleanerThread = null;
    }
    
    @NotNull
    public final String hierarchyToString(@NotNull final Job job) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_2       
        //     4: iconst_0       
        //     5: istore_3       
        //     6: iconst_0       
        //     7: istore          4
        //     9: aload_2        
        //    10: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    13: astore          4
        //    15: aload_2        
        //    16: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //    19: ifne            29
        //    22: aload_2        
        //    23: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //    26: goto            30
        //    29: iconst_0       
        //    30: istore          5
        //    32: iconst_0       
        //    33: istore          6
        //    35: iconst_0       
        //    36: istore          7
        //    38: iconst_0       
        //    39: istore          7
        //    41: iload           5
        //    43: istore          8
        //    45: iload           7
        //    47: iload           8
        //    49: if_icmpge       70
        //    52: iload           7
        //    54: istore          9
        //    56: iconst_0       
        //    57: istore          10
        //    59: aload           4
        //    61: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //    64: iinc            7, 1
        //    67: goto            45
        //    70: aload_2        
        //    71: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //    74: astore          6
        //    76: aload           6
        //    78: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //    81: nop            
        //    82: iconst_0       
        //    83: istore          $i$a$-write-DebugProbesImpl$hierarchyToString$1
        //    85: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInstalled$kotlinx_coroutines_core:()Z
        //    91: istore          12
        //    93: iconst_0       
        //    94: istore          13
        //    96: iconst_0       
        //    97: istore          14
        //    99: iload           12
        //   101: ifne            128
        //   104: iconst_0       
        //   105: istore          $i$a$-check-DebugProbesImpl$hierarchyToString$1$1
        //   107: ldc_w           "Debug probes are not installed"
        //   110: astore          14
        //   112: new             Ljava/lang/IllegalStateException;
        //   115: dup            
        //   116: aload           14
        //   118: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   121: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   124: checkcast       Ljava/lang/Throwable;
        //   127: athrow         
        //   128: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   131: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.getCapturedCoroutines:()Ljava/util/Set;
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: astore          $this$filter$iv
        //   139: iconst_0       
        //   140: istore          $i$f$filter
        //   142: aload           $this$filter$iv
        //   144: astore          15
        //   146: new             Ljava/util/ArrayList;
        //   149: dup            
        //   150: invokespecial   java/util/ArrayList.<init>:()V
        //   153: checkcast       Ljava/util/Collection;
        //   156: astore          destination$iv$iv
        //   158: iconst_0       
        //   159: istore          $i$f$filterTo
        //   161: aload           $this$filterTo$iv$iv
        //   163: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   168: astore          18
        //   170: aload           18
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            244
        //   180: aload           18
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: astore          element$iv$iv
        //   189: aload           element$iv$iv
        //   191: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   194: astore          it
        //   196: iconst_0       
        //   197: istore          $i$a$-filter-DebugProbesImpl$hierarchyToString$1$jobToStack$1
        //   199: aload           it
        //   201: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   204: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   209: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.Key:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job$Key;
        //   212: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;
        //   215: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;
        //   220: ifnull          227
        //   223: iconst_1       
        //   224: goto            228
        //   227: iconst_0       
        //   228: ifeq            170
        //   231: aload           destination$iv$iv
        //   233: aload           element$iv$iv
        //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            170
        //   244: aload           destination$iv$iv
        //   246: checkcast       Ljava/util/List;
        //   249: checkcast       Ljava/lang/Iterable;
        //   252: astore          $this$associateBy$iv
        //   254: iconst_0       
        //   255: istore          $i$f$associateBy
        //   257: aload           $this$associateBy$iv
        //   259: bipush          10
        //   261: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   264: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   267: bipush          16
        //   269: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   272: istore          capacity$iv
        //   274: aload           $this$associateBy$iv
        //   276: astore          16
        //   278: new             Ljava/util/LinkedHashMap;
        //   281: dup            
        //   282: iload           capacity$iv
        //   284: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   287: checkcast       Ljava/util/Map;
        //   290: astore          destination$iv$iv
        //   292: iconst_0       
        //   293: istore          $i$f$associateByTo
        //   295: aload           $this$associateByTo$iv$iv
        //   297: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   302: astore          19
        //   304: aload           19
        //   306: invokeinterface java/util/Iterator.hasNext:()Z
        //   311: ifeq            392
        //   314: aload           19
        //   316: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   321: astore          element$iv$iv
        //   323: aload           destination$iv$iv
        //   325: aload           element$iv$iv
        //   327: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   330: astore          21
        //   332: astore          22
        //   334: iconst_0       
        //   335: istore          $i$a$-associateBy-DebugProbesImpl$hierarchyToString$1$jobToStack$2
        //   337: aload           it
        //   339: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   342: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   347: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobKt.getJob:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   350: astore          24
        //   352: aload           22
        //   354: aload           24
        //   356: aload           element$iv$iv
        //   358: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   361: astore          21
        //   363: astore          24
        //   365: astore          22
        //   367: iconst_0       
        //   368: istore          $i$a$-associateBy-DebugProbesImpl$hierarchyToString$1$jobToStack$3
        //   370: aload           it
        //   372: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   375: astore          25
        //   377: aload           22
        //   379: aload           24
        //   381: aload           25
        //   383: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   388: pop            
        //   389: goto            304
        //   392: aload           destination$iv$iv
        //   394: nop            
        //   395: astore          jobToStack
        //   397: iconst_0       
        //   398: istore          13
        //   400: iconst_0       
        //   401: istore          14
        //   403: new             Ljava/lang/StringBuilder;
        //   406: dup            
        //   407: invokespecial   java/lang/StringBuilder.<init>:()V
        //   410: astore          14
        //   412: iconst_0       
        //   413: istore          15
        //   415: iconst_0       
        //   416: istore          16
        //   418: aload           14
        //   420: astore          $this$buildString
        //   422: iconst_0       
        //   423: istore          $i$a$-buildString-DebugProbesImpl$hierarchyToString$1$2
        //   425: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   428: aload_1         /* job */
        //   429: aload           jobToStack
        //   431: aload           $this$buildString
        //   433: ldc_w           ""
        //   436: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.build:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V
        //   439: nop            
        //   440: aload           14
        //   442: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   445: dup            
        //   446: ldc_w           "StringBuilder().apply(builderAction).toString()"
        //   449: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   452: astore          26
        //   454: iconst_0       
        //   455: istore          8
        //   457: iconst_0       
        //   458: istore          9
        //   460: iconst_0       
        //   461: istore          9
        //   463: iload           5
        //   465: istore          10
        //   467: iload           9
        //   469: iload           10
        //   471: if_icmpge       492
        //   474: iload           9
        //   476: istore          11
        //   478: iconst_0       
        //   479: istore          12
        //   481: aload           4
        //   483: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   486: iinc            9, 1
        //   489: goto            467
        //   492: aload           6
        //   494: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   497: aload           26
        //   499: areturn        
        //   500: astore          7
        //   502: iconst_0       
        //   503: istore          8
        //   505: iconst_0       
        //   506: istore          9
        //   508: iconst_0       
        //   509: istore          9
        //   511: iload           5
        //   513: istore          10
        //   515: iload           9
        //   517: iload           10
        //   519: if_icmpge       540
        //   522: iload           9
        //   524: istore          11
        //   526: iconst_0       
        //   527: istore          12
        //   529: aload           4
        //   531: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   534: iinc            9, 1
        //   537: goto            515
        //   540: aload           6
        //   542: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   545: aload           7
        //   547: athrow         
        //    StackMapTable: 00 10 FE 00 1D 07 00 F7 01 07 01 04 40 01 FF 00 0E 00 09 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 01 01 01 00 00 18 FF 00 39 00 0F 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 01 01 00 00 FF 00 29 00 13 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 07 01 61 01 07 01 61 07 01 67 01 07 01 6D 00 00 FE 00 38 07 00 04 07 00 96 01 40 01 F8 00 0F FF 00 3B 00 14 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 07 01 61 01 01 07 01 61 07 01 A7 01 07 01 6D 00 00 FB 00 57 FF 00 4A 00 1B 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 01 01 01 01 01 00 01 07 01 B5 01 01 07 01 B5 01 07 01 6D 00 00 00 00 00 00 07 01 C5 00 00 18 FF 00 07 00 09 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 00 01 00 01 07 00 B6 FF 00 0E 00 0B 07 00 02 07 01 5B 07 00 F7 01 07 01 04 01 07 01 0D 07 00 B6 01 01 01 00 00 18
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  81     454    500    548    Any
        //  500    502    500    548    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void build(final Job $this$build, final Map<Job, DebugCoroutineInfoImpl> map, final StringBuilder builder, final String indent) {
        final DebugCoroutineInfoImpl info = map.get($this$build);
        String newIndent = null;
        if (info == null) {
            if (!($this$build instanceof ScopeCoroutine)) {
                builder.append(indent + this.getDebugString($this$build) + '\n');
                newIndent = indent + "\t";
            }
            else {
                newIndent = indent;
            }
        }
        else {
            final StackTraceElement element = CollectionsKt___CollectionsKt.firstOrNull((List<? extends StackTraceElement>)info.lastObservedStackTrace());
            final String state = info.getState();
            builder.append(indent + this.getDebugString($this$build) + ", continuation is " + state + " at line " + element + '\n');
            newIndent = indent + "\t";
        }
        for (final Job child : $this$build.getChildren()) {
            this.build(child, map, builder, newIndent);
        }
    }
    
    private final String getDebugString(final Job $this$debugString) {
        return ($this$debugString instanceof JobSupport) ? ((JobSupport)$this$debugString).toDebugString() : $this$debugString.toString();
    }
    
    private final <R> List<R> dumpCoroutinesInfoImpl(final Function2<? super CoroutineOwner<?>, ? super CoroutineContext, ? extends R> create) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$dumpCoroutinesInfoImpl */
        //     3: aload_0         /* this */
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCoroutineStateLock$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     7: astore_3       
        //     8: iconst_0       
        //     9: istore          4
        //    11: iconst_0       
        //    12: istore          5
        //    14: aload_3        
        //    15: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    18: astore          5
        //    20: aload_3        
        //    21: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //    24: ifne            34
        //    27: aload_3        
        //    28: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //    31: goto            35
        //    34: iconst_0       
        //    35: istore          6
        //    37: iconst_0       
        //    38: istore          7
        //    40: iconst_0       
        //    41: istore          8
        //    43: iconst_0       
        //    44: istore          8
        //    46: iload           6
        //    48: istore          9
        //    50: iload           8
        //    52: iload           9
        //    54: if_icmpge       75
        //    57: iload           8
        //    59: istore          10
        //    61: iconst_0       
        //    62: istore          11
        //    64: aload           5
        //    66: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //    69: iinc            8, 1
        //    72: goto            50
        //    75: aload_3        
        //    76: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //    79: astore          7
        //    81: aload           7
        //    83: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //    86: nop            
        //    87: iconst_0       
        //    88: istore          $i$a$-write-DebugProbesImpl$dumpCoroutinesInfoImpl$1
        //    90: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInstalled$kotlinx_coroutines_core:()Z
        //    96: istore          13
        //    98: iconst_0       
        //    99: istore          14
        //   101: iconst_0       
        //   102: istore          15
        //   104: iload           13
        //   106: ifne            133
        //   109: iconst_0       
        //   110: istore          $i$a$-check-DebugProbesImpl$dumpCoroutinesInfoImpl$1$1
        //   112: ldc_w           "Debug probes are not installed"
        //   115: astore          15
        //   117: new             Ljava/lang/IllegalStateException;
        //   120: dup            
        //   121: aload           15
        //   123: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   126: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   129: checkcast       Ljava/lang/Throwable;
        //   132: athrow         
        //   133: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCapturedCoroutines$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/Set;
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: astore          $this$sortedBy$iv
        //   144: iconst_0       
        //   145: istore          $i$f$sortedBy
        //   147: aload           $this$sortedBy$iv
        //   149: iconst_0       
        //   150: istore          15
        //   152: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$1;
        //   155: dup            
        //   156: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$1.<init>:()V
        //   159: checkcast       Ljava/util/Comparator;
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   165: checkcast       Ljava/lang/Iterable;
        //   168: astore          $this$mapNotNull$iv
        //   170: iconst_0       
        //   171: istore          $i$f$mapNotNull
        //   173: aload           $this$mapNotNull$iv
        //   175: astore          15
        //   177: new             Ljava/util/ArrayList;
        //   180: dup            
        //   181: invokespecial   java/util/ArrayList.<init>:()V
        //   184: checkcast       Ljava/util/Collection;
        //   187: astore          destination$iv$iv
        //   189: iconst_0       
        //   190: istore          $i$f$mapNotNullTo
        //   192: aload           $this$mapNotNullTo$iv$iv
        //   194: astore          $this$forEach$iv$iv$iv
        //   196: iconst_0       
        //   197: istore          $i$f$forEach
        //   199: aload           $this$forEach$iv$iv$iv
        //   201: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   206: astore          20
        //   208: aload           20
        //   210: invokeinterface java/util/Iterator.hasNext:()Z
        //   215: ifeq            338
        //   218: aload           20
        //   220: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   225: astore          element$iv$iv$iv
        //   227: aload           element$iv$iv$iv
        //   229: astore          element$iv$iv
        //   231: iconst_0       
        //   232: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   234: aload           element$iv$iv
        //   236: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   239: astore          owner
        //   241: iconst_0       
        //   242: istore          $i$a$-mapNotNull-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3
        //   244: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   247: aload           owner
        //   249: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$isFinished:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z
        //   252: ifeq            259
        //   255: aconst_null    
        //   256: goto            301
        //   259: aload           owner
        //   261: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   264: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   267: dup            
        //   268: ifnull          299
        //   271: astore          26
        //   273: iconst_0       
        //   274: istore          27
        //   276: iconst_0       
        //   277: istore          28
        //   279: aload           26
        //   281: astore          context
        //   283: iconst_0       
        //   284: istore          $i$a$-let-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3$1
        //   286: aload_1         /* create */
        //   287: aload           owner
        //   289: aload           context
        //   291: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   296: goto            301
        //   299: pop            
        //   300: aconst_null    
        //   301: dup            
        //   302: ifnull          333
        //   305: astore          31
        //   307: iconst_0       
        //   308: istore          32
        //   310: iconst_0       
        //   311: istore          33
        //   313: aload           31
        //   315: astore          it$iv$iv
        //   317: iconst_0       
        //   318: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   320: aload           destination$iv$iv
        //   322: aload           it$iv$iv
        //   324: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   329: pop            
        //   330: goto            334
        //   333: pop            
        //   334: nop            
        //   335: goto            208
        //   338: nop            
        //   339: aload           destination$iv$iv
        //   341: checkcast       Ljava/util/List;
        //   344: nop            
        //   345: nop            
        //   346: astore          8
        //   348: iconst_1       
        //   349: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   352: iconst_0       
        //   353: istore          9
        //   355: iconst_0       
        //   356: istore          10
        //   358: iconst_0       
        //   359: istore          10
        //   361: iload           6
        //   363: istore          11
        //   365: iload           10
        //   367: iload           11
        //   369: if_icmpge       390
        //   372: iload           10
        //   374: istore          12
        //   376: iconst_0       
        //   377: istore          13
        //   379: aload           5
        //   381: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   384: iinc            10, 1
        //   387: goto            365
        //   390: aload           7
        //   392: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   395: iconst_1       
        //   396: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   399: aload           8
        //   401: goto            460
        //   404: astore          8
        //   406: iconst_1       
        //   407: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   410: iconst_0       
        //   411: istore          9
        //   413: iconst_0       
        //   414: istore          10
        //   416: iconst_0       
        //   417: istore          10
        //   419: iload           6
        //   421: istore          11
        //   423: iload           10
        //   425: iload           11
        //   427: if_icmpge       448
        //   430: iload           10
        //   432: istore          12
        //   434: iconst_0       
        //   435: istore          13
        //   437: aload           5
        //   439: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   442: iinc            10, 1
        //   445: goto            423
        //   448: aload           7
        //   450: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   453: iconst_1       
        //   454: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   457: aload           8
        //   459: athrow         
        //   460: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner<*>;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;+TR;>;)Ljava/util/List<TR;>;
        //    StackMapTable: 00 12 FF 00 22 00 06 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 00 00 40 01 FF 00 0E 00 0A 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 01 01 01 00 00 18 FF 00 39 00 10 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 01 01 00 00 FF 00 4A 00 15 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 32 00 1A 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 07 00 04 07 00 04 01 07 00 96 01 00 00 67 07 01 85 41 07 00 04 5F 07 00 04 00 FF 00 03 00 15 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 1A 00 15 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 18 FF 00 0D 00 0A 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 00 01 00 01 07 00 B6 FF 00 12 00 0C 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 07 00 B6 01 01 01 00 00 18 FF 00 0B 00 15 07 00 02 07 02 1C 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 01 07 01 8E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  86     348    404    460    Any
        //  404    406    404    460    Any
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
    
    @NotNull
    public final List<DebugCoroutineInfo> dumpCoroutinesInfo() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$dumpCoroutinesInfoImpl */
        //     4: aload_1         /* this_$iv */
        //     5: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCoroutineStateLock$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     8: astore_3       
        //     9: iconst_0       
        //    10: istore          4
        //    12: iconst_0       
        //    13: istore          5
        //    15: aload_3        
        //    16: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    19: astore          5
        //    21: aload_3        
        //    22: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //    25: ifne            35
        //    28: aload_3        
        //    29: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //    32: goto            36
        //    35: iconst_0       
        //    36: istore          6
        //    38: iconst_0       
        //    39: istore          7
        //    41: iconst_0       
        //    42: istore          8
        //    44: iconst_0       
        //    45: istore          8
        //    47: iload           6
        //    49: istore          9
        //    51: iload           8
        //    53: iload           9
        //    55: if_icmpge       76
        //    58: iload           8
        //    60: istore          10
        //    62: iconst_0       
        //    63: istore          11
        //    65: aload           5
        //    67: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //    70: iinc            8, 1
        //    73: goto            51
        //    76: aload_3        
        //    77: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //    80: astore          7
        //    82: aload           7
        //    84: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //    87: nop            
        //    88: iconst_0       
        //    89: istore          $i$a$-write-DebugProbesImpl$dumpCoroutinesInfoImpl$1$iv
        //    91: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //    94: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInstalled$kotlinx_coroutines_core:()Z
        //    97: istore          13
        //    99: iconst_0       
        //   100: istore          14
        //   102: iconst_0       
        //   103: istore          15
        //   105: iload           13
        //   107: ifne            134
        //   110: iconst_0       
        //   111: istore          $i$a$-check-DebugProbesImpl$dumpCoroutinesInfoImpl$1$1$iv
        //   113: ldc_w           "Debug probes are not installed"
        //   116: astore          15
        //   118: new             Ljava/lang/IllegalStateException;
        //   121: dup            
        //   122: aload           15
        //   124: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   127: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   130: checkcast       Ljava/lang/Throwable;
        //   133: athrow         
        //   134: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCapturedCoroutines$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/Set;
        //   140: checkcast       Ljava/lang/Iterable;
        //   143: astore          $this$sortedBy$iv$iv
        //   145: iconst_0       
        //   146: istore          $i$f$sortedBy
        //   148: aload           $this$sortedBy$iv$iv
        //   150: iconst_0       
        //   151: istore          15
        //   153: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$2;
        //   156: dup            
        //   157: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$2.<init>:()V
        //   160: checkcast       Ljava/util/Comparator;
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   166: checkcast       Ljava/lang/Iterable;
        //   169: astore          $this$mapNotNull$iv$iv
        //   171: iconst_0       
        //   172: istore          $i$f$mapNotNull
        //   174: aload           $this$mapNotNull$iv$iv
        //   176: astore          15
        //   178: new             Ljava/util/ArrayList;
        //   181: dup            
        //   182: invokespecial   java/util/ArrayList.<init>:()V
        //   185: checkcast       Ljava/util/Collection;
        //   188: astore          destination$iv$iv$iv
        //   190: iconst_0       
        //   191: istore          $i$f$mapNotNullTo
        //   193: aload           $this$mapNotNullTo$iv$iv$iv
        //   195: astore          $this$forEach$iv$iv$iv$iv
        //   197: iconst_0       
        //   198: istore          $i$f$forEach
        //   200: aload           $this$forEach$iv$iv$iv$iv
        //   202: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   207: astore          20
        //   209: aload           20
        //   211: invokeinterface java/util/Iterator.hasNext:()Z
        //   216: ifeq            355
        //   219: aload           20
        //   221: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   226: astore          element$iv$iv$iv$iv
        //   228: aload           element$iv$iv$iv$iv
        //   230: astore          element$iv$iv$iv
        //   232: iconst_0       
        //   233: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
        //   235: aload           element$iv$iv$iv
        //   237: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   240: astore          owner$iv
        //   242: iconst_0       
        //   243: istore          $i$a$-mapNotNull-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3$iv
        //   245: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   248: aload           owner$iv
        //   250: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$isFinished:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z
        //   253: ifeq            260
        //   256: aconst_null    
        //   257: goto            318
        //   260: aload           owner$iv
        //   262: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   265: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   268: dup            
        //   269: ifnull          316
        //   272: astore          26
        //   274: iconst_0       
        //   275: istore          27
        //   277: iconst_0       
        //   278: istore          28
        //   280: aload           26
        //   282: astore          context$iv
        //   284: iconst_0       
        //   285: istore          $i$a$-let-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3$1$iv
        //   287: aload           owner$iv
        //   289: aload           context$iv
        //   291: astore          31
        //   293: astore          owner
        //   295: iconst_0       
        //   296: istore          $i$a$-dumpCoroutinesInfoImpl-DebugProbesImpl$dumpCoroutinesInfo$1
        //   298: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfo;
        //   301: dup            
        //   302: aload           owner
        //   304: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   307: aload           context
        //   309: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfo.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)V
        //   312: nop            
        //   313: goto            318
        //   316: pop            
        //   317: aconst_null    
        //   318: dup            
        //   319: ifnull          350
        //   322: astore          34
        //   324: iconst_0       
        //   325: istore          35
        //   327: iconst_0       
        //   328: istore          36
        //   330: aload           34
        //   332: astore          it$iv$iv$iv
        //   334: iconst_0       
        //   335: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
        //   337: aload           destination$iv$iv$iv
        //   339: aload           it$iv$iv$iv
        //   341: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   346: pop            
        //   347: goto            351
        //   350: pop            
        //   351: nop            
        //   352: goto            209
        //   355: nop            
        //   356: aload           destination$iv$iv$iv
        //   358: checkcast       Ljava/util/List;
        //   361: nop            
        //   362: nop            
        //   363: astore          8
        //   365: iconst_0       
        //   366: istore          9
        //   368: iconst_0       
        //   369: istore          10
        //   371: iconst_0       
        //   372: istore          10
        //   374: iload           6
        //   376: istore          11
        //   378: iload           10
        //   380: iload           11
        //   382: if_icmpge       403
        //   385: iload           10
        //   387: istore          12
        //   389: iconst_0       
        //   390: istore          13
        //   392: aload           5
        //   394: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   397: iinc            10, 1
        //   400: goto            378
        //   403: aload           7
        //   405: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   408: aload           8
        //   410: goto            461
        //   413: astore          8
        //   415: iconst_0       
        //   416: istore          9
        //   418: iconst_0       
        //   419: istore          10
        //   421: iconst_0       
        //   422: istore          10
        //   424: iload           6
        //   426: istore          11
        //   428: iload           10
        //   430: iload           11
        //   432: if_icmpge       453
        //   435: iload           10
        //   437: istore          12
        //   439: iconst_0       
        //   440: istore          13
        //   442: aload           5
        //   444: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   447: iinc            10, 1
        //   450: goto            428
        //   453: aload           7
        //   455: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   458: aload           8
        //   460: athrow         
        //   461: nop            
        //   462: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfo;>;
        //    StackMapTable: 00 12 FF 00 23 00 06 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 00 00 40 01 FF 00 0E 00 0A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 01 01 01 00 00 18 FF 00 39 00 10 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 01 01 00 00 FF 00 4A 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 32 00 1A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 07 00 04 07 00 04 01 07 00 96 01 00 00 77 07 01 85 41 07 02 51 5F 07 02 51 00 FF 00 03 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 16 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 18 FF 00 09 00 0A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 00 01 00 01 07 00 B6 FF 00 0E 00 0C 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 00 B6 01 01 01 00 00 18 FF 00 07 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 01 07 01 8E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  87     365    413    461    Any
        //  413    415    413    461    Any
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
    
    @NotNull
    public final List<DebuggerInfo> dumpDebuggerInfo() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$dumpCoroutinesInfoImpl */
        //     4: aload_1         /* this_$iv */
        //     5: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCoroutineStateLock$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/concurrent/locks/ReentrantReadWriteLock;
        //     8: astore_3       
        //     9: iconst_0       
        //    10: istore          4
        //    12: iconst_0       
        //    13: istore          5
        //    15: aload_3        
        //    16: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.readLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;
        //    19: astore          5
        //    21: aload_3        
        //    22: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getWriteHoldCount:()I
        //    25: ifne            35
        //    28: aload_3        
        //    29: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.getReadHoldCount:()I
        //    32: goto            36
        //    35: iconst_0       
        //    36: istore          6
        //    38: iconst_0       
        //    39: istore          7
        //    41: iconst_0       
        //    42: istore          8
        //    44: iconst_0       
        //    45: istore          8
        //    47: iload           6
        //    49: istore          9
        //    51: iload           8
        //    53: iload           9
        //    55: if_icmpge       76
        //    58: iload           8
        //    60: istore          10
        //    62: iconst_0       
        //    63: istore          11
        //    65: aload           5
        //    67: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.unlock:()V
        //    70: iinc            8, 1
        //    73: goto            51
        //    76: aload_3        
        //    77: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock.writeLock:()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;
        //    80: astore          7
        //    82: aload           7
        //    84: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.lock:()V
        //    87: nop            
        //    88: iconst_0       
        //    89: istore          $i$a$-write-DebugProbesImpl$dumpCoroutinesInfoImpl$1$iv
        //    91: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //    94: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInstalled$kotlinx_coroutines_core:()Z
        //    97: istore          13
        //    99: iconst_0       
        //   100: istore          14
        //   102: iconst_0       
        //   103: istore          15
        //   105: iload           13
        //   107: ifne            134
        //   110: iconst_0       
        //   111: istore          $i$a$-check-DebugProbesImpl$dumpCoroutinesInfoImpl$1$1$iv
        //   113: ldc_w           "Debug probes are not installed"
        //   116: astore          15
        //   118: new             Ljava/lang/IllegalStateException;
        //   121: dup            
        //   122: aload           15
        //   124: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   127: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   130: checkcast       Ljava/lang/Throwable;
        //   133: athrow         
        //   134: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$getCapturedCoroutines$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;)Ljava/util/Set;
        //   140: checkcast       Ljava/lang/Iterable;
        //   143: astore          $this$sortedBy$iv$iv
        //   145: iconst_0       
        //   146: istore          $i$f$sortedBy
        //   148: aload           $this$sortedBy$iv$iv
        //   150: iconst_0       
        //   151: istore          15
        //   153: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$3;
        //   156: dup            
        //   157: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$$special$$inlined$sortedBy$3.<init>:()V
        //   160: checkcast       Ljava/util/Comparator;
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   166: checkcast       Ljava/lang/Iterable;
        //   169: astore          $this$mapNotNull$iv$iv
        //   171: iconst_0       
        //   172: istore          $i$f$mapNotNull
        //   174: aload           $this$mapNotNull$iv$iv
        //   176: astore          15
        //   178: new             Ljava/util/ArrayList;
        //   181: dup            
        //   182: invokespecial   java/util/ArrayList.<init>:()V
        //   185: checkcast       Ljava/util/Collection;
        //   188: astore          destination$iv$iv$iv
        //   190: iconst_0       
        //   191: istore          $i$f$mapNotNullTo
        //   193: aload           $this$mapNotNullTo$iv$iv$iv
        //   195: astore          $this$forEach$iv$iv$iv$iv
        //   197: iconst_0       
        //   198: istore          $i$f$forEach
        //   200: aload           $this$forEach$iv$iv$iv$iv
        //   202: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   207: astore          20
        //   209: aload           20
        //   211: invokeinterface java/util/Iterator.hasNext:()Z
        //   216: ifeq            355
        //   219: aload           20
        //   221: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   226: astore          element$iv$iv$iv$iv
        //   228: aload           element$iv$iv$iv$iv
        //   230: astore          element$iv$iv$iv
        //   232: iconst_0       
        //   233: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv$iv
        //   235: aload           element$iv$iv$iv
        //   237: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
        //   240: astore          owner$iv
        //   242: iconst_0       
        //   243: istore          $i$a$-mapNotNull-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3$iv
        //   245: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //   248: aload           owner$iv
        //   250: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.access$isFinished:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Z
        //   253: ifeq            260
        //   256: aconst_null    
        //   257: goto            318
        //   260: aload           owner$iv
        //   262: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   265: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   268: dup            
        //   269: ifnull          316
        //   272: astore          26
        //   274: iconst_0       
        //   275: istore          27
        //   277: iconst_0       
        //   278: istore          28
        //   280: aload           26
        //   282: astore          context$iv
        //   284: iconst_0       
        //   285: istore          $i$a$-let-DebugProbesImpl$dumpCoroutinesInfoImpl$1$3$1$iv
        //   287: aload           owner$iv
        //   289: aload           context$iv
        //   291: astore          31
        //   293: astore          owner
        //   295: iconst_0       
        //   296: istore          $i$a$-dumpCoroutinesInfoImpl-DebugProbesImpl$dumpDebuggerInfo$1
        //   298: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebuggerInfo;
        //   301: dup            
        //   302: aload           owner
        //   304: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
        //   307: aload           context
        //   309: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebuggerInfo.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)V
        //   312: nop            
        //   313: goto            318
        //   316: pop            
        //   317: aconst_null    
        //   318: dup            
        //   319: ifnull          350
        //   322: astore          34
        //   324: iconst_0       
        //   325: istore          35
        //   327: iconst_0       
        //   328: istore          36
        //   330: aload           34
        //   332: astore          it$iv$iv$iv
        //   334: iconst_0       
        //   335: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv$iv
        //   337: aload           destination$iv$iv$iv
        //   339: aload           it$iv$iv$iv
        //   341: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   346: pop            
        //   347: goto            351
        //   350: pop            
        //   351: nop            
        //   352: goto            209
        //   355: nop            
        //   356: aload           destination$iv$iv$iv
        //   358: checkcast       Ljava/util/List;
        //   361: nop            
        //   362: nop            
        //   363: astore          8
        //   365: iconst_0       
        //   366: istore          9
        //   368: iconst_0       
        //   369: istore          10
        //   371: iconst_0       
        //   372: istore          10
        //   374: iload           6
        //   376: istore          11
        //   378: iload           10
        //   380: iload           11
        //   382: if_icmpge       403
        //   385: iload           10
        //   387: istore          12
        //   389: iconst_0       
        //   390: istore          13
        //   392: aload           5
        //   394: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   397: iinc            10, 1
        //   400: goto            378
        //   403: aload           7
        //   405: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   408: aload           8
        //   410: goto            461
        //   413: astore          8
        //   415: iconst_0       
        //   416: istore          9
        //   418: iconst_0       
        //   419: istore          10
        //   421: iconst_0       
        //   422: istore          10
        //   424: iload           6
        //   426: istore          11
        //   428: iload           10
        //   430: iload           11
        //   432: if_icmpge       453
        //   435: iload           10
        //   437: istore          12
        //   439: iconst_0       
        //   440: istore          13
        //   442: aload           5
        //   444: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$ReadLock.lock:()V
        //   447: iinc            10, 1
        //   450: goto            428
        //   453: aload           7
        //   455: invokevirtual   java/util/concurrent/locks/ReentrantReadWriteLock$WriteLock.unlock:()V
        //   458: aload           8
        //   460: athrow         
        //   461: nop            
        //   462: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebuggerInfo;>;
        //    StackMapTable: 00 12 FF 00 23 00 06 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 00 00 40 01 FF 00 0E 00 0A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 01 01 01 00 00 18 FF 00 39 00 10 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 01 01 01 00 00 FF 00 4A 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 32 00 1A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 07 00 04 07 00 04 01 07 00 96 01 00 00 77 07 01 85 41 07 02 6B 5F 07 02 6B 00 FF 00 03 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 01 01 00 00 01 07 01 61 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 FF 00 16 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 00 18 FF 00 09 00 0A 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 00 01 00 01 07 00 B6 FF 00 0E 00 0C 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 00 B6 01 01 01 00 00 18 FF 00 07 00 15 07 00 02 07 00 02 01 07 00 F7 01 07 01 04 01 07 01 0D 07 01 8E 01 01 01 01 00 01 07 01 61 07 01 67 01 07 01 61 01 07 01 6D 00 01 07 01 8E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  87     365    413    461    Any
        //  413    415    413    461    Any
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
    
    public final void dumpCoroutines(@NotNull final PrintStream out) {
        synchronized (out) {
            final int n = 0;
            DebugProbesImpl.INSTANCE.dumpCoroutinesSynchronized(out);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    private final boolean isFinished(final CoroutineOwner<?> $this$isFinished) {
        final CoroutineContext context = $this$isFinished.info.getContext();
        if (context != null) {
            final Job job2 = (Job)context.get((CoroutineContext.Key<CoroutineContext.Element>)Job.Key);
            if (job2 != null) {
                final Job job = job2;
                if (!job.isCompleted()) {
                    return false;
                }
                DebugProbesImpl.capturedCoroutinesMap.remove($this$isFinished);
                return true;
            }
        }
        return false;
    }
    
    private final void dumpCoroutinesSynchronized(final PrintStream out) {
        final ReentrantReadWriteLock coroutineStateLock = DebugProbesImpl.coroutineStateLock;
        final ReentrantReadWriteLock.ReadLock lock = coroutineStateLock.readLock();
        final int n = (coroutineStateLock.getWriteHoldCount() == 0) ? coroutineStateLock.getReadHoldCount() : 0;
        for (int i = 0; i < n; ++i) {
            lock.unlock();
        }
        final ReentrantReadWriteLock.WriteLock writeLock = coroutineStateLock.writeLock();
        writeLock.lock();
        try {
            final int n2 = 0;
            if (!DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_core()) {
                final int n3 = 0;
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            out.print("Coroutines dump " + DebugProbesImpl.dateFormat.format(System.currentTimeMillis()));
            final Sequence $this$sortedBy$iv = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)DebugProbesImpl.INSTANCE.getCapturedCoroutines()), (Function1<? super Object, Boolean>)DebugProbesImpl$dumpCoroutinesSynchronized$1.DebugProbesImpl$dumpCoroutinesSynchronized$1$2.INSTANCE);
            final int $i$f$sortedBy = 0;
            final Sequence $this$forEach$iv = SequencesKt___SequencesKt.sortedWith((Sequence<?>)$this$sortedBy$iv, (Comparator<? super Object>)new Comparator<Object>() {
                @Override
                public final int compare(final T a, final T b) {
                    // 
                    // This method could not be decompiled.
                    // 
                    // Original Bytecode:
                    // 
                    //     1: istore_3       
                    //     2: aload_1         /* a */
                    //     3: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
                    //     6: astore          it
                    //     8: iconst_0       
                    //     9: istore          $i$a$-sortedBy-DebugProbesImpl$dumpCoroutinesSynchronized$1$3
                    //    11: aload           it
                    //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
                    //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl.sequenceNumber:J
                    //    19: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
                    //    22: checkcast       Ljava/lang/Comparable;
                    //    25: aload_2         /* b */
                    //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;
                    //    29: astore          4
                    //    31: astore          6
                    //    33: iconst_0       
                    //    34: istore          $i$a$-sortedBy-DebugProbesImpl$dumpCoroutinesSynchronized$1$3
                    //    36: aload           it
                    //    38: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner.info:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;
                    //    41: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl.sequenceNumber:J
                    //    44: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
                    //    47: astore          7
                    //    49: aload           6
                    //    51: aload           7
                    //    53: checkcast       Ljava/lang/Comparable;
                    //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                    //    59: ireturn        
                    //    Signature:
                    //  (TT;TT;)I
                    // 
                    // The error that occurred was:
                    // 
                    // java.lang.NullPointerException
                    // 
                    throw new IllegalStateException("An error occurred while decompiling this method.");
                }
            });
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final CoroutineOwner owner = (CoroutineOwner)element$iv;
                final int n4 = 0;
                final DebugCoroutineInfoImpl info = owner.info;
                final List observedStackTrace = info.lastObservedStackTrace();
                final List enhancedStackTrace = DebugProbesImpl.INSTANCE.enhanceStackTraceWithThreadDumpImpl(info.getState(), info.lastObservedThread, observedStackTrace);
                final String state = (Intrinsics.areEqual(info.getState(), "RUNNING") && enhancedStackTrace == observedStackTrace) ? (info.getState() + " (Last suspension stacktrace, not an actual stacktrace)") : info.getState();
                out.print("\n\nCoroutine " + owner.delegate + ", state: " + state);
                if (observedStackTrace.isEmpty()) {
                    out.print("\n\tat " + StackTraceRecoveryKt.artificialFrame("Coroutine creation stacktrace"));
                    DebugProbesImpl.INSTANCE.printStackTrace(out, info.getCreationStackTrace());
                }
                else {
                    DebugProbesImpl.INSTANCE.printStackTrace(out, enhancedStackTrace);
                }
            }
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            for (int j = 0; j < n; ++j) {
                lock.lock();
            }
            writeLock.unlock();
        }
    }
    
    private final void printStackTrace(final PrintStream out, final List<StackTraceElement> frames) {
        final Iterable $this$forEach$iv = frames;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final StackTraceElement frame = (StackTraceElement)element$iv;
            final int n = 0;
            out.print("\n\tat " + frame);
        }
    }
    
    @NotNull
    public final List<StackTraceElement> enhanceStackTraceWithThreadDump(@NotNull final DebugCoroutineInfo info, @NotNull final List<StackTraceElement> coroutineTrace) {
        return this.enhanceStackTraceWithThreadDumpImpl(info.getState(), info.getLastObservedThread(), coroutineTrace);
    }
    
    private final List<StackTraceElement> enhanceStackTraceWithThreadDumpImpl(final String state, final Thread thread, final List<StackTraceElement> coroutineTrace) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "RUNNING"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //     7: iconst_1       
        //     8: ixor           
        //     9: ifne            16
        //    12: aload_2         /* thread */
        //    13: ifnonnull       18
        //    16: aload_3         /* coroutineTrace */
        //    17: areturn        
        //    18: aload_0         /* this */
        //    19: astore          5
        //    21: iconst_0       
        //    22: istore          6
        //    24: nop            
        //    25: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    28: astore          7
        //    30: aload           5
        //    32: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl;
        //    35: astore          $this$runCatching
        //    37: iconst_0       
        //    38: istore          $i$a$-runCatching-DebugProbesImpl$enhanceStackTraceWithThreadDumpImpl$actualTrace$1
        //    40: aload_2         /* thread */
        //    41: invokevirtual   java/lang/Thread.getStackTrace:()[Ljava/lang/StackTraceElement;
        //    44: astore          null
        //    46: iconst_0       
        //    47: istore          9
        //    49: aload           8
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    54: astore          7
        //    56: goto            79
        //    59: astore          8
        //    61: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    64: astore          9
        //    66: iconst_0       
        //    67: istore          10
        //    69: aload           8
        //    71: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    74: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    77: astore          7
        //    79: aload           7
        //    81: astore          5
        //    83: iconst_0       
        //    84: istore          6
        //    86: aload           5
        //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.isFailure-impl:(Ljava/lang/Object;)Z
        //    91: ifeq            98
        //    94: aconst_null    
        //    95: goto            100
        //    98: aload           5
        //   100: checkcast       [Ljava/lang/StackTraceElement;
        //   103: dup            
        //   104: ifnull          110
        //   107: goto            113
        //   110: pop            
        //   111: aload_3         /* coroutineTrace */
        //   112: areturn        
        //   113: astore          actualTrace
        //   115: aload           actualTrace
        //   117: astore          $this$indexOfFirst$iv
        //   119: iconst_0       
        //   120: istore          $i$f$indexOfFirst
        //   122: iconst_0       
        //   123: istore          8
        //   125: aload           $this$indexOfFirst$iv
        //   127: arraylength    
        //   128: istore          9
        //   130: iload           8
        //   132: iload           9
        //   134: if_icmpge       208
        //   137: aload           $this$indexOfFirst$iv
        //   139: iload           index$iv
        //   141: aaload         
        //   142: astore          it
        //   144: iconst_0       
        //   145: istore          $i$a$-indexOfFirst-DebugProbesImpl$enhanceStackTraceWithThreadDumpImpl$indexOfResumeWith$1
        //   147: aload           it
        //   149: invokevirtual   java/lang/StackTraceElement.getClassName:()Ljava/lang/String;
        //   152: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.BaseContinuationImpl"
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   158: ifeq            193
        //   161: aload           it
        //   163: invokevirtual   java/lang/StackTraceElement.getMethodName:()Ljava/lang/String;
        //   166: ldc_w           "resumeWith"
        //   169: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   172: ifeq            193
        //   175: aload           it
        //   177: invokevirtual   java/lang/StackTraceElement.getFileName:()Ljava/lang/String;
        //   180: ldc_w           "ContinuationImpl.kt"
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   186: ifeq            193
        //   189: iconst_1       
        //   190: goto            194
        //   193: iconst_0       
        //   194: ifeq            202
        //   197: iload           index$iv
        //   199: goto            209
        //   202: iinc            index$iv, 1
        //   205: goto            130
        //   208: iconst_m1      
        //   209: istore          indexOfResumeWith
        //   211: aload_0         /* this */
        //   212: iload           indexOfResumeWith
        //   214: aload           actualTrace
        //   216: aload_3         /* coroutineTrace */
        //   217: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.findContinuationStartIndex:(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   220: astore          8
        //   222: aload           8
        //   224: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   227: checkcast       Ljava/lang/Number;
        //   230: invokevirtual   java/lang/Number.intValue:()I
        //   233: istore          6
        //   235: aload           8
        //   237: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   240: checkcast       Ljava/lang/Boolean;
        //   243: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   246: istore          frameSkipped
        //   248: iload           continuationStartFrame
        //   250: iconst_m1      
        //   251: if_icmpne       256
        //   254: aload_3         /* coroutineTrace */
        //   255: areturn        
        //   256: iload           frameSkipped
        //   258: ifeq            265
        //   261: iconst_1       
        //   262: goto            266
        //   265: iconst_0       
        //   266: istore          delta
        //   268: iload           indexOfResumeWith
        //   270: aload_3         /* coroutineTrace */
        //   271: invokeinterface java/util/List.size:()I
        //   276: iadd           
        //   277: iload           continuationStartFrame
        //   279: isub           
        //   280: iconst_1       
        //   281: isub           
        //   282: iload           delta
        //   284: isub           
        //   285: istore          expectedSize
        //   287: new             Ljava/util/ArrayList;
        //   290: dup            
        //   291: iload           expectedSize
        //   293: invokespecial   java/util/ArrayList.<init>:(I)V
        //   296: astore          result
        //   298: iconst_0       
        //   299: istore          11
        //   301: iload           indexOfResumeWith
        //   303: iload           delta
        //   305: isub           
        //   306: istore          12
        //   308: iload           11
        //   310: iload           12
        //   312: if_icmpge       348
        //   315: aload           result
        //   317: checkcast       Ljava/util/Collection;
        //   320: astore          13
        //   322: aload           actualTrace
        //   324: iload           index
        //   326: aaload         
        //   327: astore          14
        //   329: iconst_0       
        //   330: istore          15
        //   332: aload           13
        //   334: aload           14
        //   336: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   341: pop            
        //   342: iinc            index, 1
        //   345: goto            308
        //   348: iload           continuationStartFrame
        //   350: iconst_1       
        //   351: iadd           
        //   352: istore          11
        //   354: aload_3         /* coroutineTrace */
        //   355: invokeinterface java/util/List.size:()I
        //   360: istore          12
        //   362: iload           11
        //   364: iload           12
        //   366: if_icmpge       405
        //   369: aload           result
        //   371: checkcast       Ljava/util/Collection;
        //   374: astore          13
        //   376: aload_3         /* coroutineTrace */
        //   377: iload           index
        //   379: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   384: astore          14
        //   386: iconst_0       
        //   387: istore          15
        //   389: aload           13
        //   391: aload           14
        //   393: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   398: pop            
        //   399: iinc            index, 1
        //   402: goto            362
        //   405: aload           result
        //   407: checkcast       Ljava/util/List;
        //   410: areturn        
        //    Signature:
        //  (Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List<Ljava/lang/StackTraceElement;>;)Ljava/util/List<Ljava/lang/StackTraceElement;>;
        //    StackMapTable: 00 15 10 01 FF 00 28 00 07 07 00 02 07 01 C5 07 01 54 07 01 8E 00 07 00 02 01 00 01 07 00 B6 FD 00 13 07 00 04 07 00 04 FF 00 12 00 09 07 00 02 07 01 C5 07 01 54 07 01 8E 00 07 00 04 01 07 00 04 07 00 04 00 00 41 07 00 04 49 07 02 E2 42 07 02 E2 FF 00 10 00 0A 07 00 02 07 01 C5 07 01 54 07 01 8E 07 02 E2 07 00 04 07 02 E2 01 01 01 00 00 FD 00 3E 07 01 F8 01 40 01 07 F9 00 05 40 01 FF 00 2E 00 0A 07 00 02 07 01 C5 07 01 54 07 01 8E 07 02 E2 01 01 01 07 02 F6 01 00 00 08 40 01 FF 00 29 00 0D 07 00 02 07 01 C5 07 01 54 07 01 8E 07 02 E2 01 01 01 01 01 07 01 63 01 01 00 00 27 0D 2A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  24     56     59     79     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Pair<Integer, Boolean> findContinuationStartIndex(final int indexOfResumeWith, final StackTraceElement[] actualTrace, final List<StackTraceElement> coroutineTrace) {
        final int result = this.findIndexOfFrame(indexOfResumeWith - 1, actualTrace, coroutineTrace);
        if (result == -1) {
            return TuplesKt.to(this.findIndexOfFrame(indexOfResumeWith - 2, actualTrace, coroutineTrace), true);
        }
        return TuplesKt.to(result, false);
    }
    
    private final int findIndexOfFrame(final int frameIndex, final StackTraceElement[] actualTrace, final List<StackTraceElement> coroutineTrace) {
        final StackTraceElement stackTraceElement = ArraysKt___ArraysKt.getOrNull(actualTrace, frameIndex);
        if (stackTraceElement != null) {
            final StackTraceElement continuationFrame = stackTraceElement;
            final List $this$indexOfFirst$iv = coroutineTrace;
            final int $i$f$indexOfFirst = 0;
            int index$iv = 0;
            for (final Object item$iv : $this$indexOfFirst$iv) {
                final StackTraceElement it = (StackTraceElement)item$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.getFileName(), continuationFrame.getFileName()) && Intrinsics.areEqual(it.getClassName(), continuationFrame.getClassName()) && Intrinsics.areEqual(it.getMethodName(), continuationFrame.getMethodName())) {
                    return index$iv;
                }
                ++index$iv;
            }
            return -1;
        }
        return -1;
    }
    
    public final void probeCoroutineResumed$kotlinx_coroutines_core(@NotNull final Continuation<?> frame) {
        this.updateState(frame, "RUNNING");
    }
    
    public final void probeCoroutineSuspended$kotlinx_coroutines_core(@NotNull final Continuation<?> frame) {
        this.updateState(frame, "SUSPENDED");
    }
    
    private final void updateState(final Continuation<?> frame, final String state) {
        if (!this.isInstalled$kotlinx_coroutines_core()) {
            return;
        }
        if (Intrinsics.areEqual(state, "RUNNING") && KotlinVersion.CURRENT.isAtLeast(1, 3, 30)) {
            CoroutineStackFrame coroutineStackFrame = (CoroutineStackFrame)frame;
            if (!(frame instanceof CoroutineStackFrame)) {
                coroutineStackFrame = null;
            }
            final CoroutineStackFrame coroutineStackFrame2 = coroutineStackFrame;
            if (coroutineStackFrame2 != null) {
                final CoroutineStackFrame stackFrame = coroutineStackFrame2;
                this.updateRunningState(stackFrame, state);
            }
        }
        else {
            final CoroutineOwner<?> owner2 = this.owner(frame);
            if (owner2 != null) {
                final CoroutineOwner owner = owner2;
                this.updateState(owner, frame, state);
            }
        }
    }
    
    private final void updateRunningState(final CoroutineStackFrame frame, final String state) {
        final ReentrantReadWriteLock.ReadLock lock = DebugProbesImpl.coroutineStateLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            if (!DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_core()) {
                return;
            }
            DebugCoroutineInfoImpl info = null;
            final DebugCoroutineInfoImpl cached = DebugProbesImpl.callerInfoCache.remove(frame);
            Label_0134: {
                if (cached == null) {
                    final CoroutineOwner<?> owner = DebugProbesImpl.INSTANCE.owner(frame);
                    if (owner != null) {
                        final DebugCoroutineInfoImpl info2 = owner.info;
                        if (info2 != null) {
                            info = info2;
                            final CoroutineStackFrame lastObservedFrame$kotlinx_coroutines_core = info.getLastObservedFrame$kotlinx_coroutines_core();
                            final CoroutineStackFrame realCaller = (lastObservedFrame$kotlinx_coroutines_core != null) ? DebugProbesImpl.INSTANCE.realCaller(lastObservedFrame$kotlinx_coroutines_core) : null;
                            if (realCaller != null) {
                                DebugProbesImpl.callerInfoCache.remove(realCaller);
                            }
                            break Label_0134;
                        }
                    }
                    return;
                }
                info = cached;
            }
            final DebugCoroutineInfoImpl debugCoroutineInfoImpl = info;
            if (frame == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            }
            debugCoroutineInfoImpl.updateState$kotlinx_coroutines_core(state, (Continuation<?>)frame);
            final CoroutineStackFrame realCaller2 = DebugProbesImpl.INSTANCE.realCaller(frame);
            if (realCaller2 == null) {
                return;
            }
            final CoroutineStackFrame caller = realCaller2;
            DebugProbesImpl.callerInfoCache.put(caller, info);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    private final CoroutineStackFrame realCaller(CoroutineStackFrame $this$realCaller) {
        while (true) {
            final CoroutineStackFrame callerFrame = $this$realCaller.getCallerFrame();
            if (callerFrame == null) {
                return null;
            }
            final CoroutineStackFrame caller = callerFrame;
            if (caller.getStackTraceElement() != null) {
                return caller;
            }
            $this$realCaller = caller;
        }
    }
    
    private final void updateState(final CoroutineOwner<?> owner, final Continuation<?> frame, final String state) {
        final ReentrantReadWriteLock.ReadLock lock = DebugProbesImpl.coroutineStateLock.readLock();
        lock.lock();
        try {
            final int n = 0;
            if (!DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_core()) {
                return;
            }
            owner.info.updateState$kotlinx_coroutines_core(state, frame);
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    private final CoroutineOwner<?> owner(final Continuation<?> $this$owner) {
        CoroutineStackFrame coroutineStackFrame = (CoroutineStackFrame)$this$owner;
        if (!($this$owner instanceof CoroutineStackFrame)) {
            coroutineStackFrame = null;
        }
        final CoroutineStackFrame $this$owner2 = coroutineStackFrame;
        return ($this$owner2 != null) ? this.owner($this$owner2) : null;
    }
    
    private final CoroutineOwner<?> owner(CoroutineStackFrame $this$owner) {
        while (!($this$owner instanceof CoroutineOwner)) {
            final CoroutineStackFrame callerFrame = $this$owner.getCallerFrame();
            if (callerFrame == null) {
                return null;
            }
            $this$owner = callerFrame;
        }
        return (CoroutineOwner)$this$owner;
    }
    
    @NotNull
    public final <T> Continuation<T> probeCoroutineCreated$kotlinx_coroutines_core(@NotNull final Continuation<? super T> completion) {
        if (!this.isInstalled$kotlinx_coroutines_core()) {
            return (Continuation<T>)completion;
        }
        final CoroutineOwner owner = this.owner(completion);
        if (owner != null) {
            return (Continuation<T>)completion;
        }
        final StackTraceFrame frame = DebugProbesImpl.enableCreationStackTraces ? this.toStackTraceFrame(this.sanitizeStackTrace((Throwable)new Exception())) : null;
        return this.createOwner(completion, frame);
    }
    
    private final StackTraceFrame toStackTraceFrame(final List<StackTraceElement> $this$toStackTraceFrame) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aconst_null    
        //     3: astore_3        /* initial$iv */
        //     4: iconst_0       
        //     5: istore          $i$f$foldRight
        //     7: aload_3         /* initial$iv */
        //     8: astore          accumulator$iv
        //    10: aload_2         /* $this$foldRight$iv */
        //    11: invokeinterface java/util/List.isEmpty:()Z
        //    16: ifne            81
        //    19: aload_2         /* $this$foldRight$iv */
        //    20: aload_2         /* $this$foldRight$iv */
        //    21: invokeinterface java/util/List.size:()I
        //    26: invokeinterface java/util/List.listIterator:(I)Ljava/util/ListIterator;
        //    31: astore          iterator$iv
        //    33: aload           iterator$iv
        //    35: invokeinterface java/util/ListIterator.hasPrevious:()Z
        //    40: ifeq            81
        //    43: aload           iterator$iv
        //    45: invokeinterface java/util/ListIterator.previous:()Ljava/lang/Object;
        //    50: aload           accumulator$iv
        //    52: astore          7
        //    54: checkcast       Ljava/lang/StackTraceElement;
        //    57: astore          frame
        //    59: iconst_0       
        //    60: istore          $i$a$-foldRight-DebugProbesImpl$toStackTraceFrame$1
        //    62: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame;
        //    65: dup            
        //    66: aload           acc
        //    68: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //    71: aload           frame
        //    73: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/StackTraceElement;)V
        //    76: astore          accumulator$iv
        //    78: goto            33
        //    81: aload           accumulator$iv
        //    83: areturn        
        //    Signature:
        //  (Ljava/util/List<Ljava/lang/StackTraceElement;>;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/StackTraceFrame;
        //    StackMapTable: 00 02 FF 00 21 00 07 07 00 02 07 01 8E 07 01 8E 05 01 07 03 7B 07 03 85 00 00 FA 00 2F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <T> Continuation<T> createOwner(final Continuation<? super T> completion, final StackTraceFrame frame) {
        if (!this.isInstalled$kotlinx_coroutines_core()) {
            return (Continuation<T>)completion;
        }
        final DebugCoroutineInfoImpl info = new DebugCoroutineInfoImpl(completion.getContext(), frame, DebugProbesImpl.sequenceNumber$FU.incrementAndGet(DebugProbesImpl.debugProbesImplSequenceNumberRefVolatile));
        final CoroutineOwner owner = new CoroutineOwner((Continuation<? super T>)completion, info, frame);
        DebugProbesImpl.capturedCoroutinesMap.put(owner, true);
        if (!this.isInstalled$kotlinx_coroutines_core()) {
            DebugProbesImpl.capturedCoroutinesMap.clear();
        }
        return owner;
    }
    
    private final void probeCoroutineCompleted(final CoroutineOwner<?> owner) {
        DebugProbesImpl.capturedCoroutinesMap.remove(owner);
        final CoroutineStackFrame lastObservedFrame$kotlinx_coroutines_core = owner.info.getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core != null) {
            final CoroutineStackFrame realCaller = this.realCaller(lastObservedFrame$kotlinx_coroutines_core);
            if (realCaller != null) {
                final CoroutineStackFrame caller = realCaller;
                DebugProbesImpl.callerInfoCache.remove(caller);
            }
        }
    }
    
    private final <T extends Throwable> List<StackTraceElement> sanitizeStackTrace(final T throwable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Throwable.getStackTrace:()[Ljava/lang/StackTraceElement;
        //     4: astore_2        /* stackTrace */
        //     5: aload_2         /* stackTrace */
        //     6: arraylength    
        //     7: istore_3        /* size */
        //     8: aload_2         /* stackTrace */
        //     9: astore          $this$indexOfLast$iv
        //    11: iconst_0       
        //    12: istore          $i$f$indexOfLast
        //    14: aload           $this$indexOfLast$iv
        //    16: arraylength    
        //    17: istore          7
        //    19: iinc            7, -1
        //    22: iconst_0       
        //    23: istore          8
        //    25: iload           7
        //    27: iflt            65
        //    30: aload           $this$indexOfLast$iv
        //    32: iload           index$iv
        //    34: aaload         
        //    35: astore          it
        //    37: iconst_0       
        //    38: istore          $i$a$-indexOfLast-DebugProbesImpl$sanitizeStackTrace$probeIndex$1
        //    40: aload           it
        //    42: invokevirtual   java/lang/StackTraceElement.getClassName:()Ljava/lang/String;
        //    45: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt"
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    51: ifeq            59
        //    54: iload           index$iv
        //    56: goto            66
        //    59: iinc            index$iv, -1
        //    62: goto            25
        //    65: iconst_m1      
        //    66: istore          probeIndex
        //    68: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.sanitizeStackTraces:Z
        //    71: ifne            177
        //    74: iload_3         /* size */
        //    75: iload           probeIndex
        //    77: isub           
        //    78: istore          5
        //    80: iconst_0       
        //    81: istore          6
        //    83: iconst_0       
        //    84: istore          7
        //    86: new             Ljava/util/ArrayList;
        //    89: dup            
        //    90: iload           5
        //    92: invokespecial   java/util/ArrayList.<init>:(I)V
        //    95: astore          8
        //    97: iconst_0       
        //    98: istore          9
        //   100: iconst_0       
        //   101: istore          10
        //   103: iconst_0       
        //   104: istore          10
        //   106: iload           5
        //   108: istore          11
        //   110: iload           10
        //   112: iload           11
        //   114: if_icmpge       171
        //   117: iload           10
        //   119: istore          12
        //   121: iconst_0       
        //   122: istore          13
        //   124: aload           8
        //   126: iload           12
        //   128: istore          14
        //   130: astore          16
        //   132: iconst_0       
        //   133: istore          $i$a$-List-DebugProbesImpl$sanitizeStackTrace$1
        //   135: iload           it
        //   137: ifne            148
        //   140: ldc             "Coroutine creation stacktrace"
        //   142: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //   145: goto            155
        //   148: aload_2         /* stackTrace */
        //   149: iload           it
        //   151: iload           probeIndex
        //   153: iadd           
        //   154: aaload         
        //   155: astore          17
        //   157: aload           16
        //   159: aload           17
        //   161: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   164: pop            
        //   165: iinc            10, 1
        //   168: goto            110
        //   171: aload           8
        //   173: checkcast       Ljava/util/List;
        //   176: areturn        
        //   177: new             Ljava/util/ArrayList;
        //   180: dup            
        //   181: iload_3         /* size */
        //   182: iload           probeIndex
        //   184: isub           
        //   185: iconst_1       
        //   186: iadd           
        //   187: invokespecial   java/util/ArrayList.<init>:(I)V
        //   190: astore          result
        //   192: aload           result
        //   194: checkcast       Ljava/util/Collection;
        //   197: astore          6
        //   199: ldc             "Coroutine creation stacktrace"
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //   204: astore          7
        //   206: iconst_0       
        //   207: istore          8
        //   209: aload           6
        //   211: aload           7
        //   213: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   218: pop            
        //   219: iconst_1       
        //   220: istore          includeInternalFrame
        //   222: iload           probeIndex
        //   224: iconst_1       
        //   225: iadd           
        //   226: istore          7
        //   228: iload_3         /* size */
        //   229: iconst_1       
        //   230: isub           
        //   231: istore          8
        //   233: iload           7
        //   235: iload           8
        //   237: if_icmpge       357
        //   240: aload_2         /* stackTrace */
        //   241: iload           i
        //   243: aaload         
        //   244: astore          element
        //   246: aload_0         /* this */
        //   247: aload           element
        //   249: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInternalMethod:(Ljava/lang/StackTraceElement;)Z
        //   252: ifne            281
        //   255: iconst_1       
        //   256: istore          includeInternalFrame
        //   258: aload           result
        //   260: checkcast       Ljava/util/Collection;
        //   263: astore          10
        //   265: iconst_0       
        //   266: istore          11
        //   268: aload           10
        //   270: aload           element
        //   272: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   277: pop            
        //   278: goto            351
        //   281: iload           includeInternalFrame
        //   283: ifeq            312
        //   286: aload           result
        //   288: checkcast       Ljava/util/Collection;
        //   291: astore          10
        //   293: iconst_0       
        //   294: istore          11
        //   296: aload           10
        //   298: aload           element
        //   300: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   305: pop            
        //   306: iconst_0       
        //   307: istore          includeInternalFrame
        //   309: goto            351
        //   312: aload_0         /* this */
        //   313: aload_2         /* stackTrace */
        //   314: iload           i
        //   316: iconst_1       
        //   317: iadd           
        //   318: aaload         
        //   319: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl.isInternalMethod:(Ljava/lang/StackTraceElement;)Z
        //   322: ifeq            328
        //   325: goto            351
        //   328: aload           result
        //   330: checkcast       Ljava/util/Collection;
        //   333: astore          10
        //   335: iconst_0       
        //   336: istore          11
        //   338: aload           10
        //   340: aload           element
        //   342: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   347: pop            
        //   348: iconst_1       
        //   349: istore          includeInternalFrame
        //   351: iinc            i, 1
        //   354: goto            233
        //   357: aload           result
        //   359: checkcast       Ljava/util/Collection;
        //   362: astore          7
        //   364: aload_2         /* stackTrace */
        //   365: iload_3         /* size */
        //   366: iconst_1       
        //   367: isub           
        //   368: aaload         
        //   369: astore          8
        //   371: iconst_0       
        //   372: istore          9
        //   374: aload           7
        //   376: aload           8
        //   378: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   383: pop            
        //   384: aload           result
        //   386: checkcast       Ljava/util/List;
        //   389: areturn        
        //    Signature:
        //  <T:Ljava/lang/Throwable;>(TT;)Ljava/util/List<Ljava/lang/StackTraceElement;>;
        //    StackMapTable: 00 0F FF 00 19 00 09 07 00 02 07 00 B6 07 02 E2 01 00 07 02 E2 01 01 01 00 00 FD 00 21 07 01 F8 01 F9 00 05 40 01 FF 00 2B 00 0C 07 00 02 07 00 B6 07 02 E2 01 01 01 01 01 07 01 63 01 01 01 00 00 FF 00 25 00 11 07 00 02 07 00 B6 07 02 E2 01 01 01 01 01 07 01 63 01 01 01 01 01 01 01 07 01 63 00 00 46 07 01 F8 FF 00 0F 00 0C 07 00 02 07 00 B6 07 02 E2 01 01 01 01 01 07 01 63 01 01 01 00 00 FF 00 05 00 09 07 00 02 07 00 B6 07 02 E2 01 01 07 02 E2 01 01 01 00 00 FF 00 37 00 09 07 00 02 07 00 B6 07 02 E2 01 01 07 01 63 01 01 01 00 00 FC 00 2F 07 01 F8 1E 0F 16 FA 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isInternalMethod(final StackTraceElement $this$isInternalMethod) {
        return StringsKt__StringsJVMKt.startsWith$default($this$isInternalMethod.getClassName(), "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines", false, 2, null);
    }
    
    private DebugProbesImpl() {
    }
    
    static {
        final DebugProbesImpl debugProbesImpl = INSTANCE = new DebugProbesImpl();
        dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        capturedCoroutinesMap = new ConcurrentWeakMap<CoroutineOwner<?>, Boolean>(false, 1, null);
        debugProbesImplSequenceNumberRefVolatile = new DebugProbesImplSequenceNumberRefVolatile(0L);
        coroutineStateLock = new ReentrantReadWriteLock();
        DebugProbesImpl.sanitizeStackTraces = true;
        DebugProbesImpl.enableCreationStackTraces = true;
        dynamicAttach = debugProbesImpl.getDynamicAttach();
        callerInfoCache = new ConcurrentWeakMap<CoroutineStackFrame, DebugCoroutineInfoImpl>(true);
        sequenceNumber$FU = AtomicLongFieldUpdater.newUpdater(DebugProbesImplSequenceNumberRefVolatile.class, "sequenceNumber");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001e\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "delegate", "info", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "frame", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "resumeWith", "", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "(Ljava/lang/Object;)V", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class CoroutineOwner<T> implements Continuation<T>, CoroutineStackFrame
    {
        @JvmField
        @NotNull
        public final Continuation<T> delegate;
        @JvmField
        @NotNull
        public final DebugCoroutineInfoImpl info;
        private final CoroutineStackFrame frame;
        
        @Nullable
        @Override
        public CoroutineStackFrame getCallerFrame() {
            final CoroutineStackFrame frame = this.frame;
            return (frame != null) ? frame.getCallerFrame() : null;
        }
        
        @Nullable
        @Override
        public StackTraceElement getStackTraceElement() {
            final CoroutineStackFrame frame = this.frame;
            return (frame != null) ? frame.getStackTraceElement() : null;
        }
        
        @Override
        public void resumeWith(@NotNull final Object result) {
            DebugProbesImpl.INSTANCE.probeCoroutineCompleted(this);
            this.delegate.resumeWith(result);
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.delegate.toString();
        }
        
        public CoroutineOwner(@NotNull final Continuation<? super T> delegate, @NotNull final DebugCoroutineInfoImpl info, @Nullable final CoroutineStackFrame frame) {
            this.delegate = (Continuation<T>)delegate;
            this.info = info;
            this.frame = frame;
        }
        
        @NotNull
        @Override
        public CoroutineContext getContext() {
            return this.delegate.getContext();
        }
    }
}

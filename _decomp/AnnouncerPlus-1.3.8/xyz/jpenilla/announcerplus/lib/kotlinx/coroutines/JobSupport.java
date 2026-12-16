// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.SequenceScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OpDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause0;

@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u00e8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020X2\u00020\u00172\u00030\u0081\u00012\u00030\u00c5\u0001:\u0006\u00d4\u0001\u00d5\u0001\u00d6\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0080@\u00f8\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0016¢\u0006\u0004\b!\u0010%J\u0017\u0010&\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\"J\u0019\u0010)\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\"J!\u00105\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b=\u0010>J(\u0010C\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001082\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u00060#j\u0002`$¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\bJ\u0010IJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u0002072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\"J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0010¢\u0006\u0004\bV\u0010+J\u0019\u0010\\\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010XH\u0000¢\u0006\u0004\bZ\u0010[JF\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\u00012\u0006\u0010^\u001a\u00020\u00012'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010fJ6\u0010e\u001a\u00020d2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010gJ\u0013\u0010h\u001a\u00020\u0011H\u0086@\u00f8\u0001\u0000¢\u0006\u0004\bh\u0010\u001dJ\u000f\u0010i\u001a\u00020\u0001H\u0002¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0011H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\bk\u0010\u001dJ&\u0010n\u001a\u00020m2\u0014\u0010l\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110_H\u0082\b¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bp\u0010-J\u0019\u0010r\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bq\u0010(J\u001b\u0010t\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bs\u0010-JD\u0010u\u001a\u0006\u0012\u0002\b\u00030\t2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b2\u0006\u0010]\u001a\u00020\u0001H\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020/H\u0010¢\u0006\u0004\bw\u00101J\u001f\u0010y\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\by\u0010zJ2\u0010|\u001a\u00020\u0011\"\u000e\b\u0000\u0010{\u0018\u0001*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0082\b¢\u0006\u0004\b|\u0010zJ\u0019\u0010]\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b]\u0010+J\u0019\u0010}\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b}\u0010\u0016J\u0010\u0010\u0080\u0001\u001a\u00020\u0011H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0083\u0001\u001a\u00020\u00112\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00112\u0007\u0010\u0014\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\u00112\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JI\u0010\u008e\u0001\u001a\u00020\u0011\"\u0005\b\u0000\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008b\u00012\u001d\u0010l\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050_\u00f8\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001JX\u0010\u0093\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000\u00f8\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00112\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0089\u0001JX\u0010\u0097\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000\u00f8\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0092\u0001J\u000f\u0010\u0098\u0001\u001a\u00020\u0001¢\u0006\u0005\b\u0098\u0001\u0010jJ\u001d\u0010\u009a\u0001\u001a\u00030\u0099\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009c\u0001\u001a\u00020/2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020/H\u0007¢\u0006\u0005\b\u009e\u0001\u00101J\u0011\u0010\u009f\u0001\u001a\u00020/H\u0016¢\u0006\u0005\b\u009f\u0001\u00101J$\u0010 \u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J(\u0010¤\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J&\u0010¦\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002072\u0006\u0010\u0018\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0011*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0005\b\u00ad\u0001\u0010zJ&\u0010®\u0001\u001a\u00060#j\u0002`$*\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/H\u0004¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020X0°\u00018F@\u0006¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010\r8D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010OR\u0018\u0010·\u0001\u001a\u00020\u00018D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010jR\u0018\u0010¹\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010jR\u0018\u0010º\u0001\u001a\u00020\u00018V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010jR\u0015\u0010»\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b»\u0001\u0010jR\u0015\u0010¼\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010jR\u0015\u0010½\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010jR\u0018\u0010¾\u0001\u001a\u00020\u00018T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010jR\u001b\u0010\u00c2\u0001\u001a\u0007\u0012\u0002\b\u00030¿\u00018F@\u0006¢\u0006\b\u001a\u0006\b\u00c0\u0001\u0010\u00c1\u0001R\u0018\u0010\u00c4\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u00c3\u0001\u0010jR\u0017\u0010\u00c8\u0001\u001a\u00030\u00c5\u00018F@\u0006¢\u0006\b\u001a\u0006\b\u00c6\u0001\u0010\u00c7\u0001R.\u0010\u00ce\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u00c9\u0001\u001a\u0004\u0018\u00010\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u00ca\u0001\u0010\u00cb\u0001\"\u0006\b\u00cc\u0001\u0010\u00cd\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u00cf\u0001\u0010LR \u0010\u00d1\u0001\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00058B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u00d0\u0001\u0010>R\u001d\u0010\u00d2\u0001\u001a\u00020\u0001*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\b\u00d2\u0001\u0010\u00d3\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u00d7\u0001" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "", "active", "<init>", "(Z)V", "", "expect", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;", "list", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "afterCompletion", "(Ljava/lang/Object;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildJob;", "child", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "(Ljava/lang/Throwable;)V", "cancelMakeCompleting", "(Ljava/lang/Object;)Ljava/lang/Object;", "cancelParent", "", "cancellationExceptionMessage", "()Ljava/lang/String;", "childCancelled", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "message", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException", "finalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "handleOnCompletionException", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "handler", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "nameString$kotlinx_coroutines_core", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ParentJob;", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", "", "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "value", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class JobSupport implements Job, ChildJob, ParentJob, SelectClause0
{
    private volatile Object _state;
    private static final AtomicReferenceFieldUpdater _state$FU;
    private volatile Object _parentHandle;
    
    @NotNull
    @Override
    public final CoroutineContext.Key<?> getKey() {
        return Job.Key;
    }
    
    @Nullable
    public final ChildHandle getParentHandle$kotlinx_coroutines_core() {
        return (ChildHandle)this._parentHandle;
    }
    
    public final void setParentHandle$kotlinx_coroutines_core(@Nullable final ChildHandle value) {
        this._parentHandle = value;
    }
    
    public final void initParentJobInternal$kotlinx_coroutines_core(@Nullable final Job parent) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getParentHandle$kotlinx_coroutines_core() != null) {
                throw new AssertionError();
            }
        }
        if (parent == null) {
            this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
            return;
        }
        parent.start();
        final ChildHandle handle = parent.attachChild(this);
        this.setParentHandle$kotlinx_coroutines_core(handle);
        if (this.isCompleted()) {
            handle.dispose();
            this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
        }
    }
    
    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        final JobSupport $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object state;
        while (true) {
            state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor)state).perform(this);
        }
        return state;
    }
    
    private final Void loopOnState(final Function1<Object, Unit> block) {
        final int $i$f$loopOnState = 0;
        while (true) {
            block.invoke(this.getState$kotlinx_coroutines_core());
        }
    }
    
    @Override
    public boolean isActive() {
        final Object state = this.getState$kotlinx_coroutines_core();
        return state instanceof Incomplete && ((Incomplete)state).isActive();
    }
    
    @Override
    public final boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof Incomplete);
    }
    
    @Override
    public final boolean isCancelled() {
        final Object state = this.getState$kotlinx_coroutines_core();
        return state instanceof CompletedExceptionally || (state instanceof Finishing && ((Finishing)state).isCancelling());
    }
    
    private final Object finalizeFinishingState(final Finishing state, final Object proposedUpdate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3       
        //     2: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //     5: ifeq            38
        //     8: iconst_0       
        //     9: istore          $i$a$-assert-JobSupport$finalizeFinishingState$1
        //    11: aload_0         /* this */
        //    12: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    15: aload_1         /* state */
        //    16: if_acmpne       23
        //    19: iconst_1       
        //    20: goto            24
        //    23: iconst_0       
        //    24: ifne            38
        //    27: new             Ljava/lang/AssertionError;
        //    30: dup            
        //    31: invokespecial   java/lang/AssertionError.<init>:()V
        //    34: checkcast       Ljava/lang/Throwable;
        //    37: athrow         
        //    38: iconst_0       
        //    39: istore_3       
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    43: ifeq            75
        //    46: iconst_0       
        //    47: istore          $i$a$-assert-JobSupport$finalizeFinishingState$2
        //    49: aload_1         /* state */
        //    50: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isSealed:()Z
        //    53: ifne            60
        //    56: iconst_1       
        //    57: goto            61
        //    60: iconst_0       
        //    61: ifne            75
        //    64: new             Ljava/lang/AssertionError;
        //    67: dup            
        //    68: invokespecial   java/lang/AssertionError.<init>:()V
        //    71: checkcast       Ljava/lang/Throwable;
        //    74: athrow         
        //    75: iconst_0       
        //    76: istore_3       
        //    77: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    80: ifeq            104
        //    83: iconst_0       
        //    84: istore          $i$a$-assert-JobSupport$finalizeFinishingState$3
        //    86: aload_1         /* state */
        //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isCompleting:()Z
        //    90: ifne            104
        //    93: new             Ljava/lang/AssertionError;
        //    96: dup            
        //    97: invokespecial   java/lang/AssertionError.<init>:()V
        //   100: checkcast       Ljava/lang/Throwable;
        //   103: athrow         
        //   104: aload_2         /* proposedUpdate */
        //   105: dup            
        //   106: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   109: ifne            114
        //   112: pop            
        //   113: aconst_null    
        //   114: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   117: dup            
        //   118: ifnull          127
        //   121: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   124: goto            129
        //   127: pop            
        //   128: aconst_null    
        //   129: astore_3        /* proposedException */
        //   130: iconst_0       
        //   131: istore          wasCancelling
        //   133: iconst_0       
        //   134: istore          $i$f$synchronized
        //   136: iconst_0       
        //   137: istore          7
        //   139: iconst_0       
        //   140: istore          8
        //   142: aload_1         /* state */
        //   143: monitorenter   
        //   144: nop            
        //   145: iconst_0       
        //   146: istore          $i$a$-synchronized-JobSupport$finalizeFinishingState$finalException$1
        //   148: aload_1         /* state */
        //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isCancelling:()Z
        //   152: istore          wasCancelling
        //   154: aload_1         /* state */
        //   155: aload_3         /* proposedException */
        //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.sealLocked:(Ljava/lang/Throwable;)Ljava/util/List;
        //   159: astore          exceptions
        //   161: aload_0         /* this */
        //   162: aload_1         /* state */
        //   163: aload           exceptions
        //   165: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.getFinalRootCause:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;
        //   168: astore          finalCause
        //   170: aload           finalCause
        //   172: ifnull          183
        //   175: aload_0         /* this */
        //   176: aload           finalCause
        //   178: aload           exceptions
        //   180: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.addSuppressedExceptions:(Ljava/lang/Throwable;Ljava/util/List;)V
        //   183: aload           finalCause
        //   185: nop            
        //   186: astore          8
        //   188: aload_1         /* state */
        //   189: monitorexit    
        //   190: aload           8
        //   192: goto            202
        //   195: astore          8
        //   197: aload_1         /* state */
        //   198: monitorexit    
        //   199: aload           8
        //   201: athrow         
        //   202: nop            
        //   203: astore          finalException
        //   205: nop            
        //   206: aload           finalException
        //   208: ifnonnull       215
        //   211: aload_2         /* proposedUpdate */
        //   212: goto            237
        //   215: aload           finalException
        //   217: aload_3         /* proposedException */
        //   218: if_acmpne       225
        //   221: aload_2         /* proposedUpdate */
        //   222: goto            237
        //   225: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   228: dup            
        //   229: aload           finalException
        //   231: iconst_0       
        //   232: iconst_2       
        //   233: aconst_null    
        //   234: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   237: astore          finalState
        //   239: aload           finalException
        //   241: ifnull          298
        //   244: aload_0         /* this */
        //   245: aload           finalException
        //   247: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.cancelParent:(Ljava/lang/Throwable;)Z
        //   250: ifne            262
        //   253: aload_0         /* this */
        //   254: aload           finalException
        //   256: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.handleJobException:(Ljava/lang/Throwable;)Z
        //   259: ifeq            266
        //   262: iconst_1       
        //   263: goto            267
        //   266: iconst_0       
        //   267: istore          handled
        //   269: iload           handled
        //   271: ifeq            298
        //   274: aload           finalState
        //   276: dup            
        //   277: ifnonnull       291
        //   280: new             Ljava/lang/NullPointerException;
        //   283: dup            
        //   284: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
        //   287: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   290: athrow         
        //   291: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   294: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.makeHandled:()Z
        //   297: pop            
        //   298: iload           wasCancelling
        //   300: ifne            309
        //   303: aload_0         /* this */
        //   304: aload           finalException
        //   306: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.onCancelling:(Ljava/lang/Throwable;)V
        //   309: aload_0         /* this */
        //   310: aload           finalState
        //   312: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.onCompletionInternal:(Ljava/lang/Object;)V
        //   315: aload_0         /* this */
        //   316: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   319: swap           
        //   320: aload_1         /* state */
        //   321: aload           finalState
        //   323: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.boxIncomplete:(Ljava/lang/Object;)Ljava/lang/Object;
        //   326: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   329: istore          casSuccess
        //   331: iconst_0       
        //   332: istore          8
        //   334: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   337: ifeq            359
        //   340: iconst_0       
        //   341: istore          $i$a$-assert-JobSupport$finalizeFinishingState$4
        //   343: iload           casSuccess
        //   345: ifne            359
        //   348: new             Ljava/lang/AssertionError;
        //   351: dup            
        //   352: invokespecial   java/lang/AssertionError.<init>:()V
        //   355: checkcast       Ljava/lang/Throwable;
        //   358: athrow         
        //   359: aload_0         /* this */
        //   360: aload_1         /* state */
        //   361: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   364: aload           finalState
        //   366: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.completeStateFinalization:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;Ljava/lang/Object;)V
        //   369: aload           finalState
        //   371: areturn        
        //    StackMapTable: 00 17 FD 00 17 01 01 40 01 FA 00 0D FC 00 15 01 40 01 FA 00 0D 1C 49 07 00 04 4C 07 01 4A 41 07 01 1A FF 00 35 00 0C 07 00 02 07 00 F0 07 00 04 07 01 1A 01 00 01 01 01 01 07 01 61 07 01 1A 00 00 FF 00 0B 00 08 07 00 02 07 00 F0 07 00 04 07 01 1A 01 00 01 01 00 01 07 01 1A FF 00 06 00 0C 07 00 02 07 00 F0 07 00 04 07 01 1A 01 00 01 01 07 01 1A 01 07 01 61 07 01 1A 00 01 07 01 1A FF 00 0C 00 0C 07 00 02 07 00 F0 07 00 04 07 01 1A 01 07 01 1A 01 01 07 01 1A 01 07 01 61 07 01 1A 00 00 09 4B 07 00 04 FF 00 18 00 0C 07 00 02 07 00 F0 07 00 04 07 01 1A 01 07 01 1A 07 00 04 01 07 01 1A 01 07 01 61 07 01 1A 00 00 03 40 01 57 07 00 04 06 0A FF 00 31 00 0C 07 00 02 07 00 F0 07 00 04 07 01 1A 01 07 01 1A 07 00 04 01 01 01 07 01 61 07 01 1A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  144    188    195    202    Any
        //  195    197    195    202    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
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
    
    private final Throwable getFinalRootCause(final Finishing state, final List<? extends Throwable> exceptions) {
        if (!exceptions.isEmpty()) {
            final Iterable $this$firstOrNull$iv = exceptions;
            final int $i$f$firstOrNull = 0;
            while (true) {
                for (final Object element$iv : $this$firstOrNull$iv) {
                    final Throwable it = (Throwable)element$iv;
                    final int n = 0;
                    if (!(it instanceof CancellationException)) {
                        final Object o = element$iv;
                        final Throwable firstNonCancellation = (Throwable)o;
                        if (firstNonCancellation != null) {
                            return firstNonCancellation;
                        }
                        final Throwable first = exceptions.get(0);
                        if (first instanceof TimeoutCancellationException) {
                            final Iterable $this$firstOrNull$iv2 = exceptions;
                            final int $i$f$firstOrNull2 = 0;
                            while (true) {
                                for (final Object element$iv2 : $this$firstOrNull$iv2) {
                                    final Throwable it2 = (Throwable)element$iv2;
                                    final int n2 = 0;
                                    if (it2 != first && it2 instanceof TimeoutCancellationException) {
                                        final Object o2 = element$iv2;
                                        final Throwable detailedTimeoutException = (Throwable)o2;
                                        if (detailedTimeoutException != null) {
                                            return detailedTimeoutException;
                                        }
                                        return first;
                                    }
                                }
                                final Object o2 = null;
                                continue;
                            }
                        }
                        return first;
                    }
                }
                final Object o = null;
                continue;
            }
        }
        if (state.isCancelling()) {
            final JobSupport this_$iv = this;
            final String message$iv = null;
            final Throwable cause$iv = null;
            final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
            return new JobCancellationException(this_$iv.cancellationExceptionMessage(), cause$iv, this_$iv);
        }
        return null;
    }
    
    private final void addSuppressedExceptions(final Throwable rootCause, final List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        final int expectedSize$iv = exceptions.size();
        final int $i$f$identitySet = 0;
        final Set seenExceptions = Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>(expectedSize$iv));
        final int $i$f$unwrap = 0;
        final Throwable unwrappedCause = DebugKt.getRECOVER_STACK_TRACES() ? StackTraceRecoveryKt.unwrapImpl(rootCause) : rootCause;
        for (final Throwable exception : exceptions) {
            final int $i$f$unwrap2 = 0;
            final Throwable unwrapped = DebugKt.getRECOVER_STACK_TRACES() ? StackTraceRecoveryKt.unwrapImpl(exception) : exception;
            if (unwrapped != rootCause && unwrapped != unwrappedCause && !(unwrapped instanceof CancellationException) && seenExceptions.add(unwrapped)) {
                final Throwable $this$addSuppressedThrowable$iv = rootCause;
                final int $i$f$addSuppressedThrowable = 0;
                ExceptionsKt__ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, unwrapped);
            }
        }
    }
    
    private final boolean tryFinalizeSimpleState(final Incomplete state, final Object update) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!(state instanceof Empty) && !(state instanceof JobNode)) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (update instanceof CompletedExceptionally) {
                throw new AssertionError();
            }
        }
        if (!JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.boxIncomplete(update))) {
            return false;
        }
        this.onCancelling(null);
        this.onCompletionInternal(update);
        this.completeStateFinalization(state, update);
        return true;
    }
    
    private final void completeStateFinalization(final Incomplete state, final Object update) {
        final ChildHandle parentHandle$kotlinx_coroutines_core = this.getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            final ChildHandle it = parentHandle$kotlinx_coroutines_core;
            final int n = 0;
            it.dispose();
            this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
        }
        Object o = update;
        if (!(update instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        final Throwable cause = (completedExceptionally != null) ? completedExceptionally.cause : null;
        if (state instanceof JobNode) {
            try {
                ((JobNode)state).invoke(cause);
            }
            catch (final Throwable ex) {
                this.handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, ex));
            }
        }
        else {
            final NodeList list = state.getList();
            if (list != null) {
                this.notifyCompletion(list, cause);
            }
        }
    }
    
    private final void notifyCancelling(final NodeList list, final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* cause */
        //     2: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.onCancelling:(Ljava/lang/Throwable;)V
        //     5: aload_0         /* this */
        //     6: astore_3        /* this_$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$notifyHandlers
        //    10: aconst_null    
        //    11: checkcast       Ljava/lang/Throwable;
        //    14: astore          exception$iv
        //    16: aload_1         /* list */
        //    17: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;
        //    20: astore          this_$iv$iv
        //    22: iconst_0       
        //    23: istore          $i$f$forEach
        //    25: aload           this_$iv$iv
        //    27: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead.getNext:()Ljava/lang/Object;
        //    30: dup            
        //    31: ifnonnull       45
        //    34: new             Ljava/lang/NullPointerException;
        //    37: dup            
        //    38: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //    41: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    44: athrow         
        //    45: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    48: astore          cur$iv$iv
        //    50: aload           cur$iv$iv
        //    52: aload           this_$iv$iv
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    57: iconst_1       
        //    58: ixor           
        //    59: ifeq            222
        //    62: aload           cur$iv$iv
        //    64: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;
        //    67: ifeq            212
        //    70: aload           cur$iv$iv
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //    75: astore          node$iv
        //    77: iconst_0       
        //    78: istore          $i$a$-forEach-JobSupport$notifyHandlers$1$iv
        //    80: nop            
        //    81: aload           node$iv
        //    83: aload_2         /* cause */
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode.invoke:(Ljava/lang/Throwable;)V
        //    87: goto            211
        //    90: astore          ex$iv
        //    92: aload           exception$iv
        //    94: dup            
        //    95: ifnull          141
        //    98: astore          12
        //   100: iconst_0       
        //   101: istore          13
        //   103: iconst_0       
        //   104: istore          14
        //   106: aload           12
        //   108: astore          $this$apply$iv
        //   110: iconst_0       
        //   111: istore          $i$a$-apply-JobSupport$notifyHandlers$1$1$iv
        //   113: aload           $this$apply$iv
        //   115: astore          17
        //   117: aload           ex$iv
        //   119: astore          other$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$addSuppressedThrowable
        //   124: aload           $this$addSuppressedThrowable$iv$iv
        //   126: aload           other$iv$iv
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   131: nop            
        //   132: aload           12
        //   134: dup            
        //   135: ifnull          141
        //   138: goto            210
        //   141: pop            
        //   142: aload_3         /* this_$iv */
        //   143: astore          12
        //   145: iconst_0       
        //   146: istore          13
        //   148: iconst_0       
        //   149: istore          14
        //   151: aload           12
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;
        //   156: astore          $this$run$iv
        //   158: iconst_0       
        //   159: istore          $i$a$-run-JobSupport$notifyHandlers$1$2$iv
        //   161: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException;
        //   164: dup            
        //   165: new             Ljava/lang/StringBuilder;
        //   168: dup            
        //   169: invokespecial   java/lang/StringBuilder.<init>:()V
        //   172: ldc_w           "Exception in completion handler "
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: aload           node$iv
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   183: ldc_w           " for "
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: aload           $this$run$iv
        //   191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   194: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   197: aload           ex$iv
        //   199: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   202: checkcast       Ljava/lang/Throwable;
        //   205: astore          exception$iv
        //   207: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   210: pop            
        //   211: nop            
        //   212: aload           cur$iv$iv
        //   214: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.getNextNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   217: astore          cur$iv$iv
        //   219: goto            50
        //   222: nop            
        //   223: aload           exception$iv
        //   225: dup            
        //   226: ifnull          253
        //   229: astore          6
        //   231: iconst_0       
        //   232: istore          7
        //   234: iconst_0       
        //   235: istore          8
        //   237: aload           6
        //   239: astore          it$iv
        //   241: iconst_0       
        //   242: istore          $i$a$-let-JobSupport$notifyHandlers$2$iv
        //   244: aload_3         /* this_$iv */
        //   245: aload           it$iv
        //   247: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.handleOnCompletionException$kotlinx_coroutines_core:(Ljava/lang/Throwable;)V
        //   250: goto            254
        //   253: pop            
        //   254: nop            
        //   255: aload_0         /* this */
        //   256: aload_2         /* cause */
        //   257: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.cancelParent:(Ljava/lang/Throwable;)Z
        //   260: pop            
        //   261: return         
        //    StackMapTable: 00 0A FF 00 2D 00 08 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 00 01 07 00 04 FC 00 04 07 02 2D FF 00 27 00 0B 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 00 01 07 01 1A FF 00 32 00 0C 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 07 01 1A 00 01 07 01 1A FF 00 44 00 11 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 07 01 1A 07 00 04 01 01 07 00 04 01 00 01 07 00 04 FF 00 00 00 0B 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 00 00 F9 00 00 09 5E 07 01 1A FF 00 00 00 08 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 00 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  80     87     90     211    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean cancelParent(final Throwable cause) {
        if (this.isScopedCoroutine()) {
            return true;
        }
        final boolean isCancellation = cause instanceof CancellationException;
        final ChildHandle parent = this.getParentHandle$kotlinx_coroutines_core();
        if (parent == null || parent == NonDisposableHandle.INSTANCE) {
            return isCancellation;
        }
        return parent.childCancelled(cause) || isCancellation;
    }
    
    private final void notifyCompletion(final NodeList $this$notifyCompletion, final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* this_$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$notifyHandlers
        //     5: aconst_null    
        //     6: checkcast       Ljava/lang/Throwable;
        //     9: astore          exception$iv
        //    11: aload_1         /* $this$notifyCompletion */
        //    12: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;
        //    15: astore          this_$iv$iv
        //    17: iconst_0       
        //    18: istore          $i$f$forEach
        //    20: aload           this_$iv$iv
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead.getNext:()Ljava/lang/Object;
        //    25: dup            
        //    26: ifnonnull       40
        //    29: new             Ljava/lang/NullPointerException;
        //    32: dup            
        //    33: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //    36: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    39: athrow         
        //    40: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    43: astore          cur$iv$iv
        //    45: aload           cur$iv$iv
        //    47: aload           this_$iv$iv
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    52: iconst_1       
        //    53: ixor           
        //    54: ifeq            217
        //    57: aload           cur$iv$iv
        //    59: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //    62: ifeq            207
        //    65: aload           cur$iv$iv
        //    67: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //    70: astore          node$iv
        //    72: iconst_0       
        //    73: istore          $i$a$-forEach-JobSupport$notifyHandlers$1$iv
        //    75: nop            
        //    76: aload           node$iv
        //    78: aload_2         /* cause */
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode.invoke:(Ljava/lang/Throwable;)V
        //    82: goto            206
        //    85: astore          ex$iv
        //    87: aload           exception$iv
        //    89: dup            
        //    90: ifnull          136
        //    93: astore          12
        //    95: iconst_0       
        //    96: istore          13
        //    98: iconst_0       
        //    99: istore          14
        //   101: aload           12
        //   103: astore          $this$apply$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-apply-JobSupport$notifyHandlers$1$1$iv
        //   108: aload           $this$apply$iv
        //   110: astore          17
        //   112: aload           ex$iv
        //   114: astore          other$iv$iv
        //   116: iconst_0       
        //   117: istore          $i$f$addSuppressedThrowable
        //   119: aload           $this$addSuppressedThrowable$iv$iv
        //   121: aload           other$iv$iv
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   126: nop            
        //   127: aload           12
        //   129: dup            
        //   130: ifnull          136
        //   133: goto            205
        //   136: pop            
        //   137: aload_3         /* this_$iv */
        //   138: astore          12
        //   140: iconst_0       
        //   141: istore          13
        //   143: iconst_0       
        //   144: istore          14
        //   146: aload           12
        //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;
        //   151: astore          $this$run$iv
        //   153: iconst_0       
        //   154: istore          $i$a$-run-JobSupport$notifyHandlers$1$2$iv
        //   156: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException;
        //   159: dup            
        //   160: new             Ljava/lang/StringBuilder;
        //   163: dup            
        //   164: invokespecial   java/lang/StringBuilder.<init>:()V
        //   167: ldc_w           "Exception in completion handler "
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: aload           node$iv
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   178: ldc_w           " for "
        //   181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   184: aload           $this$run$iv
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   189: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   192: aload           ex$iv
        //   194: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   197: checkcast       Ljava/lang/Throwable;
        //   200: astore          exception$iv
        //   202: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   205: pop            
        //   206: nop            
        //   207: aload           cur$iv$iv
        //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.getNextNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   212: astore          cur$iv$iv
        //   214: goto            45
        //   217: nop            
        //   218: aload           exception$iv
        //   220: dup            
        //   221: ifnull          248
        //   224: astore          6
        //   226: iconst_0       
        //   227: istore          7
        //   229: iconst_0       
        //   230: istore          8
        //   232: aload           6
        //   234: astore          it$iv
        //   236: iconst_0       
        //   237: istore          $i$a$-let-JobSupport$notifyHandlers$2$iv
        //   239: aload_3         /* this_$iv */
        //   240: aload           it$iv
        //   242: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.handleOnCompletionException$kotlinx_coroutines_core:(Ljava/lang/Throwable;)V
        //   245: goto            249
        //   248: pop            
        //   249: nop            
        //   250: return         
        //    StackMapTable: 00 0A FF 00 28 00 08 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 00 01 07 00 04 FC 00 04 07 02 2D FF 00 27 00 0B 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 00 01 07 01 1A FF 00 32 00 0C 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 07 01 1A 00 01 07 01 1A FF 00 44 00 11 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 07 01 1A 07 00 04 01 01 07 00 04 01 00 01 07 00 04 FF 00 00 00 0B 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 02 26 01 07 02 2D 07 01 FE 01 00 00 F9 00 00 09 5E 07 01 1A FF 00 00 00 08 07 00 02 07 02 22 07 01 1A 07 00 02 01 07 01 1A 07 00 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  75     82     85     206    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public final boolean start() {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            switch (this.startInternal(state)) {
                case 0: {
                    return false;
                }
                case 1: {
                    return true;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    private final int startInternal(final Object state) {
        if (state instanceof Empty) {
            if (((Empty)state).isActive()) {
                return 0;
            }
            if (!JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
                return -1;
            }
            this.onStartInternal$kotlinx_coroutines_core();
            return 1;
        }
        else {
            if (!(state instanceof InactiveNodeList)) {
                return 0;
            }
            if (!JobSupport._state$FU.compareAndSet(this, state, ((InactiveNodeList)state).getList())) {
                return -1;
            }
            this.onStartInternal$kotlinx_coroutines_core();
            return 1;
        }
    }
    
    public void onStartInternal$kotlinx_coroutines_core() {
    }
    
    @NotNull
    @Override
    public final CancellationException getCancellationException() {
        final Object state = this.getState$kotlinx_coroutines_core();
        CancellationException cancellationException;
        if (state instanceof Finishing) {
            final Throwable rootCause = ((Finishing)state).getRootCause();
            if (rootCause == null || (cancellationException = this.toCancellationException(rootCause, DebugStringsKt.getClassSimpleName(this) + " is cancelling")) == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
        }
        else {
            if (state instanceof Incomplete) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            cancellationException = ((state instanceof CompletedExceptionally) ? toCancellationException$default(this, ((CompletedExceptionally)state).cause, null, 1, null) : new JobCancellationException(DebugStringsKt.getClassSimpleName(this) + " has completed normally", null, this));
        }
        return cancellationException;
    }
    
    @NotNull
    protected final CancellationException toCancellationException(@NotNull final Throwable $this$toCancellationException, @Nullable final String message) {
        Throwable t = $this$toCancellationException;
        if (!($this$toCancellationException instanceof CancellationException)) {
            t = null;
        }
        CancellationException ex;
        if ((ex = (CancellationException)t) == null) {
            final JobSupport this_$iv = this;
            final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
            String access$cancellationExceptionMessage;
            if ((access$cancellationExceptionMessage = message) == null) {
                access$cancellationExceptionMessage = this_$iv.cancellationExceptionMessage();
            }
            ex = new JobCancellationException(access$cancellationExceptionMessage, $this$toCancellationException, this_$iv);
        }
        return ex;
    }
    
    public static /* synthetic */ CancellationException toCancellationException$default(final JobSupport jobSupport, final Throwable $this$toCancellationException, String message, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((n & 0x1) != 0x0) {
            message = null;
        }
        return jobSupport.toCancellationException($this$toCancellationException, message);
    }
    
    @Nullable
    protected final Throwable getCompletionCause() {
        final Object state = this.getState$kotlinx_coroutines_core();
        Throwable rootCause;
        if (state instanceof Finishing) {
            if ((rootCause = ((Finishing)state).getRootCause()) == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
        }
        else {
            if (state instanceof Incomplete) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            rootCause = ((state instanceof CompletedExceptionally) ? ((CompletedExceptionally)state).cause : null);
        }
        return rootCause;
    }
    
    protected final boolean getCompletionCauseHandled() {
        final Object it = this.getState$kotlinx_coroutines_core();
        final int n = 0;
        return it instanceof CompletedExceptionally && ((CompletedExceptionally)it).getHandled();
    }
    
    @NotNull
    @Override
    public final DisposableHandle invokeOnCompletion(@NotNull final Function1<? super Throwable, Unit> handler) {
        return this.invokeOnCompletion(false, true, handler);
    }
    
    @NotNull
    @Override
    public final DisposableHandle invokeOnCompletion(final boolean onCancelling, final boolean invokeImmediately, @NotNull final Function1<? super Throwable, Unit> handler) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //     4: astore          nodeCache
        //     6: aload_0         /* this */
        //     7: astore          this_$iv
        //     9: iconst_0       
        //    10: istore          $i$f$loopOnState
        //    12: nop            
        //    13: aload           this_$iv
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    18: astore          state
        //    20: iconst_0       
        //    21: istore          $i$a$-loopOnState-JobSupport$invokeOnCompletion$1
        //    23: aload           state
        //    25: astore          9
        //    27: aload           9
        //    29: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;
        //    32: ifeq            118
        //    35: aload           state
        //    37: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty.isActive:()Z
        //    43: ifeq            106
        //    46: aload           nodeCache
        //    48: dup            
        //    49: ifnull          55
        //    52: goto            83
        //    55: pop            
        //    56: aload_0         /* this */
        //    57: aload_3         /* handler */
        //    58: iload_1         /* onCancelling */
        //    59: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.makeNode:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;Z)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //    62: astore          10
        //    64: iconst_0       
        //    65: istore          11
        //    67: iconst_0       
        //    68: istore          12
        //    70: aload           10
        //    72: astore          it
        //    74: iconst_0       
        //    75: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$node$1
        //    77: aload           it
        //    79: astore          nodeCache
        //    81: aload           10
        //    83: astore          node
        //    85: aload_0         /* this */
        //    86: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    89: swap           
        //    90: aload           state
        //    92: aload           node
        //    94: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //    97: ifeq            504
        //   100: aload           node
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   105: areturn        
        //   106: aload_0         /* this */
        //   107: aload           state
        //   109: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;
        //   112: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.promoteEmptyToNodeList:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Empty;)V
        //   115: goto            504
        //   118: aload           9
        //   120: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   123: ifeq            449
        //   126: aload           state
        //   128: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   131: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete.getList:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;
        //   136: astore          list
        //   138: aload           list
        //   140: ifnonnull       170
        //   143: aload_0         /* this */
        //   144: aload           state
        //   146: dup            
        //   147: ifnonnull       161
        //   150: new             Ljava/lang/NullPointerException;
        //   153: dup            
        //   154: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>"
        //   157: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //   160: athrow         
        //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //   164: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.promoteSingleToNodeList:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;)V
        //   167: goto            504
        //   170: aconst_null    
        //   171: checkcast       Ljava/lang/Throwable;
        //   174: astore          rootCause
        //   176: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NonDisposableHandle;
        //   179: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   182: astore          handle
        //   184: iload_1         /* onCancelling */
        //   185: ifeq            356
        //   188: aload           state
        //   190: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   193: ifeq            356
        //   196: iconst_0       
        //   197: istore          $i$f$synchronized
        //   199: iconst_0       
        //   200: istore          13
        //   202: iconst_0       
        //   203: istore          14
        //   205: aload           state
        //   207: monitorenter   
        //   208: nop            
        //   209: iconst_0       
        //   210: istore          $i$a$-synchronized-JobSupport$invokeOnCompletion$1$1
        //   212: aload           state
        //   214: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   217: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.getRootCause:()Ljava/lang/Throwable;
        //   220: astore          rootCause
        //   222: aload           rootCause
        //   224: ifnull          252
        //   227: aload_3         /* handler */
        //   228: astore          $this$isHandlerOf$iv
        //   230: iconst_0       
        //   231: istore          $i$f$isHandlerOf
        //   233: aload           $this$isHandlerOf$iv
        //   235: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandleNode;
        //   238: ifeq            335
        //   241: aload           state
        //   243: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   246: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isCompleting:()Z
        //   249: ifne            335
        //   252: aload           nodeCache
        //   254: dup            
        //   255: ifnull          261
        //   258: goto            289
        //   261: pop            
        //   262: aload_0         /* this */
        //   263: aload_3         /* handler */
        //   264: iload_1         /* onCancelling */
        //   265: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.makeNode:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;Z)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //   268: astore          18
        //   270: iconst_0       
        //   271: istore          19
        //   273: iconst_0       
        //   274: istore          20
        //   276: aload           18
        //   278: astore          it
        //   280: iconst_0       
        //   281: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$1$node$1
        //   283: aload           it
        //   285: astore          nodeCache
        //   287: aload           18
        //   289: astore          node
        //   291: aload_0         /* this */
        //   292: aload           state
        //   294: aload           list
        //   296: aload           node
        //   298: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.addLastAtomic:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;)Z
        //   301: ifne            310
        //   304: aload           state
        //   306: monitorexit    
        //   307: goto            505
        //   310: aload           rootCause
        //   312: ifnonnull       328
        //   315: aload           node
        //   317: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   320: astore          23
        //   322: aload           state
        //   324: monitorexit    
        //   325: aload           23
        //   327: areturn        
        //   328: aload           node
        //   330: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   333: astore          handle
        //   335: nop            
        //   336: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   339: astore          14
        //   341: aload           state
        //   343: monitorexit    
        //   344: goto            355
        //   347: astore          14
        //   349: aload           state
        //   351: monitorexit    
        //   352: aload           14
        //   354: athrow         
        //   355: nop            
        //   356: aload           rootCause
        //   358: ifnull          388
        //   361: iload_2         /* invokeImmediately */
        //   362: ifeq            385
        //   365: aload_3         /* handler */
        //   366: astore          12
        //   368: aload           rootCause
        //   370: astore          cause$iv
        //   372: iconst_0       
        //   373: istore          $i$f$invokeIt
        //   375: aload           $this$invokeIt$iv
        //   377: aload           cause$iv
        //   379: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   384: pop            
        //   385: aload           handle
        //   387: areturn        
        //   388: aload           nodeCache
        //   390: dup            
        //   391: ifnull          397
        //   394: goto            425
        //   397: pop            
        //   398: aload_0         /* this */
        //   399: aload_3         /* handler */
        //   400: iload_1         /* onCancelling */
        //   401: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.makeNode:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;Z)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;
        //   404: astore          13
        //   406: iconst_0       
        //   407: istore          14
        //   409: iconst_0       
        //   410: istore          16
        //   412: aload           13
        //   414: astore          it
        //   416: iconst_0       
        //   417: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$node$2
        //   419: aload           it
        //   421: astore          nodeCache
        //   423: aload           13
        //   425: astore          node
        //   427: aload_0         /* this */
        //   428: aload           state
        //   430: aload           list
        //   432: aload           node
        //   434: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.addLastAtomic:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;)Z
        //   437: ifeq            446
        //   440: aload           node
        //   442: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   445: areturn        
        //   446: goto            504
        //   449: iload_2         /* invokeImmediately */
        //   450: ifeq            497
        //   453: aload_3         /* handler */
        //   454: astore          15
        //   456: aload           state
        //   458: dup            
        //   459: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   462: ifne            467
        //   465: pop            
        //   466: aconst_null    
        //   467: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   470: dup            
        //   471: ifnull          480
        //   474: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   477: goto            482
        //   480: pop            
        //   481: aconst_null    
        //   482: astore          cause$iv
        //   484: iconst_0       
        //   485: istore          $i$f$invokeIt
        //   487: aload           $this$invokeIt$iv
        //   489: aload           cause$iv
        //   491: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   496: pop            
        //   497: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NonDisposableHandle;
        //   500: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   503: areturn        
        //   504: nop            
        //   505: goto            12
        //    Signature:
        //  (ZZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //    StackMapTable: 00 1C FE 00 0C 07 01 FE 07 00 02 01 FF 00 2A 00 0A 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 00 01 07 01 FE 5B 07 01 FE 16 0B FF 00 2A 00 10 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 07 02 22 00 02 07 00 02 07 00 04 08 FF 00 51 00 11 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 01 01 01 07 02 22 01 00 00 48 07 01 FE 5B 07 01 FE FC 00 14 07 01 FE 11 FF 00 06 00 12 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 01 01 01 07 02 22 01 07 01 3F 00 00 FF 00 0B 00 10 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 01 01 00 07 02 22 00 01 07 01 1A FF 00 07 00 12 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 01 01 07 02 37 07 02 22 01 07 01 3F 00 00 FF 00 00 00 10 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 00 00 00 07 02 22 00 00 1C 02 48 07 01 FE 5B 07 01 FE FF 00 14 00 10 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 07 01 1A 07 02 9D 07 01 FE 00 00 07 02 22 00 00 FF 00 02 00 0A 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 00 00 FF 00 11 00 10 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 07 01 3F 00 01 07 00 04 4C 07 01 4A 41 07 01 1A FF 00 0E 00 0A 07 00 02 01 01 07 01 3F 07 01 FE 07 00 02 01 07 00 04 01 07 00 04 00 00 06 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  208    304    347    355    Any
        //  310    322    347    355    Any
        //  328    341    347    355    Any
        //  347    349    347    355    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final JobNode<?> makeNode(final Function1<? super Throwable, Unit> handler, final boolean onCancelling) {
        JobNode jobNode;
        if (onCancelling) {
            JobCancellingNode jobCancellingNode = (JobCancellingNode)handler;
            if (!(handler instanceof JobCancellingNode)) {
                jobCancellingNode = null;
            }
            final JobCancellingNode jobCancellingNode2 = jobCancellingNode;
            JobCancellingNode jobCancellingNode3 = null;
            Label_0101: {
                if (jobCancellingNode2 != null) {
                    final JobCancellingNode it = jobCancellingNode2;
                    final int n = 0;
                    if (DebugKt.getASSERTIONS_ENABLED()) {
                        final int n2 = 0;
                        if (it.job != (J)this) {
                            throw new AssertionError();
                        }
                    }
                    if ((jobCancellingNode3 = it) != null) {
                        break Label_0101;
                    }
                }
                jobCancellingNode3 = new InvokeOnCancelling(this, handler);
            }
            jobNode = jobCancellingNode3;
        }
        else {
            JobNode jobNode2 = (JobNode)handler;
            if (!(handler instanceof JobNode)) {
                jobNode2 = null;
            }
            final JobNode jobNode3 = jobNode2;
            if (jobNode3 != null) {
                final JobNode it2;
                final JobNode jobNode4 = it2 = jobNode3;
                final int n3 = 0;
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n4 = 0;
                    if (it2.job != (J)this || it2 instanceof JobCancellingNode) {
                        throw new AssertionError();
                    }
                }
                if ((jobNode = jobNode4) != null) {
                    return jobNode;
                }
            }
            jobNode = new InvokeOnCompletion(this, handler);
        }
        return jobNode;
    }
    
    private final boolean addLastAtomic(final Object expect, final NodeList list, final JobNode<?> node) {
        final LockFreeLinkedListNode this_$iv = list;
        final int $i$f$addLastIf = 0;
        final LockFreeLinkedListNode this_$iv$iv = this_$iv;
        final int $i$f$makeCondAddOp = 0;
        final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(node, node, this, expect) {
            @Nullable
            @Override
            public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                final int n = 0;
                return (this.this$0.getState$kotlinx_coroutines_core() == this.$expect$inlined) ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
            }
        };
        boolean b = false;
    Label_0095:
        while (true) {
            final LockFreeLinkedListNode prev$iv = this_$iv.getPrevNode();
            switch (prev$iv.tryCondAddNext(node, this_$iv, condAdd$iv)) {
                case 1: {
                    b = true;
                    break Label_0095;
                }
                case 2: {
                    b = false;
                    break Label_0095;
                }
                default: {
                    continue;
                }
            }
        }
        return b;
    }
    
    private final void promoteEmptyToNodeList(final Empty state) {
        final NodeList list = new NodeList();
        final Incomplete update = state.isActive() ? list : ((Incomplete)new InactiveNodeList(list));
        JobSupport._state$FU.compareAndSet(this, state, update);
    }
    
    private final void promoteSingleToNodeList(final JobNode<?> state) {
        state.addOneIfEmpty(new NodeList());
        final LockFreeLinkedListNode list = state.getNextNode();
        JobSupport._state$FU.compareAndSet(this, state, list);
    }
    
    @Nullable
    @Override
    public final Object join(@NotNull final Continuation<? super Unit> $completion) {
        if (!this.joinInternal()) {
            YieldKt.checkCompletion($completion.getContext());
            return Unit.INSTANCE;
        }
        final Object joinSuspend = this.joinSuspend($completion);
        if (joinSuspend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return joinSuspend;
        }
        return Unit.INSTANCE;
    }
    
    private final boolean joinInternal() {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (!(state instanceof Incomplete)) {
                return false;
            }
            if (this.startInternal(state) >= 0) {
                return true;
            }
        }
    }
    
    @Nullable
    final /* synthetic */ Object joinSuspend(@NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        final CancellableContinuation $this$disposeOnCancellation = cont;
        final CompletionHandlerBase $this$asHandler$iv = new ResumeOnCompletion(this, cont);
        final int $i$f$getAsHandler = 0;
        CancellableContinuationKt.disposeOnCancellation($this$disposeOnCancellation, this.invokeOnCompletion($this$asHandler$iv));
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @NotNull
    @Override
    public final SelectClause0 getOnJoin() {
        return this;
    }
    
    @Override
    public final <R> void registerSelectClause0(@NotNull final SelectInstance<? super R> select, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (select.isSelected()) {
                return;
            }
            if (!(state instanceof Incomplete)) {
                if (select.trySelect()) {
                    UndispatchedKt.startCoroutineUnintercepted((Function1<? super Continuation<? super Object>, ?>)block, select.getCompletion());
                }
                return;
            }
            if (this.startInternal(state) == 0) {
                final CompletionHandlerBase $this$asHandler$iv = new SelectJoinOnCompletion<Object>(this, select, (Function1<? super Continuation<?>, ?>)block);
                final int $i$f$getAsHandler = 0;
                select.disposeOnSelect(this.invokeOnCompletion($this$asHandler$iv));
            }
        }
    }
    
    public final void removeNode$kotlinx_coroutines_core(@NotNull final JobNode<?> node) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            final Object o = state;
            if (o instanceof JobNode) {
                if (state != node) {
                    return;
                }
                if (JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
                    return;
                }
                continue;
            }
            else if (o instanceof Incomplete) {
                if (((Incomplete)state).getList() != null) {
                    node.remove();
                }
            }
        }
    }
    
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }
    
    @Override
    public void cancel(@Nullable final CancellationException cause) {
        CancellationException ex = cause;
        if (cause == null) {
            final JobSupport this_$iv = this;
            final String message$iv = null;
            final Throwable cause$iv = null;
            final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
            ex = new JobCancellationException(this_$iv.cancellationExceptionMessage(), cause$iv, this_$iv);
        }
        this.cancelInternal(ex);
    }
    
    @NotNull
    protected String cancellationExceptionMessage() {
        return "Job was cancelled";
    }
    
    public void cancelInternal(@NotNull final Throwable cause) {
        this.cancelImpl$kotlinx_coroutines_core(cause);
    }
    
    @Override
    public final void parentCancelled(@NotNull final ParentJob parentJob) {
        this.cancelImpl$kotlinx_coroutines_core(parentJob);
    }
    
    public boolean childCancelled(@NotNull final Throwable cause) {
        return cause instanceof CancellationException || (this.cancelImpl$kotlinx_coroutines_core(cause) && this.getHandlesException$kotlinx_coroutines_core());
    }
    
    public final boolean cancelCoroutine(@Nullable final Throwable cause) {
        return this.cancelImpl$kotlinx_coroutines_core(cause);
    }
    
    public final boolean cancelImpl$kotlinx_coroutines_core(@Nullable final Object cause) {
        Object finalState = JobSupportKt.access$getCOMPLETING_ALREADY$p();
        if (this.getOnCancelComplete$kotlinx_coroutines_core()) {
            finalState = this.cancelMakeCompleting(cause);
            if (finalState == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
        }
        if (finalState == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            finalState = this.makeCancelling(cause);
        }
        boolean b;
        if (finalState == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            b = true;
        }
        else if (finalState == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            b = true;
        }
        else if (finalState == JobSupportKt.access$getTOO_LATE_TO_CANCEL$p()) {
            b = false;
        }
        else {
            this.afterCompletion(finalState);
            b = true;
        }
        return b;
    }
    
    private final Object cancelMakeCompleting(final Object cause) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (!(state instanceof Incomplete) || (state instanceof Finishing && ((Finishing)state).isCompleting())) {
                return JobSupportKt.access$getCOMPLETING_ALREADY$p();
            }
            final CompletedExceptionally proposedUpdate = new CompletedExceptionally(this.createCauseException(cause), false, 2, null);
            final Object finalState = this.tryMakeCompleting(state, proposedUpdate);
            if (finalState != JobSupportKt.access$getCOMPLETING_RETRY$p()) {
                return finalState;
            }
        }
    }
    
    @NotNull
    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(@Nullable final String message, @Nullable final Throwable cause) {
        final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
        String access$cancellationExceptionMessage = message;
        if (message == null) {
            access$cancellationExceptionMessage = this.cancellationExceptionMessage();
        }
        return new JobCancellationException(access$cancellationExceptionMessage, cause, this);
    }
    
    @NotNull
    @Override
    public CancellationException getChildJobCancellationCause() {
        final Object state$kotlinx_coroutines_core;
        final Object state = state$kotlinx_coroutines_core = this.getState$kotlinx_coroutines_core();
        Throwable t;
        if (state$kotlinx_coroutines_core instanceof Finishing) {
            t = ((Finishing)state).getRootCause();
        }
        else if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            t = ((CompletedExceptionally)state).cause;
        }
        else {
            if (state$kotlinx_coroutines_core instanceof Incomplete) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + state).toString());
            }
            t = null;
        }
        final Throwable rootCause = t;
        Throwable t2;
        if (!((t2 = rootCause) instanceof CancellationException)) {
            t2 = null;
        }
        CancellationException ex;
        if ((ex = (CancellationException)t2) == null) {
            ex = new JobCancellationException("Parent job is " + this.stateString(state), rootCause, this);
        }
        return ex;
    }
    
    private final Throwable createCauseException(final Object cause) {
        Throwable t;
        if (cause == null || cause instanceof Throwable) {
            if (cause != null) {
                t = (Throwable)cause;
            }
            else {
                final JobSupport this_$iv = this;
                final String message$iv = null;
                final Throwable cause$iv = null;
                final int $i$f$defaultCancellationException$kotlinx_coroutines_core = 0;
                t = new JobCancellationException(this_$iv.cancellationExceptionMessage(), cause$iv, this_$iv);
            }
        }
        else {
            if (cause == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
            }
            t = ((ParentJob)cause).getChildJobCancellationCause();
        }
        return t;
    }
    
    private final Object makeCancelling(final Object cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Throwable;
        //     4: astore_2        /* causeExceptionCache */
        //     5: aload_0         /* this */
        //     6: astore_3        /* this_$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$loopOnState
        //    10: nop            
        //    11: aload_3         /* this_$iv */
        //    12: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    15: astore          state
        //    17: iconst_0       
        //    18: istore          $i$a$-loopOnState-JobSupport$makeCancelling$1
        //    20: aload           state
        //    22: astore          7
        //    24: aload           7
        //    26: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //    29: ifeq            242
        //    32: iconst_0       
        //    33: istore          $i$f$synchronized
        //    35: iconst_0       
        //    36: istore          9
        //    38: iconst_0       
        //    39: istore          10
        //    41: aload           state
        //    43: monitorenter   
        //    44: nop            
        //    45: iconst_0       
        //    46: istore          $i$a$-synchronized-JobSupport$makeCancelling$1$notifyRootCause$1
        //    48: aload           state
        //    50: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //    53: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isSealed:()Z
        //    56: ifeq            70
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getTOO_LATE_TO_CANCEL$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    62: astore          12
        //    64: aload           state
        //    66: monitorexit    
        //    67: aload           12
        //    69: areturn        
        //    70: aload           state
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //    75: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.isCancelling:()Z
        //    78: istore          wasCancelling
        //    80: aload_1         /* cause */
        //    81: ifnonnull       89
        //    84: iload           wasCancelling
        //    86: ifne            135
        //    89: aload_2         /* causeExceptionCache */
        //    90: dup            
        //    91: ifnull          97
        //    94: goto            123
        //    97: pop            
        //    98: aload_0         /* this */
        //    99: aload_1         /* cause */
        //   100: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.createCauseException:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   103: astore          14
        //   105: iconst_0       
        //   106: istore          15
        //   108: iconst_0       
        //   109: istore          16
        //   111: aload           14
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-also-JobSupport$makeCancelling$1$notifyRootCause$1$causeException$1
        //   118: aload           it
        //   120: astore_2        /* causeExceptionCache */
        //   121: aload           14
        //   123: astore          causeException
        //   125: aload           state
        //   127: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   130: aload           causeException
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.addExceptionLocked:(Ljava/lang/Throwable;)V
        //   135: aload           state
        //   137: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.getRootCause:()Ljava/lang/Throwable;
        //   143: astore          19
        //   145: iconst_0       
        //   146: istore          14
        //   148: iconst_0       
        //   149: istore          15
        //   151: aload           19
        //   153: astore          it
        //   155: iconst_0       
        //   156: istore          $i$a$-takeIf-JobSupport$makeCancelling$1$notifyRootCause$1$1
        //   158: iload           wasCancelling
        //   160: ifne            167
        //   163: iconst_1       
        //   164: goto            168
        //   167: iconst_0       
        //   168: ifeq            176
        //   171: aload           19
        //   173: goto            178
        //   176: aconst_null    
        //   177: nop            
        //   178: astore          10
        //   180: aload           state
        //   182: monitorexit    
        //   183: aload           10
        //   185: goto            196
        //   188: astore          10
        //   190: aload           state
        //   192: monitorexit    
        //   193: aload           10
        //   195: athrow         
        //   196: nop            
        //   197: astore          notifyRootCause
        //   199: aload           notifyRootCause
        //   201: dup            
        //   202: ifnull          237
        //   205: astore          8
        //   207: iconst_0       
        //   208: istore          9
        //   210: iconst_0       
        //   211: istore          10
        //   213: aload           8
        //   215: astore          it
        //   217: iconst_0       
        //   218: istore          $i$a$-let-JobSupport$makeCancelling$1$1
        //   220: aload_0         /* this */
        //   221: aload           state
        //   223: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.getList:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;
        //   229: aload           it
        //   231: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.notifyCancelling:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V
        //   234: goto            238
        //   237: pop            
        //   238: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getCOMPLETING_ALREADY$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   241: areturn        
        //   242: aload           7
        //   244: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   247: ifeq            402
        //   250: aload_2         /* causeExceptionCache */
        //   251: dup            
        //   252: ifnull          258
        //   255: goto            284
        //   258: pop            
        //   259: aload_0         /* this */
        //   260: aload_1         /* cause */
        //   261: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.createCauseException:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   264: astore          8
        //   266: iconst_0       
        //   267: istore          9
        //   269: iconst_0       
        //   270: istore          10
        //   272: aload           8
        //   274: astore          it
        //   276: iconst_0       
        //   277: istore          $i$a$-also-JobSupport$makeCancelling$1$causeException$1
        //   279: aload           it
        //   281: astore_2        /* causeExceptionCache */
        //   282: aload           8
        //   284: astore          causeException
        //   286: aload           state
        //   288: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   291: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete.isActive:()Z
        //   296: ifeq            317
        //   299: aload_0         /* this */
        //   300: aload           state
        //   302: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;
        //   305: aload           causeException
        //   307: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.tryMakeCancelling:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z
        //   310: ifeq            406
        //   313: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getCOMPLETING_ALREADY$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   316: areturn        
        //   317: aload_0         /* this */
        //   318: aload           state
        //   320: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   323: dup            
        //   324: aload           causeException
        //   326: iconst_0       
        //   327: iconst_2       
        //   328: aconst_null    
        //   329: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   332: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport.tryMakeCompleting:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   335: astore          finalState
        //   337: nop            
        //   338: aload           finalState
        //   340: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getCOMPLETING_ALREADY$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   343: if_acmpne       388
        //   346: new             Ljava/lang/StringBuilder;
        //   349: dup            
        //   350: invokespecial   java/lang/StringBuilder.<init>:()V
        //   353: ldc_w           "Cannot happen in "
        //   356: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   359: aload           state
        //   361: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   364: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   367: astore          9
        //   369: iconst_0       
        //   370: istore          10
        //   372: new             Ljava/lang/IllegalStateException;
        //   375: dup            
        //   376: aload           9
        //   378: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   381: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   384: checkcast       Ljava/lang/Throwable;
        //   387: athrow         
        //   388: aload           finalState
        //   390: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getCOMPLETING_RETRY$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   393: if_acmpne       399
        //   396: goto            407
        //   399: aload           finalState
        //   401: areturn        
        //   402: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.access$getTOO_LATE_TO_CANCEL$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   405: areturn        
        //   406: nop            
        //   407: goto            10
        //    StackMapTable: 00 17 FE 00 0A 07 01 1A 07 00 02 01 FF 00 3B 00 0C 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 01 01 01 01 00 00 FD 00 12 00 01 47 07 01 1A 59 07 01 1A 0B FF 00 1F 00 14 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 01 01 01 01 00 01 01 01 07 01 1A 01 00 07 01 1A 00 00 40 01 07 41 07 01 1A FF 00 09 00 0A 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 01 01 00 01 07 01 1A FF 00 07 00 14 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 01 01 07 01 1A 01 00 01 01 01 07 01 1A 01 00 07 01 1A 00 01 07 01 1A FF 00 28 00 15 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 01 01 07 01 1A 01 00 01 01 01 07 01 1A 01 00 07 01 1A 07 01 1A 00 01 07 01 1A FF 00 00 00 15 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 00 01 00 00 00 01 01 01 07 01 1A 01 00 07 01 1A 07 01 1A 00 00 FF 00 03 00 08 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 00 00 4F 07 01 1A 59 07 01 1A FF 00 20 00 15 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 07 01 1A 00 00 FF 00 46 00 15 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 07 00 04 00 00 00 00 00 00 00 00 00 00 00 07 01 1A 00 00 0A FF 00 02 00 08 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 00 00 FF 00 03 00 15 07 00 02 07 00 04 07 01 1A 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 07 01 1A 00 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  44     64     188    196    Any
        //  70     180    188    196    Any
        //  188    190    188    196    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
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
    
    private final NodeList getOrPromoteCancellingList(final Incomplete state) {
        NodeList list;
        if ((list = state.getList()) == null) {
            if (state instanceof Empty) {
                list = new NodeList();
            }
            else {
                if (!(state instanceof JobNode)) {
                    throw new IllegalStateException(("State should have list: " + state).toString());
                }
                this.promoteSingleToNodeList((JobNode<?>)state);
                list = null;
            }
        }
        return list;
    }
    
    private final boolean tryMakeCancelling(final Incomplete state, final Throwable rootCause) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (state instanceof Finishing) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (!state.isActive()) {
                throw new AssertionError();
            }
        }
        final NodeList orPromoteCancellingList = this.getOrPromoteCancellingList(state);
        if (orPromoteCancellingList == null) {
            return false;
        }
        final NodeList list = orPromoteCancellingList;
        final Finishing cancelling = new Finishing(list, false, rootCause);
        if (!JobSupport._state$FU.compareAndSet(this, state, cancelling)) {
            return false;
        }
        this.notifyCancelling(list, rootCause);
        return true;
    }
    
    public final boolean makeCompleting$kotlinx_coroutines_core(@Nullable final Object proposedUpdate) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            final Object finalState = this.tryMakeCompleting(state, proposedUpdate);
            if (finalState == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
                return false;
            }
            if (finalState == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
            if (finalState == JobSupportKt.access$getCOMPLETING_RETRY$p()) {
                continue;
            }
            this.afterCompletion(finalState);
            return true;
        }
    }
    
    @Nullable
    public final Object makeCompletingOnce$kotlinx_coroutines_core(@Nullable final Object proposedUpdate) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            final Object finalState = this.tryMakeCompleting(state, proposedUpdate);
            if (finalState == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, " + "but is being completed with " + proposedUpdate, this.getExceptionOrNull(proposedUpdate));
            }
            if (finalState == JobSupportKt.access$getCOMPLETING_RETRY$p()) {
                continue;
            }
            return finalState;
        }
    }
    
    private final Object tryMakeCompleting(final Object state, final Object proposedUpdate) {
        if (!(state instanceof Incomplete)) {
            return JobSupportKt.access$getCOMPLETING_ALREADY$p();
        }
        if ((!(state instanceof Empty) && !(state instanceof JobNode)) || state instanceof ChildHandleNode || proposedUpdate instanceof CompletedExceptionally) {
            return this.tryMakeCompletingSlowPath((Incomplete)state, proposedUpdate);
        }
        if (this.tryFinalizeSimpleState((Incomplete)state, proposedUpdate)) {
            return proposedUpdate;
        }
        return JobSupportKt.access$getCOMPLETING_RETRY$p();
    }
    
    private final Object tryMakeCompletingSlowPath(final Incomplete state, final Object proposedUpdate) {
        final NodeList orPromoteCancellingList = this.getOrPromoteCancellingList(state);
        if (orPromoteCancellingList == null) {
            return JobSupportKt.access$getCOMPLETING_RETRY$p();
        }
        final NodeList list = orPromoteCancellingList;
        Incomplete incomplete = state;
        if (!(state instanceof Finishing)) {
            incomplete = null;
        }
        Finishing finishing2;
        if ((finishing2 = (Finishing)incomplete) == null) {
            finishing2 = new Finishing(list, false, null);
        }
        final Finishing finishing = finishing2;
        Object notifyRootCause = null;
        final int $i$f$synchronized = 0;
        synchronized (finishing) {
            final int n = 0;
            if (finishing.isCompleting()) {
                return JobSupportKt.access$getCOMPLETING_ALREADY$p();
            }
            finishing.setCompleting(true);
            if (finishing != state && !JobSupport._state$FU.compareAndSet(this, state, finishing)) {
                return JobSupportKt.access$getCOMPLETING_RETRY$p();
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (finishing.isSealed()) {
                    throw new AssertionError();
                }
            }
            final boolean wasCancelling = finishing.isCancelling();
            Object o = proposedUpdate;
            if (!(proposedUpdate instanceof CompletedExceptionally)) {
                o = null;
            }
            final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
            if (completedExceptionally != null) {
                final CompletedExceptionally it = completedExceptionally;
                final int n3 = 0;
                finishing.addExceptionLocked(it.cause);
            }
            final Throwable it2 = finishing.getRootCause();
            final int n4 = 0;
            notifyRootCause = (wasCancelling ? null : it2);
            final Unit instance = Unit.INSTANCE;
        }
        final Object o2 = notifyRootCause;
        if (o2 != null) {
            final Throwable it3 = (Throwable)o2;
            final int n5 = 0;
            this.notifyCancelling(list, it3);
        }
        final ChildHandleNode child = this.firstChild(state);
        if (child != null && this.tryWaitForChild(finishing, child, proposedUpdate)) {
            return JobSupportKt.COMPLETING_WAITING_CHILDREN;
        }
        return this.finalizeFinishingState(finishing, proposedUpdate);
    }
    
    private final Throwable getExceptionOrNull(final Object $this$exceptionOrNull) {
        Object o = $this$exceptionOrNull;
        if (!($this$exceptionOrNull instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        return (completedExceptionally != null) ? completedExceptionally.cause : null;
    }
    
    private final ChildHandleNode firstChild(final Incomplete state) {
        Incomplete incomplete = state;
        if (!(state instanceof ChildHandleNode)) {
            incomplete = null;
        }
        ChildHandleNode childHandleNode;
        if ((childHandleNode = (ChildHandleNode)incomplete) == null) {
            final NodeList list = state.getList();
            childHandleNode = ((list != null) ? this.nextChild(list) : null);
        }
        return childHandleNode;
    }
    
    private final boolean tryWaitForChild(final Finishing state, ChildHandleNode child, final Object proposedUpdate) {
        while (true) {
            final Job job = child.childJob;
            final boolean b = false;
            final boolean b2 = false;
            final CompletionHandlerBase $this$asHandler$iv = new ChildCompletion(this, state, child, proposedUpdate);
            final int $i$f$getAsHandler = 0;
            final DisposableHandle handle = Job.DefaultImpls.invokeOnCompletion$default(job, b, b2, $this$asHandler$iv, 1, null);
            if (handle != NonDisposableHandle.INSTANCE) {
                return true;
            }
            final ChildHandleNode nextChild2 = this.nextChild(child);
            if (nextChild2 == null) {
                return false;
            }
            final ChildHandleNode nextChild = child = nextChild2;
        }
    }
    
    private final void continueCompleting(final Finishing state, final ChildHandleNode lastChild, final Object proposedUpdate) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getState$kotlinx_coroutines_core() != state) {
                throw new AssertionError();
            }
        }
        final ChildHandleNode waitChild = this.nextChild(lastChild);
        if (waitChild != null && this.tryWaitForChild(state, waitChild, proposedUpdate)) {
            return;
        }
        final Object finalState = this.finalizeFinishingState(state, proposedUpdate);
        this.afterCompletion(finalState);
    }
    
    private final ChildHandleNode nextChild(final LockFreeLinkedListNode $this$nextChild) {
        LockFreeLinkedListNode cur;
        for (cur = $this$nextChild; cur.isRemoved(); cur = cur.getPrevNode()) {}
        while (true) {
            cur = cur.getNextNode();
            if (cur.isRemoved()) {
                continue;
            }
            if (cur instanceof ChildHandleNode) {
                return (ChildHandleNode)cur;
            }
            if (cur instanceof NodeList) {
                return null;
            }
        }
    }
    
    @NotNull
    @Override
    public final Sequence<Job> getChildren() {
        return SequencesKt__SequenceBuilderKt.sequence((Function2<? super SequenceScope<? super Job>, ? super Continuation<? super Unit>, ?>)new JobSupport$children.JobSupport$children$1(this, (Continuation)null));
    }
    
    @NotNull
    @Override
    public final ChildHandle attachChild(@NotNull final ChildJob child) {
        final boolean b = true;
        final boolean b2 = false;
        final CompletionHandlerBase $this$asHandler$iv = new ChildHandleNode(this, child);
        final int $i$f$getAsHandler = 0;
        final DisposableHandle invokeOnCompletion$default = Job.DefaultImpls.invokeOnCompletion$default(this, b, b2, $this$asHandler$iv, 2, null);
        if (invokeOnCompletion$default == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        }
        return (ChildHandle)invokeOnCompletion$default;
    }
    
    public void handleOnCompletionException$kotlinx_coroutines_core(@NotNull final Throwable exception) {
        throw exception;
    }
    
    protected void onCancelling(@Nullable final Throwable cause) {
    }
    
    protected boolean isScopedCoroutine() {
        return false;
    }
    
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }
    
    protected boolean handleJobException(@NotNull final Throwable exception) {
        return false;
    }
    
    protected void onCompletionInternal(@Nullable final Object state) {
    }
    
    protected void afterCompletion(@Nullable final Object state) {
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.toDebugString() + '@' + DebugStringsKt.getHexAddress(this);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public final String toDebugString() {
        return this.nameString$kotlinx_coroutines_core() + '{' + this.stateString(this.getState$kotlinx_coroutines_core()) + '}';
    }
    
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return DebugStringsKt.getClassSimpleName(this);
    }
    
    private final String stateString(final Object state) {
        return (state instanceof Finishing) ? (((Finishing)state).isCancelling() ? "Cancelling" : (((Finishing)state).isCompleting() ? "Completing" : "Active")) : ((state instanceof Incomplete) ? (((Incomplete)state).isActive() ? "Active" : "New") : ((state instanceof CompletedExceptionally) ? "Cancelled" : "Completed"));
    }
    
    private final boolean isCancelling(final Incomplete $this$isCancelling) {
        return $this$isCancelling instanceof Finishing && ((Finishing)$this$isCancelling).isCancelling();
    }
    
    public final boolean isCompletedExceptionally() {
        return this.getState$kotlinx_coroutines_core() instanceof CompletedExceptionally;
    }
    
    @Nullable
    public final Throwable getCompletionExceptionOrNull() {
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof Incomplete) {
            final int n = 0;
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        return this.getExceptionOrNull(state);
    }
    
    @Nullable
    public final Object getCompletedInternal$kotlinx_coroutines_core() {
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof Incomplete) {
            final int n = 0;
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (state instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)state).cause;
        }
        return JobSupportKt.unboxState(state);
    }
    
    @Nullable
    public final Object awaitInternal$kotlinx_coroutines_core(@NotNull final Continuation<Object> $completion) {
        while (true) {
            final Object state = this.getState$kotlinx_coroutines_core();
            if (!(state instanceof Incomplete)) {
                if (!(state instanceof CompletedExceptionally)) {
                    return JobSupportKt.unboxState(state);
                }
                final Throwable exception$iv = ((CompletedExceptionally)state).cause;
                final int $i$f$recoverAndThrow = 0;
                if (!DebugKt.getRECOVER_STACK_TRACES()) {
                    throw exception$iv;
                }
                final Continuation it$iv = $completion;
                final int n = 0;
                if (!(it$iv instanceof CoroutineStackFrame)) {
                    throw exception$iv;
                }
                throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)it$iv);
            }
            else {
                if (this.startInternal(state) >= 0) {
                    return this.awaitSuspend($completion);
                }
                continue;
            }
        }
    }
    
    @Nullable
    final /* synthetic */ Object awaitSuspend(@NotNull final Continuation<Object> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        final AwaitContinuation cont = new AwaitContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), this);
        final CancellableContinuation $this$disposeOnCancellation = cont;
        final CompletionHandlerBase $this$asHandler$iv = new ResumeAwaitOnCompletion<Object>(this, cont);
        final int $i$f$getAsHandler = 0;
        CancellableContinuationKt.disposeOnCancellation($this$disposeOnCancellation, this.invokeOnCompletion($this$asHandler$iv));
        final Object result = cont.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    public final <T, R> void registerSelectClause1Internal$kotlinx_coroutines_core(@NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> block) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (select.isSelected()) {
                return;
            }
            if (!(state instanceof Incomplete)) {
                if (select.trySelect()) {
                    if (state instanceof CompletedExceptionally) {
                        select.resumeSelectWithException(((CompletedExceptionally)state).cause);
                    }
                    else {
                        UndispatchedKt.startCoroutineUnintercepted((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, JobSupportKt.unboxState(state), select.getCompletion());
                    }
                }
                return;
            }
            if (this.startInternal(state) == 0) {
                final CompletionHandlerBase $this$asHandler$iv = new SelectAwaitOnCompletion<Object, Object>(this, select, (Function2<?, ? super Continuation<?>, ?>)block);
                final int $i$f$getAsHandler = 0;
                select.disposeOnSelect(this.invokeOnCompletion($this$asHandler$iv));
            }
        }
    }
    
    public final <T, R> void selectAwaitCompletion$kotlinx_coroutines_core(@NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> block) {
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof CompletedExceptionally) {
            select.resumeSelectWithException(((CompletedExceptionally)state).cause);
        }
        else {
            CancellableKt.startCoroutineCancellable$default(block, JobSupportKt.unboxState(state), select.getCompletion(), null, 4, null);
        }
    }
    
    public JobSupport(final boolean active) {
        this._state = (active ? JobSupportKt.access$getEMPTY_ACTIVE$p() : JobSupportKt.access$getEMPTY_NEW$p());
        this._parentHandle = null;
    }
    
    @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
    @NotNull
    @Override
    @java.lang.Deprecated
    public Job plus(@NotNull final Job other) {
        return Job.DefaultImpls.plus(this, other);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        return Job.DefaultImpls.plus(this, context);
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
        return Job.DefaultImpls.fold(this, initial, operation);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        return Job.DefaultImpls.get(this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        return Job.DefaultImpls.minusKey(this, key);
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00060\u0018j\u0002`,2\u00020-B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010 \"\u0004\b\"\u0010#R\u0013\u0010$\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b$\u0010 R\u001c\u0010\u0002\u001a\u00020\u00018\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0002\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\f¨\u0006+" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "exception", "", "addExceptionLocked", "(Ljava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ArrayList;", "allocateList", "()Ljava/util/ArrayList;", "proposedException", "", "sealLocked", "(Ljava/lang/Throwable;)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "value", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "exceptionsHolder", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SynchronizedObject;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;" })
    private static final class Finishing implements Incomplete
    {
        private volatile int _isCompleting;
        private volatile Object _rootCause;
        private volatile Object _exceptionsHolder;
        @NotNull
        private final NodeList list;
        
        public final boolean isCompleting() {
            return this._isCompleting != 0;
        }
        
        public final void setCompleting(final boolean value) {
            this._isCompleting = (value ? 1 : 0);
        }
        
        @Nullable
        public final Throwable getRootCause() {
            return (Throwable)this._rootCause;
        }
        
        public final void setRootCause(@Nullable final Throwable value) {
            this._rootCause = value;
        }
        
        private final Object getExceptionsHolder() {
            return this._exceptionsHolder;
        }
        
        private final void setExceptionsHolder(final Object value) {
            this._exceptionsHolder = value;
        }
        
        public final boolean isSealed() {
            return this.getExceptionsHolder() == JobSupportKt.access$getSEALED$p();
        }
        
        public final boolean isCancelling() {
            return this.getRootCause() != null;
        }
        
        @Override
        public boolean isActive() {
            return this.getRootCause() == null;
        }
        
        @NotNull
        public final List<Throwable> sealLocked(@Nullable final Throwable proposedException) {
            final Object eh = this.getExceptionsHolder();
            ArrayList<Throwable> allocateList;
            if (eh == null) {
                allocateList = this.allocateList();
            }
            else if (eh instanceof Throwable) {
                final ArrayList it;
                final ArrayList list2 = it = this.allocateList();
                final int n = 0;
                it.add(eh);
                allocateList = list2;
            }
            else {
                if (!(eh instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + eh).toString());
                }
                allocateList = (ArrayList)eh;
            }
            final ArrayList list = allocateList;
            final Throwable rootCause2;
            final Throwable rootCause = rootCause2 = this.getRootCause();
            if (rootCause2 != null) {
                final Throwable it2 = rootCause2;
                final int n2 = 0;
                list.add(0, it2);
            }
            if (proposedException != null && (Intrinsics.areEqual(proposedException, rootCause) ^ true)) {
                list.add(proposedException);
            }
            this.setExceptionsHolder(JobSupportKt.access$getSEALED$p());
            return list;
        }
        
        public final void addExceptionLocked(@NotNull final Throwable exception) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.getRootCause:()Ljava/lang/Throwable;
            //     4: astore_2        /* rootCause */
            //     5: aload_2         /* rootCause */
            //     6: ifnonnull       15
            //     9: aload_0         /* this */
            //    10: aload_1         /* exception */
            //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.setRootCause:(Ljava/lang/Throwable;)V
            //    14: return         
            //    15: aload_1         /* exception */
            //    16: aload_2         /* rootCause */
            //    17: if_acmpne       21
            //    20: return         
            //    21: aload_0         /* this */
            //    22: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.getExceptionsHolder:()Ljava/lang/Object;
            //    25: astore_3        /* eh */
            //    26: aload_3         /* eh */
            //    27: ifnonnull       38
            //    30: aload_0         /* this */
            //    31: aload_1         /* exception */
            //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.setExceptionsHolder:(Ljava/lang/Object;)V
            //    35: goto            161
            //    38: aload_3         /* eh */
            //    39: instanceof      Ljava/lang/Throwable;
            //    42: ifeq            102
            //    45: aload_1         /* exception */
            //    46: aload_3         /* eh */
            //    47: if_acmpne       51
            //    50: return         
            //    51: aload_0         /* this */
            //    52: aload_0         /* this */
            //    53: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.allocateList:()Ljava/util/ArrayList;
            //    56: astore          4
            //    58: iconst_0       
            //    59: istore          5
            //    61: iconst_0       
            //    62: istore          6
            //    64: aload           4
            //    66: astore          7
            //    68: astore          9
            //    70: iconst_0       
            //    71: istore          $i$a$-apply-JobSupport$Finishing$addExceptionLocked$1
            //    73: aload           $this$apply
            //    75: aload_3         /* eh */
            //    76: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //    79: pop            
            //    80: aload           $this$apply
            //    82: aload_1         /* exception */
            //    83: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //    86: pop            
            //    87: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
            //    90: astore          10
            //    92: aload           9
            //    94: aload           4
            //    96: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing.setExceptionsHolder:(Ljava/lang/Object;)V
            //    99: goto            161
            //   102: aload_3         /* eh */
            //   103: instanceof      Ljava/util/ArrayList;
            //   106: ifeq            121
            //   109: aload_3         /* eh */
            //   110: checkcast       Ljava/util/ArrayList;
            //   113: aload_1         /* exception */
            //   114: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   117: pop            
            //   118: goto            161
            //   121: new             Ljava/lang/StringBuilder;
            //   124: dup            
            //   125: invokespecial   java/lang/StringBuilder.<init>:()V
            //   128: ldc             "State is "
            //   130: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   133: aload_3         /* eh */
            //   134: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   137: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   140: astore          4
            //   142: iconst_0       
            //   143: istore          5
            //   145: new             Ljava/lang/IllegalStateException;
            //   148: dup            
            //   149: aload           4
            //   151: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   154: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   157: checkcast       Ljava/lang/Throwable;
            //   160: athrow         
            //   161: return         
            //    StackMapTable: 00 07 FC 00 0F 07 00 4C 05 FC 00 10 07 00 04 0C 32 12 27
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final ArrayList<Throwable> allocateList() {
            return new ArrayList<Throwable>(4);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Finishing[cancelling=" + this.isCancelling() + ", completing=" + this.isCompleting() + ", rootCause=" + this.getRootCause() + ", exceptions=" + this.getExceptionsHolder() + ", list=" + this.getList() + ']';
        }
        
        @NotNull
        @Override
        public NodeList getList() {
            return this.list;
        }
        
        public Finishing(@NotNull final NodeList list, final boolean isCompleting, @Nullable final Throwable rootCause) {
            this.list = list;
            this._isCompleting = (isCompleting ? 1 : 0);
            this._rootCause = rootCause;
            this._exceptionsHolder = null;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$ChildCompletion;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "parent", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "state", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$Finishing;", "child", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", "", "cause", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class ChildCompletion extends JobNode<Job>
    {
        private final JobSupport parent;
        private final Finishing state;
        private final ChildHandleNode child;
        private final Object proposedUpdate;
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            this.parent.continueCompleting(this.state, this.child, this.proposedUpdate);
        }
        
        public ChildCompletion(@NotNull final JobSupport parent, @NotNull final Finishing state, @NotNull final ChildHandleNode child, @Nullable final Object proposedUpdate) {
            super(child.childJob);
            this.parent = parent;
            this.state = state;
            this.child = child;
            this.proposedUpdate = proposedUpdate;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "job", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", "", "parent", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "nameString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class AwaitContinuation<T> extends CancellableContinuationImpl<T>
    {
        private final JobSupport job;
        
        @NotNull
        @Override
        public Throwable getContinuationCancellationCause(@NotNull final Job parent) {
            final Object state = this.job.getState$kotlinx_coroutines_core();
            if (state instanceof Finishing) {
                final Throwable rootCause = ((Finishing)state).getRootCause();
                if (rootCause != null) {
                    final Throwable it = rootCause;
                    final int n = 0;
                    return it;
                }
            }
            if (state instanceof CompletedExceptionally) {
                return ((CompletedExceptionally)state).cause;
            }
            return parent.getCancellationException();
        }
        
        @NotNull
        @Override
        protected String nameString() {
            return "AwaitContinuation";
        }
        
        public AwaitContinuation(@NotNull final Continuation<? super T> delegate, @NotNull final JobSupport job) {
            super(delegate, 1);
            this.job = job;
        }
    }
}

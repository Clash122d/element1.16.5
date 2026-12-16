/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u001ae\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u001a\u00ba\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012:\u0010\u0006\u001a6\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001a\u00a0\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000124\u0010\u0006\u001a0\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001a\u001a\u0088\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000120\b\u0001\u0010\u0006\u001a*\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001c\u001a\u008a\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\"\u001a\u0082\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d\u00a2\u0006\u0002\b&H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010'\u001av\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d\u00a2\u0006\u0002\b&H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(\u001a\u00cd\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012M\b\u0001\u0010\u0006\u001aG\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0)\u00a2\u0006\u0002\b&\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010*\u001a\u00b3\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012G\b\u0001\u0010\u0006\u001aA\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017\u00a2\u0006\u0002\b&\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010+\u001a\u0099\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012A\b\u0001\u0010\u0006\u001a;\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019\u00a2\u0006\u0002\b&\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010,\u001a\u009d\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b\u00a2\u0006\u0002\b&\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010-\u001a\u0084\u0001\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d\u00a2\u0006\u0002\b&H\u0082\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b/\u0010'\u001as\u00100\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0082\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b1\u0010\n\u001a!\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u000503\"\u0004\b\u0000\u0010\u0003H\u0002\u00a2\u0006\u0002\b4\u001a\u008a\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b5\u0010\"\u001a\u009d\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e\u00a2\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b\u00a2\u0006\u0002\b&H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b6\u0010-\u001ah\u00107\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u00108\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u00069"}, d2={"combine", "Lkotlinx/coroutines/flow/Flow;", "R", "T", "flows", "", "transform", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "T1", "T2", "T3", "T4", "T5", "flow", "flow2", "flow3", "flow4", "flow5", "Lkotlin/Function6;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function5;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function4;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "combineTransform", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ExtensionFunctionType;", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function7;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function7;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "combineTransformUnsafe", "combineTransformUnsafe$FlowKt__ZipKt", "combineUnsafe", "combineUnsafe$FlowKt__ZipKt", "nullArrayFactory", "Lkotlin/Function0;", "nullArrayFactory$FlowKt__ZipKt", "flowCombine", "flowCombineTransform", "zip", "other", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ZipKt {
    @JvmName(name="flowCombine")
    @NotNull
    public static final <T1, T2, R> Flow<R> flowCombine(@NotNull Flow<? extends T1> $this$combine, @NotNull Flow<? extends T2> flow, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform2) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>($this$combine, flow, transform2){
            final /* synthetic */ Flow $this_combine$inlined;
            final /* synthetic */ Flow $flow$inlined;
            final /* synthetic */ Function3 $transform$inlined;
            {
                this.$this_combine$inlined = flow;
                this.$flow$inlined = flow2;
                this.$transform$inlined = function3;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Object object = CombineKt.combineInternal($receiver, new Flow[]{this.$this_combine$inlined, this.$flow$inlined}, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$unsafeFlow$1 this$0;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                v0 = this.this$0.$transform$inlined;
                                v1 = it[0];
                                v2 = it[1];
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.label = 1;
                                InlineMarker.mark(6);
                                v3 = v0.invoke(v1, v2, this);
                                InlineMarker.mark(7);
                                v4 = v3;
                                if (v3 == var2_2) {
                                    var6_8 = var2_2;
                                    return var6_8;
                                }
                                ** GOTO lbl29
                            }
                            case 1: {
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v4 = $result;
lbl29:
                                // 2 sources

                                var7_10 = v4;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v5 = var5_7.emit(var7_10, this);
                                if (v5 == var2_2) {
                                    var6_9 = var2_2;
                                    return var6_9;
                                }
                                ** GOTO lbl43
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v5 = $result;
lbl43:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T1, T2, R> Flow<R> combine(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.flowCombine(flow, flow2, transform2);
    }

    @JvmName(name="flowCombineTransform")
    @NotNull
    public static final <T1, T2, R> Flow<R> flowCombineTransform(@NotNull Flow<? extends T1> $this$combineTransform, @NotNull Flow<? extends T2> flow, @BuilderInference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{$this$combineTransform, flow};
        boolean $i$f$combineTransformUnsafe$FlowKt__ZipKt = false;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows$iv, null, transform2){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function4 $transform$inlined;
            {
                this.$flows = flowArray;
                this.$transform$inlined = function4;
                super(2, continuation);
            }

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1 this$0;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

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
                                        void continuation;
                                        void args;
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        Continuation continuation2 = this;
                                        Object[] objectArray = it;
                                        FlowCollector $receiver = $this$combineInternal;
                                        boolean bl = false;
                                        Function4 function4 = this.this$0.$transform$inlined;
                                        void v1 = args[0];
                                        void v2 = args[1];
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.L$2 = continuation;
                                        this.L$3 = args;
                                        this.L$4 = $receiver;
                                        this.label = 1;
                                        InlineMarker.mark(6);
                                        R r = function4.invoke($receiver, v1, v2, this);
                                        InlineMarker.mark(7);
                                        Object object2 = r;
                                        if (r != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        FlowCollector $receiver = (FlowCollector)this.L$4;
                                        Object[] args = (Object[])this.L$3;
                                        Continuation continuation = (Continuation)this.L$2;
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                function3.p$ = $this$create;
                                function3.p$0 = it;
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                                return function32;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector cfr_ignored_0 = (FlowCollector)value;
                function2.p$ = (FlowCollector)value;
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function22 = function2;
                return function22;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final <T1, T2, R> Flow<R> combineTransform(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @BuilderInference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2};
        boolean $i$f$combineTransformUnsafe$FlowKt__ZipKt = false;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows$iv, null, transform2){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function4 $transform$inlined;
            {
                this.$flows = flowArray;
                this.$transform$inlined = function4;
                super(2, continuation);
            }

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2 this$0;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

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
                                        void continuation;
                                        void args;
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        Continuation continuation2 = this;
                                        Object[] objectArray = it;
                                        FlowCollector $receiver = $this$combineInternal;
                                        boolean bl = false;
                                        Function4 function4 = this.this$0.$transform$inlined;
                                        void v1 = args[0];
                                        void v2 = args[1];
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.L$2 = continuation;
                                        this.L$3 = args;
                                        this.L$4 = $receiver;
                                        this.label = 1;
                                        InlineMarker.mark(6);
                                        R r = function4.invoke($receiver, v1, v2, this);
                                        InlineMarker.mark(7);
                                        Object object2 = r;
                                        if (r != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        FlowCollector $receiver = (FlowCollector)this.L$4;
                                        Object[] args = (Object[])this.L$3;
                                        Continuation continuation = (Continuation)this.L$2;
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                function3.p$ = $this$create;
                                function3.p$0 = it;
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                                return function32;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector cfr_ignored_0 = (FlowCollector)value;
                function2.p$ = (FlowCollector)value;
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function22 = function2;
                return function22;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final <T1, T2, T3, R> Flow<R> combine(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @BuilderInference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3};
        boolean $i$f$combineUnsafe$FlowKt__ZipKt = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>(flows$iv, transform2){
            final /* synthetic */ Flow[] $flows$inlined;
            final /* synthetic */ Function4 $transform$inlined$1;
            {
                this.$flows$inlined = flowArray;
                this.$transform$inlined$1 = function4;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Object object = CombineKt.combineInternal($receiver, this.$flows$inlined, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 this$0;
                    Object L$3;
                    Object L$4;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                var6_8 = this;
                                args = it;
                                $i$a$-combineUnsafe-FlowKt__ZipKt$combine$2 = false;
                                v0 = this.this$0.$transform$inlined$1;
                                v1 = args[0];
                                v2 = args[1];
                                v3 = args[2];
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.L$3 = continuation;
                                this.L$4 = args;
                                this.label = 1;
                                InlineMarker.mark(6);
                                v4 = v0.invoke(v1, v2, v3, this);
                                InlineMarker.mark(7);
                                v5 = v4;
                                if (v4 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl36
                            }
                            case 1: {
                                args = (Object[])this.L$4;
                                continuation = (Continuation)this.L$3;
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v5 = $result;
lbl36:
                                // 2 sources

                                var7_9 = v5;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v6 = var5_7.emit(var7_9, this);
                                if (v6 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl49
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v6 = $result;
lbl49:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, R> Flow<R> combineTransform(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @BuilderInference @NotNull Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3};
        boolean $i$f$combineTransformUnsafe$FlowKt__ZipKt = false;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows$iv, null, transform2){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function5 $transform$inlined;
            {
                this.$flows = flowArray;
                this.$transform$inlined = function5;
                super(2, continuation);
            }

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3 this$0;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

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
                                        void continuation;
                                        void args;
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        Continuation continuation2 = this;
                                        Object[] objectArray = it;
                                        FlowCollector $receiver = $this$combineInternal;
                                        boolean bl = false;
                                        Function5 function5 = this.this$0.$transform$inlined;
                                        void v1 = args[0];
                                        void v2 = args[1];
                                        void v3 = args[2];
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.L$2 = continuation;
                                        this.L$3 = args;
                                        this.L$4 = $receiver;
                                        this.label = 1;
                                        InlineMarker.mark(6);
                                        R r = function5.invoke($receiver, v1, v2, v3, this);
                                        InlineMarker.mark(7);
                                        Object object2 = r;
                                        if (r != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        FlowCollector $receiver = (FlowCollector)this.L$4;
                                        Object[] args = (Object[])this.L$3;
                                        Continuation continuation = (Continuation)this.L$2;
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                function3.p$ = $this$create;
                                function3.p$0 = it;
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                                return function32;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector cfr_ignored_0 = (FlowCollector)value;
                function2.p$ = (FlowCollector)value;
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function22 = function2;
                return function22;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> Flow<R> combine(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3, flow4};
        boolean $i$f$combine = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>(flows$iv, transform2){
            final /* synthetic */ Flow[] $flows$inlined;
            final /* synthetic */ Function5 $transform$inlined$1;
            {
                this.$flows$inlined = flowArray;
                this.$transform$inlined$1 = function5;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Object object = CombineKt.combineInternal($receiver, this.$flows$inlined, (Function0<T[]>)new Function0<Object[]>(this){
                    final /* synthetic */ combine$$inlined$combine$1 this$0;
                    {
                        this.this$0 = var1_1;
                        super(0);
                    }

                    @Nullable
                    public final Object[] invoke() {
                        return new Object[this.this$0.$flows$inlined.length];
                    }
                }, (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$combine$1 this$0;
                    Object L$3;
                    Object L$4;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                var6_8 = this;
                                args = it;
                                $i$a$-combine-FlowKt__ZipKt$combine$3 = false;
                                v0 = this.this$0.$transform$inlined$1;
                                v1 = args[0];
                                v2 = args[1];
                                v3 = args[2];
                                v4 = args[3];
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.L$3 = continuation;
                                this.L$4 = args;
                                this.label = 1;
                                InlineMarker.mark(6);
                                v5 = v0.invoke(v1, v2, v3, v4, this);
                                InlineMarker.mark(7);
                                v6 = v5;
                                if (v5 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl37
                            }
                            case 1: {
                                args = (Object[])this.L$4;
                                continuation = (Continuation)this.L$3;
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v6 = $result;
lbl37:
                                // 2 sources

                                var7_9 = v6;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v7 = var5_7.emit(var7_9, this);
                                if (v7 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl50
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v7 = $result;
lbl50:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> Flow<R> combineTransform(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @BuilderInference @NotNull Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3, flow4};
        boolean $i$f$combineTransformUnsafe$FlowKt__ZipKt = false;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows$iv, null, transform2){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function6 $transform$inlined;
            {
                this.$flows = flowArray;
                this.$transform$inlined = function6;
                super(2, continuation);
            }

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4 this$0;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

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
                                        void continuation;
                                        void args;
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        Continuation continuation2 = this;
                                        Object[] objectArray = it;
                                        FlowCollector $receiver = $this$combineInternal;
                                        boolean bl = false;
                                        Function6 function6 = this.this$0.$transform$inlined;
                                        void v1 = args[0];
                                        void v2 = args[1];
                                        void v3 = args[2];
                                        void v4 = args[3];
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.L$2 = continuation;
                                        this.L$3 = args;
                                        this.L$4 = $receiver;
                                        this.label = 1;
                                        InlineMarker.mark(6);
                                        R r = function6.invoke($receiver, v1, v2, v3, v4, this);
                                        InlineMarker.mark(7);
                                        Object object2 = r;
                                        if (r != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        FlowCollector $receiver = (FlowCollector)this.L$4;
                                        Object[] args = (Object[])this.L$3;
                                        Continuation continuation = (Continuation)this.L$2;
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                function3.p$ = $this$create;
                                function3.p$0 = it;
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                                return function32;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector cfr_ignored_0 = (FlowCollector)value;
                function2.p$ = (FlowCollector)value;
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function22 = function2;
                return function22;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combine(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Flow<? extends T5> flow5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3, flow4, flow5};
        boolean $i$f$combineUnsafe$FlowKt__ZipKt = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>(flows$iv, transform2){
            final /* synthetic */ Flow[] $flows$inlined;
            final /* synthetic */ Function6 $transform$inlined$1;
            {
                this.$flows$inlined = flowArray;
                this.$transform$inlined$1 = function6;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Object object = CombineKt.combineInternal($receiver, this.$flows$inlined, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$combineUnsafe$FlowKt__ZipKt$2 this$0;
                    Object L$3;
                    Object L$4;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                var6_8 = this;
                                args = it;
                                $i$a$-combineUnsafe-FlowKt__ZipKt$combine$4 = false;
                                v0 = this.this$0.$transform$inlined$1;
                                v1 = args[0];
                                v2 = args[1];
                                v3 = args[2];
                                v4 = args[3];
                                v5 = args[4];
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.L$3 = continuation;
                                this.L$4 = args;
                                this.label = 1;
                                InlineMarker.mark(6);
                                v6 = v0.invoke(v1, v2, v3, v4, v5, this);
                                InlineMarker.mark(7);
                                v7 = v6;
                                if (v6 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl38
                            }
                            case 1: {
                                args = (Object[])this.L$4;
                                continuation = (Continuation)this.L$3;
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v7 = $result;
lbl38:
                                // 2 sources

                                var7_9 = v7;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v8 = var5_7.emit(var7_9, this);
                                if (v8 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl51
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v8 = $result;
lbl51:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combineTransform(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Flow<? extends T5> flow5, @BuilderInference @NotNull Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Flow[] flows$iv = new Flow[]{flow, flow2, flow3, flow4, flow5};
        boolean $i$f$combineTransformUnsafe$FlowKt__ZipKt = false;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows$iv, null, transform2){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function7 $transform$inlined;
            {
                this.$flows = flowArray;
                this.$transform$inlined = function7;
                super(2, continuation);
            }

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5 this$0;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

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
                                        void continuation;
                                        void args;
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        Continuation continuation2 = this;
                                        Object[] objectArray = it;
                                        FlowCollector $receiver = $this$combineInternal;
                                        boolean bl = false;
                                        Function7 function7 = this.this$0.$transform$inlined;
                                        void v1 = args[0];
                                        void v2 = args[1];
                                        void v3 = args[2];
                                        void v4 = args[3];
                                        void v5 = args[4];
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.L$2 = continuation;
                                        this.L$3 = args;
                                        this.L$4 = $receiver;
                                        this.label = 1;
                                        InlineMarker.mark(6);
                                        R r = function7.invoke($receiver, v1, v2, v3, v4, v5, this);
                                        InlineMarker.mark(7);
                                        Object object2 = r;
                                        if (r != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        FlowCollector $receiver = (FlowCollector)this.L$4;
                                        Object[] args = (Object[])this.L$3;
                                        Continuation continuation = (Continuation)this.L$2;
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                function3.p$ = $this$create;
                                function3.p$0 = it;
                                Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> function32 = function3;
                                return function32;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector cfr_ignored_0 = (FlowCollector)value;
                function2.p$ = (FlowCollector)value;
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function22 = function2;
                return function22;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ <T, R> Flow<R> combine(@NotNull Flow<? extends T>[] flows, @NotNull Function2<? super T[], ? super Continuation<? super R>, ? extends Object> transform2) {
        int $i$f$combine = 0;
        boolean $i$f$unsafeFlow = false;
        Intrinsics.needClassReification();
        return new Flow<R>(flows, transform2){
            final /* synthetic */ Flow[] $flows$inlined;
            final /* synthetic */ Function2 $transform$inlined;
            {
                this.$flows$inlined = flowArray;
                this.$transform$inlined = function2;
            }

            @Nullable
            public Object collect(@NotNull FlowCollector collector2, @NotNull Continuation $completion) {
                Continuation continuation = $completion;
                FlowCollector $receiver = collector2;
                boolean bl = false;
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                Object object = CombineKt.combineInternal($receiver, this.$flows$inlined, new Function0<T[]>(this){
                    final /* synthetic */ combine$$inlined$unsafeFlow$3 this$0;
                    {
                        this.this$0 = var1_1;
                        super(0);
                    }

                    @Nullable
                    public final T[] invoke() {
                        int n = this.this$0.$flows$inlined.length;
                        Intrinsics.reifiedOperationMarker(0, "T?");
                        return new Object[n];
                    }
                }, (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$unsafeFlow$3 this$0;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.label = 1;
                                v0 = this.this$0.$transform$inlined.invoke(it, this);
                                if (v0 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl22
                            }
                            case 1: {
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl22:
                                // 2 sources

                                var6_8 = v0;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v1 = var5_7.emit(var6_8, this);
                                if (v1 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl35
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl35:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @Nullable
                    public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                        FlowCollector $this$combineInternal = this.p$;
                        Object[] it = this.p$0;
                        FlowCollector flowCollector = $this$combineInternal;
                        R r = this.this$0.$transform$inlined.invoke(it, this);
                        InlineMarker.mark(0);
                        flowCollector.emit(r, this);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                        return Unit.INSTANCE;
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect$$forInline(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                void collector2;
                InlineMarker.mark(4);
                new ContinuationImpl(this, continuation){
                    /* synthetic */ Object result;
                    int label;
                    final /* synthetic */ combine$$inlined$unsafeFlow$3 this$0;
                    {
                        this.this$0 = var1_1;
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.collect((FlowCollector)null, (Continuation)this);
                    }
                };
                InlineMarker.mark(5);
                Continuation continuation2 = continuation;
                void $receiver = collector2;
                boolean bl = false;
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                Function0 function0 = new /* invalid duplicate definition of identical inner class */;
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($receiver, this.$flows$inlined, function0, function3, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final /* synthetic */ <T, R> Flow<R> combineTransform(@NotNull Flow<? extends T>[] flows, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> transform2) {
        int $i$f$combineTransform = 0;
        Intrinsics.needClassReification();
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows, transform2, null){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function3 $transform;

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
                        FlowCollector $this$flow = this.p$;
                        Intrinsics.needClassReification();
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, new Function0<T[]>(this){
                            final /* synthetic */ combineTransform.6 this$0;

                            @Nullable
                            public final T[] invoke() {
                                int n = this.this$0.$flows.length;
                                Intrinsics.reifiedOperationMarker(0, "T?");
                                return new Object[n];
                            }
                            {
                                this.this$0 = var1_1;
                                super(0);
                            }
                        }, (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform.6 this$0;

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
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.label = 1;
                                        Object object2 = this.this$0.$transform.invoke($this$combineInternal, it, this);
                                        if (object2 != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @Nullable
                            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                                FlowCollector $this$combineInternal = this.p$;
                                Object[] it = this.p$0;
                                this.this$0.$transform.invoke($this$combineInternal, it, this);
                                return Unit.INSTANCE;
                            }
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                FlowCollector<R> flowCollector = function3.p$ = $this$create;
                                function3.p$0 = it;
                                Object[] objectArray = function3.p$0;
                                return function3;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Nullable
            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                FlowCollector $this$flow = this.p$;
                Intrinsics.needClassReification();
                Function0 function0 = new /* invalid duplicate definition of identical inner class */;
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($this$flow, this.$flows, function0, function3, this);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
            {
                this.$flows = flowArray;
                this.$transform = function3;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector flowCollector = function2.p$ = (FlowCollector)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    private static final /* synthetic */ <T, R> Flow<R> combineUnsafe$FlowKt__ZipKt(Flow<? extends T>[] flows, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> transform2) {
        int $i$f$combineUnsafe$FlowKt__ZipKt = 0;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>(flows, transform2){
            final /* synthetic */ Flow[] $flows$inlined;
            final /* synthetic */ Function2 $transform$inlined;
            {
                this.$flows$inlined = flowArray;
                this.$transform$inlined = function2;
            }

            @Nullable
            public Object collect(@NotNull FlowCollector collector2, @NotNull Continuation $completion) {
                Continuation continuation = $completion;
                FlowCollector $receiver = collector2;
                boolean bl = false;
                Object object = CombineKt.combineInternal($receiver, this.$flows$inlined, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combineUnsafe$$inlined$unsafeFlow$3 this$0;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.label = 1;
                                v0 = this.this$0.$transform$inlined.invoke(it, this);
                                if (v0 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl22
                            }
                            case 1: {
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl22:
                                // 2 sources

                                var6_8 = v0;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v1 = var5_7.emit(var6_8, this);
                                if (v1 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl35
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl35:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @Nullable
                    public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                        FlowCollector $this$combineInternal = this.p$;
                        Object[] it = this.p$0;
                        FlowCollector flowCollector = $this$combineInternal;
                        R r = this.this$0.$transform$inlined.invoke(it, this);
                        InlineMarker.mark(0);
                        flowCollector.emit(r, this);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                        return Unit.INSTANCE;
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect$$forInline(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                void collector2;
                InlineMarker.mark(4);
                new ContinuationImpl(this, continuation){
                    /* synthetic */ Object result;
                    int label;
                    final /* synthetic */ combineUnsafe$$inlined$unsafeFlow$3 this$0;
                    {
                        this.this$0 = var1_1;
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.collect((FlowCollector)null, (Continuation)this);
                    }
                };
                InlineMarker.mark(5);
                Continuation continuation2 = continuation;
                void $receiver = collector2;
                boolean bl = false;
                Function0 function0 = FlowKt__ZipKt.access$nullArrayFactory();
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($receiver, this.$flows$inlined, function0, function3, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        };
    }

    private static final /* synthetic */ <T, R> Flow<R> combineTransformUnsafe$FlowKt__ZipKt(Flow<? extends T>[] flows, @BuilderInference Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> transform2) {
        int $i$f$combineTransformUnsafe$FlowKt__ZipKt = 0;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flows, transform2, null){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flows;
            final /* synthetic */ Function3 $transform;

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
                        FlowCollector $this$flow = this.p$;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransformUnsafe.1 this$0;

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
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.label = 1;
                                        Object object2 = this.this$0.$transform.invoke($this$combineInternal, it, this);
                                        if (object2 != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @Nullable
                            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                                FlowCollector $this$combineInternal = this.p$;
                                Object[] it = this.p$0;
                                this.this$0.$transform.invoke($this$combineInternal, it, this);
                                return Unit.INSTANCE;
                            }
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                FlowCollector<R> flowCollector = function3.p$ = $this$create;
                                function3.p$0 = it;
                                Object[] objectArray = function3.p$0;
                                return function3;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Nullable
            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                FlowCollector $this$flow = this.p$;
                Function0 function0 = FlowKt__ZipKt.access$nullArrayFactory();
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($this$flow, this.$flows, function0, function3, this);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
            {
                this.$flows = flowArray;
                this.$transform = function3;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector flowCollector = function2.p$ = (FlowCollector)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    private static final <T> Function0<T[]> nullArrayFactory$FlowKt__ZipKt() {
        return nullArrayFactory.1.INSTANCE;
    }

    @NotNull
    public static final /* synthetic */ <T, R> Flow<R> combine(@NotNull Iterable<? extends Flow<? extends T>> flows, @NotNull Function2<? super T[], ? super Continuation<? super R>, ? extends Object> transform2) {
        int $i$f$combine = 0;
        Collection $this$toTypedArray$iv = CollectionsKt.toList(flows);
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        Flow[] flowArray = thisCollection$iv.toArray(new Flow[0]);
        if (flowArray == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Flow[] flowArray2 = flowArray;
        boolean $i$f$unsafeFlow = false;
        Intrinsics.needClassReification();
        return new Flow<R>(flowArray2, transform2){
            final /* synthetic */ Flow[] $flowArray$inlined;
            final /* synthetic */ Function2 $transform$inlined;
            {
                this.$flowArray$inlined = flowArray;
                this.$transform$inlined = function2;
            }

            @Nullable
            public Object collect(@NotNull FlowCollector collector2, @NotNull Continuation $completion) {
                Continuation continuation = $completion;
                FlowCollector $receiver = collector2;
                boolean bl = false;
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                Object object = CombineKt.combineInternal($receiver, this.$flowArray$inlined, new Function0<T[]>(this){
                    final /* synthetic */ combine$$inlined$unsafeFlow$4 this$0;
                    {
                        this.this$0 = var1_1;
                        super(0);
                    }

                    @Nullable
                    public final T[] invoke() {
                        int n = this.this$0.$flowArray$inlined.length;
                        Intrinsics.reifiedOperationMarker(0, "T?");
                        return new Object[n];
                    }
                }, (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(null, this){
                    private FlowCollector p$;
                    private Object[] p$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ combine$$inlined$unsafeFlow$4 this$0;
                    {
                        this.this$0 = var2_2;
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
                                $this$combineInternal = this.p$;
                                it = this.p$0;
                                var5_7 = $this$combineInternal;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.L$2 = var5_7;
                                this.label = 1;
                                v0 = this.this$0.$transform$inlined.invoke(it, this);
                                if (v0 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl22
                            }
                            case 1: {
                                var5_7 = (FlowCollector)this.L$2;
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl22:
                                // 2 sources

                                var6_8 = v0;
                                this.L$0 = $this$combineInternal;
                                this.L$1 = it;
                                this.label = 2;
                                v1 = var5_7.emit(var6_8, this);
                                if (v1 == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl35
                            }
                            case 2: {
                                it = (Object[])this.L$1;
                                $this$combineInternal = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl35:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @Nullable
                    public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                        FlowCollector $this$combineInternal = this.p$;
                        Object[] it = this.p$0;
                        FlowCollector flowCollector = $this$combineInternal;
                        R r = this.this$0.$transform$inlined.invoke(it, this);
                        InlineMarker.mark(0);
                        flowCollector.emit(r, this);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                        return Unit.INSTANCE;
                    }

                    @NotNull
                    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                        function3.p$ = $this$create;
                        function3.p$0 = it;
                        Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function32 = function3;
                        return function32;
                    }

                    public final Object invoke(Object object, Object object2, Object object3) {
                        return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                    }
                }, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect$$forInline(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                void collector2;
                InlineMarker.mark(4);
                new ContinuationImpl(this, continuation){
                    /* synthetic */ Object result;
                    int label;
                    final /* synthetic */ combine$$inlined$unsafeFlow$4 this$0;
                    {
                        this.this$0 = var1_1;
                        super(continuation);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.collect((FlowCollector)null, (Continuation)this);
                    }
                };
                InlineMarker.mark(5);
                Continuation continuation2 = continuation;
                void $receiver = collector2;
                boolean bl = false;
                Intrinsics.needClassReification();
                Intrinsics.needClassReification();
                Function0 function0 = new /* invalid duplicate definition of identical inner class */;
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($receiver, this.$flowArray$inlined, function0, function3, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final /* synthetic */ <T, R> Flow<R> combineTransform(@NotNull Iterable<? extends Flow<? extends T>> flows, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> transform2) {
        int $i$f$combineTransform = 0;
        Collection $this$toTypedArray$iv = CollectionsKt.toList(flows);
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        Flow[] flowArray = thisCollection$iv.toArray(new Flow[0]);
        if (flowArray == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Flow[] flowArray2 = flowArray;
        Intrinsics.needClassReification();
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(flowArray2, transform2, null){
            private FlowCollector p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow[] $flowArray;
            final /* synthetic */ Function3 $transform;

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
                        FlowCollector $this$flow = this.p$;
                        Intrinsics.needClassReification();
                        this.L$0 = $this$flow;
                        this.label = 1;
                        Object object2 = CombineKt.combineInternal($this$flow, this.$flowArray, new Function0<T[]>(this){
                            final /* synthetic */ combineTransform.7 this$0;

                            @Nullable
                            public final T[] invoke() {
                                int n = this.this$0.$flowArray.length;
                                Intrinsics.reifiedOperationMarker(0, "T?");
                                return new Object[n];
                            }
                            {
                                this.this$0 = var1_1;
                                super(0);
                            }
                        }, (Function3)new Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object>(this, null){
                            private FlowCollector p$;
                            private Object[] p$0;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ combineTransform.7 this$0;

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
                                        FlowCollector $this$combineInternal = this.p$;
                                        Object[] it = this.p$0;
                                        this.L$0 = $this$combineInternal;
                                        this.L$1 = it;
                                        this.label = 1;
                                        Object object2 = this.this$0.$transform.invoke($this$combineInternal, it, this);
                                        if (object2 != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        Object[] it = (Object[])this.L$1;
                                        FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            @Nullable
                            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                                FlowCollector $this$combineInternal = this.p$;
                                Object[] it = this.p$0;
                                this.this$0.$transform.invoke($this$combineInternal, it, this);
                                return Unit.INSTANCE;
                            }
                            {
                                this.this$0 = var1_1;
                                super(3, continuation);
                            }

                            @NotNull
                            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, @NotNull T[] it, @NotNull Continuation<? super Unit> continuation) {
                                Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                                FlowCollector<R> flowCollector = function3.p$ = $this$create;
                                function3.p$0 = it;
                                Object[] objectArray = function3.p$0;
                                return function3;
                            }

                            public final Object invoke(Object object, Object object2, Object object3) {
                                return (this.create((FlowCollector)object, (Object[])object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Nullable
            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                FlowCollector $this$flow = this.p$;
                Intrinsics.needClassReification();
                Function0 function0 = new /* invalid duplicate definition of identical inner class */;
                Function3 function3 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                CombineKt.combineInternal($this$flow, this.$flowArray, function0, function3, this);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
            {
                this.$flowArray = flowArray;
                this.$transform = function3;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector flowCollector = function2.p$ = (FlowCollector)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final <T1, T2, R> Flow<R> zip(@NotNull Flow<? extends T1> $this$zip, @NotNull Flow<? extends T2> other, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform2) {
        return CombineKt.zipImpl($this$zip, other, transform2);
    }

    public static final /* synthetic */ Function0 access$nullArrayFactory() {
        return FlowKt__ZipKt.nullArrayFactory$FlowKt__ZipKt();
    }
}


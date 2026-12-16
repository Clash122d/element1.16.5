// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JC\u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\rH\u0087\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010J\\\u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\n2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0012¢\u0006\u0002\b\u00132\u0006\u0010\u0014\u001a\u0002H\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\rH\u0087\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;", "", "(Ljava/lang/String;I)V", "isLazy", "", "isLazy$annotations", "()V", "()Z", "invoke", "", "T", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "completion", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "DEFAULT", "LAZY", "ATOMIC", "UNDISPATCHED", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public enum CoroutineStart
{
    DEFAULT, 
    LAZY, 
    @ExperimentalCoroutinesApi
    ATOMIC, 
    @ExperimentalCoroutinesApi
    UNDISPATCHED;
    
    @InternalCoroutinesApi
    public final <T> void invoke(@NotNull final Function1<? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> completion) {
        switch (CoroutineStart$WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                CancellableKt.startCoroutineCancellable((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)completion);
                break;
            }
            case 2: {
                ContinuationKt.startCoroutine((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)completion);
                break;
            }
            case 3: {
                UndispatchedKt.startCoroutineUndispatched((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)completion);
                break;
            }
            case 4: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    @InternalCoroutinesApi
    public final <R, T> void invoke(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block, final R receiver, @NotNull final Continuation<? super T> completion) {
        switch (CoroutineStart$WhenMappings.$EnumSwitchMapping$1[this.ordinal()]) {
            case 1: {
                CancellableKt.startCoroutineCancellable$default(block, receiver, completion, null, 4, null);
                break;
            }
            case 2: {
                ContinuationKt.startCoroutine((Function2<? super R, ? super Continuation<? super Object>, ?>)block, receiver, (Continuation<? super Object>)completion);
                break;
            }
            case 3: {
                UndispatchedKt.startCoroutineUndispatched((Function2<? super R, ? super Continuation<? super Object>, ?>)block, receiver, (Continuation<? super Object>)completion);
                break;
            }
            case 4: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    public final boolean isLazy() {
        return this == CoroutineStart.LAZY;
    }
}

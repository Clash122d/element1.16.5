// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.FunctionBase;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/RestrictedSuspendLambda;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/RestrictedContinuationImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/FunctionBase;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/SuspendFunction;", "arity", "", "(I)V", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(ILkotlin/coroutines/Continuation;)V", "getArity", "()I", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SinceKotlin(version = "1.3")
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements FunctionBase<Object>, SuspendFunction
{
    private final int arity;
    
    public RestrictedSuspendLambda(final int arity, @Nullable final Continuation<Object> completion) {
        super(completion);
        this.arity = arity;
    }
    
    @Override
    public int getArity() {
        return this.arity;
    }
    
    public RestrictedSuspendLambda(final int arity) {
        this(arity, null);
    }
    
    @NotNull
    @Override
    public String toString() {
        String s;
        if (this.getCompletion() == null) {
            Intrinsics.checkNotNullExpressionValue(s = Reflection.renderLambdaToString(this), "renderLambdaToString(...)");
        }
        else {
            s = super.toString();
        }
        return s;
    }
}

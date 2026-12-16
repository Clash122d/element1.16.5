// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.lang.reflect.Member;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.reflect.Method;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002\u0017\u0018B\u001f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0004¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0019\u001a¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "Ljava/lang/reflect/Method;", "unboxMethod", "parameterTypes", "", "Ljava/lang/reflect/Type;", "<init>", "(Ljava/lang/reflect/Method;Ljava/util/List;)V", "getParameterTypes", "()Ljava/util/List;", "member", "getMember", "()Ljava/lang/reflect/Method;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "callMethod", "", "instance", "args", "", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "Unbound", "Bound", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Bound;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
public abstract class InternalUnderlyingValOfInlineClass implements Caller<Method>
{
    @NotNull
    private final Method unboxMethod;
    @NotNull
    private final List<Type> parameterTypes;
    @NotNull
    private final Type returnType;
    
    private InternalUnderlyingValOfInlineClass(final Method unboxMethod, final List<? extends Type> parameterTypes) {
        this.unboxMethod = unboxMethod;
        this.parameterTypes = (List<Type>)parameterTypes;
        final Class<?> returnType = this.unboxMethod.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        this.returnType = returnType;
    }
    
    @NotNull
    @Override
    public final List<Type> getParameterTypes() {
        return this.parameterTypes;
    }
    
    @Nullable
    @Override
    public final Method getMember() {
        return null;
    }
    
    @NotNull
    @Override
    public final Type getReturnType() {
        return this.returnType;
    }
    
    @Nullable
    protected final Object callMethod(@Nullable final Object instance, @NotNull final Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.unboxMethod.invoke(instance, Arrays.copyOf(args, args.length));
    }
    
    public void checkArguments(@NotNull final Object[] args) {
        DefaultImpls.checkArguments((Caller<? extends Member>)this, args);
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "unboxMethod", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nInternalUnderlyingValOfInlineClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,45:1\n254#2:46\n*S KotlinDebug\n*F\n+ 1 InternalUnderlyingValOfInlineClass.kt\nkotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Unbound\n*L\n31#1:46\n*E\n" })
    public static final class Unbound extends InternalUnderlyingValOfInlineClass
    {
        public Unbound(@NotNull final Method unboxMethod) {
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
            super(unboxMethod, CollectionsKt__CollectionsJVMKt.listOf(unboxMethod.getDeclaringClass()), null);
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            final Object instance = args[0];
            final CallerImpl.Companion companion = CallerImpl.Companion;
            final Object[] $this$dropFirst$iv = args;
            final int $i$f$dropFirst = 0;
            return this.callMethod(instance, ($this$dropFirst$iv.length <= 1) ? new Object[0] : ArraysKt___ArraysJvmKt.copyOfRange($this$dropFirst$iv, 1, $this$dropFirst$iv.length));
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass$Bound;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/InternalUnderlyingValOfInlineClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/BoundCaller;", "unboxMethod", "Ljava/lang/reflect/Method;", "boundReceiver", "", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
    public static final class Bound extends InternalUnderlyingValOfInlineClass implements BoundCaller
    {
        @Nullable
        private final Object boundReceiver;
        
        public Bound(@NotNull final Method unboxMethod, @Nullable final Object boundReceiver) {
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
            super(unboxMethod, CollectionsKt__CollectionsKt.emptyList(), null);
            this.boundReceiver = boundReceiver;
        }
        
        @Nullable
        @Override
        public Object call(@NotNull final Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.checkArguments(args);
            return this.callMethod(this.boundReceiver, args);
        }
    }
}

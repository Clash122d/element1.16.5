// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

public final class FunctionsKt
{
    @NotNull
    private static final Function1<Object, Object> IDENTITY;
    @NotNull
    private static final Function1<Object, Boolean> ALWAYS_TRUE;
    @NotNull
    private static final Function1<Object, Object> ALWAYS_NULL;
    @NotNull
    private static final Function1<Object, Unit> DO_NOTHING;
    @NotNull
    private static final Function2<Object, Object, Unit> DO_NOTHING_2;
    @NotNull
    private static final Function3<Object, Object, Object, Unit> DO_NOTHING_3;
    
    @NotNull
    public static final <T> Function1<T, Boolean> alwaysTrue() {
        return (Function1<T, Boolean>)FunctionsKt.ALWAYS_TRUE;
    }
    
    @NotNull
    public static final Function3<Object, Object, Object, Unit> getDO_NOTHING_3() {
        return FunctionsKt.DO_NOTHING_3;
    }
    
    private static final Object IDENTITY$lambda$0(final Object it) {
        return it;
    }
    
    private static final boolean ALWAYS_TRUE$lambda$1(final Object it) {
        return true;
    }
    
    private static final Unit DO_NOTHING$lambda$2(final Object it) {
        return Unit.INSTANCE;
    }
    
    private static final Unit DO_NOTHING_2$lambda$3(final Object o, final Object o2) {
        return Unit.INSTANCE;
    }
    
    private static final Unit DO_NOTHING_3$lambda$4(final Object o, final Object o2, final Object o3) {
        return Unit.INSTANCE;
    }
    
    static {
        IDENTITY = FunctionsKt$$Lambda$3.INSTANCE;
        ALWAYS_TRUE = FunctionsKt$$Lambda$4.INSTANCE;
        ALWAYS_NULL = (Function1)FunctionsKt$ALWAYS_NULL.FunctionsKt$ALWAYS_NULL$1.INSTANCE;
        DO_NOTHING = FunctionsKt$$Lambda$5.INSTANCE;
        DO_NOTHING_2 = FunctionsKt$$Lambda$6.INSTANCE;
        DO_NOTHING_3 = FunctionsKt$$Lambda$7.INSTANCE;
    }
}

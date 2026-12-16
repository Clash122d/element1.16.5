// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\naddToStdlib.kt\nKotlin\n*S Kotlin\n*F\n+ 1 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n20#1,2:383\n289#1,16:389\n327#1,13:405\n3829#2:385\n4344#2,2:386\n1#3:388\n*S KotlinDebug\n*F\n+ 1 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n66#1:383,2\n281#1:389,16\n343#1:405,13\n132#1:385\n132#1:386,2\n*E\n" })
public final class AddToStdlibKt
{
    @NotNull
    private static final ConcurrentHashMap<Function0<?>, Object> constantMap;
    
    @NotNull
    public static final Void shouldNotBeCalled(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw new IllegalStateException(message.toString());
    }
    
    static {
        constantMap = new ConcurrentHashMap<Function0<?>, Object>();
    }
}

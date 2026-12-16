// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils.addToStdlib;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\naddToStdlib.kt\nKotlin\n*S Kotlin\n*F\n+ 1 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n21#1,2:398\n290#1,16:404\n328#1,13:420\n3829#2:400\n4344#2,2:401\n1#3:403\n*S KotlinDebug\n*F\n+ 1 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n67#1:398,2\n282#1:404,16\n344#1:420,13\n133#1:400\n133#1:401,2\n*E\n" })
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

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm;

import org.jetbrains.annotations.Nullable;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.EmptyContainerForLocal;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import kotlin.Function;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¨\u0006\u0004" }, d2 = { "reflect", "Lkotlin/reflect/KFunction;", "R", "Lkotlin/Function;", "kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nreflectLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectLambda.kt\nkotlin/reflect/jvm/ReflectLambdaKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n" })
public final class ReflectLambdaKt
{
    @ExperimentalReflectionOnLambdas
    @Nullable
    public static final <R> KFunction<R> reflect(@NotNull final Function<? extends R> $this$reflect) {
        Intrinsics.checkNotNullParameter($this$reflect, "<this>");
        final Metadata metadata = $this$reflect.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        final Metadata annotation = metadata;
        final String[] p0 = annotation.d1();
        final int n = 0;
        final String[] array = (String[])((p0.length != 0) ? p0 : null);
        if (array == null) {
            return null;
        }
        final String[] data = array;
        final Pair<JvmNameResolver, ProtoBuf.Function> functionData = JvmProtoBufUtil.readFunctionDataFrom(data, annotation.d2());
        final JvmNameResolver nameResolver = functionData.component1();
        final ProtoBuf.Function proto = functionData.component2();
        final JvmMetadataVersion metadataVersion = new JvmMetadataVersion(annotation.mv(), (annotation.xi() & 0x8) != 0x0);
        final Class<? extends Function> class1 = $this$reflect.getClass();
        final MessageLite proto2 = proto;
        final NameResolver nameResolver2 = nameResolver;
        final ProtoBuf.TypeTable typeTable = proto.getTypeTable();
        Intrinsics.checkNotNullExpressionValue(typeTable, "getTypeTable(...)");
        final SimpleFunctionDescriptor descriptor = (SimpleFunctionDescriptor)UtilKt.deserializeToDescriptor((Class<?>)class1, proto2, nameResolver2, new TypeTable(typeTable), (BinaryVersion)metadataVersion, (Function2<? super MemberDeserializer, ? super MessageLite, ? extends CallableDescriptor>)ReflectLambdaKt$reflect$descriptor.ReflectLambdaKt$reflect$descriptor$1.INSTANCE);
        return (KFunction<R>)new KFunctionImpl(EmptyContainerForLocal.INSTANCE, descriptor);
    }
}

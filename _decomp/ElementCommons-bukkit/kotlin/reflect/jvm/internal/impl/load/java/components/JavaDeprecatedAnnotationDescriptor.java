// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;

public final class JavaDeprecatedAnnotationDescriptor extends JavaAnnotationDescriptor
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final NotNullLazyValue allValueArguments$delegate;
    
    public JavaDeprecatedAnnotationDescriptor(@Nullable final JavaAnnotation annotation, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super(c, annotation, StandardNames.FqNames.deprecated);
        this.allValueArguments$delegate = c.getStorageManager().createLazyValue((Function0<?>)JavaDeprecatedAnnotationDescriptor$$Lambda$0.INSTANCE);
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, ConstantValue<?>>>)this.allValueArguments$delegate, (Object)this, (KProperty<?>)JavaDeprecatedAnnotationDescriptor.$$delegatedProperties[0]);
    }
    
    private static final Map allValueArguments_delegate$lambda$0() {
        return MapsKt__MapsJVMKt.mapOf((Pair<?, ?>)TuplesKt.to(JavaAnnotationMapper.INSTANCE.getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm(), new StringValue("Deprecated in Java")));
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(JavaDeprecatedAnnotationDescriptor.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0)) };
    }
}

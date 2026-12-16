// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nClassicBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassicBuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/ClassicBuiltinSpecialProperties\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1#2:37\n1755#3,3:38\n*S KotlinDebug\n*F\n+ 1 ClassicBuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/ClassicBuiltinSpecialProperties\n*L\n33#1:38,3\n*E\n" })
public final class ClassicBuiltinSpecialProperties
{
    @NotNull
    public static final ClassicBuiltinSpecialProperties INSTANCE;
    
    private ClassicBuiltinSpecialProperties() {
    }
    
    @Nullable
    public final String getBuiltinSpecialPropertyGetterName(@NotNull final CallableMemberDescriptor $this$getBuiltinSpecialPropertyGetterName) {
        Intrinsics.checkNotNullParameter($this$getBuiltinSpecialPropertyGetterName, "<this>");
        final boolean builtIn = KotlinBuiltIns.isBuiltIn($this$getBuiltinSpecialPropertyGetterName);
        if (_Assertions.ENABLED && !builtIn) {
            final int n = 0;
            throw new AssertionError((Object)("This method is defined only for builtin members, but " + $this$getBuiltinSpecialPropertyGetterName + " found"));
        }
        final CallableMemberDescriptor firstOverridden$default = DescriptorUtilsKt.firstOverridden$default(DescriptorUtilsKt.getPropertyIfAccessor($this$getBuiltinSpecialPropertyGetterName), false, ClassicBuiltinSpecialProperties$$Lambda$0.INSTANCE, 1, null);
        if (firstOverridden$default == null) {
            return null;
        }
        final CallableMemberDescriptor descriptor = firstOverridden$default;
        final Name name = BuiltinSpecialProperties.INSTANCE.getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP().get(DescriptorUtilsKt.getFqNameSafe(descriptor));
        return (name != null) ? name.asString() : null;
    }
    
    public final boolean hasBuiltinSpecialPropertyFqName(@NotNull final CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        return BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES().contains(callableMemberDescriptor.getName()) && this.hasBuiltinSpecialPropertyFqNameImpl(callableMemberDescriptor);
    }
    
    private final boolean hasBuiltinSpecialPropertyFqNameImpl(final CallableMemberDescriptor $this$hasBuiltinSpecialPropertyFqNameImpl) {
        if (CollectionsKt___CollectionsKt.contains(BuiltinSpecialProperties.INSTANCE.getSPECIAL_FQ_NAMES(), DescriptorUtilsKt.fqNameOrNull($this$hasBuiltinSpecialPropertyFqNameImpl)) && $this$hasBuiltinSpecialPropertyFqNameImpl.getValueParameters().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.isBuiltIn($this$hasBuiltinSpecialPropertyFqNameImpl)) {
            return false;
        }
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = $this$hasBuiltinSpecialPropertyFqNameImpl.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
        final Iterable $this$any$iv = overriddenDescriptors;
        final int $i$f$any = 0;
        boolean b;
        if (((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final CallableMemberDescriptor it = (CallableMemberDescriptor)element$iv;
                final int n = 0;
                final ClassicBuiltinSpecialProperties instance = ClassicBuiltinSpecialProperties.INSTANCE;
                Intrinsics.checkNotNull(it);
                if (instance.hasBuiltinSpecialPropertyFqName(it)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private static final boolean getBuiltinSpecialPropertyGetterName$lambda$1(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ClassicBuiltinSpecialProperties.INSTANCE.hasBuiltinSpecialPropertyFqName(it);
    }
    
    static {
        INSTANCE = new ClassicBuiltinSpecialProperties();
    }
}

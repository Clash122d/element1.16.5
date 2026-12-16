// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaToKotlinClassMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n1#1,80:1\n75#1,3:81\n75#1,3:84\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n59#1:81,3\n65#1:84,3\n*E\n" })
public final class JavaToKotlinClassMapper
{
    @NotNull
    public static final JavaToKotlinClassMapper INSTANCE;
    
    private JavaToKotlinClassMapper() {
    }
    
    @NotNull
    public final Collection<ClassDescriptor> mapPlatformClass(@NotNull final FqName fqName, @NotNull final KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        final ClassDescriptor mapJavaToKotlin$default = mapJavaToKotlin$default(this, fqName, builtIns, null, 4, null);
        if (mapJavaToKotlin$default == null) {
            return (Collection)SetsKt__SetsKt.emptySet();
        }
        final ClassDescriptor kotlinAnalog = mapJavaToKotlin$default;
        final FqName onlyToMutable = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(DescriptorUtilsKt.getFqNameUnsafe(kotlinAnalog));
        if (onlyToMutable == null) {
            return SetsKt__SetsJVMKt.setOf(kotlinAnalog);
        }
        final FqName kotlinMutableAnalogFqName = onlyToMutable;
        return CollectionsKt__CollectionsKt.listOf(new ClassDescriptor[] { kotlinAnalog, builtIns.getBuiltInClassByFqName(kotlinMutableAnalogFqName) });
    }
    
    @Nullable
    public final ClassDescriptor mapJavaToKotlin(@NotNull final FqName fqName, @NotNull final KotlinBuiltIns builtIns, @Nullable final Integer functionTypeArity) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        final ClassId classId;
        final ClassId kotlinClassId = classId = ((functionTypeArity != null && Intrinsics.areEqual(fqName, JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME())) ? StandardNames.getFunctionClassId(functionTypeArity) : JavaToKotlinClassMap.INSTANCE.mapJavaToKotlin(fqName));
        return (classId != null) ? builtIns.getBuiltInClassByFqName(classId.asSingleFqName()) : null;
    }
    
    public static /* synthetic */ ClassDescriptor mapJavaToKotlin$default(final JavaToKotlinClassMapper javaToKotlinClassMapper, final FqName fqName, final KotlinBuiltIns builtIns, Integer functionTypeArity, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            functionTypeArity = null;
        }
        return javaToKotlinClassMapper.mapJavaToKotlin(fqName, builtIns, functionTypeArity);
    }
    
    public final boolean isMutable(@NotNull final ClassDescriptor mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        return JavaToKotlinClassMap.INSTANCE.isMutable(DescriptorUtils.getFqName(mutable));
    }
    
    public final boolean isReadOnly(@NotNull final ClassDescriptor readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        return JavaToKotlinClassMap.INSTANCE.isReadOnly(DescriptorUtils.getFqName(readOnly));
    }
    
    @NotNull
    public final ClassDescriptor convertMutableToReadOnly(@NotNull final ClassDescriptor mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        final String mutabilityKindName$iv = "mutable";
        final int $i$f$convertToOppositeMutability = 0;
        final FqNameUnsafe it = DescriptorUtils.getFqName(mutable);
        final int n = 0;
        final FqName mutableToReadOnly = JavaToKotlinClassMap.INSTANCE.mutableToReadOnly(it);
        if (mutableToReadOnly == null) {
            throw new IllegalArgumentException("Given class " + mutable + " is not a " + mutabilityKindName$iv + " collection");
        }
        final FqName oppositeClassFqName$iv = mutableToReadOnly;
        final ClassDescriptor builtInClassByFqName = DescriptorUtilsKt.getBuiltIns(mutable).getBuiltInClassByFqName(oppositeClassFqName$iv);
        Intrinsics.checkNotNullExpressionValue(builtInClassByFqName, "getBuiltInClassByFqName(...)");
        return builtInClassByFqName;
    }
    
    @NotNull
    public final ClassDescriptor convertReadOnlyToMutable(@NotNull final ClassDescriptor readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        final String mutabilityKindName$iv = "read-only";
        final int $i$f$convertToOppositeMutability = 0;
        final FqNameUnsafe it = DescriptorUtils.getFqName(readOnly);
        final int n = 0;
        final FqName onlyToMutable = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(it);
        if (onlyToMutable == null) {
            throw new IllegalArgumentException("Given class " + readOnly + " is not a " + mutabilityKindName$iv + " collection");
        }
        final FqName oppositeClassFqName$iv = onlyToMutable;
        final ClassDescriptor builtInClassByFqName = DescriptorUtilsKt.getBuiltIns(readOnly).getBuiltInClassByFqName(oppositeClassFqName$iv);
        Intrinsics.checkNotNullExpressionValue(builtInClassByFqName, "getBuiltInClassByFqName(...)");
        return builtInClassByFqName;
    }
    
    static {
        INSTANCE = new JavaToKotlinClassMapper();
    }
}

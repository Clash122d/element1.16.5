// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ntypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1#2:104\n1755#3,3:105\n*S KotlinDebug\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n*L\n55#1:105,3\n*E\n" })
public final class TypeSignatureMappingKt
{
    @NotNull
    public static final <T> T boxTypeIfNeeded(@NotNull final JvmTypeFactory<T> $this$boxTypeIfNeeded, @NotNull final T possiblyPrimitiveType, final boolean needBoxedType) {
        Intrinsics.checkNotNullParameter($this$boxTypeIfNeeded, "<this>");
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        return needBoxedType ? $this$boxTypeIfNeeded.boxType(possiblyPrimitiveType) : possiblyPrimitiveType;
    }
    
    @Nullable
    public static final <T> T mapBuiltInType(@NotNull final TypeSystemCommonBackendContext $this$mapBuiltInType, @NotNull final KotlinTypeMarker type, @NotNull final JvmTypeFactory<T> typeFactory, @NotNull final TypeMappingMode mode) {
        Intrinsics.checkNotNullParameter($this$mapBuiltInType, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeFactory, "typeFactory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        final TypeConstructorMarker constructor = $this$mapBuiltInType.typeConstructor(type);
        if (!$this$mapBuiltInType.isClassTypeConstructor(constructor)) {
            return null;
        }
        final PrimitiveType primitiveType = $this$mapBuiltInType.getPrimitiveType(constructor);
        if (primitiveType != null) {
            final Object jvmType = typeFactory.createPrimitiveType(primitiveType);
            final boolean isNullableInJava = $this$mapBuiltInType.isNullableType(type) || TypeEnhancementUtilsKt.hasEnhancedNullability($this$mapBuiltInType, type);
            return boxTypeIfNeeded(typeFactory, (T)jvmType, isNullableInJava);
        }
        final PrimitiveType arrayElementType = $this$mapBuiltInType.getPrimitiveArrayType(constructor);
        if (arrayElementType != null) {
            return typeFactory.createFromString('[' + JvmPrimitiveType.get(arrayElementType).getDesc());
        }
        if ($this$mapBuiltInType.isUnderKotlinPackage(constructor)) {
            final FqNameUnsafe classFqNameUnsafe = $this$mapBuiltInType.getClassFqNameUnsafe(constructor);
            ClassId mapKotlinToJava;
            if (classFqNameUnsafe != null) {
                final FqNameUnsafe fqNameUnsafe = classFqNameUnsafe;
                final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
                final FqNameUnsafe p0 = fqNameUnsafe;
                final int n = 0;
                mapKotlinToJava = instance.mapKotlinToJava(p0);
            }
            else {
                mapKotlinToJava = null;
            }
            final ClassId classId = mapKotlinToJava;
            if (classId != null) {
                if (!mode.getKotlinCollectionsToJavaCollections()) {
                    final Iterable $this$any$iv = JavaToKotlinClassMap.INSTANCE.getMutabilityMappings();
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0311: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final JavaToKotlinClassMap.PlatformMutabilityMapping it = (JavaToKotlinClassMap.PlatformMutabilityMapping)element$iv;
                                final int n2 = 0;
                                if (Intrinsics.areEqual(it.getJavaClass(), classId)) {
                                    b = true;
                                    break Label_0311;
                                }
                            }
                            b = false;
                        }
                    }
                    if (b) {
                        return null;
                    }
                }
                final String internalNameByClassId = JvmClassName.internalNameByClassId(classId);
                Intrinsics.checkNotNullExpressionValue(internalNameByClassId, "internalNameByClassId(...)");
                return typeFactory.createObjectType(internalNameByClassId);
            }
        }
        return null;
    }
}

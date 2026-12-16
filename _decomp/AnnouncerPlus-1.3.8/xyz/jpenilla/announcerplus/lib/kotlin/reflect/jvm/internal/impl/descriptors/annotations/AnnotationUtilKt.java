// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public final class AnnotationUtilKt
{
    @NotNull
    private static final Name DEPRECATED_MESSAGE_NAME;
    @NotNull
    private static final Name DEPRECATED_REPLACE_WITH_NAME;
    @NotNull
    private static final Name DEPRECATED_LEVEL_NAME;
    @NotNull
    private static final Name REPLACE_WITH_EXPRESSION_NAME;
    @NotNull
    private static final Name REPLACE_WITH_IMPORTS_NAME;
    
    @NotNull
    public static final AnnotationDescriptor createDeprecatedAnnotation(@NotNull final KotlinBuiltIns $this$createDeprecatedAnnotation, @NotNull final String message, @NotNull final String replaceWith, @NotNull final String level, final boolean forcePropagationDeprecationToOverrides) {
        Intrinsics.checkNotNullParameter($this$createDeprecatedAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Intrinsics.checkNotNullParameter(level, "level");
        final BuiltInAnnotationDescriptor replaceWithAnnotation = new BuiltInAnnotationDescriptor($this$createDeprecatedAnnotation, StandardNames.FqNames.replaceWith, MapsKt__MapsKt.mapOf(TuplesKt.to(AnnotationUtilKt.REPLACE_WITH_EXPRESSION_NAME, new StringValue(replaceWith)), TuplesKt.to(AnnotationUtilKt.REPLACE_WITH_IMPORTS_NAME, new ArrayValue(CollectionsKt__CollectionsKt.emptyList(), new AnnotationUtilKt$$Lambda$0($this$createDeprecatedAnnotation)))), false, 8, null);
        final FqName deprecated = StandardNames.FqNames.deprecated;
        final Pair[] pairs = { TuplesKt.to(AnnotationUtilKt.DEPRECATED_MESSAGE_NAME, new StringValue(message)), TuplesKt.to(AnnotationUtilKt.DEPRECATED_REPLACE_WITH_NAME, new AnnotationValue(replaceWithAnnotation)), null };
        final int n = 2;
        final Name deprecated_LEVEL_NAME = AnnotationUtilKt.DEPRECATED_LEVEL_NAME;
        final ClassId topLevel = ClassId.Companion.topLevel(StandardNames.FqNames.deprecationLevel);
        final Name identifier = Name.identifier(level);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        pairs[n] = TuplesKt.to(deprecated_LEVEL_NAME, new EnumValue(topLevel, identifier));
        return new BuiltInAnnotationDescriptor($this$createDeprecatedAnnotation, deprecated, (Map<Name, ? extends ConstantValue<?>>)MapsKt__MapsKt.mapOf((Pair<?, ?>[])pairs), forcePropagationDeprecationToOverrides);
    }
    
    private static final KotlinType createDeprecatedAnnotation$lambda$0(final KotlinBuiltIns $this_createDeprecatedAnnotation, final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter($this_createDeprecatedAnnotation, "$this_createDeprecatedAnnotation");
        Intrinsics.checkNotNullParameter(module, "module");
        final SimpleType arrayType = module.getBuiltIns().getArrayType(Variance.INVARIANT, $this_createDeprecatedAnnotation.getStringType());
        Intrinsics.checkNotNullExpressionValue(arrayType, "getArrayType(...)");
        return arrayType;
    }
    
    static {
        final Name identifier = Name.identifier("message");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        DEPRECATED_MESSAGE_NAME = identifier;
        final Name identifier2 = Name.identifier("replaceWith");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        DEPRECATED_REPLACE_WITH_NAME = identifier2;
        final Name identifier3 = Name.identifier("level");
        Intrinsics.checkNotNullExpressionValue(identifier3, "identifier(...)");
        DEPRECATED_LEVEL_NAME = identifier3;
        final Name identifier4 = Name.identifier("expression");
        Intrinsics.checkNotNullExpressionValue(identifier4, "identifier(...)");
        REPLACE_WITH_EXPRESSION_NAME = identifier4;
        final Name identifier5 = Name.identifier("imports");
        Intrinsics.checkNotNullExpressionValue(identifier5, "identifier(...)");
        REPLACE_WITH_IMPORTS_NAME = identifier5;
    }
}

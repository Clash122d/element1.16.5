// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class TypeMappingMode
{
    @NotNull
    public static final Companion Companion;
    private final boolean needPrimitiveBoxing;
    private final boolean needInlineClassWrapping;
    private final boolean isForAnnotationParameter;
    private final boolean skipDeclarationSiteWildcards;
    private final boolean skipDeclarationSiteWildcardsIfPossible;
    @Nullable
    private final TypeMappingMode genericArgumentMode;
    private final boolean kotlinCollectionsToJavaCollections;
    @Nullable
    private final TypeMappingMode genericContravariantArgumentMode;
    @Nullable
    private final TypeMappingMode genericInvariantArgumentMode;
    private final boolean mapTypeAliases;
    @JvmField
    @NotNull
    public static final TypeMappingMode GENERIC_ARGUMENT;
    @JvmField
    @NotNull
    public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
    @JvmField
    @NotNull
    public static final TypeMappingMode RETURN_TYPE_BOXED;
    @JvmField
    @NotNull
    public static final TypeMappingMode DEFAULT;
    @JvmField
    @NotNull
    public static final TypeMappingMode DEFAULT_UAST;
    @JvmField
    @NotNull
    public static final TypeMappingMode CLASS_DECLARATION;
    @JvmField
    @NotNull
    public static final TypeMappingMode SUPER_TYPE;
    @JvmField
    @NotNull
    public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    @JvmField
    @NotNull
    public static final TypeMappingMode VALUE_FOR_ANNOTATION;
    
    public TypeMappingMode(final boolean needPrimitiveBoxing, final boolean needInlineClassWrapping, final boolean isForAnnotationParameter, final boolean skipDeclarationSiteWildcards, final boolean skipDeclarationSiteWildcardsIfPossible, @Nullable final TypeMappingMode genericArgumentMode, final boolean kotlinCollectionsToJavaCollections, @Nullable final TypeMappingMode genericContravariantArgumentMode, @Nullable final TypeMappingMode genericInvariantArgumentMode, final boolean mapTypeAliases) {
        this.needPrimitiveBoxing = needPrimitiveBoxing;
        this.needInlineClassWrapping = needInlineClassWrapping;
        this.isForAnnotationParameter = isForAnnotationParameter;
        this.skipDeclarationSiteWildcards = skipDeclarationSiteWildcards;
        this.skipDeclarationSiteWildcardsIfPossible = skipDeclarationSiteWildcardsIfPossible;
        this.genericArgumentMode = genericArgumentMode;
        this.kotlinCollectionsToJavaCollections = kotlinCollectionsToJavaCollections;
        this.genericContravariantArgumentMode = genericContravariantArgumentMode;
        this.genericInvariantArgumentMode = genericInvariantArgumentMode;
        this.mapTypeAliases = mapTypeAliases;
    }
    
    public final boolean getNeedPrimitiveBoxing() {
        return this.needPrimitiveBoxing;
    }
    
    public final boolean getNeedInlineClassWrapping() {
        return this.needInlineClassWrapping;
    }
    
    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }
    
    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.kotlinCollectionsToJavaCollections;
    }
    
    public final boolean getMapTypeAliases() {
        return this.mapTypeAliases;
    }
    
    @NotNull
    public final TypeMappingMode toGenericArgumentMode(@NotNull final Variance effectiveVariance, final boolean ofArray) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        TypeMappingMode typeMappingMode = null;
        if (ofArray && this.isForAnnotationParameter) {
            typeMappingMode = this;
        }
        else {
            switch (WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()]) {
                case 1: {
                    if ((typeMappingMode = this.genericContravariantArgumentMode) == null) {
                        typeMappingMode = this;
                        break;
                    }
                    break;
                }
                case 2: {
                    if ((typeMappingMode = this.genericInvariantArgumentMode) == null) {
                        typeMappingMode = this;
                        break;
                    }
                    break;
                }
                default: {
                    if ((typeMappingMode = this.genericArgumentMode) == null) {
                        typeMappingMode = this;
                        break;
                    }
                    break;
                }
            }
        }
        return typeMappingMode;
    }
    
    @NotNull
    public final TypeMappingMode wrapInlineClassesMode() {
        return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode, false, 512, null);
    }
    
    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }
    
    static {
        Companion = new Companion(null);
        GENERIC_ARGUMENT = new TypeMappingMode(false, false, false, false, false, null, false, null, null, false, 1023, null);
        GENERIC_ARGUMENT_UAST = new TypeMappingMode(false, false, false, false, false, null, false, null, null, true, 511, null);
        RETURN_TYPE_BOXED = new TypeMappingMode(false, true, false, false, false, null, false, null, null, false, 1021, null);
        DEFAULT = new TypeMappingMode(false, false, false, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, false, 988, null);
        DEFAULT_UAST = new TypeMappingMode(false, false, false, false, false, TypeMappingMode.GENERIC_ARGUMENT_UAST, false, null, null, true, 476, null);
        CLASS_DECLARATION = new TypeMappingMode(false, true, false, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, false, 988, null);
        SUPER_TYPE = new TypeMappingMode(false, false, false, true, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, false, 983, null);
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(false, false, false, true, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, false, 919, null);
        VALUE_FOR_ANNOTATION = new TypeMappingMode(false, false, true, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, false, 984, null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}

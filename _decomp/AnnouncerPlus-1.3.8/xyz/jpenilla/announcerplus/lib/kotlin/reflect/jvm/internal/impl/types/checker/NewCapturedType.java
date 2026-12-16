// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;

@SourceDebugExtension({ "SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n" })
public final class NewCapturedType extends SimpleType implements CapturedTypeMarker
{
    @NotNull
    private final CaptureStatus captureStatus;
    @NotNull
    private final NewCapturedTypeConstructor constructor;
    @Nullable
    private final UnwrappedType lowerType;
    @NotNull
    private final TypeAttributes attributes;
    private final boolean isMarkedNullable;
    private final boolean isProjectionNotNull;
    
    public NewCapturedType(@NotNull final CaptureStatus captureStatus, @NotNull final NewCapturedTypeConstructor constructor, @Nullable final UnwrappedType lowerType, @NotNull final TypeAttributes attributes, final boolean isMarkedNullable, final boolean isProjectionNotNull) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.captureStatus = captureStatus;
        this.constructor = constructor;
        this.lowerType = lowerType;
        this.attributes = attributes;
        this.isMarkedNullable = isMarkedNullable;
        this.isProjectionNotNull = isProjectionNotNull;
    }
    
    @NotNull
    public final CaptureStatus getCaptureStatus() {
        return this.captureStatus;
    }
    
    @NotNull
    @Override
    public NewCapturedTypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @Nullable
    public final UnwrappedType getLowerType() {
        return this.lowerType;
    }
    
    @NotNull
    @Override
    public TypeAttributes getAttributes() {
        return this.attributes;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }
    
    public final boolean isProjectionNotNull() {
        return this.isProjectionNotNull;
    }
    
    public NewCapturedType(@NotNull final CaptureStatus captureStatus, @Nullable final UnwrappedType lowerType, @NotNull final TypeProjection projection, @NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(captureStatus, "captureStatus");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, null, typeParameter, 6, null), lowerType, null, false, false, 56, null);
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return ErrorUtils.createErrorScope(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, newAttributes, this.isMarkedNullable(), this.isProjectionNotNull);
    }
    
    @NotNull
    @Override
    public NewCapturedType makeNullableAsSpecified(final boolean newNullability) {
        return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, this.getAttributes(), newNullability, false, 32, null);
    }
    
    @NotNull
    @Override
    public NewCapturedType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.captureStatus:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;
        //    10: aload_0         /* this */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //    14: aload_1         /* kotlinTypeRefiner */
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor.refine:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;
        //    18: aload_0         /* this */
        //    19: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.lowerType:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    22: dup            
        //    23: ifnull          55
        //    26: astore_2       
        //    27: astore          5
        //    29: astore          4
        //    31: iconst_0       
        //    32: istore_3        /* $i$a$-let-NewCapturedType$refine$1 */
        //    33: aload_1         /* kotlinTypeRefiner */
        //    34: aload_2         /* it */
        //    35: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    38: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner.refineType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    41: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    44: astore          6
        //    46: aload           4
        //    48: aload           5
        //    50: aload           6
        //    52: goto            57
        //    55: pop            
        //    56: aconst_null    
        //    57: aload_0         /* this */
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //    61: aload_0         /* this */
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.isMarkedNullable:()Z
        //    65: iconst_0       
        //    66: bipush          32
        //    68: aconst_null    
        //    69: astore          7
        //    71: istore          8
        //    73: istore          9
        //    75: istore          10
        //    77: astore          11
        //    79: astore          12
        //    81: astore          13
        //    83: astore          14
        //    85: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType;
        //    88: dup            
        //    89: aload           14
        //    91: aload           13
        //    93: aload           12
        //    95: aload           11
        //    97: iload           10
        //    99: iload           9
        //   101: iload           8
        //   103: aload           7
        //   105: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedType.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewCapturedTypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ZZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   108: areturn        
        //    StackMapTable: 00 02 FF 00 37 00 01 07 00 02 00 03 07 00 95 07 00 51 07 00 97 FF 00 01 00 01 07 00 02 00 03 07 00 95 07 00 51 07 00 97
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}

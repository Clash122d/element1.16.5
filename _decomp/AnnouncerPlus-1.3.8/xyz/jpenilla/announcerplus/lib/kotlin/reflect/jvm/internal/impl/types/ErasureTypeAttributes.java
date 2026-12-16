// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nErasureTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasureTypeAttributes.kt\norg/jetbrains/kotlin/types/ErasureTypeAttributes\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n" })
public class ErasureTypeAttributes
{
    @NotNull
    private final TypeUsage howThisTypeIsUsed;
    @Nullable
    private final Set<TypeParameterDescriptor> visitedTypeParameters;
    @Nullable
    private final SimpleType defaultType;
    
    public ErasureTypeAttributes(@NotNull final TypeUsage howThisTypeIsUsed, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters, @Nullable final SimpleType defaultType) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.howThisTypeIsUsed = howThisTypeIsUsed;
        this.visitedTypeParameters = (Set<TypeParameterDescriptor>)visitedTypeParameters;
        this.defaultType = defaultType;
    }
    
    @NotNull
    public TypeUsage getHowThisTypeIsUsed() {
        return this.howThisTypeIsUsed;
    }
    
    @Nullable
    public Set<TypeParameterDescriptor> getVisitedTypeParameters() {
        return this.visitedTypeParameters;
    }
    
    @Nullable
    public SimpleType getDefaultType() {
        return this.defaultType;
    }
    
    @NotNull
    public ErasureTypeAttributes withNewVisitedTypeParameter(@NotNull final TypeParameterDescriptor typeParameter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "typeParameter"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.getHowThisTypeIsUsed:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;
        //    10: aload_0         /* this */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.getVisitedTypeParameters:()Ljava/util/Set;
        //    14: dup            
        //    15: ifnull          36
        //    18: astore_2       
        //    19: astore          4
        //    21: iconst_0       
        //    22: istore_3        /* $i$a$-let-ErasureTypeAttributes$withNewVisitedTypeParameter$1 */
        //    23: aload_2         /* it */
        //    24: aload_1         /* typeParameter */
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //    28: aload           4
        //    30: swap           
        //    31: nop            
        //    32: dup            
        //    33: ifnonnull       41
        //    36: pop            
        //    37: aload_1         /* typeParameter */
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
        //    41: aload_0         /* this */
        //    42: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    45: astore          5
        //    47: astore          6
        //    49: astore          7
        //    51: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;
        //    54: dup            
        //    55: aload           7
        //    57: aload           6
        //    59: aload           5
        //    61: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;Ljava/util/Set;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)V
        //    64: areturn        
        //    StackMapTable: 00 02 FF 00 24 00 02 07 00 02 07 00 3D 00 02 07 00 3F 07 00 41 FF 00 04 00 01 07 00 02 00 02 07 00 3F 07 00 41
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ErasureTypeAttributes && Intrinsics.areEqual(((ErasureTypeAttributes)other).getDefaultType(), this.getDefaultType()) && ((ErasureTypeAttributes)other).getHowThisTypeIsUsed() == this.getHowThisTypeIsUsed();
    }
    
    @Override
    public int hashCode() {
        final SimpleType defaultType = this.getDefaultType();
        int result = (defaultType != null) ? defaultType.hashCode() : 0;
        result += 31 * result + this.getHowThisTypeIsUsed().hashCode();
        return result;
    }
}

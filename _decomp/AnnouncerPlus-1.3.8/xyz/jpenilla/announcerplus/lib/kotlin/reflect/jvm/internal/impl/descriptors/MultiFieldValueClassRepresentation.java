// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

@SourceDebugExtension({ "SMAP\nMultiFieldValueClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiFieldValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/MultiFieldValueClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n" })
public final class MultiFieldValueClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type>
{
    @NotNull
    private final List<Pair<Name, Type>> underlyingPropertyNamesToTypes;
    @NotNull
    private final Map<Name, Type> map;
    
    public MultiFieldValueClassRepresentation(@NotNull final List<? extends Pair<Name, ? extends Type>> underlyingPropertyNamesToTypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "underlyingPropertyNamesToTypes"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aconst_null    
        //     8: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueClassRepresentation.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    11: aload_0         /* this */
        //    12: aload_1         /* underlyingPropertyNamesToTypes */
        //    13: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.underlyingPropertyNamesToTypes:Ljava/util/List;
        //    16: aload_0         /* this */
        //    17: aload_0         /* this */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.getUnderlyingPropertyNamesToTypes:()Ljava/util/List;
        //    21: checkcast       Ljava/lang/Iterable;
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //    27: astore_2       
        //    28: aload_2        
        //    29: astore_3       
        //    30: astore          6
        //    32: iconst_0       
        //    33: istore          $i$a$-also-MultiFieldValueClassRepresentation$map$1
        //    35: aload_3         /* it */
        //    36: invokeinterface java/util/Map.size:()I
        //    41: aload_0         /* this */
        //    42: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.getUnderlyingPropertyNamesToTypes:()Ljava/util/List;
        //    45: invokeinterface java/util/List.size:()I
        //    50: if_icmpne       57
        //    53: iconst_1       
        //    54: goto            58
        //    57: iconst_0       
        //    58: ifne            81
        //    61: iconst_0       
        //    62: istore          $i$a$-require-MultiFieldValueClassRepresentation$map$1$1
        //    64: ldc             "Some properties have the same names"
        //    66: astore          null
        //    68: new             Ljava/lang/IllegalArgumentException;
        //    71: dup            
        //    72: aload           5
        //    74: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    77: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    80: athrow         
        //    81: nop            
        //    82: aload           6
        //    84: aload_2        
        //    85: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.map:Ljava/util/Map;
        //    88: return         
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/Pair<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;+TType;>;>;)V
        //    StackMapTable: 00 03 FF 00 39 00 07 00 00 07 00 2D 00 00 00 07 00 02 00 00 40 01 16
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public List<Pair<Name, Type>> getUnderlyingPropertyNamesToTypes() {
        return this.underlyingPropertyNamesToTypes;
    }
    
    @Override
    public boolean containsPropertyWithName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.map.containsKey(name);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.getUnderlyingPropertyNamesToTypes() + ')';
    }
}

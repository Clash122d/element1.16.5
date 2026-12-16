// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;

@SourceDebugExtension({ "SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationDescriptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n" })
public class JavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FqName fqName;
    @NotNull
    private final SourceElement source;
    @NotNull
    private final NotNullLazyValue type$delegate;
    @Nullable
    private final JavaAnnotationArgument firstArgument;
    private final boolean isIdeExternalAnnotation;
    
    public JavaAnnotationDescriptor(@NotNull final LazyJavaResolverContext c, @Nullable final JavaAnnotation annotation, @NotNull final FqName fqName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "c"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* fqName */
        //     7: ldc             "fqName"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_3         /* fqName */
        //    18: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor.fqName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    21: aload_0         /* this */
        //    22: aload_2         /* annotation */
        //    23: dup            
        //    24: ifnull          65
        //    27: astore          4
        //    29: astore          6
        //    31: iconst_0       
        //    32: istore          $i$a$-let-JavaAnnotationDescriptor$source$1
        //    34: aload_1         /* c */
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    38: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //    41: aload           it
        //    43: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //    46: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //    51: aload           6
        //    53: swap           
        //    54: nop            
        //    55: dup            
        //    56: ifnull          65
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    62: goto            75
        //    65: pop            
        //    66: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    69: dup            
        //    70: ldc             "NO_SOURCE"
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    75: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor.source:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    78: aload_0         /* this */
        //    79: aload_1         /* c */
        //    80: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    83: aload_1         /* c */
        //    84: aload_0         /* this */
        //    85: astore          7
        //    87: astore          8
        //    89: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor$$Lambda$0;
        //    92: dup            
        //    93: aload           8
        //    95: aload           7
        //    97: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor;)V
        //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   105: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor.type$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   108: aload_0         /* this */
        //   109: aload_2         /* annotation */
        //   110: dup            
        //   111: ifnull          135
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation.getArguments:()Ljava/util/Collection;
        //   119: dup            
        //   120: ifnull          135
        //   123: checkcast       Ljava/lang/Iterable;
        //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.firstOrNull:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   129: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;
        //   132: goto            137
        //   135: pop            
        //   136: aconst_null    
        //   137: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor.firstArgument:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;
        //   140: aload_0         /* this */
        //   141: aload_2         /* annotation */
        //   142: dup            
        //   143: ifnull          163
        //   146: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation.isIdeExternalAnnotation:()Z
        //   151: iconst_1       
        //   152: if_icmpne       159
        //   155: iconst_1       
        //   156: goto            165
        //   159: iconst_0       
        //   160: goto            165
        //   163: pop            
        //   164: iconst_0       
        //   165: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationDescriptor.isIdeExternalAnnotation:Z
        //   168: return         
        //    StackMapTable: 00 07 FF 00 41 00 03 07 00 02 07 00 2B 07 00 40 00 02 07 00 02 07 00 04 FF 00 09 00 03 07 00 02 07 00 2B 07 00 40 00 02 07 00 02 07 00 3E FF 00 3B 00 03 07 00 02 00 07 00 40 00 02 07 00 02 07 00 04 FF 00 01 00 03 07 00 02 00 07 00 40 00 02 07 00 02 07 00 68 FF 00 15 00 00 00 01 07 00 02 FF 00 03 00 00 00 02 07 00 02 07 00 40 FF 00 01 00 00 00 02 07 00 02 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return this.source;
    }
    
    @NotNull
    @Override
    public SimpleType getType() {
        final SimpleType value = StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.type$delegate, (Object)this, (KProperty<?>)JavaAnnotationDescriptor.$$delegatedProperties[0]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
    
    @Nullable
    protected final JavaAnnotationArgument getFirstArgument() {
        return this.firstArgument;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return MapsKt__MapsKt.emptyMap();
    }
    
    @Override
    public boolean isIdeExternalAnnotation() {
        return this.isIdeExternalAnnotation;
    }
    
    private static final SimpleType type_delegate$lambda$1(final LazyJavaResolverContext $c, final JavaAnnotationDescriptor this$0) {
        Intrinsics.checkNotNullParameter($c, "$c");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return $c.getModule().getBuiltIns().getBuiltInClassByFqName(this$0.getFqName()).getDefaultType();
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")) };
    }
}

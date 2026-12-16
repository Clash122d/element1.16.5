// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.jvm.internal.TypeParameterReference;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KVariance;
import kotlin.reflect.KType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.reflect.KTypeParameter;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e*\u00020\u001fH\u0002J\u0010\u0010 \u001a\u0006\u0012\u0002\b\u00030!*\u00020\"H\u0002J\u0013\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)" }, d2 = { "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "Lkotlin/reflect/KTypeParameter;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "container", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "<init>", "(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "name", "", "getName", "()Ljava/lang/String;", "upperBounds", "", "Lkotlin/reflect/KType;", "getUpperBounds", "()Ljava/util/List;", "upperBounds$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "variance", "Lkotlin/reflect/KVariance;", "getVariance", "()Lkotlin/reflect/KVariance;", "isReified", "", "()Z", "toKClassImpl", "Lkotlin/reflect/jvm/internal/KClassImpl;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getContainerClass", "Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;", "equals", "other", "", "hashCode", "", "toString", "kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nKTypeParameterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KTypeParameterImpl.kt\nkotlin/reflect/jvm/internal/KTypeParameterImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1557#2:92\n1628#2,3:93\n*S KotlinDebug\n*F\n+ 1 KTypeParameterImpl.kt\nkotlin/reflect/jvm/internal/KTypeParameterImpl\n*L\n38#1:92\n38#1:93,3\n*E\n" })
public final class KTypeParameterImpl implements KTypeParameter, KClassifierImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final TypeParameterDescriptor descriptor;
    @NotNull
    private final ReflectProperties.LazySoftVal upperBounds$delegate;
    @NotNull
    private final KTypeParameterOwnerImpl container;
    
    public KTypeParameterImpl(@Nullable final KTypeParameterOwnerImpl container, @NotNull final TypeParameterDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_2         /* descriptor */
        //    12: putfield        kotlin/reflect/jvm/internal/KTypeParameterImpl.descriptor:Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: astore          11
        //    19: new             Lkotlin/reflect/jvm/internal/KTypeParameterImpl$$Lambda$0;
        //    22: dup            
        //    23: aload           11
        //    25: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl$$Lambda$0.<init>:(Lkotlin/reflect/jvm/internal/KTypeParameterImpl;)V
        //    28: invokestatic    kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    31: putfield        kotlin/reflect/jvm/internal/KTypeParameterImpl.upperBounds$delegate:Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    34: aload_0         /* this */
        //    35: aload_1         /* container */
        //    36: dup            
        //    37: ifnonnull       274
        //    40: pop            
        //    41: aload_0         /* this */
        //    42: checkcast       Lkotlin/reflect/jvm/internal/KTypeParameterImpl;
        //    45: astore_3       
        //    46: astore          10
        //    48: iconst_0       
        //    49: istore          $i$a$-run-KTypeParameterImpl$container$1
        //    51: aload_3         /* $this$container_u24lambda_u242 */
        //    52: invokevirtual   kotlin/reflect/jvm/internal/KTypeParameterImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    55: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    60: dup            
        //    61: ldc             "getContainingDeclaration(...)"
        //    63: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: astore          declaration
        //    68: aload           declaration
        //    70: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    73: ifeq            88
        //    76: aload_3         /* $this$container_u24lambda_u242 */
        //    77: aload           declaration
        //    79: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    82: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl.toKClassImpl:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/KClassImpl;
        //    85: goto            266
        //    88: aload           declaration
        //    90: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    93: ifeq            238
        //    96: aload           declaration
        //    98: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   101: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   106: dup            
        //   107: ldc             "getContainingDeclaration(...)"
        //   109: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: astore          callableContainer
        //   114: aload           callableContainer
        //   116: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   119: ifeq            134
        //   122: aload_3         /* $this$container_u24lambda_u242 */
        //   123: aload           callableContainer
        //   125: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   128: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl.toKClassImpl:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/KClassImpl;
        //   131: goto            208
        //   134: aload           declaration
        //   136: astore          7
        //   138: aload           7
        //   140: instanceof      Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //   143: ifeq            154
        //   146: aload           7
        //   148: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //   151: goto            155
        //   154: aconst_null    
        //   155: dup            
        //   156: ifnonnull       188
        //   159: pop            
        //   160: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   163: dup            
        //   164: new             Ljava/lang/StringBuilder;
        //   167: dup            
        //   168: invokespecial   java/lang/StringBuilder.<init>:()V
        //   171: ldc             "Non-class callable descriptor must be deserialized: "
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: aload           declaration
        //   178: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   181: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   184: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   187: athrow         
        //   188: astore          deserializedMember
        //   190: aload_3         /* $this$container_u24lambda_u242 */
        //   191: aload           deserializedMember
        //   193: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl.getContainerClass:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;)Ljava/lang/Class;
        //   196: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   199: dup            
        //   200: ldc             "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>"
        //   202: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   205: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //   208: astore          callableContainerClass
        //   210: aload           declaration
        //   212: new             Lkotlin/reflect/jvm/internal/CreateKCallableVisitor;
        //   215: dup            
        //   216: aload           callableContainerClass
        //   218: checkcast       Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   221: invokespecial   kotlin/reflect/jvm/internal/CreateKCallableVisitor.<init>:(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V
        //   224: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;
        //   227: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   230: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor.accept:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;Ljava/lang/Object;)Ljava/lang/Object;
        //   235: goto            266
        //   238: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   241: dup            
        //   242: new             Ljava/lang/StringBuilder;
        //   245: dup            
        //   246: invokespecial   java/lang/StringBuilder.<init>:()V
        //   249: ldc             "Unknown type parameter container: "
        //   251: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   254: aload           declaration
        //   256: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   259: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   262: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   265: athrow         
        //   266: checkcast       Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
        //   269: nop            
        //   270: aload           10
        //   272: swap           
        //   273: nop            
        //   274: putfield        kotlin/reflect/jvm/internal/KTypeParameterImpl.container:Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
        //   277: return         
        //    StackMapTable: 00 09 FF 00 58 00 0B 00 00 00 07 00 02 00 07 00 7C 00 00 00 00 07 00 02 00 00 2D 13 40 07 00 81 60 07 00 81 FF 00 13 00 0B 00 00 00 00 00 07 00 7C 00 00 00 00 07 00 02 00 01 07 00 A4 FF 00 1D 00 06 00 00 00 00 00 07 00 7C 00 00 FF 00 1B 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 04 FF 00 07 00 00 00 02 07 00 02 07 00 BB
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public TypeParameterDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @NotNull
    @Override
    public String getName() {
        final String string = this.getDescriptor().getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        return string;
    }
    
    @NotNull
    @Override
    public List<KType> getUpperBounds() {
        final Object value = this.upperBounds$delegate.getValue(this, KTypeParameterImpl.$$delegatedProperties[0]);
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List<KType>)value;
    }
    
    @NotNull
    @Override
    public KVariance getVariance() {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.getDescriptor().getVariance().ordinal()]) {
            case 1 -> KVariance.INVARIANT;
            case 2 -> KVariance.IN;
            case 3 -> KVariance.OUT;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @Override
    public boolean isReified() {
        return this.getDescriptor().isReified();
    }
    
    private final KClassImpl<?> toKClassImpl(final ClassDescriptor $this$toKClassImpl) {
        final Class<?> javaClass = UtilKt.toJavaClass($this$toKClassImpl);
        final KClassImpl kClassImpl = (KClassImpl)((javaClass != null) ? JvmClassMappingKt.getKotlinClass(javaClass) : null);
        if (kClassImpl == null) {
            throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + $this$toKClassImpl.getContainingDeclaration());
        }
        return kClassImpl;
    }
    
    private final Class<?> getContainerClass(final DeserializedMemberDescriptor $this$getContainerClass) {
        final DeserializedContainerSource containerSource = $this$getContainerClass.getContainerSource();
        final JvmPackagePartSource jvmPackagePartSource2;
        final JvmPackagePartSource jvmPackagePartSource = jvmPackagePartSource2 = ((containerSource instanceof JvmPackagePartSource) ? ((JvmPackagePartSource)containerSource) : null);
        final KotlinJvmBinaryClass kotlinJvmBinaryClass = (jvmPackagePartSource2 != null) ? jvmPackagePartSource2.getKnownJvmBinaryClass() : null;
        final ReflectKotlinClass reflectKotlinClass = (kotlinJvmBinaryClass instanceof ReflectKotlinClass) ? ((ReflectKotlinClass)kotlinJvmBinaryClass) : null;
        if (reflectKotlinClass != null) {
            final Class<?> klass = reflectKotlinClass.getKlass();
            if (klass != null) {
                return klass;
            }
        }
        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + $this$getContainerClass);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KTypeParameterImpl && Intrinsics.areEqual(this.container, ((KTypeParameterImpl)other).container) && Intrinsics.areEqual(this.getName(), ((KTypeParameterImpl)other).getName());
    }
    
    @Override
    public int hashCode() {
        return this.container.hashCode() * 31 + this.getName().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return TypeParameterReference.Companion.toString(this);
    }
    
    private static final List upperBounds_delegate$lambda$1(final KTypeParameterImpl this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/KTypeParameterImpl.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //     9: dup            
        //    10: ldc_w           "getUpperBounds(...)"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$map */
        //    22: aload_1         /* $this$map$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_1         /* $this$map$iv */
        //    29: bipush          10
        //    31: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapTo
        //    45: aload_3         /* $this$mapTo$iv$iv */
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            110
        //    63: aload           6
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    79: astore          8
        //    81: astore          10
        //    83: iconst_0       
        //    84: istore          $i$a$-map-KTypeParameterImpl$upperBounds$2$2
        //    86: new             Lkotlin/reflect/jvm/internal/KTypeImpl;
        //    89: dup            
        //    90: aload           p0
        //    92: aconst_null    
        //    93: iconst_2       
        //    94: aconst_null    
        //    95: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    98: aload           10
        //   100: swap           
        //   101: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   106: pop            
        //   107: goto            53
        //   110: aload           destination$iv$iv
        //   112: checkcast       Ljava/util/List;
        //   115: nop            
        //   116: areturn        
        //    StackMapTable: 00 02 FF 00 35 00 07 00 00 00 00 07 01 47 00 07 01 4D 00 00 F9 00 38
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(KTypeParameterImpl.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0)) };
    }
}

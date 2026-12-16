// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeParameterReference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KVariance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeParameter;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e*\u00020\u001fH\u0002J\u0010\u0010 \u001a\u0006\u0012\u0002\b\u00030!*\u00020\"H\u0002J\u0013\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassifierImpl;", "container", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "<init>", "(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "name", "", "getName", "()Ljava/lang/String;", "upperBounds", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getUpperBounds", "()Ljava/util/List;", "upperBounds$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "variance", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KVariance;", "getVariance", "()Lkotlin/reflect/KVariance;", "isReified", "", "()Z", "toKClassImpl", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getContainerClass", "Ljava/lang/Class;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;", "equals", "other", "", "hashCode", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_2         /* descriptor */
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.descriptor:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: astore          11
        //    19: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl$$Lambda$0;
        //    22: dup            
        //    23: aload           11
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl;)V
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties.lazySoft:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    31: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.upperBounds$delegate:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;
        //    34: aload_0         /* this */
        //    35: aload_1         /* container */
        //    36: dup            
        //    37: ifnonnull       273
        //    40: pop            
        //    41: aload_0         /* this */
        //    42: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl;
        //    45: astore_3       
        //    46: astore          10
        //    48: iconst_0       
        //    49: istore          $i$a$-run-KTypeParameterImpl$container$1
        //    51: aload_3         /* $this$container_u24lambda_u242 */
        //    52: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    55: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    60: dup            
        //    61: ldc             "getContainingDeclaration(...)"
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: astore          declaration
        //    68: aload           declaration
        //    70: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    73: ifeq            88
        //    76: aload_3         /* $this$container_u24lambda_u242 */
        //    77: aload           declaration
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    82: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.toKClassImpl:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
        //    85: goto            266
        //    88: aload           declaration
        //    90: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    93: ifeq            238
        //    96: aload           declaration
        //    98: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   101: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   106: dup            
        //   107: ldc             "getContainingDeclaration(...)"
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: astore          callableContainer
        //   114: aload           callableContainer
        //   116: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   119: ifeq            134
        //   122: aload_3         /* $this$container_u24lambda_u242 */
        //   123: aload           callableContainer
        //   125: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   128: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.toKClassImpl:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
        //   131: goto            208
        //   134: aload           declaration
        //   136: astore          7
        //   138: aload           7
        //   140: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //   143: ifeq            154
        //   146: aload           7
        //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;
        //   151: goto            155
        //   154: aconst_null    
        //   155: dup            
        //   156: ifnonnull       188
        //   159: pop            
        //   160: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   163: dup            
        //   164: new             Ljava/lang/StringBuilder;
        //   167: dup            
        //   168: invokespecial   java/lang/StringBuilder.<init>:()V
        //   171: ldc             "Non-class callable descriptor must be deserialized: "
        //   173: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   176: aload           declaration
        //   178: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   181: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   184: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   187: athrow         
        //   188: astore          deserializedMember
        //   190: aload_3         /* $this$container_u24lambda_u242 */
        //   191: aload           deserializedMember
        //   193: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.getContainerClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;)Ljava/lang/Class;
        //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   199: dup            
        //   200: ldc             "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>"
        //   202: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   205: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
        //   208: astore          callableContainerClass
        //   210: aload           declaration
        //   212: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CreateKCallableVisitor;
        //   215: dup            
        //   216: aload           callableContainerClass
        //   218: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
        //   221: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CreateKCallableVisitor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V
        //   224: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;
        //   227: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   230: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor.accept:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;Ljava/lang/Object;)Ljava/lang/Object;
        //   235: goto            266
        //   238: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   241: dup            
        //   242: new             Ljava/lang/StringBuilder;
        //   245: dup            
        //   246: invokespecial   java/lang/StringBuilder.<init>:()V
        //   249: ldc             "Unknown type parameter container: "
        //   251: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   254: aload           declaration
        //   256: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   259: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   262: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   265: athrow         
        //   266: nop            
        //   267: aload           10
        //   269: swap           
        //   270: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
        //   273: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.container:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
        //   276: return         
        //    StackMapTable: 00 09 FF 00 58 00 0B 00 00 00 07 00 02 00 07 00 7C 00 00 00 00 07 00 02 00 00 2D 13 40 07 00 81 60 07 00 81 FF 00 13 00 0B 00 00 00 00 00 07 00 7C 00 00 00 00 07 00 02 00 01 07 00 A4 FF 00 1D 00 06 00 00 00 00 00 07 00 7C 00 00 FF 00 1B 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 04 FF 00 06 00 00 00 02 07 00 02 07 00 BB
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
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //    16: dup            
        //    17: ldc_w           "getUpperBounds(...)"
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_1        /* $this$map$iv */
        //    27: iconst_0       
        //    28: istore_2        /* $i$f$map */
        //    29: aload_1         /* $this$map$iv */
        //    30: astore_3       
        //    31: new             Ljava/util/ArrayList;
        //    34: dup            
        //    35: aload_1         /* $this$map$iv */
        //    36: bipush          10
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    41: invokespecial   java/util/ArrayList.<init>:(I)V
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          destination$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$mapTo
        //    52: aload_3         /* $this$mapTo$iv$iv */
        //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    58: astore          6
        //    60: aload           6
        //    62: invokeinterface java/util/Iterator.hasNext:()Z
        //    67: ifeq            117
        //    70: aload           6
        //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    77: astore          item$iv$iv
        //    79: aload           destination$iv$iv
        //    81: aload           item$iv$iv
        //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    86: astore          8
        //    88: astore          10
        //    90: iconst_0       
        //    91: istore          $i$a$-map-KTypeParameterImpl$upperBounds$2$1
        //    93: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;
        //    96: dup            
        //    97: aload           p0
        //    99: aconst_null    
        //   100: iconst_2       
        //   101: aconst_null    
        //   102: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   105: aload           10
        //   107: swap           
        //   108: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            60
        //   117: aload           destination$iv$iv
        //   119: checkcast       Ljava/util/List;
        //   122: nop            
        //   123: areturn        
        //    StackMapTable: 00 02 FF 00 3C 00 07 00 00 00 00 07 01 4A 00 07 01 50 00 00 F9 00 38
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;")) };
    }
}

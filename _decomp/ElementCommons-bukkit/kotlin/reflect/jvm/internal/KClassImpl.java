// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import java.lang.reflect.Type;
import java.lang.reflect.Field;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.KVisibility;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.KCallable;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.reflect.KClass;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u00052\u00020\u0006:\u0001eB\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020.0&2\u0006\u0010/\u001a\u000200H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002020&2\u0006\u0010/\u001a\u000200H\u0016J\u0012\u00103\u001a\u0004\u0018\u00010.2\u0006\u00104\u001a\u000205H\u0016J\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0002H\u0016J\u0013\u0010]\u001a\u00020E2\b\u0010^\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010_\u001a\u000205H\u0016J\b\u0010`\u001a\u000207H\u0016J\u0018\u0010a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020cH\u0002J\u0018\u0010d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020cH\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\u0012\u0012\u000e\u0012\f0\u000fR\b\u0012\u0004\u0012\u00028\u00000\u00000\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u001e\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020+0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0016\u00106\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000=0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010)R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010)R\u0016\u0010A\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u001aR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001aR\"\u0010M\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u001aR\u0016\u0010O\u001a\u0004\u0018\u00010P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010TR\u0014\u0010V\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0014\u0010W\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010TR\u0014\u0010X\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010TR\u0014\u0010Y\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010TR\u0014\u0010Z\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010TR\u0014\u0010[\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010TR\u0014\u0010\\\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010T¨\u0006f" }, d2 = { "Lkotlin/reflect/jvm/internal/KClassImpl;", "T", "", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "jClass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getJClass", "()Ljava/lang/Class;", "data", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "getData", "()Lkotlin/Lazy;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "classId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "memberScope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "staticScope", "getStaticScope$kotlin_reflection", "members", "", "Lkotlin/reflect/KCallable;", "getMembers", "()Ljava/util/Collection;", "constructorDescriptors", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "getProperties", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "getLocalProperty", "index", "", "simpleName", "", "getSimpleName", "()Ljava/lang/String;", "qualifiedName", "getQualifiedName", "constructors", "Lkotlin/reflect/KFunction;", "getConstructors", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "isInstance", "", "value", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "sealedSubclasses", "getSealedSubclasses", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "isFinal", "()Z", "isOpen", "isAbstract", "isSealed", "isData", "isInner", "isCompanion", "isFun", "isValue", "equals", "other", "hashCode", "toString", "createSyntheticClassOrFail", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "createSyntheticClass", "Data", "kotlin-reflection" })
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl
{
    @NotNull
    private final Class<T> jClass;
    @NotNull
    private final Lazy<Data> data;
    
    public KClassImpl(@NotNull final Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<? extends Data>)new KClassImpl$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    public Class<T> getJClass() {
        return this.jClass;
    }
    
    @NotNull
    public final Lazy<Data> getData() {
        return this.data;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getDescriptor() {
        return this.data.getValue().getDescriptor();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.data.getValue().getAnnotations();
    }
    
    private final ClassId getClassId() {
        return RuntimeTypeMapper.INSTANCE.mapJvmClassToKotlinClassId(this.getJClass());
    }
    
    @NotNull
    public final MemberScope getMemberScope$kotlin_reflection() {
        return this.getDescriptor().getDefaultType().getMemberScope();
    }
    
    @NotNull
    public final MemberScope getStaticScope$kotlin_reflection() {
        final MemberScope staticScope = this.getDescriptor().getStaticScope();
        Intrinsics.checkNotNullExpressionValue(staticScope, "getStaticScope(...)");
        return staticScope;
    }
    
    @NotNull
    @Override
    public Collection<KCallable<?>> getMembers() {
        return (Collection<KCallable<?>>)this.data.getValue().getAllMembers();
    }
    
    @NotNull
    @Override
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        final ClassDescriptor descriptor = this.getDescriptor();
        if (descriptor.getKind() == ClassKind.INTERFACE || descriptor.getKind() == ClassKind.OBJECT) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        final Collection<ClassConstructorDescriptor> constructors = descriptor.getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
        return (Collection<ConstructorDescriptor>)constructors;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getProperties(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this.getMemberScope$kotlin_reflection().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION), (Iterable<?>)this.getStaticScope$kotlin_reflection().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION));
    }
    
    @NotNull
    @Override
    public Collection<FunctionDescriptor> getFunctions(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this.getMemberScope$kotlin_reflection().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION), (Iterable<?>)this.getStaticScope$kotlin_reflection().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION));
    }
    
    @Nullable
    @Override
    public PropertyDescriptor getLocalProperty(final int index) {
        if (Intrinsics.areEqual(this.getJClass().getSimpleName(), "DefaultImpls")) {
            final Class<?> declaringClass = this.getJClass().getDeclaringClass();
            if (declaringClass != null) {
                final Class interfaceClass = declaringClass;
                final int n = 0;
                if (interfaceClass.isInterface()) {
                    final KClass<Object> kotlinClass = JvmClassMappingKt.getKotlinClass((Class<Object>)interfaceClass);
                    Intrinsics.checkNotNull(kotlinClass, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    return ((KClassImpl)kotlinClass).getLocalProperty(index);
                }
            }
        }
        final ClassDescriptor descriptor2 = this.getDescriptor();
        final DeserializedClassDescriptor deserializedClassDescriptor = (descriptor2 instanceof DeserializedClassDescriptor) ? ((DeserializedClassDescriptor)descriptor2) : null;
        PropertyDescriptor propertyDescriptor;
        if (deserializedClassDescriptor != null) {
            final DeserializedClassDescriptor descriptor = deserializedClassDescriptor;
            final int n2 = 0;
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = descriptor.getClassProto();
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable = JvmProtoBuf.classLocalVariable;
            Intrinsics.checkNotNullExpressionValue(classLocalVariable, "classLocalVariable");
            final ProtoBuf.Property property = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, List<ProtoBuf.Property>>)classLocalVariable, index);
            if (property != null) {
                final ProtoBuf.Property proto = property;
                final int n3 = 0;
                propertyDescriptor = UtilKt.deserializeToDescriptor(this.getJClass(), (MessageLite)proto, descriptor.getC().getNameResolver(), descriptor.getC().getTypeTable(), descriptor.getMetadataVersion(), (Function2<? super MemberDeserializer, ? super MessageLite, ? extends PropertyDescriptor>)KClassImpl$getLocalProperty$2$1.KClassImpl$getLocalProperty$2$1$1.INSTANCE);
            }
            else {
                propertyDescriptor = null;
            }
        }
        else {
            propertyDescriptor = null;
        }
        return propertyDescriptor;
    }
    
    @Nullable
    @Override
    public String getSimpleName() {
        return this.data.getValue().getSimpleName();
    }
    
    @Nullable
    @Override
    public String getQualifiedName() {
        return this.data.getValue().getQualifiedName();
    }
    
    @NotNull
    @Override
    public Collection<KFunction<T>> getConstructors() {
        return this.data.getValue().getConstructors();
    }
    
    @NotNull
    @Override
    public Collection<KClass<?>> getNestedClasses() {
        return this.data.getValue().getNestedClasses();
    }
    
    @Nullable
    @Override
    public T getObjectInstance() {
        return this.data.getValue().getObjectInstance();
    }
    
    @Override
    public boolean isInstance(@Nullable final Object value) {
        final Integer functionClassArity = ReflectClassUtilKt.getFunctionClassArity(this.getJClass());
        if (functionClassArity != null) {
            final int arity = functionClassArity.intValue();
            final int n = 0;
            return TypeIntrinsics.isFunctionOfArity(value, arity);
        }
        Class<?> clazz;
        if ((clazz = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass())) == null) {
            clazz = this.getJClass();
        }
        return clazz.isInstance(value);
    }
    
    @NotNull
    @Override
    public List<KTypeParameter> getTypeParameters() {
        return this.data.getValue().getTypeParameters();
    }
    
    @NotNull
    @Override
    public List<KType> getSupertypes() {
        return this.data.getValue().getSupertypes();
    }
    
    @NotNull
    @Override
    public List<KClass<? extends T>> getSealedSubclasses() {
        return this.data.getValue().getSealedSubclasses();
    }
    
    @Nullable
    @Override
    public KVisibility getVisibility() {
        final DescriptorVisibility visibility = this.getDescriptor().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return UtilKt.toKVisibility(visibility);
    }
    
    @Override
    public boolean isFinal() {
        return this.getDescriptor().getModality() == Modality.FINAL;
    }
    
    @Override
    public boolean isOpen() {
        return this.getDescriptor().getModality() == Modality.OPEN;
    }
    
    @Override
    public boolean isAbstract() {
        return this.getDescriptor().getModality() == Modality.ABSTRACT;
    }
    
    @Override
    public boolean isSealed() {
        return this.getDescriptor().getModality() == Modality.SEALED;
    }
    
    @Override
    public boolean isData() {
        return this.getDescriptor().isData();
    }
    
    @Override
    public boolean isInner() {
        return this.getDescriptor().isInner();
    }
    
    @Override
    public boolean isCompanion() {
        return this.getDescriptor().isCompanionObject();
    }
    
    @Override
    public boolean isFun() {
        return this.getDescriptor().isFun();
    }
    
    @Override
    public boolean isValue() {
        return this.getDescriptor().isValue();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KClassImpl && Intrinsics.areEqual(JvmClassMappingKt.getJavaObjectType((KClass<Object>)this), JvmClassMappingKt.getJavaObjectType((KClass<Object>)other));
    }
    
    @Override
    public int hashCode() {
        return JvmClassMappingKt.getJavaObjectType((KClass<Object>)this).hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: ldc_w           "class "
        //    10: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    13: aload_0         /* this */
        //    14: invokespecial   kotlin/reflect/jvm/internal/KClassImpl.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    17: astore_1       
        //    18: astore          6
        //    20: iconst_0       
        //    21: istore_2        /* $i$a$-let-KClassImpl$toString$1 */
        //    22: aload_1         /* classId */
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: astore_3        /* packageFqName */
        //    27: aload_3         /* packageFqName */
        //    28: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.isRoot:()Z
        //    31: ifeq            40
        //    34: ldc_w           ""
        //    37: goto            62
        //    40: new             Ljava/lang/StringBuilder;
        //    43: dup            
        //    44: invokespecial   java/lang/StringBuilder.<init>:()V
        //    47: aload_3         /* packageFqName */
        //    48: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: bipush          46
        //    56: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    59: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    62: astore          packagePrefix
        //    64: aload_1         /* classId */
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getRelativeClassName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    68: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    71: bipush          46
        //    73: bipush          36
        //    75: iconst_0       
        //    76: iconst_4       
        //    77: aconst_null    
        //    78: invokestatic    kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //    81: astore          classSuffix
        //    83: new             Ljava/lang/StringBuilder;
        //    86: dup            
        //    87: invokespecial   java/lang/StringBuilder.<init>:()V
        //    90: aload           packagePrefix
        //    92: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    95: aload           classSuffix
        //    97: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   100: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   103: aload           6
        //   105: swap           
        //   106: nop            
        //   107: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   110: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   113: areturn        
        //    StackMapTable: 00 02 FF 00 28 00 07 00 07 01 F3 00 07 01 F9 00 00 07 01 E8 00 00 FF 00 15 00 07 00 07 01 F3 00 00 00 00 07 01 E8 00 01 07 02 07
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ClassDescriptor createSyntheticClassOrFail(final ClassId classId, final RuntimeModuleData moduleData) {
        if (this.getJClass().isSynthetic()) {
            return this.createSyntheticClass(classId, moduleData);
        }
        final ReflectKotlinClass create = ReflectKotlinClass.Factory.create(this.getJClass());
        KotlinClassHeader.Kind kind2 = null;
        Label_0046: {
            if (create != null) {
                final KotlinClassHeader classHeader = create.getClassHeader();
                if (classHeader != null) {
                    kind2 = classHeader.getKind();
                    break Label_0046;
                }
            }
            kind2 = null;
        }
        final KotlinClassHeader.Kind kind3;
        final KotlinClassHeader.Kind kind = kind3 = kind2;
        switch ((kind3 == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[kind3.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4: {
                return this.createSyntheticClass(classId, moduleData);
            }
            case 5: {
                throw new KotlinReflectionInternalError("Unknown class: " + this.getJClass() + " (kind = " + kind + ')');
            }
            case -1:
            case 6: {
                throw new KotlinReflectionInternalError("Unresolved class: " + this.getJClass() + " (kind = " + kind + ')');
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
    
    private final ClassDescriptor createSyntheticClass(final ClassId classId, final RuntimeModuleData moduleData) {
        final ClassDescriptorImpl descriptor;
        final ClassDescriptorImpl classDescriptorImpl = descriptor = new ClassDescriptorImpl(new EmptyPackageFragmentDescriptor(moduleData.getModule(), classId.getPackageFqName()), classId.getShortClassName(), Modality.FINAL, ClassKind.CLASS, (Collection<KotlinType>)CollectionsKt__CollectionsJVMKt.listOf(moduleData.getModule().getBuiltIns().getAny().getDefaultType()), SourceElement.NO_SOURCE, (boolean)(0 != 0), moduleData.getDeserialization().getStorageManager());
        final int n = 0;
        descriptor.initialize((MemberScope)new KClassImpl$createSyntheticClass$1.KClassImpl$createSyntheticClass$1$1(descriptor, moduleData.getDeserialization().getStorageManager()), SetsKt__SetsKt.emptySet(), null);
        return classDescriptorImpl;
    }
    
    private static final Data data$lambda$0(final KClassImpl this$0) {
        return new Data();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\u0014R-\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b#\u0010\n\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b&\u0010\"R#\u0010(\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b)\u0010 \u001a\u0004\b*\u0010+R!\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b0\u0010\u000fR!\u00102\u001a\b\u0012\u0004\u0012\u0002030\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b4\u0010\u000fR)\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000%0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\n\u001a\u0004\b7\u0010\u000fR%\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\n\u001a\u0004\b;\u0010\"R%\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b>\u0010\"R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\n\u001a\u0004\bA\u0010\"R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bD\u0010\"R%\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\n\u001a\u0004\bG\u0010\"R%\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\n\u001a\u0004\bJ\u0010\"R%\u0010L\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\n\u001a\u0004\bM\u0010\"R%\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\n\u001a\u0004\bP\u0010\"¨\u0006R" }, d2 = { "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "simpleName", "", "getSimpleName", "()Ljava/lang/String;", "simpleName$delegate", "qualifiedName", "getQualifiedName", "qualifiedName$delegate", "calculateLocalClassName", "jClass", "Ljava/lang/Class;", "constructors", "", "Lkotlin/reflect/KFunction;", "getConstructors$annotations", "()V", "getConstructors", "()Ljava/util/Collection;", "constructors$delegate", "nestedClasses", "Lkotlin/reflect/KClass;", "getNestedClasses", "nestedClasses$delegate", "objectInstance", "getObjectInstance$annotations", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance$delegate", "Lkotlin/Lazy;", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters$delegate", "supertypes", "Lkotlin/reflect/KType;", "getSupertypes", "supertypes$delegate", "sealedSubclasses", "getSealedSubclasses", "sealedSubclasses$delegate", "declaredNonStaticMembers", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getDeclaredNonStaticMembers", "declaredNonStaticMembers$delegate", "declaredStaticMembers", "getDeclaredStaticMembers", "declaredStaticMembers$delegate", "inheritedNonStaticMembers", "getInheritedNonStaticMembers", "inheritedNonStaticMembers$delegate", "inheritedStaticMembers", "getInheritedStaticMembers", "inheritedStaticMembers$delegate", "allNonStaticMembers", "getAllNonStaticMembers", "allNonStaticMembers$delegate", "allStaticMembers", "getAllStaticMembers", "allStaticMembers$delegate", "declaredMembers", "getDeclaredMembers", "declaredMembers$delegate", "allMembers", "getAllMembers", "allMembers$delegate", "kotlin-reflection" })
    @SourceDebugExtension({ "SMAP\nKClassImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1557#2:362\n1628#2,3:363\n827#2:366\n855#2,2:367\n1611#2,9:369\n1863#2:378\n1864#2:381\n1620#2:382\n1557#2:383\n1628#2,3:384\n1628#2,3:387\n1734#2,3:390\n1611#2,9:393\n1863#2:402\n1864#2:404\n1620#2:405\n1#3:379\n1#3:380\n1#3:403\n*S KotlinDebug\n*F\n+ 1 KClassImpl.kt\nkotlin/reflect/jvm/internal/KClassImpl$Data\n*L\n105#1:362\n105#1:363,3\n111#1:366\n111#1:367,2\n112#1:369,9\n112#1:378\n112#1:381\n112#1:382\n132#1:383\n132#1:384,3\n138#1:387,3\n155#1:390,3\n165#1:393,9\n165#1:402\n165#1:404\n165#1:405\n112#1:380\n165#1:403\n*E\n" })
    public final class Data extends KDeclarationContainerImpl.Data
    {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal descriptor$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal annotations$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal simpleName$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal qualifiedName$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal constructors$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal nestedClasses$delegate;
        @NotNull
        private final Lazy objectInstance$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal typeParameters$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal supertypes$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal sealedSubclasses$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal declaredNonStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal declaredStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal inheritedNonStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal inheritedStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allNonStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allStaticMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal declaredMembers$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal allMembers$delegate;
        
        public Data() {
            this.descriptor$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$0(KClassImpl.this));
            this.annotations$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$1(this));
            this.simpleName$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$2(KClassImpl.this, this));
            this.qualifiedName$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$3(KClassImpl.this));
            this.constructors$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$4(KClassImpl.this));
            this.nestedClasses$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$5(this));
            this.objectInstance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new KClassImpl$Data$$Lambda$6(this, KClassImpl.this));
            this.typeParameters$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$7(this, KClassImpl.this));
            this.supertypes$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$8(this, KClassImpl.this));
            this.sealedSubclasses$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$9(this));
            this.declaredNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$10(KClassImpl.this));
            this.declaredStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$11(KClassImpl.this));
            this.inheritedNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$12(KClassImpl.this));
            this.inheritedStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$13(KClassImpl.this));
            this.allNonStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$14(this));
            this.allStaticMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$15(this));
            this.declaredMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$16(this));
            this.allMembers$delegate = ReflectProperties.lazySoft((Function0<Object>)new KClassImpl$Data$$Lambda$17(this));
        }
        
        @NotNull
        public final ClassDescriptor getDescriptor() {
            final Object value = this.descriptor$delegate.getValue(this, Data.$$delegatedProperties[0]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ClassDescriptor)value;
        }
        
        @NotNull
        public final List<Annotation> getAnnotations() {
            final Object value = this.annotations$delegate.getValue(this, Data.$$delegatedProperties[1]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (List<Annotation>)value;
        }
        
        @Nullable
        public final String getSimpleName() {
            return (String)this.simpleName$delegate.getValue(this, Data.$$delegatedProperties[2]);
        }
        
        @Nullable
        public final String getQualifiedName() {
            return (String)this.qualifiedName$delegate.getValue(this, Data.$$delegatedProperties[3]);
        }
        
        private final String calculateLocalClassName(final Class<?> jClass) {
            final String name = jClass.getSimpleName();
            final Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                final Method method = enclosingMethod;
                final int n = 0;
                Intrinsics.checkNotNull(name);
                return StringsKt__StringsKt.substringAfter$default(name, method.getName() + '$', null, 2, null);
            }
            final Constructor enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                final Constructor constructor = enclosingConstructor;
                final int n2 = 0;
                Intrinsics.checkNotNull(name);
                return StringsKt__StringsKt.substringAfter$default(name, constructor.getName() + '$', null, 2, null);
            }
            Intrinsics.checkNotNull(name);
            return StringsKt__StringsKt.substringAfter$default(name, '$', null, 2, null);
        }
        
        @NotNull
        public final Collection<KFunction<T>> getConstructors() {
            final Object value = this.constructors$delegate.getValue(this, Data.$$delegatedProperties[4]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KFunction<T>>)value;
        }
        
        @NotNull
        public final Collection<KClass<?>> getNestedClasses() {
            final Object value = this.nestedClasses$delegate.getValue(this, Data.$$delegatedProperties[5]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KClass<?>>)value;
        }
        
        @Nullable
        public final T getObjectInstance() {
            return this.objectInstance$delegate.getValue();
        }
        
        @NotNull
        public final List<KTypeParameter> getTypeParameters() {
            final Object value = this.typeParameters$delegate.getValue(this, Data.$$delegatedProperties[6]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (List<KTypeParameter>)value;
        }
        
        @NotNull
        public final List<KType> getSupertypes() {
            final Object value = this.supertypes$delegate.getValue(this, Data.$$delegatedProperties[7]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (List<KType>)value;
        }
        
        @NotNull
        public final List<KClass<? extends T>> getSealedSubclasses() {
            final Object value = this.sealedSubclasses$delegate.getValue(this, Data.$$delegatedProperties[8]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (List<KClass<? extends T>>)value;
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getDeclaredNonStaticMembers() {
            final Object value = this.declaredNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[9]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        private final Collection<KCallableImpl<?>> getDeclaredStaticMembers() {
            final Object value = this.declaredStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[10]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        private final Collection<KCallableImpl<?>> getInheritedNonStaticMembers() {
            final Object value = this.inheritedNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[11]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        private final Collection<KCallableImpl<?>> getInheritedStaticMembers() {
            final Object value = this.inheritedStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[12]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllNonStaticMembers() {
            final Object value = this.allNonStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[13]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllStaticMembers() {
            final Object value = this.allStaticMembers$delegate.getValue(this, Data.$$delegatedProperties[14]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getDeclaredMembers() {
            final Object value = this.declaredMembers$delegate.getValue(this, Data.$$delegatedProperties[15]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getAllMembers() {
            final Object value = this.allMembers$delegate.getValue(this, Data.$$delegatedProperties[16]);
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Collection<KCallableImpl<?>>)value;
        }
        
        private static final ClassDescriptor descriptor_delegate$lambda$0(final KClassImpl this$0) {
            final ClassId classId = this$0.getClassId();
            final RuntimeModuleData moduleData = this$0.getData().getValue().getModuleData();
            final ModuleDescriptor module = moduleData.getModule();
            final ClassDescriptor descriptor = (classId.isLocal() && this$0.getJClass().isAnnotationPresent(Metadata.class)) ? moduleData.getDeserialization().deserializeClass(classId) : FindClassInModuleKt.findClassAcrossModuleDependencies(module, classId);
            ClassDescriptor access$createSyntheticClassOrFail;
            if ((access$createSyntheticClassOrFail = descriptor) == null) {
                access$createSyntheticClassOrFail = this$0.createSyntheticClassOrFail(classId, moduleData);
            }
            return access$createSyntheticClassOrFail;
        }
        
        private static final List annotations_delegate$lambda$1(final Data this$0) {
            return UtilKt.computeAnnotations(this$0.getDescriptor());
        }
        
        private static final String simpleName_delegate$lambda$2(final KClassImpl this$0, final Data this$1) {
            if (this$0.getJClass().isAnonymousClass()) {
                return null;
            }
            final ClassId classId = this$0.getClassId();
            String s;
            if (classId.isLocal()) {
                s = this$1.calculateLocalClassName(this$0.getJClass());
            }
            else {
                Intrinsics.checkNotNullExpressionValue(s = classId.getShortClassName().asString(), "asString(...)");
            }
            return s;
        }
        
        private static final String qualifiedName_delegate$lambda$3(final KClassImpl this$0) {
            if (this$0.getJClass().isAnonymousClass()) {
                return null;
            }
            final ClassId classId = this$0.getClassId();
            return classId.isLocal() ? null : classId.asSingleFqName().asString();
        }
        
        private static final List constructors_delegate$lambda$7(final KClassImpl this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getConstructorDescriptors:()Ljava/util/Collection;
            //     4: checkcast       Ljava/lang/Iterable;
            //     7: astore_1        /* $this$map$iv */
            //     8: iconst_0       
            //     9: istore_2        /* $i$f$map */
            //    10: aload_1         /* $this$map$iv */
            //    11: astore_3       
            //    12: new             Ljava/util/ArrayList;
            //    15: dup            
            //    16: aload_1         /* $this$map$iv */
            //    17: bipush          10
            //    19: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    22: invokespecial   java/util/ArrayList.<init>:(I)V
            //    25: checkcast       Ljava/util/Collection;
            //    28: astore          destination$iv$iv
            //    30: iconst_0       
            //    31: istore          $i$f$mapTo
            //    33: aload_3         /* $this$mapTo$iv$iv */
            //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    39: astore          6
            //    41: aload           6
            //    43: invokeinterface java/util/Iterator.hasNext:()Z
            //    48: ifeq            105
            //    51: aload           6
            //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    58: astore          item$iv$iv
            //    60: aload           destination$iv$iv
            //    62: aload           item$iv$iv
            //    64: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
            //    67: astore          8
            //    69: astore          10
            //    71: iconst_0       
            //    72: istore          $i$a$-map-KClassImpl$Data$constructors$2$1
            //    74: new             Lkotlin/reflect/jvm/internal/KFunctionImpl;
            //    77: dup            
            //    78: aload_0         /* this$0 */
            //    79: checkcast       Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;
            //    82: aload           descriptor
            //    84: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
            //    87: invokespecial   kotlin/reflect/jvm/internal/KFunctionImpl.<init>:(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)V
            //    90: checkcast       Lkotlin/reflect/KFunction;
            //    93: aload           10
            //    95: swap           
            //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   101: pop            
            //   102: goto            41
            //   105: aload           destination$iv$iv
            //   107: checkcast       Ljava/util/List;
            //   110: nop            
            //   111: areturn        
            //    StackMapTable: 00 02 FF 00 29 00 07 07 00 65 00 00 00 07 01 47 00 07 01 D1 00 00 FF 00 3F 00 05 00 00 00 00 07 01 47 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final List nestedClasses_delegate$lambda$10(final Data this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedInnerClassesScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //     9: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
            //    12: aconst_null    
            //    13: aconst_null    
            //    14: iconst_3       
            //    15: aconst_null    
            //    16: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
            //    19: checkcast       Ljava/lang/Iterable;
            //    22: astore_1        /* $this$filterNot$iv */
            //    23: iconst_0       
            //    24: istore_2        /* $i$f$filterNot */
            //    25: aload_1         /* $this$filterNot$iv */
            //    26: astore_3       
            //    27: new             Ljava/util/ArrayList;
            //    30: dup            
            //    31: invokespecial   java/util/ArrayList.<init>:()V
            //    34: checkcast       Ljava/util/Collection;
            //    37: astore          destination$iv$iv
            //    39: iconst_0       
            //    40: istore          $i$f$filterNotTo
            //    42: aload_3         /* $this$filterNotTo$iv$iv */
            //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    48: astore          6
            //    50: aload           6
            //    52: invokeinterface java/util/Iterator.hasNext:()Z
            //    57: ifeq            100
            //    60: aload           6
            //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    67: astore          element$iv$iv
            //    69: aload           element$iv$iv
            //    71: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    74: astore          p0
            //    76: iconst_0       
            //    77: istore          $i$a$-filterNot-KClassImpl$Data$nestedClasses$2$1
            //    79: aload           p0
            //    81: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.isEnumEntry:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
            //    84: ifne            50
            //    87: aload           destination$iv$iv
            //    89: aload           element$iv$iv
            //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    96: pop            
            //    97: goto            50
            //   100: aload           destination$iv$iv
            //   102: checkcast       Ljava/util/List;
            //   105: nop            
            //   106: checkcast       Ljava/lang/Iterable;
            //   109: astore_1       
            //   110: nop            
            //   111: iconst_0       
            //   112: istore_2        /* $i$f$mapNotNull */
            //   113: aload_1         /* $this$mapNotNull$iv */
            //   114: astore_3       
            //   115: new             Ljava/util/ArrayList;
            //   118: dup            
            //   119: invokespecial   java/util/ArrayList.<init>:()V
            //   122: checkcast       Ljava/util/Collection;
            //   125: astore          destination$iv$iv
            //   127: iconst_0       
            //   128: istore          $i$f$mapNotNullTo
            //   130: aload_3         /* $this$mapNotNullTo$iv$iv */
            //   131: astore          $this$forEach$iv$iv$iv
            //   133: iconst_0       
            //   134: istore          $i$f$forEach
            //   136: aload           $this$forEach$iv$iv$iv
            //   138: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   143: astore          8
            //   145: aload           8
            //   147: invokeinterface java/util/Iterator.hasNext:()Z
            //   152: ifeq            264
            //   155: aload           8
            //   157: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   162: astore          element$iv$iv$iv
            //   164: aload           element$iv$iv$iv
            //   166: astore          element$iv$iv
            //   168: iconst_0       
            //   169: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   171: aload           element$iv$iv
            //   173: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   176: astore          nestedClass
            //   178: iconst_0       
            //   179: istore          $i$a$-mapNotNull-KClassImpl$Data$nestedClasses$2$2
            //   181: aload           nestedClass
            //   183: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   186: ifeq            197
            //   189: aload           nestedClass
            //   191: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   194: goto            198
            //   197: aconst_null    
            //   198: dup            
            //   199: ifnull          208
            //   202: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   205: goto            210
            //   208: pop            
            //   209: aconst_null    
            //   210: astore          jClass
            //   212: aload           jClass
            //   214: dup            
            //   215: ifnull          235
            //   218: astore          it
            //   220: iconst_0       
            //   221: istore          $i$a$-let-KClassImpl$Data$nestedClasses$2$2$1
            //   223: new             Lkotlin/reflect/jvm/internal/KClassImpl;
            //   226: dup            
            //   227: aload           it
            //   229: invokespecial   kotlin/reflect/jvm/internal/KClassImpl.<init>:(Ljava/lang/Class;)V
            //   232: goto            237
            //   235: pop            
            //   236: aconst_null    
            //   237: dup            
            //   238: ifnull          259
            //   241: astore          it$iv$iv
            //   243: iconst_0       
            //   244: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   246: aload           destination$iv$iv
            //   248: aload           it$iv$iv
            //   250: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   255: pop            
            //   256: goto            260
            //   259: pop            
            //   260: nop            
            //   261: goto            145
            //   264: nop            
            //   265: aload           destination$iv$iv
            //   267: checkcast       Ljava/util/List;
            //   270: nop            
            //   271: areturn        
            //    StackMapTable: 00 0C FF 00 32 00 07 00 00 00 00 07 01 47 00 07 01 D1 00 00 F9 00 31 FF 00 2C 00 09 00 00 00 00 07 01 47 00 00 00 07 01 D1 00 00 33 40 07 01 04 49 07 01 04 41 07 01 0E 58 07 01 0E 41 07 00 65 55 07 00 65 00 FF 00 03 00 05 00 00 00 00 07 01 47 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Object objectInstance_delegate$lambda$11(final Data this$0, final KClassImpl this$1) {
            final ClassDescriptor descriptor = this$0.getDescriptor();
            if (descriptor.getKind() != ClassKind.OBJECT) {
                return null;
            }
            final Field field = (descriptor.isCompanionObject() && !CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(CompanionObjectMapping.INSTANCE, descriptor)) ? this$1.getJClass().getEnclosingClass().getDeclaredField(descriptor.getName().asString()) : this$1.getJClass().getDeclaredField("INSTANCE");
            final Object value = field.get(null);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
            return value;
        }
        
        private static final List typeParameters_delegate$lambda$13(final Data this$0, final KClassImpl this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //     9: dup            
            //    10: ldc_w           "getDeclaredTypeParameters(...)"
            //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    16: checkcast       Ljava/lang/Iterable;
            //    19: astore_2        /* $this$map$iv */
            //    20: iconst_0       
            //    21: istore_3        /* $i$f$map */
            //    22: aload_2         /* $this$map$iv */
            //    23: astore          4
            //    25: new             Ljava/util/ArrayList;
            //    28: dup            
            //    29: aload_2         /* $this$map$iv */
            //    30: bipush          10
            //    32: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    35: invokespecial   java/util/ArrayList.<init>:(I)V
            //    38: checkcast       Ljava/util/Collection;
            //    41: astore          destination$iv$iv
            //    43: iconst_0       
            //    44: istore          $i$f$mapTo
            //    46: aload           $this$mapTo$iv$iv
            //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    53: astore          7
            //    55: aload           7
            //    57: invokeinterface java/util/Iterator.hasNext:()Z
            //    62: ifeq            118
            //    65: aload           7
            //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    72: astore          item$iv$iv
            //    74: aload           destination$iv$iv
            //    76: aload           item$iv$iv
            //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //    81: astore          9
            //    83: astore          11
            //    85: iconst_0       
            //    86: istore          $i$a$-map-KClassImpl$Data$typeParameters$2$1
            //    88: new             Lkotlin/reflect/jvm/internal/KTypeParameterImpl;
            //    91: dup            
            //    92: aload_1         /* this$1 */
            //    93: checkcast       Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
            //    96: aload           descriptor
            //    98: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   101: aload           descriptor
            //   103: invokespecial   kotlin/reflect/jvm/internal/KTypeParameterImpl.<init>:(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
            //   106: aload           11
            //   108: swap           
            //   109: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   114: pop            
            //   115: goto            55
            //   118: aload           destination$iv$iv
            //   120: checkcast       Ljava/util/List;
            //   123: nop            
            //   124: areturn        
            //    StackMapTable: 00 02 FF 00 37 00 08 00 07 00 65 00 00 00 07 01 47 00 07 01 D1 00 00 FF 00 3E 00 06 00 00 00 00 00 07 01 47 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Type supertypes_delegate$lambda$18$lambda$15$lambda$14(final KotlinType $kotlinType, final Data this$0, final KClassImpl this$1) {
            final ClassifierDescriptor superClass = $kotlinType.getConstructor().getDeclarationDescriptor();
            if (!(superClass instanceof ClassDescriptor)) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + superClass);
            }
            final Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor)superClass);
            if (javaClass == null) {
                throw new KotlinReflectionInternalError("Unsupported superclass of " + this$0 + ": " + superClass);
            }
            final Class superJavaClass = javaClass;
            Type type;
            if (Intrinsics.areEqual(this$1.getJClass().getSuperclass(), superJavaClass)) {
                final Type genericSuperclass = this$1.getJClass().getGenericSuperclass();
                Intrinsics.checkNotNull(genericSuperclass);
                type = genericSuperclass;
            }
            else {
                final Class<?>[] interfaces = this$1.getJClass().getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                final int index = ArraysKt___ArraysKt.indexOf(interfaces, (Object)superJavaClass);
                if (index < 0) {
                    throw new KotlinReflectionInternalError("No superclass of " + this$0 + " in Java reflection for " + superClass);
                }
                final Type object = this$1.getJClass().getGenericInterfaces()[index];
                Intrinsics.checkNotNull(object);
                type = object;
            }
            return type;
        }
        
        private static final Type supertypes_delegate$lambda$18$lambda$17() {
            return Object.class;
        }
        
        private static final List supertypes_delegate$lambda$18(final Data this$0, final KClassImpl this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //     9: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
            //    14: dup            
            //    15: ldc_w           "getSupertypes(...)"
            //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    21: astore_2        /* kotlinTypes */
            //    22: new             Ljava/util/ArrayList;
            //    25: dup            
            //    26: aload_2         /* kotlinTypes */
            //    27: invokeinterface java/util/Collection.size:()I
            //    32: invokespecial   java/util/ArrayList.<init>:(I)V
            //    35: astore_3        /* result */
            //    36: aload_2         /* kotlinTypes */
            //    37: checkcast       Ljava/lang/Iterable;
            //    40: astore          $this$mapTo$iv
            //    42: iconst_0       
            //    43: istore          $i$f$mapTo
            //    45: aload           $this$mapTo$iv
            //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    52: astore          6
            //    54: aload           6
            //    56: invokeinterface java/util/Iterator.hasNext:()Z
            //    61: ifeq            139
            //    64: aload           6
            //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    71: astore          item$iv
            //    73: aload_3         /* result */
            //    74: checkcast       Ljava/util/Collection;
            //    77: aload           item$iv
            //    79: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    82: astore          8
            //    84: astore          11
            //    86: iconst_0       
            //    87: istore          $i$a$-mapTo-KClassImpl$Data$supertypes$2$1
            //    89: new             Lkotlin/reflect/jvm/internal/KTypeImpl;
            //    92: dup            
            //    93: aload           kotlinType
            //    95: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //    98: aload           kotlinType
            //   100: aload           kotlinType
            //   102: aload_0         /* this$0 */
            //   103: aload_1         /* this$1 */
            //   104: astore          12
            //   106: astore          13
            //   108: astore          14
            //   110: new             Lkotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$18;
            //   113: dup            
            //   114: aload           14
            //   116: aload           13
            //   118: aload           12
            //   120: invokespecial   kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$18.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/KClassImpl$Data;Lkotlin/reflect/jvm/internal/KClassImpl;)V
            //   123: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0;)V
            //   126: nop            
            //   127: aload           11
            //   129: swap           
            //   130: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   135: pop            
            //   136: goto            54
            //   139: aload_3         /* result */
            //   140: checkcast       Ljava/util/Collection;
            //   143: pop            
            //   144: aload_0         /* this$0 */
            //   145: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   148: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isSpecialClassWithNoSupertypes:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
            //   151: ifne            328
            //   154: aload_3         /* result */
            //   155: checkcast       Ljava/lang/Iterable;
            //   158: astore          $this$all$iv
            //   160: iconst_0       
            //   161: istore          $i$f$all
            //   163: aload           $this$all$iv
            //   165: instanceof      Ljava/util/Collection;
            //   168: ifeq            188
            //   171: aload           $this$all$iv
            //   173: checkcast       Ljava/util/Collection;
            //   176: invokeinterface java/util/Collection.isEmpty:()Z
            //   181: ifeq            188
            //   184: iconst_1       
            //   185: goto            277
            //   188: aload           $this$all$iv
            //   190: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   195: astore          6
            //   197: aload           6
            //   199: invokeinterface java/util/Iterator.hasNext:()Z
            //   204: ifeq            276
            //   207: aload           6
            //   209: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   214: astore          element$iv
            //   216: aload           element$iv
            //   218: checkcast       Lkotlin/reflect/jvm/internal/KTypeImpl;
            //   221: astore          it
            //   223: iconst_0       
            //   224: istore          $i$a$-all-KClassImpl$Data$supertypes$2$2
            //   226: aload           it
            //   228: invokevirtual   kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   231: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.getClassDescriptorForType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   234: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   239: dup            
            //   240: ldc_w           "getKind(...)"
            //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   246: astore          classKind
            //   248: aload           classKind
            //   250: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.INTERFACE:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   253: if_acmpeq       264
            //   256: aload           classKind
            //   258: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.ANNOTATION_CLASS:Lkotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   261: if_acmpne       268
            //   264: iconst_1       
            //   265: goto            269
            //   268: iconst_0       
            //   269: ifne            197
            //   272: iconst_0       
            //   273: goto            277
            //   276: iconst_1       
            //   277: ifeq            328
            //   280: aload_3         /* result */
            //   281: checkcast       Ljava/util/Collection;
            //   284: astore          4
            //   286: new             Lkotlin/reflect/jvm/internal/KTypeImpl;
            //   289: dup            
            //   290: aload_0         /* this$0 */
            //   291: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   294: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   297: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   303: dup            
            //   304: ldc_w           "getAnyType(...)"
            //   307: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   310: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   313: getstatic       kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$19.INSTANCE:Lkotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$19;
            //   316: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0;)V
            //   319: aload           4
            //   321: swap           
            //   322: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   327: pop            
            //   328: aload_3         /* result */
            //   329: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
            //   332: areturn        
            //    StackMapTable: 00 0A FF 00 36 00 07 07 00 02 07 00 65 00 07 01 C2 00 00 07 01 D1 00 00 FF 00 54 00 04 07 00 02 00 00 07 01 C2 00 00 FC 00 30 07 01 C0 FF 00 08 00 07 07 00 02 00 00 07 01 C2 00 00 07 01 D1 00 00 FB 00 42 03 40 01 F8 00 06 40 01 FF 00 32 00 04 00 00 00 07 01 C2 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final List sealedSubclasses_delegate$lambda$21(final Data this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getSealedSubclasses:()Ljava/util/Collection;
            //     9: dup            
            //    10: ldc_w           "getSealedSubclasses(...)"
            //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    16: checkcast       Ljava/lang/Iterable;
            //    19: astore_1        /* $this$mapNotNull$iv */
            //    20: iconst_0       
            //    21: istore_2        /* $i$f$mapNotNull */
            //    22: aload_1         /* $this$mapNotNull$iv */
            //    23: astore_3       
            //    24: new             Ljava/util/ArrayList;
            //    27: dup            
            //    28: invokespecial   java/util/ArrayList.<init>:()V
            //    31: checkcast       Ljava/util/Collection;
            //    34: astore          destination$iv$iv
            //    36: iconst_0       
            //    37: istore          $i$f$mapNotNullTo
            //    39: aload_3         /* $this$mapNotNullTo$iv$iv */
            //    40: astore          $this$forEach$iv$iv$iv
            //    42: iconst_0       
            //    43: istore          $i$f$forEach
            //    45: aload           $this$forEach$iv$iv$iv
            //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    52: astore          8
            //    54: aload           8
            //    56: invokeinterface java/util/Iterator.hasNext:()Z
            //    61: ifeq            157
            //    64: aload           8
            //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    71: astore          element$iv$iv$iv
            //    73: aload           element$iv$iv$iv
            //    75: astore          element$iv$iv
            //    77: iconst_0       
            //    78: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //    80: aload           element$iv$iv
            //    82: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    85: astore          subclass
            //    87: iconst_0       
            //    88: istore          $i$a$-mapNotNull-KClassImpl$Data$sealedSubclasses$2$1
            //    90: aload           subclass
            //    92: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            //    95: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    98: aload           subclass
            //   100: invokestatic    kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   103: astore          jClass
            //   105: aload           jClass
            //   107: dup            
            //   108: ifnull          128
            //   111: astore          it
            //   113: iconst_0       
            //   114: istore          $i$a$-let-KClassImpl$Data$sealedSubclasses$2$1$1
            //   116: new             Lkotlin/reflect/jvm/internal/KClassImpl;
            //   119: dup            
            //   120: aload           it
            //   122: invokespecial   kotlin/reflect/jvm/internal/KClassImpl.<init>:(Ljava/lang/Class;)V
            //   125: goto            130
            //   128: pop            
            //   129: aconst_null    
            //   130: dup            
            //   131: ifnull          152
            //   134: astore          it$iv$iv
            //   136: iconst_0       
            //   137: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   139: aload           destination$iv$iv
            //   141: aload           it$iv$iv
            //   143: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   148: pop            
            //   149: goto            153
            //   152: pop            
            //   153: nop            
            //   154: goto            54
            //   157: nop            
            //   158: aload           destination$iv$iv
            //   160: checkcast       Ljava/util/List;
            //   163: nop            
            //   164: areturn        
            //    StackMapTable: 00 06 FF 00 36 00 09 00 00 00 00 07 01 47 00 00 00 07 01 D1 00 00 F7 00 49 07 01 0E 41 07 00 65 55 07 00 65 00 FF 00 03 00 05 00 00 00 00 07 01 47 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Collection declaredNonStaticMembers_delegate$lambda$22(final KClassImpl this$0) {
            return this$0.getMembers(this$0.getMemberScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }
        
        private static final Collection declaredStaticMembers_delegate$lambda$23(final KClassImpl this$0) {
            return this$0.getMembers(this$0.getStaticScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }
        
        private static final Collection inheritedNonStaticMembers_delegate$lambda$24(final KClassImpl this$0) {
            return this$0.getMembers(this$0.getMemberScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }
        
        private static final Collection inheritedStaticMembers_delegate$lambda$25(final KClassImpl this$0) {
            return this$0.getMembers(this$0.getStaticScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }
        
        private static final List allNonStaticMembers_delegate$lambda$26(final Data this$0) {
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredNonStaticMembers(), (Iterable<?>)this$0.getInheritedNonStaticMembers());
        }
        
        private static final List allStaticMembers_delegate$lambda$27(final Data this$0) {
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredStaticMembers(), (Iterable<?>)this$0.getInheritedStaticMembers());
        }
        
        private static final List declaredMembers_delegate$lambda$28(final Data this$0) {
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredNonStaticMembers(), (Iterable<?>)this$0.getDeclaredStaticMembers());
        }
        
        private static final List allMembers_delegate$lambda$29(final Data this$0) {
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getAllNonStaticMembers(), (Iterable<?>)this$0.getAllStaticMembers());
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Data.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "annotations", "getAnnotations()Ljava/util/List;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "constructors", "getConstructors()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "supertypes", "getSupertypes()Ljava/util/List;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0)), Reflection.property1(new PropertyReference1Impl(Data.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0)) };
        }
    }
}

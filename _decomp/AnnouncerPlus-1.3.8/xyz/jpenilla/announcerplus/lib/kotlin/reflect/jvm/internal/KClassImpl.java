// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import java.lang.reflect.Type;
import java.lang.reflect.Field;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.lang.annotation.Annotation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000º\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u00052\u00020\u0006:\u0001eB\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020.0&2\u0006\u0010/\u001a\u000200H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002020&2\u0006\u0010/\u001a\u000200H\u0016J\u0012\u00103\u001a\u0004\u0018\u00010.2\u0006\u00104\u001a\u000205H\u0016J\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0002H\u0016J\u0013\u0010]\u001a\u00020E2\b\u0010^\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010_\u001a\u000205H\u0016J\b\u0010`\u001a\u000207H\u0016J\u0018\u0010a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020cH\u0002J\u0018\u0010d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020cH\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\u0012\u0012\u000e\u0012\f0\u000fR\b\u0012\u0004\u0012\u00028\u00000\u00000\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u001e\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020+0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0016\u00106\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000=0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010)R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010)R\u0016\u0010A\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u001aR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001aR\"\u0010M\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00040\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u001aR\u0016\u0010O\u001a\u0004\u0018\u00010P8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010TR\u0014\u0010V\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0014\u0010W\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010TR\u0014\u0010X\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010TR\u0014\u0010Y\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010TR\u0014\u0010Z\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010TR\u0014\u0010[\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010TR\u0014\u0010\\\u001a\u00020E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010T¨\u0006f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;", "T", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassifierImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "jClass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getJClass", "()Ljava/lang/Class;", "data", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data;", "getData", "()Lkotlin/Lazy;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "classId", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "memberScope", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "staticScope", "getStaticScope$kotlin_reflection", "members", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;", "getMembers", "()Ljava/util/Collection;", "constructorDescriptors", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "getProperties", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;", "getFunctions", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "getLocalProperty", "index", "", "simpleName", "", "getSimpleName", "()Ljava/lang/String;", "qualifiedName", "getQualifiedName", "constructors", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "getConstructors", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "isInstance", "", "value", "typeParameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;", "getTypeParameters", "supertypes", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getSupertypes", "sealedSubclasses", "getSealedSubclasses", "visibility", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "isFinal", "()Z", "isOpen", "isAbstract", "isSealed", "isData", "isInner", "isCompanion", "isFun", "isValue", "equals", "other", "hashCode", "toString", "createSyntheticClassOrFail", "moduleData", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "createSyntheticClass", "Data", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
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
        //    14: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl.getClassId:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    17: astore_1       
        //    18: astore          6
        //    20: iconst_0       
        //    21: istore_2        /* $i$a$-let-KClassImpl$toString$1 */
        //    22: aload_1         /* classId */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: astore_3        /* packageFqName */
        //    27: aload_3         /* packageFqName */
        //    28: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.isRoot:()Z
        //    31: ifeq            40
        //    34: ldc_w           ""
        //    37: goto            62
        //    40: new             Ljava/lang/StringBuilder;
        //    43: dup            
        //    44: invokespecial   java/lang/StringBuilder.<init>:()V
        //    47: aload_3         /* packageFqName */
        //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: bipush          46
        //    56: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    59: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    62: astore          packagePrefix
        //    64: aload_1         /* classId */
        //    65: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getRelativeClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    71: dup            
        //    72: ldc_w           "asString(...)"
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    78: bipush          46
        //    80: bipush          36
        //    82: iconst_0       
        //    83: iconst_4       
        //    84: aconst_null    
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.replace$default:(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
        //    88: astore          classSuffix
        //    90: new             Ljava/lang/StringBuilder;
        //    93: dup            
        //    94: invokespecial   java/lang/StringBuilder.<init>:()V
        //    97: aload           packagePrefix
        //    99: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   102: aload           classSuffix
        //   104: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   107: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   110: aload           6
        //   112: swap           
        //   113: nop            
        //   114: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   117: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   120: areturn        
        //    StackMapTable: 00 02 FF 00 28 00 07 00 07 01 F5 00 07 01 FB 00 00 07 01 EA 00 00 FF 00 15 00 07 00 07 01 F5 00 00 00 00 07 01 EA 00 01 07 02 09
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
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return new Data();
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\u0014R-\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b#\u0010\n\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\n\u001a\u0004\b&\u0010\"R#\u0010(\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b)\u0010 \u001a\u0004\b*\u0010+R!\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b0\u0010\u000fR!\u00102\u001a\b\u0012\u0004\u0012\u0002030\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b4\u0010\u000fR)\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000%0\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\n\u001a\u0004\b7\u0010\u000fR%\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\n\u001a\u0004\b;\u0010\"R%\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\n\u001a\u0004\b>\u0010\"R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\n\u001a\u0004\bA\u0010\"R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\n\u001a\u0004\bD\u0010\"R%\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\n\u001a\u0004\bG\u0010\"R%\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\n\u001a\u0004\bJ\u0010\"R%\u0010L\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\n\u001a\u0004\bM\u0010\"R%\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\n\u001a\u0004\bP\u0010\"¨\u0006R" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "simpleName", "", "getSimpleName", "()Ljava/lang/String;", "simpleName$delegate", "qualifiedName", "getQualifiedName", "qualifiedName$delegate", "calculateLocalClassName", "jClass", "Ljava/lang/Class;", "constructors", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "getConstructors$annotations", "()V", "getConstructors", "()Ljava/util/Collection;", "constructors$delegate", "nestedClasses", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "getNestedClasses", "nestedClasses$delegate", "objectInstance", "getObjectInstance$annotations", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "typeParameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters$delegate", "supertypes", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getSupertypes", "supertypes$delegate", "sealedSubclasses", "getSealedSubclasses", "sealedSubclasses$delegate", "declaredNonStaticMembers", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KCallableImpl;", "getDeclaredNonStaticMembers", "declaredNonStaticMembers$delegate", "declaredStaticMembers", "getDeclaredStaticMembers", "declaredStaticMembers$delegate", "inheritedNonStaticMembers", "getInheritedNonStaticMembers", "inheritedNonStaticMembers$delegate", "inheritedStaticMembers", "getInheritedStaticMembers", "inheritedStaticMembers$delegate", "allNonStaticMembers", "getAllNonStaticMembers", "allNonStaticMembers$delegate", "allStaticMembers", "getAllStaticMembers", "allStaticMembers$delegate", "declaredMembers", "getDeclaredMembers", "declaredMembers$delegate", "allMembers", "getAllMembers", "allMembers$delegate", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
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
            Intrinsics.checkNotNullParameter(this$0, "this$0");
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
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return UtilKt.computeAnnotations(this$0.getDescriptor());
        }
        
        private static final String simpleName_delegate$lambda$2(final KClassImpl this$0, final Data this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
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
            Intrinsics.checkNotNullParameter(this$0, "this$0");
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
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl.getConstructorDescriptors:()Ljava/util/Collection;
            //    11: checkcast       Ljava/lang/Iterable;
            //    14: astore_1        /* $this$map$iv */
            //    15: iconst_0       
            //    16: istore_2        /* $i$f$map */
            //    17: aload_1         /* $this$map$iv */
            //    18: astore_3       
            //    19: new             Ljava/util/ArrayList;
            //    22: dup            
            //    23: aload_1         /* $this$map$iv */
            //    24: bipush          10
            //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    29: invokespecial   java/util/ArrayList.<init>:(I)V
            //    32: checkcast       Ljava/util/Collection;
            //    35: astore          destination$iv$iv
            //    37: iconst_0       
            //    38: istore          $i$f$mapTo
            //    40: aload_3         /* $this$mapTo$iv$iv */
            //    41: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    46: astore          6
            //    48: aload           6
            //    50: invokeinterface java/util/Iterator.hasNext:()Z
            //    55: ifeq            112
            //    58: aload           6
            //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    65: astore          item$iv$iv
            //    67: aload           destination$iv$iv
            //    69: aload           item$iv$iv
            //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
            //    74: astore          8
            //    76: astore          10
            //    78: iconst_0       
            //    79: istore          $i$a$-map-KClassImpl$Data$constructors$2$1
            //    81: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl;
            //    84: dup            
            //    85: aload_0         /* this$0 */
            //    86: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;
            //    89: aload           descriptor
            //    91: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
            //    94: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KFunctionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)V
            //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;
            //   100: aload           10
            //   102: swap           
            //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   108: pop            
            //   109: goto            48
            //   112: aload           destination$iv$iv
            //   114: checkcast       Ljava/util/List;
            //   117: nop            
            //   118: areturn        
            //    StackMapTable: 00 02 FF 00 30 00 07 07 00 65 00 00 00 07 01 48 00 07 01 D7 00 00 FF 00 3F 00 05 00 00 00 00 07 01 48 00 00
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
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedInnerClassesScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    16: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
            //    19: aconst_null    
            //    20: aconst_null    
            //    21: iconst_3       
            //    22: aconst_null    
            //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
            //    26: checkcast       Ljava/lang/Iterable;
            //    29: astore_1        /* $this$filterNot$iv */
            //    30: iconst_0       
            //    31: istore_2        /* $i$f$filterNot */
            //    32: aload_1         /* $this$filterNot$iv */
            //    33: astore_3       
            //    34: new             Ljava/util/ArrayList;
            //    37: dup            
            //    38: invokespecial   java/util/ArrayList.<init>:()V
            //    41: checkcast       Ljava/util/Collection;
            //    44: astore          destination$iv$iv
            //    46: iconst_0       
            //    47: istore          $i$f$filterNotTo
            //    49: aload_3         /* $this$filterNotTo$iv$iv */
            //    50: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    55: astore          6
            //    57: aload           6
            //    59: invokeinterface java/util/Iterator.hasNext:()Z
            //    64: ifeq            107
            //    67: aload           6
            //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    74: astore          element$iv$iv
            //    76: aload           element$iv$iv
            //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    81: astore          p0
            //    83: iconst_0       
            //    84: istore          $i$a$-filterNot-KClassImpl$Data$nestedClasses$2$1
            //    86: aload           p0
            //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.isEnumEntry:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
            //    91: ifne            57
            //    94: aload           destination$iv$iv
            //    96: aload           element$iv$iv
            //    98: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   103: pop            
            //   104: goto            57
            //   107: aload           destination$iv$iv
            //   109: checkcast       Ljava/util/List;
            //   112: nop            
            //   113: checkcast       Ljava/lang/Iterable;
            //   116: astore_1       
            //   117: nop            
            //   118: iconst_0       
            //   119: istore_2        /* $i$f$mapNotNull */
            //   120: aload_1         /* $this$mapNotNull$iv */
            //   121: astore_3       
            //   122: new             Ljava/util/ArrayList;
            //   125: dup            
            //   126: invokespecial   java/util/ArrayList.<init>:()V
            //   129: checkcast       Ljava/util/Collection;
            //   132: astore          destination$iv$iv
            //   134: iconst_0       
            //   135: istore          $i$f$mapNotNullTo
            //   137: aload_3         /* $this$mapNotNullTo$iv$iv */
            //   138: astore          $this$forEach$iv$iv$iv
            //   140: iconst_0       
            //   141: istore          $i$f$forEach
            //   143: aload           $this$forEach$iv$iv$iv
            //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   150: astore          8
            //   152: aload           8
            //   154: invokeinterface java/util/Iterator.hasNext:()Z
            //   159: ifeq            271
            //   162: aload           8
            //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   169: astore          element$iv$iv$iv
            //   171: aload           element$iv$iv$iv
            //   173: astore          element$iv$iv
            //   175: iconst_0       
            //   176: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   178: aload           element$iv$iv
            //   180: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   183: astore          nestedClass
            //   185: iconst_0       
            //   186: istore          $i$a$-mapNotNull-KClassImpl$Data$nestedClasses$2$2
            //   188: aload           nestedClass
            //   190: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   193: ifeq            204
            //   196: aload           nestedClass
            //   198: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   201: goto            205
            //   204: aconst_null    
            //   205: dup            
            //   206: ifnull          215
            //   209: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   212: goto            217
            //   215: pop            
            //   216: aconst_null    
            //   217: astore          jClass
            //   219: aload           jClass
            //   221: dup            
            //   222: ifnull          242
            //   225: astore          it
            //   227: iconst_0       
            //   228: istore          $i$a$-let-KClassImpl$Data$nestedClasses$2$2$1
            //   230: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
            //   233: dup            
            //   234: aload           it
            //   236: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl.<init>:(Ljava/lang/Class;)V
            //   239: goto            244
            //   242: pop            
            //   243: aconst_null    
            //   244: dup            
            //   245: ifnull          266
            //   248: astore          it$iv$iv
            //   250: iconst_0       
            //   251: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   253: aload           destination$iv$iv
            //   255: aload           it$iv$iv
            //   257: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   262: pop            
            //   263: goto            267
            //   266: pop            
            //   267: nop            
            //   268: goto            152
            //   271: nop            
            //   272: aload           destination$iv$iv
            //   274: checkcast       Ljava/util/List;
            //   277: nop            
            //   278: areturn        
            //    StackMapTable: 00 0C FF 00 39 00 07 00 00 00 00 07 01 48 00 07 01 D7 00 00 F9 00 31 FF 00 2C 00 09 00 00 00 00 07 01 48 00 00 00 07 01 D7 00 00 33 40 07 01 05 49 07 01 05 41 07 01 0F 58 07 01 0F 41 07 00 65 55 07 00 65 00 FF 00 03 00 05 00 00 00 00 07 01 48 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Object objectInstance_delegate$lambda$11(final Data this$0, final KClassImpl this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            final ClassDescriptor descriptor = this$0.getDescriptor();
            if (descriptor.getKind() != ClassKind.OBJECT) {
                return null;
            }
            final Field field = (descriptor.isCompanionObject() && !CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(CompanionObjectMapping.INSTANCE, descriptor)) ? this$1.getJClass().getEnclosingClass().getDeclaredField(descriptor.getName().asString()) : this$1.getJClass().getDeclaredField("INSTANCE");
            final Object value = field.get(null);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl.Data.objectInstance_delegate$lambda$11");
            return value;
        }
        
        private static final List typeParameters_delegate$lambda$13(final Data this$0, final KClassImpl this$1) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* this$1 */
            //     8: ldc_w           "this$1"
            //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    14: aload_0         /* this$0 */
            //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //    23: dup            
            //    24: ldc_w           "getDeclaredTypeParameters(...)"
            //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    30: checkcast       Ljava/lang/Iterable;
            //    33: astore_2        /* $this$map$iv */
            //    34: iconst_0       
            //    35: istore_3        /* $i$f$map */
            //    36: aload_2         /* $this$map$iv */
            //    37: astore          4
            //    39: new             Ljava/util/ArrayList;
            //    42: dup            
            //    43: aload_2         /* $this$map$iv */
            //    44: bipush          10
            //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    49: invokespecial   java/util/ArrayList.<init>:(I)V
            //    52: checkcast       Ljava/util/Collection;
            //    55: astore          destination$iv$iv
            //    57: iconst_0       
            //    58: istore          $i$f$mapTo
            //    60: aload           $this$mapTo$iv$iv
            //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    67: astore          7
            //    69: aload           7
            //    71: invokeinterface java/util/Iterator.hasNext:()Z
            //    76: ifeq            132
            //    79: aload           7
            //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    86: astore          item$iv$iv
            //    88: aload           destination$iv$iv
            //    90: aload           item$iv$iv
            //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //    95: astore          9
            //    97: astore          11
            //    99: iconst_0       
            //   100: istore          $i$a$-map-KClassImpl$Data$typeParameters$2$1
            //   102: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl;
            //   105: dup            
            //   106: aload_1         /* this$1 */
            //   107: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;
            //   110: aload           descriptor
            //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   115: aload           descriptor
            //   117: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
            //   120: aload           11
            //   122: swap           
            //   123: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   128: pop            
            //   129: goto            69
            //   132: aload           destination$iv$iv
            //   134: checkcast       Ljava/util/List;
            //   137: nop            
            //   138: areturn        
            //    StackMapTable: 00 02 FF 00 45 00 08 00 07 00 65 00 00 00 07 01 48 00 07 01 D7 00 00 FF 00 3E 00 06 00 00 00 00 00 07 01 48 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Type supertypes_delegate$lambda$18$lambda$15$lambda$14(final KotlinType $kotlinType, final Data this$0, final KClassImpl this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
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
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_1         /* this$1 */
            //     8: ldc_w           "this$1"
            //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    14: aload_0         /* this$0 */
            //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    23: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
            //    28: dup            
            //    29: ldc_w           "getSupertypes(...)"
            //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    35: astore_2        /* kotlinTypes */
            //    36: new             Ljava/util/ArrayList;
            //    39: dup            
            //    40: aload_2         /* kotlinTypes */
            //    41: invokeinterface java/util/Collection.size:()I
            //    46: invokespecial   java/util/ArrayList.<init>:(I)V
            //    49: astore_3        /* result */
            //    50: aload_2         /* kotlinTypes */
            //    51: checkcast       Ljava/lang/Iterable;
            //    54: astore          $this$mapTo$iv
            //    56: iconst_0       
            //    57: istore          $i$f$mapTo
            //    59: aload           $this$mapTo$iv
            //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    66: astore          6
            //    68: aload           6
            //    70: invokeinterface java/util/Iterator.hasNext:()Z
            //    75: ifeq            153
            //    78: aload           6
            //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    85: astore          item$iv
            //    87: aload_3         /* result */
            //    88: checkcast       Ljava/util/Collection;
            //    91: aload           item$iv
            //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    96: astore          8
            //    98: astore          11
            //   100: iconst_0       
            //   101: istore          $i$a$-mapTo-KClassImpl$Data$supertypes$2$1
            //   103: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;
            //   106: dup            
            //   107: aload           kotlinType
            //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
            //   112: aload           kotlinType
            //   114: aload           kotlinType
            //   116: aload_0         /* this$0 */
            //   117: aload_1         /* this$1 */
            //   118: astore          12
            //   120: astore          13
            //   122: astore          14
            //   124: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$18;
            //   127: dup            
            //   128: aload           14
            //   130: aload           13
            //   132: aload           12
            //   134: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$18.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;)V
            //   137: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
            //   140: nop            
            //   141: aload           11
            //   143: swap           
            //   144: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   149: pop            
            //   150: goto            68
            //   153: aload_3         /* result */
            //   154: checkcast       Ljava/util/Collection;
            //   157: pop            
            //   158: aload_0         /* this$0 */
            //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isSpecialClassWithNoSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
            //   165: ifne            342
            //   168: aload_3         /* result */
            //   169: checkcast       Ljava/lang/Iterable;
            //   172: astore          $this$all$iv
            //   174: iconst_0       
            //   175: istore          $i$f$all
            //   177: aload           $this$all$iv
            //   179: instanceof      Ljava/util/Collection;
            //   182: ifeq            202
            //   185: aload           $this$all$iv
            //   187: checkcast       Ljava/util/Collection;
            //   190: invokeinterface java/util/Collection.isEmpty:()Z
            //   195: ifeq            202
            //   198: iconst_1       
            //   199: goto            291
            //   202: aload           $this$all$iv
            //   204: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   209: astore          6
            //   211: aload           6
            //   213: invokeinterface java/util/Iterator.hasNext:()Z
            //   218: ifeq            290
            //   221: aload           6
            //   223: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   228: astore          element$iv
            //   230: aload           element$iv
            //   232: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;
            //   235: astore          it
            //   237: iconst_0       
            //   238: istore          $i$a$-all-KClassImpl$Data$supertypes$2$2
            //   240: aload           it
            //   242: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.getClassDescriptorForType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   248: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   253: dup            
            //   254: ldc_w           "getKind(...)"
            //   257: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   260: astore          classKind
            //   262: aload           classKind
            //   264: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.INTERFACE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   267: if_acmpeq       278
            //   270: aload           classKind
            //   272: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.ANNOTATION_CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
            //   275: if_acmpne       282
            //   278: iconst_1       
            //   279: goto            283
            //   282: iconst_0       
            //   283: ifne            211
            //   286: iconst_0       
            //   287: goto            291
            //   290: iconst_1       
            //   291: ifeq            342
            //   294: aload_3         /* result */
            //   295: checkcast       Ljava/util/Collection;
            //   298: astore          4
            //   300: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl;
            //   303: dup            
            //   304: aload_0         /* this$0 */
            //   305: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   308: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   311: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   314: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   317: dup            
            //   318: ldc_w           "getAnyType(...)"
            //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   324: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   327: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$19.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data$$Lambda$19;
            //   330: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
            //   333: aload           4
            //   335: swap           
            //   336: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   341: pop            
            //   342: aload_3         /* result */
            //   343: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
            //   346: areturn        
            //    StackMapTable: 00 0A FF 00 44 00 07 07 00 02 07 00 65 00 07 01 C8 00 00 07 01 D7 00 00 FF 00 54 00 04 07 00 02 00 00 07 01 C8 00 00 FC 00 30 07 01 C6 FF 00 08 00 07 07 00 02 00 00 07 01 C8 00 00 07 01 D7 00 00 FB 00 42 03 40 01 F8 00 06 40 01 FF 00 32 00 04 00 00 00 07 01 C8 00 00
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
            //     1: ldc_w           "this$0"
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     7: aload_0         /* this$0 */
            //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl$Data.getDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getSealedSubclasses:()Ljava/util/Collection;
            //    16: dup            
            //    17: ldc_w           "getSealedSubclasses(...)"
            //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    23: checkcast       Ljava/lang/Iterable;
            //    26: astore_1        /* $this$mapNotNull$iv */
            //    27: iconst_0       
            //    28: istore_2        /* $i$f$mapNotNull */
            //    29: aload_1         /* $this$mapNotNull$iv */
            //    30: astore_3       
            //    31: new             Ljava/util/ArrayList;
            //    34: dup            
            //    35: invokespecial   java/util/ArrayList.<init>:()V
            //    38: checkcast       Ljava/util/Collection;
            //    41: astore          destination$iv$iv
            //    43: iconst_0       
            //    44: istore          $i$f$mapNotNullTo
            //    46: aload_3         /* $this$mapNotNullTo$iv$iv */
            //    47: astore          $this$forEach$iv$iv$iv
            //    49: iconst_0       
            //    50: istore          $i$f$forEach
            //    52: aload           $this$forEach$iv$iv$iv
            //    54: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    59: astore          8
            //    61: aload           8
            //    63: invokeinterface java/util/Iterator.hasNext:()Z
            //    68: ifeq            164
            //    71: aload           8
            //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    78: astore          element$iv$iv$iv
            //    80: aload           element$iv$iv$iv
            //    82: astore          element$iv$iv
            //    84: iconst_0       
            //    85: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //    87: aload           element$iv$iv
            //    89: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    92: astore          subclass
            //    94: iconst_0       
            //    95: istore          $i$a$-mapNotNull-KClassImpl$Data$sealedSubclasses$2$1
            //    97: aload           subclass
            //    99: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   105: aload           subclass
            //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
            //   110: astore          jClass
            //   112: aload           jClass
            //   114: dup            
            //   115: ifnull          135
            //   118: astore          it
            //   120: iconst_0       
            //   121: istore          $i$a$-let-KClassImpl$Data$sealedSubclasses$2$1$1
            //   123: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
            //   126: dup            
            //   127: aload           it
            //   129: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl.<init>:(Ljava/lang/Class;)V
            //   132: goto            137
            //   135: pop            
            //   136: aconst_null    
            //   137: dup            
            //   138: ifnull          159
            //   141: astore          it$iv$iv
            //   143: iconst_0       
            //   144: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   146: aload           destination$iv$iv
            //   148: aload           it$iv$iv
            //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   155: pop            
            //   156: goto            160
            //   159: pop            
            //   160: nop            
            //   161: goto            61
            //   164: nop            
            //   165: aload           destination$iv$iv
            //   167: checkcast       Ljava/util/List;
            //   170: nop            
            //   171: areturn        
            //    StackMapTable: 00 06 FF 00 3D 00 09 00 00 00 00 07 01 48 00 00 00 07 01 D7 00 00 F7 00 49 07 01 0F 41 07 00 65 55 07 00 65 00 FF 00 03 00 05 00 00 00 00 07 01 48 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final Collection declaredNonStaticMembers_delegate$lambda$22(final KClassImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.getMembers(this$0.getMemberScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }
        
        private static final Collection declaredStaticMembers_delegate$lambda$23(final KClassImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.getMembers(this$0.getStaticScope$kotlin_reflection(), MemberBelonginess.DECLARED);
        }
        
        private static final Collection inheritedNonStaticMembers_delegate$lambda$24(final KClassImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.getMembers(this$0.getMemberScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }
        
        private static final Collection inheritedStaticMembers_delegate$lambda$25(final KClassImpl this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.getMembers(this$0.getStaticScope$kotlin_reflection(), MemberBelonginess.INHERITED);
        }
        
        private static final List allNonStaticMembers_delegate$lambda$26(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredNonStaticMembers(), (Iterable<?>)this$0.getInheritedNonStaticMembers());
        }
        
        private static final List allStaticMembers_delegate$lambda$27(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredStaticMembers(), (Iterable<?>)this$0.getInheritedStaticMembers());
        }
        
        private static final List declaredMembers_delegate$lambda$28(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getDeclaredNonStaticMembers(), (Iterable<?>)this$0.getDeclaredStaticMembers());
        }
        
        private static final List allMembers_delegate$lambda$29(final Data this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.getAllNonStaticMembers(), (Iterable<?>)this$0.getAllStaticMembers());
        }
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;")) };
        }
    }
}

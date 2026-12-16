// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.IdentityHashMap;
import java.util.function.Function;
import java.util.Set;
import java.util.AbstractList;
import java.util.Comparator;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Map;

public final class ClassInfo implements Declaration, Descriptor, GenericSignature
{
    private static final int MAX_POSITIONS = 256;
    private static final byte[] EMPTY_POSITIONS;
    private final DotName name;
    private Map<DotName, List<AnnotationInstance>> annotations;
    private short flags;
    private boolean hasNoArgsConstructor;
    private Type[] interfaceTypes;
    private Type superClassType;
    private MethodInternal[] methods;
    private FieldInternal[] fields;
    private byte[] methodPositions;
    private byte[] fieldPositions;
    private NestingInfo nestingInfo;
    private ExtraInfo extra;
    
    ClassInfo(final DotName name, final Type superClassType, final short flags, final Type[] interfaceTypes) {
        this(name, superClassType, flags, interfaceTypes, false);
    }
    
    ClassInfo(final DotName name, final Type superClassType, final short flags, final Type[] interfaceTypes, final boolean hasNoArgsConstructor) {
        this.methodPositions = ClassInfo.EMPTY_POSITIONS;
        this.fieldPositions = ClassInfo.EMPTY_POSITIONS;
        this.name = name;
        this.superClassType = superClassType;
        this.flags = flags;
        this.interfaceTypes = ((interfaceTypes.length == 0) ? Type.EMPTY_ARRAY : interfaceTypes);
        this.hasNoArgsConstructor = hasNoArgsConstructor;
        this.methods = MethodInternal.EMPTY_ARRAY;
        this.fields = FieldInternal.EMPTY_ARRAY;
    }
    
    @Deprecated
    public static ClassInfo create(final DotName name, final DotName superName, final short flags, final DotName[] interfaces, final Map<DotName, List<AnnotationInstance>> annotations, final boolean hasNoArgsConstructor) {
        final Type[] interfaceTypes = new Type[interfaces.length];
        for (int i = 0; i < interfaces.length; ++i) {
            interfaceTypes[i] = new ClassType(interfaces[i]);
        }
        final ClassType superClassType = (superName == null) ? null : new ClassType(superName);
        final ClassInfo clazz = new ClassInfo(name, superClassType, flags, interfaceTypes, hasNoArgsConstructor);
        clazz.setAnnotations(annotations);
        return clazz;
    }
    
    @Override
    public final AnnotationTarget.Kind kind() {
        return AnnotationTarget.Kind.CLASS;
    }
    
    @Override
    public String toString() {
        return this.name.toString();
    }
    
    public final DotName name() {
        return this.name;
    }
    
    public final short flags() {
        return this.flags;
    }
    
    public final boolean isSynthetic() {
        return Modifiers.isSynthetic(this.flags);
    }
    
    public final boolean isInterface() {
        return Modifier.isInterface(this.flags);
    }
    
    public final boolean isFinal() {
        return Modifier.isFinal(this.flags);
    }
    
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.flags);
    }
    
    public final boolean isEnum() {
        return Modifiers.isEnum(this.flags) && DotName.ENUM_NAME.equals(this.superName());
    }
    
    public final boolean isAnnotation() {
        return Modifiers.isAnnotation(this.flags);
    }
    
    public final boolean isRecord() {
        return DotName.RECORD_NAME.equals(this.superName());
    }
    
    public final boolean isModule() {
        return (this.flags & 0x8000) != 0x0;
    }
    
    public final DotName superName() {
        return (this.superClassType == null) ? null : this.superClassType.name();
    }
    
    @Deprecated
    public final DotName[] interfaces() {
        final DotName[] interfaces = new DotName[this.interfaceTypes.length];
        for (int i = 0; i < this.interfaceTypes.length; ++i) {
            interfaces[i] = this.interfaceTypes[i].name();
        }
        return interfaces;
    }
    
    @Override
    public final boolean hasAnnotation(final DotName name) {
        return this.annotations.containsKey(name) && !this.annotations.get(name).isEmpty();
    }
    
    @Override
    public final AnnotationInstance annotation(final DotName name) {
        if (this.annotations.containsKey(name) && !this.annotations.get(name).isEmpty()) {
            return this.annotations.get(name).get(0);
        }
        return null;
    }
    
    @Override
    public final List<AnnotationInstance> annotations(final DotName name) {
        if (this.annotations.containsKey(name)) {
            return Collections.unmodifiableList((List<? extends AnnotationInstance>)this.annotations.get(name));
        }
        return Collections.emptyList();
    }
    
    @Override
    public final List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
        if (index == null) {
            throw new IllegalArgumentException("Index must not be null");
        }
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>(this.annotations(name));
        final ClassInfo annotationClass = index.getClassByName(name);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + name);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable != null) {
            final Type containingType = repeatable.value().asClass();
            for (final AnnotationInstance container : this.annotations(containingType.name())) {
                for (final AnnotationInstance nestedInstance : container.value().asNestedArray()) {
                    instances.add(AnnotationInstance.create(nestedInstance, container.target()));
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public final List<AnnotationInstance> annotations() {
        final List<AnnotationInstance> result = new ArrayList<AnnotationInstance>();
        for (final List<AnnotationInstance> list : this.annotations.values()) {
            for (final AnnotationInstance instance : list) {
                result.add(instance);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)result);
    }
    
    @Override
    public final boolean hasDeclaredAnnotation(final DotName name) {
        return this.declaredAnnotation(name) != null;
    }
    
    @Override
    public final AnnotationInstance declaredAnnotation(final DotName name) {
        final List<AnnotationInstance> instances = this.annotations.get(name);
        if (instances != null) {
            for (final AnnotationInstance instance : instances) {
                if (instance.target().kind() == AnnotationTarget.Kind.CLASS) {
                    return instance;
                }
            }
        }
        return null;
    }
    
    @Override
    public final List<AnnotationInstance> declaredAnnotationsWithRepeatable(final DotName name, final IndexView index) {
        if (index == null) {
            throw new IllegalArgumentException("Index must not be null");
        }
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        final AnnotationInstance declaredInstance = this.declaredAnnotation(name);
        if (declaredInstance != null) {
            instances.add(declaredInstance);
        }
        final ClassInfo annotationClass = index.getClassByName(name);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + name);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable != null) {
            final Type containingType = repeatable.value().asClass();
            final AnnotationInstance container = this.declaredAnnotation(containingType.name());
            if (container != null) {
                for (final AnnotationInstance nestedInstance : container.value().asNestedArray()) {
                    instances.add(AnnotationInstance.create(nestedInstance, container.target()));
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    @Override
    public final List<AnnotationInstance> declaredAnnotations() {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        for (final List<AnnotationInstance> list : this.annotations.values()) {
            for (final AnnotationInstance instance : list) {
                if (instance.target().kind() == AnnotationTarget.Kind.CLASS) {
                    instances.add(instance);
                }
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)instances);
    }
    
    public final Map<DotName, List<AnnotationInstance>> annotationsMap() {
        return Collections.unmodifiableMap((Map<? extends DotName, ? extends List<AnnotationInstance>>)this.annotations);
    }
    
    final void setAnnotations(final Map<DotName, List<AnnotationInstance>> annotations) {
        this.annotations = annotations;
    }
    
    @Deprecated
    public final Collection<AnnotationInstance> classAnnotations() {
        return this.declaredAnnotations();
    }
    
    @Deprecated
    public final AnnotationInstance classAnnotation(final DotName name) {
        return this.declaredAnnotation(name);
    }
    
    @Deprecated
    public final List<AnnotationInstance> classAnnotationsWithRepeatable(final DotName name, final IndexView index) {
        return this.declaredAnnotationsWithRepeatable(name, index);
    }
    
    public final List<MethodInfo> methods() {
        return new MethodInfoGenerator(this, this.methods, ClassInfo.EMPTY_POSITIONS);
    }
    
    public final List<MethodInfo> unsortedMethods() {
        return new MethodInfoGenerator(this, this.methods, this.methodPositions);
    }
    
    public final List<MethodInfo> constructors() {
        final List<MethodInfo> constructors = new ArrayList<MethodInfo>(1);
        for (final MethodInfo method : this.methods()) {
            if (method.isConstructor()) {
                constructors.add(method);
            }
        }
        return constructors;
    }
    
    final MethodInternal[] methodArray() {
        return this.methods;
    }
    
    final byte[] methodPositionArray() {
        return this.methodPositions;
    }
    
    public final MethodInfo method(final String name, final Type... parameters) {
        final MethodInternal key = new MethodInternal(Utils.toUTF8(name), MethodInternal.EMPTY_PARAMETER_NAMES, parameters, null, (short)0);
        final int i = Arrays.binarySearch(this.methods, key, MethodInternal.NAME_AND_PARAMETER_COMPONENT_COMPARATOR);
        return (i >= 0) ? new MethodInfo(this, this.methods[i]) : null;
    }
    
    public final MethodInfo method(final String name, final List<Type> parameters) {
        return this.method(name, (Type[])parameters.toArray(Type.EMPTY_ARRAY));
    }
    
    public final MethodInfo firstMethod(final String name) {
        final MethodInternal key = new MethodInternal(Utils.toUTF8(name), MethodInternal.EMPTY_PARAMETER_NAMES, Type.EMPTY_ARRAY, null, (short)0);
        int i = Arrays.binarySearch(this.methods, key, MethodInternal.NAME_AND_PARAMETER_COMPONENT_COMPARATOR);
        if (i < -this.methods.length) {
            return null;
        }
        final MethodInfo method = new MethodInfo(this, (i >= 0) ? this.methods[i] : this.methods[++i * -1]);
        return method.name().equals(name) ? method : null;
    }
    
    public final FieldInfo field(final String name) {
        final FieldInternal key = new FieldInternal(Utils.toUTF8(name), VoidType.VOID, (short)0);
        final int i = Arrays.binarySearch(this.fields, key, FieldInternal.NAME_COMPARATOR);
        if (i < 0) {
            return null;
        }
        return new FieldInfo(this, this.fields[i]);
    }
    
    public final List<FieldInfo> fields() {
        return new FieldInfoGenerator(this, this.fields, ClassInfo.EMPTY_POSITIONS);
    }
    
    public final List<FieldInfo> unsortedFields() {
        return new FieldInfoGenerator(this, this.fields, this.fieldPositions);
    }
    
    final FieldInternal[] fieldArray() {
        return this.fields;
    }
    
    final byte[] fieldPositionArray() {
        return this.fieldPositions;
    }
    
    public final RecordComponentInfo recordComponent(final String name) {
        if (this.extra == null || this.extra.recordComponents == null) {
            return null;
        }
        final RecordComponentInternal key = new RecordComponentInternal(Utils.toUTF8(name), VoidType.VOID);
        final int i = Arrays.binarySearch(this.extra.recordComponents, key, RecordComponentInternal.NAME_COMPARATOR);
        if (i < 0) {
            return null;
        }
        return new RecordComponentInfo(this, this.extra.recordComponents[i]);
    }
    
    public final List<RecordComponentInfo> recordComponents() {
        if (!this.isRecord() || this.extra == null || this.extra.recordComponents == null) {
            return Collections.emptyList();
        }
        return new RecordComponentInfoGenerator(this, this.extra.recordComponents, ClassInfo.EMPTY_POSITIONS);
    }
    
    public final List<RecordComponentInfo> unsortedRecordComponents() {
        if (this.extra == null || this.extra.recordComponents == null) {
            return Collections.emptyList();
        }
        return new RecordComponentInfoGenerator(this, this.extra.recordComponents, this.extra.recordComponentPositions);
    }
    
    final RecordComponentInternal[] recordComponentArray() {
        return (this.extra != null && this.extra.recordComponents != null) ? this.extra.recordComponents : RecordComponentInternal.EMPTY_ARRAY;
    }
    
    final byte[] recordComponentPositionArray() {
        return (this.extra != null && this.extra.recordComponentPositions != null) ? this.extra.recordComponentPositions : ClassInfo.EMPTY_POSITIONS;
    }
    
    public final List<FieldInfo> enumConstants() {
        if (!this.isEnum()) {
            return Collections.emptyList();
        }
        final List<FieldInfo> result = new ArrayList<FieldInfo>();
        final byte[] positions = this.fieldPositions;
        for (int i = 0; i < this.fields.length; ++i) {
            final FieldInternal field = (positions.length > 0) ? this.fields[positions[i] & 0xFF] : this.fields[i];
            if (field.isEnumConstant()) {
                result.add(new FieldInfo(this, field));
            }
        }
        return Collections.unmodifiableList((List<? extends FieldInfo>)result);
    }
    
    final int enumConstantOrdinal(final FieldInternal enumConstant) {
        if (!this.isEnum()) {
            return -1;
        }
        int counter = 0;
        final byte[] positions = this.fieldPositions;
        for (int i = 0; i < this.fields.length; ++i) {
            final FieldInternal field = (positions.length > 0) ? this.fields[positions[i] & 0xFF] : this.fields[i];
            if (field.isEnumConstant()) {
                if (field.equals(enumConstant)) {
                    return counter;
                }
                ++counter;
            }
        }
        return -1;
    }
    
    public final List<DotName> interfaceNames() {
        return new AbstractList<DotName>() {
            @Override
            public DotName get(final int i) {
                return ClassInfo.this.interfaceTypes[i].name();
            }
            
            @Override
            public int size() {
                return ClassInfo.this.interfaceTypes.length;
            }
        };
    }
    
    public final List<Type> interfaceTypes() {
        return new ImmutableArrayList<Type>(this.interfaceTypes);
    }
    
    final Type[] interfaceTypeArray() {
        return this.interfaceTypes;
    }
    
    final Type[] copyInterfaceTypes() {
        return this.interfaceTypes.clone();
    }
    
    public final Type superClassType() {
        return this.superClassType;
    }
    
    public final List<TypeVariable> typeParameters() {
        if (this.extra == null || this.extra.typeParameters == null) {
            return Collections.emptyList();
        }
        return new ImmutableArrayList<TypeVariable>((TypeVariable[])this.extra.typeParameters);
    }
    
    final Type[] typeParameterArray() {
        if (this.extra == null || this.extra.typeParameters == null) {
            return Type.EMPTY_ARRAY;
        }
        return this.extra.typeParameters;
    }
    
    public final boolean hasNoArgsConstructor() {
        return this.hasNoArgsConstructor;
    }
    
    public NestingType nestingType() {
        if (this.nestingInfo == null) {
            return NestingType.TOP_LEVEL;
        }
        if (this.nestingInfo.enclosingClass != null) {
            return NestingType.INNER;
        }
        if (this.nestingInfo.simpleName != null) {
            return NestingType.LOCAL;
        }
        return NestingType.ANONYMOUS;
    }
    
    public String simpleName() {
        return (this.nestingInfo != null) ? this.nestingInfo.simpleName : this.name.local();
    }
    
    String nestingSimpleName() {
        return (this.nestingInfo != null) ? this.nestingInfo.simpleName : null;
    }
    
    public DotName enclosingClass() {
        return (this.nestingInfo != null) ? this.nestingInfo.enclosingClass : null;
    }
    
    public EnclosingMethodInfo enclosingMethod() {
        return (this.nestingInfo != null) ? this.nestingInfo.enclosingMethod : null;
    }
    
    public Set<DotName> memberClasses() {
        if (this.extra == null || this.extra.memberClasses == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet((Set<? extends DotName>)this.extra.memberClasses);
    }
    
    public ModuleInfo module() {
        return (this.extra != null) ? this.extra.module : null;
    }
    
    public Set<DotName> permittedSubclasses() {
        if (this.extra == null || this.extra.permittedSubclasses == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet((Set<? extends DotName>)this.extra.permittedSubclasses);
    }
    
    public boolean isSealed() {
        return this.extra != null && this.extra.permittedSubclasses != null && !this.extra.permittedSubclasses.isEmpty();
    }
    
    @Override
    public boolean requiresGenericSignature() {
        return GenericSignatureReconstruction.requiresGenericSignature(this);
    }
    
    @Override
    public String genericSignature(final Function<String, Type> typeVariableSubstitution) {
        return GenericSignatureReconstruction.reconstructGenericSignature(this, typeVariableSubstitution);
    }
    
    @Override
    public String descriptor(final Function<String, Type> typeVariableSubstitution) {
        final StringBuilder result = new StringBuilder();
        DescriptorReconstruction.objectTypeDescriptor(this.name, result);
        return result.toString();
    }
    
    @Override
    public ClassInfo asClass() {
        return this;
    }
    
    @Override
    public FieldInfo asField() {
        throw new IllegalArgumentException("Not a field");
    }
    
    @Override
    public MethodInfo asMethod() {
        throw new IllegalArgumentException("Not a method");
    }
    
    @Override
    public MethodParameterInfo asMethodParameter() {
        throw new IllegalArgumentException("Not a method parameter");
    }
    
    @Override
    public TypeTarget asType() {
        throw new IllegalArgumentException("Not a type");
    }
    
    @Override
    public RecordComponentInfo asRecordComponent() {
        throw new IllegalArgumentException("Not a record component");
    }
    
    void setHasNoArgsConstructor(final boolean hasNoArgsConstructor) {
        this.hasNoArgsConstructor = hasNoArgsConstructor;
    }
    
    void setFields(final List<FieldInfo> fields, final NameTable names) {
        final int size = fields.size();
        if (size == 0) {
            this.fields = FieldInternal.EMPTY_ARRAY;
            return;
        }
        this.fields = new FieldInternal[size];
        for (int i = 0; i < size; ++i) {
            final FieldInfo fieldInfo = fields.get(i);
            final FieldInternal internal = names.intern(fieldInfo.fieldInternal());
            fieldInfo.setFieldInternal(internal);
            this.fields[i] = internal;
        }
        this.fieldPositions = sortAndGetPositions(this.fields, FieldInternal.NAME_COMPARATOR, names);
    }
    
    void setFieldArray(final FieldInternal[] fields) {
        this.fields = fields;
    }
    
    void setFieldPositionArray(final byte[] fieldPositions) {
        this.fieldPositions = fieldPositions;
    }
    
    void setMethodArray(final MethodInternal[] methods) {
        this.methods = methods;
    }
    
    void setMethodPositionArray(final byte[] methodPositions) {
        this.methodPositions = methodPositions;
    }
    
    void setMethods(final List<MethodInfo> methods, final NameTable names) {
        final int size = methods.size();
        if (size == 0) {
            this.methods = MethodInternal.EMPTY_ARRAY;
            return;
        }
        this.methods = new MethodInternal[size];
        for (int i = 0; i < size; ++i) {
            final MethodInfo methodInfo = methods.get(i);
            final MethodInternal internal = names.intern(methodInfo.methodInternal());
            methodInfo.setMethodInternal(internal);
            this.methods[i] = internal;
        }
        this.methodPositions = sortAndGetPositions(this.methods, MethodInternal.NAME_AND_PARAMETER_COMPONENT_COMPARATOR, names);
    }
    
    void setRecordComponentArray(final RecordComponentInternal[] recordComponents) {
        if (recordComponents.length == 0) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.recordComponents = recordComponents;
    }
    
    void setRecordComponentPositionArray(final byte[] recordComponentPositions) {
        if (recordComponentPositions.length == 0) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.recordComponentPositions = recordComponentPositions;
    }
    
    void setRecordComponents(final List<RecordComponentInfo> recordComponents, final NameTable names) {
        final int size = recordComponents.size();
        if (size == 0) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.recordComponents = new RecordComponentInternal[size];
        for (int i = 0; i < size; ++i) {
            final RecordComponentInfo recordComponentInfo = recordComponents.get(i);
            final RecordComponentInternal internal = names.intern(recordComponentInfo.recordComponentInternal());
            recordComponentInfo.setRecordComponentInternal(internal);
            this.extra.recordComponents[i] = internal;
        }
        this.extra.recordComponentPositions = sortAndGetPositions(this.extra.recordComponents, RecordComponentInternal.NAME_COMPARATOR, names);
    }
    
    static <T> byte[] sortAndGetPositions(final T[] internals, final Comparator<T> comparator, final NameTable names) {
        final int size = internals.length;
        final boolean storePositions = size > 1 && size <= 256;
        Map<T, Integer> originalPositions;
        if (storePositions) {
            originalPositions = new IdentityHashMap<T, Integer>(size);
            for (int i = 0; i < size; ++i) {
                originalPositions.put(internals[i], i);
            }
        }
        else {
            originalPositions = null;
        }
        Arrays.sort(internals, comparator);
        byte[] positions;
        if (storePositions) {
            positions = new byte[size];
            for (int i = 0; i < size; ++i) {
                positions[originalPositions.get(internals[i])] = (byte)i;
            }
        }
        else {
            positions = ClassInfo.EMPTY_POSITIONS;
        }
        return names.intern(positions);
    }
    
    void setSuperClassType(final Type superClassType) {
        this.superClassType = superClassType;
    }
    
    void setInterfaceTypes(final Type[] interfaceTypes) {
        this.interfaceTypes = ((interfaceTypes.length == 0) ? Type.EMPTY_ARRAY : interfaceTypes);
    }
    
    void setTypeParameters(final Type[] typeParameters) {
        if (typeParameters.length == 0) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.typeParameters = typeParameters;
    }
    
    void setInnerClassInfo(final DotName enclosingClass, final String simpleName, final boolean knownInnerClass) {
        final boolean setValues = enclosingClass != null || simpleName != null;
        if (this.nestingInfo == null && (knownInnerClass || setValues)) {
            this.nestingInfo = new NestingInfo();
        }
        if (!setValues) {
            return;
        }
        this.nestingInfo.enclosingClass = enclosingClass;
        this.nestingInfo.simpleName = simpleName;
    }
    
    void setMemberClasses(final Set<DotName> memberClasses) {
        if (memberClasses == null || memberClasses.isEmpty()) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.memberClasses = memberClasses;
    }
    
    void setEnclosingMethod(final EnclosingMethodInfo enclosingMethod) {
        if (enclosingMethod == null) {
            return;
        }
        if (this.nestingInfo == null) {
            this.nestingInfo = new NestingInfo();
        }
        this.nestingInfo.enclosingMethod = enclosingMethod;
    }
    
    void setModule(final ModuleInfo module) {
        if (module == null) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.module = module;
    }
    
    void setFlags(final short flags) {
        this.flags = flags;
    }
    
    void setPermittedSubclasses(final Set<DotName> permittedSubclasses) {
        if (permittedSubclasses == null || permittedSubclasses.isEmpty()) {
            return;
        }
        if (this.extra == null) {
            this.extra = new ExtraInfo();
        }
        this.extra.permittedSubclasses = permittedSubclasses;
    }
    
    static {
        EMPTY_POSITIONS = new byte[0];
    }
    
    public enum NestingType
    {
        TOP_LEVEL, 
        INNER, 
        LOCAL, 
        ANONYMOUS;
    }
    
    private static final class ExtraInfo
    {
        private Type[] typeParameters;
        private RecordComponentInternal[] recordComponents;
        private byte[] recordComponentPositions;
        private Set<DotName> memberClasses;
        private Set<DotName> permittedSubclasses;
        private ModuleInfo module;
        
        private ExtraInfo() {
            this.recordComponentPositions = ClassInfo.EMPTY_POSITIONS;
        }
    }
    
    private static final class NestingInfo
    {
        private DotName enclosingClass;
        private String simpleName;
        private EnclosingMethodInfo enclosingMethod;
    }
    
    public static final class EnclosingMethodInfo
    {
        private String name;
        private Type returnType;
        private Type[] parameters;
        private DotName enclosingClass;
        
        public String name() {
            return this.name;
        }
        
        public Type returnType() {
            return this.returnType;
        }
        
        public List<Type> parameters() {
            return new ImmutableArrayList<Type>(this.parameters);
        }
        
        Type[] parametersArray() {
            return this.parameters;
        }
        
        public DotName enclosingClass() {
            return this.enclosingClass;
        }
        
        EnclosingMethodInfo(final String name, final Type returnType, final Type[] parameters, final DotName enclosingClass) {
            this.name = name;
            this.returnType = returnType;
            this.parameters = parameters;
            this.enclosingClass = enclosingClass;
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            builder.append(this.returnType).append(' ').append(this.enclosingClass).append('.').append(this.name).append('(');
            for (int i = 0; i < this.parameters.length; ++i) {
                builder.append(this.parameters[i]);
                if (i + 1 < this.parameters.length) {
                    builder.append(", ");
                }
            }
            builder.append(')');
            return builder.toString();
        }
    }
}

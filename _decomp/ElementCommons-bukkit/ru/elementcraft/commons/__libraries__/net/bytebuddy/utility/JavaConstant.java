// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.JavaConstantValue;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.reflect.Method;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DoubleConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.FloatConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.LongConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface JavaConstant extends ConstantValue
{
    Object toDescription();
    
     <T> T accept(final Visitor<T> p0);
    
    public abstract static class Simple<T> implements JavaConstant
    {
        protected static final Dispatcher CONSTANT_DESC;
        protected static final Dispatcher.OfClassDesc CLASS_DESC;
        protected static final Dispatcher.OfMethodTypeDesc METHOD_TYPE_DESC;
        protected static final Dispatcher.OfMethodHandleDesc METHOD_HANDLE_DESC;
        protected static final Dispatcher.OfDirectMethodHandleDesc DIRECT_METHOD_HANDLE_DESC;
        protected static final Dispatcher.OfDirectMethodHandleDesc.ForKind DIRECT_METHOD_HANDLE_DESC_KIND;
        protected static final Dispatcher.OfDynamicConstantDesc DYNAMIC_CONSTANT_DESC;
        protected final T value;
        private final TypeDescription typeDescription;
        private static final boolean ACCESS_CONTROLLER;
        
        protected Simple(final T value, final TypeDescription typeDescription) {
            this.value = value;
            this.typeDescription = typeDescription;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (Simple.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static JavaConstant ofLoaded(final Object value) {
            final JavaConstant constant = ofLoadedOrNull(value);
            if (constant == null) {
                throw new IllegalArgumentException("Not a constant: " + value);
            }
            return constant;
        }
        
        @MaybeNull
        protected static JavaConstant ofLoadedOrNull(final Object value) {
            if (value instanceof Integer) {
                return new OfTrivialValue.ForInteger((Integer)value);
            }
            if (value instanceof Long) {
                return new OfTrivialValue.ForLong((Long)value);
            }
            if (value instanceof Float) {
                return new OfTrivialValue.ForFloat((Float)value);
            }
            if (value instanceof Double) {
                return new OfTrivialValue.ForDouble((Double)value);
            }
            if (value instanceof String) {
                return new OfTrivialValue.ForString((String)value);
            }
            if (value instanceof Class) {
                return of(TypeDescription.ForLoadedType.of((Class<?>)value));
            }
            if (JavaType.METHOD_HANDLE.isInstance(value)) {
                return MethodHandle.ofLoaded(value);
            }
            if (JavaType.METHOD_TYPE.isInstance(value)) {
                return MethodType.ofLoaded(value);
            }
            return null;
        }
        
        public static JavaConstant ofDescription(final Object value, @MaybeNull final ClassLoader classLoader) {
            return ofDescription(value, ClassFileLocator.ForClassLoader.of(classLoader));
        }
        
        public static JavaConstant ofDescription(final Object value, final ClassFileLocator classFileLocator) {
            return ofDescription(value, TypePool.Default.WithLazyResolution.of(classFileLocator));
        }
        
        public static JavaConstant ofDescription(final Object value, final TypePool typePool) {
            if (value instanceof Integer) {
                return new OfTrivialValue.ForInteger((Integer)value);
            }
            if (value instanceof Long) {
                return new OfTrivialValue.ForLong((Long)value);
            }
            if (value instanceof Float) {
                return new OfTrivialValue.ForFloat((Float)value);
            }
            if (value instanceof Double) {
                return new OfTrivialValue.ForDouble((Double)value);
            }
            if (value instanceof String) {
                return new OfTrivialValue.ForString((String)value);
            }
            if (Simple.CLASS_DESC.isInstance(value)) {
                final Type type = Type.getType(Simple.CLASS_DESC.descriptorString(value));
                return of(typePool.describe((type.getSort() == 9) ? type.getInternalName().replace('/', '.') : type.getClassName()).resolve());
            }
            if (Simple.METHOD_TYPE_DESC.isInstance(value)) {
                final Object[] parameterTypes = Simple.METHOD_TYPE_DESC.parameterArray(value);
                final List<TypeDescription> typeDescriptions = new ArrayList<TypeDescription>(parameterTypes.length);
                for (final Object parameterType : parameterTypes) {
                    final Type type2 = Type.getType(Simple.CLASS_DESC.descriptorString(parameterType));
                    typeDescriptions.add(typePool.describe((type2.getSort() == 9) ? type2.getInternalName().replace('/', '.') : type2.getClassName()).resolve());
                }
                final Type type3 = Type.getType(Simple.CLASS_DESC.descriptorString(Simple.METHOD_TYPE_DESC.returnType(value)));
                return MethodType.of(typePool.describe((type3.getSort() == 9) ? type3.getInternalName().replace('/', '.') : type3.getClassName()).resolve(), typeDescriptions);
            }
            if (Simple.DIRECT_METHOD_HANDLE_DESC.isInstance(value)) {
                final Object[] parameterTypes = Simple.METHOD_TYPE_DESC.parameterArray(Simple.METHOD_HANDLE_DESC.invocationType(value));
                final List<TypeDescription> typeDescriptions = new ArrayList<TypeDescription>(parameterTypes.length);
                for (final Object parameterType : parameterTypes) {
                    final Type type2 = Type.getType(Simple.CLASS_DESC.descriptorString(parameterType));
                    typeDescriptions.add(typePool.describe((type2.getSort() == 9) ? type2.getInternalName().replace('/', '.') : type2.getClassName()).resolve());
                }
                final Type type3 = Type.getType(Simple.CLASS_DESC.descriptorString(Simple.METHOD_TYPE_DESC.returnType(Simple.METHOD_HANDLE_DESC.invocationType(value))));
                return new MethodHandle(MethodHandle.HandleType.of(Simple.DIRECT_METHOD_HANDLE_DESC.refKind(value)), typePool.describe(Type.getType(Simple.CLASS_DESC.descriptorString(Simple.DIRECT_METHOD_HANDLE_DESC.owner(value))).getClassName()).resolve(), Simple.DIRECT_METHOD_HANDLE_DESC.methodName(value), (Simple.DIRECT_METHOD_HANDLE_DESC.refKind(value) == 8) ? TypeDescription.ForLoadedType.of(Void.TYPE) : typePool.describe((type3.getSort() == 9) ? type3.getInternalName().replace('/', '.') : type3.getClassName()).resolve(), typeDescriptions);
            }
            if (Simple.DYNAMIC_CONSTANT_DESC.isInstance(value)) {
                final Type methodType = Type.getMethodType(Simple.DIRECT_METHOD_HANDLE_DESC.lookupDescriptor(Simple.DYNAMIC_CONSTANT_DESC.bootstrapMethod(value)));
                final List<TypeDescription> parameterTypes2 = new ArrayList<TypeDescription>(methodType.getArgumentTypes().length);
                for (final Type type4 : methodType.getArgumentTypes()) {
                    parameterTypes2.add(typePool.describe((type4.getSort() == 9) ? type4.getInternalName().replace('/', '.') : type4.getClassName()).resolve());
                }
                final Object[] constant = Simple.DYNAMIC_CONSTANT_DESC.bootstrapArgs(value);
                final List<JavaConstant> arguments = new ArrayList<JavaConstant>(constant.length);
                for (final Object aConstant : constant) {
                    arguments.add(ofDescription(aConstant, typePool));
                }
                final Type type5 = Type.getType(Simple.CLASS_DESC.descriptorString(Simple.DYNAMIC_CONSTANT_DESC.constantType(value)));
                return new Dynamic(Simple.DYNAMIC_CONSTANT_DESC.constantName(value), typePool.describe((type5.getSort() == 9) ? type5.getInternalName().replace('/', '.') : type5.getClassName()).resolve(), new MethodHandle(MethodHandle.HandleType.of(Simple.DIRECT_METHOD_HANDLE_DESC.refKind(Simple.DYNAMIC_CONSTANT_DESC.bootstrapMethod(value))), typePool.describe(Type.getType(Simple.CLASS_DESC.descriptorString(Simple.DIRECT_METHOD_HANDLE_DESC.owner(Simple.DYNAMIC_CONSTANT_DESC.bootstrapMethod(value)))).getClassName()).resolve(), Simple.DIRECT_METHOD_HANDLE_DESC.methodName(Simple.DYNAMIC_CONSTANT_DESC.bootstrapMethod(value)), typePool.describe((methodType.getReturnType().getSort() == 9) ? methodType.getReturnType().getInternalName().replace('/', '.') : methodType.getReturnType().getClassName()).resolve(), parameterTypes2), arguments);
            }
            throw new IllegalArgumentException("Not a resolvable constant description or not expressible as a constant pool value: " + value);
        }
        
        public static JavaConstant of(final TypeDescription typeDescription) {
            if (typeDescription.isPrimitive()) {
                throw new IllegalArgumentException("A primitive type cannot be represented as a type constant: " + typeDescription);
            }
            return new OfTypeDescription(typeDescription);
        }
        
        public static JavaConstant wrap(final Object value) {
            if (value instanceof JavaConstant) {
                return (JavaConstant)value;
            }
            if (value instanceof TypeDescription) {
                return of((TypeDescription)value);
            }
            return ofLoaded(value);
        }
        
        public static List<JavaConstant> wrap(final List<?> values) {
            final List<JavaConstant> constants = new ArrayList<JavaConstant>(values.size());
            for (final Object value : values) {
                constants.add(wrap(value));
            }
            return constants;
        }
        
        public T getValue() {
            return this.value;
        }
        
        public TypeDescription getTypeDescription() {
            return this.typeDescription;
        }
        
        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object object) {
            return this == object || (object != null && this.getClass() == object.getClass() && this.value.equals(((Simple)object).value));
        }
        
        @Override
        public String toString() {
            return this.value.toString();
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            CONSTANT_DESC = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
            CLASS_DESC = doPrivileged((PrivilegedAction<Dispatcher.OfClassDesc>)JavaDispatcher.of((Class<T>)Dispatcher.OfClassDesc.class));
            METHOD_TYPE_DESC = doPrivileged((PrivilegedAction<Dispatcher.OfMethodTypeDesc>)JavaDispatcher.of((Class<T>)Dispatcher.OfMethodTypeDesc.class));
            METHOD_HANDLE_DESC = doPrivileged((PrivilegedAction<Dispatcher.OfMethodHandleDesc>)JavaDispatcher.of((Class<T>)Dispatcher.OfMethodHandleDesc.class));
            DIRECT_METHOD_HANDLE_DESC = doPrivileged((PrivilegedAction<Dispatcher.OfDirectMethodHandleDesc>)JavaDispatcher.of((Class<T>)Dispatcher.OfDirectMethodHandleDesc.class));
            DIRECT_METHOD_HANDLE_DESC_KIND = doPrivileged((PrivilegedAction<Dispatcher.OfDirectMethodHandleDesc.ForKind>)JavaDispatcher.of((Class<T>)Dispatcher.OfDirectMethodHandleDesc.ForKind.class));
            DYNAMIC_CONSTANT_DESC = doPrivileged((PrivilegedAction<Dispatcher.OfDynamicConstantDesc>)JavaDispatcher.of((Class<T>)Dispatcher.OfDynamicConstantDesc.class));
        }
        
        protected abstract static class OfTrivialValue<S> extends Simple<S>
        {
            protected OfTrivialValue(final S value, final TypeDescription typeDescription) {
                super(value, typeDescription);
            }
            
            public Object toDescription() {
                return this.value;
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onValue(this);
            }
            
            protected static class ForInteger extends OfTrivialValue<Integer>
            {
                public ForInteger(final Integer value) {
                    super(value, TypeDescription.ForLoadedType.of(Integer.TYPE));
                }
                
                public StackManipulation toStackManipulation() {
                    return IntegerConstant.forValue((int)this.value);
                }
            }
            
            protected static class ForLong extends OfTrivialValue<Long>
            {
                public ForLong(final Long value) {
                    super(value, TypeDescription.ForLoadedType.of(Long.TYPE));
                }
                
                public StackManipulation toStackManipulation() {
                    return LongConstant.forValue((long)this.value);
                }
            }
            
            protected static class ForFloat extends OfTrivialValue<Float>
            {
                public ForFloat(final Float value) {
                    super(value, TypeDescription.ForLoadedType.of(Float.TYPE));
                }
                
                public StackManipulation toStackManipulation() {
                    return FloatConstant.forValue((float)this.value);
                }
            }
            
            protected static class ForDouble extends OfTrivialValue<Double>
            {
                public ForDouble(final Double value) {
                    super(value, TypeDescription.ForLoadedType.of(Double.TYPE));
                }
                
                public StackManipulation toStackManipulation() {
                    return DoubleConstant.forValue((double)this.value);
                }
            }
            
            protected static class ForString extends OfTrivialValue<String>
            {
                public ForString(final String value) {
                    super(value, TypeDescription.ForLoadedType.of(String.class));
                }
                
                public StackManipulation toStackManipulation() {
                    return new TextConstant((String)this.value);
                }
            }
        }
        
        protected static class OfTypeDescription extends Simple<TypeDescription>
        {
            protected OfTypeDescription(final TypeDescription value) {
                super(value, TypeDescription.ForLoadedType.of(Class.class));
            }
            
            public Object toDescription() {
                return OfTypeDescription.CLASS_DESC.ofDescriptor(((TypeDescription)this.value).getDescriptor());
            }
            
            public StackManipulation toStackManipulation() {
                return ClassConstant.of((TypeDescription)this.value);
            }
            
            public <T> T accept(final Visitor<T> visitor) {
                return visitor.onType(this);
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.constant.ConstantDesc")
        protected interface Dispatcher
        {
            @JavaDispatcher.Instance
            @JavaDispatcher.Proxied("isInstance")
            boolean isInstance(final Object p0);
            
            @JavaDispatcher.Container
            @JavaDispatcher.Proxied("toArray")
            Object[] toArray(final int p0);
            
            @JavaDispatcher.Proxied("java.lang.constant.DynamicConstantDesc")
            public interface OfDynamicConstantDesc extends Dispatcher
            {
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Proxied("ofCanonical")
                Object ofCanonical(@JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc") final Object p0, final String p1, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") final Object p2, @JavaDispatcher.Proxied("java.lang.constant.ConstantDesc") final Object[] p3);
                
                @JavaDispatcher.Proxied("bootstrapArgs")
                Object[] bootstrapArgs(final Object p0);
                
                @JavaDispatcher.Proxied("constantName")
                String constantName(final Object p0);
                
                @JavaDispatcher.Proxied("constantType")
                Object constantType(final Object p0);
                
                @JavaDispatcher.Proxied("bootstrapMethod")
                Object bootstrapMethod(final Object p0);
            }
            
            @JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc")
            public interface OfDirectMethodHandleDesc extends Dispatcher
            {
                @JavaDispatcher.Proxied("refKind")
                int refKind(final Object p0);
                
                @JavaDispatcher.Proxied("methodName")
                String methodName(final Object p0);
                
                @JavaDispatcher.Proxied("owner")
                Object owner(final Object p0);
                
                @JavaDispatcher.Proxied("lookupDescriptor")
                String lookupDescriptor(final Object p0);
                
                @JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc$Kind")
                public interface ForKind
                {
                    @JavaDispatcher.IsStatic
                    @JavaDispatcher.Proxied("valueOf")
                    Object valueOf(final int p0, final boolean p1);
                }
            }
            
            @JavaDispatcher.Proxied("java.lang.constant.MethodHandleDesc")
            public interface OfMethodHandleDesc extends Dispatcher
            {
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Proxied("of")
                Object of(@JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc$Kind") final Object p0, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") final Object p1, final String p2, final String p3);
                
                @JavaDispatcher.Proxied("invocationType")
                Object invocationType(final Object p0);
            }
            
            @JavaDispatcher.Proxied("java.lang.constant.MethodTypeDesc")
            public interface OfMethodTypeDesc extends Dispatcher
            {
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Proxied("of")
                Object of(@JavaDispatcher.Proxied("java.lang.constant.ClassDesc") final Object p0, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") final Object[] p1);
                
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Proxied("ofDescriptor")
                Object ofDescriptor(final String p0);
                
                @JavaDispatcher.Proxied("returnType")
                Object returnType(final Object p0);
                
                @JavaDispatcher.Proxied("parameterArray")
                Object[] parameterArray(final Object p0);
            }
            
            @JavaDispatcher.Proxied("java.lang.constant.ClassDesc")
            public interface OfClassDesc extends Dispatcher
            {
                @JavaDispatcher.IsStatic
                @JavaDispatcher.Proxied("ofDescriptor")
                Object ofDescriptor(final String p0);
                
                @JavaDispatcher.Proxied("descriptorString")
                String descriptorString(final Object p0);
            }
        }
    }
    
    public static class MethodType implements JavaConstant
    {
        private static final Dispatcher DISPATCHER;
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> parameterTypes;
        private static final boolean ACCESS_CONTROLLER;
        
        protected MethodType(final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes) {
            this.returnType = returnType;
            this.parameterTypes = parameterTypes;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (MethodType.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static MethodType ofLoaded(final Object methodType) {
            if (!JavaType.METHOD_TYPE.isInstance(methodType)) {
                throw new IllegalArgumentException("Expected method type object: " + methodType);
            }
            return of(MethodType.DISPATCHER.returnType(methodType), MethodType.DISPATCHER.parameterArray(methodType));
        }
        
        public static MethodType of(final Class<?> returnType, final Class<?>... parameterType) {
            return of(TypeDescription.ForLoadedType.of(returnType), (List<? extends TypeDescription>)new TypeList.ForLoadedTypes(parameterType));
        }
        
        public static MethodType of(final TypeDescription returnType, final TypeDescription... parameterType) {
            return new MethodType(returnType, Arrays.asList(parameterType));
        }
        
        public static MethodType of(final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes) {
            return new MethodType(returnType, parameterTypes);
        }
        
        public static MethodType of(final Method method) {
            return of(new MethodDescription.ForLoadedMethod(method));
        }
        
        public static MethodType of(final Constructor<?> constructor) {
            return of(new MethodDescription.ForLoadedConstructor(constructor));
        }
        
        public static MethodType of(final MethodDescription methodDescription) {
            return new MethodType((methodDescription.isConstructor() ? methodDescription.getDeclaringType() : methodDescription.getReturnType()).asErasure(), (methodDescription.isStatic() || methodDescription.isConstructor()) ? methodDescription.getParameters().asTypeList().asErasures() : CompoundList.of(methodDescription.getDeclaringType().asErasure(), methodDescription.getParameters().asTypeList().asErasures()));
        }
        
        public static MethodType ofSignature(final Method method) {
            return ofSignature(new MethodDescription.ForLoadedMethod(method));
        }
        
        public static MethodType ofSignature(final Constructor<?> constructor) {
            return ofSignature(new MethodDescription.ForLoadedConstructor(constructor));
        }
        
        public static MethodType ofSignature(final MethodDescription methodDescription) {
            return new MethodType(methodDescription.getReturnType().asErasure(), methodDescription.getParameters().asTypeList().asErasures());
        }
        
        public static MethodType ofSetter(final Field field) {
            return ofSetter(new FieldDescription.ForLoadedField(field));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public static MethodType ofSetter(final FieldDescription fieldDescription) {
            return new MethodType(TypeDescription.ForLoadedType.of(Void.TYPE), fieldDescription.isStatic() ? Collections.singletonList(fieldDescription.getType().asErasure()) : Arrays.asList(fieldDescription.getDeclaringType().asErasure(), fieldDescription.getType().asErasure()));
        }
        
        public static MethodType ofGetter(final Field field) {
            return ofGetter(new FieldDescription.ForLoadedField(field));
        }
        
        @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming declaring type for type member.")
        public static MethodType ofGetter(final FieldDescription fieldDescription) {
            return new MethodType(fieldDescription.getType().asErasure(), fieldDescription.isStatic() ? Collections.emptyList() : Collections.singletonList(fieldDescription.getDeclaringType().asErasure()));
        }
        
        public static MethodType ofConstant(final Object instance) {
            return ofConstant(instance.getClass());
        }
        
        public static MethodType ofConstant(final Class<?> type) {
            return ofConstant(TypeDescription.ForLoadedType.of(type));
        }
        
        public static MethodType ofConstant(final TypeDescription typeDescription) {
            return new MethodType(typeDescription, Collections.emptyList());
        }
        
        public TypeDescription getReturnType() {
            return this.returnType;
        }
        
        public TypeList getParameterTypes() {
            return new TypeList.Explicit(this.parameterTypes);
        }
        
        public String getDescriptor() {
            final StringBuilder stringBuilder = new StringBuilder("(");
            for (final TypeDescription parameterType : this.parameterTypes) {
                stringBuilder.append(parameterType.getDescriptor());
            }
            return stringBuilder.append(')').append(this.returnType.getDescriptor()).toString();
        }
        
        public Object toDescription() {
            final Object[] parameterType = Simple.CLASS_DESC.toArray(this.parameterTypes.size());
            for (int index = 0; index < this.parameterTypes.size(); ++index) {
                parameterType[index] = Simple.CLASS_DESC.ofDescriptor(((TypeDescription)this.parameterTypes.get(index)).getDescriptor());
            }
            return Simple.METHOD_TYPE_DESC.of(Simple.CLASS_DESC.ofDescriptor(this.returnType.getDescriptor()), parameterType);
        }
        
        public <T> T accept(final Visitor<T> visitor) {
            return visitor.onMethodType(this);
        }
        
        public TypeDescription getTypeDescription() {
            return JavaType.METHOD_TYPE.getTypeStub();
        }
        
        public StackManipulation toStackManipulation() {
            return new JavaConstantValue(this);
        }
        
        @Override
        public int hashCode() {
            int result = this.returnType.hashCode();
            result = 31 * result + this.parameterTypes.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodType)) {
                return false;
            }
            final MethodType methodType = (MethodType)other;
            return this.parameterTypes.equals(methodType.parameterTypes) && this.returnType.equals(methodType.returnType);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder().append('(');
            boolean first = true;
            for (final TypeDescription typeDescription : this.parameterTypes) {
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(',');
                }
                stringBuilder.append(typeDescription.getSimpleName());
            }
            return stringBuilder.append(')').append(this.returnType.getSimpleName()).toString();
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)JavaDispatcher.of((Class<T>)Dispatcher.class));
        }
        
        @JavaDispatcher.Proxied("java.lang.invoke.MethodType")
        protected interface Dispatcher
        {
            @JavaDispatcher.Proxied("returnType")
            Class<?> returnType(final Object p0);
            
            @JavaDispatcher.Proxied("parameterArray")
            Class<?>[] parameterArray(final Object p0);
        }
    }
    
    public static class MethodHandle implements JavaConstant
    {
        protected static final MethodHandleInfo METHOD_HANDLE_INFO;
        protected static final MethodType METHOD_TYPE;
        protected static final MethodHandles METHOD_HANDLES;
        protected static final MethodHandles.Lookup METHOD_HANDLES_LOOKUP;
        private final HandleType handleType;
        private final TypeDescription ownerType;
        private final String name;
        private final TypeDescription returnType;
        private final List<? extends TypeDescription> parameterTypes;
        private static final boolean ACCESS_CONTROLLER;
        
        public MethodHandle(final HandleType handleType, final TypeDescription ownerType, final String name, final TypeDescription returnType, final List<? extends TypeDescription> parameterTypes) {
            this.handleType = handleType;
            this.ownerType = ownerType;
            this.name = name;
            this.returnType = returnType;
            this.parameterTypes = parameterTypes;
        }
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (MethodHandle.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static MethodHandle ofLoaded(final Object methodHandle) {
            return ofLoaded(methodHandle, MethodHandle.METHOD_HANDLES.publicLookup());
        }
        
        public static MethodHandle ofLoaded(final Object methodHandle, final Object lookup) {
            if (!JavaType.METHOD_HANDLE.isInstance(methodHandle)) {
                throw new IllegalArgumentException("Expected method handle object: " + methodHandle);
            }
            if (!JavaType.METHOD_HANDLES_LOOKUP.isInstance(lookup)) {
                throw new IllegalArgumentException("Expected method handle lookup object: " + lookup);
            }
            final Object methodHandleInfo = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V8).isAtMost(ClassFileVersion.JAVA_V7) ? MethodHandle.METHOD_HANDLE_INFO.revealDirect(methodHandle) : MethodHandle.METHOD_HANDLES_LOOKUP.revealDirect(lookup, methodHandle);
            final Object methodType = MethodHandle.METHOD_HANDLE_INFO.getMethodType(methodHandleInfo);
            return new MethodHandle(HandleType.of(MethodHandle.METHOD_HANDLE_INFO.getReferenceKind(methodHandleInfo)), TypeDescription.ForLoadedType.of(MethodHandle.METHOD_HANDLE_INFO.getDeclaringClass(methodHandleInfo)), MethodHandle.METHOD_HANDLE_INFO.getName(methodHandleInfo), TypeDescription.ForLoadedType.of(MethodHandle.METHOD_TYPE.returnType(methodType)), (List<? extends TypeDescription>)new TypeList.ForLoadedTypes(MethodHandle.METHOD_TYPE.parameterArray(methodType)));
        }
        
        public static MethodHandle of(final Method method) {
            return of(new MethodDescription.ForLoadedMethod(method));
        }
        
        public static MethodHandle of(final Constructor<?> constructor) {
            return of(new MethodDescription.ForLoadedConstructor(constructor));
        }
        
        public static MethodHandle of(final MethodDescription.InDefinedShape methodDescription) {
            return new MethodHandle(HandleType.of(methodDescription), methodDescription.getDeclaringType().asErasure(), methodDescription.getInternalName(), methodDescription.getReturnType().asErasure(), methodDescription.getParameters().asTypeList().asErasures());
        }
        
        public static MethodHandle ofSpecial(final Method method, final Class<?> type) {
            return ofSpecial(new MethodDescription.ForLoadedMethod(method), TypeDescription.ForLoadedType.of(type));
        }
        
        public static MethodHandle ofSpecial(final MethodDescription.InDefinedShape methodDescription, final TypeDescription typeDescription) {
            if (!methodDescription.isSpecializableFor(typeDescription)) {
                throw new IllegalArgumentException("Cannot specialize " + methodDescription + " for " + typeDescription);
            }
            return new MethodHandle(HandleType.ofSpecial(methodDescription), typeDescription, methodDescription.getInternalName(), methodDescription.getReturnType().asErasure(), methodDescription.getParameters().asTypeList().asErasures());
        }
        
        public static MethodHandle ofGetter(final Field field) {
            return ofGetter(new FieldDescription.ForLoadedField(field));
        }
        
        public static MethodHandle ofGetter(final FieldDescription.InDefinedShape fieldDescription) {
            return new MethodHandle(HandleType.ofGetter(fieldDescription), fieldDescription.getDeclaringType().asErasure(), fieldDescription.getInternalName(), fieldDescription.getType().asErasure(), Collections.emptyList());
        }
        
        public static MethodHandle ofSetter(final Field field) {
            return ofSetter(new FieldDescription.ForLoadedField(field));
        }
        
        public static MethodHandle ofSetter(final FieldDescription.InDefinedShape fieldDescription) {
            return new MethodHandle(HandleType.ofSetter(fieldDescription), fieldDescription.getDeclaringType().asErasure(), fieldDescription.getInternalName(), TypeDescription.ForLoadedType.of(Void.TYPE), Collections.singletonList(fieldDescription.getType().asErasure()));
        }
        
        public static Class<?> lookupType(final Object callerClassLookup) {
            return MethodHandle.METHOD_HANDLES_LOOKUP.lookupClass(callerClassLookup);
        }
        
        public Object toDescription() {
            return Simple.METHOD_HANDLE_DESC.of(Simple.DIRECT_METHOD_HANDLE_DESC_KIND.valueOf(this.handleType.getIdentifier(), this.ownerType.isInterface()), Simple.CLASS_DESC.ofDescriptor(this.ownerType.getDescriptor()), this.name, this.getDescriptor());
        }
        
        public <T> T accept(final Visitor<T> visitor) {
            return visitor.onMethodHandle(this);
        }
        
        public TypeDescription getTypeDescription() {
            return JavaType.METHOD_HANDLE.getTypeStub();
        }
        
        public StackManipulation toStackManipulation() {
            return new JavaConstantValue(this);
        }
        
        public HandleType getHandleType() {
            return this.handleType;
        }
        
        public TypeDescription getOwnerType() {
            return this.ownerType;
        }
        
        public String getName() {
            return this.name;
        }
        
        public TypeDescription getReturnType() {
            return this.returnType;
        }
        
        public TypeList getParameterTypes() {
            return new TypeList.Explicit(this.parameterTypes);
        }
        
        public String getDescriptor() {
            switch (this.handleType) {
                case GET_FIELD:
                case GET_STATIC_FIELD: {
                    return this.returnType.getDescriptor();
                }
                case PUT_FIELD:
                case PUT_STATIC_FIELD: {
                    return ((TypeDescription)this.parameterTypes.get(0)).getDescriptor();
                }
                default: {
                    final StringBuilder stringBuilder = new StringBuilder().append('(');
                    for (final TypeDescription parameterType : this.parameterTypes) {
                        stringBuilder.append(parameterType.getDescriptor());
                    }
                    return stringBuilder.append(')').append(this.returnType.getDescriptor()).toString();
                }
            }
        }
        
        @Override
        public int hashCode() {
            int result = this.handleType.hashCode();
            result = 31 * result + this.ownerType.hashCode();
            result = 31 * result + this.name.hashCode();
            result = 31 * result + this.returnType.hashCode();
            result = 31 * result + this.parameterTypes.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodHandle)) {
                return false;
            }
            final MethodHandle methodHandle = (MethodHandle)other;
            return this.handleType == methodHandle.handleType && this.name.equals(methodHandle.name) && this.ownerType.equals(methodHandle.ownerType) && this.parameterTypes.equals(methodHandle.parameterTypes) && this.returnType.equals(methodHandle.returnType);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder().append(this.handleType.name()).append((this.ownerType.isInterface() && !this.handleType.isField() && this.handleType != HandleType.INVOKE_INTERFACE) ? "@interface" : "").append('/').append(this.ownerType.getSimpleName()).append("::").append(this.name).append('(');
            boolean first = true;
            for (final TypeDescription typeDescription : this.parameterTypes) {
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(',');
                }
                stringBuilder.append(typeDescription.getSimpleName());
            }
            return stringBuilder.append(')').append(this.returnType.getSimpleName()).toString();
        }
        
        static {
            try {
                Class.forName("java.security.AccessController", false, null);
                ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
            }
            catch (final ClassNotFoundException ex) {
                ACCESS_CONTROLLER = false;
            }
            catch (final SecurityException ex2) {
                ACCESS_CONTROLLER = true;
            }
            METHOD_HANDLE_INFO = doPrivileged((PrivilegedAction<MethodHandleInfo>)JavaDispatcher.of((Class<T>)MethodHandleInfo.class));
            METHOD_TYPE = doPrivileged((PrivilegedAction<MethodType>)JavaDispatcher.of((Class<T>)MethodType.class));
            METHOD_HANDLES = doPrivileged((PrivilegedAction<MethodHandles>)JavaDispatcher.of((Class<T>)MethodHandles.class));
            METHOD_HANDLES_LOOKUP = doPrivileged((PrivilegedAction<MethodHandles.Lookup>)JavaDispatcher.of((Class<T>)MethodHandles.Lookup.class));
        }
        
        public enum HandleType
        {
            INVOKE_VIRTUAL(5, false), 
            INVOKE_STATIC(6, false), 
            INVOKE_SPECIAL(7, false), 
            INVOKE_INTERFACE(9, false), 
            INVOKE_SPECIAL_CONSTRUCTOR(8, false), 
            PUT_FIELD(3, true), 
            GET_FIELD(1, true), 
            PUT_STATIC_FIELD(4, true), 
            GET_STATIC_FIELD(2, true);
            
            private final int identifier;
            private final boolean field;
            
            private HandleType(final int identifier, final boolean field) {
                this.identifier = identifier;
                this.field = field;
            }
            
            protected static HandleType of(final MethodDescription.InDefinedShape methodDescription) {
                if (methodDescription.isTypeInitializer()) {
                    throw new IllegalArgumentException("Cannot create handle of type initializer " + methodDescription);
                }
                if (methodDescription.isStatic()) {
                    return HandleType.INVOKE_STATIC;
                }
                if (methodDescription.isConstructor()) {
                    return HandleType.INVOKE_SPECIAL_CONSTRUCTOR;
                }
                if (methodDescription.isPrivate()) {
                    return HandleType.INVOKE_SPECIAL;
                }
                if (methodDescription.getDeclaringType().isInterface()) {
                    return HandleType.INVOKE_INTERFACE;
                }
                return HandleType.INVOKE_VIRTUAL;
            }
            
            protected static HandleType of(final int identifier) {
                for (final HandleType handleType : values()) {
                    if (handleType.getIdentifier() == identifier) {
                        return handleType;
                    }
                }
                throw new IllegalArgumentException("Unknown handle type: " + identifier);
            }
            
            protected static HandleType ofSpecial(final MethodDescription.InDefinedShape methodDescription) {
                if (methodDescription.isStatic() || methodDescription.isAbstract()) {
                    throw new IllegalArgumentException("Cannot invoke " + methodDescription + " via invokespecial");
                }
                return methodDescription.isConstructor() ? HandleType.INVOKE_SPECIAL_CONSTRUCTOR : HandleType.INVOKE_SPECIAL;
            }
            
            protected static HandleType ofGetter(final FieldDescription.InDefinedShape fieldDescription) {
                return fieldDescription.isStatic() ? HandleType.GET_STATIC_FIELD : HandleType.GET_FIELD;
            }
            
            protected static HandleType ofSetter(final FieldDescription.InDefinedShape fieldDescription) {
                return fieldDescription.isStatic() ? HandleType.PUT_STATIC_FIELD : HandleType.PUT_FIELD;
            }
            
            public int getIdentifier() {
                return this.identifier;
            }
            
            public boolean isField() {
                return this.field;
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles")
        protected interface MethodHandles
        {
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("publicLookup")
            Object publicLookup();
            
            @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup")
            public interface Lookup
            {
                @JavaDispatcher.Proxied("lookupClass")
                Class<?> lookupClass(final Object p0);
                
                @JavaDispatcher.Proxied("revealDirect")
                Object revealDirect(final Object p0, @JavaDispatcher.Proxied("java.lang.invoke.MethodHandle") final Object p1);
            }
        }
        
        @JavaDispatcher.Proxied("java.lang.invoke.MethodType")
        protected interface MethodType
        {
            @JavaDispatcher.Proxied("returnType")
            Class<?> returnType(final Object p0);
            
            @JavaDispatcher.Proxied("parameterArray")
            Class<?>[] parameterArray(final Object p0);
        }
        
        @JavaDispatcher.Proxied("java.lang.invoke.MethodHandleInfo")
        protected interface MethodHandleInfo
        {
            @JavaDispatcher.Proxied("getName")
            String getName(final Object p0);
            
            @JavaDispatcher.Proxied("getDeclaringClass")
            Class<?> getDeclaringClass(final Object p0);
            
            @JavaDispatcher.Proxied("getReferenceKind")
            int getReferenceKind(final Object p0);
            
            @JavaDispatcher.Proxied("getMethodType")
            Object getMethodType(final Object p0);
            
            @JavaDispatcher.IsConstructor
            @JavaDispatcher.Proxied("revealDirect")
            Object revealDirect(@JavaDispatcher.Proxied("java.lang.invoke.MethodHandle") final Object p0);
        }
    }
    
    public static class Dynamic implements JavaConstant
    {
        public static final String DEFAULT_NAME = "_";
        private final String name;
        private final TypeDescription typeDescription;
        private final MethodHandle bootstrap;
        private final List<JavaConstant> arguments;
        
        protected Dynamic(final String name, final TypeDescription typeDescription, final MethodHandle bootstrap, final List<JavaConstant> arguments) {
            this.name = name;
            this.typeDescription = typeDescription;
            this.bootstrap = bootstrap;
            this.arguments = arguments;
        }
        
        public static Dynamic ofNullConstant() {
            return new Dynamic("_", TypeDescription.ForLoadedType.of(Object.class), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "nullConstant", TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
        }
        
        public static JavaConstant ofPrimitiveType(final Class<?> type) {
            return ofPrimitiveType(TypeDescription.ForLoadedType.of(type));
        }
        
        public static JavaConstant ofPrimitiveType(final TypeDescription typeDescription) {
            if (!typeDescription.isPrimitive()) {
                throw new IllegalArgumentException("Not a primitive type: " + typeDescription);
            }
            return new Dynamic(typeDescription.getDescriptor(), TypeDescription.ForLoadedType.of(Class.class), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "primitiveClass", TypeDescription.ForLoadedType.of(Class.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
        }
        
        public static JavaConstant ofEnumeration(final Enum<?> enumeration) {
            return ofEnumeration(new EnumerationDescription.ForLoadedEnumeration(enumeration));
        }
        
        public static JavaConstant ofEnumeration(final EnumerationDescription enumerationDescription) {
            return new Dynamic(enumerationDescription.getValue(), enumerationDescription.getEnumerationType(), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "enumConstant", TypeDescription.ForLoadedType.of(Enum.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
        }
        
        public static Dynamic ofField(final Field field) {
            return ofField(new FieldDescription.ForLoadedField(field));
        }
        
        public static Dynamic ofField(final FieldDescription.InDefinedShape fieldDescription) {
            if (!fieldDescription.isStatic() || !fieldDescription.isFinal()) {
                throw new IllegalArgumentException("Field must be static and final: " + fieldDescription);
            }
            final boolean selfDeclared = fieldDescription.getType().isPrimitive() ? fieldDescription.getType().asErasure().asBoxed().equals(fieldDescription.getType().asErasure()) : fieldDescription.getDeclaringType().equals(fieldDescription.getType().asErasure());
            return new Dynamic(fieldDescription.getInternalName(), fieldDescription.getType().asErasure(), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "getStaticFinal", TypeDescription.ForLoadedType.of(Object.class), selfDeclared ? Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class)) : Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class))), selfDeclared ? Collections.emptyList() : Collections.singletonList(Simple.of(fieldDescription.getDeclaringType())));
        }
        
        public static Dynamic ofInvocation(final Method method, final Object... constant) {
            return ofInvocation(method, Arrays.asList(constant));
        }
        
        public static Dynamic ofInvocation(final Method method, final List<?> constants) {
            return ofInvocation(new MethodDescription.ForLoadedMethod(method), constants);
        }
        
        public static Dynamic ofInvocation(final Constructor<?> constructor, final Object... constant) {
            return ofInvocation(constructor, Arrays.asList(constant));
        }
        
        public static Dynamic ofInvocation(final Constructor<?> constructor, final List<?> constants) {
            return ofInvocation(new MethodDescription.ForLoadedConstructor(constructor), constants);
        }
        
        public static Dynamic ofInvocation(final MethodDescription.InDefinedShape methodDescription, final Object... constant) {
            return ofInvocation(methodDescription, Arrays.asList(constant));
        }
        
        public static Dynamic ofInvocation(final MethodDescription.InDefinedShape methodDescription, final List<?> constants) {
            if (!methodDescription.isConstructor() && methodDescription.getReturnType().represents(Void.TYPE)) {
                throw new IllegalArgumentException("Bootstrap method is no constructor or non-void static factory: " + methodDescription);
            }
            Label_0194: {
                if (methodDescription.isVarArgs()) {
                    if (methodDescription.getParameters().size() + ((!methodDescription.isStatic() && !methodDescription.isConstructor()) ? 1 : 0) <= constants.size() + 1) {
                        break Label_0194;
                    }
                }
                else if (methodDescription.getParameters().size() + ((!methodDescription.isStatic() && !methodDescription.isConstructor()) ? 1 : 0) == constants.size()) {
                    break Label_0194;
                }
                throw new IllegalArgumentException("Cannot assign " + constants + " to " + methodDescription);
            }
            final List<TypeDescription> parameters = (methodDescription.isStatic() || methodDescription.isConstructor()) ? methodDescription.getParameters().asTypeList().asErasures() : CompoundList.of(methodDescription.getDeclaringType(), methodDescription.getParameters().asTypeList().asErasures());
            Iterator<TypeDescription> iterator;
            if (methodDescription.isVarArgs()) {
                iterator = CompoundList.of((List<? extends TypeDescription>)parameters.subList(0, parameters.size() - 1), (List<? extends TypeDescription>)Collections.nCopies(constants.size() - parameters.size() + 1, parameters.get(parameters.size() - 1).getComponentType())).iterator();
            }
            else {
                iterator = parameters.iterator();
            }
            final List<JavaConstant> arguments = new ArrayList<JavaConstant>(constants.size() + 1);
            arguments.add(MethodHandle.of(methodDescription));
            for (final Object constant : constants) {
                final JavaConstant argument = Simple.wrap(constant);
                if (!argument.getTypeDescription().isAssignableTo(iterator.next())) {
                    throw new IllegalArgumentException("Cannot assign " + constants + " to " + methodDescription);
                }
                arguments.add(argument);
            }
            return new Dynamic("_", methodDescription.isConstructor() ? methodDescription.getDeclaringType() : methodDescription.getReturnType().asErasure(), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "invoke", TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), JavaType.METHOD_HANDLE.getTypeStub(), TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(Object.class)))), arguments);
        }
        
        public static JavaConstant ofVarHandle(final Field field) {
            return ofVarHandle(new FieldDescription.ForLoadedField(field));
        }
        
        public static JavaConstant ofVarHandle(final FieldDescription.InDefinedShape fieldDescription) {
            return new Dynamic(fieldDescription.getInternalName(), JavaType.VAR_HANDLE.getTypeStub(), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), fieldDescription.isStatic() ? "staticFieldVarHandle" : "fieldVarHandle", JavaType.VAR_HANDLE.getTypeStub(), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class))), Arrays.asList(Simple.of(fieldDescription.getDeclaringType()), Simple.of(fieldDescription.getType().asErasure())));
        }
        
        public static JavaConstant ofArrayVarHandle(final Class<?> type) {
            return ofArrayVarHandle(TypeDescription.ForLoadedType.of(type));
        }
        
        public static JavaConstant ofArrayVarHandle(final TypeDescription typeDescription) {
            if (!typeDescription.isArray()) {
                throw new IllegalArgumentException("Not an array type: " + typeDescription);
            }
            return new Dynamic("_", JavaType.VAR_HANDLE.getTypeStub(), new MethodHandle(MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "arrayVarHandle", JavaType.VAR_HANDLE.getTypeStub(), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.singletonList(Simple.of(typeDescription)));
        }
        
        public static Dynamic bootstrap(final String name, final Method method, final Object... constant) {
            return bootstrap(name, method, Arrays.asList(constant));
        }
        
        public static Dynamic bootstrap(final String name, final Method method, final List<?> constants) {
            return bootstrap(name, new MethodDescription.ForLoadedMethod(method), constants);
        }
        
        public static Dynamic bootstrap(final String name, final Constructor<?> constructor, final Object... constant) {
            return bootstrap(name, constructor, Arrays.asList(constant));
        }
        
        public static Dynamic bootstrap(final String name, final Constructor<?> constructor, final List<?> constants) {
            return bootstrap(name, new MethodDescription.ForLoadedConstructor(constructor), constants);
        }
        
        public static Dynamic bootstrap(final String name, final MethodDescription.InDefinedShape bootstrapMethod, final Object... constant) {
            return bootstrap(name, bootstrapMethod, Arrays.asList(constant));
        }
        
        public static Dynamic bootstrap(final String name, final MethodDescription.InDefinedShape bootstrap, final List<?> arguments) {
            if (name.length() == 0 || name.contains(".")) {
                throw new IllegalArgumentException("Not a valid field name: " + name);
            }
            final List<JavaConstant> constants = new ArrayList<JavaConstant>(arguments.size());
            for (final Object argument : arguments) {
                constants.add(Simple.wrap(argument));
            }
            if (!bootstrap.isConstantBootstrap(TypeList.Explicit.of((List<? extends JavaConstant>)constants))) {
                throw new IllegalArgumentException("Not a valid bootstrap method " + bootstrap + " for " + arguments);
            }
            return new Dynamic(name, bootstrap.isConstructor() ? bootstrap.getDeclaringType() : bootstrap.getReturnType().asErasure(), new MethodHandle(bootstrap.isConstructor() ? MethodHandle.HandleType.INVOKE_SPECIAL_CONSTRUCTOR : MethodHandle.HandleType.INVOKE_STATIC, bootstrap.getDeclaringType(), bootstrap.getInternalName(), bootstrap.getReturnType().asErasure(), bootstrap.getParameters().asTypeList().asErasures()), constants);
        }
        
        public String getName() {
            return this.name;
        }
        
        public MethodHandle getBootstrap() {
            return this.bootstrap;
        }
        
        public List<JavaConstant> getArguments() {
            return this.arguments;
        }
        
        public JavaConstant withType(final Class<?> type) {
            return this.withType(TypeDescription.ForLoadedType.of(type));
        }
        
        public JavaConstant withType(final TypeDescription typeDescription) {
            if (typeDescription.represents(Void.TYPE)) {
                throw new IllegalArgumentException("Constant value cannot represent void");
            }
            if (this.getBootstrap().getName().equals("<init>")) {
                if (this.getTypeDescription().isAssignableTo(typeDescription)) {
                    return new Dynamic(this.getName(), typeDescription, this.getBootstrap(), this.getArguments());
                }
            }
            else if (typeDescription.asBoxed().isInHierarchyWith(this.getTypeDescription().asBoxed())) {
                return new Dynamic(this.getName(), typeDescription, this.getBootstrap(), this.getArguments());
            }
            throw new IllegalArgumentException(typeDescription + " is not compatible with bootstrapped type " + this.getTypeDescription());
        }
        
        public Object toDescription() {
            final Object[] argument = Simple.CONSTANT_DESC.toArray(this.arguments.size());
            for (int index = 0; index < argument.length; ++index) {
                argument[index] = this.arguments.get(index).toDescription();
            }
            return Simple.DYNAMIC_CONSTANT_DESC.ofCanonical(Simple.METHOD_HANDLE_DESC.of(Simple.DIRECT_METHOD_HANDLE_DESC_KIND.valueOf(this.bootstrap.getHandleType().getIdentifier(), this.bootstrap.getOwnerType().isInterface()), Simple.CLASS_DESC.ofDescriptor(this.bootstrap.getOwnerType().getDescriptor()), this.bootstrap.getName(), this.bootstrap.getDescriptor()), this.getName(), Simple.CLASS_DESC.ofDescriptor(this.typeDescription.getDescriptor()), argument);
        }
        
        public <T> T accept(final Visitor<T> visitor) {
            return visitor.onDynamic(this);
        }
        
        public TypeDescription getTypeDescription() {
            return this.typeDescription;
        }
        
        public StackManipulation toStackManipulation() {
            return new JavaConstantValue(this);
        }
        
        @Override
        public int hashCode() {
            int result = this.name.hashCode();
            result = 31 * result + this.typeDescription.hashCode();
            result = 31 * result + this.bootstrap.hashCode();
            result = 31 * result + this.arguments.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            final Dynamic dynamic = (Dynamic)object;
            return this.name.equals(dynamic.name) && this.typeDescription.equals(dynamic.typeDescription) && this.bootstrap.equals(dynamic.bootstrap) && this.arguments.equals(dynamic.arguments);
        }
        
        @Override
        public String toString() {
            final StringBuilder stringBuilder = new StringBuilder().append(this.bootstrap.getOwnerType().getSimpleName()).append("::").append(this.bootstrap.getName()).append('(').append(this.name.equals("_") ? "" : this.name).append('/');
            boolean first = true;
            for (final JavaConstant constant : this.arguments) {
                if (first) {
                    first = false;
                }
                else {
                    stringBuilder.append(',');
                }
                stringBuilder.append(constant.toString());
            }
            return stringBuilder.append(')').append(this.typeDescription.getSimpleName()).toString();
        }
    }
    
    public interface Visitor<T>
    {
        T onValue(final Simple<?> p0);
        
        T onType(final Simple<TypeDescription> p0);
        
        T onMethodType(final MethodType p0);
        
        T onMethodHandle(final MethodHandle p0);
        
        T onDynamic(final Dynamic p0);
        
        public enum NoOp implements Visitor<JavaConstant>
        {
            INSTANCE;
            
            public JavaConstant onValue(final Simple<?> constant) {
                return constant;
            }
            
            public JavaConstant onType(final Simple<TypeDescription> constant) {
                return constant;
            }
            
            public JavaConstant onMethodType(final MethodType constant) {
                return constant;
            }
            
            public JavaConstant onMethodHandle(final MethodHandle constant) {
                return constant;
            }
            
            public JavaConstant onDynamic(final Dynamic constant) {
                return constant;
            }
        }
    }
}

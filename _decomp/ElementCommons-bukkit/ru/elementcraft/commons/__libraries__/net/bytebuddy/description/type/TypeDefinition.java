// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher.JavaDispatcher;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ModifierReviewable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;

public interface TypeDefinition extends NamedElement, ModifierReviewable.ForTypeDefinition, Iterable<TypeDefinition>
{
    public static final String RAW_TYPES_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.raw";
    
    TypeDescription.Generic asGenericType();
    
    TypeDescription asErasure();
    
    @MaybeNull
    TypeDescription.Generic getSuperClass();
    
    TypeList.Generic getInterfaces();
    
    FieldList<?> getDeclaredFields();
    
    MethodList<?> getDeclaredMethods();
    
    @MaybeNull
    TypeDefinition getComponentType();
    
    RecordComponentList<?> getRecordComponents();
    
    Sort getSort();
    
    String getTypeName();
    
    StackSize getStackSize();
    
    boolean isArray();
    
    boolean isRecord();
    
    boolean isPrimitive();
    
    boolean represents(final Type p0);
    
    public enum Sort
    {
        NON_GENERIC, 
        GENERIC_ARRAY, 
        PARAMETERIZED, 
        WILDCARD, 
        VARIABLE, 
        VARIABLE_SYMBOLIC;
        
        private static final AnnotatedType ANNOTATED_TYPE;
        private static final boolean ACCESS_CONTROLLER;
        
        @AccessControllerPlugin.Enhance
        private static <T> T doPrivileged(final PrivilegedAction<T> action) {
            if (Sort.ACCESS_CONTROLLER) {
                return AccessController.doPrivileged(action);
            }
            return action.run();
        }
        
        public static TypeDescription.Generic describe(final Type type) {
            return describe(type, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
        }
        
        public static TypeDescription.Generic describeAnnotated(final AnnotatedElement annotatedType) {
            if (!Sort.ANNOTATED_TYPE.isInstance(annotatedType)) {
                throw new IllegalArgumentException("Not an instance of AnnotatedType: " + annotatedType);
            }
            return describe(Sort.ANNOTATED_TYPE.getType(annotatedType), new TypeDescription.Generic.AnnotationReader.Delegator.Simple(annotatedType));
        }
        
        protected static TypeDescription.Generic describe(final Type type, final TypeDescription.Generic.AnnotationReader annotationReader) {
            if (type instanceof Class) {
                return new TypeDescription.Generic.OfNonGenericType.ForLoadedType((Class<?>)type, annotationReader);
            }
            if (type instanceof GenericArrayType) {
                return new TypeDescription.Generic.OfGenericArray.ForLoadedType((GenericArrayType)type, annotationReader);
            }
            if (type instanceof ParameterizedType) {
                return new TypeDescription.Generic.OfParameterizedType.ForLoadedType((ParameterizedType)type, annotationReader);
            }
            if (type instanceof TypeVariable) {
                return new TypeDescription.Generic.OfTypeVariable.ForLoadedType((TypeVariable<?>)type, annotationReader);
            }
            if (type instanceof WildcardType) {
                return new TypeDescription.Generic.OfWildcardType.ForLoadedType((WildcardType)type, annotationReader);
            }
            throw new IllegalArgumentException("Unknown type: " + type);
        }
        
        protected static TypeDescription.Generic describeOrNull(@MaybeNull final Type type, final TypeDescription.Generic.AnnotationReader annotationReader) {
            if (type == null) {
                throw new TypeNotPresentException("<unknown>", null);
            }
            return describe(type, annotationReader);
        }
        
        public boolean isNonGeneric() {
            return this == Sort.NON_GENERIC;
        }
        
        public boolean isParameterized() {
            return this == Sort.PARAMETERIZED;
        }
        
        public boolean isGenericArray() {
            return this == Sort.GENERIC_ARRAY;
        }
        
        public boolean isWildcard() {
            return this == Sort.WILDCARD;
        }
        
        public boolean isTypeVariable() {
            return this == Sort.VARIABLE || this == Sort.VARIABLE_SYMBOLIC;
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
            ANNOTATED_TYPE = doPrivileged((PrivilegedAction<AnnotatedType>)JavaDispatcher.of((Class<T>)AnnotatedType.class));
        }
        
        @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedType")
        protected interface AnnotatedType
        {
            @JavaDispatcher.Instance
            @JavaDispatcher.Proxied("isInstance")
            boolean isInstance(final AnnotatedElement p0);
            
            @JavaDispatcher.Proxied("getType")
            Type getType(final AnnotatedElement p0);
        }
    }
    
    public static class SuperClassIterator implements Iterator<TypeDefinition>
    {
        @UnknownNull
        private TypeDefinition nextClass;
        
        public SuperClassIterator(final TypeDefinition initialType) {
            this.nextClass = initialType;
        }
        
        public boolean hasNext() {
            return this.nextClass != null;
        }
        
        public TypeDefinition next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException("End of type hierarchy");
            }
            try {
                return this.nextClass;
            }
            finally {
                this.nextClass = this.nextClass.getSuperClass();
            }
        }
        
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public enum JavaType
{
    CONSTABLE("java.lang.constant.Constable", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[0]), 
    TYPE_DESCRIPTOR("java.lang.invoke.TypeDescriptor", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[0]), 
    TYPE_DESCRIPTOR_OF_FIELD("java.lang.invoke.TypeDescriptor$OfField", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.TYPE_DESCRIPTOR.getTypeStub() }), 
    TYPE_DESCRIPTOR_OF_METHOD("java.lang.invoke.TypeDescriptor$OfMethod", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.TYPE_DESCRIPTOR.getTypeStub() }), 
    CONSTANT_DESCRIPTION("java.lang.constant.ConstantDesc", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[0]), 
    DYNAMIC_CONSTANT_DESCRIPTION("java.lang.constant.DynamicConstantDesc", 1025, (TypeDefinition)TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[] { JavaType.CONSTANT_DESCRIPTION.getTypeStub() }), 
    CLASS_DESCRIPTION("java.lang.constant.ClassDesc", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.CONSTANT_DESCRIPTION.getTypeStub(), JavaType.TYPE_DESCRIPTOR_OF_FIELD.getTypeStub() }), 
    METHOD_TYPE_DESCRIPTION("java.lang.constant.MethodTypeDesc", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.CONSTANT_DESCRIPTION.getTypeStub(), JavaType.TYPE_DESCRIPTOR_OF_METHOD.getTypeStub() }), 
    METHOD_HANDLE_DESCRIPTION("java.lang.constant.MethodHandleDesc", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.CONSTANT_DESCRIPTION.getTypeStub() }), 
    DIRECT_METHOD_HANDLE_DESCRIPTION("java.lang.constant.DirectMethodHandleDesc", 1537, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[] { JavaType.METHOD_HANDLE_DESCRIPTION.getTypeStub() }), 
    METHOD_HANDLE("java.lang.invoke.MethodHandle", 1025, (TypeDefinition)TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[] { JavaType.CONSTABLE.getTypeStub() }), 
    METHOD_HANDLES("java.lang.invoke.MethodHandles", 1, (Type)Object.class, new Type[0]), 
    METHOD_TYPE("java.lang.invoke.MethodType", 17, (TypeDefinition)TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[] { JavaType.CONSTABLE.getTypeStub(), JavaType.TYPE_DESCRIPTOR_OF_METHOD.getTypeStub(), TypeDescription.ForLoadedType.of(Serializable.class) }), 
    METHOD_HANDLES_LOOKUP("java.lang.invoke.MethodHandles$Lookup", 25, (Type)Object.class, new Type[0]), 
    CALL_SITE("java.lang.invoke.CallSite", 1025, (Type)Object.class, new Type[0]), 
    VAR_HANDLE("java.lang.invoke.VarHandle", 1025, (TypeDefinition)TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDefinition[] { JavaType.CONSTABLE.getTypeStub() }), 
    PARAMETER("java.lang.reflect.Parameter", 17, (Type)Object.class, new Type[] { AnnotatedElement.class }), 
    EXECUTABLE("java.lang.reflect.Executable", 1025, (Type)AccessibleObject.class, new Type[] { Member.class, GenericDeclaration.class }), 
    MODULE("java.lang.Module", 17, (Type)Object.class, new Type[] { AnnotatedElement.class }), 
    CONSTANT_BOOTSTRAPS("java.lang.invoke.ConstantBootstraps", 17, (Type)Object.class, new Type[0]), 
    RECORD("java.lang.Record", 1025, (Type)Object.class, new Type[0]), 
    OBJECT_METHODS("java.lang.runtime.ObjectMethods", 1, (Type)Object.class, new Type[0]), 
    ACCESS_CONTROL_CONTEXT("java.security.AccessControlContext", 17, (TypeDefinition)TypeDescription.UNDEFINED, new TypeDefinition[0]);
    
    private final TypeDescription typeDescription;
    private transient /* synthetic */ Class loaded;
    private transient /* synthetic */ Boolean available;
    
    private JavaType(@MaybeNull final String typeName, final int modifiers, final Type superClass, final Type[] anInterface) {
        this(typeName, modifiers, (superClass == null) ? TypeDescription.Generic.UNDEFINED : TypeDefinition.Sort.describe(superClass), new TypeList.Generic.ForLoadedTypes(anInterface));
    }
    
    private JavaType(@MaybeNull final String typeName, final int modifiers, final TypeDefinition superClass, final TypeDefinition[] anInterface) {
        this(typeName, modifiers, (superClass == null) ? TypeDescription.Generic.UNDEFINED : superClass.asGenericType(), new TypeList.Generic.Explicit(anInterface));
    }
    
    private JavaType(@MaybeNull final String typeName, final int modifiers, final TypeDescription.Generic superClass, final TypeList.Generic interfaces) {
        this.typeDescription = new LatentTypeWithSimpleName(typeName, modifiers, superClass, interfaces);
    }
    
    public TypeDescription getTypeStub() {
        return this.typeDescription;
    }
    
    @CachedReturnPlugin.Enhance("loaded")
    public Class<?> load() throws ClassNotFoundException {
        Class<?> loaded = (this.loaded != null) ? null : Class.forName(this.typeDescription.getName(), false, ClassLoadingStrategy.BOOTSTRAP_LOADER);
        if (loaded == null) {
            loaded = this.loaded;
        }
        else {
            this.loaded = loaded;
        }
        return loaded;
    }
    
    public TypeDescription loadAsDescription() throws ClassNotFoundException {
        return TypeDescription.ForLoadedType.of(this.load());
    }
    
    public boolean isAvailable() {
        return this.doIsAvailable();
    }
    
    @CachedReturnPlugin.Enhance("available")
    private Boolean doIsAvailable() {
        Boolean b;
        if (this.available != null) {
            b = null;
        }
        else {
            try {
                this.load();
                b = true;
            }
            catch (final ClassNotFoundException ignored) {
                b = false;
            }
        }
        Boolean available = b;
        if (available == null) {
            available = this.available;
        }
        else {
            this.available = available;
        }
        return available;
    }
    
    public boolean isInstance(final Object instance) {
        if (!this.isAvailable()) {
            return false;
        }
        try {
            return this.load().isInstance(instance);
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    protected static class LatentTypeWithSimpleName extends TypeDescription.Latent
    {
        protected LatentTypeWithSimpleName(final String name, final int modifiers, @MaybeNull final TypeDescription.Generic superClass, final List<? extends TypeDescription.Generic> interfaces) {
            super(name, modifiers, superClass, interfaces);
        }
        
        @Override
        public String getSimpleName() {
            final String name = this.getName();
            final int index = Math.max(name.lastIndexOf(36), name.lastIndexOf(46));
            return (index == -1) ? name : name.substring(index + 1);
        }
    }
}

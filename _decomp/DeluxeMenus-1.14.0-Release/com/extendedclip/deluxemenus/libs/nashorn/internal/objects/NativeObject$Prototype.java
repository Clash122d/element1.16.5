// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessorProperty;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PrototypeObject;

final class NativeObject$Prototype extends PrototypeObject
{
    private Object toString;
    private Object toLocaleString;
    private Object valueOf;
    private Object hasOwnProperty;
    private Object isPrototypeOf;
    private Object propertyIsEnumerable;
    private static final PropertyMap $nasgenmap$;
    
    public Object G$toString() {
        return this.toString;
    }
    
    public void S$toString(final Object toString) {
        this.toString = toString;
    }
    
    public Object G$toLocaleString() {
        return this.toLocaleString;
    }
    
    public void S$toLocaleString(final Object toLocaleString) {
        this.toLocaleString = toLocaleString;
    }
    
    public Object G$valueOf() {
        return this.valueOf;
    }
    
    public void S$valueOf(final Object valueOf) {
        this.valueOf = valueOf;
    }
    
    public Object G$hasOwnProperty() {
        return this.hasOwnProperty;
    }
    
    public void S$hasOwnProperty(final Object hasOwnProperty) {
        this.hasOwnProperty = hasOwnProperty;
    }
    
    public Object G$isPrototypeOf() {
        return this.isPrototypeOf;
    }
    
    public void S$isPrototypeOf(final Object isPrototypeOf) {
        this.isPrototypeOf = isPrototypeOf;
    }
    
    public Object G$propertyIsEnumerable() {
        return this.propertyIsEnumerable;
    }
    
    public void S$propertyIsEnumerable(final Object propertyIsEnumerable) {
        this.propertyIsEnumerable = propertyIsEnumerable;
    }
    
    static {
        final ArrayList properties = new ArrayList(6);
        properties.add(AccessorProperty.create((Object)"toString", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_14f.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_150.HANDLE));
        properties.add(AccessorProperty.create((Object)"toLocaleString", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_151.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_152.HANDLE));
        properties.add(AccessorProperty.create((Object)"valueOf", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_153.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_154.HANDLE));
        properties.add(AccessorProperty.create((Object)"hasOwnProperty", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_155.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_156.HANDLE));
        properties.add(AccessorProperty.create((Object)"isPrototypeOf", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_157.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_158.HANDLE));
        properties.add(AccessorProperty.create((Object)"propertyIsEnumerable", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_159.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_15a.HANDLE));
        $nasgenmap$ = PropertyMap.newMap(properties);
    }
    
    NativeObject$Prototype() {
        super(NativeObject$Prototype.$nasgenmap$);
        final ScriptFunction builtin = ScriptFunction.createBuiltin("toString", /* ldc_method_handle(!) */ProcyonConstantHelper_15b.HANDLE);
        builtin.setDocumentationKey("Object.prototype.toString");
        this.toString = builtin;
        final ScriptFunction builtin2 = ScriptFunction.createBuiltin("toLocaleString", /* ldc_method_handle(!) */ProcyonConstantHelper_15c.HANDLE);
        builtin2.setDocumentationKey("Object.prototype.toLocaleString");
        this.toLocaleString = builtin2;
        final ScriptFunction builtin3 = ScriptFunction.createBuiltin("valueOf", /* ldc_method_handle(!) */ProcyonConstantHelper_15d.HANDLE);
        builtin3.setDocumentationKey("Object.prototype.valueOf");
        this.valueOf = builtin3;
        final ScriptFunction builtin4 = ScriptFunction.createBuiltin("hasOwnProperty", /* ldc_method_handle(!) */ProcyonConstantHelper_15e.HANDLE);
        builtin4.setDocumentationKey("Object.prototype.hasOwnProperty");
        this.hasOwnProperty = builtin4;
        final ScriptFunction builtin5 = ScriptFunction.createBuiltin("isPrototypeOf", /* ldc_method_handle(!) */ProcyonConstantHelper_15f.HANDLE);
        builtin5.setDocumentationKey("Object.prototype.isPrototypeOf");
        this.isPrototypeOf = builtin5;
        final ScriptFunction builtin6 = ScriptFunction.createBuiltin("propertyIsEnumerable", /* ldc_method_handle(!) */ProcyonConstantHelper_160.HANDLE);
        builtin6.setDocumentationKey("Object.prototype.propertyIsEnumerable");
        this.propertyIsEnumerable = builtin6;
    }
    
    @Override
    public String getClassName() {
        return "Object";
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_14f__.findVirtual(NativeObject$Prototype.class, "G$toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_150__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_150
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_150__.findVirtual(NativeObject$Prototype.class, "S$toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_150.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_151__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_151
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_151__.findVirtual(NativeObject$Prototype.class, "G$toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_151.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_152__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_152
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_152__.findVirtual(NativeObject$Prototype.class, "S$toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_152.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_153__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_153
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_153__.findVirtual(NativeObject$Prototype.class, "G$valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_153.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_154__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_154
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_154__.findVirtual(NativeObject$Prototype.class, "S$valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_154.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_155__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_155
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_155__.findVirtual(NativeObject$Prototype.class, "G$hasOwnProperty", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_155.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_156__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_156
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_156__.findVirtual(NativeObject$Prototype.class, "S$hasOwnProperty", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_156.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_157__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_157
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_157__.findVirtual(NativeObject$Prototype.class, "G$isPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_157.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_158__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_158
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_158__.findVirtual(NativeObject$Prototype.class, "S$isPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_158.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_159__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_159
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_159__.findVirtual(NativeObject$Prototype.class, "G$propertyIsEnumerable", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_159.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15a__.findVirtual(NativeObject$Prototype.class, "S$propertyIsEnumerable", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15b__.findStatic(NativeObject.class, "toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15c__.findStatic(NativeObject.class, "toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15d__.findStatic(NativeObject.class, "valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15e__.findStatic(NativeObject.class, "hasOwnProperty", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_15f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_15f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_15f__.findStatic(NativeObject.class, "isPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_15f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_160__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_160
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeObject$Prototype.__PROCYON__LOOKUP_160__.findStatic(NativeObject.class, "propertyIsEnumerable", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_160.HANDLE = handle;
        }
    }
}

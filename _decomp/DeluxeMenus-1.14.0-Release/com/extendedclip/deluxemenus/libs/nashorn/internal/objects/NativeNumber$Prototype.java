// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Specialization;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessorProperty;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PrototypeObject;

final class NativeNumber$Prototype extends PrototypeObject
{
    private Object toFixed;
    private Object toExponential;
    private Object toPrecision;
    private Object toString;
    private Object toLocaleString;
    private Object valueOf;
    private static final PropertyMap $nasgenmap$;
    
    public Object G$toFixed() {
        return this.toFixed;
    }
    
    public void S$toFixed(final Object toFixed) {
        this.toFixed = toFixed;
    }
    
    public Object G$toExponential() {
        return this.toExponential;
    }
    
    public void S$toExponential(final Object toExponential) {
        this.toExponential = toExponential;
    }
    
    public Object G$toPrecision() {
        return this.toPrecision;
    }
    
    public void S$toPrecision(final Object toPrecision) {
        this.toPrecision = toPrecision;
    }
    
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
    
    static {
        final ArrayList properties = new ArrayList(6);
        properties.add(AccessorProperty.create((Object)"toFixed", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_119.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_11a.HANDLE));
        properties.add(AccessorProperty.create((Object)"toExponential", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_11b.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_11c.HANDLE));
        properties.add(AccessorProperty.create((Object)"toPrecision", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_11d.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_11e.HANDLE));
        properties.add(AccessorProperty.create((Object)"toString", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_11f.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_120.HANDLE));
        properties.add(AccessorProperty.create((Object)"toLocaleString", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_121.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_122.HANDLE));
        properties.add(AccessorProperty.create((Object)"valueOf", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_123.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_124.HANDLE));
        $nasgenmap$ = PropertyMap.newMap(properties);
    }
    
    NativeNumber$Prototype() {
        super(NativeNumber$Prototype.$nasgenmap$);
        final ScriptFunction builtin = ScriptFunction.createBuiltin("toFixed", /* ldc_method_handle(!) */ProcyonConstantHelper_125.HANDLE, new Specialization[] { new Specialization(/* ldc_method_handle(!) */ProcyonConstantHelper_126.HANDLE, false, false) });
        builtin.setDocumentationKey("Number.prototype.toFixed");
        this.toFixed = builtin;
        final ScriptFunction builtin2 = ScriptFunction.createBuiltin("toExponential", /* ldc_method_handle(!) */ProcyonConstantHelper_127.HANDLE);
        builtin2.setDocumentationKey("Number.prototype.toExponential");
        this.toExponential = builtin2;
        final ScriptFunction builtin3 = ScriptFunction.createBuiltin("toPrecision", /* ldc_method_handle(!) */ProcyonConstantHelper_128.HANDLE, new Specialization[] { new Specialization(/* ldc_method_handle(!) */ProcyonConstantHelper_129.HANDLE, false, false) });
        builtin3.setDocumentationKey("Number.prototype.toPrecision");
        this.toPrecision = builtin3;
        final ScriptFunction builtin4 = ScriptFunction.createBuiltin("toString", /* ldc_method_handle(!) */ProcyonConstantHelper_12a.HANDLE);
        builtin4.setDocumentationKey("Number.prototype.toString");
        this.toString = builtin4;
        final ScriptFunction builtin5 = ScriptFunction.createBuiltin("toLocaleString", /* ldc_method_handle(!) */ProcyonConstantHelper_12b.HANDLE);
        builtin5.setDocumentationKey("Number.prototype.toLocaleString");
        this.toLocaleString = builtin5;
        final ScriptFunction builtin6 = ScriptFunction.createBuiltin("valueOf", /* ldc_method_handle(!) */ProcyonConstantHelper_12c.HANDLE);
        builtin6.setDocumentationKey("Number.prototype.valueOf");
        this.valueOf = builtin6;
    }
    
    @Override
    public String getClassName() {
        return "Number";
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_119__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_119
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_119__.findVirtual(NativeNumber$Prototype.class, "G$toFixed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_119.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11a__.findVirtual(NativeNumber$Prototype.class, "S$toFixed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11b__.findVirtual(NativeNumber$Prototype.class, "G$toExponential", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11c__.findVirtual(NativeNumber$Prototype.class, "S$toExponential", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11d__.findVirtual(NativeNumber$Prototype.class, "G$toPrecision", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11e__.findVirtual(NativeNumber$Prototype.class, "S$toPrecision", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_11f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_11f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_11f__.findVirtual(NativeNumber$Prototype.class, "G$toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_11f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_120__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_120
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_120__.findVirtual(NativeNumber$Prototype.class, "S$toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_120.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_121__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_121
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_121__.findVirtual(NativeNumber$Prototype.class, "G$toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_121.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_122__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_122
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_122__.findVirtual(NativeNumber$Prototype.class, "S$toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_122.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_123__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_123
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_123__.findVirtual(NativeNumber$Prototype.class, "G$valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_123.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_124__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_124
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_124__.findVirtual(NativeNumber$Prototype.class, "S$valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_124.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_125__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_125
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_125__.findStatic(NativeNumber.class, "toFixed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_125.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_126__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_126
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, int.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_126__.findStatic(NativeNumber.class, "toFixed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_126.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_127__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_127
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_127__.findStatic(NativeNumber.class, "toExponential", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_127.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_128__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_128
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_128__.findStatic(NativeNumber.class, "toPrecision", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_128.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_129__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_129
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, int.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_129__.findStatic(NativeNumber.class, "toPrecision", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_129.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_12a__.findStatic(NativeNumber.class, "toString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(String.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_12b__.findStatic(NativeNumber.class, "toLocaleString", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(double.class, Object.class);
            try {
                handle = NativeNumber$Prototype.__PROCYON__LOOKUP_12c__.findStatic(NativeNumber.class, "valueOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12c.HANDLE = handle;
        }
    }
}

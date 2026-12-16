// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessorProperty;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PrototypeObject;

final class NativeSet$Prototype extends PrototypeObject
{
    private Object add;
    private Object has;
    private Object clear;
    private Object delete;
    private Object entries;
    private Object keys;
    private Object values;
    private Object getIterator;
    private Object forEach;
    private static final PropertyMap $nasgenmap$;
    
    public Object G$add() {
        return this.add;
    }
    
    public void S$add(final Object add) {
        this.add = add;
    }
    
    public Object G$has() {
        return this.has;
    }
    
    public void S$has(final Object has) {
        this.has = has;
    }
    
    public Object G$clear() {
        return this.clear;
    }
    
    public void S$clear(final Object clear) {
        this.clear = clear;
    }
    
    public Object G$delete() {
        return this.delete;
    }
    
    public void S$delete(final Object delete) {
        this.delete = delete;
    }
    
    public Object G$entries() {
        return this.entries;
    }
    
    public void S$entries(final Object entries) {
        this.entries = entries;
    }
    
    public Object G$keys() {
        return this.keys;
    }
    
    public void S$keys(final Object keys) {
        this.keys = keys;
    }
    
    public Object G$values() {
        return this.values;
    }
    
    public void S$values(final Object values) {
        this.values = values;
    }
    
    public Object G$getIterator() {
        return this.getIterator;
    }
    
    public void S$getIterator(final Object getIterator) {
        this.getIterator = getIterator;
    }
    
    public Object G$forEach() {
        return this.forEach;
    }
    
    public void S$forEach(final Object forEach) {
        this.forEach = forEach;
    }
    
    static {
        final ArrayList properties = new ArrayList(10);
        properties.add(AccessorProperty.create((Object)"add", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_199.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_19a.HANDLE));
        properties.add(AccessorProperty.create((Object)"has", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_19b.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_19c.HANDLE));
        properties.add(AccessorProperty.create((Object)"clear", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_19d.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_19e.HANDLE));
        properties.add(AccessorProperty.create((Object)"delete", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_19f.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1a0.HANDLE));
        properties.add(AccessorProperty.create((Object)"size", 4098, /* ldc_method_handle(!) */ProcyonConstantHelper_1a1.HANDLE, (MethodHandle)null));
        properties.add(AccessorProperty.create((Object)"entries", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_1a2.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1a3.HANDLE));
        properties.add(AccessorProperty.create((Object)"keys", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_1a4.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1a5.HANDLE));
        properties.add(AccessorProperty.create((Object)"values", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_1a6.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1a7.HANDLE));
        properties.add(AccessorProperty.create((Object)NativeSymbol.iterator, 2, /* ldc_method_handle(!) */ProcyonConstantHelper_1a8.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1a9.HANDLE));
        properties.add(AccessorProperty.create((Object)"forEach", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_1aa.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_1ab.HANDLE));
        $nasgenmap$ = PropertyMap.newMap(properties);
    }
    
    NativeSet$Prototype() {
        super(NativeSet$Prototype.$nasgenmap$);
        final ScriptFunction builtin = ScriptFunction.createBuiltin("add", /* ldc_method_handle(!) */ProcyonConstantHelper_1ac.HANDLE);
        builtin.setDocumentationKey("Set.prototype.add");
        this.add = builtin;
        final ScriptFunction builtin2 = ScriptFunction.createBuiltin("has", /* ldc_method_handle(!) */ProcyonConstantHelper_1ad.HANDLE);
        builtin2.setDocumentationKey("Set.prototype.has");
        this.has = builtin2;
        final ScriptFunction builtin3 = ScriptFunction.createBuiltin("clear", /* ldc_method_handle(!) */ProcyonConstantHelper_1ae.HANDLE);
        builtin3.setDocumentationKey("Set.prototype.clear");
        this.clear = builtin3;
        final ScriptFunction builtin4 = ScriptFunction.createBuiltin("delete", /* ldc_method_handle(!) */ProcyonConstantHelper_1af.HANDLE);
        builtin4.setDocumentationKey("Set.prototype.delete");
        this.delete = builtin4;
        final ScriptFunction builtin5 = ScriptFunction.createBuiltin("entries", /* ldc_method_handle(!) */ProcyonConstantHelper_1b0.HANDLE);
        builtin5.setDocumentationKey("Set.prototype.entries");
        this.entries = builtin5;
        final ScriptFunction builtin6 = ScriptFunction.createBuiltin("keys", /* ldc_method_handle(!) */ProcyonConstantHelper_1b1.HANDLE);
        builtin6.setDocumentationKey("Set.prototype.keys");
        this.keys = builtin6;
        final ScriptFunction builtin7 = ScriptFunction.createBuiltin("values", /* ldc_method_handle(!) */ProcyonConstantHelper_1b2.HANDLE);
        builtin7.setDocumentationKey("Set.prototype.values");
        this.values = builtin7;
        final ScriptFunction builtin8 = ScriptFunction.createBuiltin("Symbol[iterator]", /* ldc_method_handle(!) */ProcyonConstantHelper_1b3.HANDLE);
        builtin8.setDocumentationKey("Set.prototype.@@iterator");
        this.getIterator = builtin8;
        final ScriptFunction builtin9 = ScriptFunction.createBuiltin("forEach", /* ldc_method_handle(!) */ProcyonConstantHelper_1b4.HANDLE);
        builtin9.setArity(1);
        builtin9.setDocumentationKey("Set.prototype.forEach");
        this.forEach = builtin9;
    }
    
    @Override
    public String getClassName() {
        return "Set";
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_199__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_199
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_199__.findVirtual(NativeSet$Prototype.class, "G$add", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_199.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19a__.findVirtual(NativeSet$Prototype.class, "S$add", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19b__.findVirtual(NativeSet$Prototype.class, "G$has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19c__.findVirtual(NativeSet$Prototype.class, "S$has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19d__.findVirtual(NativeSet$Prototype.class, "G$clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19e__.findVirtual(NativeSet$Prototype.class, "S$clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_19f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_19f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_19f__.findVirtual(NativeSet$Prototype.class, "G$delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_19f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a0__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a0
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a0__.findVirtual(NativeSet$Prototype.class, "S$delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a0.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a1__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a1
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(int.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a1__.findStatic(NativeSet.class, "size", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a1.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a2__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a2
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a2__.findVirtual(NativeSet$Prototype.class, "G$entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a2.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a3__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a3
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a3__.findVirtual(NativeSet$Prototype.class, "S$entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a3.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a4__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a4
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a4__.findVirtual(NativeSet$Prototype.class, "G$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a4.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a5__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a5
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a5__.findVirtual(NativeSet$Prototype.class, "S$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a5.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a6__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a6
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a6__.findVirtual(NativeSet$Prototype.class, "G$values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a6.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a7__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a7
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a7__.findVirtual(NativeSet$Prototype.class, "S$values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a7.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a8__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a8
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a8__.findVirtual(NativeSet$Prototype.class, "G$getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a8.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1a9__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1a9
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1a9__.findVirtual(NativeSet$Prototype.class, "S$getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1a9.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1aa__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1aa
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1aa__.findVirtual(NativeSet$Prototype.class, "G$forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1aa.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1ab__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1ab
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1ab__.findVirtual(NativeSet$Prototype.class, "S$forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1ab.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1ac__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1ac
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1ac__.findStatic(NativeSet.class, "add", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1ac.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1ad__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1ad
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1ad__.findStatic(NativeSet.class, "has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1ad.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1ae__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1ae
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1ae__.findStatic(NativeSet.class, "clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1ae.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1af__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1af
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1af__.findStatic(NativeSet.class, "delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1af.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1b0__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1b0
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1b0__.findStatic(NativeSet.class, "entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1b0.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1b1__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1b1
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1b1__.findStatic(NativeSet.class, "keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1b1.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1b2__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1b2
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1b2__.findStatic(NativeSet.class, "values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1b2.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1b3__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1b3
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1b3__.findStatic(NativeSet.class, "getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1b3.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_1b4__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_1b4
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class, Object.class, Object.class);
            try {
                handle = NativeSet$Prototype.__PROCYON__LOOKUP_1b4__.findStatic(NativeSet.class, "forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_1b4.HANDLE = handle;
        }
    }
}

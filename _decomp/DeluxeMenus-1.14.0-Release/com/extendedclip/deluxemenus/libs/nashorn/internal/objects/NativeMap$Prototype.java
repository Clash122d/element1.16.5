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

final class NativeMap$Prototype extends PrototypeObject
{
    private Object clear;
    private Object delete;
    private Object has;
    private Object set;
    private Object get;
    private Object entries;
    private Object keys;
    private Object values;
    private Object getIterator;
    private Object forEach;
    private static final PropertyMap $nasgenmap$;
    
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
    
    public Object G$has() {
        return this.has;
    }
    
    public void S$has(final Object has) {
        this.has = has;
    }
    
    public Object G$set() {
        return this.set;
    }
    
    public void S$set(final Object set) {
        this.set = set;
    }
    
    public Object G$get() {
        return this.get;
    }
    
    public void S$get(final Object get) {
        this.get = get;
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
        final ArrayList properties = new ArrayList(11);
        properties.add(AccessorProperty.create((Object)"clear", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_f4.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_f5.HANDLE));
        properties.add(AccessorProperty.create((Object)"delete", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_f6.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_f7.HANDLE));
        properties.add(AccessorProperty.create((Object)"has", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_f8.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_f9.HANDLE));
        properties.add(AccessorProperty.create((Object)"set", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_fa.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_fb.HANDLE));
        properties.add(AccessorProperty.create((Object)"get", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_fc.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_fd.HANDLE));
        properties.add(AccessorProperty.create((Object)"size", 4098, /* ldc_method_handle(!) */ProcyonConstantHelper_fe.HANDLE, (MethodHandle)null));
        properties.add(AccessorProperty.create((Object)"entries", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_ff.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_100.HANDLE));
        properties.add(AccessorProperty.create((Object)"keys", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_101.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_102.HANDLE));
        properties.add(AccessorProperty.create((Object)"values", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_103.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_104.HANDLE));
        properties.add(AccessorProperty.create((Object)NativeSymbol.iterator, 2, /* ldc_method_handle(!) */ProcyonConstantHelper_105.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_106.HANDLE));
        properties.add(AccessorProperty.create((Object)"forEach", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_107.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_108.HANDLE));
        $nasgenmap$ = PropertyMap.newMap(properties);
    }
    
    NativeMap$Prototype() {
        super(NativeMap$Prototype.$nasgenmap$);
        final ScriptFunction builtin = ScriptFunction.createBuiltin("clear", /* ldc_method_handle(!) */ProcyonConstantHelper_109.HANDLE);
        builtin.setDocumentationKey("Map.prototype.clear");
        this.clear = builtin;
        final ScriptFunction builtin2 = ScriptFunction.createBuiltin("delete", /* ldc_method_handle(!) */ProcyonConstantHelper_10a.HANDLE);
        builtin2.setDocumentationKey("Map.prototype.delete");
        this.delete = builtin2;
        final ScriptFunction builtin3 = ScriptFunction.createBuiltin("has", /* ldc_method_handle(!) */ProcyonConstantHelper_10b.HANDLE);
        builtin3.setDocumentationKey("Map.prototype.has");
        this.has = builtin3;
        final ScriptFunction builtin4 = ScriptFunction.createBuiltin("set", /* ldc_method_handle(!) */ProcyonConstantHelper_10c.HANDLE);
        builtin4.setDocumentationKey("Map.prototype.set");
        this.set = builtin4;
        final ScriptFunction builtin5 = ScriptFunction.createBuiltin("get", /* ldc_method_handle(!) */ProcyonConstantHelper_10d.HANDLE);
        builtin5.setDocumentationKey("Map.prototype.get");
        this.get = builtin5;
        final ScriptFunction builtin6 = ScriptFunction.createBuiltin("entries", /* ldc_method_handle(!) */ProcyonConstantHelper_10e.HANDLE);
        builtin6.setDocumentationKey("Map.prototype.entries");
        this.entries = builtin6;
        final ScriptFunction builtin7 = ScriptFunction.createBuiltin("keys", /* ldc_method_handle(!) */ProcyonConstantHelper_10f.HANDLE);
        builtin7.setDocumentationKey("Map.prototype.keys");
        this.keys = builtin7;
        final ScriptFunction builtin8 = ScriptFunction.createBuiltin("values", /* ldc_method_handle(!) */ProcyonConstantHelper_110.HANDLE);
        builtin8.setDocumentationKey("Map.prototype.values");
        this.values = builtin8;
        final ScriptFunction builtin9 = ScriptFunction.createBuiltin("Symbol[iterator]", /* ldc_method_handle(!) */ProcyonConstantHelper_111.HANDLE);
        builtin9.setDocumentationKey("Map.prototype.@@iterator");
        this.getIterator = builtin9;
        final ScriptFunction builtin10 = ScriptFunction.createBuiltin("forEach", /* ldc_method_handle(!) */ProcyonConstantHelper_112.HANDLE);
        builtin10.setArity(1);
        builtin10.setDocumentationKey("Map.prototype.forEach");
        this.forEach = builtin10;
    }
    
    @Override
    public String getClassName() {
        return "Map";
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f4__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f4
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f4__.findVirtual(NativeMap$Prototype.class, "G$clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f4.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f5__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f5
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f5__.findVirtual(NativeMap$Prototype.class, "S$clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f5.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f6__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f6
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f6__.findVirtual(NativeMap$Prototype.class, "G$delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f6.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f7__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f7
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f7__.findVirtual(NativeMap$Prototype.class, "S$delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f7.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f8__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f8
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f8__.findVirtual(NativeMap$Prototype.class, "G$has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f8.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_f9__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_f9
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_f9__.findVirtual(NativeMap$Prototype.class, "S$has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_f9.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_fa__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_fa
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_fa__.findVirtual(NativeMap$Prototype.class, "G$set", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_fa.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_fb__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_fb
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_fb__.findVirtual(NativeMap$Prototype.class, "S$set", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_fb.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_fc__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_fc
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_fc__.findVirtual(NativeMap$Prototype.class, "G$get", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_fc.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_fd__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_fd
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_fd__.findVirtual(NativeMap$Prototype.class, "S$get", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_fd.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_fe__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_fe
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(int.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_fe__.findStatic(NativeMap.class, "size", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_fe.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_ff__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_ff
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_ff__.findVirtual(NativeMap$Prototype.class, "G$entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_ff.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_100__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_100
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_100__.findVirtual(NativeMap$Prototype.class, "S$entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_100.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_101__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_101
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_101__.findVirtual(NativeMap$Prototype.class, "G$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_101.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_102__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_102
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_102__.findVirtual(NativeMap$Prototype.class, "S$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_102.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_103__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_103
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_103__.findVirtual(NativeMap$Prototype.class, "G$values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_103.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_104__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_104
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_104__.findVirtual(NativeMap$Prototype.class, "S$values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_104.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_105__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_105
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_105__.findVirtual(NativeMap$Prototype.class, "G$getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_105.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_106__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_106
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_106__.findVirtual(NativeMap$Prototype.class, "S$getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_106.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_107__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_107
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_107__.findVirtual(NativeMap$Prototype.class, "G$forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_107.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_108__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_108
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_108__.findVirtual(NativeMap$Prototype.class, "S$forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_108.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_109__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_109
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_109__.findStatic(NativeMap.class, "clear", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_109.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10a__.findStatic(NativeMap.class, "delete", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(boolean.class, Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10b__.findStatic(NativeMap.class, "has", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class, Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10c__.findStatic(NativeMap.class, "set", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10d__.findStatic(NativeMap.class, "get", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10e__.findStatic(NativeMap.class, "entries", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_10f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_10f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_10f__.findStatic(NativeMap.class, "keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_10f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_110__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_110
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_110__.findStatic(NativeMap.class, "values", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_110.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_111__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_111
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_111__.findStatic(NativeMap.class, "getIterator", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_111.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_112__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_112
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class, Object.class, Object.class);
            try {
                handle = NativeMap$Prototype.__PROCYON__LOOKUP_112__.findStatic(NativeMap.class, "forEach", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_112.HANDLE = handle;
        }
    }
}

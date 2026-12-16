// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.AccessorProperty;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;

final class NativeObject$Constructor extends ScriptFunction
{
    private Object setIndexedPropertiesToExternalArrayData;
    private Object getPrototypeOf;
    private Object setPrototypeOf;
    private Object getOwnPropertyDescriptor;
    private Object getOwnPropertyNames;
    private Object getOwnPropertySymbols;
    private Object create;
    private Object defineProperty;
    private Object defineProperties;
    private Object seal;
    private Object freeze;
    private Object preventExtensions;
    private Object isSealed;
    private Object isFrozen;
    private Object isExtensible;
    private Object keys;
    private Object bindProperties;
    private static final PropertyMap $nasgenmap$;
    
    public Object G$setIndexedPropertiesToExternalArrayData() {
        return this.setIndexedPropertiesToExternalArrayData;
    }
    
    public void S$setIndexedPropertiesToExternalArrayData(final Object setIndexedPropertiesToExternalArrayData) {
        this.setIndexedPropertiesToExternalArrayData = setIndexedPropertiesToExternalArrayData;
    }
    
    public Object G$getPrototypeOf() {
        return this.getPrototypeOf;
    }
    
    public void S$getPrototypeOf(final Object getPrototypeOf) {
        this.getPrototypeOf = getPrototypeOf;
    }
    
    public Object G$setPrototypeOf() {
        return this.setPrototypeOf;
    }
    
    public void S$setPrototypeOf(final Object setPrototypeOf) {
        this.setPrototypeOf = setPrototypeOf;
    }
    
    public Object G$getOwnPropertyDescriptor() {
        return this.getOwnPropertyDescriptor;
    }
    
    public void S$getOwnPropertyDescriptor(final Object getOwnPropertyDescriptor) {
        this.getOwnPropertyDescriptor = getOwnPropertyDescriptor;
    }
    
    public Object G$getOwnPropertyNames() {
        return this.getOwnPropertyNames;
    }
    
    public void S$getOwnPropertyNames(final Object getOwnPropertyNames) {
        this.getOwnPropertyNames = getOwnPropertyNames;
    }
    
    public Object G$getOwnPropertySymbols() {
        return this.getOwnPropertySymbols;
    }
    
    public void S$getOwnPropertySymbols(final Object getOwnPropertySymbols) {
        this.getOwnPropertySymbols = getOwnPropertySymbols;
    }
    
    public Object G$create() {
        return this.create;
    }
    
    public void S$create(final Object create) {
        this.create = create;
    }
    
    public Object G$defineProperty() {
        return this.defineProperty;
    }
    
    public void S$defineProperty(final Object defineProperty) {
        this.defineProperty = defineProperty;
    }
    
    public Object G$defineProperties() {
        return this.defineProperties;
    }
    
    public void S$defineProperties(final Object defineProperties) {
        this.defineProperties = defineProperties;
    }
    
    public Object G$seal() {
        return this.seal;
    }
    
    public void S$seal(final Object seal) {
        this.seal = seal;
    }
    
    public Object G$freeze() {
        return this.freeze;
    }
    
    public void S$freeze(final Object freeze) {
        this.freeze = freeze;
    }
    
    public Object G$preventExtensions() {
        return this.preventExtensions;
    }
    
    public void S$preventExtensions(final Object preventExtensions) {
        this.preventExtensions = preventExtensions;
    }
    
    public Object G$isSealed() {
        return this.isSealed;
    }
    
    public void S$isSealed(final Object isSealed) {
        this.isSealed = isSealed;
    }
    
    public Object G$isFrozen() {
        return this.isFrozen;
    }
    
    public void S$isFrozen(final Object isFrozen) {
        this.isFrozen = isFrozen;
    }
    
    public Object G$isExtensible() {
        return this.isExtensible;
    }
    
    public void S$isExtensible(final Object isExtensible) {
        this.isExtensible = isExtensible;
    }
    
    public Object G$keys() {
        return this.keys;
    }
    
    public void S$keys(final Object keys) {
        this.keys = keys;
    }
    
    public Object G$bindProperties() {
        return this.bindProperties;
    }
    
    public void S$bindProperties(final Object bindProperties) {
        this.bindProperties = bindProperties;
    }
    
    static {
        final ArrayList properties = new ArrayList(17);
        properties.add(AccessorProperty.create((Object)"setIndexedPropertiesToExternalArrayData", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_12d.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_12e.HANDLE));
        properties.add(AccessorProperty.create((Object)"getPrototypeOf", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_12f.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_130.HANDLE));
        properties.add(AccessorProperty.create((Object)"setPrototypeOf", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_131.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_132.HANDLE));
        properties.add(AccessorProperty.create((Object)"getOwnPropertyDescriptor", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_133.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_134.HANDLE));
        properties.add(AccessorProperty.create((Object)"getOwnPropertyNames", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_135.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_136.HANDLE));
        properties.add(AccessorProperty.create((Object)"getOwnPropertySymbols", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_137.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_138.HANDLE));
        properties.add(AccessorProperty.create((Object)"create", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_139.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_13a.HANDLE));
        properties.add(AccessorProperty.create((Object)"defineProperty", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_13b.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_13c.HANDLE));
        properties.add(AccessorProperty.create((Object)"defineProperties", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_13d.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_13e.HANDLE));
        properties.add(AccessorProperty.create((Object)"seal", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_13f.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_140.HANDLE));
        properties.add(AccessorProperty.create((Object)"freeze", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_141.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_142.HANDLE));
        properties.add(AccessorProperty.create((Object)"preventExtensions", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_143.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_144.HANDLE));
        properties.add(AccessorProperty.create((Object)"isSealed", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_145.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_146.HANDLE));
        properties.add(AccessorProperty.create((Object)"isFrozen", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_147.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_148.HANDLE));
        properties.add(AccessorProperty.create((Object)"isExtensible", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_149.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_14a.HANDLE));
        properties.add(AccessorProperty.create((Object)"keys", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_14b.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_14c.HANDLE));
        properties.add(AccessorProperty.create((Object)"bindProperties", 2, /* ldc_method_handle(!) */ProcyonConstantHelper_14d.HANDLE, /* ldc_method_handle(!) */ProcyonConstantHelper_14e.HANDLE));
        $nasgenmap$ = PropertyMap.newMap(properties);
    }
    
    NativeObject$Constructor() {
        // 
        // This method could not be decompiled.
        // 
        // Could not show original bytecode, likely due to the same error.
        // 
        // The error that occurred was:
        // 
        // com.strobel.assembler.metadata.MethodBodyParseException: An error occurred while parsing the bytecode of method 'com/extendedclip/deluxemenus/libs/nashorn/internal/objects/NativeObject$Constructor.<init>:()V'.
        //     at com.strobel.assembler.metadata.MethodReader.readBody(MethodReader.java:67)
        //     at com.strobel.assembler.metadata.MethodDefinition.tryLoadBody(MethodDefinition.java:729)
        //     at com.strobel.assembler.metadata.MethodDefinition.getBody(MethodDefinition.java:83)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:194)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // Caused by: java.lang.ClassCastException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_12d__.findVirtual(NativeObject$Constructor.class, "G$setIndexedPropertiesToExternalArrayData", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_12e__.findVirtual(NativeObject$Constructor.class, "S$setIndexedPropertiesToExternalArrayData", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_12f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_12f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_12f__.findVirtual(NativeObject$Constructor.class, "G$getPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_12f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_130__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_130
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_130__.findVirtual(NativeObject$Constructor.class, "S$getPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_130.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_131__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_131
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_131__.findVirtual(NativeObject$Constructor.class, "G$setPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_131.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_132__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_132
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_132__.findVirtual(NativeObject$Constructor.class, "S$setPrototypeOf", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_132.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_133__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_133
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_133__.findVirtual(NativeObject$Constructor.class, "G$getOwnPropertyDescriptor", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_133.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_134__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_134
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_134__.findVirtual(NativeObject$Constructor.class, "S$getOwnPropertyDescriptor", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_134.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_135__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_135
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_135__.findVirtual(NativeObject$Constructor.class, "G$getOwnPropertyNames", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_135.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_136__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_136
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_136__.findVirtual(NativeObject$Constructor.class, "S$getOwnPropertyNames", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_136.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_137__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_137
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_137__.findVirtual(NativeObject$Constructor.class, "G$getOwnPropertySymbols", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_137.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_138__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_138
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_138__.findVirtual(NativeObject$Constructor.class, "S$getOwnPropertySymbols", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_138.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_139__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_139
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_139__.findVirtual(NativeObject$Constructor.class, "G$create", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_139.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13a__.findVirtual(NativeObject$Constructor.class, "S$create", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13b__.findVirtual(NativeObject$Constructor.class, "G$defineProperty", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13c__.findVirtual(NativeObject$Constructor.class, "S$defineProperty", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13d__.findVirtual(NativeObject$Constructor.class, "G$defineProperties", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13e__.findVirtual(NativeObject$Constructor.class, "S$defineProperties", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13e.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_13f__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_13f
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_13f__.findVirtual(NativeObject$Constructor.class, "G$seal", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_13f.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_140__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_140
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_140__.findVirtual(NativeObject$Constructor.class, "S$seal", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_140.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_141__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_141
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_141__.findVirtual(NativeObject$Constructor.class, "G$freeze", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_141.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_142__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_142
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_142__.findVirtual(NativeObject$Constructor.class, "S$freeze", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_142.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_143__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_143
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_143__.findVirtual(NativeObject$Constructor.class, "G$preventExtensions", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_143.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_144__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_144
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_144__.findVirtual(NativeObject$Constructor.class, "S$preventExtensions", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_144.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_145__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_145
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_145__.findVirtual(NativeObject$Constructor.class, "G$isSealed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_145.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_146__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_146
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_146__.findVirtual(NativeObject$Constructor.class, "S$isSealed", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_146.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_147__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_147
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_147__.findVirtual(NativeObject$Constructor.class, "G$isFrozen", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_147.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_148__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_148
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_148__.findVirtual(NativeObject$Constructor.class, "S$isFrozen", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_148.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_149__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_149
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_149__.findVirtual(NativeObject$Constructor.class, "G$isExtensible", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_149.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14a__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14a
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_14a__.findVirtual(NativeObject$Constructor.class, "S$isExtensible", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14a.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14b__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14b
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_14b__.findVirtual(NativeObject$Constructor.class, "G$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14b.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14c__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14c
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_14c__.findVirtual(NativeObject$Constructor.class, "S$keys", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14c.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14d__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14d
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_14d__.findVirtual(NativeObject$Constructor.class, "G$bindProperties", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14d.HANDLE = handle;
        }
    }
    
    private static final MethodHandles.Lookup __PROCYON__LOOKUP_14e__ = MethodHandles.lookup();
    
    // This helper class was generated by Procyon to approximate the behavior of a
    // MethodHandle constant that cannot (currently) be represented in Java code.
    private static final class ProcyonConstantHelper_14e
    {
        static final MethodHandle HANDLE;
        
        static {
            MethodHandle handle;
            final MethodType type = MethodType.methodType(void.class, Object.class);
            try {
                handle = NativeObject$Constructor.__PROCYON__LOOKUP_14e__.findVirtual(NativeObject$Constructor.class, "S$bindProperties", type);
            }
            catch (final ReflectiveOperationException e) {
                handle = MethodHandles.permuteArguments(MethodHandles.insertArguments(MethodHandles.throwException(type.returnType(), e.getClass()), 0, e), type);
            }
            ProcyonConstantHelper_14e.HANDLE = handle;
        }
    }
}

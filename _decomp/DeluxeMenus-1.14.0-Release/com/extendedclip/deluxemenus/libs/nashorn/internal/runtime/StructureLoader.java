// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Compiler;
import java.security.ProtectionDomain;
import java.security.CodeSource;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.ObjectClassGenerator;
import java.util.Set;
import java.lang.module.ModuleDescriptor;

final class StructureLoader extends NashornLoader
{
    private static final String SINGLE_FIELD_PREFIX;
    private static final String DUAL_FIELD_PREFIX;
    private final Module structuresModule;
    
    StructureLoader(final ClassLoader parent) {
        super(parent);
        if (isInNamedModule()) {
            this.structuresModule = this.createModule();
            StructureLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts", this.structuresModule);
            StructureLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime", this.structuresModule);
            StructureLoader.NASHORN_MODULE.addReads(this.structuresModule);
        }
        else {
            this.structuresModule = null;
        }
    }
    
    private Module createModule() {
        final ModuleDescriptor descriptor = ModuleDescriptor.newModule("com.extendedclip.deluxemenus.libs.nashorn.structures", Set.of(ModuleDescriptor.Modifier.SYNTHETIC)).requires(StructureLoader.NASHORN_MODULE.getName()).packages(Set.of("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts")).build();
        final Module mod = Context.createModuleTrusted(StructureLoader.NASHORN_MODULE.getLayer(), descriptor, this);
        this.loadModuleManipulator();
        return mod;
    }
    
    private static boolean isDualFieldStructure(final String name) {
        return name.startsWith(StructureLoader.DUAL_FIELD_PREFIX);
    }
    
    static boolean isSingleFieldStructure(final String name) {
        return name.startsWith(StructureLoader.SINGLE_FIELD_PREFIX);
    }
    
    static boolean isStructureClass(final String name) {
        return isDualFieldStructure(name) || isSingleFieldStructure(name);
    }
    
    Module getModule() {
        return this.structuresModule;
    }
    
    @Override
    protected Class<?> findClass(final String name) throws ClassNotFoundException {
        if (isDualFieldStructure(name)) {
            return this.generateClass(name, name.substring(StructureLoader.DUAL_FIELD_PREFIX.length()), true);
        }
        if (isSingleFieldStructure(name)) {
            return this.generateClass(name, name.substring(StructureLoader.SINGLE_FIELD_PREFIX.length()), false);
        }
        return super.findClass(name);
    }
    
    private Class<?> generateClass(final String name, final String descriptor, final boolean dualFields) {
        final Context context = Context.getContextTrusted();
        final byte[] code = new ObjectClassGenerator(context, dualFields).generate(descriptor);
        return this.defineClass(name, code, 0, code.length, new ProtectionDomain(null, this.getPermissions(null)));
    }
    
    static {
        SINGLE_FIELD_PREFIX = Compiler.binaryName("com/extendedclip/deluxemenus/libs/nashorn/internal/scripts") + "." + CompilerConstants.JS_OBJECT_SINGLE_FIELD_PREFIX.symbolName();
        DUAL_FIELD_PREFIX = Compiler.binaryName("com/extendedclip/deluxemenus/libs/nashorn/internal/scripts") + "." + CompilerConstants.JS_OBJECT_DUAL_FIELD_PREFIX.symbolName();
    }
}

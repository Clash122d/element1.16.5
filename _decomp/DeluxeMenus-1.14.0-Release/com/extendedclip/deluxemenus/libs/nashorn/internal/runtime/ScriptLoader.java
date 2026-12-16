// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.Objects;
import java.security.CodeSource;
import java.util.Set;
import java.lang.module.ModuleDescriptor;

final class ScriptLoader extends NashornLoader
{
    private static final String NASHORN_PKG_PREFIX = "com.extendedclip.deluxemenus.libs.nashorn.internal.";
    private volatile boolean structureAccessAdded;
    private final Context context;
    private final Module scriptModule;
    
    Context getContext() {
        return this.context;
    }
    
    ScriptLoader(final Context context) {
        super(context.getStructLoader());
        this.context = context;
        if (isInNamedModule()) {
            this.scriptModule = this.createModule();
            ScriptLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.objects", this.scriptModule);
            ScriptLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime", this.scriptModule);
            ScriptLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.arrays", this.scriptModule);
            ScriptLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker", this.scriptModule);
            ScriptLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts", this.scriptModule);
            ScriptLoader.NASHORN_MODULE.addReads(this.scriptModule);
        }
        else {
            this.scriptModule = null;
        }
    }
    
    private Module createModule() {
        final Module structMod = this.context.getStructLoader().getModule();
        final ModuleDescriptor.Builder builder = ModuleDescriptor.newModule("com.extendedclip.deluxemenus.libs.nashorn.scripts", Set.of(ModuleDescriptor.Modifier.SYNTHETIC)).requires("java.logging").requires(ScriptLoader.NASHORN_MODULE.getName()).requires(structMod.getName()).packages(Set.of("com.extendedclip.deluxemenus.libs.nashorn.internal.scripts"));
        if (Context.javaSqlFound) {
            builder.requires("java.sql");
        }
        if (Context.javaSqlRowsetFound) {
            builder.requires("java.sql.rowset");
        }
        final ModuleDescriptor descriptor = builder.build();
        final Module mod = Context.createModuleTrusted(structMod.getLayer(), descriptor, this);
        this.loadModuleManipulator();
        return mod;
    }
    
    @Override
    protected Class<?> loadClass(final String name, final boolean resolve) throws ClassNotFoundException {
        NashornLoader.checkPackageAccess(name);
        final Class<?> cl = super.loadClass(name, resolve);
        if (!this.structureAccessAdded && NashornLoader.isInNamedModule()) {
            final StructureLoader structLoader = this.context.getStructLoader();
            if (cl.getClassLoader() == structLoader) {
                this.structureAccessAdded = true;
                structLoader.addModuleExport(this.scriptModule);
            }
        }
        return cl;
    }
    
    @Override
    protected Class<?> findClass(final String name) throws ClassNotFoundException {
        final ClassLoader appLoader = this.context.getAppLoader();
        if (appLoader == null || name.startsWith("com.extendedclip.deluxemenus.libs.nashorn.internal.")) {
            throw new ClassNotFoundException(name);
        }
        return appLoader.loadClass(name);
    }
    
    synchronized Class<?> installClass(final String name, final byte[] data, final CodeSource cs) {
        return this.defineClass(name, data, 0, data.length, Objects.requireNonNull(cs));
    }
}

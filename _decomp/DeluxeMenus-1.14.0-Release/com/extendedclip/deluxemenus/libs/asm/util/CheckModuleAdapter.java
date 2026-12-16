// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.util;

import java.util.HashSet;
import com.extendedclip.deluxemenus.libs.asm.ModuleVisitor;

public class CheckModuleAdapter extends ModuleVisitor
{
    private final boolean isOpen;
    private final NameSet requiredModules;
    private final NameSet exportedPackages;
    private final NameSet openedPackages;
    private final NameSet usedServices;
    private final NameSet providedServices;
    int classVersion;
    private boolean visitEndCalled;
    
    public CheckModuleAdapter(final ModuleVisitor moduleVisitor, final boolean isOpen) {
        this(458752, moduleVisitor, isOpen);
        if (this.getClass() != CheckModuleAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected CheckModuleAdapter(final int api, final ModuleVisitor moduleVisitor, final boolean isOpen) {
        super(api, moduleVisitor);
        this.requiredModules = new NameSet("Modules requires");
        this.exportedPackages = new NameSet("Module exports");
        this.openedPackages = new NameSet("Module opens");
        this.usedServices = new NameSet("Module uses");
        this.providedServices = new NameSet("Module provides");
        this.isOpen = isOpen;
    }
    
    @Override
    public void visitMainClass(final String mainClass) {
        CheckMethodAdapter.checkInternalName(53, mainClass, "module main class");
        super.visitMainClass(mainClass);
    }
    
    @Override
    public void visitPackage(final String packaze) {
        CheckMethodAdapter.checkInternalName(53, packaze, "module package");
        super.visitPackage(packaze);
    }
    
    @Override
    public void visitRequire(final String module, final int access, final String version) {
        this.checkVisitEndNotCalled();
        CheckClassAdapter.checkFullyQualifiedName(53, module, "required module");
        this.requiredModules.checkNameNotAlreadyDeclared(module);
        CheckClassAdapter.checkAccess(access, 36960);
        if (this.classVersion >= 54 && module.equals("java.base") && (access & 0x60) != 0x0) {
            throw new IllegalArgumentException("Invalid access flags: " + access + " java.base can not be declared ACC_TRANSITIVE or ACC_STATIC_PHASE");
        }
        super.visitRequire(module, access, version);
    }
    
    @Override
    public void visitExport(final String packaze, final int access, final String... modules) {
        this.checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, packaze, "package name");
        this.exportedPackages.checkNameNotAlreadyDeclared(packaze);
        CheckClassAdapter.checkAccess(access, 36864);
        if (modules != null) {
            for (final String module : modules) {
                CheckClassAdapter.checkFullyQualifiedName(53, module, "module export to");
            }
        }
        super.visitExport(packaze, access, modules);
    }
    
    @Override
    public void visitOpen(final String packaze, final int access, final String... modules) {
        this.checkVisitEndNotCalled();
        if (this.isOpen) {
            throw new UnsupportedOperationException("An open module can not use open directive");
        }
        CheckMethodAdapter.checkInternalName(53, packaze, "package name");
        this.openedPackages.checkNameNotAlreadyDeclared(packaze);
        CheckClassAdapter.checkAccess(access, 36864);
        if (modules != null) {
            for (final String module : modules) {
                CheckClassAdapter.checkFullyQualifiedName(53, module, "module open to");
            }
        }
        super.visitOpen(packaze, access, modules);
    }
    
    @Override
    public void visitUse(final String service) {
        this.checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, service, "service");
        this.usedServices.checkNameNotAlreadyDeclared(service);
        super.visitUse(service);
    }
    
    @Override
    public void visitProvide(final String service, final String... providers) {
        this.checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, service, "service");
        this.providedServices.checkNameNotAlreadyDeclared(service);
        if (providers == null || providers.length == 0) {
            throw new IllegalArgumentException("Providers cannot be null or empty");
        }
        for (final String provider : providers) {
            CheckMethodAdapter.checkInternalName(53, provider, "provider");
        }
        super.visitProvide(service, providers);
    }
    
    @Override
    public void visitEnd() {
        this.checkVisitEndNotCalled();
        this.visitEndCalled = true;
        super.visitEnd();
    }
    
    private void checkVisitEndNotCalled() {
        if (this.visitEndCalled) {
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        }
    }
    
    private static class NameSet
    {
        private final String type;
        private final HashSet<String> names;
        
        NameSet(final String type) {
            this.type = type;
            this.names = new HashSet<String>();
        }
        
        void checkNameNotAlreadyDeclared(final String name) {
            if (!this.names.add(name)) {
                throw new IllegalArgumentException(this.type + " '" + name + "' already declared");
            }
        }
    }
}

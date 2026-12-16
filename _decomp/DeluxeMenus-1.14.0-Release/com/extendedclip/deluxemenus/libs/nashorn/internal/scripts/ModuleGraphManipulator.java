// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.scripts;

final class ModuleGraphManipulator
{
    private static final Module MY_MODULE;
    private static final String MY_PKG_NAME;
    
    private ModuleGraphManipulator() {
    }
    
    private static void addExport(final Module otherMod) {
        ModuleGraphManipulator.MY_MODULE.addExports(ModuleGraphManipulator.MY_PKG_NAME, otherMod);
    }
    
    static {
        final Class<?> myClass = ModuleGraphManipulator.class;
        MY_MODULE = myClass.getModule();
        final String myName = myClass.getName();
        MY_PKG_NAME = myName.substring(0, myName.lastIndexOf(46));
        final Module nashornModule = myClass.getClassLoader().getClass().getModule();
        if (ModuleGraphManipulator.MY_MODULE == nashornModule) {
            throw new IllegalStateException(myClass + " loaded by wrong loader!");
        }
        ModuleGraphManipulator.MY_MODULE.addOpens(ModuleGraphManipulator.MY_PKG_NAME, nashornModule);
    }
}

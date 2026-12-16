// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.Map;
import java.util.Collection;

public interface CodeInstaller
{
    Context getContext();
    
    Class<?> install(final String className, final byte[] bytecode);
    
    void initialize(final Collection<Class<?>> classes, final Source source, final Object[] constants);
    
    void verify(final byte[] code);
    
    long getUniqueScriptId();
    
    void storeScript(final String cacheKey, final Source source, final String mainClassName, final Map<String, byte[]> classBytes, final Map<Integer, FunctionInitializer> initializers, final Object[] constants, final int compilationId);
    
    StoredScript loadScript(final Source source, final String functionKey);
    
    CodeInstaller getOnDemandCompilationInstaller();
    
    CodeInstaller getMultiClassCodeInstaller();
    
    boolean isCompatibleWith(final CodeInstaller other);
}

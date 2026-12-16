// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

import java.lang.reflect.ParameterizedType;

public class RegisterBuilder<T extends CommandHandler>
{
    private boolean allowPermissionInheritance;
    private String scanDirectory;
    private final Class<T> genericType;
    
    public static RegisterBuilder newBuilder() {
        return new RegisterBuilder();
    }
    
    private RegisterBuilder() {
        this.genericType = (Class)((ParameterizedType)this.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }
    
    public RegisterBuilder<T> inheritPermissions(final boolean allowInheritance) {
        this.allowPermissionInheritance = allowInheritance;
        return this;
    }
    
    public RegisterBuilder<T> scanDirectory(final String directoryName) {
        this.scanDirectory = directoryName;
        return this;
    }
}

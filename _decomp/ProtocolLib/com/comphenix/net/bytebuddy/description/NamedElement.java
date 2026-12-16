// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.description;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.utility.nullability.AlwaysNull;

public interface NamedElement
{
    @AlwaysNull
    public static final String NO_NAME = null;
    public static final String EMPTY_NAME = "";
    
    String getActualName();
    
    public interface WithDescriptor extends NamedElement
    {
        @AlwaysNull
        public static final String NON_GENERIC_SIGNATURE = null;
        
        String getDescriptor();
        
        @MaybeNull
        String getGenericSignature();
    }
    
    public interface WithGenericName extends WithRuntimeName
    {
        String toGenericString();
    }
    
    public interface WithRuntimeName extends NamedElement
    {
        String getName();
        
        String getInternalName();
    }
    
    public interface WithOptionalName extends NamedElement
    {
        boolean isNamed();
    }
}

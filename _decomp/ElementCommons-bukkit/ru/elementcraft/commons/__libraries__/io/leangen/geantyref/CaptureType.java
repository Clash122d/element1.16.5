// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.Type;

public interface CaptureType extends Type
{
    Type[] getUpperBounds();
    
    void setUpperBounds(final Type[] p0);
    
    Type[] getLowerBounds();
    
    TypeVariable<?> getTypeVariable();
    
    WildcardType getWildcardType();
}

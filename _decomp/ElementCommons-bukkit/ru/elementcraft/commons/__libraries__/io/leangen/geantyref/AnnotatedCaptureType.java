// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.AnnotatedWildcardType;
import java.lang.reflect.AnnotatedTypeVariable;
import java.lang.reflect.AnnotatedType;

interface AnnotatedCaptureType extends AnnotatedType
{
    AnnotatedType[] getAnnotatedUpperBounds();
    
    AnnotatedType[] getAnnotatedLowerBounds();
    
    AnnotatedTypeVariable getAnnotatedTypeVariable();
    
    AnnotatedWildcardType getAnnotatedWildcardType();
    
    void setAnnotatedUpperBounds(final AnnotatedType[] p0);
}

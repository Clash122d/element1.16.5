// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import javax.annotation.Nullable;
import java.lang.annotation.Annotation;

interface AnnotationWrapper
{
    @Nullable
    Annotation getAnnotation();
    
    @Nullable
    Class<? extends Annotation> getAnnotationType();
}

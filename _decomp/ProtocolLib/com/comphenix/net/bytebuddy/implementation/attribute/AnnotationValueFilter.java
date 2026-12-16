// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.attribute;

import com.comphenix.net.bytebuddy.description.type.RecordComponentDescription;
import com.comphenix.net.bytebuddy.description.field.FieldDescription;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;

public interface AnnotationValueFilter
{
    boolean isRelevant(final AnnotationDescription p0, final MethodDescription.InDefinedShape p1);
    
    public enum Default implements AnnotationValueFilter, Factory
    {
        SKIP_DEFAULTS {
            public boolean isRelevant(final AnnotationDescription annotationDescription, final MethodDescription.InDefinedShape methodDescription) {
                final Object defaultValue = methodDescription.getDefaultValue();
                return defaultValue == null || !defaultValue.equals(annotationDescription.getValue(methodDescription));
            }
        }, 
        APPEND_DEFAULTS {
            public boolean isRelevant(final AnnotationDescription annotationDescription, final MethodDescription.InDefinedShape methodDescription) {
                return true;
            }
        };
        
        public AnnotationValueFilter on(final TypeDescription instrumentedType) {
            return this;
        }
        
        public AnnotationValueFilter on(final FieldDescription fieldDescription) {
            return this;
        }
        
        public AnnotationValueFilter on(final MethodDescription methodDescription) {
            return this;
        }
        
        public AnnotationValueFilter on(final RecordComponentDescription recordComponentDescription) {
            return this;
        }
    }
    
    public interface Factory
    {
        AnnotationValueFilter on(final TypeDescription p0);
        
        AnnotationValueFilter on(final FieldDescription p0);
        
        AnnotationValueFilter on(final MethodDescription p0);
        
        AnnotationValueFilter on(final RecordComponentDescription p0);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.auxiliary;

import java.util.Collection;
import java.util.Collections;
import java.lang.annotation.Annotation;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationDescription;
import com.comphenix.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import com.comphenix.net.bytebuddy.dynamic.scaffold.MethodGraph;
import com.comphenix.net.bytebuddy.dynamic.scaffold.TypeValidation;
import com.comphenix.net.bytebuddy.ByteBuddy;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import com.comphenix.net.bytebuddy.implementation.MethodAccessorFactory;
import com.comphenix.net.bytebuddy.ClassFileVersion;
import com.comphenix.net.bytebuddy.utility.RandomString;

public enum TrivialType implements AuxiliaryType
{
    SIGNATURE_RELEVANT(true), 
    PLAIN(false);
    
    private final boolean eager;
    
    private TrivialType(final boolean eager) {
        this.eager = eager;
    }
    
    public String getSuffix() {
        return RandomString.hashOf(this.name().hashCode());
    }
    
    public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
        return new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).with(MethodGraph.Empty.INSTANCE).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).annotateType(this.eager ? Collections.singletonList(AnnotationDescription.Builder.ofType(SignatureRelevant.class).build(false)) : Collections.emptyList()).name(auxiliaryTypeName).modifiers(TrivialType.DEFAULT_TYPE_MODIFIER).make();
    }
}

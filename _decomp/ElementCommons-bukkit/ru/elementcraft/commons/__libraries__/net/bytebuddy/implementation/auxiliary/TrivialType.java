// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary;

import java.util.Collection;
import java.util.Collections;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;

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

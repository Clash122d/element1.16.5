// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner
{
    @Nullable
    FqName getFqName();
    
    @NotNull
    Collection<JavaClassifierType> getSupertypes();
    
    @NotNull
    Collection<Name> getInnerClassNames();
    
    @Nullable
    JavaClass getOuterClass();
    
    boolean isInterface();
    
    boolean isAnnotationType();
    
    boolean isEnum();
    
    boolean isRecord();
    
    boolean isSealed();
    
    @NotNull
    Sequence<JavaClassifierType> getPermittedTypes();
    
    @Nullable
    LightClassOriginKind getLightClassOriginKind();
    
    @NotNull
    Collection<JavaMethod> getMethods();
    
    @NotNull
    Collection<JavaField> getFields();
    
    @NotNull
    Collection<JavaConstructor> getConstructors();
    
    @NotNull
    Collection<JavaRecordComponent> getRecordComponents();
    
    boolean hasDefaultConstructor();
}

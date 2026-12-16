// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.TrivialType;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface MethodRebaseResolver
{
    Resolution resolve(final MethodDescription.InDefinedShape p0);
    
    List<DynamicType> getAuxiliaryTypes();
    
    Map<MethodDescription.SignatureToken, Resolution> asTokenMap();
    
    public enum Disabled implements MethodRebaseResolver
    {
        INSTANCE;
        
        public Resolution resolve(final MethodDescription.InDefinedShape methodDescription) {
            return new Resolution.Preserved(methodDescription);
        }
        
        public List<DynamicType> getAuxiliaryTypes() {
            return Collections.emptyList();
        }
        
        public Map<MethodDescription.SignatureToken, Resolution> asTokenMap() {
            return Collections.emptyMap();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Default implements MethodRebaseResolver
    {
        private final Map<MethodDescription.InDefinedShape, Resolution> resolutions;
        private final List<DynamicType> dynamicTypes;
        
        protected Default(final Map<MethodDescription.InDefinedShape, Resolution> resolutions, final List<DynamicType> dynamicTypes) {
            this.resolutions = resolutions;
            this.dynamicTypes = dynamicTypes;
        }
        
        public static MethodRebaseResolver make(final TypeDescription instrumentedType, final Set<? extends MethodDescription.SignatureToken> rebaseables, final ClassFileVersion classFileVersion, final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy, final MethodNameTransformer methodNameTransformer) {
            DynamicType placeholderType = null;
            final Map<MethodDescription.InDefinedShape, Resolution> resolutions = new HashMap<MethodDescription.InDefinedShape, Resolution>();
            for (final MethodDescription.InDefinedShape instrumentedMethod : instrumentedType.getDeclaredMethods()) {
                if (rebaseables.contains(instrumentedMethod.asSignatureToken())) {
                    Resolution resolution;
                    if (instrumentedMethod.isConstructor()) {
                        if (placeholderType == null) {
                            placeholderType = TrivialType.SIGNATURE_RELEVANT.make(auxiliaryTypeNamingStrategy.name(instrumentedType, TrivialType.SIGNATURE_RELEVANT), classFileVersion, MethodAccessorFactory.Illegal.INSTANCE);
                        }
                        resolution = Resolution.ForRebasedConstructor.of(instrumentedMethod, placeholderType.getTypeDescription());
                    }
                    else {
                        resolution = Resolution.ForRebasedMethod.of(instrumentedType, instrumentedMethod, methodNameTransformer);
                    }
                    resolutions.put(instrumentedMethod, resolution);
                }
            }
            return (placeholderType == null) ? new Default(resolutions, Collections.emptyList()) : new Default(resolutions, Collections.singletonList(placeholderType));
        }
        
        public Resolution resolve(final MethodDescription.InDefinedShape methodDescription) {
            final Resolution resolution = this.resolutions.get(methodDescription);
            return (resolution == null) ? new Resolution.Preserved(methodDescription) : resolution;
        }
        
        public List<DynamicType> getAuxiliaryTypes() {
            return this.dynamicTypes;
        }
        
        public Map<MethodDescription.SignatureToken, Resolution> asTokenMap() {
            final Map<MethodDescription.SignatureToken, Resolution> tokenMap = new HashMap<MethodDescription.SignatureToken, Resolution>();
            for (final Map.Entry<MethodDescription.InDefinedShape, Resolution> entry : this.resolutions.entrySet()) {
                tokenMap.put(entry.getKey().asSignatureToken(), entry.getValue());
            }
            return tokenMap;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.resolutions.equals(((Default)o).resolutions) && this.dynamicTypes.equals(((Default)o).dynamicTypes));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.resolutions.hashCode()) * 31 + this.dynamicTypes.hashCode();
        }
    }
    
    public interface Resolution
    {
        boolean isRebased();
        
        MethodDescription.InDefinedShape getResolvedMethod();
        
        TypeList getAppendedParameters();
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Preserved implements Resolution
        {
            private final MethodDescription.InDefinedShape methodDescription;
            
            public Preserved(final MethodDescription.InDefinedShape methodDescription) {
                this.methodDescription = methodDescription;
            }
            
            public boolean isRebased() {
                return false;
            }
            
            public MethodDescription.InDefinedShape getResolvedMethod() {
                return this.methodDescription;
            }
            
            public TypeList getAppendedParameters() {
                throw new IllegalStateException("Cannot process additional parameters for non-rebased method: " + this.methodDescription);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((Preserved)o).methodDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForRebasedMethod implements Resolution
        {
            private final MethodDescription.InDefinedShape methodDescription;
            
            protected ForRebasedMethod(final MethodDescription.InDefinedShape methodDescription) {
                this.methodDescription = methodDescription;
            }
            
            public static Resolution of(final TypeDescription instrumentedType, final MethodDescription.InDefinedShape methodDescription, final MethodNameTransformer methodNameTransformer) {
                return new ForRebasedMethod(new RebasedMethod(instrumentedType, methodDescription, methodNameTransformer));
            }
            
            public boolean isRebased() {
                return true;
            }
            
            public MethodDescription.InDefinedShape getResolvedMethod() {
                return this.methodDescription;
            }
            
            public TypeList getAppendedParameters() {
                return new TypeList.Empty();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((ForRebasedMethod)o).methodDescription));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }
            
            protected static class RebasedMethod extends MethodDescription.InDefinedShape.AbstractBase
            {
                private final TypeDescription instrumentedType;
                private final MethodDescription.InDefinedShape methodDescription;
                private final MethodNameTransformer methodNameTransformer;
                
                protected RebasedMethod(final TypeDescription instrumentedType, final MethodDescription.InDefinedShape methodDescription, final MethodNameTransformer methodNameTransformer) {
                    this.instrumentedType = instrumentedType;
                    this.methodDescription = methodDescription;
                    this.methodNameTransformer = methodNameTransformer;
                }
                
                public TypeDescription.Generic getReturnType() {
                    return this.methodDescription.getReturnType().asRawType();
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new ParameterList.Explicit.ForTypes(this, this.methodDescription.getParameters().asTypeList().asRawTypes());
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return this.methodDescription.getExceptionTypes().asRawTypes();
                }
                
                @AlwaysNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return AnnotationValue.UNDEFINED;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return new TypeList.Generic.Empty();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.methodDescription.getDeclaringType();
                }
                
                public int getModifiers() {
                    return 0x1000 | (this.methodDescription.isStatic() ? 8 : 0) | (this.methodDescription.isNative() ? 272 : 0) | ((this.instrumentedType.isInterface() && !this.methodDescription.isNative()) ? 1 : 2);
                }
                
                public String getInternalName() {
                    return this.methodNameTransformer.transform(this.methodDescription);
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForRebasedConstructor implements Resolution
        {
            private final MethodDescription.InDefinedShape methodDescription;
            private final TypeDescription placeholderType;
            
            protected ForRebasedConstructor(final MethodDescription.InDefinedShape methodDescription, final TypeDescription placeholderType) {
                this.methodDescription = methodDescription;
                this.placeholderType = placeholderType;
            }
            
            public static Resolution of(final MethodDescription.InDefinedShape methodDescription, final TypeDescription placeholderType) {
                return new ForRebasedConstructor(new RebasedConstructor(methodDescription, placeholderType), placeholderType);
            }
            
            public boolean isRebased() {
                return true;
            }
            
            public MethodDescription.InDefinedShape getResolvedMethod() {
                return this.methodDescription;
            }
            
            public TypeList getAppendedParameters() {
                return new TypeList.Explicit(new TypeDescription[] { this.placeholderType });
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.methodDescription.equals(((ForRebasedConstructor)o).methodDescription) && this.placeholderType.equals(((ForRebasedConstructor)o).placeholderType));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.placeholderType.hashCode();
            }
            
            protected static class RebasedConstructor extends MethodDescription.InDefinedShape.AbstractBase
            {
                private final MethodDescription.InDefinedShape methodDescription;
                private final TypeDescription placeholderType;
                
                protected RebasedConstructor(final MethodDescription.InDefinedShape methodDescription, final TypeDescription placeholderType) {
                    this.methodDescription = methodDescription;
                    this.placeholderType = placeholderType;
                }
                
                public TypeDescription.Generic getReturnType() {
                    return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                }
                
                public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                    return new ParameterList.Explicit.ForTypes(this, CompoundList.of(this.methodDescription.getParameters().asTypeList().asErasures(), this.placeholderType));
                }
                
                public TypeList.Generic getExceptionTypes() {
                    return this.methodDescription.getExceptionTypes().asRawTypes();
                }
                
                @AlwaysNull
                public AnnotationValue<?, ?> getDefaultValue() {
                    return AnnotationValue.UNDEFINED;
                }
                
                public TypeList.Generic getTypeVariables() {
                    return new TypeList.Generic.Empty();
                }
                
                public AnnotationList getDeclaredAnnotations() {
                    return new AnnotationList.Empty();
                }
                
                @Nonnull
                public TypeDescription getDeclaringType() {
                    return this.methodDescription.getDeclaringType();
                }
                
                public int getModifiers() {
                    return 4098;
                }
                
                public String getInternalName() {
                    return "<init>";
                }
            }
        }
    }
}

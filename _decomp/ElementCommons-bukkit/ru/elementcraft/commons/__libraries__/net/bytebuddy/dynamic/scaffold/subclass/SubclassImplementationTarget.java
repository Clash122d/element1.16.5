// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation.Target.AbstractBase;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;

@HashCodeAndEqualsPlugin.Enhance
public class SubclassImplementationTarget extends Implementation.Target.AbstractBase
{
    protected final OriginTypeResolver originTypeResolver;
    
    protected SubclassImplementationTarget(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final DefaultMethodInvocation defaultMethodInvocation, final OriginTypeResolver originTypeResolver) {
        super(instrumentedType, methodGraph, defaultMethodInvocation);
        this.originTypeResolver = originTypeResolver;
    }
    
    public Implementation.SpecialMethodInvocation invokeSuper(final MethodDescription.SignatureToken token) {
        return token.getName().equals("<init>") ? this.invokeConstructor(token) : this.invokeMethod(token);
    }
    
    private Implementation.SpecialMethodInvocation invokeConstructor(final MethodDescription.SignatureToken token) {
        final TypeDescription.Generic superClass = this.instrumentedType.getSuperClass();
        final MethodList<?> candidates = (superClass == null) ? new MethodList.Empty<Object>() : superClass.getDeclaredMethods().filter(ElementMatchers.hasSignature(token).and((ElementMatcher<? super Object>)ElementMatchers.isVisibleTo(this.instrumentedType)));
        return (candidates.size() == 1) ? Implementation.SpecialMethodInvocation.Simple.of(candidates.getOnly(), superClass.asErasure()) : Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
    }
    
    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming super class for given instance.")
    private Implementation.SpecialMethodInvocation invokeMethod(final MethodDescription.SignatureToken token) {
        final MethodGraph.Node methodNode = this.methodGraph.getSuperClassGraph().locate(token);
        return methodNode.getSort().isUnique() ? Implementation.SpecialMethodInvocation.Simple.of(methodNode.getRepresentative(), this.instrumentedType.getSuperClass().asErasure()) : Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
    }
    
    public TypeDefinition getOriginType() {
        return this.originTypeResolver.identify(this.instrumentedType);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.originTypeResolver.equals(((SubclassImplementationTarget)o).originTypeResolver)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.originTypeResolver.hashCode();
    }
    
    public enum OriginTypeResolver
    {
        SUPER_CLASS {
            @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming super class for given instance.")
            @Override
            protected TypeDefinition identify(final TypeDescription typeDescription) {
                return typeDescription.getSuperClass();
            }
        }, 
        LEVEL_TYPE {
            @Override
            protected TypeDefinition identify(final TypeDescription typeDescription) {
                return typeDescription;
            }
        };
        
        protected abstract TypeDefinition identify(final TypeDescription p0);
    }
    
    public enum Factory implements Implementation.Target.Factory
    {
        SUPER_CLASS(OriginTypeResolver.SUPER_CLASS), 
        LEVEL_TYPE(OriginTypeResolver.LEVEL_TYPE);
        
        private final OriginTypeResolver originTypeResolver;
        
        private Factory(final OriginTypeResolver originTypeResolver) {
            this.originTypeResolver = originTypeResolver;
        }
        
        public Implementation.Target make(final TypeDescription instrumentedType, final MethodGraph.Linked methodGraph, final ClassFileVersion classFileVersion) {
            return new SubclassImplementationTarget(instrumentedType, methodGraph, DefaultMethodInvocation.of(classFileVersion), this.originTypeResolver);
        }
    }
}

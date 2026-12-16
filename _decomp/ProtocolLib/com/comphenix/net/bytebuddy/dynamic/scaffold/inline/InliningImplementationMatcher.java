// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.dynamic.scaffold.inline;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.LatentMatcher;

@HashCodeAndEqualsPlugin.Enhance
public class InliningImplementationMatcher implements LatentMatcher<MethodDescription>
{
    private final LatentMatcher<? super MethodDescription> ignoredMethods;
    private final ElementMatcher<? super MethodDescription> predefinedMethodSignatures;
    
    protected InliningImplementationMatcher(final LatentMatcher<? super MethodDescription> ignoredMethods, final ElementMatcher<? super MethodDescription> predefinedMethodSignatures) {
        this.ignoredMethods = ignoredMethods;
        this.predefinedMethodSignatures = predefinedMethodSignatures;
    }
    
    protected static LatentMatcher<MethodDescription> of(final LatentMatcher<? super MethodDescription> ignoredMethods, final TypeDescription originalType) {
        ElementMatcher.Junction<MethodDescription> predefinedMethodSignatures = ElementMatchers.none();
        for (final MethodDescription methodDescription : originalType.getDeclaredMethods()) {
            ElementMatcher.Junction<MethodDescription> signature = methodDescription.isConstructor() ? ElementMatchers.isConstructor() : ElementMatchers.named(methodDescription.getName());
            signature = signature.and((ElementMatcher<? super MethodDescription>)ElementMatchers.returns(methodDescription.getReturnType().asErasure()));
            signature = signature.and((ElementMatcher<? super MethodDescription>)ElementMatchers.takesArguments(methodDescription.getParameters().asTypeList().asErasures()));
            predefinedMethodSignatures = predefinedMethodSignatures.or((ElementMatcher<? super MethodDescription>)signature);
        }
        return new InliningImplementationMatcher(ignoredMethods, predefinedMethodSignatures);
    }
    
    public ElementMatcher<? super MethodDescription> resolve(final TypeDescription typeDescription) {
        return ElementMatchers.not((ElementMatcher<? super Object>)this.ignoredMethods.resolve(typeDescription)).and(ElementMatchers.isVirtual().and(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isFinal())).or((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(typeDescription))).or(ElementMatchers.isDeclaredBy(typeDescription).and(ElementMatchers.not((ElementMatcher<? super Object>)this.predefinedMethodSignatures)));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.ignoredMethods.equals(((InliningImplementationMatcher)o).ignoredMethods) && this.predefinedMethodSignatures.equals(((InliningImplementationMatcher)o).predefinedMethodSignatures));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.ignoredMethods.hashCode()) * 31 + this.predefinedMethodSignatures.hashCode();
    }
}

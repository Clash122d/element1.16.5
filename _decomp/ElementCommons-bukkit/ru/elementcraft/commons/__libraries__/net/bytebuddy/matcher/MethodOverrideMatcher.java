// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Iterator;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

@HashCodeAndEqualsPlugin.Enhance
public class MethodOverrideMatcher<T extends MethodDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super TypeDescription.Generic> matcher;
    
    public MethodOverrideMatcher(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        final Set<TypeDescription> duplicates = new HashSet<TypeDescription>();
        for (final TypeDefinition typeDefinition : target.getDeclaringType()) {
            if (this.matches(target, typeDefinition) || this.matches(target, typeDefinition.getInterfaces(), duplicates)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean matches(final MethodDescription target, final List<? extends TypeDefinition> typeDefinitions, final Set<TypeDescription> duplicates) {
        for (final TypeDefinition anInterface : typeDefinitions) {
            if (duplicates.add(anInterface.asErasure()) && (this.matches(target, anInterface) || this.matches(target, anInterface.getInterfaces(), duplicates))) {
                return true;
            }
        }
        return false;
    }
    
    private boolean matches(final MethodDescription target, final TypeDefinition typeDefinition) {
        for (final MethodDescription methodDescription : typeDefinition.getDeclaredMethods().filter(ElementMatchers.isVirtual())) {
            if (methodDescription.asSignatureToken().equals(target.asSignatureToken())) {
                if (this.matcher.matches(typeDefinition.asGenericType())) {
                    return true;
                }
                break;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "isOverriddenFrom(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((MethodOverrideMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}

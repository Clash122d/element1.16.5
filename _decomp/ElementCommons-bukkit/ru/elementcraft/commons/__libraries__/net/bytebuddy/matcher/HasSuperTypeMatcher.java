// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Queue;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.QueueFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class HasSuperTypeMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super TypeDescription.Generic> matcher;
    
    public HasSuperTypeMatcher(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        final Set<TypeDescription> previous = new HashSet<TypeDescription>();
        for (final TypeDefinition typeDefinition : target) {
            if (!previous.add(typeDefinition.asErasure())) {
                return false;
            }
            if (this.matcher.matches(typeDefinition.asGenericType())) {
                return true;
            }
            final Queue<TypeDefinition> interfaceTypes = QueueFactory.make((Collection<? extends TypeDefinition>)typeDefinition.getInterfaces());
            while (!interfaceTypes.isEmpty()) {
                final TypeDefinition interfaceType = interfaceTypes.remove();
                if (previous.add(interfaceType.asErasure())) {
                    if (this.matcher.matches(interfaceType.asGenericType())) {
                        return true;
                    }
                    interfaceTypes.addAll((Collection<?>)interfaceType.getInterfaces());
                }
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "hasSuperType(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((HasSuperTypeMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}

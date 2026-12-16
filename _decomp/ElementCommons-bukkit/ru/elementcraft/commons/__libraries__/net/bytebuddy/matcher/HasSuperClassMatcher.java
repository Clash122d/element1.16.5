// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

@HashCodeAndEqualsPlugin.Enhance
public class HasSuperClassMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T>
{
    private final ElementMatcher<? super TypeDescription.Generic> matcher;
    
    public HasSuperClassMatcher(final ElementMatcher<? super TypeDescription.Generic> matcher) {
        this.matcher = matcher;
    }
    
    @Override
    protected boolean doMatch(final T target) {
        if (target.isInterface()) {
            return this.matcher.matches(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class));
        }
        for (final TypeDefinition typeDefinition : target) {
            if (this.matcher.matches(typeDefinition.asGenericType())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "hasSuperClass(" + this.matcher + ")";
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((HasSuperClassMatcher)o).matcher)));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() * 31 + this.matcher.hashCode();
    }
}

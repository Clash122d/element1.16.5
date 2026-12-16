// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;

public class TypeVariableToken implements ByteCodeElement.Token<TypeVariableToken>
{
    private final String symbol;
    private final List<? extends TypeDescription.Generic> bounds;
    private final List<? extends AnnotationDescription> annotations;
    private transient /* synthetic */ int hashCode;
    
    public TypeVariableToken(final String symbol, final List<? extends TypeDescription.Generic> bounds) {
        this(symbol, bounds, Collections.emptyList());
    }
    
    public TypeVariableToken(final String symbol, final List<? extends TypeDescription.Generic> bounds, final List<? extends AnnotationDescription> annotations) {
        this.symbol = symbol;
        this.bounds = bounds;
        this.annotations = annotations;
    }
    
    public static TypeVariableToken of(final TypeDescription.Generic typeVariable, final ElementMatcher<? super TypeDescription> matcher) {
        return new TypeVariableToken(typeVariable.getSymbol(), typeVariable.getUpperBounds().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(matcher)), typeVariable.getDeclaredAnnotations());
    }
    
    public String getSymbol() {
        return this.symbol;
    }
    
    public TypeList.Generic getBounds() {
        return new TypeList.Generic.Explicit(this.bounds);
    }
    
    public AnnotationList getAnnotations() {
        return new AnnotationList.Explicit(this.annotations);
    }
    
    public TypeVariableToken accept(final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor) {
        return new TypeVariableToken(this.symbol, this.getBounds().accept(visitor), this.annotations);
    }
    
    @CachedReturnPlugin.Enhance("hashCode")
    @Override
    public int hashCode() {
        int n;
        if (this.hashCode != 0) {
            n = 0;
        }
        else {
            int result = this.symbol.hashCode();
            result = 31 * result + this.bounds.hashCode();
            result = (n = 31 * result + this.annotations.hashCode());
        }
        int hashCode = n;
        if (hashCode == 0) {
            hashCode = this.hashCode;
        }
        else {
            this.hashCode = hashCode;
        }
        return hashCode;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeVariableToken)) {
            return false;
        }
        final TypeVariableToken typeVariableToken = (TypeVariableToken)other;
        return this.symbol.equals(typeVariableToken.symbol) && this.bounds.equals(typeVariableToken.bounds) && this.annotations.equals(typeVariableToken.annotations);
    }
    
    @Override
    public String toString() {
        return this.symbol;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.description;

import com.comphenix.net.bytebuddy.matcher.FilterableList;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.type.TypeList;
import com.comphenix.net.bytebuddy.utility.nullability.AlwaysNull;

public interface TypeVariableSource extends ModifierReviewable.OfAbstraction
{
    @AlwaysNull
    public static final TypeVariableSource UNDEFINED = null;
    
    TypeList.Generic getTypeVariables();
    
    @MaybeNull
    TypeVariableSource getEnclosingSource();
    
    boolean isInferrable();
    
    @MaybeNull
    TypeDescription.Generic findVariable(final String p0);
    
    TypeDescription.Generic findExpectedVariable(final String p0);
    
     <T> T accept(final Visitor<T> p0);
    
    boolean isGenerified();
    
    public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements TypeVariableSource
    {
        @MaybeNull
        public TypeDescription.Generic findVariable(final String symbol) {
            final TypeList.Generic typeVariables = ((FilterableList<Object, TypeList.Generic>)this.getTypeVariables()).filter(ElementMatchers.named(symbol));
            if (typeVariables.isEmpty()) {
                final TypeVariableSource enclosingSource = this.getEnclosingSource();
                return (enclosingSource == null) ? TypeDescription.Generic.UNDEFINED : enclosingSource.findVariable(symbol);
            }
            return ((FilterableList<TypeDescription.Generic, S>)typeVariables).getOnly();
        }
        
        public TypeDescription.Generic findExpectedVariable(final String symbol) {
            final TypeDescription.Generic variable = this.findVariable(symbol);
            if (variable == null) {
                throw new IllegalArgumentException("Cannot resolve " + symbol + " from " + this.toSafeString());
            }
            return variable;
        }
        
        protected abstract String toSafeString();
    }
    
    public interface Visitor<T>
    {
        T onType(final TypeDescription p0);
        
        T onMethod(final MethodDescription.InDefinedShape p0);
        
        public enum NoOp implements Visitor<TypeVariableSource>
        {
            INSTANCE;
            
            public TypeVariableSource onType(final TypeDescription typeDescription) {
                return typeDescription;
            }
            
            public TypeVariableSource onMethod(final MethodDescription.InDefinedShape methodDescription) {
                return methodDescription;
            }
        }
    }
}

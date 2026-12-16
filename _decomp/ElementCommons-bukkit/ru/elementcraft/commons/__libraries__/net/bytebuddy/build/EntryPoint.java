// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.MethodGraph;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import java.io.Serializable;

public interface EntryPoint extends Serializable
{
    ByteBuddy byteBuddy(final ClassFileVersion p0);
    
    DynamicType.Builder<?> transform(final TypeDescription p0, final ByteBuddy p1, final ClassFileLocator p2, final MethodNameTransformer p3);
    
    public enum Default implements EntryPoint
    {
        REBASE {
            public ByteBuddy byteBuddy(final ClassFileVersion classFileVersion) {
                return new ByteBuddy(classFileVersion);
            }
            
            public DynamicType.Builder<?> transform(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
                return byteBuddy.rebase(typeDescription, classFileLocator, methodNameTransformer);
            }
        }, 
        REDEFINE {
            public ByteBuddy byteBuddy(final ClassFileVersion classFileVersion) {
                return new ByteBuddy(classFileVersion);
            }
            
            public DynamicType.Builder<?> transform(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
                return byteBuddy.redefine(typeDescription, classFileLocator);
            }
        }, 
        REDEFINE_LOCAL {
            public ByteBuddy byteBuddy(final ClassFileVersion classFileVersion) {
                return new ByteBuddy(classFileVersion).with(Implementation.Context.Disabled.Factory.INSTANCE);
            }
            
            public DynamicType.Builder<?> transform(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
                return byteBuddy.redefine(typeDescription, classFileLocator).ignoreAlso(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.isDeclaredBy(typeDescription)));
            }
        }, 
        DECORATE {
            public ByteBuddy byteBuddy(final ClassFileVersion classFileVersion) {
                return new ByteBuddy(classFileVersion).with(MethodGraph.Compiler.ForDeclaredMethods.INSTANCE).with(Implementation.Context.Disabled.Factory.INSTANCE);
            }
            
            public DynamicType.Builder<?> transform(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
                return byteBuddy.decorate(typeDescription, classFileLocator);
            }
        };
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Unvalidated implements EntryPoint
    {
        private static final long serialVersionUID = 1L;
        private final EntryPoint delegate;
        
        public Unvalidated(final EntryPoint delegate) {
            this.delegate = delegate;
        }
        
        public ByteBuddy byteBuddy(final ClassFileVersion classFileVersion) {
            return this.delegate.byteBuddy(classFileVersion).with(TypeValidation.DISABLED);
        }
        
        public DynamicType.Builder<?> transform(final TypeDescription typeDescription, final ByteBuddy byteBuddy, final ClassFileLocator classFileLocator, final MethodNameTransformer methodNameTransformer) {
            return this.delegate.transform(typeDescription, byteBuddy, classFileLocator, methodNameTransformer);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((Unvalidated)o).delegate));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.delegate.hashCode();
        }
    }
}

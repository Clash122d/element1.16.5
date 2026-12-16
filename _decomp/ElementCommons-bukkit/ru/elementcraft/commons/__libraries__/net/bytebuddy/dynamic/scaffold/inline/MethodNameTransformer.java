// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface MethodNameTransformer
{
    String transform(final MethodDescription p0);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Suffixing implements MethodNameTransformer
    {
        private static final String DEFAULT_SUFFIX = "original$";
        private final String suffix;
        
        public static MethodNameTransformer withRandomSuffix() {
            return new Suffixing("original$" + RandomString.make());
        }
        
        public Suffixing(final String suffix) {
            this.suffix = suffix;
        }
        
        public String transform(final MethodDescription methodDescription) {
            return methodDescription.getInternalName() + "$" + this.suffix;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.suffix.equals(((Suffixing)o).suffix));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.suffix.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Prefixing implements MethodNameTransformer
    {
        private static final String DEFAULT_PREFIX = "original";
        private final String prefix;
        
        public Prefixing() {
            this("original");
        }
        
        public Prefixing(final String prefix) {
            this.prefix = prefix;
        }
        
        public String transform(final MethodDescription methodDescription) {
            return this.prefix + methodDescription.getInternalName();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.prefix.equals(((Prefixing)o).prefix));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.prefix.hashCode();
        }
    }
}

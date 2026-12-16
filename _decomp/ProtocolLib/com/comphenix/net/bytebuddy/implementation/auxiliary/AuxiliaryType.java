// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.auxiliary;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.utility.RandomString;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import com.comphenix.net.bytebuddy.description.modifier.SyntheticState;
import com.comphenix.net.bytebuddy.dynamic.DynamicType;
import com.comphenix.net.bytebuddy.implementation.MethodAccessorFactory;
import com.comphenix.net.bytebuddy.ClassFileVersion;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import com.comphenix.net.bytebuddy.description.modifier.ModifierContributor;

public interface AuxiliaryType
{
    @SuppressFBWarnings(value = { "MS_MUTABLE_ARRAY", "MS_OOI_PKGPROTECT" }, justification = "The array is not modified by class contract.")
    public static final ModifierContributor.ForType[] DEFAULT_TYPE_MODIFIER = { SyntheticState.SYNTHETIC };
    
    DynamicType make(final String p0, final ClassFileVersion p1, final MethodAccessorFactory p2);
    
    String getSuffix();
    
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE })
    public @interface SignatureRelevant {
    }
    
    public interface NamingStrategy
    {
        String name(final TypeDescription p0, final AuxiliaryType p1);
        
        public static class Enumerating implements NamingStrategy
        {
            private final String suffix;
            
            public Enumerating(final String suffix) {
                this.suffix = suffix;
            }
            
            public String name(final TypeDescription instrumentedType, final AuxiliaryType auxiliaryType) {
                return instrumentedType.getName() + "$" + this.suffix + "$" + RandomString.hashOf(auxiliaryType);
            }
        }
        
        public static class Suffixing implements NamingStrategy
        {
            private final String suffix;
            
            public Suffixing(final String suffix) {
                this.suffix = suffix;
            }
            
            public String name(final TypeDescription instrumentedType, final AuxiliaryType auxiliaryType) {
                return instrumentedType.getName() + "$" + this.suffix + "$" + auxiliaryType.getSuffix();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class SuffixingRandom implements NamingStrategy
        {
            private final String suffix;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final RandomString randomString;
            
            public SuffixingRandom(final String suffix) {
                this.suffix = suffix;
                this.randomString = new RandomString();
            }
            
            public String name(final TypeDescription instrumentedType, final AuxiliaryType auxiliaryType) {
                return instrumentedType.getName() + "$" + this.suffix + "$" + this.randomString.nextString();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.suffix.equals(((SuffixingRandom)o).suffix));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.suffix.hashCode();
            }
        }
    }
}

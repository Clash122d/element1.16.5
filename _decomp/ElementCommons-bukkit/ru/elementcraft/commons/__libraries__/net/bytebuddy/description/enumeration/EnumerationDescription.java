// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.CachedReturnPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;

public interface EnumerationDescription extends NamedElement
{
    String getValue();
    
    TypeDescription getEnumerationType();
    
     <T extends Enum<T>> T load(final Class<T> p0);
    
    public abstract static class AbstractBase implements EnumerationDescription
    {
        private transient /* synthetic */ int hashCode;
        
        public String getActualName() {
            return this.getValue();
        }
        
        @CachedReturnPlugin.Enhance("hashCode")
        @Override
        public int hashCode() {
            int hashCode = (this.hashCode != 0) ? 0 : (this.getValue().hashCode() + 31 * this.getEnumerationType().hashCode());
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
            if (!(other instanceof EnumerationDescription)) {
                return false;
            }
            final EnumerationDescription enumerationDescription = (EnumerationDescription)other;
            return this.getEnumerationType().equals(enumerationDescription.getEnumerationType()) && this.getValue().equals(enumerationDescription.getValue());
        }
        
        @Override
        public String toString() {
            return this.getValue();
        }
    }
    
    public static class ForLoadedEnumeration extends AbstractBase
    {
        private final Enum<?> value;
        
        public ForLoadedEnumeration(final Enum<?> value) {
            this.value = value;
        }
        
        public static List<EnumerationDescription> asList(final Enum<?>[] enumerations) {
            final List<EnumerationDescription> result = new ArrayList<EnumerationDescription>(enumerations.length);
            for (final Enum<?> enumeration : enumerations) {
                result.add(new ForLoadedEnumeration(enumeration));
            }
            return result;
        }
        
        public String getValue() {
            return this.value.name();
        }
        
        public TypeDescription getEnumerationType() {
            return TypeDescription.ForLoadedType.of(this.value.getDeclaringClass());
        }
        
        public <T extends Enum<T>> T load(final Class<T> type) {
            return (T)((this.value.getDeclaringClass() == type) ? this.value : Enum.valueOf(type, this.value.name()));
        }
    }
    
    public static class Latent extends AbstractBase
    {
        private final TypeDescription enumerationType;
        private final String value;
        
        public Latent(final TypeDescription enumerationType, final String value) {
            this.enumerationType = enumerationType;
            this.value = value;
        }
        
        public String getValue() {
            return this.value;
        }
        
        public TypeDescription getEnumerationType() {
            return this.enumerationType;
        }
        
        public <T extends Enum<T>> T load(final Class<T> type) {
            if (!this.enumerationType.represents(type)) {
                throw new IllegalArgumentException(type + " does not represent " + this.enumerationType);
            }
            return Enum.valueOf(type, this.value);
        }
    }
}

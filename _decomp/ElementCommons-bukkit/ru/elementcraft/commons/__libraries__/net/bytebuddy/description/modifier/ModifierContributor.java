// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

public interface ModifierContributor
{
    public static final int EMPTY_MASK = 0;
    
    int getMask();
    
    int getRange();
    
    boolean isDefault();
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Resolver<T extends ModifierContributor>
    {
        private final Collection<? extends T> modifierContributors;
        
        protected Resolver(final Collection<? extends T> modifierContributors) {
            this.modifierContributors = modifierContributors;
        }
        
        public static Resolver<ForType> of(final ForType... modifierContributor) {
            return of((Collection<? extends ForType>)Arrays.asList(modifierContributor));
        }
        
        public static Resolver<ForField> of(final ForField... modifierContributor) {
            return of((Collection<? extends ForField>)Arrays.asList(modifierContributor));
        }
        
        public static Resolver<ForMethod> of(final ForMethod... modifierContributor) {
            return of((Collection<? extends ForMethod>)Arrays.asList(modifierContributor));
        }
        
        public static Resolver<ForParameter> of(final ForParameter... modifierContributor) {
            return of((Collection<? extends ForParameter>)Arrays.asList(modifierContributor));
        }
        
        public static <S extends ModifierContributor> Resolver<S> of(final Collection<? extends S> modifierContributors) {
            return new Resolver<S>(modifierContributors);
        }
        
        public int resolve() {
            return this.resolve(0);
        }
        
        public int resolve(int modifiers) {
            for (final T modifierContributor : this.modifierContributors) {
                modifiers = ((modifiers & ~modifierContributor.getRange()) | modifierContributor.getMask());
            }
            return modifiers;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.modifierContributors.equals(((Resolver)o).modifierContributors));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.modifierContributors.hashCode();
        }
    }
    
    public interface ForType extends ModifierContributor
    {
        public static final int MASK = 163359;
    }
    
    public interface ForField extends ModifierContributor
    {
        public static final int MASK = 151775;
    }
    
    public interface ForMethod extends ModifierContributor
    {
        public static final int MASK = 7679;
    }
    
    public interface ForParameter extends ModifierContributor
    {
        public static final int MASK = 36880;
    }
}

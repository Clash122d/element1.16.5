// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;

public final class TraitInfo
{
    private boolean defaultTrait;
    private String name;
    private boolean trackStats;
    private Supplier<? extends Trait> supplier;
    private final Class<? extends Trait> trait;
    private boolean triedAnnotation;
    
    private TraitInfo(final Class<? extends Trait> trait) {
        this.trait = trait;
    }
    
    public TraitInfo asDefaultTrait() {
        this.defaultTrait = true;
        return this;
    }
    
    public void checkValid() {
        if (this.supplier == null) {
            try {
                this.trait.getConstructor((Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException e) {
                throw new IllegalArgumentException("Trait class must have a no-arguments constructor");
            }
        }
    }
    
    public Class<? extends Trait> getTraitClass() {
        return this.trait;
    }
    
    public String getTraitName() {
        if (this.name == null && !this.triedAnnotation) {
            final TraitName anno = this.trait.getAnnotation(TraitName.class);
            if (anno != null) {
                this.name = anno.value().toLowerCase();
            }
            this.triedAnnotation = true;
        }
        return this.name;
    }
    
    public boolean isDefaultTrait() {
        return this.defaultTrait;
    }
    
    public TraitInfo optInToStats() {
        this.trackStats = true;
        return this;
    }
    
    public boolean trackStats() {
        return this.trackStats;
    }
    
    public <T extends Trait> T tryCreateInstance() {
        if (this.supplier != null) {
            return (T)this.supplier.get();
        }
        try {
            return (T)this.trait.newInstance();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public TraitInfo withName(final String name) {
        Preconditions.checkNotNull((Object)name);
        this.name = name.toLowerCase();
        return this;
    }
    
    public TraitInfo withSupplier(final Supplier<? extends Trait> supplier) {
        this.supplier = supplier;
        return this;
    }
    
    public static TraitInfo create(final Class<? extends Trait> trait) {
        Preconditions.checkNotNull((Object)trait);
        return new TraitInfo(trait);
    }
}

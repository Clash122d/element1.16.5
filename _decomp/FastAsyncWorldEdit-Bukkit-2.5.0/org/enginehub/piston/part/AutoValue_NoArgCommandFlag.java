// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import com.sk89q.worldedit.util.formatting.text.Component;

final class AutoValue_NoArgCommandFlag extends NoArgCommandFlag
{
    private final Component description;
    private final char name;
    
    private AutoValue_NoArgCommandFlag(final Component description, final char name) {
        this.description = description;
        this.name = name;
    }
    
    @Override
    public Component getDescription() {
        return this.description;
    }
    
    @Override
    public char getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return "NoArgCommandFlag{description=" + this.description + ", name=" + this.name + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NoArgCommandFlag) {
            final NoArgCommandFlag that = (NoArgCommandFlag)o;
            return this.description.equals(that.getDescription()) && this.name == that.getName();
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.description.hashCode();
        h$ *= 1000003;
        h$ ^= this.name;
        return h$;
    }
    
    static final class Builder extends NoArgCommandFlag.Builder
    {
        private Component description;
        private Character name;
        
        @Override
        NoArgCommandFlag.Builder description(final Component description) {
            if (description == null) {
                throw new NullPointerException("Null description");
            }
            this.description = description;
            return this;
        }
        
        @Override
        NoArgCommandFlag.Builder name(final char name) {
            this.name = name;
            return this;
        }
        
        @Override
        public NoArgCommandFlag build() {
            String missing = "";
            if (this.description == null) {
                missing += " description";
            }
            if (this.name == null) {
                missing += " name";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_NoArgCommandFlag(this.description, this.name, null);
        }
    }
}

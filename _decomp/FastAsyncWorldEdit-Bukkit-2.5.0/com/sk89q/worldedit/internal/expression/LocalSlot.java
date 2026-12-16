// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public interface LocalSlot
{
    double getValue();
    
    public static final class Constant implements LocalSlot
    {
        private final double value;
        
        public Constant(final double value) {
            this.value = value;
        }
        
        @Override
        public double getValue() {
            return this.value;
        }
        
        @Override
        public String toString() {
            return String.valueOf(this.value);
        }
    }
    
    public static final class Variable implements LocalSlot
    {
        private double value;
        
        public Variable(final double value) {
            this.value = value;
        }
        
        public void setValue(final double value) {
            this.value = value;
        }
        
        @Override
        public double getValue() {
            return this.value;
        }
        
        @Override
        public String toString() {
            return String.valueOf(this.value);
        }
    }
}

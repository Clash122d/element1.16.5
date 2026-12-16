// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Objects;

public class IntPosition
{
    private final int x;
    private final int y;
    
    public IntPosition(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntPosition intPosition = (IntPosition)o;
        return this.x == intPosition.x && this.y == intPosition.y;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }
}

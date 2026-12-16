// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.similarity;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;

public class EditDistanceFrom<R>
{
    private final EditDistance<R> editDistance;
    private final CharSequence left;
    
    public EditDistanceFrom(final EditDistance<R> editDistance, final CharSequence left) {
        Validate.isTrue(editDistance != null, "The edit distance may not be null.", new Object[0]);
        this.editDistance = editDistance;
        this.left = left;
    }
    
    public R apply(final CharSequence right) {
        return this.editDistance.apply(this.left, right);
    }
    
    public EditDistance<R> getEditDistance() {
        return this.editDistance;
    }
    
    public CharSequence getLeft() {
        return this.left;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.math.ExpressionParseException;

public class ControlStringParseException extends RuntimeException
{
    private String descrip;
    private int fromIndex;
    private int toIndex;
    private ExpressionParseException epe;
    
    public ControlStringParseException(final String descrip) {
        this.descrip = null;
        this.fromIndex = -1;
        this.toIndex = -1;
        this.epe = null;
        this.descrip = descrip;
    }
    
    public ControlStringParseException(final String descrip, final int index) {
        this.descrip = null;
        this.fromIndex = -1;
        this.toIndex = -1;
        this.epe = null;
        this.descrip = descrip;
        this.fromIndex = index;
        this.toIndex = index;
    }
    
    public ControlStringParseException(final String descrip, final int fromIndex, final int toIndex) {
        this.descrip = null;
        this.fromIndex = -1;
        this.toIndex = -1;
        this.epe = null;
        this.descrip = descrip;
        this.fromIndex = fromIndex;
        this.toIndex = toIndex;
    }
    
    public ControlStringParseException(final String descrip, final int fromIndex, final int toIndex, final ExpressionParseException epe) {
        this.descrip = null;
        this.fromIndex = -1;
        this.toIndex = -1;
        this.epe = null;
        this.descrip = descrip;
        this.fromIndex = fromIndex;
        this.toIndex = toIndex;
        this.epe = epe;
    }
    
    public int getFromIndex() {
        return this.fromIndex;
    }
    
    public int getToIndex() {
        return this.toIndex;
    }
    
    public String getDescription() {
        return this.descrip;
    }
    
    public ExpressionParseException getExpressionParseException() {
        return this.epe;
    }
    
    @Override
    public String toString() {
        String e = "";
        if (this.epe != null) {
            e = "\n" + this.epe.toString();
        }
        if (this.fromIndex == -1 && this.toIndex == -1) {
            return this.descrip + e;
        }
        if (this.fromIndex == this.toIndex) {
            return this.descrip + " : [" + this.toIndex + "]" + e;
        }
        return this.descrip + " : [" + this.fromIndex + ", " + this.toIndex + "]" + e;
    }
}

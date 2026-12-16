// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.io.Serializable;

public final class UniqueTag implements Serializable
{
    static final long serialVersionUID = -4320556826714577259L;
    private static final int ID_NOT_FOUND = 1;
    private static final int ID_NULL_VALUE = 2;
    private static final int ID_DOUBLE_MARK = 3;
    public static final UniqueTag NOT_FOUND;
    public static final UniqueTag NULL_VALUE;
    public static final UniqueTag DOUBLE_MARK;
    private final int tagId;
    
    static {
        NOT_FOUND = new UniqueTag(1);
        NULL_VALUE = new UniqueTag(2);
        DOUBLE_MARK = new UniqueTag(3);
    }
    
    private UniqueTag(final int tagId) {
        this.tagId = tagId;
    }
    
    public Object readResolve() {
        switch (this.tagId) {
            case 1: {
                return UniqueTag.NOT_FOUND;
            }
            case 2: {
                return UniqueTag.NULL_VALUE;
            }
            case 3: {
                return UniqueTag.DOUBLE_MARK;
            }
            default: {
                throw new IllegalStateException(String.valueOf(this.tagId));
            }
        }
    }
    
    @Override
    public String toString() {
        String name = null;
        switch (this.tagId) {
            case 1: {
                name = "NOT_FOUND";
                break;
            }
            case 2: {
                name = "NULL_VALUE";
                break;
            }
            case 3: {
                name = "DOUBLE_MARK";
                break;
            }
            default: {
                throw Kit.codeBug();
            }
        }
        return String.valueOf(super.toString()) + ": " + name;
    }
}

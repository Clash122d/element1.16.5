// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

public enum ConstraintActionType
{
    RESTRICT, 
    CASCADE, 
    SET_DEFAULT, 
    SET_NULL;
    
    public String getSqlName() {
        if (this == ConstraintActionType.SET_DEFAULT) {
            return "SET DEFAULT";
        }
        if (this == ConstraintActionType.SET_NULL) {
            return "SET NULL";
        }
        return this.name();
    }
}

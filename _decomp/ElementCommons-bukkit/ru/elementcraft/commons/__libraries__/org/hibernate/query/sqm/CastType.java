// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public enum CastType
{
    STRING, 
    CLOB, 
    BOOLEAN, 
    INTEGER_BOOLEAN, 
    YN_BOOLEAN, 
    TF_BOOLEAN, 
    INTEGER, 
    LONG, 
    FLOAT, 
    DOUBLE, 
    FIXED, 
    DATE, 
    TIME, 
    TIMESTAMP, 
    OFFSET_TIMESTAMP, 
    ZONE_TIMESTAMP, 
    NULL, 
    OTHER;
    
    public boolean isNumeric() {
        switch (this) {
            case INTEGER:
            case LONG:
            case INTEGER_BOOLEAN:
            case FLOAT:
            case DOUBLE:
            case FIXED: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

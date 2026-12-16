// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

public enum TypeNullability
{
    NULLABLE, 
    NON_NULLABLE, 
    UNKNOWN;
    
    public static TypeNullability interpret(final short code) {
        switch (code) {
            case 1: {
                return TypeNullability.NULLABLE;
            }
            case 0: {
                return TypeNullability.NON_NULLABLE;
            }
            case 2: {
                return TypeNullability.UNKNOWN;
            }
            default: {
                throw new IllegalArgumentException("Unknown type nullability code [" + code + "] encountered");
            }
        }
    }
}

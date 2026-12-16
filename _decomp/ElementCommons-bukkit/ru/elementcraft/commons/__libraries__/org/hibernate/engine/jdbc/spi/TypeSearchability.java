// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

public enum TypeSearchability
{
    NONE, 
    FULL, 
    CHAR, 
    BASIC;
    
    public static TypeSearchability interpret(final short code) {
        switch (code) {
            case 3: {
                return TypeSearchability.FULL;
            }
            case 0: {
                return TypeSearchability.NONE;
            }
            case 2: {
                return TypeSearchability.BASIC;
            }
            case 1: {
                return TypeSearchability.CHAR;
            }
            default: {
                throw new IllegalArgumentException("Unknown type searchability code [" + code + "] encountered");
            }
        }
    }
}

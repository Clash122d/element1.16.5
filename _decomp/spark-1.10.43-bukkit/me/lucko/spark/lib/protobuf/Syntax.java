// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

public enum Syntax implements Internal.EnumLite
{
    SYNTAX_PROTO2(0), 
    SYNTAX_PROTO3(1), 
    UNRECOGNIZED(-1);
    
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final Internal.EnumLiteMap<Syntax> internalValueMap;
    private final int value;
    
    @Override
    public final int getNumber() {
        if (this == Syntax.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }
    
    @Deprecated
    public static Syntax valueOf(final int value) {
        return forNumber(value);
    }
    
    public static Syntax forNumber(final int value) {
        switch (value) {
            case 0: {
                return Syntax.SYNTAX_PROTO2;
            }
            case 1: {
                return Syntax.SYNTAX_PROTO3;
            }
            default: {
                return null;
            }
        }
    }
    
    public static Internal.EnumLiteMap<Syntax> internalGetValueMap() {
        return Syntax.internalValueMap;
    }
    
    public static Internal.EnumVerifier internalGetVerifier() {
        return SyntaxVerifier.INSTANCE;
    }
    
    private Syntax(final int value) {
        this.value = value;
    }
    
    static {
        internalValueMap = new Internal.EnumLiteMap<Syntax>() {
            @Override
            public Syntax findValueByNumber(final int number) {
                return Syntax.forNumber(number);
            }
        };
    }
    
    private static final class SyntaxVerifier implements Internal.EnumVerifier
    {
        static final Internal.EnumVerifier INSTANCE;
        
        @Override
        public boolean isInRange(final int number) {
            return Syntax.forNumber(number) != null;
        }
        
        static {
            INSTANCE = new SyntaxVerifier();
        }
    }
}

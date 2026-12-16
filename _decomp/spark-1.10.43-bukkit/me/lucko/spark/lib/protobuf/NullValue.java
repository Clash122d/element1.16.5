// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

public enum NullValue implements Internal.EnumLite
{
    NULL_VALUE(0), 
    UNRECOGNIZED(-1);
    
    public static final int NULL_VALUE_VALUE = 0;
    private static final Internal.EnumLiteMap<NullValue> internalValueMap;
    private final int value;
    
    @Override
    public final int getNumber() {
        if (this == NullValue.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }
    
    @Deprecated
    public static NullValue valueOf(final int value) {
        return forNumber(value);
    }
    
    public static NullValue forNumber(final int value) {
        switch (value) {
            case 0: {
                return NullValue.NULL_VALUE;
            }
            default: {
                return null;
            }
        }
    }
    
    public static Internal.EnumLiteMap<NullValue> internalGetValueMap() {
        return NullValue.internalValueMap;
    }
    
    public static Internal.EnumVerifier internalGetVerifier() {
        return NullValueVerifier.INSTANCE;
    }
    
    private NullValue(final int value) {
        this.value = value;
    }
    
    static {
        internalValueMap = new Internal.EnumLiteMap<NullValue>() {
            @Override
            public NullValue findValueByNumber(final int number) {
                return NullValue.forNumber(number);
            }
        };
    }
    
    private static final class NullValueVerifier implements Internal.EnumVerifier
    {
        static final Internal.EnumVerifier INSTANCE;
        
        @Override
        public boolean isInRange(final int number) {
            return NullValue.forNumber(number) != null;
        }
        
        static {
            INSTANCE = new NullValueVerifier();
        }
    }
}

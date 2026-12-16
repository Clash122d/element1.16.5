// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public enum WireFormat$FieldType
{
    DOUBLE(WireFormat$JavaType.DOUBLE, 1), 
    FLOAT(WireFormat$JavaType.FLOAT, 5), 
    INT64(WireFormat$JavaType.LONG, 0), 
    UINT64(WireFormat$JavaType.LONG, 0), 
    INT32(WireFormat$JavaType.INT, 0), 
    FIXED64(WireFormat$JavaType.LONG, 1), 
    FIXED32(WireFormat$JavaType.INT, 5), 
    BOOL(WireFormat$JavaType.BOOLEAN, 0), 
    STRING("STRING", 8, WireFormat$JavaType.STRING, 2) {
        WireFormat$FieldType$1(final String s, final int n, final WireFormat$JavaType wireFormat$JavaType, final int n2) {
        }
        
        @Override
        public boolean isPackable() {
            return false;
        }
    }, 
    GROUP("GROUP", 9, WireFormat$JavaType.MESSAGE, 3) {
        WireFormat$FieldType$2(final String s, final int n, final WireFormat$JavaType wireFormat$JavaType, final int n2) {
        }
        
        @Override
        public boolean isPackable() {
            return false;
        }
    }, 
    MESSAGE("MESSAGE", 10, WireFormat$JavaType.MESSAGE, 2) {
        WireFormat$FieldType$3(final String s, final int n, final WireFormat$JavaType wireFormat$JavaType, final int n2) {
        }
        
        @Override
        public boolean isPackable() {
            return false;
        }
    }, 
    BYTES("BYTES", 11, WireFormat$JavaType.BYTE_STRING, 2) {
        WireFormat$FieldType$4(final String s, final int n, final WireFormat$JavaType wireFormat$JavaType, final int n2) {
        }
        
        @Override
        public boolean isPackable() {
            return false;
        }
    }, 
    UINT32(WireFormat$JavaType.INT, 0), 
    ENUM(WireFormat$JavaType.ENUM, 0), 
    SFIXED32(WireFormat$JavaType.INT, 5), 
    SFIXED64(WireFormat$JavaType.LONG, 1), 
    SINT32(WireFormat$JavaType.INT, 0), 
    SINT64(WireFormat$JavaType.LONG, 0);
    
    public final WireFormat$JavaType javaType;
    public final int wireType;
    
    private WireFormat$FieldType(final WireFormat$JavaType javaType, final int wireType) {
        this.javaType = javaType;
        this.wireType = wireType;
    }
    
    public WireFormat$JavaType getJavaType() {
        return this.javaType;
    }
    
    public int getWireType() {
        return this.wireType;
    }
    
    public boolean isPackable() {
        return true;
    }
}

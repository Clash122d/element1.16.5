// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public final class WireFormat
{
    public static final int WIRETYPE_VARINT = 0;
    public static final int WIRETYPE_FIXED64 = 1;
    public static final int WIRETYPE_LENGTH_DELIMITED = 2;
    public static final int WIRETYPE_START_GROUP = 3;
    public static final int WIRETYPE_END_GROUP = 4;
    public static final int WIRETYPE_FIXED32 = 5;
    public static final int WIRETYPE_REFERENCE = 6;
    public static final int WIRETYPE_TAIL_DELIMITER = 7;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    static final int MESSAGE_SET_ITEM = 1;
    static final int MESSAGE_SET_TYPE_ID = 2;
    static final int MESSAGE_SET_MESSAGE = 3;
    static final int MESSAGE_SET_ITEM_TAG;
    static final int MESSAGE_SET_ITEM_END_TAG;
    static final int MESSAGE_SET_TYPE_ID_TAG;
    static final int MESSAGE_SET_MESSAGE_TAG;
    
    private WireFormat() {
    }
    
    public static int getTagWireType(final int n) {
        return n & 0x7;
    }
    
    public static int getTagFieldNumber(final int n) {
        return n >>> 3;
    }
    
    public static int makeTag(final int n, final int n2) {
        return n << 3 | n2;
    }
    
    static {
        MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
        MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
        MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
        MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
    }
}

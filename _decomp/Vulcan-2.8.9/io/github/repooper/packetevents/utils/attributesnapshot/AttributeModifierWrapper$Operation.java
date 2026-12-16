// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.attributesnapshot;

public enum AttributeModifierWrapper$Operation
{
    public static final AttributeModifierWrapper$Operation ADDITION;
    public static final AttributeModifierWrapper$Operation MULTIPLY_BASE;
    public static final AttributeModifierWrapper$Operation MULTIPLY_TOTAL;
    private static final AttributeModifierWrapper$Operation[] $VALUES;
    
    private AttributeModifierWrapper$Operation(final String name, final int ordinal) {
    }
    
    static {
        ADDITION = new AttributeModifierWrapper$Operation("ADDITION", 0);
        MULTIPLY_BASE = new AttributeModifierWrapper$Operation("MULTIPLY_BASE", 1);
        MULTIPLY_TOTAL = new AttributeModifierWrapper$Operation("MULTIPLY_TOTAL", 2);
        $VALUES = new AttributeModifierWrapper$Operation[] { AttributeModifierWrapper$Operation.ADDITION, AttributeModifierWrapper$Operation.MULTIPLY_BASE, AttributeModifierWrapper$Operation.MULTIPLY_TOTAL };
    }
}

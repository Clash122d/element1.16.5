// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AttributeTable;

public class SimpleAttributeTableGenerator implements CMSAttributeTableGenerator
{
    private final AttributeTable attributes;
    
    public SimpleAttributeTableGenerator(final AttributeTable attributes) {
        this.attributes = attributes;
    }
    
    public AttributeTable getAttributes(final Map map) {
        return this.attributes;
    }
}

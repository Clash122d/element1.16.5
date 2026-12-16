// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import ru.elementcraft.commons.__libraries__.org.apache.commons.text.StringEscapeUtils;

final class XmlEncoderStringLookup extends AbstractStringLookup
{
    static final XmlEncoderStringLookup INSTANCE;
    
    @Override
    public String lookup(final String key) {
        return StringEscapeUtils.escapeXml10(key);
    }
    
    static {
        INSTANCE = new XmlEncoderStringLookup();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import ru.elementcraft.commons.__libraries__.org.apache.commons.text.StringEscapeUtils;

final class XmlDecoderStringLookup extends AbstractStringLookup
{
    static final XmlDecoderStringLookup INSTANCE;
    
    private XmlDecoderStringLookup() {
    }
    
    @Override
    public String lookup(final String key) {
        return StringEscapeUtils.unescapeXml(key);
    }
    
    static {
        INSTANCE = new XmlDecoderStringLookup();
    }
}

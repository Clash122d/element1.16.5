// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Map;

public interface MetaAttributable
{
    Map<String, MetaAttribute> getMetaAttributes();
    
    void setMetaAttributes(final Map<String, MetaAttribute> p0);
    
    MetaAttribute getMetaAttribute(final String p0);
}

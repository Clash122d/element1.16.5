// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;

public interface ImplicitIdentifierColumnNameSource extends ImplicitNameSource
{
    EntityNaming getEntityNaming();
    
    AttributePath getIdentifierAttributePath();
}

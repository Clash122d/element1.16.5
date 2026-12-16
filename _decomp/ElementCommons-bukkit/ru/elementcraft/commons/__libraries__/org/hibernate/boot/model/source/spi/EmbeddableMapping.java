// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTuplizerType;
import java.util.List;

public interface EmbeddableMapping
{
    String getClazz();
    
    List<JaxbHbmTuplizerType> getTuplizer();
    
    String getParent();
}

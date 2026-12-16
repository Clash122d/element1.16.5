// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitBasicColumnNameSource;

public interface VersionAttributeSource extends SingularAttributeSource, RelationalValueSourceContainer, ImplicitBasicColumnNameSource
{
    String getUnsavedValue();
    
    String getSource();
}

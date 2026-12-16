// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public interface NativeQueryNonScalarRootReturn extends NativeQueryReturn
{
    String getAlias();
    
    LockMode getLockMode();
    
    List<JaxbHbmNativeQueryPropertyReturnType> getReturnProperty();
}

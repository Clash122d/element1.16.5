// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc;

import java.sql.Connection;

public interface LogicalConnection
{
    boolean isOpen();
    
    Connection close();
    
    boolean isPhysicallyConnected();
    
    ResourceRegistry getResourceRegistry();
}

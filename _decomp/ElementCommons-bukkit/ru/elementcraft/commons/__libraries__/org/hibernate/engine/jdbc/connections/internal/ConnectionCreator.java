// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.sql.Connection;

interface ConnectionCreator
{
    String getUrl();
    
    Connection createConnection();
}

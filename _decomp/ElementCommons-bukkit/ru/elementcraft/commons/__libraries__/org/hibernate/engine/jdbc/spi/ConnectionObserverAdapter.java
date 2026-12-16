// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import java.sql.Connection;

public class ConnectionObserverAdapter implements ConnectionObserver
{
    @Override
    public void physicalConnectionObtained(final Connection connection) {
    }
    
    @Override
    public void physicalConnectionReleased() {
    }
    
    @Override
    public void logicalConnectionClosed() {
    }
    
    @Override
    public void statementPrepared() {
    }
}

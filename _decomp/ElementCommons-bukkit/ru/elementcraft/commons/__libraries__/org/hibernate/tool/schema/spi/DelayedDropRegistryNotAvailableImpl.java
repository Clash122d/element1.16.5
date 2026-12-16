// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

public class DelayedDropRegistryNotAvailableImpl implements DelayedDropRegistry
{
    public static final DelayedDropRegistryNotAvailableImpl INSTANCE;
    
    @Override
    public void registerOnCloseAction(final DelayedDropAction action) {
        throw new SchemaManagementException("DelayedDropRegistry is not available in this context.  'create-drop' action is not valid");
    }
    
    static {
        INSTANCE = new DelayedDropRegistryNotAvailableImpl();
    }
}

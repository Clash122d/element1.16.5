// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

public interface TableInformationContainer
{
    String getSchema();
    
    String getCatalog();
    
    String getTable();
    
    String getSubselect();
    
    String getSubselectAttribute();
}

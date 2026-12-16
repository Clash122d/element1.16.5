// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface GeneratorCreationContext
{
    Database getDatabase();
    
    ServiceRegistry getServiceRegistry();
    
    String getDefaultCatalog();
    
    String getDefaultSchema();
    
    PersistentClass getPersistentClass();
    
    Property getProperty();
}

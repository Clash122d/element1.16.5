// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.Set;

public interface MetadataSourceProcessor
{
    void prepare();
    
    void processTypeDefinitions();
    
    void processQueryRenames();
    
    void processNamedQueries();
    
    void processAuxiliaryDatabaseObjectDefinitions();
    
    void processIdentifierGenerators();
    
    void processFilterDefinitions();
    
    void processFetchProfiles();
    
    void prepareForEntityHierarchyProcessing();
    
    void processEntityHierarchies(final Set<String> p0);
    
    void postProcessEntityHierarchies();
    
    void processResultSetMappings();
    
    void finishUp();
}

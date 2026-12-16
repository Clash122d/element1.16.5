// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.MetadataSourceProcessor;

final class NoOpMetadataSourceProcessorImpl implements MetadataSourceProcessor
{
    @Override
    public void prepare() {
    }
    
    @Override
    public void processTypeDefinitions() {
    }
    
    @Override
    public void processQueryRenames() {
    }
    
    @Override
    public void processNamedQueries() {
    }
    
    @Override
    public void processAuxiliaryDatabaseObjectDefinitions() {
    }
    
    @Override
    public void processIdentifierGenerators() {
    }
    
    @Override
    public void processFilterDefinitions() {
    }
    
    @Override
    public void processFetchProfiles() {
    }
    
    @Override
    public void prepareForEntityHierarchyProcessing() {
    }
    
    @Override
    public void processEntityHierarchies(final Set<String> processedEntityNames) {
    }
    
    @Override
    public void postProcessEntityHierarchies() {
    }
    
    @Override
    public void processResultSetMappings() {
    }
    
    @Override
    public void finishUp() {
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.repository.impl;

import java.util.Iterator;
import com.sekwah.advancedportals.core.tags.NameTag;
import java.util.ArrayList;
import java.util.List;
import com.sekwah.advancedportals.core.destination.Destination;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.serializeddata.DataStorage;
import com.sekwah.advancedportals.shadowed.inject.Singleton;
import com.sekwah.advancedportals.core.repository.IDestinationRepository;

@Singleton
public class DestinationRepositoryImpl implements IDestinationRepository
{
    private final String fileLocation = "desti/";
    @Inject
    DataStorage dataStorage;
    
    @Override
    public boolean save(final String name, final Destination destination) {
        return this.dataStorage.storeFile((Object)destination, "desti/" + name + ".yaml");
    }
    
    @Override
    public boolean containsKey(final String name) {
        return this.dataStorage.fileExists("desti/" + name + ".yaml");
    }
    
    @Override
    public boolean delete(final String name) {
        return this.dataStorage.deleteFile("desti/" + name + ".yaml");
    }
    
    @Override
    public Destination get(final String name) {
        return this.dataStorage.loadFile(Destination.class, "desti/" + name + ".yaml");
    }
    
    @Override
    public List<String> getAllNames() {
        return this.dataStorage.listAllFiles("desti/", true);
    }
    
    @Override
    public List<Destination> getAll() {
        final List<Destination> destinations = new ArrayList<Destination>();
        final List<String> allFiles = this.dataStorage.listAllFiles("desti/", true);
        for (final String fileName : allFiles) {
            final Destination destination = this.get(fileName);
            final String[] name = destination.getArgValues(NameTag.TAG_NAME);
            if (name != null && name.length > 0) {
                destination.setArgValues(NameTag.TAG_NAME, new String[] { fileName });
            }
            destinations.add(destination);
        }
        return destinations;
    }
}

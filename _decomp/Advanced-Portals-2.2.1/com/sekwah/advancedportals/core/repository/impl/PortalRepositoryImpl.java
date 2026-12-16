// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.repository.impl;

import java.util.Iterator;
import com.sekwah.advancedportals.core.tags.NameTag;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.serializeddata.DataStorage;
import com.sekwah.advancedportals.shadowed.inject.Singleton;
import com.sekwah.advancedportals.core.repository.IPortalRepository;

@Singleton
public class PortalRepositoryImpl implements IPortalRepository
{
    private final String fileLocation = "portals/";
    @Inject
    DataStorage dataStorage;
    private List<AdvancedPortal> portals;
    
    public PortalRepositoryImpl() {
        this.portals = new ArrayList<AdvancedPortal>();
    }
    
    @Override
    public boolean save(final String name, final AdvancedPortal portal) {
        return this.dataStorage.storeFile((Object)portal, "portals/" + name + ".yaml");
    }
    
    @Override
    public boolean containsKey(final String name) {
        return this.dataStorage.fileExists("portals/" + name + ".yaml");
    }
    
    @Override
    public boolean delete(final String name) {
        return this.dataStorage.deleteFile("portals/" + name + ".yaml");
    }
    
    @Override
    public AdvancedPortal get(final String name) {
        final AdvancedPortal portal = this.dataStorage.loadFile(AdvancedPortal.class, "portals/" + name + ".yaml");
        if (portal != null) {
            AdvancedPortalsCore.getInstance().getModule().getInjector().injectMembers(portal);
        }
        return portal;
    }
    
    @Override
    public List<String> getAllNames() {
        return this.dataStorage.listAllFiles("portals/", true, "yaml");
    }
    
    @Override
    public List<AdvancedPortal> getAll() {
        final List<AdvancedPortal> portals = new ArrayList<AdvancedPortal>();
        final List<String> allFiles = this.dataStorage.listAllFiles("portals/", false);
        for (String fileName : allFiles) {
            final AdvancedPortal portal = this.dataStorage.loadFile(AdvancedPortal.class, "portals/" + fileName);
            if (portal != null) {
                AdvancedPortalsCore.getInstance().getModule().getInjector().injectMembers(portal);
            }
            final String[] name = portal.getArgValues(NameTag.TAG_NAME);
            if (name != null && name.length > 0) {
                portal.setArgValues(NameTag.TAG_NAME, new String[] { fileName.replace(".yaml", "") });
            }
            portals.add(portal);
        }
        return portals;
    }
}

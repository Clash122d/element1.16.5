// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp;

import be.dieterblancke.configuration.api.ISection;
import java.io.File;
import java.io.InputStream;
import be.dieterblancke.configuration.api.IConfiguration;
import java.util.logging.Logger;
import com.dbsoftwares.djp.storage.AbstractStorageManager;

public interface DonatorJoinBase
{
    AbstractStorageManager getStorage();
    
    Logger getLogger();
    
    IConfiguration getConfiguration();
    
    InputStream getResource(final String resource);
    
    File getDataFolder();
    
    ISection getMessages();
    
    String color(final String s);
}

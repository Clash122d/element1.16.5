// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import java.util.List;
import java.net.URL;

public interface ScanEnvironment
{
    URL getRootUrl();
    
    List<URL> getNonRootUrls();
    
    List<String> getExplicitlyListedClassNames();
    
    List<String> getExplicitlyListedMappingFiles();
}

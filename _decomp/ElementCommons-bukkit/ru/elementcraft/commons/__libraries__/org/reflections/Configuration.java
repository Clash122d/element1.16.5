// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections;

import java.util.function.Predicate;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanner;
import java.util.Set;

public interface Configuration
{
    Set<Scanner> getScanners();
    
    Set<URL> getUrls();
    
    Predicate<String> getInputsFilter();
    
    boolean isParallel();
    
    ClassLoader[] getClassLoaders();
    
    boolean shouldExpandSuperTypes();
}

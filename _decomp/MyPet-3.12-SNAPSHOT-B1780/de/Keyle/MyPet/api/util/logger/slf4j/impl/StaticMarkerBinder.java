// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.logger.slf4j.impl;

import de.Keyle.MyPet.api.util.logger.slf4j.helpers.BasicMarkerFactory;
import de.Keyle.MyPet.api.util.logger.slf4j.IMarkerFactory;
import de.Keyle.MyPet.api.util.logger.slf4j.spi.MarkerFactoryBinder;

public class StaticMarkerBinder implements MarkerFactoryBinder
{
    public static final StaticMarkerBinder SINGLETON;
    final IMarkerFactory markerFactory;
    
    private StaticMarkerBinder() {
        this.markerFactory = new BasicMarkerFactory();
    }
    
    public static StaticMarkerBinder getSingleton() {
        return StaticMarkerBinder.SINGLETON;
    }
    
    public IMarkerFactory getMarkerFactory() {
        return this.markerFactory;
    }
    
    public String getMarkerFactoryClassStr() {
        return BasicMarkerFactory.class.getName();
    }
    
    static {
        SINGLETON = new StaticMarkerBinder();
    }
}

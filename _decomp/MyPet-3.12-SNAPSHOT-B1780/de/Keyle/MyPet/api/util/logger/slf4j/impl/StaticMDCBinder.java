// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.logger.slf4j.impl;

import de.Keyle.MyPet.api.util.logger.slf4j.helpers.NOPMDCAdapter;
import de.Keyle.MyPet.api.util.logger.slf4j.spi.MDCAdapter;

public class StaticMDCBinder
{
    public static final StaticMDCBinder SINGLETON;
    
    private StaticMDCBinder() {
    }
    
    public static final StaticMDCBinder getSingleton() {
        return StaticMDCBinder.SINGLETON;
    }
    
    public MDCAdapter getMDCA() {
        return new NOPMDCAdapter();
    }
    
    public String getMDCAdapterClassStr() {
        return NOPMDCAdapter.class.getName();
    }
    
    static {
        SINGLETON = new StaticMDCBinder();
    }
}

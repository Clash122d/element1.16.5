// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.containers;

import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import com.sekwah.advancedportals.core.data.BlockAxis;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;

public interface WorldContainer
{
    void setBlock(final BlockLocation p0, final String p1);
    
    String getBlock(final BlockLocation p0);
    
    void disableBeacon(final BlockLocation p0);
    
    BlockAxis getBlockAxis(final BlockLocation p0);
    
    void setBlockAxis(final BlockLocation p0, final BlockAxis p1);
    
    void disableBeacon(final AdvancedPortal p0);
}

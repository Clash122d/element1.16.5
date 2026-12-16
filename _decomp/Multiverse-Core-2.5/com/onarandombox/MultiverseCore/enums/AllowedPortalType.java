// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.enums;

import org.bukkit.PortalType;

public enum AllowedPortalType
{
    NONE("NONE", 0, PortalType.CUSTOM), 
    ALL("ALL", 1, PortalType.CUSTOM), 
    NETHER("NETHER", 2, PortalType.NETHER), 
    END("END", 3, PortalType.ENDER);
    
    private PortalType type;
    
    private AllowedPortalType(final String name, final int ordinal, final PortalType type) {
        this.type = type;
    }
    
    public PortalType getActualPortalType() {
        return this.type;
    }
    
    public boolean isPortalAllowed(final PortalType portalType) {
        return this != AllowedPortalType.NONE && (this.getActualPortalType() == portalType || this == AllowedPortalType.ALL);
    }
}

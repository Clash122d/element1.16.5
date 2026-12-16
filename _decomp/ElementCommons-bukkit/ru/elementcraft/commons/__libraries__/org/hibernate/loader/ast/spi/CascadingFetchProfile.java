// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;

public enum CascadingFetchProfile
{
    MERGE("merge", (CascadingAction)CascadingActions.MERGE), 
    REFRESH("refresh", (CascadingAction)CascadingActions.REFRESH);
    
    private final String legacyName;
    private final CascadingAction cascadingAction;
    
    private CascadingFetchProfile(final String legacyName, final CascadingAction cascadingAction) {
        this.legacyName = legacyName;
        this.cascadingAction = cascadingAction;
    }
    
    public String getLegacyName() {
        return this.legacyName;
    }
    
    public CascadingAction getCascadingAction() {
        return this.cascadingAction;
    }
    
    public static CascadingFetchProfile fromLegacyName(final String legacyName) {
        if (StringHelper.isEmpty(legacyName)) {
            return null;
        }
        if (CascadingFetchProfile.MERGE.legacyName.equalsIgnoreCase(legacyName)) {
            return CascadingFetchProfile.MERGE;
        }
        if (CascadingFetchProfile.REFRESH.legacyName.equalsIgnoreCase(legacyName)) {
            return CascadingFetchProfile.REFRESH;
        }
        throw new IllegalArgumentException("Passed name [" + legacyName + "] not recognized as a legacy internal fetch profile name; supported values include: 'merge' and 'refresh'");
    }
}

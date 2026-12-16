// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public final class StandardLeafValueHandlers
{
    private static LeafValueHandler defaultHandler;
    
    private StandardLeafValueHandlers() {
    }
    
    @NotNull
    public static LeafValueHandler getDefaultLeafValueHandler() {
        if (StandardLeafValueHandlers.defaultHandler == null) {
            StandardLeafValueHandlers.defaultHandler = new CombiningLeafValueHandler(new LeafValueHandler[] { new StringLeafValueHandler(), new EnumLeafValueHandler(), new BooleanLeafValueHandler(), new NumberLeafValueHandler(), new BigNumberLeafValueHandler(), new ObjectLeafValueHandler() });
        }
        return StandardLeafValueHandlers.defaultHandler;
    }
}

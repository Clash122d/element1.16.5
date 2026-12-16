// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.registry;

import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderReplaceFunction;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;

class SimpleGlobalPlaceholder implements GlobalPlaceholder
{
    private final int refreshIntervalTicks;
    private final GlobalPlaceholderReplaceFunction replaceFunction;
    
    SimpleGlobalPlaceholder(final int refreshIntervalTicks, final GlobalPlaceholderReplaceFunction replaceFunction) {
        this.refreshIntervalTicks = refreshIntervalTicks;
        this.replaceFunction = replaceFunction;
    }
    
    @Override
    public int getRefreshIntervalTicks() {
        return this.refreshIntervalTicks;
    }
    
    @Override
    public String getReplacement(final String argument) {
        return this.replaceFunction.getReplacement(argument);
    }
}

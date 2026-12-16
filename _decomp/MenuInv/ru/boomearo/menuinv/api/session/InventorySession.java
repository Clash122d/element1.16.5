// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.session;

import ru.boomearo.menuinv.api.PluginPage;

public interface InventorySession
{
    PluginPage getCurrentPage();
    
    PluginPage getLastPage();
    
    void setCurrentPage(final PluginPage p0);
    
    ConfirmData getConfirmData();
    
    void setConfirmData(final ConfirmData p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.session;

import ru.boomearo.menuinv.api.PluginPage;

public class InventorySessionImpl implements InventorySession
{
    private PluginPage currentPage;
    private PluginPage lastPage;
    private boolean first;
    private ConfirmData confirmData;
    
    @Override
    public void setCurrentPage(final PluginPage page) {
        if (this.first) {
            this.currentPage = page;
            this.lastPage = page;
            this.first = false;
            return;
        }
        this.lastPage = this.currentPage;
        this.currentPage = page;
    }
    
    @Override
    public PluginPage getCurrentPage() {
        return this.currentPage;
    }
    
    @Override
    public PluginPage getLastPage() {
        return this.lastPage;
    }
    
    public boolean isFirst() {
        return this.first;
    }
    
    @Override
    public ConfirmData getConfirmData() {
        return this.confirmData;
    }
    
    public void setLastPage(final PluginPage lastPage) {
        this.lastPage = lastPage;
    }
    
    public void setFirst(final boolean first) {
        this.first = first;
    }
    
    @Override
    public void setConfirmData(final ConfirmData confirmData) {
        this.confirmData = confirmData;
    }
    
    public InventorySessionImpl() {
        this.currentPage = null;
        this.lastPage = null;
        this.first = true;
        this.confirmData = null;
    }
}

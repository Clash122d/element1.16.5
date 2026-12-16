// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter;

import net.skinsrestorer.shadow.javax.inject.Provider;

public class AdapterReference implements Provider<StorageAdapter>
{
    private StorageAdapter adapter;
    
    @Override
    public StorageAdapter get() {
        return this.adapter;
    }
    
    public void setAdapter(final StorageAdapter adapter) {
        this.adapter = adapter;
    }
}

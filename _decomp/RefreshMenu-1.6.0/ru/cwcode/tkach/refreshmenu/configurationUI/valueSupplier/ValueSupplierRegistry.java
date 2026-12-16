// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class ValueSupplierRegistry
{
    List<ValueSupplier> suppliers;
    
    public ValueSupplierRegistry() {
        this.suppliers = new ArrayList<ValueSupplier>();
        this.register(new AnvilValueSupplier());
        this.register(new LocationValueSupplier());
        this.register(new ItemStackValueSupplier());
    }
    
    public void register(final ValueSupplier valueSupplier) {
        this.suppliers.add(valueSupplier);
    }
    
    public ValueSupplier match(final Class<?> type) {
        for (final ValueSupplier supplier : this.suppliers) {
            if (supplier.supports(type)) {
                return supplier;
            }
        }
        return null;
    }
    
    public boolean supports(final Class<?> type) {
        return this.match(type) != null;
    }
}

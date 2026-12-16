// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;

public interface ElementBuilderUpdatable<T> extends ElementBuilder
{
    T setUpdateDelay(final Delayable<InventoryPage> p0);
}

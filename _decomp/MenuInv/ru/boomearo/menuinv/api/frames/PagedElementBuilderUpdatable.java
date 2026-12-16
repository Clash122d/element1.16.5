// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;

public interface PagedElementBuilderUpdatable<T> extends PagedElementBuilder
{
    T setUpdateDelay(final Delayable<InventoryPage> p0);
}

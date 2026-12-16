// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.entity.Player;

public interface Updatable<T, C> extends Delayable<C>
{
    T onUpdate(final C p0, final Player p1) throws Exception;
}

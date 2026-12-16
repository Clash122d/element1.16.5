// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;

@Instantiator(Typology.STANDARD)
public class ProxyingInstantiator<T> extends DelegatingToExoticInstantiator<T>
{
    public ProxyingInstantiator(final Class<T> type) {
        super("ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.exotic.ProxyingInstantiator", type);
    }
}

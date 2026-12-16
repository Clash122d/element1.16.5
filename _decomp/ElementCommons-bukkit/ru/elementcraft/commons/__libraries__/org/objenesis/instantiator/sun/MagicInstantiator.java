// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic.DelegatingToExoticInstantiator;

@Instantiator(Typology.STANDARD)
public class MagicInstantiator<T> extends DelegatingToExoticInstantiator<T>
{
    public MagicInstantiator(final Class<T> type) {
        super("ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.exotic.MagicInstantiator", type);
    }
}

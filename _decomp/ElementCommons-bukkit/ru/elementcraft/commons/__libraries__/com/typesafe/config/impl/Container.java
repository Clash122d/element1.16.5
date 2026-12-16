// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigValue;

interface Container extends ConfigValue
{
    AbstractConfigValue replaceChild(final AbstractConfigValue p0, final AbstractConfigValue p1);
    
    boolean hasDescendant(final AbstractConfigValue p0);
}

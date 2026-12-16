// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

import me.lucko.helper.external.hocon.ConfigValue;

interface Container extends ConfigValue
{
    AbstractConfigValue replaceChild(final AbstractConfigValue p0, final AbstractConfigValue p1);
    
    boolean hasDescendant(final AbstractConfigValue p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigValue;

interface Container extends ConfigValue
{
    AbstractConfigValue replaceChild(final AbstractConfigValue p0, final AbstractConfigValue p1);
    
    boolean hasDescendant(final AbstractConfigValue p0);
}

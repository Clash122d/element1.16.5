// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

import me.lucko.helper.external.hocon.ConfigValue;
import me.lucko.helper.external.hocon.ConfigMergeable;

interface MergeableValue extends ConfigMergeable
{
    ConfigValue toFallbackValue();
}

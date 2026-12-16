// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigValue;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigMergeable;

interface MergeableValue extends ConfigMergeable
{
    ConfigValue toFallbackValue();
}

// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.com.typesafe.config.impl;

import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigValue;
import xyz.jpenilla.announcerplus.lib.com.typesafe.config.ConfigMergeable;

interface MergeableValue extends ConfigMergeable
{
    ConfigValue toFallbackValue();
}

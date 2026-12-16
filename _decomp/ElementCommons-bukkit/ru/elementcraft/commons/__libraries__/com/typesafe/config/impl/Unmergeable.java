// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import java.util.Collection;

interface Unmergeable
{
    Collection<? extends AbstractConfigValue> unmergedValues();
}

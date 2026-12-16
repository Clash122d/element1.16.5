// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

import java.util.Collection;

interface Unmergeable
{
    Collection<? extends AbstractConfigValue> unmergedValues();
}

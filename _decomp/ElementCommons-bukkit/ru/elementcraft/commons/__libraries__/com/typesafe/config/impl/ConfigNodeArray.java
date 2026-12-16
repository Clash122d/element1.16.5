// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

import java.util.Collection;

final class ConfigNodeArray extends ConfigNodeComplexValue
{
    ConfigNodeArray(final Collection<AbstractConfigNode> children) {
        super(children);
    }
    
    protected ConfigNodeArray newNode(final Collection<AbstractConfigNode> nodes) {
        return new ConfigNodeArray(nodes);
    }
}

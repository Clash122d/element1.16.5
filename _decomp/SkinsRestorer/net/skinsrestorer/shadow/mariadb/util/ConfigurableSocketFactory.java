// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.util;

import net.skinsrestorer.shadow.mariadb.Configuration;
import javax.net.SocketFactory;

public abstract class ConfigurableSocketFactory extends SocketFactory
{
    public abstract void setConfiguration(final Configuration p0, final String p1);
}

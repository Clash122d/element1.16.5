// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import javax.net.SocketFactory;

public abstract class ConfigurableSocketFactory extends SocketFactory
{
    public abstract void setConfiguration(final Configuration p0, final String p1);
}

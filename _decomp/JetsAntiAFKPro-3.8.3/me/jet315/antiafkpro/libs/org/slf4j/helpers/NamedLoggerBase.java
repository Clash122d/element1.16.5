// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j.helpers;

import me.jet315.antiafkpro.libs.org.slf4j.LoggerFactory;
import java.io.Serializable;
import me.jet315.antiafkpro.libs.org.slf4j.Logger;

abstract class NamedLoggerBase implements Logger, Serializable
{
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;
    
    @Override
    public String getName() {
        return this.name;
    }
    
    protected Object readResolve() {
        return LoggerFactory.getLogger(this.getName());
    }
}

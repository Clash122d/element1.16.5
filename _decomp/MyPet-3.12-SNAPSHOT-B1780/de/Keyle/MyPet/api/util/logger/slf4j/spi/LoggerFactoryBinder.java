// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.logger.slf4j.spi;

import de.Keyle.MyPet.api.util.logger.slf4j.ILoggerFactory;

public interface LoggerFactoryBinder
{
    ILoggerFactory getLoggerFactory();
    
    String getLoggerFactoryClassStr();
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot", description = "Logging related to bootstrapping of a SessionFactory / EntityManagerFactory")
public interface BootLogging
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot";
    public static final Logger BOOT_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot");
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import lombok.Generated;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin
{
    @Generated
    private static final Logger log;
    private static Main instance;
    
    public void onEnable() {
        (Main.instance = this).registerMBean(new TPS(), "ru.elementcraft.jmx:type=TPS");
        this.registerMBean(new Online(), "ru.elementcraft.jmx:type=Online");
        this.registerMBean(new Chunks(), "ru.elementcraft.jmx:type=Chunks");
        this.registerMBean(new Entities(), "ru.elementcraft.jmx:type=Entities");
        this.registerMBean(new AvgPing(), "ru.elementcraft.jmx:type=AvgPing");
    }
    
    public void registerMBean(final Object object, final String name) {
        try {
            Main.log.info("\u0420\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u0443\u0435\u043c MBean " + name + " " + String.valueOf(object));
            final MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
            mbs.registerMBean(object, new ObjectName(name));
        }
        catch (final Exception e) {
            Main.log.info("\u041e\u0448\u0438\u0431\u043a\u0430 \u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0430\u0446\u0438\u0438 jmx \u0431\u0438\u043d\u0430 " + name);
            e.printStackTrace();
        }
    }
    
    @Generated
    public static Main getInstance() {
        return Main.instance;
    }
    
    static {
        log = Logger.getLogger(Main.class.getName());
    }
}

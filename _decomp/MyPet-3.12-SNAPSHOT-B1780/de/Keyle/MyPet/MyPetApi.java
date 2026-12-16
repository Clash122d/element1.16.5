// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet;

import de.Keyle.MyPet.api.entity.leashing.LeashFlagManager;
import de.Keyle.MyPet.api.skill.SkillManager;
import de.Keyle.MyPet.api.skill.skilltree.SkilltreeManager;
import de.Keyle.MyPet.api.util.service.ServiceManager;
import de.Keyle.MyPet.api.util.hooks.PluginHookManager;
import de.Keyle.MyPet.api.util.hooks.HookHelper;
import de.Keyle.MyPet.api.repository.MyPetManager;
import de.Keyle.MyPet.api.repository.PlayerManager;
import de.Keyle.MyPet.api.util.CompatUtil;
import de.Keyle.MyPet.api.entity.EntityRegistry;
import de.Keyle.MyPet.api.entity.MyPetInfo;
import de.Keyle.MyPet.api.util.ErrorReporter;
import de.Keyle.MyPet.api.PlatformHelper;
import de.Keyle.MyPet.api.util.logger.MyPetLogger;
import java.util.logging.Logger;
import de.Keyle.MyPet.api.repository.Repository;
import de.Keyle.MyPet.api.plugin.MyPetPlugin;

public class MyPetApi
{
    private static MyPetPlugin plugin;
    
    protected static void setPlugin(final MyPetPlugin plugin) {
        if (MyPetApi.plugin != null) {
            return;
        }
        MyPetApi.plugin = plugin;
    }
    
    public static MyPetPlugin getPlugin() {
        return MyPetApi.plugin;
    }
    
    public static Repository getRepository() {
        return MyPetApi.plugin.getRepository();
    }
    
    public static Logger getLogger() {
        if (MyPetApi.plugin != null) {
            return MyPetApi.plugin.getLogger();
        }
        return Logger.getLogger("MyPet");
    }
    
    public static MyPetLogger getMyPetLogger() {
        return (MyPetApi.plugin != null) ? ((MyPetLogger)MyPetApi.plugin.getLogger()) : null;
    }
    
    public static PlatformHelper getPlatformHelper() {
        return MyPetApi.plugin.getPlatformHelper();
    }
    
    public static ErrorReporter getErrorReporter() {
        return MyPetApi.plugin.getErrorReporter();
    }
    
    public static MyPetInfo getMyPetInfo() {
        return MyPetApi.plugin.getMyPetInfo();
    }
    
    public static EntityRegistry getEntityRegistry() {
        return MyPetApi.plugin.getEntityRegistry();
    }
    
    public static CompatUtil getCompatUtil() {
        return MyPetApi.plugin.getCompatUtil();
    }
    
    public static PlayerManager getPlayerManager() {
        return MyPetApi.plugin.getPlayerManager();
    }
    
    public static MyPetManager getMyPetManager() {
        return MyPetApi.plugin.getMyPetManager();
    }
    
    public static HookHelper getHookHelper() {
        return MyPetApi.plugin.getHookHelper();
    }
    
    public static PluginHookManager getPluginHookManager() {
        return MyPetApi.plugin.getPluginHookManager();
    }
    
    public static ServiceManager getServiceManager() {
        return MyPetApi.plugin.getServiceManager();
    }
    
    public static SkilltreeManager getSkilltreeManager() {
        return getServiceManager().getService((Class<? extends SkilltreeManager>)SkilltreeManager.class).get();
    }
    
    public static SkillManager getSkillManager() {
        return getServiceManager().getService((Class<? extends SkillManager>)SkillManager.class).get();
    }
    
    public static LeashFlagManager getLeashFlagManager() {
        return getServiceManager().getService((Class<? extends LeashFlagManager>)LeashFlagManager.class).get();
    }
}

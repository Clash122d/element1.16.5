// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.plugin;

import de.Keyle.MyPet.api.util.ErrorReporter;
import de.Keyle.MyPet.api.util.service.ServiceManager;
import de.Keyle.MyPet.api.util.hooks.PluginHookManager;
import de.Keyle.MyPet.api.util.hooks.HookHelper;
import de.Keyle.MyPet.api.repository.MyPetManager;
import de.Keyle.MyPet.api.repository.PlayerManager;
import de.Keyle.MyPet.api.util.CompatUtil;
import de.Keyle.MyPet.api.entity.EntityRegistry;
import de.Keyle.MyPet.api.entity.MyPetInfo;
import java.io.File;
import de.Keyle.MyPet.api.PlatformHelper;
import de.Keyle.MyPet.api.repository.Repository;
import org.bukkit.plugin.Plugin;

public interface MyPetPlugin extends Plugin
{
    Repository getRepository();
    
    PlatformHelper getPlatformHelper();
    
    File getFile();
    
    MyPetInfo getMyPetInfo();
    
    EntityRegistry getEntityRegistry();
    
    CompatUtil getCompatUtil();
    
    PlayerManager getPlayerManager();
    
    MyPetManager getMyPetManager();
    
    HookHelper getHookHelper();
    
    PluginHookManager getPluginHookManager();
    
    ServiceManager getServiceManager();
    
    ErrorReporter getErrorReporter();
    
    boolean isDisabling();
}

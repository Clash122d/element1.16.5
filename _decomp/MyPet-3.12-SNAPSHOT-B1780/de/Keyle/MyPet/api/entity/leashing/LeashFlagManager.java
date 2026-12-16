// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.leashing;

import java.util.HashMap;
import java.util.Map;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("LeashFlagManager")
@Load(Load.State.OnLoad)
public class LeashFlagManager implements ServiceContainer
{
    Map<String, LeashFlag> leashFlags;
    
    public LeashFlagManager() {
        this.leashFlags = new HashMap<String, LeashFlag>();
    }
    
    @Override
    public void onDisable() {
        this.leashFlags.clear();
    }
    
    public void registerLeashFlag(final LeashFlag leashFlag) {
        final String flagName = this.getLeashFlagName(leashFlag.getClass());
        this.leashFlags.put(flagName.toLowerCase(), leashFlag);
    }
    
    public LeashFlag getLeashFlag(final String flagName) {
        return this.leashFlags.get(flagName.toLowerCase());
    }
    
    public String getLeashFlagName(final Class clazz) {
        if (clazz == Object.class) {
            return null;
        }
        if (LeashFlag.class.isAssignableFrom(clazz)) {
            final LeashFlagName flagName = clazz.getAnnotation(LeashFlagName.class);
            if (flagName != null) {
                return flagName.value();
            }
        }
        String flagName2 = this.getLeashFlagName(clazz.getSuperclass());
        if (flagName2 != null) {
            return flagName2;
        }
        for (final Class c : clazz.getInterfaces()) {
            flagName2 = this.getLeashFlagName(c);
            if (flagName2 != null) {
                return flagName2;
            }
        }
        return null;
    }
    
    public void removeFlag(final String flagName) {
        this.leashFlags.remove(flagName);
    }
    
    public void removeFlag(final LeashFlag flag) {
        final String flagName = this.getLeashFlagName(flag.getClass());
        this.removeFlag(flagName);
    }
}

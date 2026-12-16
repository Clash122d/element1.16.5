// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.flags;

import java.util.Iterator;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.protection.flags.registry.UnknownFlag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import wgextender.utils.WGRegionUtils;
import wgextender.utils.ReflectionUtils;
import java.util.Map;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flag;

public class FlagRegistration
{
    public static void registerFlag(final Flag<?> flag) throws IllegalAccessException {
        final FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();
        final Map<String, Flag<?>> flagMap = (Map<String, Flag<?>>)ReflectionUtils.getField(registry.getClass(), "flags").get(registry);
        final Flag<?> prevFlag = flagMap.put(flag.getName().toLowerCase(), flag);
        if (prevFlag != null) {
            for (final RegionManager rm : WGRegionUtils.getRegionContainer().getLoaded()) {
                for (final ProtectedRegion region : rm.getRegions().values()) {
                    final Map<Flag<?>, Object> flags = region.getFlags();
                    final Object prevValue = flags.remove(prevFlag);
                    if (prevValue != null) {
                        if (prevFlag instanceof UnknownFlag) {
                            try {
                                final Object unmarshalled = flag.unmarshal(prevValue);
                                if (unmarshalled != null) {
                                    flags.put(flag, unmarshalled);
                                }
                            }
                            catch (final Throwable t) {}
                        }
                        else {
                            try {
                                flag.marshal(prevValue);
                                flags.put(flag, prevValue);
                            }
                            catch (final Throwable t2) {}
                        }
                        region.setDirty(true);
                    }
                }
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import java.util.HashMap;
import com.jedk1.jedcore.JedCore;
import org.bukkit.entity.Entity;
import java.util.Map;

public class FireTick
{
    private static Map<String, FireTickMethod> methods;
    private static FireTickMethod method;
    
    public static void set(final Entity target, final int amount) {
        FireTick.method.set(target, amount);
    }
    
    public static void loadMethod() {
        final String methodName = JedCore.plugin.getConfig().getString("Properties.FireTickMethod");
        final FireTickMethod newMethod = FireTick.methods.get(methodName.toLowerCase());
        if (newMethod != null) {
            JedCore.logDebug("Using " + methodName + " as FireTickMethod.");
            FireTick.method = newMethod;
        }
        else {
            JedCore.plugin.getLogger().warning(methodName + " not a known FireTickMethod. Defaulting to larger method.");
            FireTick.method = new LargerFireTickMethod();
        }
    }
    
    static {
        FireTick.methods = new HashMap<String, FireTickMethod>();
        FireTick.method = new OverwriteFireTickMethod();
        FireTick.methods.put("overwrite", new OverwriteFireTickMethod());
        FireTick.methods.put("larger", new LargerFireTickMethod());
        FireTick.methods.put("accumulate", new AccumulateFireTickMethod());
    }
    
    private static class OverwriteFireTickMethod implements FireTickMethod
    {
        @Override
        public void set(final Entity entity, final int amount) {
            entity.setFireTicks(amount);
        }
    }
    
    private static class LargerFireTickMethod implements FireTickMethod
    {
        @Override
        public void set(final Entity entity, final int amount) {
            if (entity.getFireTicks() < amount) {
                entity.setFireTicks(amount);
            }
        }
    }
    
    private static class AccumulateFireTickMethod implements FireTickMethod
    {
        @Override
        public void set(final Entity entity, final int amount) {
            entity.setFireTicks(entity.getFireTicks() + amount);
        }
    }
    
    private interface FireTickMethod
    {
        void set(final Entity p0, final int p1);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.ess3.nms.refl.ReflUtil;
import java.lang.invoke.MethodHandle;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.ServerStateProvider;

@ProviderData(description = "Reflection Server State Provider")
public class ReflServerStateProvider implements ServerStateProvider
{
    private final Object nmsServer;
    private final MethodHandle nmsIsRunning;
    
    public ReflServerStateProvider() {
        Object serverObject = null;
        MethodHandle isRunning = null;
        String MDFIVEMAGICLETTER;
        if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_20_R4)) {
            MDFIVEMAGICLETTER = "x";
        }
        else if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_19_R2)) {
            MDFIVEMAGICLETTER = "v";
        }
        else if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_19_R1)) {
            MDFIVEMAGICLETTER = "u";
        }
        else if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_18_R1)) {
            MDFIVEMAGICLETTER = "v";
        }
        else {
            MDFIVEMAGICLETTER = "isRunning";
        }
        final Class<?> nmsClass = ReflUtil.getNMSClass("MinecraftServer");
        try {
            serverObject = nmsClass.getMethod("getServer", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            isRunning = MethodHandles.lookup().findVirtual(nmsClass, MDFIVEMAGICLETTER, MethodType.methodType(Boolean.TYPE));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.nmsServer = serverObject;
        this.nmsIsRunning = isRunning;
    }
    
    @Override
    public boolean isStopping() {
        if (this.nmsServer != null && this.nmsIsRunning != null) {
            try {
                return !this.nmsIsRunning.invoke(this.nmsServer);
            }
            catch (final Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return false;
    }
}

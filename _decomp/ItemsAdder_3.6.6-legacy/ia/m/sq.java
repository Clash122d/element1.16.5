// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import ru.beykerykt.minecraft.lightapi.common.api.engine.sched.ICallback;
import ru.beykerykt.minecraft.lightapi.common.api.engine.SendPolicy;
import ru.beykerykt.minecraft.lightapi.common.api.engine.EditPolicy;
import org.bukkit.Location;
import ru.beykerykt.minecraft.lightapi.bukkit.api.extension.IBukkitExtension;
import ru.beykerykt.minecraft.lightapi.bukkit.internal.handler.IHandler;
import ru.beykerykt.minecraft.lightapi.common.LightAPI;

public class sq implements sn
{
    public LightAPI Vb;
    public IHandler Vc;
    public IBukkitExtension Vd;
    
    sq() {
        this.Vb = LightAPI.get();
        this.Vd = (IBukkitExtension)LightAPI.get().getExtension();
        this.Vc = this.Vd.getHandler();
    }
    
    @Override
    public void e(final Location location, final int n) {
        this.Vb.setLightLevel(location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), n, 1, EditPolicy.DEFERRED, SendPolicy.DEFERRED, (ICallback)null);
    }
    
    @Override
    public void N(final Location location) {
        this.e(location, 0);
    }
}

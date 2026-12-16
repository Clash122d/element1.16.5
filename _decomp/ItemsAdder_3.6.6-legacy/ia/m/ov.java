// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.bukkit.entity.Player;
import com.google.common.cache.Cache;

public final class oV
{
    public oT Og;
    static oV Oh;
    public static Cache<Player, Boolean> Oi;
    
    oV() {
        this.Og = iR.l(oT.class);
    }
    
    public static oT lq() {
        if (oV.Oh == null || oV.Oh.Og == null) {
            oV.Oh = new oV();
        }
        return oV.Oh.Og;
    }
    
    static {
        oV.Oi = (Cache<Player, Boolean>)CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
    }
}

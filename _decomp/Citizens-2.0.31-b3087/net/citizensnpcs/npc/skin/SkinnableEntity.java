// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.skin;

import net.citizensnpcs.trait.SkinLayers;
import java.util.Set;
import com.mojang.authlib.GameProfile;
import org.bukkit.entity.Player;
import net.citizensnpcs.npc.ai.NPCHolder;

public interface SkinnableEntity extends NPCHolder
{
    Player getBukkitEntity();
    
    GameProfile getProfile();
    
    String getSkinName();
    
    SkinPacketTracker getSkinTracker();
    
    void setSkinFlags(final byte p0);
    
    default void setSkinFlags(final Set<SkinLayers.Layer> flags) {
        this.setSkinFlags(SkinLayers.Layer.toByte(flags));
    }
    
    @Deprecated
    void setSkinName(final String p0);
    
    @Deprecated
    void setSkinName(final String p0, final boolean p1);
    
    @Deprecated
    void setSkinPersistent(final String p0, final String p1, final String p2);
}

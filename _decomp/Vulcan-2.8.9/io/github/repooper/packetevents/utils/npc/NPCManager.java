// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.npc;

import java.util.Collection;
import ac.vulcan.anticheat.Vulcan_Qh;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class NPCManager
{
    private final Map npcMap;
    private static int[] Vulcan_q;
    
    public NPCManager() {
        this.npcMap = new ConcurrentHashMap();
    }
    
    @Vulcan_Qh
    public NPC Vulcan_u(final Object[] array) {
        return this.npcMap.get((int)array[0]);
    }
    
    public Collection Vulcan_l(final Object[] array) {
        return this.npcMap.values();
    }
    
    public void Vulcan_g(final Object[] array) {
        final NPC npc = (NPC)array[0];
        this.npcMap.put(npc.Vulcan_W(new Object[0]), npc);
    }
    
    public void Vulcan_L(final Object[] array) {
        this.npcMap.remove(((NPC)array[0]).Vulcan_W(new Object[0]));
    }
    
    public static void Vulcan_A(final int[] vulcan_q) {
        NPCManager.Vulcan_q = vulcan_q;
    }
    
    public static int[] Vulcan_s() {
        return NPCManager.Vulcan_q;
    }
    
    static {
        if (Vulcan_s() != null) {
            Vulcan_A(new int[2]);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import java.util.function.Supplier;
import net.minecraft.server.v1_16_R3.ControllerLook;

public class PitchableLookControl extends ControllerLook
{
    private final Supplier<Boolean> resetOnTick;
    
    public PitchableLookControl(final EntityInsentient var0) {
        super(var0);
        if (var0 instanceof NPCHolder) {
            final NPC npc = ((NPCHolder)var0).getNPC();
            this.resetOnTick = (() -> npc.data().get(NPC.Metadata.RESET_PITCH_ON_TICK, false));
        }
        else {
            this.resetOnTick = (() -> true);
        }
    }
    
    public boolean b() {
        return this.resetOnTick.get();
    }
}

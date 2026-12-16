// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.md_5.bungee.api.chat.BaseComponent;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.Objects;
import lonelibs.dev.lone.fastnbt.nms.Version;
import com.comphenix.protocol.events.PacketContainer;

public class iP
{
    public static Integer e(final PacketContainer packetContainer) {
        final StructureModifier modifier = packetContainer.getModifier();
        int i;
        if (!iV.FI || Version.isAtLeast(Version.v1_20_4)) {
            i = Objects.hash((modifier.read(0) == null) ? null : Integer.valueOf(modifier.read(0).hashCode()));
        }
        else {
            i = Objects.hash((modifier.read(0) == null) ? null : Integer.valueOf(modifier.read(0).hashCode()), (modifier.read(1) == null) ? null : Integer.valueOf(modifier.read(1).hashCode()));
        }
        return i;
    }
    
    public static void a(final PacketContainer packetContainer, final PacketContainer packetContainer2) {
        final StructureModifier modifier = packetContainer.getModifier();
        final StructureModifier modifier2 = packetContainer2.getModifier();
        if (!iV.FI || Version.isAtLeast(Version.v1_20_4)) {
            modifier2.write(0, modifier.read(0));
        }
        else {
            modifier2.write(0, modifier.read(0));
            modifier2.write(1, modifier.read(1));
        }
    }
    
    @Deprecated
    static int a(final BaseComponent[] array) {
        final StringBuilder sb = new StringBuilder();
        for (int length = array.length, i = 0; i < length; ++i) {
            sb.append(array[i].toLegacyText());
        }
        return sb.toString().hashCode();
    }
    
    @Deprecated
    public static int f(final PacketContainer packetContainer) {
        final StructureModifier modifier = packetContainer.getModifier();
        int n;
        if (iV.FG) {
            n = Objects.hash((modifier.read(0) == null) ? null : Integer.valueOf(modifier.read(0).toString().hashCode()), (modifier.read(1) == null) ? null : Integer.valueOf(modifier.read(1).hashCode()), (modifier.read(2) == null) ? null : Integer.valueOf(a((BaseComponent[])modifier.read(2))));
        }
        else {
            n = Objects.hash((modifier.read(0) == null) ? null : Integer.valueOf(modifier.read(0).toString().hashCode()), (modifier.read(1) == null) ? null : Integer.valueOf(a((BaseComponent[])modifier.read(1))));
        }
        return n;
    }
    
    public static void b(final PacketContainer packetContainer, final PacketContainer packetContainer2) {
        final StructureModifier modifier = packetContainer2.getModifier();
        final StructureModifier modifier2 = packetContainer.getModifier();
        modifier.write(0, modifier2.read(0));
        modifier.write(1, modifier2.read(1));
        modifier.write(2, modifier2.read(2));
    }
}

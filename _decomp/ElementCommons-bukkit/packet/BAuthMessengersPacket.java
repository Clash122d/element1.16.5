// 
// Decompiled by Procyon v0.6.0
// 

package packet;

import lombok.Generated;
import java.io.Serializable;
import data.BAuthMessengers;
import ru.cwcode.tkach.ipmc.SerializablePacket;

public class BAuthMessengersPacket extends SerializablePacket<BAuthMessengers>
{
    public BAuthMessengersPacket(final BAuthMessengers bAuthMessengers) {
        super((Serializable)bAuthMessengers);
    }
    
    public String channel() {
        return "baronessauth:messengers";
    }
    
    @Generated
    public BAuthMessengersPacket() {
    }
}

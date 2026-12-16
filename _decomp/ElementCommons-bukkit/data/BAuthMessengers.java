// 
// Decompiled by Procyon v0.6.0
// 

package data;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.io.Serializable;

public class BAuthMessengers implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final String player;
    private final Map<String, Long> messengers;
    
    @JsonCreator
    public BAuthMessengers(@JsonProperty("player") final String player) {
        this.messengers = new HashMap<String, Long>();
        this.player = player;
    }
    
    public boolean hasMessenger(final String messenger) {
        return this.messengers.containsKey(messenger);
    }
    
    public long getMessengerId(final String messenger) {
        return this.messengers.getOrDefault(messenger, 0L);
    }
    
    public void putMessengerId(final String messenger, final long id) {
        this.messengers.put(messenger, id);
    }
    
    @Generated
    public String getPlayer() {
        return this.player;
    }
}

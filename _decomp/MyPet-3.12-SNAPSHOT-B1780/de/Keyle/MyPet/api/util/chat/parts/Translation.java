// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat.parts;

import de.Keyle.MyPet.api.util.chat.FancyMessage;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.gson.JsonObject;

public class Translation extends MessagePart
{
    final String identifier;
    Object[] using;
    
    public Translation(final String identifier) {
        this.using = null;
        this.identifier = identifier;
    }
    
    public Translation(final String identifier, final Object... using) {
        this.using = null;
        this.identifier = identifier;
        this.using = using;
    }
    
    @Override
    public JsonObject toJson() {
        final JsonObject json = super.toJson();
        json.addProperty("translate", this.identifier);
        if (this.using != null) {
            final JsonArray using = new JsonArray();
            for (final Object o : this.using) {
                if (o instanceof MessagePart) {
                    using.add(((MessagePart)o).toJson());
                }
                else if (o instanceof FancyMessage) {
                    using.add(((FancyMessage)o).toJSON());
                }
                else {
                    using.add(o.toString());
                }
            }
            json.add("with", using);
        }
        return json;
    }
}

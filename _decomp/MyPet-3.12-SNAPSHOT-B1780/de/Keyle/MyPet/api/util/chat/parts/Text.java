// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat.parts;

import de.Keyle.MyPet.util.gson.JsonObject;

public class Text extends MessagePart
{
    final String text;
    
    public Text(final String text) {
        this.text = text;
    }
    
    @Override
    public JsonObject toJson() {
        final JsonObject json = super.toJson();
        json.addProperty("text", this.text);
        return json;
    }
}

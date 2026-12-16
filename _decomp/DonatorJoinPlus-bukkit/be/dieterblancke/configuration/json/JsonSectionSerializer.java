// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import be.dieterblancke.configuration.api.ISection;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonSerializer;

public class JsonSectionSerializer implements JsonSerializer<ISection>
{
    public JsonElement serialize(final ISection section, final Type type, final JsonSerializationContext context) {
        return context.serialize((Object)section.getValues());
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.text;

import org.by1337.blib.minimessage.JsonComponentToANSI;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.Component;
import org.by1337.blib.text.ComponentToANSI;

public class ComponentToANSIImpl implements ComponentToANSI
{
    @Override
    public String convert(final Component component) {
        return JsonComponentToANSI.convert((String)GsonComponentSerializer.gson().serialize(component));
    }
    
    @Override
    public String buildAndConvert(final String legacy) {
        return JsonComponentToANSI.buildAndConvert(legacy);
    }
}

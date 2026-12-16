// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_6;

import java.util.Iterator;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import java.util.ArrayList;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.gson.JsonParseException;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonDeserializer;

public class TextDeserializer_v1_6 implements JsonDeserializer<ATextComponent>
{
    @Override
    public ATextComponent deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        ATextComponent component = null;
        final Style style = new Style();
        final JsonObject rawComponent = json.getAsJsonObject();
        final JsonElement text = rawComponent.get("text");
        final JsonElement translate = rawComponent.get("translate");
        final JsonElement color = rawComponent.get("color");
        final JsonElement bold = rawComponent.get("bold");
        final JsonElement italic = rawComponent.get("italic");
        final JsonElement underlined = rawComponent.get("underlined");
        final JsonElement obfuscated = rawComponent.get("obfuscated");
        if (color != null && color.isJsonPrimitive()) {
            final TextFormatting formatting = TextFormatting.getByName(color.getAsString());
            if (formatting == null) {
                throw new JsonParseException("Given color (" + color.getAsString() + ") is not a valid selection");
            }
            style.setFormatting(formatting);
        }
        if (bold != null && bold.isJsonPrimitive()) {
            style.setBold(Boolean.valueOf(bold.getAsString()));
        }
        if (italic != null && italic.isJsonPrimitive()) {
            style.setItalic(Boolean.valueOf(italic.getAsString()));
        }
        if (underlined != null && underlined.isJsonPrimitive()) {
            style.setUnderlined(Boolean.valueOf(underlined.getAsString()));
        }
        if (obfuscated != null && obfuscated.isJsonPrimitive()) {
            style.setObfuscated(Boolean.valueOf(obfuscated.getAsString()));
        }
        if (text != null) {
            if (text.isJsonArray()) {
                final JsonArray array = text.getAsJsonArray();
                for (final JsonElement element : array) {
                    if (element.isJsonPrimitive()) {
                        if (component == null) {
                            component = new StringComponent(element.getAsString());
                        }
                        else {
                            component.append(element.getAsString());
                        }
                    }
                    else {
                        if (!element.isJsonObject()) {
                            continue;
                        }
                        if (component == null) {
                            component = this.deserialize(element, typeOfT, context);
                        }
                        else {
                            component.append(this.deserialize(element, typeOfT, context));
                        }
                    }
                }
            }
            else if (text.isJsonPrimitive()) {
                component = new StringComponent(text.getAsString());
            }
        }
        else if (translate != null && translate.isJsonPrimitive()) {
            final JsonElement using = rawComponent.get("using");
            if (using != null) {
                if (using.isJsonArray()) {
                    final JsonArray array2 = using.getAsJsonArray();
                    final List<Object> args = new ArrayList<Object>();
                    for (final JsonElement element2 : array2) {
                        if (element2.isJsonPrimitive()) {
                            args.add(element2.getAsString());
                        }
                        else {
                            args.add(this.deserialize(element2, typeOfT, context));
                        }
                    }
                    component = new TranslationComponent(translate.getAsString(), args);
                }
                else if (using.isJsonPrimitive()) {
                    component = new TranslationComponent(translate.getAsString(), new Object[] { using.getAsString() });
                }
            }
            else {
                component = new TranslationComponent(translate.getAsString(), new Object[0]);
            }
        }
        if (component != null) {
            component.setStyle(style);
        }
        return component;
    }
}

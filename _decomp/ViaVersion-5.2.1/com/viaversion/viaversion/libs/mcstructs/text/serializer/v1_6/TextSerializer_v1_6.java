// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_6;

import java.util.Iterator;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.gson.JsonSerializer;

public class TextSerializer_v1_6 implements JsonSerializer<ATextComponent>
{
    @Override
    public JsonElement serialize(final ATextComponent src, final Type typeOfSrc, final JsonSerializationContext context) {
        final Style style = src.getStyle();
        final JsonObject component = new JsonObject();
        if (style.getColor() != null && !style.getColor().isRGBColor()) {
            component.addProperty("color", style.getColor().serialize());
        }
        if (style.getBold() != null) {
            component.addProperty("bold", style.isBold());
        }
        if (style.getItalic() != null) {
            component.addProperty("italic", style.isItalic());
        }
        if (style.getUnderlined() != null) {
            component.addProperty("underlined", style.isUnderlined());
        }
        if (style.getObfuscated() != null) {
            component.addProperty("obfuscated", style.isObfuscated());
        }
        if (src instanceof StringComponent) {
            final StringComponent stringComponent = (StringComponent)src;
            if (stringComponent.getSiblings().isEmpty()) {
                component.addProperty("text", stringComponent.getText());
            }
            else {
                final JsonArray text = new JsonArray();
                text.add(stringComponent.getText());
                for (final ATextComponent sibling : stringComponent.getSiblings()) {
                    if (sibling instanceof StringComponent && sibling.getStyle().isEmpty() && sibling.getSiblings().isEmpty()) {
                        text.add(((StringComponent)sibling).getText());
                    }
                    else {
                        text.add(this.serialize(sibling, typeOfSrc, context));
                    }
                }
                component.add("text", text);
            }
        }
        else if (src instanceof TranslationComponent) {
            final TranslationComponent translationComponent = (TranslationComponent)src;
            component.addProperty("translate", translationComponent.getKey());
            final Object[] args = translationComponent.getArgs();
            if (args != null && args.length > 0) {
                if (args.length == 1 && args[0] instanceof String) {
                    component.addProperty("using", (String)args[0]);
                }
                else {
                    final JsonArray using = new JsonArray();
                    for (final Object arg : args) {
                        if (arg instanceof String) {
                            using.add((String)arg);
                        }
                        else if (arg instanceof Boolean) {
                            using.add((Boolean)arg);
                        }
                        else if (arg instanceof Character) {
                            using.add((Character)arg);
                        }
                        else if (arg instanceof Number) {
                            using.add((Number)arg);
                        }
                        else if (arg instanceof StringComponent) {
                            final StringComponent stringComponent2 = (StringComponent)arg;
                            if ((stringComponent2.getStyle() == null || stringComponent2.getStyle().isEmpty()) && stringComponent2.getSiblings().isEmpty()) {
                                using.add(stringComponent2.getText());
                            }
                            else {
                                using.add(this.serialize((ATextComponent)stringComponent2, typeOfSrc, context));
                            }
                        }
                        else {
                            if (!(arg instanceof TranslationComponent)) {
                                throw new IllegalArgumentException("Minecraft 1.9 did not support translation arguments of type " + arg.getClass().getName());
                            }
                            using.add(this.serialize((ATextComponent)arg, typeOfSrc, context));
                        }
                    }
                    component.add("using", using);
                }
            }
        }
        return component;
    }
}

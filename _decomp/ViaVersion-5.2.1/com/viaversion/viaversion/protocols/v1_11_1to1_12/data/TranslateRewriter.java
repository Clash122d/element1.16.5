// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_11_1to1_12.data;

import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.rewriter.ComponentRewriter;

public class TranslateRewriter
{
    private static final ComponentRewriter<ClientboundPackets1_9_3> ACHIEVEMENT_TEXT_REWRITER;
    
    public static void toClient(final UserConnection connection, final JsonElement element) {
        if (element instanceof final JsonObject obj) {
            final JsonElement translate = obj.get("translate");
            if (translate != null && translate.getAsString().startsWith("chat.type.achievement")) {
                TranslateRewriter.ACHIEVEMENT_TEXT_REWRITER.processText(connection, obj);
            }
        }
    }
    
    static {
        ACHIEVEMENT_TEXT_REWRITER = new ComponentRewriter<ClientboundPackets1_9_3>(ComponentRewriter.ReadType.JSON) {
            @Override
            protected void handleTranslate(final JsonObject object, final String translate) {
                final String text = AchievementTranslations1_12.get(translate);
                if (text != null) {
                    object.addProperty("translate", text);
                }
            }
            
            @Override
            protected void handleHoverEvent(final UserConnection connection, final JsonObject hoverEvent) {
                final String action = hoverEvent.getAsJsonPrimitive("action").getAsString();
                if (!action.equals("show_achievement")) {
                    super.handleHoverEvent(connection, hoverEvent);
                    return;
                }
                final String textValue = SerializerVersion.V1_9.toComponent(hoverEvent.get("value")).asUnformattedString();
                if (AchievementTranslations1_12.get(textValue) == null) {
                    final JsonObject invalidText = new JsonObject();
                    invalidText.addProperty("text", "Invalid statistic/achievement!");
                    invalidText.addProperty("color", "red");
                    hoverEvent.addProperty("action", "show_text");
                    hoverEvent.add("value", invalidText);
                    super.handleHoverEvent(connection, hoverEvent);
                    return;
                }
                try {
                    final JsonObject newLine = new JsonObject();
                    newLine.addProperty("text", "\n");
                    final JsonArray baseArray = new JsonArray();
                    baseArray.add("");
                    final JsonObject namePart = new JsonObject();
                    final JsonObject typePart = new JsonObject();
                    baseArray.add(namePart);
                    baseArray.add(newLine);
                    baseArray.add(typePart);
                    if (textValue.startsWith("achievement")) {
                        namePart.addProperty("translate", textValue);
                        namePart.addProperty("color", AchievementTranslations1_12.isSpecial(textValue) ? "dark_purple" : "green");
                        typePart.addProperty("translate", "stats.tooltip.type.achievement");
                        final JsonObject description = new JsonObject();
                        typePart.addProperty("italic", true);
                        description.addProperty("translate", textValue + ".desc");
                        baseArray.add(newLine);
                        baseArray.add(description);
                    }
                    else if (textValue.startsWith("stat")) {
                        namePart.addProperty("translate", textValue);
                        namePart.addProperty("color", "gray");
                        typePart.addProperty("translate", "stats.tooltip.type.statistic");
                        typePart.addProperty("italic", true);
                    }
                    hoverEvent.addProperty("action", "show_text");
                    hoverEvent.add("value", baseArray);
                }
                catch (final Exception e) {
                    if (!Via.getConfig().isSuppressConversionWarnings()) {
                        this.protocol.getLogger().log(Level.WARNING, "Error rewriting show_achievement: " + hoverEvent, (Throwable)e);
                    }
                    final JsonObject invalidText2 = new JsonObject();
                    invalidText2.addProperty("text", "Invalid statistic/achievement!");
                    invalidText2.addProperty("color", "red");
                    hoverEvent.addProperty("action", "show_text");
                    hoverEvent.add("value", invalidText2);
                }
                super.handleHoverEvent(connection, hoverEvent);
            }
        };
    }
}

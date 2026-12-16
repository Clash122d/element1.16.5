// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.ping;

import net.md_5.bungee.chat.ComponentSerializer;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

public class PingResponse
{
    private final String motd;
    private final int onlinePlayers;
    private final int maxPlayers;
    
    private PingResponse(final String motd, final int onlinePlayers, final int maxPlayers) {
        this.motd = motd;
        this.onlinePlayers = onlinePlayers;
        this.maxPlayers = maxPlayers;
    }
    
    static PingResponse fromJson(final String jsonString) throws PingParseException {
        if (jsonString.isEmpty()) {
            throw new PingParseException("empty", jsonString);
        }
        final Object jsonObject = JSONValue.parse(jsonString);
        if (!(jsonObject instanceof JSONObject)) {
            throw new PingParseException("wrong format", jsonString);
        }
        final JSONObject json = (JSONObject)jsonObject;
        final Object descriptionObject = json.get((Object)"description");
        int onlinePlayers = 0;
        int maxPlayers = 0;
        if (descriptionObject == null) {
            throw new PingParseException("description not found", jsonString);
        }
        String motd;
        if (descriptionObject instanceof JSONObject) {
            final String descriptionString = ((JSONObject)descriptionObject).toJSONString();
            try {
                motd = ComponentSerializer.parse(descriptionString)[0].toLegacyText();
            }
            catch (final Exception e) {
                throw new PingParseException("could not parse description", jsonString);
            }
        }
        else {
            motd = descriptionObject.toString();
        }
        final Object playersObject = json.get((Object)"players");
        if (playersObject instanceof JSONObject) {
            final JSONObject playersJson = (JSONObject)playersObject;
            final Object onlineObject = playersJson.get((Object)"online");
            if (onlineObject instanceof Number) {
                onlinePlayers = ((Number)onlineObject).intValue();
            }
            final Object maxObject = playersJson.get((Object)"max");
            if (maxObject instanceof Number) {
                maxPlayers = ((Number)maxObject).intValue();
            }
        }
        return new PingResponse(motd, onlinePlayers, maxPlayers);
    }
    
    public String getMotd() {
        return this.motd;
    }
    
    public int getOnlinePlayers() {
        return this.onlinePlayers;
    }
    
    public int getMaxPlayers() {
        return this.maxPlayers;
    }
}

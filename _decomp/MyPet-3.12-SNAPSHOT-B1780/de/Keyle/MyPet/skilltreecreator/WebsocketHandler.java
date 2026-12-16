// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skilltreecreator;

import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.WebSocketFrame;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.CloseCode;
import java.io.IOException;
import java.util.prefs.Preferences;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.IHTTPSession;
import de.Keyle.MyPet.util.gson.Gson;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.WebSocket;

public class WebsocketHandler extends WebSocket
{
    Gson gson;
    
    public WebsocketHandler(final IHTTPSession handshakeRequest) {
        super(handshakeRequest);
        this.gson = new Gson();
    }
    
    @Override
    protected void onOpen() {
        System.out.println("WS: Open connection");
        final String lang = Preferences.userNodeForPackage(Main.MyPetPlugin.class).get("Language", "NO-Language").replace("\"", "");
        if (!lang.equals("NO-Language")) {
            try {
                this.send("{\"action\": \"CHANGE_LANGUAGE\", \"data\": \"" + lang + "\"}");
            }
            catch (final IOException ex) {}
        }
    }
    
    @Override
    protected void onClose(final CloseCode code, final String reason, final boolean initiatedByRemote) {
        System.out.println("WS: " + (initiatedByRemote ? "Remote" : "Self") + " " + ((code != null) ? code : "UnknownCloseCode") + ((reason != null && !reason.isEmpty()) ? (": " + reason) : ""));
    }
    
    @Override
    protected void onMessage(final WebSocketFrame m) {
        m.setUnmasked();
        final JsonObject message = this.parseJsonObject(m.getTextPayload());
        if (message != null && message.has("action")) {
            final String asString = message.get("action").getAsString();
            switch (asString) {
                case "PING": {
                    break;
                }
                case "CHANGE_LANGUAGE": {
                    Preferences.userNodeForPackage(Main.MyPetPlugin.class).put("Language", message.get("data").getAsString());
                    break;
                }
                case "CLOSE": {
                    Main.close();
                    break;
                }
                default: {
                    System.out.println(message);
                    break;
                }
            }
        }
    }
    
    @Override
    protected void onPong(final WebSocketFrame pong) {
    }
    
    @Override
    protected void onException(final IOException exception) {
        exception.printStackTrace();
    }
    
    public JsonObject parseJsonObject(final String jsonString) {
        try {
            return this.gson.fromJson(jsonString, JsonObject.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

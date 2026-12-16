// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skilltreecreator;

import java.util.HashMap;
import java.io.InputStream;
import java.io.FileInputStream;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.IStatus;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Status;
import de.Keyle.MyPet.api.Util;
import java.io.FileNotFoundException;
import java.util.Iterator;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.CloseCode;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.WebSocket;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.IHTTPSession;
import java.io.IOException;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.ITempFileManager;
import de.Keyle.MyPet.util.nanohttpd.util.IFactory;
import java.util.ArrayList;
import java.io.File;
import java.util.List;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import java.util.Map;
import de.Keyle.MyPet.util.nanohttpd.protocols.websockets.NanoWSD;

public class WebServer extends NanoWSD
{
    static Map<String, String> MIME_TYPES;
    static Response NOT_FOUND;
    ApiHandler apiHandler;
    List<WebsocketHandler> websocketHandlers;
    
    public WebServer(final File skilltreeDir) throws IOException {
        super(64712);
        this.websocketHandlers = new ArrayList<WebsocketHandler>();
        this.apiHandler = new ApiHandler(skilltreeDir);
        this.setTempFileManagerFactory(new FileManager());
        this.start(5000, false);
    }
    
    @Override
    protected WebSocket openWebSocket(final IHTTPSession ihttpSession) {
        if (ihttpSession.getUri().equals("/websocket")) {
            final WebsocketHandler websocketHandler = new WebsocketHandler(ihttpSession) {
                @Override
                protected void onClose(final CloseCode code, final String reason, final boolean initiatedByRemote) {
                    WebServer.this.websocketHandlers.remove(this);
                    super.onClose(code, reason, initiatedByRemote);
                }
            };
            this.websocketHandlers.add(websocketHandler);
            return websocketHandler;
        }
        return null;
    }
    
    public void sendToWebsockets(final String message) {
        for (final WebsocketHandler handler : this.websocketHandlers) {
            try {
                handler.send(message);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public Response serve(final IHTTPSession session) {
        String uri = session.getUri();
        if (uri.equals("/")) {
            uri = "/index.html";
        }
        System.out.println(session.getMethod().name() + ": " + uri);
        if (uri.startsWith("/api/")) {
            return this.apiHandler.handle(session);
        }
        return this.serveFile(uri);
    }
    
    @Override
    public void stop() {
        this.sendToWebsockets("{\"action\": \"SERVER_STOP\", \"message\": \"Server stopped\"}");
        for (final WebsocketHandler handler : this.websocketHandlers) {
            try {
                handler.close(CloseCode.GoingAway, "Server stopped", false);
            }
            catch (final IOException ex) {}
        }
        super.stop();
    }
    
    public Response serveFile(final String uri) {
        try {
            return newResourceResponse("gui" + uri);
        }
        catch (final FileNotFoundException ignored) {
            try {
                return newResourceResponse("gui/index.html");
            }
            catch (final FileNotFoundException e) {
                e.printStackTrace();
                return WebServer.NOT_FOUND;
            }
        }
    }
    
    public static String getMimeType(final String fileName) {
        final String extension = Util.getFileExtension(fileName);
        if (WebServer.MIME_TYPES.containsKey(extension)) {
            return WebServer.MIME_TYPES.get(extension);
        }
        return "text/plain";
    }
    
    public static Response newFixedJsonResponse(final String jsonString) {
        return Response.newFixedLengthResponse(Status.OK, "application/json", jsonString);
    }
    
    public static Response newFixedFileResponse(final File file, final String mime) throws FileNotFoundException {
        final Response res = Response.newFixedLengthResponse(Status.OK, mime, new FileInputStream(file), (int)file.length());
        res.addHeader("Accept-Ranges", "bytes");
        return res;
    }
    
    public static Response newResourceResponse(final String file) throws FileNotFoundException {
        final String mime = getMimeType(file);
        Response res;
        try {
            res = Response.newChunkedResponse(Status.OK, mime, ClassLoader.getSystemResource(file).openStream());
        }
        catch (final Exception e) {
            throw new FileNotFoundException(e.getMessage());
        }
        res.addHeader("Accept-Ranges", "bytes");
        return res;
    }
    
    static {
        WebServer.MIME_TYPES = new HashMap<String, String>();
        WebServer.NOT_FOUND = Response.newFixedLengthResponse(Status.NOT_FOUND, "text/plain", "Not Found");
        WebServer.MIME_TYPES.put("png", "image/png");
        WebServer.MIME_TYPES.put("svg", "image/svg+xml");
        WebServer.MIME_TYPES.put("js", "application/javascript");
        WebServer.MIME_TYPES.put("json", "application/json");
        WebServer.MIME_TYPES.put("html", "text/html");
        WebServer.MIME_TYPES.put("ico", "image/x-icon");
        WebServer.MIME_TYPES.put("css", "text/css");
    }
}

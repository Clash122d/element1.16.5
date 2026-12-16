// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.IStatus;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Status;
import java.util.Map;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.IHTTPSession;
import de.Keyle.MyPet.util.nanohttpd.util.IHandler;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import java.util.logging.Logger;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;

public abstract class NanoWSD extends NanoHTTPD
{
    public static final Logger LOG;
    public static final String HEADER_UPGRADE = "upgrade";
    public static final String HEADER_UPGRADE_VALUE = "websocket";
    public static final String HEADER_CONNECTION = "connection";
    public static final String HEADER_CONNECTION_VALUE = "Upgrade";
    public static final String HEADER_WEBSOCKET_VERSION = "sec-websocket-version";
    public static final String HEADER_WEBSOCKET_VERSION_VALUE = "13";
    public static final String HEADER_WEBSOCKET_KEY = "sec-websocket-key";
    public static final String HEADER_WEBSOCKET_ACCEPT = "sec-websocket-accept";
    public static final String HEADER_WEBSOCKET_PROTOCOL = "sec-websocket-protocol";
    private static final String WEBSOCKET_KEY_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private static final char[] ALPHABET;
    
    private static String encodeBase64(final byte[] buf) {
        final int size = buf.length;
        final char[] ar = new char[(size + 2) / 3 * 4];
        int a = 0;
        byte b0;
        byte b2;
        byte b3;
        int mask;
        for (int i = 0; i < size; b0 = buf[i++], b2 = (byte)((i < size) ? buf[i++] : 0), b3 = (byte)((i < size) ? buf[i++] : 0), mask = 63, ar[a++] = NanoWSD.ALPHABET[b0 >> 2 & mask], ar[a++] = NanoWSD.ALPHABET[(b0 << 4 | (b2 & 0xFF) >> 4) & mask], ar[a++] = NanoWSD.ALPHABET[(b2 << 2 | (b3 & 0xFF) >> 6) & mask], ar[a++] = NanoWSD.ALPHABET[b3 & mask]) {}
        switch (size % 3) {
            case 1: {
                ar[--a] = '=';
            }
            case 2: {
                ar[--a] = '=';
                break;
            }
        }
        return new String(ar);
    }
    
    public static String makeAcceptKey(final String key) throws NoSuchAlgorithmException {
        final MessageDigest md = MessageDigest.getInstance("SHA-1");
        final String text = key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
        md.update(text.getBytes(), 0, text.length());
        final byte[] sha1hash = md.digest();
        return encodeBase64(sha1hash);
    }
    
    public NanoWSD(final int port) {
        super(port);
        this.addHTTPInterceptor(new Interceptor());
    }
    
    public NanoWSD(final String hostname, final int port) {
        super(hostname, port);
        this.addHTTPInterceptor(new Interceptor());
    }
    
    private boolean isWebSocketConnectionHeader(final Map<String, String> headers) {
        final String connection = headers.get("connection");
        return connection != null && connection.toLowerCase().contains("Upgrade".toLowerCase());
    }
    
    protected boolean isWebsocketRequested(final IHTTPSession session) {
        final Map<String, String> headers = session.getHeaders();
        final String upgrade = headers.get("upgrade");
        final boolean isCorrectConnection = this.isWebSocketConnectionHeader(headers);
        final boolean isUpgrade = "websocket".equalsIgnoreCase(upgrade);
        return isUpgrade && isCorrectConnection;
    }
    
    protected abstract WebSocket openWebSocket(final IHTTPSession p0);
    
    public Response handleWebSocket(final IHTTPSession session) {
        final Map<String, String> headers = session.getHeaders();
        if (!this.isWebsocketRequested(session)) {
            return null;
        }
        if (!"13".equalsIgnoreCase(headers.get("sec-websocket-version"))) {
            return Response.newFixedLengthResponse(Status.BAD_REQUEST, "text/plain", "Invalid Websocket-Version " + headers.get("sec-websocket-version"));
        }
        if (!headers.containsKey("sec-websocket-key")) {
            return Response.newFixedLengthResponse(Status.BAD_REQUEST, "text/plain", "Missing Websocket-Key");
        }
        final WebSocket webSocket = this.openWebSocket(session);
        final Response handshakeResponse = webSocket.getHandshakeResponse();
        try {
            handshakeResponse.addHeader("sec-websocket-accept", makeAcceptKey(headers.get("sec-websocket-key")));
        }
        catch (final NoSuchAlgorithmException e) {
            return Response.newFixedLengthResponse(Status.INTERNAL_ERROR, "text/plain", "The SHA-1 Algorithm required for websockets is not available on the server.");
        }
        if (headers.containsKey("sec-websocket-protocol")) {
            handshakeResponse.addHeader("sec-websocket-protocol", headers.get("sec-websocket-protocol").split(",")[0]);
        }
        return handshakeResponse;
    }
    
    static {
        LOG = Logger.getLogger(NanoWSD.class.getName());
        ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    }
    
    protected final class Interceptor implements IHandler<IHTTPSession, Response>
    {
        public Interceptor() {
        }
        
        @Override
        public Response handle(final IHTTPSession input) {
            return NanoWSD.this.handleWebSocket(input);
        }
    }
}

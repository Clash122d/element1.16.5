// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

import java.nio.charset.CharacterCodingException;
import java.util.logging.Level;
import java.io.IOException;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.IStatus;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Status;
import java.util.LinkedList;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.IHTTPSession;
import java.util.List;
import java.io.OutputStream;
import java.io.InputStream;

public abstract class WebSocket
{
    private final InputStream in;
    private OutputStream out;
    private OpCode continuousOpCode;
    private final List<WebSocketFrame> continuousFrames;
    private State state;
    protected boolean enforceNoGzip;
    private final IHTTPSession handshakeRequest;
    private final Response handshakeResponse;
    
    public WebSocket(final IHTTPSession handshakeRequest) {
        this.continuousOpCode = null;
        this.continuousFrames = new LinkedList<WebSocketFrame>();
        this.state = State.UNCONNECTED;
        this.enforceNoGzip = true;
        this.handshakeResponse = new Response((IStatus)Status.SWITCH_PROTOCOL, (String)null, (InputStream)null, 0L) {
            @Override
            public void send(final OutputStream out) {
                WebSocket.this.out = out;
                WebSocket.this.state = State.CONNECTING;
                super.send(out);
                WebSocket.this.state = State.OPEN;
                WebSocket.this.onOpen();
                WebSocket.this.readWebsocket();
            }
        };
        this.handshakeRequest = handshakeRequest;
        this.in = handshakeRequest.getInputStream();
        if (this.enforceNoGzip) {
            this.handshakeResponse.setUseGzip(false);
        }
        this.handshakeResponse.addHeader("upgrade", "websocket");
        this.handshakeResponse.addHeader("connection", "Upgrade");
    }
    
    public boolean isOpen() {
        return this.state == State.OPEN;
    }
    
    protected abstract void onOpen();
    
    protected abstract void onClose(final CloseCode p0, final String p1, final boolean p2);
    
    protected abstract void onMessage(final WebSocketFrame p0);
    
    protected abstract void onPong(final WebSocketFrame p0);
    
    protected abstract void onException(final IOException p0);
    
    protected void debugFrameReceived(final WebSocketFrame frame) {
    }
    
    protected void debugFrameSent(final WebSocketFrame frame) {
    }
    
    public void close(final CloseCode code, final String reason, final boolean initiatedByRemote) throws IOException {
        final State oldState = this.state;
        this.state = State.CLOSING;
        if (oldState == State.OPEN) {
            this.sendFrame(new CloseFrame(code, reason));
        }
        else {
            this.doClose(code, reason, initiatedByRemote);
        }
    }
    
    private void doClose(final CloseCode code, final String reason, final boolean initiatedByRemote) {
        if (this.state == State.CLOSED) {
            return;
        }
        if (this.in != null) {
            try {
                this.in.close();
            }
            catch (final IOException e) {
                NanoWSD.LOG.log(Level.FINE, "close failed", e);
            }
        }
        if (this.out != null) {
            try {
                this.out.close();
            }
            catch (final IOException e) {
                NanoWSD.LOG.log(Level.FINE, "close failed", e);
            }
        }
        this.state = State.CLOSED;
        this.onClose(code, reason, initiatedByRemote);
    }
    
    public IHTTPSession getHandshakeRequest() {
        return this.handshakeRequest;
    }
    
    public Response getHandshakeResponse() {
        return this.handshakeResponse;
    }
    
    private void handleCloseFrame(final WebSocketFrame frame) throws IOException {
        CloseCode code = CloseCode.NormalClosure;
        String reason = "";
        if (frame instanceof CloseFrame) {
            code = ((CloseFrame)frame).getCloseCode();
            reason = ((CloseFrame)frame).getCloseReason();
        }
        if (this.state == State.CLOSING) {
            this.doClose(code, reason, false);
        }
        else {
            this.close(code, reason, true);
        }
    }
    
    private void handleFrameFragment(final WebSocketFrame frame) throws IOException {
        if (frame.getOpCode() != OpCode.Continuation) {
            if (this.continuousOpCode != null) {
                throw new WebSocketException(CloseCode.ProtocolError, "Previous continuous frame sequence not completed.");
            }
            this.continuousOpCode = frame.getOpCode();
            this.continuousFrames.clear();
            this.continuousFrames.add(frame);
        }
        else if (frame.isFin()) {
            if (this.continuousOpCode == null) {
                throw new WebSocketException(CloseCode.ProtocolError, "Continuous frame sequence was not started.");
            }
            this.continuousFrames.add(frame);
            this.onMessage(new WebSocketFrame(this.continuousOpCode, this.continuousFrames));
            this.continuousOpCode = null;
            this.continuousFrames.clear();
        }
        else {
            if (this.continuousOpCode == null) {
                throw new WebSocketException(CloseCode.ProtocolError, "Continuous frame sequence was not started.");
            }
            this.continuousFrames.add(frame);
        }
    }
    
    private void handleWebsocketFrame(final WebSocketFrame frame) throws IOException {
        this.debugFrameReceived(frame);
        if (frame.getOpCode() == OpCode.Close) {
            this.handleCloseFrame(frame);
        }
        else if (frame.getOpCode() == OpCode.Ping) {
            this.sendFrame(new WebSocketFrame(OpCode.Pong, true, frame.getBinaryPayload()));
        }
        else if (frame.getOpCode() == OpCode.Pong) {
            this.onPong(frame);
        }
        else if (!frame.isFin() || frame.getOpCode() == OpCode.Continuation) {
            this.handleFrameFragment(frame);
        }
        else {
            if (this.continuousOpCode != null) {
                throw new WebSocketException(CloseCode.ProtocolError, "Continuous frame sequence not completed.");
            }
            if (frame.getOpCode() != OpCode.Text && frame.getOpCode() != OpCode.Binary) {
                throw new WebSocketException(CloseCode.ProtocolError, "Non control or continuous frame expected.");
            }
            this.onMessage(frame);
        }
    }
    
    public void ping(final byte[] payload) throws IOException {
        this.sendFrame(new WebSocketFrame(OpCode.Ping, true, payload));
    }
    
    private void readWebsocket() {
        try {
            while (this.state == State.OPEN) {
                this.handleWebsocketFrame(WebSocketFrame.read(this.in));
            }
        }
        catch (final CharacterCodingException e) {
            this.onException(e);
            this.doClose(CloseCode.InvalidFramePayloadData, e.toString(), false);
        }
        catch (final IOException e2) {
            this.onException(e2);
            if (e2 instanceof WebSocketException) {
                this.doClose(((WebSocketException)e2).getCode(), ((WebSocketException)e2).getReason(), false);
            }
        }
        finally {
            this.doClose(CloseCode.InternalServerError, "Handler terminated without closing the connection.", false);
        }
    }
    
    public void send(final byte[] payload) throws IOException {
        this.sendFrame(new WebSocketFrame(OpCode.Binary, true, payload));
    }
    
    public void send(final String payload) throws IOException {
        this.sendFrame(new WebSocketFrame(OpCode.Text, true, payload));
    }
    
    public synchronized void sendFrame(final WebSocketFrame frame) throws IOException {
        this.debugFrameSent(frame);
        frame.write(this.out);
    }
}

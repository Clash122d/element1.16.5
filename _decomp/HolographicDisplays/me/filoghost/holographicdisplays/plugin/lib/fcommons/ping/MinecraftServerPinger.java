// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.ping;

import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.net.Socket;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class MinecraftServerPinger
{
    public static PingResponse ping(final String serverAddress, final int serverPort, final int timeout) throws IOException, PingParseException {
        try (final Socket socket = openSocket(serverAddress, serverPort)) {
            socket.setSoTimeout(timeout);
            final DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            final DataInputStream in = new DataInputStream(socket.getInputStream());
            final ByteArrayOutputStream handshakeBytes = new ByteArrayOutputStream();
            final DataOutputStream handshakeOut = new DataOutputStream(handshakeBytes);
            handshakeOut.writeByte(0);
            writeVarInt(handshakeOut, 4);
            writeString(handshakeOut, serverAddress);
            handshakeOut.writeShort(serverPort);
            writeVarInt(handshakeOut, 1);
            writeByteArray(out, handshakeBytes.toByteArray());
            writeByteArray(out, new byte[] { 0 });
            readVarInt(in);
            readVarInt(in);
            final String responseJson = readString(in);
            return PingResponse.fromJson(responseJson);
        }
    }
    
    private static Socket openSocket(final String serverAddress, final int serverPort) throws IOException {
        return new Socket(serverAddress, serverPort);
    }
    
    private static String readString(final DataInputStream in) throws IOException {
        final byte[] bytes = readByteArray(in);
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    private static void writeString(final DataOutputStream out, final String s) throws IOException {
        final byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
        writeByteArray(out, bytes);
    }
    
    private static byte[] readByteArray(final DataInputStream in) throws IOException {
        final int length = readVarInt(in);
        final byte[] bytes = new byte[length];
        in.readFully(bytes);
        return bytes;
    }
    
    private static void writeByteArray(final DataOutputStream out, final byte[] bytes) throws IOException {
        writeVarInt(out, bytes.length);
        out.write(bytes);
    }
    
    private static int readVarInt(final DataInputStream in) throws IOException {
        int i = 0;
        int j = 0;
        while (true) {
            final int k = in.readByte();
            i |= (k & 0x7F) << j++ * 7;
            if (j > 5) {
                throw new RuntimeException("VarInt too big");
            }
            if ((k & 0x80) != 0x80) {
                return i;
            }
        }
    }
    
    private static void writeVarInt(final DataOutputStream out, int paramInt) throws IOException {
        while ((paramInt & 0xFFFFFF80) != 0x0) {
            out.writeByte((paramInt & 0x7F) | 0x80);
            paramInt >>>= 7;
        }
        out.writeByte(paramInt);
    }
}

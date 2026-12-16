// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.response;

import java.nio.charset.CharsetEncoder;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.zip.GZIPOutputStream;
import java.util.Iterator;
import java.util.logging.Level;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.util.Date;
import java.io.PrintWriter;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.content.ContentType;
import java.util.TimeZone;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.io.OutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.List;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.request.Method;
import java.util.Map;
import java.io.InputStream;
import java.io.Closeable;

public class Response implements Closeable
{
    private IStatus status;
    private String mimeType;
    private InputStream data;
    private long contentLength;
    private final Map<String, String> header;
    private final Map<String, String> lowerCaseHeader;
    private Method requestMethod;
    private boolean chunkedTransfer;
    private boolean keepAlive;
    private List<String> cookieHeaders;
    private GzipUsage gzipUsage;
    
    protected Response(final IStatus status, final String mimeType, final InputStream data, final long totalBytes) {
        this.header = new HashMap<String, String>() {
            @Override
            public String put(final String key, final String value) {
                Response.this.lowerCaseHeader.put((key == null) ? key : key.toLowerCase(), value);
                return super.put(key, value);
            }
        };
        this.lowerCaseHeader = new HashMap<String, String>();
        this.gzipUsage = GzipUsage.DEFAULT;
        this.status = status;
        this.mimeType = mimeType;
        if (data == null) {
            this.data = new ByteArrayInputStream(new byte[0]);
            this.contentLength = 0L;
        }
        else {
            this.data = data;
            this.contentLength = totalBytes;
        }
        this.chunkedTransfer = (this.contentLength < 0L);
        this.keepAlive = true;
        this.cookieHeaders = new ArrayList<String>(10);
    }
    
    @Override
    public void close() throws IOException {
        if (this.data != null) {
            this.data.close();
        }
    }
    
    public void addCookieHeader(final String cookie) {
        this.cookieHeaders.add(cookie);
    }
    
    public List<String> getCookieHeaders() {
        return this.cookieHeaders;
    }
    
    public void addHeader(final String name, final String value) {
        this.header.put(name, value);
    }
    
    public void closeConnection(final boolean close) {
        if (close) {
            this.header.put("connection", "close");
        }
        else {
            this.header.remove("connection");
        }
    }
    
    public boolean isCloseConnection() {
        return "close".equals(this.getHeader("connection"));
    }
    
    public InputStream getData() {
        return this.data;
    }
    
    public String getHeader(final String name) {
        return this.lowerCaseHeader.get(name.toLowerCase());
    }
    
    public String getMimeType() {
        return this.mimeType;
    }
    
    public Method getRequestMethod() {
        return this.requestMethod;
    }
    
    public IStatus getStatus() {
        return this.status;
    }
    
    public void setKeepAlive(final boolean useKeepAlive) {
        this.keepAlive = useKeepAlive;
    }
    
    public void send(final OutputStream outputStream) {
        final SimpleDateFormat gmtFrmt = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        gmtFrmt.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            if (this.status == null) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            final PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(outputStream, new ContentType(this.mimeType).getEncoding())), false);
            pw.append("HTTP/1.1 ").append(this.status.getDescription()).append(" \r\n");
            if (this.mimeType != null) {
                this.printHeader(pw, "Content-Type", this.mimeType);
            }
            if (this.getHeader("date") == null) {
                this.printHeader(pw, "Date", gmtFrmt.format(new Date()));
            }
            for (final Map.Entry<String, String> entry : this.header.entrySet()) {
                this.printHeader(pw, entry.getKey(), entry.getValue());
            }
            for (final String cookieHeader : this.cookieHeaders) {
                this.printHeader(pw, "Set-Cookie", cookieHeader);
            }
            if (this.getHeader("connection") == null) {
                this.printHeader(pw, "Connection", this.keepAlive ? "keep-alive" : "close");
            }
            if (this.getHeader("content-length") != null) {
                this.setUseGzip(false);
            }
            if (this.useGzipWhenAccepted()) {
                this.printHeader(pw, "Content-Encoding", "gzip");
                this.setChunkedTransfer(true);
            }
            long pending = (this.data != null) ? this.contentLength : 0L;
            if (this.requestMethod != Method.HEAD && this.chunkedTransfer) {
                this.printHeader(pw, "Transfer-Encoding", "chunked");
            }
            else if (!this.useGzipWhenAccepted()) {
                pending = this.sendContentLengthHeaderIfNotAlreadyPresent(pw, pending);
            }
            pw.append("\r\n");
            pw.flush();
            this.sendBodyWithCorrectTransferAndEncoding(outputStream, pending);
            outputStream.flush();
            NanoHTTPD.safeClose(this.data);
        }
        catch (final IOException ioe) {
            NanoHTTPD.LOG.log(Level.SEVERE, "Could not send response to the client", ioe);
        }
    }
    
    protected void printHeader(final PrintWriter pw, final String key, final String value) {
        pw.append(key).append(": ").append(value).append("\r\n");
    }
    
    protected long sendContentLengthHeaderIfNotAlreadyPresent(final PrintWriter pw, final long defaultSize) {
        final String contentLengthString = this.getHeader("content-length");
        long size = defaultSize;
        if (contentLengthString != null) {
            try {
                size = Long.parseLong(contentLengthString);
            }
            catch (final NumberFormatException ex) {
                NanoHTTPD.LOG.severe("content-length was no number " + contentLengthString);
            }
        }
        else {
            pw.print("Content-Length: " + size + "\r\n");
        }
        return size;
    }
    
    private void sendBodyWithCorrectTransferAndEncoding(final OutputStream outputStream, final long pending) throws IOException {
        if (this.requestMethod != Method.HEAD && this.chunkedTransfer) {
            final ChunkedOutputStream chunkedOutputStream = new ChunkedOutputStream(outputStream);
            this.sendBodyWithCorrectEncoding(chunkedOutputStream, -1L);
            try {
                chunkedOutputStream.finish();
            }
            catch (final Exception e) {
                if (this.data != null) {
                    this.data.close();
                }
            }
        }
        else {
            this.sendBodyWithCorrectEncoding(outputStream, pending);
        }
    }
    
    private void sendBodyWithCorrectEncoding(final OutputStream outputStream, final long pending) throws IOException {
        if (this.useGzipWhenAccepted()) {
            GZIPOutputStream gzipOutputStream = null;
            try {
                gzipOutputStream = new GZIPOutputStream(outputStream);
            }
            catch (final Exception e) {
                if (this.data != null) {
                    this.data.close();
                }
            }
            if (gzipOutputStream != null) {
                this.sendBody(gzipOutputStream, -1L);
                gzipOutputStream.finish();
            }
        }
        else {
            this.sendBody(outputStream, pending);
        }
    }
    
    private void sendBody(final OutputStream outputStream, long pending) throws IOException {
        final long BUFFER_SIZE = 16384L;
        final byte[] buff = new byte[(int)BUFFER_SIZE];
        final boolean sendEverything = pending == -1L;
        while (pending > 0L || sendEverything) {
            final long bytesToRead = sendEverything ? BUFFER_SIZE : Math.min(pending, BUFFER_SIZE);
            final int read = this.data.read(buff, 0, (int)bytesToRead);
            if (read <= 0) {
                break;
            }
            try {
                outputStream.write(buff, 0, read);
            }
            catch (final Exception e) {
                if (this.data != null) {
                    this.data.close();
                }
            }
            if (sendEverything) {
                continue;
            }
            pending -= read;
        }
    }
    
    public void setChunkedTransfer(final boolean chunkedTransfer) {
        this.chunkedTransfer = chunkedTransfer;
    }
    
    public void setData(final InputStream data) {
        this.data = data;
    }
    
    public void setMimeType(final String mimeType) {
        this.mimeType = mimeType;
    }
    
    public void setRequestMethod(final Method requestMethod) {
        this.requestMethod = requestMethod;
    }
    
    public void setStatus(final IStatus status) {
        this.status = status;
    }
    
    public static Response newChunkedResponse(final IStatus status, final String mimeType, final InputStream data) {
        return new Response(status, mimeType, data, -1L);
    }
    
    public static Response newFixedLengthResponse(final IStatus status, final String mimeType, final byte[] data) {
        return newFixedLengthResponse(status, mimeType, new ByteArrayInputStream(data), data.length);
    }
    
    public static Response newFixedLengthResponse(final IStatus status, final String mimeType, final InputStream data, final long totalBytes) {
        return new Response(status, mimeType, data, totalBytes);
    }
    
    public static Response newFixedLengthResponse(final IStatus status, final String mimeType, final String txt) {
        ContentType contentType = new ContentType(mimeType);
        if (txt == null) {
            return newFixedLengthResponse(status, mimeType, new ByteArrayInputStream(new byte[0]), 0L);
        }
        byte[] bytes;
        try {
            final CharsetEncoder newEncoder = Charset.forName(contentType.getEncoding()).newEncoder();
            if (!newEncoder.canEncode(txt)) {
                contentType = contentType.tryUTF8();
            }
            bytes = txt.getBytes(contentType.getEncoding());
        }
        catch (final UnsupportedEncodingException e) {
            NanoHTTPD.LOG.log(Level.SEVERE, "encoding problem, responding nothing", e);
            bytes = new byte[0];
        }
        return newFixedLengthResponse(status, contentType.getContentTypeHeader(), new ByteArrayInputStream(bytes), bytes.length);
    }
    
    public static Response newFixedLengthResponse(final String msg) {
        return newFixedLengthResponse(Status.OK, "text/html", msg);
    }
    
    public Response setUseGzip(final boolean useGzip) {
        this.gzipUsage = (useGzip ? GzipUsage.ALWAYS : GzipUsage.NEVER);
        return this;
    }
    
    public boolean useGzipWhenAccepted() {
        if (this.gzipUsage == GzipUsage.DEFAULT) {
            return this.getMimeType() != null && (this.getMimeType().toLowerCase().contains("text/") || this.getMimeType().toLowerCase().contains("/json"));
        }
        return this.gzipUsage == GzipUsage.ALWAYS;
    }
    
    private enum GzipUsage
    {
        DEFAULT, 
        ALWAYS, 
        NEVER;
    }
}

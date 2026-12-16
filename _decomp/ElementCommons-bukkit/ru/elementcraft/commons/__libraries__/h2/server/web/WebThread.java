// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.net.UnknownHostException;
import java.util.Locale;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.io.OutputStream;

class WebThread extends WebApp implements Runnable
{
    private static final byte[] RN;
    private static final byte[] RNRN;
    protected OutputStream output;
    protected final Socket socket;
    private final Thread thread;
    private InputStream input;
    private String host;
    private int dataLength;
    private String ifModifiedSince;
    
    WebThread(final Socket socket, final WebServer webServer) {
        super(webServer);
        this.socket = socket;
        this.thread = new Thread(this, "H2 Console thread");
    }
    
    void start() {
        this.thread.start();
    }
    
    void join(final int n) throws InterruptedException {
        this.thread.join(n);
    }
    
    void stopNow() {
        this.stop = true;
        try {
            this.socket.close();
        }
        catch (final IOException ex) {}
    }
    
    private String getAllowedFile(final String str) {
        if (!this.allow()) {
            return "notAllowed.jsp";
        }
        if (str.length() == 0) {
            return "index.do";
        }
        if (str.charAt(0) == '?') {
            return "index.do" + str;
        }
        return str;
    }
    
    @Override
    public void run() {
        try {
            this.input = new BufferedInputStream(this.socket.getInputStream());
            this.output = new BufferedOutputStream(this.socket.getOutputStream());
            while (!this.stop && this.process()) {}
        }
        catch (final Exception ex) {
            DbException.traceThrowable(ex);
        }
        IOUtils.closeSilently(this.output);
        IOUtils.closeSilently(this.input);
        try {
            this.socket.close();
        }
        catch (final IOException ex2) {}
        finally {
            this.server.remove(this);
        }
    }
    
    private boolean process() throws IOException {
        final String headerLine = this.readHeaderLine();
        final boolean startsWith = headerLine.startsWith("GET ");
        if ((!startsWith && !headerLine.startsWith("POST ")) || !headerLine.endsWith(" HTTP/1.1")) {
            this.writeSimple("HTTP/1.1 400 Bad Request", "Bad request");
            return false;
        }
        final String trimSubstring = StringUtils.trimSubstring(headerLine, startsWith ? 4 : 5, headerLine.length() - 9);
        if (trimSubstring.isEmpty() || trimSubstring.charAt(0) != '/') {
            this.writeSimple("HTTP/1.1 400 Bad Request", "Bad request");
            return false;
        }
        this.attributes = new Properties();
        final boolean header = this.parseHeader();
        if (!this.checkHost(this.host)) {
            return false;
        }
        final String substring = trimSubstring.substring(1);
        this.trace(headerLine + ": " + substring);
        String s = this.getAllowedFile(substring);
        final int index = s.indexOf(63);
        this.session = null;
        Object property = null;
        if (index >= 0) {
            this.parseAttributes(s.substring(index + 1));
            final String property2 = this.attributes.getProperty("jsessionid");
            property = this.attributes.getProperty("key");
            s = s.substring(0, index);
            this.session = this.server.getSession(property2);
        }
        this.parseBodyAttributes();
        final String processRequest = this.processRequest(s, new NetworkConnectionInfo(NetUtils.ipToShortForm(new StringBuilder(this.server.getSSL() ? "https://" : "http://"), this.socket.getLocalAddress().getAddress(), true).append(':').append(this.socket.getLocalPort()).toString(), this.socket.getInetAddress().getAddress(), this.socket.getPort(), null));
        if (processRequest.length() == 0) {
            return true;
        }
        if (this.cache && this.ifModifiedSince != null && this.ifModifiedSince.equals(this.server.getStartDateTime())) {
            this.writeSimple("HTTP/1.1 304 Not Modified", (byte[])null);
            return header;
        }
        byte[] array = this.server.getFile(processRequest);
        if (array == null) {
            this.writeSimple("HTTP/1.1 404 Not Found", "File not found: " + processRequest);
            return header;
        }
        if (this.session != null && processRequest.endsWith(".jsp")) {
            if (property != null) {
                this.session.put("key", property);
            }
            final String s2 = new String(array, StandardCharsets.UTF_8);
            if (SysProperties.CONSOLE_STREAM) {
                final Iterator iterator = this.session.map.remove("chunks");
                if (iterator != null) {
                    final String string = "HTTP/1.1 200 OK\r\n" + "Content-Type: " + this.mimeType + "\r\n" + "Cache-Control: no-cache\r\n" + "Transfer-Encoding: chunked\r\n" + "\r\n";
                    this.trace(string);
                    this.output.write(string.getBytes(StandardCharsets.ISO_8859_1));
                    while (iterator.hasNext()) {
                        final byte[] bytes = PageParser.parse((String)iterator.next(), this.session.map).getBytes(StandardCharsets.UTF_8);
                        if (bytes.length == 0) {
                            continue;
                        }
                        this.output.write(Integer.toHexString(bytes.length).getBytes(StandardCharsets.ISO_8859_1));
                        this.output.write(WebThread.RN);
                        this.output.write(bytes);
                        this.output.write(WebThread.RN);
                        this.output.flush();
                    }
                    this.output.write(48);
                    this.output.write(WebThread.RNRN);
                    this.output.flush();
                    return header;
                }
            }
            array = PageParser.parse(s2, this.session.map).getBytes(StandardCharsets.UTF_8);
        }
        final String string2 = "HTTP/1.1 200 OK\r\n" + "Content-Type: " + this.mimeType + "\r\n";
        String str;
        if (!this.cache) {
            str = string2 + "Cache-Control: no-cache\r\n";
        }
        else {
            str = string2 + "Cache-Control: max-age=10\r\n" + "Last-Modified: " + this.server.getStartDateTime() + "\r\n";
        }
        final String string3 = str + "Content-Length: " + array.length + "\r\n" + "\r\n";
        this.trace(string3);
        this.output.write(string3.getBytes(StandardCharsets.ISO_8859_1));
        this.output.write(array);
        this.output.flush();
        return header;
    }
    
    private void writeSimple(final String s, final String s2) throws IOException {
        this.writeSimple(s, (byte[])((s2 != null) ? s2.getBytes(StandardCharsets.UTF_8) : null));
    }
    
    private void writeSimple(final String s, final byte[] b) throws IOException {
        this.trace(s);
        this.output.write(s.getBytes(StandardCharsets.ISO_8859_1));
        if (b != null) {
            this.output.write(WebThread.RN);
            final String string = "Content-Length: " + b.length;
            this.trace(string);
            this.output.write(string.getBytes(StandardCharsets.ISO_8859_1));
            this.output.write(WebThread.RNRN);
            this.output.write(b);
        }
        else {
            this.output.write(WebThread.RNRN);
        }
        this.output.flush();
    }
    
    private boolean checkHost(String str) throws IOException {
        if (str == null) {
            this.writeSimple("HTTP/1.1 400 Bad Request", "Bad request");
            return false;
        }
        final int index = str.indexOf(58);
        if (index >= 0) {
            str = str.substring(0, index);
        }
        if (str.isEmpty()) {
            return false;
        }
        str = StringUtils.toLowerEnglish(str);
        if (str.equals(this.server.getHost()) || str.equals("localhost") || str.equals("127.0.0.1")) {
            return true;
        }
        final String externalNames = this.server.getExternalNames();
        if (externalNames != null && !externalNames.isEmpty()) {
            final String[] split = externalNames.split(",");
            for (int length = split.length, i = 0; i < length; ++i) {
                if (str.equals(split[i].trim())) {
                    return true;
                }
            }
        }
        this.writeSimple("HTTP/1.1 404 Not Found", "Host " + str + " not found");
        return false;
    }
    
    private String readHeaderLine() throws IOException {
        final StringBuilder sb = new StringBuilder();
        while (true) {
            final int read = this.input.read();
            if (read == -1) {
                throw new IOException("Unexpected EOF");
            }
            if (read == 13) {
                if (this.input.read() == 10) {
                    return (sb.length() > 0) ? sb.toString() : null;
                }
                continue;
            }
            else {
                if (read == 10) {
                    return (sb.length() > 0) ? sb.toString() : null;
                }
                sb.append((char)read);
            }
        }
    }
    
    private void parseBodyAttributes() throws IOException {
        if (this.dataLength > 0) {
            final byte[] bytes = Utils.newBytes(this.dataLength);
            for (int i = 0; i < this.dataLength; i += this.input.read(bytes, i, this.dataLength - i)) {}
            this.parseAttributes(new String(bytes, StandardCharsets.UTF_8));
        }
    }
    
    private void parseAttributes(String str) {
        this.trace("data=" + str);
        while (str != null) {
            final int index = str.indexOf(61);
            if (index < 0) {
                break;
            }
            final String substring = str.substring(0, index);
            str = str.substring(index + 1);
            final int index2 = str.indexOf(38);
            String substring2;
            if (index2 >= 0) {
                substring2 = str.substring(0, index2);
                str = str.substring(index2 + 1);
            }
            else {
                substring2 = str;
            }
            this.attributes.put(substring, StringUtils.urlDecode(substring2));
        }
        this.trace(this.attributes.toString());
    }
    
    private boolean parseHeader() throws IOException {
        boolean b = false;
        this.trace("parseHeader");
        int int1 = 0;
        this.host = null;
        this.ifModifiedSince = null;
        boolean b2 = false;
        String headerLine;
        while ((headerLine = this.readHeaderLine()) != null) {
            this.trace(" " + headerLine);
            final String lowerEnglish = StringUtils.toLowerEnglish(headerLine);
            if (lowerEnglish.startsWith("host")) {
                this.host = getHeaderLineValue(headerLine);
            }
            else if (lowerEnglish.startsWith("if-modified-since")) {
                this.ifModifiedSince = getHeaderLineValue(headerLine);
            }
            else if (lowerEnglish.startsWith("connection")) {
                if (!"keep-alive".equals(getHeaderLineValue(headerLine))) {
                    continue;
                }
                b = true;
            }
            else if (lowerEnglish.startsWith("content-type")) {
                if (!getHeaderLineValue(headerLine).startsWith("multipart/form-data")) {
                    continue;
                }
                b2 = true;
            }
            else if (lowerEnglish.startsWith("content-length")) {
                int1 = Integer.parseInt(getHeaderLineValue(headerLine));
                this.trace("len=" + int1);
            }
            else if (lowerEnglish.startsWith("user-agent")) {
                if (!lowerEnglish.contains("webkit/") || this.session == null) {
                    continue;
                }
                this.session.put("frame-border", "1");
                this.session.put("frameset-border", "2");
            }
            else if (lowerEnglish.startsWith("accept-language")) {
                if (((this.session == null) ? null : this.session.locale) != null) {
                    continue;
                }
                final StringTokenizer stringTokenizer = new StringTokenizer(getHeaderLineValue(headerLine), ",;");
                while (stringTokenizer.hasMoreTokens()) {
                    final String nextToken = stringTokenizer.nextToken();
                    if (!nextToken.startsWith("q=") && this.server.supportsLanguage(nextToken)) {
                        final int index = nextToken.indexOf(45);
                        Locale locale;
                        if (index >= 0) {
                            locale = new Locale(nextToken.substring(0, index), nextToken.substring(index + 1));
                        }
                        else {
                            locale = new Locale(nextToken, "");
                        }
                        this.headerLanguage = locale.getLanguage();
                        if (this.session != null) {
                            this.session.locale = locale;
                            this.session.put("language", this.headerLanguage);
                            this.server.readTranslations(this.session, this.headerLanguage);
                            break;
                        }
                        break;
                    }
                }
            }
            else {
                if (StringUtils.isWhitespaceOrEmpty(headerLine)) {
                    break;
                }
                continue;
            }
        }
        this.dataLength = 0;
        if (!b2) {
            if (int1 > 0) {
                this.dataLength = int1;
            }
        }
        return b;
    }
    
    private static String getHeaderLineValue(final String s) {
        return StringUtils.trimSubstring(s, s.indexOf(58) + 1);
    }
    
    @Override
    protected String adminShutdown() {
        this.stopNow();
        return super.adminShutdown();
    }
    
    private boolean allow() {
        if (this.server.getAllowOthers()) {
            return true;
        }
        try {
            return NetUtils.isLocalAddress(this.socket);
        }
        catch (final UnknownHostException ex) {
            this.server.traceError(ex);
            return false;
        }
    }
    
    private void trace(final String s) {
        this.server.trace(s);
    }
    
    static {
        RN = new byte[] { 13, 10 };
        RNRN = new byte[] { 13, 10, 13, 10 };
    }
}

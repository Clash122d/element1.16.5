// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.net;

import com.google.common.collect.Maps;
import com.google.common.net.UrlEscapers;
import java.util.concurrent.ThreadLocalRandom;
import java.util.LinkedHashMap;
import com.google.common.base.Joiner;
import java.net.URISyntaxException;
import java.net.URI;
import java.net.MalformedURLException;
import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import com.sk89q.worldedit.util.io.Closer;
import java.io.File;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.io.Closeable;

public class HttpRequest implements Closeable
{
    private static final int CONNECT_TIMEOUT = 5000;
    private static final int READ_TIMEOUT = 5000;
    private static final int READ_BUFFER_SIZE = 8192;
    private final Map<String, String> headers;
    private final String method;
    private final URL url;
    private String contentType;
    private byte[] body;
    private HttpURLConnection conn;
    private InputStream inputStream;
    private long contentLength;
    private long readBytes;
    
    private HttpRequest(final String method, final URL url) {
        this.headers = new HashMap<String, String>();
        this.contentLength = -1L;
        this.readBytes = 0L;
        this.method = method;
        this.url = url;
    }
    
    public HttpRequest body(final String data) {
        this.body = data.getBytes();
        return this;
    }
    
    public HttpRequest bodyUrlEncodedForm(final Form form) {
        this.contentType = "application/x-www-form-urlencoded";
        this.body = form.toUrlEncodedString().getBytes(StandardCharsets.UTF_8);
        return this;
    }
    
    public HttpRequest bodyMultipartForm(final Form form) {
        this.contentType = "multipart/form-data;boundary=" + form.getFormDataSeparator();
        this.body = form.toFormDataString().getBytes(StandardCharsets.UTF_8);
        return this;
    }
    
    public HttpRequest header(final String key, final String value) {
        if (key.equalsIgnoreCase("Content-Type")) {
            this.contentType = value;
        }
        else {
            this.headers.put(key, value);
        }
        return this;
    }
    
    public HttpRequest execute() throws IOException {
        boolean successful = false;
        try {
            if (this.conn != null) {
                throw new IllegalArgumentException("Connection already executed");
            }
            (this.conn = (HttpURLConnection)reformat(this.url).openConnection()).setRequestProperty("User-Agent", "Mozilla/5.0 (Java)");
            if (this.body != null) {
                this.conn.setRequestProperty("Content-Type", this.contentType);
                this.conn.setRequestProperty("Content-Length", Integer.toString(this.body.length));
                this.conn.setDoInput(true);
            }
            for (final Map.Entry<String, String> entry : this.headers.entrySet()) {
                this.conn.setRequestProperty(entry.getKey(), entry.getValue());
            }
            this.conn.setRequestMethod(this.method);
            this.conn.setUseCaches(false);
            this.conn.setDoOutput(true);
            this.conn.setConnectTimeout(5000);
            this.conn.setReadTimeout(5000);
            this.conn.connect();
            if (this.body != null) {
                final DataOutputStream out = new DataOutputStream(this.conn.getOutputStream());
                out.write(this.body);
                out.flush();
                out.close();
            }
            this.inputStream = ((this.conn.getResponseCode() == 200) ? this.conn.getInputStream() : this.conn.getErrorStream());
            successful = true;
        }
        finally {
            if (!successful) {
                this.close();
            }
        }
        return this;
    }
    
    public HttpRequest expectResponseCode(final int... codes) throws IOException {
        final int responseCode = this.getResponseCode();
        for (final int code : codes) {
            if (code == responseCode) {
                return this;
            }
        }
        this.close();
        throw new IOException("Did not get expected response code, got " + responseCode + " for " + this.url);
    }
    
    public int getResponseCode() throws IOException {
        if (this.conn == null) {
            throw new IllegalArgumentException("No connection has been made");
        }
        return this.conn.getResponseCode();
    }
    
    public InputStream getInputStream() {
        return this.inputStream;
    }
    
    public BufferedResponse returnContent() throws IOException, InterruptedException {
        if (this.inputStream == null) {
            throw new IllegalArgumentException("No input stream available");
        }
        try {
            final ByteArrayOutputStream bos = new ByteArrayOutputStream();
            int b = 0;
            while ((b = this.inputStream.read()) != -1) {
                bos.write(b);
            }
            return new BufferedResponse(bos.toByteArray());
        }
        finally {
            this.close();
        }
    }
    
    public HttpRequest saveContent(final File file) throws IOException, InterruptedException {
        final Closer closer = Closer.create();
        try {
            final FileOutputStream fos = closer.register(new FileOutputStream(file));
            final BufferedOutputStream bos = closer.register(new BufferedOutputStream(fos));
            this.saveContent(bos);
        }
        finally {
            closer.close();
        }
        return this;
    }
    
    public HttpRequest saveContent(final OutputStream out) throws IOException, InterruptedException {
        try {
            final String field = this.conn.getHeaderField("Content-Length");
            if (field != null) {
                final long len = Long.parseLong(field);
                if (len >= 0L) {
                    this.contentLength = len;
                }
            }
        }
        catch (final NumberFormatException ex) {}
        try {
            final BufferedInputStream bis = new BufferedInputStream(this.inputStream);
            final byte[] data = new byte[8192];
            int len2 = 0;
            while ((len2 = bis.read(data, 0, 8192)) >= 0) {
                out.write(data, 0, len2);
                this.readBytes += len2;
            }
        }
        finally {
            this.close();
        }
        return this;
    }
    
    @Override
    public void close() {
        if (this.conn != null) {
            this.conn.disconnect();
        }
    }
    
    public static HttpRequest get(final URL url) {
        return request("GET", url);
    }
    
    public static HttpRequest post(final URL url) {
        return request("POST", url);
    }
    
    public static HttpRequest request(final String method, final URL url) {
        return new HttpRequest(method, url);
    }
    
    public static URL url(final String url) {
        try {
            return new URL(url);
        }
        catch (final MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static URL reformat(final URL existing) {
        try {
            URL url = new URL(existing.toString());
            final URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
            url = uri.toURL();
            return url;
        }
        catch (final MalformedURLException | URISyntaxException e) {
            return existing;
        }
    }
    
    public static final class Form
    {
        private static final Joiner.MapJoiner URL_ENCODER;
        private static final Joiner CRLF_JOINER;
        public final Map<String, String> elements;
        private final String formDataSeparator;
        
        private Form() {
            this.elements = new LinkedHashMap<String, String>();
            this.formDataSeparator = "EngineHubFormData" + ThreadLocalRandom.current().nextInt(10000, 99999);
        }
        
        public Form add(final String key, final String value) {
            this.elements.put(key, value);
            return this;
        }
        
        public String getFormDataSeparator() {
            return this.formDataSeparator;
        }
        
        public String toFormDataString() {
            final String separatorWithDashes = "--" + this.formDataSeparator;
            final StringBuilder builder = new StringBuilder();
            for (Map.Entry<String, String> element : this.elements.entrySet()) {
                Form.CRLF_JOINER.appendTo(builder, (Object)separatorWithDashes, "Content-Disposition: form-data; name=\"" + (String)element.getKey(), new Object[] { "", element.getValue(), "" });
            }
            builder.append(separatorWithDashes).append("--");
            return builder.toString();
        }
        
        public String toUrlEncodedString() {
            return Form.URL_ENCODER.join((Iterator)this.elements.entrySet().stream().map(e -> Maps.immutableEntry((Object)UrlEscapers.urlFormParameterEscaper().escape((String)e.getKey()), (Object)UrlEscapers.urlFormParameterEscaper().escape((String)e.getValue()))).iterator());
        }
        
        public static Form create() {
            return new Form();
        }
        
        static {
            URL_ENCODER = Joiner.on('&').withKeyValueSeparator('=');
            CRLF_JOINER = Joiner.on("\r\n");
        }
    }
    
    public class BufferedResponse
    {
        private final byte[] data;
        
        private BufferedResponse(final byte[] data) {
            this.data = data;
        }
        
        public byte[] asBytes() {
            return this.data;
        }
        
        public String asString(final String encoding) throws IOException {
            return new String(this.data, encoding);
        }
        
        public BufferedResponse saveContent(final File file) throws IOException, InterruptedException {
            final Closer closer = Closer.create();
            file.getParentFile().mkdirs();
            try {
                final FileOutputStream fos = closer.register(new FileOutputStream(file));
                final BufferedOutputStream bos = closer.register(new BufferedOutputStream(fos));
                this.saveContent(bos);
            }
            finally {
                closer.close();
            }
            return this;
        }
        
        public BufferedResponse saveContent(final OutputStream out) throws IOException, InterruptedException {
            out.write(this.data);
            return this;
        }
    }
}

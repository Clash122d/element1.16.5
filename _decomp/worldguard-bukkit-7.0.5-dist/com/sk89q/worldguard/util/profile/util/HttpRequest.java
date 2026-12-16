// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.net.URISyntaxException;
import java.net.URI;
import java.net.MalformedURLException;
import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.io.DataOutputStream;
import java.io.IOException;
import org.json.simple.JSONValue;
import java.util.HashMap;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.logging.Logger;
import java.io.Closeable;

public class HttpRequest implements Closeable
{
    private static final Logger log;
    private static final int READ_TIMEOUT = 600000;
    private static final int READ_BUFFER_SIZE = 8192;
    private final Map<String, String> headers;
    private final String method;
    private final URL url;
    private String contentType;
    private byte[] body;
    private HttpURLConnection conn;
    private InputStream inputStream;
    
    private HttpRequest(final String method, final URL url) {
        this.headers = new HashMap<String, String>();
        this.method = method;
        this.url = url;
    }
    
    public HttpRequest bodyJson(final Object object) throws IOException {
        this.contentType = "application/json";
        this.body = JSONValue.toJSONString(object).getBytes();
        return this;
    }
    
    public HttpRequest bodyForm(final Form form) {
        this.contentType = "application/x-www-form-urlencoded";
        this.body = form.toString().getBytes();
        return this;
    }
    
    public HttpRequest header(final String key, final String value) {
        this.headers.put(key, value);
        return this;
    }
    
    public HttpRequest execute() throws IOException {
        boolean successful = false;
        try {
            if (this.conn != null) {
                throw new IllegalArgumentException("Connection already executed");
            }
            this.conn = (HttpURLConnection)reformat(this.url).openConnection();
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
            this.conn.setReadTimeout(600000);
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
            int b;
            while ((b = this.inputStream.read()) != -1) {
                checkInterrupted();
                bos.write(b);
            }
            return new BufferedResponse(bos.toByteArray());
        }
        finally {
            this.close();
        }
    }
    
    public HttpRequest saveContent(final File file) throws IOException, InterruptedException {
        FileOutputStream fos = null;
        BufferedOutputStream bos = null;
        try {
            fos = new FileOutputStream(file);
            bos = new BufferedOutputStream(fos);
            this.saveContent(bos);
        }
        finally {
            closeQuietly(bos);
            closeQuietly(fos);
        }
        return this;
    }
    
    public HttpRequest saveContent(final OutputStream out) throws IOException, InterruptedException {
        try {
            final BufferedInputStream bis = new BufferedInputStream(this.inputStream);
            final byte[] data = new byte[8192];
            int len;
            while ((len = bis.read(data, 0, 8192)) >= 0) {
                out.write(data, 0, len);
                checkInterrupted();
            }
        }
        finally {
            this.close();
        }
        return this;
    }
    
    @Override
    public void close() throws IOException {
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
        catch (final MalformedURLException e) {
            return existing;
        }
        catch (final URISyntaxException e2) {
            return existing;
        }
    }
    
    private static void checkInterrupted() throws InterruptedException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedException();
        }
    }
    
    private static void closeQuietly(final Closeable closeable) {
        try {
            closeable.close();
        }
        catch (final IOException ex) {}
    }
    
    static {
        log = Logger.getLogger(HttpRequest.class.getCanonicalName());
    }
    
    public static final class Form
    {
        public final List<String> elements;
        
        private Form() {
            this.elements = new ArrayList<String>();
        }
        
        public Form add(final String key, final String value) {
            try {
                this.elements.add(URLEncoder.encode(key, "UTF-8") + "=" + URLEncoder.encode(value, "UTF-8"));
                return this;
            }
            catch (final UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (final String element : this.elements) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append("&");
                }
                builder.append(element);
            }
            return builder.toString();
        }
        
        public static Form form() {
            return new Form();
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
        
        public Object asJson() throws IOException {
            return JSONValue.parse(this.asString("UTF-8"));
        }
        
        public BufferedResponse saveContent(final File file) throws IOException, InterruptedException {
            FileOutputStream fos = null;
            BufferedOutputStream bos = null;
            file.getParentFile().mkdirs();
            try {
                fos = new FileOutputStream(file);
                bos = new BufferedOutputStream(fos);
                this.saveContent(bos);
            }
            finally {
                closeQuietly(bos);
                closeQuietly(fos);
            }
            return this;
        }
        
        public BufferedResponse saveContent(final OutputStream out) throws IOException, InterruptedException {
            out.write(this.data);
            return this;
        }
    }
}

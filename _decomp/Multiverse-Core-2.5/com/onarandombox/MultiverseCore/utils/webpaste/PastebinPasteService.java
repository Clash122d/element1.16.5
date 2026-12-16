// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils.webpaste;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.net.MalformedURLException;
import java.net.URL;

public class PastebinPasteService implements PasteService
{
    private boolean isPrivate;
    
    public PastebinPasteService(final boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
    
    @Override
    public URL getPostURL() {
        try {
            return new URL("http://pastebin.com/api/api_post.php");
        }
        catch (final MalformedURLException e) {
            return null;
        }
    }
    
    @Override
    public String encodeData(final String data) {
        try {
            String encData = String.valueOf(URLEncoder.encode("api_dev_key", "UTF-8")) + "=" + URLEncoder.encode("d61d68d31e8e0392b59b50b277411c71", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("api_option", "UTF-8") + "=" + URLEncoder.encode("paste", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("api_paste_code", "UTF-8") + "=" + URLEncoder.encode(data, "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("api_paste_private", "UTF-8") + "=" + URLEncoder.encode(this.isPrivate ? "1" : "0", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("api_paste_format", "UTF-8") + "=" + URLEncoder.encode("yaml", "UTF-8");
            return encData;
        }
        catch (final UnsupportedEncodingException e) {
            return "";
        }
    }
    
    @Override
    public String encodeData(final Map<String, String> data) {
        return null;
    }
    
    @Override
    public String postData(final String encodedData, final URL url) throws PasteFailedException {
        OutputStreamWriter wr = null;
        BufferedReader rd = null;
        try {
            final URLConnection conn = url.openConnection();
            conn.setDoOutput(true);
            wr = new OutputStreamWriter(conn.getOutputStream());
            wr.write(encodedData);
            wr.flush();
            rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String pastebinUrl = "";
            String line;
            while ((line = rd.readLine()) != null) {
                pastebinUrl = line;
            }
            return pastebinUrl;
        }
        catch (final Exception e) {
            throw new PasteFailedException(e);
        }
        finally {
            if (wr != null) {
                try {
                    wr.close();
                }
                catch (final IOException ex) {}
            }
            if (rd != null) {
                try {
                    rd.close();
                }
                catch (final IOException ex2) {}
            }
        }
    }
    
    @Override
    public boolean supportsMultiFile() {
        return false;
    }
}

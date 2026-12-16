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
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import java.util.Map;
import java.util.HashMap;

public class GithubPasteService implements PasteService
{
    private final boolean isPrivate;
    
    public GithubPasteService(final boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
    
    @Override
    public String encodeData(final String data) {
        final Map<String, String> mapData = new HashMap<String, String>();
        mapData.put("multiverse.txt", data);
        return this.encodeData(mapData);
    }
    
    @Override
    public String encodeData(final Map<String, String> files) {
        final JSONObject root = new JSONObject();
        String result = "";
        try {
            root.put("description", "Multiverse-Core Debug Info");
            root.put("public", !this.isPrivate);
            final JSONObject fileList = new JSONObject();
            for (final Map.Entry<String, String> entry : files.entrySet()) {
                final JSONObject fileObject = new JSONObject();
                fileObject.put("content", entry.getValue());
                fileList.put(entry.getKey(), fileObject);
            }
            root.put("files", fileList);
            result = root.toString();
        }
        catch (final JSONException e) {
            e.printStackTrace();
        }
        return result;
    }
    
    @Override
    public URL getPostURL() {
        try {
            return new URL("https://api.github.com/gists");
        }
        catch (final MalformedURLException e) {
            return null;
        }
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
            final String pastieUrl = "";
            final StringBuilder responseString = new StringBuilder();
            String line;
            while ((line = rd.readLine()) != null) {
                responseString.append(line);
            }
            final JSONObject response = new JSONObject(responseString.toString());
            return response.get("html_url").toString();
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
        return true;
    }
}

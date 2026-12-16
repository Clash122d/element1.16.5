// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils.webpaste;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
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

public class PastiePasteService implements PasteService
{
    private boolean isPrivate;
    
    public PastiePasteService(final boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
    
    @Override
    public URL getPostURL() {
        try {
            return new URL("http://pastie.org/pastes");
        }
        catch (final MalformedURLException e) {
            return null;
        }
    }
    
    @Override
    public String encodeData(final String data) {
        try {
            String encData = String.valueOf(URLEncoder.encode("paste[authorization]", "UTF-8")) + "=" + URLEncoder.encode("burger", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("paste[restricted]", "UTF-8") + "=" + URLEncoder.encode(this.isPrivate ? "1" : "0", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("paste[parser_id]", "UTF-8") + "=" + URLEncoder.encode("6", "UTF-8");
            encData = String.valueOf(encData) + "&" + URLEncoder.encode("paste[body]", "UTF-8") + "=" + URLEncoder.encode(data, "UTF-8");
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
            String pastieUrl = "";
            final Pattern pastiePattern = this.getURLMatchingPattern();
            String line;
            while ((line = rd.readLine()) != null) {
                final Matcher m = pastiePattern.matcher(line);
                if (m.matches()) {
                    final String pastieID = m.group(1);
                    pastieUrl = this.formatURL(pastieID);
                }
            }
            return pastieUrl;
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
    
    private Pattern getURLMatchingPattern() {
        if (this.isPrivate) {
            return Pattern.compile(".*http://pastie.org/.*key=([0-9a-z]+).*");
        }
        return Pattern.compile(".*http://pastie.org/([0-9]+).*");
    }
    
    private String formatURL(final String pastieID) {
        return "http://pastie.org/" + (this.isPrivate ? "private/" : "") + pastieID;
    }
}

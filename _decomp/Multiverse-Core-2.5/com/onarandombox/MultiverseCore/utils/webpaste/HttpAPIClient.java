// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils.webpaste;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public abstract class HttpAPIClient
{
    protected final String urlFormat;
    
    public HttpAPIClient(final String urlFormat) {
        this.urlFormat = urlFormat;
    }
    
    protected final String exec(final Object... args) throws IOException {
        final URLConnection conn = new URL(String.format(this.urlFormat, args)).openConnection();
        conn.connect();
        final StringBuilder ret = new StringBuilder();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            while (!reader.ready()) {}
            while (reader.ready()) {
                ret.append(reader.readLine()).append('\n');
            }
        }
        finally {
            if (reader != null) {
                try {
                    reader.close();
                }
                catch (final IOException ex) {}
            }
        }
        if (reader != null) {
            try {
                reader.close();
            }
            catch (final IOException ex2) {}
        }
        return ret.toString();
    }
}

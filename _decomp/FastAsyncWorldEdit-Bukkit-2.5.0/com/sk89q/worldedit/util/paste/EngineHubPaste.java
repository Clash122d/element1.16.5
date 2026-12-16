// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.paste;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import com.google.gson.reflect.TypeToken;
import com.sk89q.worldedit.util.net.HttpRequest;
import java.net.URL;
import java.util.concurrent.Callable;
import com.google.gson.Gson;

public class EngineHubPaste implements Paster
{
    private static final Gson GSON;
    
    @Override
    public Callable<URL> paste(final String content) {
        return new PasteTask(content);
    }
    
    static {
        GSON = new Gson();
    }
    
    private static final class PasteTask implements Callable<URL>
    {
        private final String content;
        
        private PasteTask(final String content) {
            this.content = content;
        }
        
        @Override
        public URL call() throws IOException, InterruptedException {
            final URL initialUrl = HttpRequest.url("https://paste.enginehub.org/signed_paste");
            final SignedPasteResponse response = (SignedPasteResponse)EngineHubPaste.GSON.fromJson(HttpRequest.get(initialUrl).execute().expectResponseCode(200).returnContent().asString("UTF-8"), TypeToken.get((Class)SignedPasteResponse.class).getType());
            final HttpRequest.Form form = HttpRequest.Form.create();
            for (final Map.Entry<String, String> entry : response.uploadFields.entrySet()) {
                form.add(entry.getKey(), entry.getValue());
            }
            form.add("file", this.content);
            final URL url = HttpRequest.url(response.uploadUrl);
            HttpRequest.post(url).bodyMultipartForm(form).execute().expectResponseCode(200, 204);
            return new URL(response.viewUrl);
        }
    }
    
    private static final class SignedPasteResponse
    {
        String viewUrl;
        String uploadUrl;
        Map<String, String> uploadFields;
    }
}

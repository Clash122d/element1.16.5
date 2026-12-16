// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skilltreecreator;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.Map;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.io.IOException;
import java.util.HashMap;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.IHTTPSession;
import de.Keyle.MyPet.util.gson.GsonBuilder;
import de.Keyle.MyPet.util.gson.Gson;
import java.io.File;

public class ApiHandler
{
    private File skilltreeDir;
    Gson gson;
    
    public ApiHandler(final File skilltreeDir) {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.skilltreeDir = skilltreeDir;
    }
    
    public Response handle(final IHTTPSession session) {
        final String uri = session.getUri();
        switch (session.getMethod()) {
            case GET: {
                if (uri.equals("/api/skilltrees")) {
                    final JsonArray jsonSkilltrees = new JsonArray();
                    final File[] jsonFiles = this.skilltreeDir.listFiles(pathname -> pathname.getAbsolutePath().endsWith(".st.json"));
                    if (jsonFiles != null) {
                        for (final File jsonFile : jsonFiles) {
                            final JsonObject jsonSkilltree = this.loadJsonObject(jsonFile);
                            if (jsonSkilltree != null) {
                                jsonSkilltrees.add(jsonSkilltree);
                            }
                        }
                    }
                    return WebServer.newFixedJsonResponse(this.gson.toJson(jsonSkilltrees));
                }
                break;
            }
            case POST: {
                if (uri.equals("/api/skilltrees/save")) {
                    try {
                        final Map<String, String> bodyMap = new HashMap<String, String>();
                        session.parseBody(bodyMap);
                        final JsonArray jsonArray = this.loadJsonArray(bodyMap.get("postData"));
                        if (jsonArray != null) {
                            final File[] jsonFiles2 = this.skilltreeDir.listFiles(pathname -> pathname.getAbsolutePath().endsWith(".st.json"));
                            if (jsonFiles2 != null) {
                                for (final File jsonFile2 : jsonFiles2) {
                                    jsonFile2.delete();
                                }
                            }
                            final JsonObject jsonSkilltree;
                            jsonArray.forEach(jsonSkilltree -> {
                                final String filename = jsonSkilltree.getAsJsonObject().get("ID").getAsString() + ".st.json";
                                this.saveJsonObject(new File(this.skilltreeDir, filename), jsonSkilltree.getAsJsonObject());
                                return;
                            });
                        }
                        return WebServer.newFixedJsonResponse("{\"message\":\"DONE\"}");
                    }
                    catch (final IOException | NanoHTTPD.ResponseException e) {
                        e.printStackTrace();
                    }
                    break;
                }
                break;
            }
        }
        return WebServer.NOT_FOUND;
    }
    
    public JsonArray loadJsonArray(final File jsonFile) {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(jsonFile), StandardCharsets.UTF_8))) {
            return this.gson.fromJson(reader, JsonArray.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public JsonArray loadJsonArray(final String jsonString) {
        try {
            return this.gson.fromJson(jsonString, JsonArray.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public JsonObject loadJsonObject(final File jsonFile) {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(jsonFile), StandardCharsets.UTF_8))) {
            return this.gson.fromJson(reader, JsonObject.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void saveJsonObject(final File jsonFile, final JsonObject jsonObject) {
        final String prettyJsonString = this.gson.toJson(jsonObject).replace("\\u003c", "<").replace("\\u003e", ">");
        try {
            final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(jsonFile), StandardCharsets.UTF_8));
            writer.write(prettyJsonString);
            writer.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
}

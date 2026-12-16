// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration;

import java.io.IOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.GsonBuilder;
import de.Keyle.MyPet.util.gson.JsonParseException;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.util.gson.Gson;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import de.Keyle.MyPet.util.gson.JsonObject;
import java.io.File;

public class ConfigurationJSON
{
    public File jsonFile;
    private JsonObject config;
    
    public ConfigurationJSON(final String path) {
        this(new File(path));
    }
    
    public ConfigurationJSON(final File file) {
        this.jsonFile = file;
    }
    
    public JsonObject getJsonObject() {
        if (this.config == null) {
            this.config = new JsonObject();
        }
        return this.config;
    }
    
    public boolean load() {
        this.config = new JsonObject();
        try (final BufferedReader reader = new BufferedReader(new FileReader(this.jsonFile))) {
            final Gson gson = new Gson();
            this.config = gson.fromJson(reader, JsonObject.class);
        }
        catch (final JsonParseException e) {
            MyPetApi.getLogger().warning("Could not parse/load " + this.jsonFile.getName());
            return false;
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            return false;
        }
        return true;
    }
    
    public boolean save() {
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        final String prettyJsonString = gson.toJson(this.config);
        try {
            final BufferedWriter writer = new BufferedWriter(new FileWriter(this.jsonFile));
            writer.write(prettyJsonString);
            writer.close();
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public void clearConfig() {
        this.config = new JsonObject();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.config;

import java.io.FileWriter;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.io.IOException;
import java.io.FileReader;
import com.google.gson.Gson;
import java.io.File;

public class ConfigManager
{
    public static Object getConfig(final String path, final Class<?> configClass) {
        final File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        final Gson gson = new Gson();
        try (final Reader reader = new FileReader(path)) {
            return gson.fromJson(reader, (Class)configClass);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void createNewConfig(final String path, final Object defaultConfig) {
        final File file = new File(path);
        if (!file.exists()) {
            new File(file.getParent()).mkdir();
            try {
                file.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        if (defaultConfig != null) {
            final Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try (final FileWriter writer = new FileWriter(file)) {
                gson.toJson(defaultConfig, (Appendable)writer);
            }
            catch (final IOException | StackOverflowError e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void saveConfig(final String path, final Object config) {
        final File file = new File(path);
        if (!file.exists()) {
            createNewConfig(path, config);
        }
        else if (config != null) {
            final Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try (final FileWriter writer = new FileWriter(file)) {
                gson.toJson(config, (Appendable)writer);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
}

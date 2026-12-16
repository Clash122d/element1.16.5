// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter.comp;

import org.bukkit.configuration.ConfigurationSection;
import java.util.function.Function;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import me.yic.xconomy.XConomy;
import java.io.Reader;
import java.io.InputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import me.yic.xconomy.adapter.iConfig;

public class CConfig implements iConfig
{
    private final FileConfiguration fc;
    
    public CConfig(final FileConfiguration fc) {
        this.fc = fc;
    }
    
    public CConfig(final File f) {
        this.fc = (FileConfiguration)YamlConfiguration.loadConfiguration(f);
    }
    
    public CConfig(final URL url) {
        FileConfiguration pfc = null;
        HttpURLConnection conn = null;
        InputStream is = null;
        Reader br = null;
        final StringBuilder uuid = new StringBuilder();
        try {
            conn = (HttpURLConnection)url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);
            conn.setRequestProperty("Accept", "application/json");
            conn.connect();
            if (200 != conn.getResponseCode()) {
                throw new Exception("ResponseCode is an error code:" + conn.getResponseCode());
            }
            is = conn.getInputStream();
            br = new InputStreamReader(is, StandardCharsets.UTF_8);
            pfc = (FileConfiguration)YamlConfiguration.loadConfiguration(br);
        }
        catch (final Exception ex) {
            try {
                if (br != null) {
                    br.close();
                }
                if (is != null) {
                    is.close();
                }
                if (conn != null) {
                    conn.disconnect();
                }
            }
            catch (final IOException ioe) {
                ioe.printStackTrace();
            }
        }
        finally {
            try {
                if (br != null) {
                    br.close();
                }
                if (is != null) {
                    is.close();
                }
                if (conn != null) {
                    conn.disconnect();
                }
            }
            catch (final IOException ioe2) {
                ioe2.printStackTrace();
            }
        }
        this.fc = pfc;
    }
    
    public CConfig(final String path, final String subpath) {
        FileConfiguration pfc = null;
        final String jarPath = "jar:file:" + XConomy.getInstance().getClass().getProtectionDomain().getCodeSource().getLocation().getFile();
        Reader reader = null;
        InputStream is = null;
        try {
            final URL url = new URL(jarPath + "!" + path + subpath);
            is = url.openStream();
            reader = new InputStreamReader(is, StandardCharsets.UTF_8);
        }
        catch (final IOException e) {
            try {
                final URL url2 = new URL(jarPath + "!" + path + "/english.yml");
                is = url2.openStream();
                reader = new InputStreamReader(is, StandardCharsets.UTF_8);
            }
            catch (final IOException ioException) {
                XConomy.getInstance().getLogger().warning("System languages file read error");
                ioException.printStackTrace();
            }
        }
        if (reader == null) {
            XConomy.getInstance().getLogger().warning("System languages file read error");
            this.fc = pfc;
            return;
        }
        pfc = (FileConfiguration)YamlConfiguration.loadConfiguration(reader);
        try {
            is.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        this.fc = pfc;
    }
    
    @Override
    public FileConfiguration getConfig() {
        return this.fc;
    }
    
    @Override
    public boolean contains(final String path) {
        return this.fc.contains(path);
    }
    
    @Override
    public void createSection(final String path) {
        this.fc.createSection(path);
    }
    
    @Override
    public void set(final String path, final Object value) {
        this.fc.set(path, value);
    }
    
    @Override
    public void save(final File f) throws IOException {
        this.fc.save(f);
    }
    
    @Override
    public String getString(final String path) {
        return this.fc.getString(path);
    }
    
    @Override
    public Integer getInt(final String path) {
        return this.fc.getInt(path);
    }
    
    @Override
    public boolean getBoolean(final String path) {
        return this.fc.getBoolean(path);
    }
    
    @Override
    public double getDouble(final String path) {
        return this.fc.getDouble(path);
    }
    
    @Override
    public long getLong(final String path) {
        return this.fc.getLong(path);
    }
    
    @Override
    public List<String> getStringList(final String path) {
        return this.fc.getStringList(path);
    }
    
    @Override
    public LinkedHashMap<BigDecimal, String> getConfigurationSectionSort(final String path) {
        final LinkedHashMap<BigDecimal, String> ks = new LinkedHashMap<BigDecimal, String>();
        try {
            final ConfigurationSection section = this.fc.getConfigurationSection(path);
            section.getKeys(false).stream().map(BigDecimal::new).sorted().forEach(key -> ks.put(key, this.getString(path + "." + key)));
        }
        catch (final Exception e) {
            return null;
        }
        return ks;
    }
}

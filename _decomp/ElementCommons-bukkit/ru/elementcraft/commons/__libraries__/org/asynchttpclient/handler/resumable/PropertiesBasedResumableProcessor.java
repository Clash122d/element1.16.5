// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler.resumable;

import org.slf4j.LoggerFactory;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.slf4j.Logger;

public class PropertiesBasedResumableProcessor implements ResumableAsyncHandler.ResumableProcessor
{
    private static final Logger log;
    private static final File TMP;
    private static final String storeName = "ResumableAsyncHandler.properties";
    private final ConcurrentHashMap<String, Long> properties;
    
    public PropertiesBasedResumableProcessor() {
        this.properties = new ConcurrentHashMap<String, Long>();
    }
    
    private static String append(final Map.Entry<String, Long> e) {
        return e.getKey() + '=' + e.getValue() + '\n';
    }
    
    @Override
    public void put(final String url, final long transferredBytes) {
        this.properties.put(url, transferredBytes);
    }
    
    @Override
    public void remove(final String uri) {
        if (uri != null) {
            this.properties.remove(uri);
        }
    }
    
    @Override
    public void save(final Map<String, Long> map) {
        PropertiesBasedResumableProcessor.log.debug("Saving current download state {}", (Object)this.properties.toString());
        OutputStream os = null;
        try {
            if (!PropertiesBasedResumableProcessor.TMP.exists() && !PropertiesBasedResumableProcessor.TMP.mkdirs()) {
                throw new IllegalStateException("Unable to create directory: " + PropertiesBasedResumableProcessor.TMP.getAbsolutePath());
            }
            final File f = new File(PropertiesBasedResumableProcessor.TMP, "ResumableAsyncHandler.properties");
            if (!f.exists() && !f.createNewFile()) {
                throw new IllegalStateException("Unable to create temp file: " + f.getAbsolutePath());
            }
            if (!f.canWrite()) {
                throw new IllegalStateException();
            }
            os = Files.newOutputStream(f.toPath(), new OpenOption[0]);
            for (final Map.Entry<String, Long> e : this.properties.entrySet()) {
                os.write(append(e).getBytes(StandardCharsets.UTF_8));
            }
            os.flush();
        }
        catch (final Throwable e2) {
            PropertiesBasedResumableProcessor.log.warn(e2.getMessage(), e2);
        }
        finally {
            MiscUtils.closeSilently(os);
        }
    }
    
    @Override
    public Map<String, Long> load() {
        Scanner scan = null;
        try {
            scan = new Scanner(new File(PropertiesBasedResumableProcessor.TMP, "ResumableAsyncHandler.properties"), StandardCharsets.UTF_8.name());
            scan.useDelimiter("[=\n]");
            while (scan.hasNext()) {
                final String key = scan.next().trim();
                final String value = scan.next().trim();
                this.properties.put(key, Long.valueOf(value));
            }
            PropertiesBasedResumableProcessor.log.debug("Loading previous download state {}", (Object)this.properties.toString());
        }
        catch (final FileNotFoundException ex) {
            PropertiesBasedResumableProcessor.log.debug("Missing {}", (Object)"ResumableAsyncHandler.properties");
        }
        catch (final Throwable ex2) {
            PropertiesBasedResumableProcessor.log.warn(ex2.getMessage(), ex2);
        }
        finally {
            if (scan != null) {
                scan.close();
            }
        }
        return this.properties;
    }
    
    static {
        log = LoggerFactory.getLogger((Class)PropertiesBasedResumableProcessor.class);
        TMP = new File(System.getProperty("java.io.tmpdir"), "ahc");
    }
}

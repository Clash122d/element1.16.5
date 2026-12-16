// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import com.sekwah.advancedportals.shadowed.snakeyaml.inspector.TagInspector;
import com.sekwah.advancedportals.shadowed.snakeyaml.representer.Representer;
import com.sekwah.advancedportals.shadowed.snakeyaml.constructor.BaseConstructor;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.Tag;
import com.sekwah.advancedportals.shadowed.snakeyaml.DumperOptions;
import com.sekwah.advancedportals.shadowed.snakeyaml.LoaderOptions;
import com.sekwah.advancedportals.shadowed.snakeyaml.Yaml;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import java.io.File;

public class DataStorage
{
    private final File dataFolder;
    @Inject
    private AdvancedPortalsCore portalsCore;
    @Inject
    private InfoLogger infoLogger;
    
    public DataStorage(final File dataStorageLoc) {
        this.dataFolder = dataStorageLoc;
    }
    
    private Yaml getYaml(final Class<?> clazz) {
        final LoaderOptions loaderOptions = new LoaderOptions();
        final TagInspector tagInspector = tag -> tag.getClassName().equals(clazz.getName());
        loaderOptions.setTagInspector(tagInspector);
        final DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        final ReflectiveRepresenter representer = new ReflectiveRepresenter(options);
        representer.addClassTag(clazz, Tag.MAP);
        representer.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        final ReflectiveConstructor constructor = new ReflectiveConstructor((Class<T>)clazz, loaderOptions);
        AdvancedPortalsCore.getInstance().getModule().getInjector().injectMembers(constructor);
        return new Yaml(constructor, representer);
    }
    
    public boolean copyDefaultFile(final String fileLoc) {
        return this.copyDefaultFile(fileLoc, true);
    }
    
    public void copyDefaultFiles(final boolean override, final String... fileLocs) {
        for (final String fileLoc : fileLocs) {
            this.copyDefaultFile(fileLoc, override);
        }
    }
    
    public <T> T loadFile(final Class<T> dataHolder, final String location) {
        final InputStream yamlResource = this.loadResource(location);
        if (yamlResource == null) {
            try {
                return dataHolder.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e.printStackTrace();
                return null;
            }
        }
        final Yaml yaml = this.getYaml(dataHolder);
        try (final BufferedReader bufReader = new BufferedReader(new InputStreamReader(yamlResource))) {
            return yaml.loadAs((Reader)bufReader, (Class<? super T>)dataHolder);
        }
        catch (final Exception e2) {
            this.infoLogger.warning("Failed to load file: " + location);
            this.infoLogger.error(e2);
            return null;
        }
    }
    
    public boolean storeFile(final Object dataHolder, final String location) {
        final Yaml yaml = this.getYaml(dataHolder.getClass());
        final File outFile = new File(this.dataFolder, location);
        if (!outFile.getParentFile().exists() && !outFile.getParentFile().mkdirs()) {
            this.infoLogger.warning("Failed to create folder for file: " + location);
        }
        final String yamlFile = yaml.dump(dataHolder);
        try (final FileWriter fileWriter = new FileWriter(outFile)) {
            fileWriter.write(yamlFile);
            return true;
        }
        catch (final IOException e) {
            this.infoLogger.error(e);
            return false;
        }
    }
    
    public boolean copyDefaultFile(final String fileLoc, final boolean overwrite) {
        return this.copyDefaultFile(fileLoc, fileLoc, overwrite);
    }
    
    public boolean copyDefaultFile(final String sourceLoc, final String fileLoc, final boolean overwrite) {
        final File outFile = new File(this.dataFolder, fileLoc);
        if (!outFile.exists()) {
            outFile.getParentFile().mkdirs();
        }
        if (outFile.exists()) {
            if (!overwrite) {
                return true;
            }
        }
        try {
            final InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(sourceLoc);
            if (inputStream == null) {
                return false;
            }
            this.writeToFile(inputStream, outFile);
        }
        catch (final NullPointerException e) {
            e.printStackTrace();
            this.infoLogger.warning("Could not load " + sourceLoc + ". The file doesnot exist or there has been an error reading the file.");
            return false;
        }
        catch (final FileNotFoundException e2) {
            e2.printStackTrace();
            this.infoLogger.warning("Could not create " + sourceLoc);
        }
        catch (final IOException e3) {
            e3.printStackTrace();
            this.infoLogger.warning("File error reading " + sourceLoc);
        }
        return true;
    }
    
    public InputStream loadResource(final String location) {
        final File inFile = new File(this.dataFolder, location);
        if (inFile.exists() && !inFile.isDirectory()) {
            try {
                return new FileInputStream(inFile);
            }
            catch (final FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }
        try {
            this.copyDefaultFile(location, false);
            return this.getClass().getClassLoader().getResourceAsStream(location);
        }
        catch (final NullPointerException e2) {
            e2.printStackTrace();
            this.infoLogger.warning("Could not load " + location + ". The file doesnot exist or there has been an error reading the file.");
            return null;
        }
    }
    
    public void writeResource(final InputStream inputStream, final String location) {
        final File outFile = new File(this.dataFolder, location);
        try {
            this.writeToFile(inputStream, outFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void writeToFile(final InputStream inputStream, final File outFile) throws IOException {
        try (final FileOutputStream outStream = new FileOutputStream(outFile)) {
            final byte[] buf = new byte[1024];
            int len;
            while ((len = inputStream.read(buf)) > 0) {
                outStream.write(buf, 0, len);
            }
        }
        inputStream.close();
    }
    
    public boolean fileExists(final String name) {
        return new File(this.dataFolder, name).exists();
    }
    
    public List<String> listAllFiles(final String fileLocation, final boolean trimExtension) {
        return this.listAllFiles(fileLocation, trimExtension, null);
    }
    
    public List<String> listAllFiles(final String fileLocation, final boolean trimExtension, final String extension) {
        final File directory = new File(this.dataFolder, fileLocation);
        final List<String> list = new ArrayList<String>();
        if (directory.exists() && directory.isDirectory()) {
            final File[] files = directory.listFiles();
            if (files != null) {
                final File[] array = files;
                for (int length = array.length, j = 0; j < length; ++j) {
                    final File file = array[j];
                    if (file.isFile()) {
                        String fileName = file.getName();
                        final boolean extensionMatches = extension == null || fileName.endsWith("." + extension);
                        if (extensionMatches) {
                            if (trimExtension) {
                                final int i = fileName.lastIndexOf(46);
                                if (i > 0) {
                                    fileName = fileName.substring(0, i);
                                }
                            }
                            list.add(fileName);
                        }
                    }
                }
            }
        }
        return list;
    }
    
    public boolean deleteFile(final String fileLocation) {
        try {
            Files.delete(Paths.get(this.dataFolder.getAbsolutePath(), fileLocation));
            return true;
        }
        catch (final IOException e) {
            this.infoLogger.error(e);
            return false;
        }
    }
}

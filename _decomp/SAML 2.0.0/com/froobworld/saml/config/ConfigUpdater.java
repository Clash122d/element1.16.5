// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.config;

import java.util.Iterator;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Collection;
import java.io.FileReader;
import java.io.IOException;
import com.froobworld.saml.Saml;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.io.InputStream;
import java.io.File;
import java.util.regex.Pattern;

public class ConfigUpdater
{
    private static final Pattern SECTION_HEADER_PATTERN;
    private static final String VERSION_PREFIX = "version: ";
    private static final String SECTION_BEGIN_PREFIX = "# section-begin: ";
    private static final String SECTION_END_PREFIX = "# section-end";
    
    public static boolean update(final File configFile, final InputStream patchInputStream, final int versionFrom) {
        final HashMap<String, List<String>> sectionedNewLines = new HashMap<String, List<String>>();
        final List<String> unsectionedNewLines = new ArrayList<String>();
        try (final BufferedReader patchReader = new BufferedReader(new InputStreamReader(patchInputStream))) {
            String currentSection = null;
            for (String nextLine = patchReader.readLine(); nextLine != null; nextLine = patchReader.readLine()) {
                if (ConfigUpdater.SECTION_HEADER_PATTERN.matcher(nextLine).matches()) {
                    currentSection = nextLine.replace("[", "").replace("]", "");
                }
                else if (currentSection != null) {
                    sectionedNewLines.putIfAbsent(currentSection, new ArrayList<String>());
                    sectionedNewLines.get(currentSection).add(nextLine);
                }
                else {
                    unsectionedNewLines.add(nextLine);
                }
            }
        }
        catch (final IOException e) {
            Saml.logger().severe("Failed to read config patch.");
            e.printStackTrace();
            return false;
        }
        final List<String> combinedLines = new ArrayList<String>();
        try (final BufferedReader configReader = new BufferedReader(new FileReader(configFile))) {
            String currentSection2 = null;
            for (String nextLine2 = configReader.readLine(); nextLine2 != null; nextLine2 = configReader.readLine()) {
                if (nextLine2.startsWith("version: ")) {
                    combinedLines.add("version: " + (versionFrom + 1));
                }
                else if (nextLine2.startsWith("# section-begin: ")) {
                    combinedLines.add(nextLine2);
                    currentSection2 = nextLine2.replace("# section-begin: ", "");
                }
                else if (nextLine2.startsWith("# section-end")) {
                    if (currentSection2 != null) {
                        if (sectionedNewLines.containsKey(currentSection2)) {
                            combinedLines.add("# begin-config-update: " + versionFrom + " -> " + (versionFrom + 1));
                            combinedLines.add("");
                            combinedLines.addAll(sectionedNewLines.get(currentSection2));
                            combinedLines.add("# end-config-update");
                            combinedLines.add("");
                            sectionedNewLines.remove(currentSection2);
                        }
                    }
                    else {
                        Saml.logger().warning("Reached section end marker without a current section.");
                    }
                    combinedLines.add("# section-end");
                }
                else {
                    combinedLines.add(nextLine2);
                }
            }
            if (!sectionedNewLines.isEmpty() || !unsectionedNewLines.isEmpty()) {
                combinedLines.add("");
                combinedLines.add("# begin-config-update: " + versionFrom + " -> " + (versionFrom + 1));
                combinedLines.add("");
                for (final List<String> newLines : sectionedNewLines.values()) {
                    combinedLines.addAll(newLines);
                }
                if (!unsectionedNewLines.isEmpty()) {
                    combinedLines.addAll(unsectionedNewLines);
                }
                combinedLines.add("# end-config-update");
            }
        }
        catch (final IOException e2) {
            Saml.logger().severe("Failed to read existing config file.");
            e2.printStackTrace();
            return false;
        }
        try (final PrintWriter writer = new PrintWriter(new FileWriter(configFile))) {
            for (final String line : combinedLines) {
                writer.println(line);
            }
        }
        catch (final IOException e2) {
            Saml.logger().severe("Failed to write patch to config file.");
            e2.printStackTrace();
            return false;
        }
        return true;
    }
    
    static {
        SECTION_HEADER_PATTERN = Pattern.compile("\\[[a-z_]+\\]");
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.logging;

import com.google.common.base.Strings;
import java.util.logging.Level;
import java.util.Iterator;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.List;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.security.CodeSource;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;

public class ClassSourceValidator
{
    private static final Logger log;
    private static final String separatorLine;
    private final Plugin plugin;
    @Nullable
    private final CodeSource expectedCodeSource;
    
    public ClassSourceValidator(final Plugin plugin) {
        Preconditions.checkNotNull((Object)plugin, (Object)"plugin");
        this.plugin = plugin;
        this.expectedCodeSource = plugin.getClass().getProtectionDomain().getCodeSource();
    }
    
    public Map<Class<?>, CodeSource> findMismatches(final List<Class<?>> classes) {
        Preconditions.checkNotNull((Object)classes, (Object)"classes");
        final Map<Class<?>, CodeSource> mismatches = Maps.newHashMap();
        if (this.expectedCodeSource != null) {
            for (final Class<?> testClass : classes) {
                final CodeSource testSource = testClass.getProtectionDomain().getCodeSource();
                if (!this.expectedCodeSource.equals(testSource)) {
                    mismatches.put(testClass, testSource);
                }
            }
        }
        return mismatches;
    }
    
    public void reportMismatches(final List<Class<?>> classes) {
        if (Boolean.getBoolean("worldguard.disable.class.validation")) {
            return;
        }
        final Map<Class<?>, CodeSource> mismatches = this.findMismatches(classes);
        if (!mismatches.isEmpty()) {
            final StringBuilder builder = new StringBuilder("\n");
            builder.append(ClassSourceValidator.separatorLine).append("\n");
            builder.append("** /!\\    SEVERE WARNING    /!\\\n");
            builder.append("** \n");
            builder.append("** A plugin developer has copied and pasted a portion of \n");
            builder.append("** ").append(this.plugin.getName()).append(" into their own plugin, so rather than using\n");
            builder.append("** the version of ").append(this.plugin.getName()).append(" that you downloaded, you\n");
            builder.append("** will be using a broken mix of old ").append(this.plugin.getName()).append(" (that came\n");
            builder.append("** with the plugin) and your downloaded version. THIS MAY\n");
            builder.append("** SEVERELY BREAK ").append(this.plugin.getName().toUpperCase()).append(" AND ALL OF ITS FEATURES.\n");
            builder.append("**\n");
            builder.append("** This may have happened because the developer is using\n");
            builder.append("** the ").append(this.plugin.getName()).append(" API and thinks that including\n");
            builder.append("** ").append(this.plugin.getName()).append(" is necessary. However, it is not!\n");
            builder.append("**\n");
            builder.append("** Here are some files that have been overridden:\n");
            builder.append("** \n");
            for (final Map.Entry<Class<?>, CodeSource> entry : mismatches.entrySet()) {
                final CodeSource codeSource = entry.getValue();
                final String url = (codeSource != null) ? codeSource.getLocation().toExternalForm() : "(unknown)";
                builder.append("** '").append(entry.getKey().getSimpleName()).append("' came from '").append(url).append("'\n");
            }
            builder.append("**\n");
            builder.append("** Please report this to the plugins' developers.\n");
            builder.append(ClassSourceValidator.separatorLine).append("\n");
            ClassSourceValidator.log.log(Level.SEVERE, builder.toString());
        }
    }
    
    static {
        log = Logger.getLogger(ClassSourceValidator.class.getCanonicalName());
        separatorLine = Strings.repeat("*", 46);
    }
}

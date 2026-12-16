// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.MappedField;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;
import java.nio.file.Path;

public class ConfigErrors
{
    public static final String readIOException = "I/O exception while reading file";
    public static final String createDefaultIOException = "I/O exception while creating default file";
    public static final String writeDataIOException = "I/O exception while writing data to file";
    public static final String invalidYamlSyntax = "invalid YAML syntax";
    public static final String valueIsMissing = "value is missing";
    public static final String valueNotList = "value is not a list";
    public static final String valueNotBoolean = "value is not a boolean";
    public static final String valueNotNumber = "value is not a number";
    public static final String valueNotString = "value is not a string";
    public static final String valueNotSection = "value is not a configuration section";
    
    public static String createParentFolderIOException(final Path rootDataFolder, final Path folder) {
        return "I/O exception while creating parent directory \"" + formatPath(rootDataFolder, folder) + "\"";
    }
    
    public static String mapperReflectionException(final TypeInfo<?> typeInfo) {
        return "reflection error on mapped type \"" + typeInfo + "\"";
    }
    
    public static String noEmptyConstructor(final TypeInfo<?> typeInfo) {
        return "mapped type \"" + typeInfo + "\" has no constructor without parameters";
    }
    
    public static String cannotCreateInstance(final TypeInfo<?> typeInfo) {
        return "couldn't create new instance of mapped type \"" + typeInfo + "\"";
    }
    
    public static String fieldReadError(final MappedField<?> mappedField) {
        return "error while reading field \"" + mappedField.getFieldName() + "\" in class \"" + mappedField.getDeclaringClass() + "\"";
    }
    
    public static String fieldWriteError(final MappedField<?> mappedField) {
        return "error while writing field \"" + mappedField.getFieldName() + "\" in class \"" + mappedField.getDeclaringClass() + "\"";
    }
    
    public static String conversionFailed(final MappedField<?> mappedField) {
        return "error while converting field \"" + mappedField.getFieldName() + "\" in class \"" + mappedField.getDeclaringClass() + "\"";
    }
    
    public static String formatPath(final Path rootDataFolder, final Path path) {
        if (path.startsWith(rootDataFolder)) {
            return path.subpath(rootDataFolder.getNameCount(), path.getNameCount()).toString();
        }
        return path.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Arrays;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Logger;

public final class InternalFlags
{
    private static final Logger logger;
    private static final IncludeStackTraceOption INCLUDE_STACK_TRACES;
    private static final CustomClassLoadingOption CUSTOM_CLASS_LOADING;
    private static final NullableProvidesOption NULLABLE_PROVIDES;
    private static final BytecodeGenOption BYTECODE_GEN_OPTION;
    private static final ColorizeOption COLORIZE_OPTION;
    
    public static IncludeStackTraceOption getIncludeStackTraceOption() {
        return InternalFlags.INCLUDE_STACK_TRACES;
    }
    
    public static CustomClassLoadingOption getCustomClassLoadingOption() {
        return InternalFlags.CUSTOM_CLASS_LOADING;
    }
    
    public static NullableProvidesOption getNullableProvidesOption() {
        return InternalFlags.NULLABLE_PROVIDES;
    }
    
    public static boolean isBytecodeGenEnabled() {
        return InternalFlags.BYTECODE_GEN_OPTION == BytecodeGenOption.ENABLED;
    }
    
    public static boolean enableColorizeErrorMessages() {
        return InternalFlags.COLORIZE_OPTION.enabled();
    }
    
    private static <T extends Enum<T>> T getSystemOption(final String name, final T defaultValue) {
        return getSystemOption(name, defaultValue, defaultValue);
    }
    
    private static <T extends Enum<T>> T getSystemOption(final String name, final T defaultValue, final T secureValue) {
        final Class<T> enumType = defaultValue.getDeclaringClass();
        String value = null;
        try {
            value = AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
                @Override
                public String run() {
                    return System.getProperty(name);
                }
            });
            return (value != null && value.length() > 0) ? Enum.valueOf(enumType, value) : defaultValue;
        }
        catch (final SecurityException e) {
            return secureValue;
        }
        catch (final IllegalArgumentException e2) {
            InternalFlags.logger.warning(value + " is not a valid flag value for " + name + ".  Values must be one of " + Arrays.asList((T[])enumType.getEnumConstants()));
            return defaultValue;
        }
    }
    
    private InternalFlags() {
    }
    
    static {
        logger = Logger.getLogger(InternalFlags.class.getName());
        INCLUDE_STACK_TRACES = getSystemOption("guice_include_stack_traces", IncludeStackTraceOption.ONLY_FOR_DECLARING_SOURCE);
        CUSTOM_CLASS_LOADING = getSystemOption("guice_custom_class_loading", CustomClassLoadingOption.BRIDGE, CustomClassLoadingOption.OFF);
        NULLABLE_PROVIDES = getSystemOption("guice_check_nullable_provides_params", NullableProvidesOption.ERROR);
        BYTECODE_GEN_OPTION = getSystemOption("guice_bytecode_gen_option", BytecodeGenOption.ENABLED);
        COLORIZE_OPTION = getSystemOption("guice_colorize_error_messages", ColorizeOption.OFF);
    }
    
    public enum IncludeStackTraceOption
    {
        OFF, 
        ONLY_FOR_DECLARING_SOURCE;
    }
    
    public enum CustomClassLoadingOption
    {
        OFF, 
        ANONYMOUS, 
        BRIDGE, 
        CHILD;
    }
    
    public enum NullableProvidesOption
    {
        IGNORE, 
        WARN, 
        ERROR;
    }
    
    public enum BytecodeGenOption
    {
        DISABLED, 
        ENABLED;
    }
    
    public enum ColorizeOption
    {
        AUTO {
            @Override
            boolean enabled() {
                return System.console() != null && System.getenv("TERM") != null;
            }
        }, 
        ON {
            @Override
            boolean enabled() {
                return true;
            }
        }, 
        OFF {
            @Override
            boolean enabled() {
                return false;
            }
        };
        
        abstract boolean enabled();
    }
}

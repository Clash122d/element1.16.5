// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.util.options;

import java.util.HashMap;
import java.util.Map;

public final class OptionAliases
{
    public static final Map<String, String> OPTIONS_ALIASES;
    
    static {
        (OPTIONS_ALIASES = new HashMap<String, String>()).put("clientcertificatekeystoreurl", "keyStore");
        OptionAliases.OPTIONS_ALIASES.put("clientcertificatekeystorepassword", "keyStorePassword");
        OptionAliases.OPTIONS_ALIASES.put("clientcertificatekeystoretype", "keyStoreType");
    }
}

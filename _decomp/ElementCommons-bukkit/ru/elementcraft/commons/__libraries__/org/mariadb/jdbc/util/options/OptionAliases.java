// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.options;

import java.util.HashMap;
import java.util.Map;

public final class OptionAliases
{
    public static final Map<String, String> OPTIONS_ALIASES;
    
    static {
        (OPTIONS_ALIASES = new HashMap<String, String>()).put("clientcertificatekeystoreurl", "keyStore");
        OptionAliases.OPTIONS_ALIASES.put("clientcertificatekeystorepassword", "keyStorePassword");
        OptionAliases.OPTIONS_ALIASES.put("clientcertificatekeystoretype", "keyStoreType");
        OptionAliases.OPTIONS_ALIASES.put("trustcertificatekeystoreurl", "trustStore");
        OptionAliases.OPTIONS_ALIASES.put("trustcertificatekeystorepassword", "trustStorePassword");
        OptionAliases.OPTIONS_ALIASES.put("trustcertificatekeystoretype", "trustStoreType");
        OptionAliases.OPTIONS_ALIASES.put("nullcatalogmeanscurrent", "nullDatabaseMeansCurrent");
        OptionAliases.OPTIONS_ALIASES.put("databaseterm", "useCatalogTerm");
    }
}

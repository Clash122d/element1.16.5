// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export;

public enum SslMode
{
    DISABLE("disable", new String[] { "DISABLED", "0", "false" }), 
    TRUST("trust", new String[] { "REQUIRED" }), 
    VERIFY_CA("verify-ca", new String[] { "VERIFY_CA" }), 
    VERIFY_FULL("verify-full", new String[] { "VERIFY_IDENTITY", "1", "true" });
    
    private final String value;
    private final String[] aliases;
    
    private SslMode(final String value, final String[] aliases) {
        this.value = value;
        this.aliases = aliases;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public static SslMode from(final String value) {
        for (final SslMode sslMode : values()) {
            if (sslMode.value.equalsIgnoreCase(value) || sslMode.name().equalsIgnoreCase(value)) {
                return sslMode;
            }
            for (final String alias : sslMode.aliases) {
                if (alias.equalsIgnoreCase(value)) {
                    return sslMode;
                }
            }
        }
        throw new IllegalArgumentException(String.format("Wrong argument value '%s' for SslMode", value));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionReleaseMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionAcquisitionMode;

public enum PhysicalConnectionHandlingMode
{
    IMMEDIATE_ACQUISITION_AND_HOLD(ConnectionAcquisitionMode.IMMEDIATELY, ConnectionReleaseMode.ON_CLOSE), 
    DELAYED_ACQUISITION_AND_HOLD(ConnectionAcquisitionMode.AS_NEEDED, ConnectionReleaseMode.ON_CLOSE), 
    DELAYED_ACQUISITION_AND_RELEASE_AFTER_STATEMENT(ConnectionAcquisitionMode.AS_NEEDED, ConnectionReleaseMode.AFTER_STATEMENT), 
    DELAYED_ACQUISITION_AND_RELEASE_BEFORE_TRANSACTION_COMPLETION(ConnectionAcquisitionMode.AS_NEEDED, ConnectionReleaseMode.BEFORE_TRANSACTION_COMPLETION), 
    DELAYED_ACQUISITION_AND_RELEASE_AFTER_TRANSACTION(ConnectionAcquisitionMode.AS_NEEDED, ConnectionReleaseMode.AFTER_TRANSACTION);
    
    private final ConnectionAcquisitionMode acquisitionMode;
    private final ConnectionReleaseMode releaseMode;
    
    private PhysicalConnectionHandlingMode(final ConnectionAcquisitionMode acquisitionMode, final ConnectionReleaseMode releaseMode) {
        this.acquisitionMode = acquisitionMode;
        this.releaseMode = releaseMode;
    }
    
    public ConnectionAcquisitionMode getAcquisitionMode() {
        return this.acquisitionMode;
    }
    
    public ConnectionReleaseMode getReleaseMode() {
        return this.releaseMode;
    }
    
    public static PhysicalConnectionHandlingMode interpret(final Object setting) {
        if (setting == null) {
            return null;
        }
        if (setting instanceof PhysicalConnectionHandlingMode) {
            return (PhysicalConnectionHandlingMode)setting;
        }
        final String value = setting.toString().trim();
        if (value.isEmpty()) {
            return null;
        }
        return valueOf(value.toUpperCase(Locale.ROOT));
    }
    
    public static PhysicalConnectionHandlingMode interpret(final ConnectionAcquisitionMode acquisitionMode, final ConnectionReleaseMode releaseMode) {
        if (acquisitionMode == ConnectionAcquisitionMode.IMMEDIATELY) {
            if (releaseMode != null && releaseMode != ConnectionReleaseMode.ON_CLOSE) {
                throw new IllegalArgumentException("Only ConnectionReleaseMode.ON_CLOSE can be used in combination with ConnectionAcquisitionMode.IMMEDIATELY; but ConnectionReleaseMode." + releaseMode.name() + " was specified.");
            }
            return PhysicalConnectionHandlingMode.IMMEDIATE_ACQUISITION_AND_HOLD;
        }
        else {
            switch (releaseMode) {
                case AFTER_STATEMENT: {
                    return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_STATEMENT;
                }
                case BEFORE_TRANSACTION_COMPLETION: {
                    return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_BEFORE_TRANSACTION_COMPLETION;
                }
                case AFTER_TRANSACTION: {
                    return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_TRANSACTION;
                }
                default: {
                    return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_HOLD;
                }
            }
        }
    }
}

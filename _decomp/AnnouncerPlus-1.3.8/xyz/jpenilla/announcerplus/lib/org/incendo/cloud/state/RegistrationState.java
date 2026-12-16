// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public enum RegistrationState implements State
{
    BEFORE_REGISTRATION, 
    REGISTERING, 
    AFTER_REGISTRATION;
}

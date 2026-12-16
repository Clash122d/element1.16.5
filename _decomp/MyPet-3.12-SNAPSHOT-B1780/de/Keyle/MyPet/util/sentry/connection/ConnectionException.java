// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

public class ConnectionException extends RuntimeException
{
    private Long recommendedLockdownTime;
    private Integer responseCode;
    
    public ConnectionException() {
        this.recommendedLockdownTime = null;
        this.responseCode = null;
    }
    
    public ConnectionException(final String message, final Throwable cause) {
        super(message, cause);
        this.recommendedLockdownTime = null;
        this.responseCode = null;
    }
    
    public ConnectionException(final String message, final Throwable cause, final Long recommendedLockdownTime, final Integer responseCode) {
        super(message, cause);
        this.recommendedLockdownTime = null;
        this.responseCode = null;
        this.recommendedLockdownTime = recommendedLockdownTime;
        this.responseCode = responseCode;
    }
    
    public Long getRecommendedLockdownTime() {
        return this.recommendedLockdownTime;
    }
    
    public Integer getResponseCode() {
        return this.responseCode;
    }
}

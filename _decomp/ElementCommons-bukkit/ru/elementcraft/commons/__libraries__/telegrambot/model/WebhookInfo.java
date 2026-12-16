// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class WebhookInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String url;
    private Boolean has_custom_certificate;
    private Integer pending_update_count;
    private String ip_address;
    private Integer last_error_date;
    private String last_error_message;
    private Integer last_synchronization_error_date;
    private Integer max_connections;
    private String[] allowed_updates;
    
    public String url() {
        return this.url;
    }
    
    public Boolean hasCustomCertificate() {
        return this.has_custom_certificate;
    }
    
    public Integer pendingUpdateCount() {
        return this.pending_update_count;
    }
    
    public String ipAddress() {
        return this.ip_address;
    }
    
    public Integer lastErrorDate() {
        return this.last_error_date;
    }
    
    public String lastErrorMessage() {
        return this.last_error_message;
    }
    
    public Integer lastSynchronizationErrorDate() {
        return this.last_synchronization_error_date;
    }
    
    public Integer maxConnections() {
        return this.max_connections;
    }
    
    public String[] allowedUpdates() {
        return this.allowed_updates;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WebhookInfo that = (WebhookInfo)o;
        return Objects.equals(this.url, that.url) && Objects.equals(this.has_custom_certificate, that.has_custom_certificate) && Objects.equals(this.pending_update_count, that.pending_update_count) && Objects.equals(this.ip_address, that.ip_address) && Objects.equals(this.last_error_date, that.last_error_date) && Objects.equals(this.last_error_message, that.last_error_message) && Objects.equals(this.last_synchronization_error_date, that.last_synchronization_error_date) && Objects.equals(this.max_connections, that.max_connections) && Arrays.equals(this.allowed_updates, that.allowed_updates);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.url, this.has_custom_certificate, this.pending_update_count, this.ip_address, this.last_error_date, this.last_error_message, this.last_synchronization_error_date, this.max_connections);
        result = 31 * result + Arrays.hashCode(this.allowed_updates);
        return result;
    }
    
    @Override
    public String toString() {
        return "WebhookInfo{url='" + this.url + '\'' + ", has_custom_certificate=" + this.has_custom_certificate + ", pending_update_count=" + this.pending_update_count + ", ip_address='" + this.ip_address + '\'' + ", last_error_date=" + this.last_error_date + ", last_error_message='" + this.last_error_message + '\'' + ", last_synchronization_error_date=" + this.last_synchronization_error_date + ", max_connections=" + this.max_connections + ", allowed_updates=" + Arrays.toString(this.allowed_updates) + '}';
    }
}

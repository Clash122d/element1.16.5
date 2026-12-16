// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public class PermissionINFO
{
    public static boolean globalpayment;
    private static final Map<UUID, Boolean> payment;
    private static final List<UUID> rpayment;
    
    public static boolean getGlobalPayment() {
        return PermissionINFO.globalpayment;
    }
    
    public static Boolean getPaymentPermission(final UUID u) {
        return PermissionINFO.payment.getOrDefault(u, null);
    }
    
    public static void setPaymentPermission(final UUID u, final Boolean b) {
        if (b == null) {
            PermissionINFO.payment.remove(u);
        }
        else {
            PermissionINFO.payment.put(u, b);
        }
    }
    
    public static boolean getRPaymentPermission(final UUID u) {
        return !PermissionINFO.rpayment.contains(u);
    }
    
    public static void setRPaymentPermission(final UUID u) {
        if (PermissionINFO.rpayment.contains(u)) {
            PermissionINFO.rpayment.remove(u);
        }
        else {
            PermissionINFO.rpayment.add(u);
        }
    }
    
    public static void setRPaymentPermission(final UUID u, final boolean value) {
        if (value) {
            PermissionINFO.rpayment.remove(u);
        }
        else {
            PermissionINFO.rpayment.add(u);
        }
    }
    
    static {
        PermissionINFO.globalpayment = true;
        payment = new HashMap<UUID, Boolean>();
        rpayment = new ArrayList<UUID>();
    }
}

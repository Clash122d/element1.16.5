// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

public enum MessageConfig
{
    NO_ACCOUNT("no_account"), 
    PAY_RECEIVE("pay_receive"), 
    DELETE_DATA("delete_data"), 
    DELETE_DATA_ADMIN("delete_data_admin"), 
    PAYTOGGLE_TRUE("paytoggle_true"), 
    PAYTOGGLE_FALSE("paytoggle_false"), 
    PAYTOGGLE_OTHER_TRUE("paytoggle_other_true"), 
    PAYTOGGLE_OTHER_FALSE("paytoggle_other_false"), 
    NO_DATA("no_data");
    
    final String value;
    
    private MessageConfig(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}

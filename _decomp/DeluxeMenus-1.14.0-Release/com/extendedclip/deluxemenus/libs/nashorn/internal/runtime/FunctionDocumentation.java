// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.Locale;
import java.util.ResourceBundle;

final class FunctionDocumentation
{
    private static final String DOCS_RESOURCE = "com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.resources.Functions";
    private static final ResourceBundle FUNC_DOCS;
    
    private FunctionDocumentation() {
    }
    
    static String getDoc(final String docKey) {
        try {
            return FunctionDocumentation.FUNC_DOCS.getString(docKey);
        }
        catch (final RuntimeException ignored) {
            return null;
        }
    }
    
    static {
        FUNC_DOCS = ResourceBundle.getBundle("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.resources.Functions", Locale.getDefault());
    }
}

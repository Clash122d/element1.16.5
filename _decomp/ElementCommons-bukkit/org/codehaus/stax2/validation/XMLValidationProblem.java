// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.validation;

import javax.xml.stream.Location;

public class XMLValidationProblem
{
    public static final int SEVERITY_WARNING = 1;
    public static final int SEVERITY_ERROR = 2;
    public static final int SEVERITY_FATAL = 3;
    protected Location mLocation;
    protected final String mMessage;
    protected final int mSeverity;
    protected String mType;
    protected XMLValidator mReporter;
    
    public XMLValidationProblem(final Location loc, final String msg) {
        this(loc, msg, 2);
    }
    
    public XMLValidationProblem(final Location loc, final String msg, final int severity) {
        this(loc, msg, severity, null);
    }
    
    public XMLValidationProblem(final Location loc, final String msg, final int severity, final String type) {
        this.mLocation = loc;
        this.mMessage = msg;
        this.mSeverity = severity;
        this.mType = type;
    }
    
    public XMLValidationException toException() {
        return XMLValidationException.createException(this);
    }
    
    public void setType(final String t) {
        this.mType = t;
    }
    
    public void setLocation(final Location l) {
        this.mLocation = l;
    }
    
    public void setReporter(final XMLValidator v) {
        this.mReporter = v;
    }
    
    public Location getLocation() {
        return this.mLocation;
    }
    
    public String getMessage() {
        return this.mMessage;
    }
    
    public int getSeverity() {
        return this.mSeverity;
    }
    
    public String getType() {
        return this.mType;
    }
    
    public XMLValidator getReporter() {
        return this.mReporter;
    }
}

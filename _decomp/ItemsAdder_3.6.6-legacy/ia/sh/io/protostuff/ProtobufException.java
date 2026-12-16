// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public class ProtobufException extends ProtostuffException
{
    private static final long serialVersionUID = 1616151763072450476L;
    private static final String ERR_TRUNCATED_MESSAGE = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.";
    
    public ProtobufException(final String s) {
        super(s);
    }
    
    public ProtobufException(final String s, final Throwable t) {
        super(s, t);
    }
    
    static ProtobufException truncatedMessage(final Throwable t) {
        return new ProtobufException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.", t);
    }
    
    static ProtobufException truncatedMessage() {
        return new ProtobufException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
    
    static ProtobufException misreportedSize() {
        return new ProtobufException("CodedInput encountered an embedded string or bytes that misreported its size.");
    }
    
    static ProtobufException negativeSize() {
        return new ProtobufException("CodedInput encountered an embedded string or message which claimed to have negative size.");
    }
    
    static ProtobufException malformedVarint() {
        return new ProtobufException("CodedInput encountered a malformed varint.");
    }
    
    static ProtobufException invalidTag() {
        return new ProtobufException("Protocol message contained an invalid tag (zero).");
    }
    
    static ProtobufException invalidEndTag() {
        return new ProtobufException("Protocol message end-group tag did not match expected tag.");
    }
    
    static ProtobufException invalidWireType() {
        return new ProtobufException("Protocol message tag had invalid wire type.");
    }
    
    static ProtobufException recursionLimitExceeded() {
        return new ProtobufException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInput.setRecursionLimit() to increase the depth limit.");
    }
    
    static ProtobufException sizeLimitExceeded() {
        return new ProtobufException("Protocol message was too large.  May be malicious.  Use CodedInput.setSizeLimit() to increase the size limit.");
    }
}

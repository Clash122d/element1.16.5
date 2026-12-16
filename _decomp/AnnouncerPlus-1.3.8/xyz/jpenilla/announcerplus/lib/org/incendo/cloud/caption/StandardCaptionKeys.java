// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import java.util.LinkedList;
import java.util.Collections;
import java.util.Collection;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class StandardCaptionKeys
{
    private static final Collection<Caption> RECOGNIZED_CAPTIONS;
    public static final Caption ARGUMENT_PARSE_FAILURE_BOOLEAN;
    public static final Caption ARGUMENT_PARSE_FAILURE_NUMBER;
    public static final Caption ARGUMENT_PARSE_FAILURE_CHAR;
    public static final Caption ARGUMENT_PARSE_FAILURE_STRING;
    public static final Caption ARGUMENT_PARSE_FAILURE_UUID;
    public static final Caption ARGUMENT_PARSE_FAILURE_ENUM;
    public static final Caption ARGUMENT_PARSE_FAILURE_REGEX;
    public static final Caption ARGUMENT_PARSE_FAILURE_FLAG_UNKNOWN_FLAG;
    public static final Caption ARGUMENT_PARSE_FAILURE_FLAG_DUPLICATE_FLAG;
    public static final Caption ARGUMENT_PARSE_FAILURE_FLAG_NO_FLAG_STARTED;
    public static final Caption ARGUMENT_PARSE_FAILURE_FLAG_MISSING_ARGUMENT;
    public static final Caption ARGUMENT_PARSE_FAILURE_FLAG_NO_PERMISSION;
    public static final Caption ARGUMENT_PARSE_FAILURE_COLOR;
    public static final Caption ARGUMENT_PARSE_FAILURE_DURATION;
    public static final Caption ARGUMENT_PARSE_FAILURE_AGGREGATE_MISSING_INPUT;
    public static final Caption ARGUMENT_PARSE_FAILURE_AGGREGATE_COMPONENT_FAILURE;
    public static final Caption ARGUMENT_PARSE_FAILURE_EITHER;
    public static final Caption EXCEPTION_UNEXPECTED;
    public static final Caption EXCEPTION_INVALID_ARGUMENT;
    public static final Caption EXCEPTION_NO_SUCH_COMMAND;
    public static final Caption EXCEPTION_NO_PERMISSION;
    public static final Caption EXCEPTION_INVALID_SENDER;
    public static final Caption EXCEPTION_INVALID_SENDER_LIST;
    public static final Caption EXCEPTION_INVALID_SYNTAX;
    
    private StandardCaptionKeys() {
    }
    
    private static Caption of(final String key) {
        final Caption caption = Caption.of(key);
        StandardCaptionKeys.RECOGNIZED_CAPTIONS.add(caption);
        return caption;
    }
    
    public static Collection<Caption> standardCaptionKeys() {
        return Collections.unmodifiableCollection((Collection<? extends Caption>)StandardCaptionKeys.RECOGNIZED_CAPTIONS);
    }
    
    static {
        RECOGNIZED_CAPTIONS = new LinkedList<Caption>();
        ARGUMENT_PARSE_FAILURE_BOOLEAN = of("argument.parse.failure.boolean");
        ARGUMENT_PARSE_FAILURE_NUMBER = of("argument.parse.failure.number");
        ARGUMENT_PARSE_FAILURE_CHAR = of("argument.parse.failure.char");
        ARGUMENT_PARSE_FAILURE_STRING = of("argument.parse.failure.string");
        ARGUMENT_PARSE_FAILURE_UUID = of("argument.parse.failure.uuid");
        ARGUMENT_PARSE_FAILURE_ENUM = of("argument.parse.failure.enum");
        ARGUMENT_PARSE_FAILURE_REGEX = of("argument.parse.failure.regex");
        ARGUMENT_PARSE_FAILURE_FLAG_UNKNOWN_FLAG = of("argument.parse.failure.flag.unknown");
        ARGUMENT_PARSE_FAILURE_FLAG_DUPLICATE_FLAG = of("argument.parse.failure.flag.duplicate_flag");
        ARGUMENT_PARSE_FAILURE_FLAG_NO_FLAG_STARTED = of("argument.parse.failure.flag.no_flag_started");
        ARGUMENT_PARSE_FAILURE_FLAG_MISSING_ARGUMENT = of("argument.parse.failure.flag.missing_argument");
        ARGUMENT_PARSE_FAILURE_FLAG_NO_PERMISSION = of("argument.parse.failure.flag.no_permission");
        ARGUMENT_PARSE_FAILURE_COLOR = of("argument.parse.failure.color");
        ARGUMENT_PARSE_FAILURE_DURATION = of("argument.parse.failure.duration");
        ARGUMENT_PARSE_FAILURE_AGGREGATE_MISSING_INPUT = of("argument.parse.failure.aggregate.missing");
        ARGUMENT_PARSE_FAILURE_AGGREGATE_COMPONENT_FAILURE = of("argument.parse.failure.aggregate.failure");
        ARGUMENT_PARSE_FAILURE_EITHER = of("argument.parse.failure.either");
        EXCEPTION_UNEXPECTED = of("exception.unexpected");
        EXCEPTION_INVALID_ARGUMENT = of("exception.invalid_argument");
        EXCEPTION_NO_SUCH_COMMAND = of("exception.no_such_command");
        EXCEPTION_NO_PERMISSION = of("exception.no_permission");
        EXCEPTION_INVALID_SENDER = of("exception.invalid_sender");
        EXCEPTION_INVALID_SENDER_LIST = of("exception.invalid_sender_list");
        EXCEPTION_INVALID_SYNTAX = of("exception.invalid_syntax");
    }
}

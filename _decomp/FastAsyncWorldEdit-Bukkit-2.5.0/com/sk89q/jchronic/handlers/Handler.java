// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

import com.sk89q.jchronic.repeaters.IntegerRepeaterDayPortion;
import com.sk89q.jchronic.utils.Tick;
import com.sk89q.jchronic.repeaters.EnumRepeaterDayPortion;
import com.sk89q.jchronic.utils.Time;
import java.util.Calendar;
import java.util.Collections;
import com.sk89q.jchronic.tags.Separator;
import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.SeparatorIn;
import com.sk89q.jchronic.tags.Ordinal;
import com.sk89q.jchronic.tags.Pointer;
import com.sk89q.jchronic.tags.Scalar;
import com.sk89q.jchronic.repeaters.Repeater;
import com.sk89q.jchronic.tags.Grabber;
import com.sk89q.jchronic.tags.SeparatorSlashOrDash;
import com.sk89q.jchronic.tags.ScalarMonth;
import com.sk89q.jchronic.tags.OrdinalDay;
import com.sk89q.jchronic.tags.SeparatorAt;
import com.sk89q.jchronic.tags.SeparatorComma;
import com.sk89q.jchronic.tags.ScalarYear;
import com.sk89q.jchronic.tags.TimeZone;
import com.sk89q.jchronic.tags.ScalarDay;
import com.sk89q.jchronic.repeaters.RepeaterMonthName;
import com.sk89q.jchronic.repeaters.RepeaterDayName;
import com.sk89q.jchronic.repeaters.RepeaterDayPortion;
import com.sk89q.jchronic.tags.Tag;
import com.sk89q.jchronic.repeaters.RepeaterTime;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Iterator;
import com.sk89q.jchronic.utils.Token;
import com.sk89q.jchronic.Options;
import java.util.List;
import java.util.Map;

public class Handler
{
    private static Map<HandlerType, List<Handler>> _definitions;
    private HandlerPattern[] _patterns;
    private IHandler _handler;
    private boolean _compatible;
    
    public Handler(final IHandler handler, final HandlerPattern... patterns) {
        this(handler, true, patterns);
    }
    
    public Handler(final IHandler handler, final boolean compatible, final HandlerPattern... patterns) {
        this._handler = handler;
        this._compatible = compatible;
        this._patterns = patterns;
    }
    
    public boolean isCompatible(final Options options) {
        return !options.isCompatibilityMode() || this._compatible;
    }
    
    public IHandler getHandler() {
        return this._handler;
    }
    
    public boolean match(final List<Token> tokens, final Map<HandlerType, List<Handler>> definitions) {
        int tokenIndex = 0;
        HandlerPattern[] patterns;
        for (int length = (patterns = this._patterns).length, i = 0; i < length; ++i) {
            final HandlerPattern pattern = patterns[i];
            final boolean optional = pattern.isOptional();
            if (pattern instanceof TagPattern) {
                final boolean match = tokenIndex < tokens.size() && tokens.get(tokenIndex).getTags(((TagPattern)pattern).getTagClass()).size() > 0;
                if (!match && !optional) {
                    return false;
                }
                if (match) {
                    ++tokenIndex;
                }
            }
            else if (pattern instanceof HandlerTypePattern) {
                if (optional && tokenIndex == tokens.size()) {
                    return true;
                }
                final List<Handler> subHandlers = definitions.get(((HandlerTypePattern)pattern).getType());
                for (final Handler subHandler : subHandlers) {
                    if (subHandler.match(tokens.subList(tokenIndex, tokens.size()), definitions)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return tokenIndex == tokens.size();
    }
    
    @Override
    public String toString() {
        return "[Handler: " + this._handler + "]";
    }
    
    public static synchronized Map<HandlerType, List<Handler>> definitions() {
        if (Handler._definitions == null) {
            final Map<HandlerType, List<Handler>> definitions = new HashMap<HandlerType, List<Handler>>();
            final List<Handler> timeHandlers = new LinkedList<Handler>();
            timeHandlers.add(new Handler(null, new HandlerPattern[] { new TagPattern(RepeaterTime.class), new TagPattern(RepeaterDayPortion.class, true) }));
            definitions.put(HandlerType.TIME, timeHandlers);
            final List<Handler> dateHandlers = new LinkedList<Handler>();
            dateHandlers.add(new Handler(new RdnRmnSdTTzSyHandler(), new HandlerPattern[] { new TagPattern(RepeaterDayName.class), new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarDay.class), new TagPattern(RepeaterTime.class), new TagPattern(TimeZone.class), new TagPattern(ScalarYear.class) }));
            dateHandlers.add(new Handler(new RmnSdSyHandler(), new HandlerPattern[] { new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarDay.class), new TagPattern(SeparatorComma.class, true), new TagPattern(ScalarYear.class) }));
            dateHandlers.add(new Handler(new RmnSdSyHandler(), new HandlerPattern[] { new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarDay.class), new TagPattern(ScalarYear.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new RmnSdHandler(), new HandlerPattern[] { new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarDay.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new RmnOdHandler(), new HandlerPattern[] { new TagPattern(RepeaterMonthName.class), new TagPattern(OrdinalDay.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new RmnSyHandler(), new HandlerPattern[] { new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarYear.class) }));
            dateHandlers.add(new Handler(new SdRmnSyHandler(), new HandlerPattern[] { new TagPattern(ScalarDay.class), new TagPattern(RepeaterMonthName.class), new TagPattern(ScalarYear.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new SmSdSyHandler(), new HandlerPattern[] { new TagPattern(ScalarMonth.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarDay.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarYear.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new SdSmSyHandler(), new HandlerPattern[] { new TagPattern(ScalarDay.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarMonth.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarYear.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new SySmSdHandler(), new HandlerPattern[] { new TagPattern(ScalarYear.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarMonth.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarDay.class), new TagPattern(SeparatorAt.class, true), new HandlerTypePattern(HandlerType.TIME, true) }));
            dateHandlers.add(new Handler(new SmSdHandler(), false, new HandlerPattern[] { new TagPattern(ScalarMonth.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarDay.class) }));
            dateHandlers.add(new Handler(new SmSyHandler(), new HandlerPattern[] { new TagPattern(ScalarMonth.class), new TagPattern(SeparatorSlashOrDash.class), new TagPattern(ScalarYear.class) }));
            definitions.put(HandlerType.DATE, dateHandlers);
            final List<Handler> anchorHandlers = new LinkedList<Handler>();
            anchorHandlers.add(new Handler(new RHandler(), new HandlerPattern[] { new TagPattern(Grabber.class, true), new TagPattern(Repeater.class), new TagPattern(SeparatorAt.class, true), new TagPattern(Repeater.class, true), new TagPattern(Repeater.class, true) }));
            anchorHandlers.add(new Handler(new RHandler(), new HandlerPattern[] { new TagPattern(Grabber.class, true), new TagPattern(Repeater.class), new TagPattern(Repeater.class), new TagPattern(SeparatorAt.class, true), new TagPattern(Repeater.class, true), new TagPattern(Repeater.class, true) }));
            anchorHandlers.add(new Handler(new RGRHandler(), new HandlerPattern[] { new TagPattern(Repeater.class), new TagPattern(Grabber.class), new TagPattern(Repeater.class) }));
            definitions.put(HandlerType.ANCHOR, anchorHandlers);
            final List<Handler> arrowHandlers = new LinkedList<Handler>();
            arrowHandlers.add(new Handler(new SRPHandler(), new HandlerPattern[] { new TagPattern(Scalar.class), new TagPattern(Repeater.class), new TagPattern(Pointer.class) }));
            arrowHandlers.add(new Handler(new PSRHandler(), new HandlerPattern[] { new TagPattern(Pointer.class), new TagPattern(Scalar.class), new TagPattern(Repeater.class) }));
            arrowHandlers.add(new Handler(new SRPAHandler(), new HandlerPattern[] { new TagPattern(Scalar.class), new TagPattern(Repeater.class), new TagPattern(Pointer.class), new HandlerTypePattern(HandlerType.ANCHOR) }));
            definitions.put(HandlerType.ARROW, arrowHandlers);
            final List<Handler> narrowHandlers = new LinkedList<Handler>();
            narrowHandlers.add(new Handler(new ORSRHandler(), new HandlerPattern[] { new TagPattern(Ordinal.class), new TagPattern(Repeater.class), new TagPattern(SeparatorIn.class), new TagPattern(Repeater.class) }));
            narrowHandlers.add(new Handler(new ORGRHandler(), new HandlerPattern[] { new TagPattern(Ordinal.class), new TagPattern(Repeater.class), new TagPattern(Grabber.class), new TagPattern(Repeater.class) }));
            definitions.put(HandlerType.NARROW, narrowHandlers);
            Handler._definitions = definitions;
        }
        return Handler._definitions;
    }
    
    public static Span tokensToSpan(final List<Token> tokens, final Options options) {
        if (options.isDebug()) {
            System.out.println("Chronic.tokensToSpan: " + tokens);
        }
        final Map<HandlerType, List<Handler>> definitions = definitions();
        for (final Handler handler : definitions.get(HandlerType.DATE)) {
            if (handler.isCompatible(options) && handler.match(tokens, definitions)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.tokensToSpan: date");
                }
                final List<Token> goodTokens = new LinkedList<Token>();
                for (final Token token : tokens) {
                    if (token.getTag(Separator.class) == null) {
                        goodTokens.add(token);
                    }
                }
                return handler.getHandler().handle(goodTokens, options);
            }
        }
        for (final Handler handler : definitions.get(HandlerType.ANCHOR)) {
            if (handler.isCompatible(options) && handler.match(tokens, definitions)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.tokensToSpan: anchor");
                }
                final List<Token> goodTokens = new LinkedList<Token>();
                for (final Token token : tokens) {
                    if (token.getTag(Separator.class) == null) {
                        goodTokens.add(token);
                    }
                }
                return handler.getHandler().handle(goodTokens, options);
            }
        }
        for (final Handler handler : definitions.get(HandlerType.ARROW)) {
            if (handler.isCompatible(options) && handler.match(tokens, definitions)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.tokensToSpan: arrow");
                }
                final List<Token> goodTokens = new LinkedList<Token>();
                for (final Token token : tokens) {
                    if (token.getTag(SeparatorAt.class) == null && token.getTag(SeparatorSlashOrDash.class) == null && token.getTag(SeparatorComma.class) == null) {
                        goodTokens.add(token);
                    }
                }
                return handler.getHandler().handle(goodTokens, options);
            }
        }
        for (final Handler handler : definitions.get(HandlerType.NARROW)) {
            if (handler.isCompatible(options) && handler.match(tokens, definitions)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.tokensToSpan: narrow");
                }
                return handler.getHandler().handle(tokens, options);
            }
        }
        if (options.isDebug()) {
            System.out.println("Chronic.tokensToSpan: none");
        }
        return null;
    }
    
    public static List<Repeater<?>> getRepeaters(final List<Token> tokens) {
        final List<Repeater<?>> repeaters = new LinkedList<Repeater<?>>();
        for (final Token token : tokens) {
            final Repeater<?> tag = token.getTag(Repeater.class);
            if (tag != null) {
                repeaters.add(tag);
            }
        }
        Collections.sort(repeaters);
        Collections.reverse(repeaters);
        return repeaters;
    }
    
    public static Span getAnchor(final List<Token> tokens, final Options options) {
        Grabber grabber = new Grabber(Grabber.Relative.THIS);
        final Pointer.PointerType pointer = Pointer.PointerType.FUTURE;
        final List<Repeater<?>> repeaters = getRepeaters(tokens);
        for (int i = 0; i < repeaters.size(); ++i) {
            tokens.remove(tokens.size() - 1);
        }
        if (!tokens.isEmpty() && tokens.get(0).getTag(Grabber.class) != null) {
            grabber = tokens.get(0).getTag(Grabber.class);
            tokens.remove(tokens.size() - 1);
        }
        final Repeater<?> head = repeaters.remove(0);
        head.setStart((Calendar)options.getNow().clone());
        final Grabber.Relative grabberType = grabber.getType();
        Span outerSpan;
        if (grabberType == Grabber.Relative.LAST) {
            outerSpan = head.nextSpan(Pointer.PointerType.PAST);
        }
        else if (grabberType == Grabber.Relative.THIS) {
            if (repeaters.size() > 0) {
                outerSpan = head.thisSpan(Pointer.PointerType.NONE);
            }
            else {
                outerSpan = head.thisSpan(options.getContext());
            }
        }
        else {
            if (grabberType != Grabber.Relative.NEXT) {
                throw new IllegalArgumentException("Invalid grabber type " + grabberType + ".");
            }
            outerSpan = head.nextSpan(Pointer.PointerType.FUTURE);
        }
        if (options.isDebug()) {
            System.out.println("Chronic.getAnchor: outerSpan = " + outerSpan + "; repeaters = " + repeaters);
        }
        final Span anchor = findWithin(repeaters, outerSpan, pointer, options);
        return anchor;
    }
    
    public static Span dayOrTime(final Calendar dayStart, final List<Token> timeTokens, final Options options) {
        final Span outerSpan = new Span(dayStart, Time.cloneAndAdd(dayStart, 5, 1L));
        if (!timeTokens.isEmpty()) {
            options.setNow(outerSpan.getBeginCalendar());
            final Span time = getAnchor(dealiasAndDisambiguateTimes(timeTokens, options), options);
            return time;
        }
        return outerSpan;
    }
    
    public static Span findWithin(final List<Repeater<?>> tags, final Span span, final Pointer.PointerType pointer, final Options options) {
        if (options.isDebug()) {
            System.out.println("Chronic.findWithin: " + tags + " in " + span);
        }
        if (tags.isEmpty()) {
            return span;
        }
        final Repeater<?> head = tags.get(0);
        final List<Repeater<?>> rest = (tags.size() > 1) ? tags.subList(1, tags.size()) : new LinkedList<Repeater<?>>();
        head.setStart((pointer == Pointer.PointerType.FUTURE) ? span.getBeginCalendar() : span.getEndCalendar());
        final Span h = head.thisSpan(Pointer.PointerType.NONE);
        if (span.contains(h.getBegin()) || span.contains(h.getEnd())) {
            return findWithin(rest, h, pointer, options);
        }
        return null;
    }
    
    public static List<Token> dealiasAndDisambiguateTimes(List<Token> tokens, final Options options) {
        int dayPortionIndex = -1;
        final int tokenSize = tokens.size();
        for (int i = 0; dayPortionIndex == -1 && i < tokenSize; ++i) {
            final Token t = tokens.get(i);
            if (t.getTag(RepeaterDayPortion.class) != null) {
                dayPortionIndex = i;
            }
        }
        int timeIndex = -1;
        for (int j = 0; timeIndex == -1 && j < tokenSize; ++j) {
            final Token t2 = tokens.get(j);
            if (t2.getTag(RepeaterTime.class) != null) {
                timeIndex = j;
            }
        }
        if (dayPortionIndex != -1 && timeIndex != -1) {
            final Token t3 = tokens.get(dayPortionIndex);
            final Tag<RepeaterDayPortion<?>> t1Tag = t3.getTag(RepeaterDayPortion.class);
            final Object t1TagType = t1Tag.getType();
            if (RepeaterDayPortion.DayPortion.MORNING.equals(t1TagType)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.dealiasAndDisambiguateTimes: morning->am");
                }
                t3.untag(RepeaterDayPortion.class);
                t3.tag(new EnumRepeaterDayPortion(RepeaterDayPortion.DayPortion.AM));
            }
            else if (RepeaterDayPortion.DayPortion.AFTERNOON.equals(t1TagType) || RepeaterDayPortion.DayPortion.EVENING.equals(t1TagType) || RepeaterDayPortion.DayPortion.NIGHT.equals(t1TagType)) {
                if (options.isDebug()) {
                    System.out.println("Chronic.dealiasAndDisambiguateTimes: " + t1TagType + "->pm");
                }
                t3.untag(RepeaterDayPortion.class);
                t3.tag(new EnumRepeaterDayPortion(RepeaterDayPortion.DayPortion.PM));
            }
        }
        if (options.getAmbiguousTimeRange() != 0) {
            final List<Token> ttokens = new LinkedList<Token>();
            for (int k = 0; k < tokenSize; ++k) {
                final Token t4 = tokens.get(k);
                ttokens.add(t4);
                Token t5 = null;
                if (k < tokenSize - 1) {
                    t5 = tokens.get(k + 1);
                }
                if (t4.getTag(RepeaterTime.class) != null && t4.getTag(RepeaterTime.class).getType().isAmbiguous() && (t5 == null || t5.getTag(RepeaterDayPortion.class) == null)) {
                    final Token distoken = new Token("disambiguator");
                    distoken.tag(new IntegerRepeaterDayPortion(options.getAmbiguousTimeRange()));
                    ttokens.add(distoken);
                }
            }
            tokens = ttokens;
        }
        if (options.isDebug()) {
            System.out.println("Chronic.dealiasAndDisambiguateTimes: " + tokens);
        }
        return tokens;
    }
    
    public enum HandlerType
    {
        TIME("TIME", 0), 
        DATE("DATE", 1), 
        ANCHOR("ANCHOR", 2), 
        ARROW("ARROW", 3), 
        NARROW("NARROW", 4);
        
        private HandlerType(final String name, final int ordinal) {
        }
    }
}

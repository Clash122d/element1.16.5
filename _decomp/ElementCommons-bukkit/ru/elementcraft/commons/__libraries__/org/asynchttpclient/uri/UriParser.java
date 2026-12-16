// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;

final class UriParser
{
    public String scheme;
    public String host;
    public int port;
    public String query;
    public String fragment;
    private String authority;
    public String path;
    public String userInfo;
    private String originalUrl;
    private int start;
    private int end;
    private int currentIndex;
    
    UriParser() {
        this.port = -1;
        this.currentIndex = 0;
    }
    
    private void trimLeft() {
        while (this.start < this.end && this.originalUrl.charAt(this.start) <= ' ') {
            ++this.start;
        }
        if (this.originalUrl.regionMatches(true, this.start, "url:", 0, 4)) {
            this.start += 4;
        }
    }
    
    private void trimRight() {
        this.end = this.originalUrl.length();
        while (this.end > 0 && this.originalUrl.charAt(this.end - 1) <= ' ') {
            --this.end;
        }
    }
    
    private boolean isFragmentOnly() {
        return this.start < this.originalUrl.length() && this.originalUrl.charAt(this.start) == '#';
    }
    
    private boolean isValidProtocolChar(final char c) {
        return Character.isLetterOrDigit(c) && c != '.' && c != '+' && c != '-';
    }
    
    private boolean isValidProtocolChars(final String protocol) {
        for (int i = 1; i < protocol.length(); ++i) {
            if (!this.isValidProtocolChar(protocol.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    private boolean isValidProtocol(final String protocol) {
        return protocol.length() > 0 && Character.isLetter(protocol.charAt(0)) && this.isValidProtocolChars(protocol);
    }
    
    private void computeInitialScheme() {
        int i = this.currentIndex;
        while (i < this.end) {
            final char c = this.originalUrl.charAt(i);
            if (c == ':') {
                final String s = this.originalUrl.substring(this.currentIndex, i);
                if (this.isValidProtocol(s)) {
                    this.scheme = s.toLowerCase();
                    this.currentIndex = i + 1;
                    break;
                }
                break;
            }
            else {
                if (c == '/') {
                    break;
                }
                ++i;
            }
        }
    }
    
    private boolean overrideWithContext(final Uri context) {
        boolean isRelative = false;
        if (context != null && (this.scheme == null || this.scheme.equalsIgnoreCase(context.getScheme()))) {
            final String contextPath = context.getPath();
            if (MiscUtils.isNonEmpty(contextPath) && contextPath.charAt(0) == '/') {
                this.scheme = null;
            }
            if (this.scheme == null) {
                this.scheme = context.getScheme();
                this.userInfo = context.getUserInfo();
                this.host = context.getHost();
                this.port = context.getPort();
                this.path = contextPath;
                isRelative = true;
            }
        }
        return isRelative;
    }
    
    private int findWithinCurrentRange(final char c) {
        final int pos = this.originalUrl.indexOf(c, this.currentIndex);
        return (pos > this.end) ? -1 : pos;
    }
    
    private void trimFragment() {
        final int charpPosition = this.findWithinCurrentRange('#');
        if (charpPosition >= 0) {
            this.end = charpPosition;
            if (charpPosition + 1 < this.originalUrl.length()) {
                this.fragment = this.originalUrl.substring(charpPosition + 1);
            }
        }
    }
    
    private void inheritContextQuery(final Uri context, final boolean isRelative) {
        if (isRelative && this.currentIndex == this.end) {
            this.query = context.getQuery();
            this.fragment = context.getFragment();
        }
    }
    
    private boolean computeQuery() {
        if (this.currentIndex < this.end) {
            final int askPosition = this.findWithinCurrentRange('?');
            if (askPosition != -1) {
                this.query = this.originalUrl.substring(askPosition + 1, this.end);
                if (this.end > askPosition) {
                    this.end = askPosition;
                }
                return askPosition == this.currentIndex;
            }
        }
        return false;
    }
    
    private boolean currentPositionStartsWith4Slashes() {
        return this.originalUrl.regionMatches(this.currentIndex, "////", 0, 4);
    }
    
    private boolean currentPositionStartsWith2Slashes() {
        return this.originalUrl.regionMatches(this.currentIndex, "//", 0, 2);
    }
    
    private void computeAuthority() {
        int authorityEndPosition = this.findWithinCurrentRange('/');
        if (authorityEndPosition == -1) {
            authorityEndPosition = this.findWithinCurrentRange('?');
            if (authorityEndPosition == -1) {
                authorityEndPosition = this.end;
            }
        }
        final String substring = this.originalUrl.substring(this.currentIndex, authorityEndPosition);
        this.authority = substring;
        this.host = substring;
        this.currentIndex = authorityEndPosition;
    }
    
    private void computeUserInfo() {
        final int atPosition = this.authority.indexOf(64);
        if (atPosition != -1) {
            this.userInfo = this.authority.substring(0, atPosition);
            this.host = this.authority.substring(atPosition + 1);
        }
        else {
            this.userInfo = null;
        }
    }
    
    private boolean isMaybeIPV6() {
        return this.host.length() > 0 && this.host.charAt(0) == '[';
    }
    
    private void computeIPV6() {
        final int positionAfterClosingSquareBrace = this.host.indexOf(93) + 1;
        if (positionAfterClosingSquareBrace > 1) {
            this.port = -1;
            if (this.host.length() > positionAfterClosingSquareBrace) {
                if (this.host.charAt(positionAfterClosingSquareBrace) != ':') {
                    throw new IllegalArgumentException("Invalid authority field: " + this.authority);
                }
                final int portPosition = positionAfterClosingSquareBrace + 1;
                if (this.host.length() > portPosition) {
                    this.port = Integer.parseInt(this.host.substring(portPosition));
                }
            }
            this.host = this.host.substring(0, positionAfterClosingSquareBrace);
            return;
        }
        throw new IllegalArgumentException("Invalid authority field: " + this.authority);
    }
    
    private void computeRegularHostPort() {
        final int colonPosition = this.host.indexOf(58);
        this.port = -1;
        if (colonPosition >= 0) {
            final int portPosition = colonPosition + 1;
            if (this.host.length() > portPosition) {
                this.port = Integer.parseInt(this.host.substring(portPosition));
            }
            this.host = this.host.substring(0, colonPosition);
        }
    }
    
    private void removeEmbeddedDot() {
        this.path = this.path.replace("/./", "/");
    }
    
    private void removeEmbedded2Dots() {
        int i = 0;
        while ((i = this.path.indexOf("/../", i)) >= 0) {
            if (i > 0) {
                this.end = this.path.lastIndexOf(47, i - 1);
                if (this.end >= 0 && this.path.indexOf("/../", this.end) != 0) {
                    this.path = this.path.substring(0, this.end) + this.path.substring(i + 3);
                    i = 0;
                }
                else {
                    if (this.end == 0) {
                        break;
                    }
                    continue;
                }
            }
            else {
                i += 3;
            }
        }
    }
    
    private void removeTailing2Dots() {
        while (this.path.endsWith("/..")) {
            this.end = this.path.lastIndexOf(47, this.path.length() - 4);
            if (this.end < 0) {
                break;
            }
            this.path = this.path.substring(0, this.end + 1);
        }
    }
    
    private void removeStartingDot() {
        if (this.path.startsWith("./") && this.path.length() > 2) {
            this.path = this.path.substring(2);
        }
    }
    
    private void removeTrailingDot() {
        if (this.path.endsWith("/.")) {
            this.path = this.path.substring(0, this.path.length() - 1);
        }
    }
    
    private void handleRelativePath() {
        final int lastSlashPosition = this.path.lastIndexOf(47);
        final String pathEnd = this.originalUrl.substring(this.currentIndex, this.end);
        if (lastSlashPosition == -1) {
            this.path = ((this.authority != null) ? ("/" + pathEnd) : pathEnd);
        }
        else {
            this.path = this.path.substring(0, lastSlashPosition + 1) + pathEnd;
        }
    }
    
    private void handlePathDots() {
        if (this.path.indexOf(46) != -1) {
            this.removeEmbeddedDot();
            this.removeEmbedded2Dots();
            this.removeTailing2Dots();
            this.removeStartingDot();
            this.removeTrailingDot();
        }
    }
    
    private void parseAuthority() {
        if (!this.currentPositionStartsWith4Slashes() && this.currentPositionStartsWith2Slashes()) {
            this.currentIndex += 2;
            this.computeAuthority();
            this.computeUserInfo();
            if (this.host != null) {
                if (this.isMaybeIPV6()) {
                    this.computeIPV6();
                }
                else {
                    this.computeRegularHostPort();
                }
            }
            if (this.port < -1) {
                throw new IllegalArgumentException("Invalid port number :" + this.port);
            }
            if (MiscUtils.isNonEmpty(this.authority)) {
                this.path = "";
            }
        }
    }
    
    private void computeRegularPath() {
        if (this.originalUrl.charAt(this.currentIndex) == '/') {
            this.path = this.originalUrl.substring(this.currentIndex, this.end);
        }
        else if (MiscUtils.isNonEmpty(this.path)) {
            this.handleRelativePath();
        }
        else {
            final String pathEnd = this.originalUrl.substring(this.currentIndex, this.end);
            this.path = ((MiscUtils.isNonEmpty(pathEnd) && pathEnd.charAt(0) != '/') ? ("/" + pathEnd) : pathEnd);
        }
        this.handlePathDots();
    }
    
    private void computeQueryOnlyPath() {
        final int lastSlashPosition = this.path.lastIndexOf(47);
        this.path = ((lastSlashPosition < 0) ? "/" : (this.path.substring(0, lastSlashPosition) + "/"));
    }
    
    private void computePath(final boolean queryOnly) {
        if (this.currentIndex < this.end) {
            this.computeRegularPath();
        }
        else if (queryOnly && this.path != null) {
            this.computeQueryOnlyPath();
        }
        else if (this.path == null) {
            this.path = "";
        }
    }
    
    public void parse(final Uri context, final String originalUrl) {
        Assertions.assertNotNull(originalUrl, "originalUrl");
        this.originalUrl = originalUrl;
        this.end = originalUrl.length();
        this.trimLeft();
        this.trimRight();
        this.currentIndex = this.start;
        if (!this.isFragmentOnly()) {
            this.computeInitialScheme();
        }
        final boolean isRelative = this.overrideWithContext(context);
        this.trimFragment();
        this.inheritContextQuery(context, isRelative);
        final boolean queryOnly = this.computeQuery();
        this.parseAuthority();
        this.computePath(queryOnly);
    }
}

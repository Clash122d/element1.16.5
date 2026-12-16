// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.cookie;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import io.netty.handler.codec.http.cookie.Cookie;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;

public final class ThreadSafeCookieStore implements CookieStore
{
    private final Map<String, Map<CookieKey, StoredCookie>> cookieJar;
    private final AtomicInteger counter;
    
    public ThreadSafeCookieStore() {
        this.cookieJar = new ConcurrentHashMap<String, Map<CookieKey, StoredCookie>>();
        this.counter = new AtomicInteger();
    }
    
    @Override
    public void add(final Uri uri, final Cookie cookie) {
        final String thisRequestDomain = this.requestDomain(uri);
        final String thisRequestPath = this.requestPath(uri);
        this.add(thisRequestDomain, thisRequestPath, cookie);
    }
    
    @Override
    public List<Cookie> get(final Uri uri) {
        return this.get(this.requestDomain(uri), this.requestPath(uri), uri.isSecured());
    }
    
    @Override
    public List<Cookie> getAll() {
        final List<Cookie> result = this.cookieJar.values().stream().flatMap(map -> map.values().stream()).filter(pair -> !this.hasCookieExpired(pair.cookie, pair.createdAt)).map(pair -> pair.cookie).collect((Collector<? super Object, ?, List<Cookie>>)Collectors.toList());
        return result;
    }
    
    @Override
    public boolean remove(final Predicate<Cookie> predicate) {
        final boolean[] removed = { false };
        this.cookieJar.forEach((key, value) -> {
            if (!removed[0]) {
                removed[0] = value.entrySet().removeIf(v -> predicate.test(v.getValue().cookie));
            }
            return;
        });
        if (removed[0]) {
            this.cookieJar.entrySet().removeIf(entry -> entry.getValue() == null || entry.getValue().isEmpty());
        }
        return removed[0];
    }
    
    @Override
    public boolean clear() {
        final boolean result = !this.cookieJar.isEmpty();
        this.cookieJar.clear();
        return result;
    }
    
    @Override
    public void evictExpired() {
        this.removeExpired();
    }
    
    @Override
    public int incrementAndGet() {
        return this.counter.incrementAndGet();
    }
    
    @Override
    public int decrementAndGet() {
        return this.counter.decrementAndGet();
    }
    
    @Override
    public int count() {
        return this.counter.get();
    }
    
    public Map<String, Map<CookieKey, StoredCookie>> getUnderlying() {
        return new HashMap<String, Map<CookieKey, StoredCookie>>(this.cookieJar);
    }
    
    private String requestDomain(final Uri requestUri) {
        return requestUri.getHost().toLowerCase();
    }
    
    private String requestPath(final Uri requestUri) {
        return requestUri.getPath().isEmpty() ? "/" : requestUri.getPath();
    }
    
    private AbstractMap.SimpleEntry<String, Boolean> cookieDomain(final String cookieDomain, final String requestDomain) {
        if (cookieDomain != null) {
            final String normalizedCookieDomain = cookieDomain.toLowerCase();
            return new AbstractMap.SimpleEntry<String, Boolean>((!cookieDomain.isEmpty() && cookieDomain.charAt(0) == '.') ? normalizedCookieDomain.substring(1) : normalizedCookieDomain, false);
        }
        return new AbstractMap.SimpleEntry<String, Boolean>(requestDomain, true);
    }
    
    private String cookiePath(final String rawCookiePath, final String requestPath) {
        if (MiscUtils.isNonEmpty(rawCookiePath) && rawCookiePath.charAt(0) == '/') {
            return rawCookiePath;
        }
        final int indexOfLastSlash = requestPath.lastIndexOf(47);
        if (!requestPath.isEmpty() && requestPath.charAt(0) == '/' && indexOfLastSlash > 0) {
            return requestPath.substring(0, indexOfLastSlash);
        }
        return "/";
    }
    
    private boolean hasCookieExpired(final Cookie cookie, final long whenCreated) {
        if (cookie.maxAge() == Long.MIN_VALUE) {
            return false;
        }
        if (cookie.maxAge() <= 0L) {
            return true;
        }
        if (whenCreated > 0L) {
            final long deltaSecond = (System.currentTimeMillis() - whenCreated) / 1000L;
            return deltaSecond > cookie.maxAge();
        }
        return false;
    }
    
    private boolean pathsMatch(final String cookiePath, final String requestPath) {
        return Objects.equals(cookiePath, requestPath) || (requestPath.startsWith(cookiePath) && (cookiePath.charAt(cookiePath.length() - 1) == '/' || requestPath.charAt(cookiePath.length()) == '/'));
    }
    
    private void add(final String requestDomain, final String requestPath, final Cookie cookie) {
        final AbstractMap.SimpleEntry<String, Boolean> pair = this.cookieDomain(cookie.domain(), requestDomain);
        final String keyDomain = pair.getKey();
        final boolean hostOnly = pair.getValue();
        final String keyPath = this.cookiePath(cookie.path(), requestPath);
        final CookieKey key = new CookieKey(cookie.name().toLowerCase(), keyPath);
        if (this.hasCookieExpired(cookie, 0L)) {
            this.cookieJar.getOrDefault(keyDomain, Collections.emptyMap()).remove(key);
        }
        else {
            final Map<CookieKey, StoredCookie> innerMap = this.cookieJar.computeIfAbsent(keyDomain, domain -> new ConcurrentHashMap());
            innerMap.put(key, new StoredCookie(cookie, hostOnly, cookie.maxAge() != Long.MIN_VALUE));
        }
    }
    
    private List<Cookie> get(final String domain, final String path, final boolean secure) {
        boolean exactDomainMatch = true;
        String subDomain = domain;
        List<Cookie> results = null;
        while (MiscUtils.isNonEmpty(subDomain)) {
            final List<Cookie> storedCookies = this.getStoredCookies(subDomain, path, secure, exactDomainMatch);
            subDomain = DomainUtils.getSubDomain(subDomain);
            exactDomainMatch = false;
            if (storedCookies.isEmpty()) {
                continue;
            }
            if (results == null) {
                results = new ArrayList<Cookie>(4);
            }
            results.addAll(storedCookies);
        }
        return (results == null) ? Collections.emptyList() : results;
    }
    
    private List<Cookie> getStoredCookies(final String domain, final String path, final boolean secure, final boolean isExactMatch) {
        final Map<CookieKey, StoredCookie> innerMap = this.cookieJar.get(domain);
        if (innerMap == null) {
            return Collections.emptyList();
        }
        return innerMap.entrySet().stream().filter(pair -> {
            final CookieKey key = pair.getKey();
            final StoredCookie storedCookie = pair.getValue();
            final boolean hasCookieExpired = this.hasCookieExpired(storedCookie.cookie, storedCookie.createdAt);
            return !hasCookieExpired && (isExactMatch || !storedCookie.hostOnly) && this.pathsMatch(key.path, path) && (secure || !storedCookie.cookie.isSecure());
        }).map(v -> v.getValue().cookie).collect((Collector<? super Object, ?, List<Cookie>>)Collectors.toList());
    }
    
    private void removeExpired() {
        final boolean[] removed = { false };
        this.cookieJar.values().forEach(cookieMap -> {
            final int n;
            removed[n] |= cookieMap.entrySet().removeIf(v -> this.hasCookieExpired(v.getValue().cookie, v.getValue().createdAt));
            return;
        });
        if (removed[0]) {
            this.cookieJar.entrySet().removeIf(entry -> entry.getValue() == null || entry.getValue().isEmpty());
        }
    }
    
    private static class CookieKey implements Comparable<CookieKey>
    {
        final String name;
        final String path;
        
        CookieKey(final String name, final String path) {
            this.name = name;
            this.path = path;
        }
        
        @Override
        public int compareTo(final CookieKey o) {
            Assertions.assertNotNull(o, "Parameter can't be null");
            int result;
            if ((result = this.name.compareTo(o.name)) == 0) {
                result = this.path.compareTo(o.path);
            }
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof CookieKey && this.compareTo((CookieKey)obj) == 0;
        }
        
        @Override
        public int hashCode() {
            int result = 17;
            result = 31 * result + this.name.hashCode();
            result = 31 * result + this.path.hashCode();
            return result;
        }
        
        @Override
        public String toString() {
            return String.format("%s: %s", this.name, this.path);
        }
    }
    
    private static class StoredCookie
    {
        final Cookie cookie;
        final boolean hostOnly;
        final boolean persistent;
        final long createdAt;
        
        StoredCookie(final Cookie cookie, final boolean hostOnly, final boolean persistent) {
            this.createdAt = System.currentTimeMillis();
            this.cookie = cookie;
            this.hostOnly = hostOnly;
            this.persistent = persistent;
        }
        
        @Override
        public String toString() {
            return String.format("%s; hostOnly %s; persistent %s", this.cookie.toString(), this.hostOnly, this.persistent);
        }
    }
    
    public static final class DomainUtils
    {
        private static final char DOT = '.';
        
        public static String getSubDomain(final String domain) {
            if (domain == null || domain.isEmpty()) {
                return null;
            }
            final int indexOfDot = domain.indexOf(46);
            if (indexOfDot == -1) {
                return null;
            }
            return domain.substring(indexOfDot + 1);
        }
        
        private DomainUtils() {
        }
    }
}

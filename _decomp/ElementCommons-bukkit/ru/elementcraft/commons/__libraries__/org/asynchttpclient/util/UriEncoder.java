// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.List;

public enum UriEncoder
{
    FIXING {
        public String encodePath(final String path) {
            return Utf8UrlEncoder.encodePath(path);
        }
        
        private void encodeAndAppendQueryParam(final StringBuilder sb, final CharSequence name, final CharSequence value) {
            Utf8UrlEncoder.encodeAndAppendQueryElement(sb, name);
            if (value != null) {
                sb.append('=');
                Utf8UrlEncoder.encodeAndAppendQueryElement(sb, value);
            }
            sb.append('&');
        }
        
        private void encodeAndAppendQueryParams(final StringBuilder sb, final List<Param> queryParams) {
            for (final Param param : queryParams) {
                this.encodeAndAppendQueryParam(sb, param.getName(), param.getValue());
            }
        }
        
        @Override
        protected String withQueryWithParams(final String query, final List<Param> queryParams) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            Utf8UrlEncoder.encodeAndAppendQuery(sb, query);
            sb.append('&');
            this.encodeAndAppendQueryParams(sb, queryParams);
            sb.setLength();
            return sb.toString();
        }
        
        @Override
        protected String withQueryWithoutParams(final String query) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            Utf8UrlEncoder.encodeAndAppendQuery(sb, query);
            return sb.toString();
        }
        
        @Override
        protected String withoutQueryWithParams(final List<Param> queryParams) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            this.encodeAndAppendQueryParams(sb, queryParams);
            sb.setLength();
            return sb.toString();
        }
    }, 
    RAW {
        public String encodePath(final String path) {
            return path;
        }
        
        private void appendRawQueryParam(final StringBuilder sb, final String name, final String value) {
            sb.append(name);
            if (value != null) {
                sb.append('=').append(value);
            }
            sb.append('&');
        }
        
        private void appendRawQueryParams(final StringBuilder sb, final List<Param> queryParams) {
            for (final Param param : queryParams) {
                this.appendRawQueryParam(sb, param.getName(), param.getValue());
            }
        }
        
        @Override
        protected String withQueryWithParams(final String query, final List<Param> queryParams) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            sb.append(query);
            this.appendRawQueryParams(sb, queryParams);
            sb.setLength();
            return sb.toString();
        }
        
        @Override
        protected String withQueryWithoutParams(final String query) {
            return query;
        }
        
        @Override
        protected String withoutQueryWithParams(final List<Param> queryParams) {
            final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
            this.appendRawQueryParams(sb, queryParams);
            sb.setLength();
            return sb.toString();
        }
    };
    
    public static UriEncoder uriEncoder(final boolean disableUrlEncoding) {
        return disableUrlEncoding ? UriEncoder.RAW : UriEncoder.FIXING;
    }
    
    protected abstract String withQueryWithParams(final String p0, final List<Param> p1);
    
    protected abstract String withQueryWithoutParams(final String p0);
    
    protected abstract String withoutQueryWithParams(final List<Param> p0);
    
    private String withQuery(final String query, final List<Param> queryParams) {
        return MiscUtils.isNonEmpty(queryParams) ? this.withQueryWithParams(query, queryParams) : this.withQueryWithoutParams(query);
    }
    
    private String withoutQuery(final List<Param> queryParams) {
        return MiscUtils.isNonEmpty(queryParams) ? this.withoutQueryWithParams(queryParams) : null;
    }
    
    public Uri encode(final Uri uri, final List<Param> queryParams) {
        final String newPath = this.encodePath(uri.getPath());
        final String newQuery = this.encodeQuery(uri.getQuery(), queryParams);
        return new Uri(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), newPath, newQuery, uri.getFragment());
    }
    
    protected abstract String encodePath(final String p0);
    
    private String encodeQuery(final String query, final List<Param> queryParams) {
        return MiscUtils.isNonEmpty(query) ? this.withQuery(query, queryParams) : this.withoutQuery(queryParams);
    }
}

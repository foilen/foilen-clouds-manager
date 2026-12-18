package com.foilen.clouds.manager.model;

import com.foilen.smalltools.tools.AbstractBasics;

public class OnlineFileDetails extends AbstractBasics {

    private String version;
    private String jarUrl;

    public String getJarUrl() {
        return jarUrl;
    }

    public OnlineFileDetails setJarUrl(String jarUrl) {
        this.jarUrl = jarUrl;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public OnlineFileDetails setVersion(String version) {
        this.version = version;
        return this;
    }

}

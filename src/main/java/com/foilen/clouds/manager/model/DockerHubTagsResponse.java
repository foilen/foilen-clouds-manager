package com.foilen.clouds.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.foilen.smalltools.tools.AbstractBasics;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DockerHubTagsResponse extends AbstractBasics {

    private List<DockerHubTag> results;

    public List<DockerHubTag> getResults() {
        return results;
    }

    public void setResults(List<DockerHubTag> results) {
        this.results = results;
    }

}

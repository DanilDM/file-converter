package com.example.converter.format.xml;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.Map;

@JacksonXmlRootElement(localName = "root")
public class RootWrapper {

    private Map<String, Object> data;

    public RootWrapper() {}

    public RootWrapper(Map<String, Object> data) {
        this.data = data;
    }
    
    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}

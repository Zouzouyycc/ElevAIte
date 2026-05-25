package me.example.sample.bean;

import java.io.Serializable;

public class MutualItemBean implements Serializable {
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "MutualItemBean{" +
                "title='" + title + '\'' +
                '}';
    }
}

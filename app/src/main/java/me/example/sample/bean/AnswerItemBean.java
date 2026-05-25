package me.example.sample.bean;

import java.io.Serializable;

public class AnswerItemBean implements Serializable {
    private String title;
    private String content;
    private int img;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    @Override
    public String toString() {
        return "AnswerItemBean{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", img=" + img +
                '}';
    }
}

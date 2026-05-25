package me.example.sample.bean;

import java.io.Serializable;

public class CourseItemBean implements Serializable {
    private String title;
    private String content;
    private String count;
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

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "CourseItemBean{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", count='" + count + '\'' +
                ", img=" + img +
                '}';
    }
}

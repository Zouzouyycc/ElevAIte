package me.example.sample.bean;

import java.io.Serializable;
import java.security.PrivateKey;

public class MessageItemBean implements Serializable {
    private String title1;
    private String title2;
    private String content1;
    private String content2;
    private int img1;
    private int img2;

    public String getTitle1() {
        return title1;
    }

    public void setTitle1(String title1) {
        this.title1 = title1;
    }

    public String getTitle2() {
        return title2;
    }

    public void setTitle2(String title2) {
        this.title2 = title2;
    }

    public String getContent1() {
        return content1;
    }

    public void setContent1(String content1) {
        this.content1 = content1;
    }

    public String getContent2() {
        return content2;
    }

    public void setContent2(String content2) {
        this.content2 = content2;
    }

    public int getImg1() {
        return img1;
    }

    public void setImg1(int img1) {
        this.img1 = img1;
    }

    public int getImg2() {
        return img2;
    }

    public void setImg2(int img2) {
        this.img2 = img2;
    }

    @Override
    public String toString() {
        return "MessageItemBean{" +
                "title1='" + title1 + '\'' +
                ", title2='" + title2 + '\'' +
                ", content1='" + content1 + '\'' +
                ", content2='" + content2 + '\'' +
                ", img1=" + img1 +
                ", img2=" + img2 +
                '}';
    }
}

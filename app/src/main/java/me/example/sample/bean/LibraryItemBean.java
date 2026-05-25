package me.example.sample.bean;

import java.io.Serializable;

public class LibraryItemBean implements Serializable {
    private String title,money;//item1的标题，item的价格
    private String contentbook,contentbook2,contentvid;//内容
    private int imgbook,imgvid;//图片

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money;
    }

    public String getContentbook() {
        return contentbook;
    }

    public void setContentbook(String contentbook) {
        this.contentbook = contentbook;
    }

    public String getContentvid() {
        return contentvid;
    }

    public void setContentvid(String contentvid) {
        this.contentvid = contentvid;
    }

    public int getImgbook() {
        return imgbook;
    }

    public void setImgbook(int imgbook) {
        this.imgbook = imgbook;
    }

    public int getImgvid() {
        return imgvid;
    }

    public void setImgvid(int imgvid) {
        this.imgvid = imgvid;
    }

    public String getContentbook2() {
        return contentbook2;
    }

    public void setContentbook2(String contentbook2) {
        this.contentbook2 = contentbook2;
    }
}

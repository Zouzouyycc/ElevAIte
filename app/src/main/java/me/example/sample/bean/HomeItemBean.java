package me.example.sample.bean;

public class HomeItemBean {
    private String text;
    private int img;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    @Override
    public String toString() {
        return "HomeItemBean{" +
                "text='" + text + '\'' +
                ", img=" + img +
                '}';
    }
}

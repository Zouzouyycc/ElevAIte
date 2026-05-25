package me.example.sample.bean;

import android.widget.ImageView;
import android.widget.TextView;

import java.io.Serializable;

public class ExploreItemBean implements Serializable {
    private String title,content,forumname;
    private int forumuser,forumcontent;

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

    public String getForumname() {
        return forumname;
    }

    public void setForumname(String forumname) {
        this.forumname = forumname;
    }

    public int getForumuser() {
        return forumuser;
    }

    public void setForumuser(int forumuser) {
        this.forumuser = forumuser;
    }

    public int getForumcontent() {
        return forumcontent;
    }

    public void setForumcontent(int forumcontent) {
        this.forumcontent = forumcontent;
    }

    @Override
    public String toString() {
        return "ExploreItemBean{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", forumname='" + forumname + '\'' +
                ", forumuser=" + forumuser +
                ", forumcontent=" + forumcontent +
                '}';
    }
}

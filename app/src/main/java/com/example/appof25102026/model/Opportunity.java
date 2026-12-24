package com.example.appof25102026.model;

public class Opportunity {
    private String title;
    private String date;
    private int idNum;
    private String key;
    public Opportunity(String title, String date, int idNum) {
        setTitle(title);
        setDate(date);
        setIdNum(idNum);
    }

    public Opportunity(){

    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) this.title = "Untitled";
        else this.title = title.trim();
    }

    public String getDate() { return date; }
    public void setDate(String author) {
        if (author == null || author.trim().isEmpty()) this.date = "Unknown";
        else this.date = author.trim();
    }

    public int getIdNum() { return idNum; }
    public void setIdNum(int pages) {
        if (pages > 0) this.idNum = pages;
        else this.idNum = 1;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    @Override
    public String toString() {
        return title + " at " + date + " ( id:" + idNum + ")";
    }

}

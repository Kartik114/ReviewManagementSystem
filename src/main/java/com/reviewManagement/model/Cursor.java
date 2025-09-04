package com.reviewManagement.model;

public class Cursor {

    int offset;
    int limit;
    public Cursor(){

    }
    public int getOffset(){
        return offset;
    }
    public int getLimit(){
        return limit;
    }
    public void setOffset(int offset){
        this.offset = offset;
    }
    public void setLimit(int limit){
        this.limit = limit;
    }
}

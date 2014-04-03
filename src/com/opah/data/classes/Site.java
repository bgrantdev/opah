package com.opah.data.classes;

/**
 * Created by brandon on 4/2/14.
 */
public class Site {

    private int id = -1;
    private int code;
    private String description;
    private String island;

    public Site(){}

    public int getId(){
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIsland() {
        return island;
    }

    public void setIsland(String island) {
        this.island = island;
    }





}

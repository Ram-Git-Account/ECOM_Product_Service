package com.scaler.EcomProductService.model;

import jakarta.persistence.Entity;

@Entity
public class Category extends BaseModel{

    private String categoryname ;

    /*
    no need of foriegn key onetomany annotation in Product will take care of it.
     */

    public String getCategoryname() {
        return categoryname;
    }

    public void setCategoryname(String categoryname) {
        this.categoryname = categoryname;
    }
}

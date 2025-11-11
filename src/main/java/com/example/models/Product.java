package com.example.models;

import java.util.Calendar;
import javax.persistence.*;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.eclipse.persistence.nosql.annotations.DataFormatType;
import org.eclipse.persistence.nosql.annotations.NoSql;

/**
 * Entidad Product asociada obligatoriamente a Competitor
 */
@NoSql(dataFormat = DataFormatType.MAPPED)
@Embeddable
@XmlRootElement
public class Product {

    private String name;
    private String brand;

    @Temporal(TemporalType.DATE)
    private Calendar purchaseDate;

    public Product() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public Calendar getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(Calendar purchaseDate) { this.purchaseDate = purchaseDate; }
}

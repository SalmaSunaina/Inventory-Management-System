package com.inventory.DTO;

import java.sql.Date;

/**
 * Data Transfer Object for the 'delivery' table.
 * Maps directly to the columns of the delivery table in the database.
 */
public class DeliveryDTO {
    private int delivery_id;
    private int inventory_id; // References products.pid
    private int user_id;      // References users.id (Delivery Agent)
    private Date delivery_date;
    private String customer_name;
    private String delivery_status;
    private String customer_signature;

    // Default Constructor
    public DeliveryDTO() {}

    // Full Constructor
    public DeliveryDTO(int delivery_id, int inventory_id, int user_id, Date delivery_date, 
                       String customer_name, String delivery_status, String customer_signature) {
        this.delivery_id = delivery_id;
        this.inventory_id = inventory_id;
        this.user_id = user_id;
        this.delivery_date = delivery_date;
        this.customer_name = customer_name;
        this.delivery_status = delivery_status;
        this.customer_signature = customer_signature;
    }

    // --- Getters and Setters ---

    public int getDelivery_id() {
        return delivery_id;
    }

    public void setDelivery_id(int delivery_id) {
        this.delivery_id = delivery_id;
    }

    public int getInventory_id() {
        return inventory_id;
    }

    public void setInventory_id(int inventory_id) {
        this.inventory_id = inventory_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public Date getDelivery_date() {
        return delivery_date;
    }

    public void setDelivery_date(Date delivery_date) {
        this.delivery_date = delivery_date;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getDelivery_status() {
        return delivery_status;
    }

    public void setDelivery_status(String delivery_status) {
        this.delivery_status = delivery_status;
    }

    public String getCustomer_signature() {
        return customer_signature;
    }

    public void setCustomer_signature(String customer_signature) {
        this.customer_signature = customer_signature;
    }
}